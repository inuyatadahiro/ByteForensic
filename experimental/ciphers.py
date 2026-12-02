#!/usr/bin/env python3
"""ByteForensic 待修复项的参考实现（本地原型）
   1) 培根密码：检测 + 解码（26/24 字母表 × 四种极性）
   2) 多字节 XOR：字节级语言模型 + 密钥长度搜索 + 周期折叠
   模型由本地语料训练，不联网。
"""
import math, pickle, os

# ── 培根 ────────────────────────────────────────────────
A26 = "abcdefghijklmnopqrstuvwxyz"
A24 = "abcdefghiklmnopqrstuvwxyz"          # I/J, U/V 合并
PAIRS = [('b','a'), ('a','b'), ('1','0'), ('0','1'), ('B','A')]

def bacon_decode(s, alpha, on, off):
    bits = []
    for ch in s:
        if ch in ' \t\r\n': continue
        if ch == on: bits.append(1)
        elif ch == off: bits.append(0)
        else: return None
    if not bits or len(bits) % 5: return None
    out = []
    for i in range(0, len(bits), 5):
        v = 0
        for b in bits[i:i+5]: v = (v << 1) | b
        out.append(alpha[v] if v < len(alpha) else '?')
    return ''.join(out)

def bacon_candidates(s):
    res = []
    for name, alpha in (('26', A26), ('24', A24)):
        for on, off in PAIRS:
            t = bacon_decode(s, alpha, on, off)
            if t and '?' not in t:
                res.append({'alphabet': name, 'on': on, 'off': off, 'text': t})
    return res

# ── 多字节 XOR ─────────────────────────────────────────
class Model:
    def __init__(self, path):
        self.uni, self.bi = pickle.load(open(path, 'rb'))
        self.umin = min(self.uni)

    def score(self, pt):
        s, prev = self.umin, None
        for x in pt:
            p = self.bi.get((prev, x))
            s += math.log(p) if p else self.umin + 2.0
            prev = x
        return s

    def _solve_k(self, ct, k):
        key = bytearray(k)
        for i in range(k):
            col = ct[i::k]
            key[i] = max(range(256), key=lambda c: sum(self.uni[x ^ c] for x in col))
        pt = bytes(x ^ key[i % k] for i, x in enumerate(ct))
        cur, improved = self.score(pt), True
        while improved:
            improved = False
            for i in range(k):
                for c in range(256):
                    if c == key[i]: continue
                    old = key[i]; key[i] = c
                    p2 = bytes(x ^ key[j % k] for j, x in enumerate(ct))
                    sc = self.score(p2)
                    if sc > cur: cur, pt, improved = sc, p2, True
                    else: key[i] = old
        return bytes(key), pt, cur

    @staticmethod
    def _collapse(key):
        for k in range(1, len(key)):
            if len(key) % k == 0 and key == key[:k] * (len(key) // k):
                return key[:k]
        return key

    def crack(self, ct, kmax=32, penalty=0.08):
        best = None
        for k in range(1, min(kmax, max(1, len(ct)//4)) + 1):
            kb, pt, sc = self._solve_k(ct, k)
            kb = self._collapse(kb)
            norm = self.score(bytes(x ^ kb[i % len(kb)] for i, x in enumerate(ct))) / len(ct) - penalty*len(kb)
            if best is None or norm > best[0]: best = (norm, len(kb), kb, pt)
        return best
