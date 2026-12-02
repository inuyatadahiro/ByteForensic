import hashlib
import json
import os
import subprocess

BASE = os.path.dirname(os.path.abspath(__file__))

M64 = (1 << 64) - 1
M63 = (1 << 63) - 1
FNV_OFF = 0xCBF29CE484222325
FNV_PRM = 1099511628211
GOLDEN = 2654435761
GOLDEN64 = 0x9E3779B97F4A7C15
XS_MUL = 2685821657736338717
XS_DEFAULT = GOLDEN64
RASTER = ['.', ':', '\u2591', '\u2592', '\u2593', '\u2588']
V4_SECRET = bytes([127, 42, 145, 196, 62, 88, 176, 109, 211, 31, 132, 231, 9, 162, 91, 54,
                   200, 77, 114, 251, 21, 158, 96, 35, 138, 215, 60, 81, 228, 11, 118, 175])


def u64(x):
    return x & M64


def mix64(h):
    acc = FNV_OFF
    for b in h[:8]:
        acc = u64((b ^ acc) * FNV_PRM)
    return acc


# ── V1 ────────────────────────────────────────────────────────────────────
def stampV1(tailHex):
    h = bytes.fromhex(tailHex)
    zone = bytearray(64)
    v0 = h[0]
    fill = 0xFF if (v0 & 1) != 1 else 0x00
    segs = (v0 >> 6) + 2
    for i in range(segs):
        pos = (h[(i * 2) % len(h)] + i * 17) % 64
        ln = (h[(i * 2 + 1) % len(h)] & 3) + 1
        for k in range(ln):
            zone[(pos + k) % 64] = fill
    return bytes(zone)


# ── V2 ────────────────────────────────────────────────────────────────────
MAPS = [0, 255, 170, 85, 19, 55, 204, 153]


def stampV2(tailHex, cc):
    h = bytes.fromhex(tailHex)
    s1 = mix64(h)
    s2 = u64(u64(cc * GOLDEN) ^ s1) & M63
    s3 = (u64((s2 >> 29) ^ s2) ^ u64(cc << 7)) & M63
    mask = MAPS[(h[0] >> 5) % 8]
    count = ((s1 >> 5) % 8) + 3
    zone = bytearray(512)
    for i in range(count):
        start = ((((s2 >> ((i * 7) % 57)) & 511) * 3) + i * 41) % 512
        ln = ((s3 >> (((i * 11) + 3) % 57)) & 7) + 1
        for k in range(ln):
            zone[(start + k) % 512] = mask
    return bytes(zone)


# ── V3 ────────────────────────────────────────────────────────────────────
class Xs:
    def __init__(self, seed):
        self.s = XS_DEFAULT if seed == 0 else u64(seed)

    def next_byte(self):
        x = self.s
        x = u64(x ^ (x >> 12))
        x = u64(x ^ u64(x << 25))
        x = u64(x ^ (x >> 27))
        self.s = x
        return u64(x * XS_MUL) & 0xFF


def pad8(b):
    return b + b'\x00' * (8 - len(b)) if len(b) < 8 else b


def struct_vec(body):
    if not body:
        return 0
    n = len(body)
    mid = n // 2 - 4
    chunks = [
        pad8(body[0:min(8, n)]),
        pad8(body[max(0, n - 8):n]),
        pad8(body[max(0, mid):min(n, max(0, mid) + 8)]),
    ]
    acc = FNV_OFF
    for ch in chunks:
        for b in ch:
            acc = u64((b ^ acc) * FNV_PRM)
    return acc


def v3seed(body, cc):
    raw = hashlib.sha256(body).digest()
    s1 = mix64(raw)
    s2 = u64(u64(cc * XS_DEFAULT) ^ s1)
    sv = struct_vec(body)
    return u64(u64((s2 >> 29) ^ s2) ^ u64(sv << 7))


def stampV3(body, cc):
    prng = Xs(v3seed(body, cc))
    zone = bytes(prng.next_byte() for _ in range(512))
    base = len(RASTER)
    az = prng.next_byte() % 3
    pick = prng.next_byte()
    span = [64, 256, 192][az]
    ap = pick % span
    av = prng.next_byte()
    anchor = RASTER[az % base]
    p = ap
    for _ in range(4):
        anchor += RASTER[p % base]
        p //= base
    anchor += RASTER[av % base]
    return ''.join(RASTER[b % base] for b in zone) + anchor


# ── V4 派生量 ──────────────────────────────────────────────────────────────
def be8(v):
    return u64(v).to_bytes(8, 'big')


class V4Prng:
    def __init__(self, seed):
        self.s = seed
        self.ctr = 0
        self.buf = b''

    def _fill(self, n):
        while len(self.buf) < n:
            self.buf += hashlib.sha256(self.s + be8(self.ctr)).digest()
            self.ctr += 1

    def next_bytes(self, n):
        self._fill(n)
        out, self.buf = self.buf[:n], self.buf[n:]
        return out

    def next_mod(self, m):
        b = self.next_bytes(4)
        return ((b[0] << 24) | (b[1] << 16) | (b[2] << 8) | b[3]) % m


def v4seed(body, t):
    return hashlib.sha256(hashlib.sha256(body).digest() + be8(t)).digest()


def v4algo(secret):
    return hashlib.sha256(b'algo' + secret).digest()[0] % 4


def v4angle(secret, t):
    return hashlib.sha256(secret[8:24] + be8(t)).digest()[0] & 7


def v4tpos(secret):
    prng = V4Prng(hashlib.sha256(b'tpos' + secret).digest())
    perm = list(range(1024))
    for i in range(64):
        j = prng.next_mod(1024 - i) + i
        perm[i], perm[j] = perm[j], perm[i]
    return perm[:64]


# ── 对拍 ──────────────────────────────────────────────────────────────────
js = json.loads(subprocess.check_output(['node', os.path.join(BASE, 'dump.js')]).decode())
body = bytes.fromhex(js['bodyHex'])
cc = js['charCount']
t = 1700000000123

checks = []
checks.append(('tailHex', hashlib.sha256(body).hexdigest() == js['tailHex']))
checks.append(('V1', stampV1(js['tailHex']).hex() == js['v1']))
checks.append(('V2', stampV2(js['tailHex'], cc).hex() == js['v2']))
checks.append(('V3', stampV3(body, cc) == js['v3']))
checks.append(('V4 seed', v4seed(body, t).hex() == js['v4seed']))
checks.append(('V4 algo', v4algo(V4_SECRET) == js['v4algo']))
checks.append(('V4 angle', v4angle(V4_SECRET, t) == js['v4angle']))
checks.append(('V4 tpos', v4tpos(V4_SECRET) == js['v4tpos']))

for name, ok in checks:
    print(('PASS' if ok else 'FAIL'), name)
print()
print('--- 比对样本 ---')
print('V1 :', js['v1'])
print('V2 :', js['v2'][:64], '...')
print('V3 :', js['v3'][:40], '...')
print('V4 :', js['v4seed'], 'algo=%d angle=%d' % (js['v4algo'], js['v4angle']))
print()
print('%d/%d match' % (sum(1 for _, ok in checks if ok), len(checks)))