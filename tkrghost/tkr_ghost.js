/**
 * ============================================================================
 *  tkr_ghost.js — TkrGhost 报告防伪光栅（V1..V4）JS 实现
 * ============================================================================
 *
 *  与 TkrGhost.kt 算法逐位等价（64 位运算全部用 BigInt 精确模拟）。
 *  用途：让 agent / Node 侧也能生成与复检 TKoyu 报告封印。
 *
 *  ── 核心不变式 ──────────────────────────────────────────────────────────
 *    stamp(body, tBirth) 是纯函数；matches(body, zone) == null ⟺ 未被篡改。
 *
 *  ── 光栅区形成（速查） ──────────────────────────────────────────────────
 *    V1  64B   : h[0] 决定段数(2..5)与填充值(0x00/0xFF)；每段起点/长度取自 h 字节
 *    V2  512B  : s1=FNV(h), s2=(charCount*GOLDEN)^s1, s3=mix；3..10 段；
 *                段起点 = ((s2>>(i*7%57))&511)*3+i*41 mod512；长度 = ((s3>>(i*11+3)%57)&7)+1
 *                填充 = MASKS[(h[0]>>5)&7]
 *    V3  518字 : seed=mix(SHA256(body),charCount,structVec)；xorshift64* 铺 512 字节
 *                → 映射到 6 档字符 → 追加 6 字锚点(区/位/值)
 *    V4  1024字: 8×8×8 魔方 → 64 轮随机旋层 + absorb → 挤出 1024 → 置换 → 嵌 64bit tBirth
 *
 *  ── 复检（速查） ────────────────────────────────────────────────────────
 *    V1/V2: 重算逐字节比对
 *    V3   : 字符集 → 512 光栅 → 6 字锚点（三级错误码）
 *    V4   : 字符集 → 反抽 tBirth → 重算全块 → 不等则 LAYOUT_MISMATCH
 *    guard: body 纯 ASCII 且 threat/risk/scheme ±24B 干净
 *
 *  用法：
 *    const G = require('./tkr_ghost.js');
 *    const zone = G.stampV4(body, tBirth);          // 32 行字符画
 *    const err  = G.matchesV4(body, zoneText);      // null = 通过
 *    const seal = G.TkrSeal.pack({...});            // 完整容器
 *    G.selfTest();                                  // 自检
 */

'use strict';

const crypto = require('crypto');

// ── 64 位无符号工具 ───────────────────────────────────────────────────────
const U64 = (v) => BigInt.asUintN(64, v);
const U63 = (v) => U64(v) & 0x7fffffffffffffffn;
const SHR = (x, n) => U64(x) >> BigInt(n);
const SHL = (x, n) => U64(U64(x) << BigInt(n));

const FNV_OFF = 0xcbf29ce484222325n;   // -3750763034362895579
const FNV_PRM = 1099511628211n;
const GOLDEN = 2654435761n;
const GOLDEN64 = 0x9e3779b97f4a7c15n;  // -7046029254386353131
const XS_MUL = 2685821657736338717n;
const XS_DEFAULT = GOLDEN64;

const VERSION = 3;
const V4_VERSION = 4;

const ZONE_V1 = 64;
const ZONE_V2 = 512;
const ZONE3_HEAD = 64;
const ZONE3_INNER = 256;
const ZONE3_TAIL = 192;
const ZONE3_ANCHOR_LEN = 6;
const ZONE3_TOTAL = 518;

const V4_CHARS = 1024;
const V4_W = 32;
const V4_N = 8;
const V4_ROUNDS = 64;
const V4_CELL_MOD = 64;
const V4_TBITS = 64;

/** '.' ':' '░' '▒' '▓' '█' */
const RASTER = ['.', ':', '\u2591', '\u2592', '\u2593', '\u2588'];
const RASTER_SET = new Set(RASTER);
const MASKS = [0, 255, 170, 85, 19, 55, 204, 153];
const GUARD_FIELDS = ['threat', 'risk', 'scheme'];
const GUARD_WINDOW = 24;

/** V4 偶数行池 ░▒▓█▀▄▌▐ */
const V4_A = ['\u2591', '\u2592', '\u2593', '\u2588', '\u2580', '\u2584', '\u258C', '\u2590'];
/** V4 奇数行池 ▚▞▙▜▘▝▖▗ */
const V4_B = ['\u259A', '\u259E', '\u2599', '\u259C', '\u2598', '\u259D', '\u2596', '\u2597'];

// ⚠️ 演示密钥：公开仓库里不放生产密钥。生产环境请用自己的 32 字节 secret，
//    并通过 stampV4(body, tBirth, secret) / TkrSeal 传入；否则任何人都能伪造 V4 戳。
const V4_SECRET = Buffer.from([
  29, 52, 6, 137, 248, 227, 87, 254,
  49, 145, 24, 70, 184, 189, 201, 163,
  92, 132, 86, 73, 60, 150, 71, 251,
  183, 53, 203, 22, 122, 73, 185, 129,
]);

// ── 基础工具 ─────────────────────────────────────────────────────────────
function sha256(...parts) {
  const h = crypto.createHash('sha256');
  for (const p of parts) h.update(p);
  return h.digest();
}

function be8(v) {
  const b = Buffer.alloc(8);
  const x = U64(BigInt(v));
  for (let i = 0; i < 8; i++) b[i] = Number((x >> BigInt((7 - i) * 8)) & 0xffn);
  return b;
}

function hexToBytes(hex) {
  const n = Math.floor(hex.length / 2);
  const out = Buffer.alloc(n);
  for (let i = 0; i < n; i++) out[i] = parseInt(hex.substr(i * 2, 2), 16);
  return out;
}

const toHex = (b) => Buffer.from(b).toString('hex');

/** FNV-1a over min(8, h.length) */
function mix64(h) {
  let acc = FNV_OFF;
  const n = Math.min(8, h.length);
  for (let i = 0; i < n; i++) acc = U64((BigInt(h[i]) ^ acc) * FNV_PRM);
  return acc;
}

function pad8(b) {
  if (b.length >= 8) return b;
  const out = Buffer.alloc(8);
  Buffer.from(b).copy(out);
  return out;
}

// ══════════════════════════════════════════════════════════════════════════
//  V1 — 64 字节
// ══════════════════════════════════════════════════════════════════════════
function stampV1(tailHex) {
  const h = hexToBytes(tailHex);
  const zone = Buffer.alloc(ZONE_V1);
  if (h.length === 0) return zone;
  const v0 = h[0];
  const fill = ((v0 & 1) !== 1) ? 0xff : 0x00;
  const segs = (v0 >> 6) + 2;
  for (let i = 0; i < segs; i++) {
    const pos = ((h[(i * 2) % h.length] + i * 17) % ZONE_V1 + ZONE_V1) % ZONE_V1;
    const len = (h[((i * 2) + 1) % h.length] & 3) + 1;
    for (let k = 0; k < len; k++) zone[(pos + k) % ZONE_V1] = fill;
  }
  return zone;
}

function matchesV1(tailHex, zone) {
  if (zone.length < ZONE_V1 || tailHex.length < 4) return false;
  const expect = stampV1(tailHex);
  for (let i = 0; i < ZONE_V1; i++) if (zone[i] !== expect[i]) return false;
  return true;
}

// ══════════════════════════════════════════════════════════════════════════
//  V2 — 512 字节（掩码表）
// ══════════════════════════════════════════════════════════════════════════
function layoutV2(tailHex, charCount) {
  const h = hexToBytes(tailHex);
  const s1 = mix64(h);
  const s2 = U63(U64(BigInt(charCount) * GOLDEN) ^ s1);
  const s3 = U63(U64(SHR(s2, 29) ^ s2) ^ SHL(BigInt(charCount), 7));
  const mask = MASKS[(h[0] >> 5) % MASKS.length];
  const count = Number((s1 >> 5n) % 8n) + 3;
  const start = [];
  for (let i = 0; i < count; i++) {
    start.push((Number(SHR(s2, (i * 7) % 57) & 511n) * 3 + i * 41) % ZONE_V2);
  }
  const len = [];
  for (let i = 0; i < count; i++) {
    len.push(Number(SHR(s3, ((i * 11) + 3) % 57) & 7n) + 1);
  }
  return { zone: ZONE_V2, mask, count, start, len };
}

function stampV2(tailHex, charCount) {
  const L = layoutV2(tailHex, charCount);
  const zone = Buffer.alloc(L.zone);
  for (let i = 0; i < L.count; i++) {
    for (let k = 0; k < L.len[i]; k++) zone[(L.start[i] + k) % L.zone] = L.mask;
  }
  return zone;
}

function matchesV2(tailHex, charCount, zone) {
  if (zone.length < ZONE_V2 || tailHex.length < 4) return false;
  const expect = stampV2(tailHex, charCount);
  for (let i = 0; i < ZONE_V2; i++) if (zone[i] !== expect[i]) return false;
  return true;
}

// ══════════════════════════════════════════════════════════════════════════
//  V3 — 518 字符（xorshift64* + 锚点）
// ══════════════════════════════════════════════════════════════════════════
class XsPrng {
  constructor(seed) {
    this.s = (BigInt(seed) === 0n) ? XS_DEFAULT : U64(seed);
  }
  nextByte() {
    let x = this.s;
    x = U64(x ^ SHR(x, 12));
    x = U64(x ^ SHL(x, 25));
    x = U64(x ^ SHR(x, 27));
    this.s = x;
    return Number(U64(x * XS_MUL) & 0xffn);
  }
}

function structVector64(body) {
  if (!body.length) return 0n;
  const n = body.length;
  const mid = Math.floor(n / 2) - 4;
  const chunks = [
    pad8(body.subarray(0, Math.min(8, n))),
    pad8(body.subarray(Math.max(0, n - 8), n)),
    pad8(body.subarray(Math.max(0, mid), Math.min(n, Math.max(0, mid) + 8))),
  ];
  let acc = FNV_OFF;
  for (const chunk of chunks) {
    for (const b of chunk) acc = U64((BigInt(b) ^ acc) * FNV_PRM);
  }
  return acc;
}

function v3Seed(body, charCount) {
  const rawHash = sha256(body);
  const s1 = mix64(rawHash);
  const s2 = U64(BigInt(charCount) * XS_DEFAULT) ^ s1;
  const svec = structVector64(body);
  return U64(SHR(s2, 29) ^ s2) ^ SHL(svec, 7);
}

function stampV3(body, charCount) {
  const prng = new XsPrng(v3Seed(body, charCount));
  const zone = Buffer.alloc(512);
  for (let i = 0; i < 512; i++) zone[i] = prng.nextByte();

  const base = RASTER.length;
  const az = prng.nextByte() % 3;
  const pick = prng.nextByte();
  const span = az === 0 ? ZONE3_HEAD : (az === 1 ? ZONE3_INNER : ZONE3_TAIL);
  const ap = pick % span;
  const av = prng.nextByte();

  let anchor = RASTER[az % base];
  let p = ap;
  for (let i = 0; i < 4; i++) {
    anchor += RASTER[p % base];
    p = Math.floor(p / base);
  }
  anchor += RASTER[av % base];

  let maskChars = '';
  for (const b of zone) maskChars += RASTER[b % base];

  const full = maskChars + anchor;
  const lines = [];
  for (let i = 0; i < full.length; i += 64) lines.push(full.substr(i, 64));
  return Buffer.from(lines.join('\n'), 'utf8');
}

function matchesV3(body, charCount, zoneStr) {
  for (const ch of zoneStr) if (!RASTER_SET.has(ch)) return 'FEATURE_STRIPPED';
  if (zoneStr.length < ZONE3_TOTAL) return 'FEATURE_STRIPPED';

  const expected = String(stampV3(body, charCount)).split('\n').join('').split('\r').join('');
  const zoneLen = ZONE3_TOTAL - ZONE3_ANCHOR_LEN;
  if (zoneStr.substr(0, zoneLen) !== expected.substr(0, zoneLen)) return 'LAYOUT_MISMATCH';
  if (zoneStr.substr(zoneLen, ZONE3_ANCHOR_LEN) !== expected.substr(zoneLen, ZONE3_ANCHOR_LEN)) {
    return 'ANCHOR_MISMATCH';
  }
  return null;
}

function indexOfBytes(hay, needle, from) {
  if (!needle.length || hay.length < needle.length) return -1;
  const last = hay.length - needle.length;
  for (let i = from; i <= last; i++) {
    let j = 0;
    while (j < needle.length && hay[i + j] === needle[j]) j++;
    if (j === needle.length) return i;
  }
  return -1;
}

function guardOk(body, window = GUARD_WINDOW) {
  const printable = (c) => (c >= 0x20 && c <= 0x7e) || c === 9 || c === 10 || c === 13;
  for (const b of body) {
    if (!printable(b) || b === 255 || b === 254) return false;
  }
  for (const field of GUARD_FIELDS) {
    const needle = Buffer.from(field, 'utf8');
    let idx = indexOfBytes(body, needle, 0);
    while (idx >= 0) {
      const lo = Math.max(0, idx - window);
      const hi = Math.min(body.length, idx + needle.length + window);
      for (let i = lo; i < hi; i++) {
        const c = body[i];
        if (!printable(c) || c === 255 || c === 254) return false;
      }
      idx = indexOfBytes(body, needle, idx + 1);
    }
  }
  return true;
}

// ══════════════════════════════════════════════════════════════════════════
//  V4 — 1024 字符（魔方 + LSB）
// ══════════════════════════════════════════════════════════════════════════
class V4Prng {
  constructor(seed32) {
    this.s = Buffer.from(seed32);
    this.ctr = 0n;
    this.buf = Buffer.alloc(0);
  }
  _fill(n) {
    while (this.buf.length < n) {
      this.buf = Buffer.concat([this.buf, sha256(this.s, be8(this.ctr))]);
      this.ctr++;
    }
  }
  nextBytes(n) {
    this._fill(n);
    const out = this.buf.subarray(0, n);
    this.buf = this.buf.subarray(n);
    return out;
  }
  nextMod(m) {
    const b = this.nextBytes(4);
    const u = (b[0] * 0x1000000) + (b[1] << 16) + (b[2] << 8) + b[3];
    return u % m;
  }
  absorb(data) {
    this.s = sha256(this.s, data);
    this.ctr = 0n;
    this.buf = Buffer.alloc(0);
  }
}

const permCache = new Map();
const tposCache = new Map();

function v4DeriveSeed(body, tBirth) {
  return sha256(sha256(body), be8(tBirth));
}
function v4DeriveAlgo(secret) {
  return sha256(Buffer.from('algo'), secret)[0] % 4;
}
function v4DeriveCamera(secret, tBirth) {
  return sha256(secret.subarray(8, 24), be8(tBirth))[0] % 8;
}
function v4DeriveTpos(secret) {
  const prng = new V4Prng(sha256(Buffer.from('tpos'), secret));
  const perm = Array.from({ length: V4_CHARS }, (_, i) => i);
  for (let i = 0; i < 64; i++) {
    const j = prng.nextMod(V4_CHARS - i) + i;
    const t = perm[i]; perm[i] = perm[j]; perm[j] = t;
  }
  return perm.slice(0, 64);
}
function v4Tpos(secret) {
  const key = toHex(secret);
  if (!tposCache.has(key)) tposCache.set(key, v4DeriveTpos(secret));
  return tposCache.get(key);
}
function v4Perm(angle) {
  if (permCache.has(angle)) return permCache.get(angle);
  const prng = new V4Prng(sha256(Buffer.from('perm'), Buffer.from([angle])));
  const p = Array.from({ length: V4_CHARS }, (_, i) => i);
  for (let i = V4_CHARS - 1; i > 0; i--) {
    const j = prng.nextMod(i + 1);
    const t = p[i]; p[i] = p[j]; p[j] = t;
  }
  permCache.set(angle, p);
  return p;
}
function v4BuildCube(prng) {
  const cube = new Array(512);
  for (let i = 0; i < 512; i++) cube[i] = prng.nextMod(V4_CELL_MOD);
  return cube;
}

/** idx(x,y,z) = x*64 + y*8 + z ；rot2 = 平面内 q×90° 旋转 */
function v4RotateLayer(cube, axis, layer, quarter) {
  const q = ((quarter % 4) + 4) % 4;
  if (q === 0) return cube;
  const out = cube.slice();
  const rot2 = (a0, b0) => {
    let a = a0, b = b0;
    for (let i = 0; i < q; i++) { const t = 7 - b; b = a; a = t; }
    return [a, b];
  };
  if (axis === 0) {
    for (let y = 0; y < 8; y++) {
      for (let z = 0; z < 8; z++) {
        const [yy, zz] = rot2(y, z);
        out[y * 8 + layer * 64 + z] = cube[yy * 8 + layer * 64 + zz];
      }
    }
  } else if (axis === 1) {
    for (let x = 0; x < 8; x++) {
      for (let z = 0; z < 8; z++) {
        const [xx, zz] = rot2(x, z);
        out[x * 64 + layer * 8 + z] = cube[xx * 64 + layer * 8 + zz];
      }
    }
  } else {
    for (let x = 0; x < 8; x++) {
      for (let y = 0; y < 8; y++) {
        const [xx, yy] = rot2(x, y);
        out[x * 64 + y * 8 + layer] = cube[xx * 64 + yy * 8 + layer];
      }
    }
  }
  return out;
}

function v4Squeeze(cube, angle) {
  const vals = new Array(V4_CHARS);
  for (let i = 0; i < cube.length; i++) {
    vals[i * 2] = Math.floor(cube[i] / 8);
    vals[i * 2 + 1] = cube[i] % 8;
  }
  const perm = v4Perm(angle);
  const out = new Array(V4_CHARS);
  for (let i = 0; i < V4_CHARS; i++) out[i] = vals[perm[i]];
  return out;
}

function v4EmbedTbirth(base, tBirth, tpos) {
  const out = base.slice();
  const t = U64(BigInt(tBirth));
  for (let k = 0; k < V4_TBITS; k++) {
    const bit = Number((t >> BigInt(k)) & 1n);
    const p = tpos[k];
    if ((out[p] & 1) !== bit) out[p] = out[p] ^ 1;
  }
  return out;
}

function v4ExtractTbirth(matrix, tpos) {
  let t = 0n;
  for (let k = 0; k < V4_TBITS; k++) {
    t |= BigInt(matrix[tpos[k]] & 1) << BigInt(k);
  }
  return t;
}

function v4GenerateBase(body, tBirth, secret) {
  secret = secret || V4_SECRET;
  const seed = v4DeriveSeed(body, tBirth);
  const algo = v4DeriveAlgo(secret);
  const angle = v4DeriveCamera(secret, tBirth);

  const prng = new V4Prng(Buffer.concat([seed, Buffer.from([algo])]));
  let cube = v4BuildCube(prng);

  for (let r = 0; r < V4_ROUNDS; r++) {
    cube = v4RotateLayer(cube, prng.nextMod(3), prng.nextMod(8), prng.nextMod(3) + 1);
    const col = Buffer.alloc(V4_W);
    for (let i = 0; i < V4_W; i++) col[i] = cube[i * 16];
    prng.absorb(col);
  }
  return v4Squeeze(cube, angle);
}

function v4Generate(body, tBirth, secret) {
  secret = secret || V4_SECRET;
  const tpos = v4Tpos(secret);
  return v4EmbedTbirth(v4GenerateBase(body, tBirth, secret), tBirth, tpos);
}

/** 32 行 × 32 字符，行间 \n */
function stampV4(body, tBirth, secret) {
  secret = secret || V4_SECRET;
  const matrix = v4Generate(body, tBirth, secret);
  const rows = [];
  for (let r = 0; r < V4_W; r++) {
    const pool = (r % 2 === 0) ? V4_A : V4_B;
    let line = '';
    for (let c = 0; c < V4_W; c++) line += pool[matrix[r * V4_W + c]];
    rows.push(line);
  }
  return rows.join('\n');
}

function matchesV4(body, zoneStr, secret) {
  secret = secret || V4_SECRET;
  const flat = zoneStr.split('\n').join('').split('\r').join('');
  if (flat.length < V4_CHARS) return 'FEATURE_STRIPPED';

  const matrix = new Array(V4_CHARS);
  for (let i = 0; i < V4_CHARS; i++) {
    const pool = (Math.floor(i / V4_W) % 2 === 0) ? V4_A : V4_B;
    const idx = pool.indexOf(flat[i]);
    if (idx < 0) return 'FEATURE_STRIPPED';
    matrix[i] = idx;
  }

  const tpos = v4Tpos(secret);
  const tExtract = v4ExtractTbirth(matrix, tpos);
  const base = v4GenerateBase(body, tExtract, secret);
  const expected = v4EmbedTbirth(base, tExtract, tpos);

  for (let i = 0; i < V4_CHARS; i++) if (expected[i] !== matrix[i]) return 'LAYOUT_MISMATCH';
  return null;
}

function v4Snapshot(body, tBirth, secret) {
  secret = secret || V4_SECRET;
  const seed = v4DeriveSeed(body, tBirth);
  const algo = v4DeriveAlgo(secret);
  const angle = v4DeriveCamera(secret, tBirth);
  const tpos = v4Tpos(secret);
  const base = v4GenerateBase(body, tBirth, secret);
  const matrix = v4EmbedTbirth(base, tBirth, tpos);
  return {
    seed: toHex(seed),
    algo,
    angle,
    tpos,
    inputTbirth: U64(BigInt(tBirth)).toString(),
    extractedTbirth: v4ExtractTbirth(matrix, tpos).toString(),
    matrixHash: toHex(sha256(Buffer.from(matrix))),
  };
}

// ══════════════════════════════════════════════════════════════════════════
//  容器层
// ══════════════════════════════════════════════════════════════════════════
const MAGIC = Buffer.from([0x89, 0x42, 0x45, 0x46, 0x0d, 0x0a, 0x1a, 0x0a]);
const CIPHER_MAGIC = Buffer.from([0x89, 0x42, 0x45, 0x43, 0x0d, 0x0a, 0x1a, 0x0a]);
const HEADER_PREFIX = '[BEF-HEADER]';
const TAIL_TAG = '[TAIL-HASH]';
const GHOST_TAG = '[GHOST-V] ';

const TkrSeal = {
  MAGIC,
  CIPHER_MAGIC,
  HEADER_PREFIX,
  TAIL_TAG,
  GHOST_TAG,
  GHOST_VERSION: 4,

  sha256Hex: (data) => sha256(data).toString('hex'),

  /**
   * @param {{reportText:string, analysisJson?:string, sampleSha256?:string,
   *          chainTime?:string, generatorVersion?:string, tBirth?:bigint|number,
   *          secret?:Buffer}} opt
   */
  pack(opt) {
    const reportText = opt.reportText || '';
    const sampleSha256 = opt.sampleSha256 || '';
    const chainTime = opt.chainTime || new Date().toISOString();
    const generatorVersion = opt.generatorVersion || '2.4.0';
    const tBirth = opt.tBirth === undefined ? BigInt(Date.now()) : BigInt(opt.tBirth);
    const secret = opt.secret || V4_SECRET;

    const esc = reportText
      .replace(/\\/g, '\\\\')
      .replace(/"/g, '\\"')
      .replace(/\n/g, '\\n')
      .replace(/\r/g, '')
      .replace(/\t/g, '\\t');

    let core = (opt.analysisJson || '').trim();
    if (core.startsWith('{')) core = core.slice(1);
    if (core.endsWith('}')) core = core.slice(0, -1);
    core = core.trim();

    let header = '';
    header += `${HEADER_PREFIX} TKoyu Forensic Report v${generatorVersion}\n`;
    header += `[SHA256-SAMPLE] ${sampleSha256.trim() ? sampleSha256 : 'N/A'}\n`;
    header += `[CHAIN-OF-CUSTODY] ${chainTime}\n`;
    header += `[ANALYSIS-DATA]\n`;
    header += '{\n';
    if (core) header += core + ',\n';
    header += `"report_text": "${esc}"\n}\n`;

    const body = Buffer.concat([MAGIC, Buffer.from(header, 'utf8')]);
    const tail = sha256(body).toString('hex');
    const ghostZone = stampV4(body, tBirth, secret);

    const full = Buffer.concat([
      body,
      Buffer.from(`${TAIL_TAG} ${tail}\n`, 'utf8'),
      Buffer.from(`${GHOST_TAG}4\n`, 'utf8'),
      Buffer.from(ghostZone, 'utf8'),
    ]);
    return { bytes: full, body, tailHash: tail, ghostZone, tBirth: tBirth.toString() };
  },

  /**
   * 复检。返回 { sealed, tailMatch, ghostError, guardOk, version, valid }
   * 全部按「字节偏移」定位，避免中文导致字符/字节错位。
   */
  verify(bytes, secret) {
    secret = secret || V4_SECRET;
    const buf = Buffer.from(bytes);
    const TAIL_B = Buffer.from(TAIL_TAG, 'utf8');
    const GHOST_B = Buffer.from(GHOST_TAG, 'utf8');

    const startsWithMagic = buf.length >= MAGIC.length && MAGIC.equals(buf.subarray(0, MAGIC.length));
    const head = buf.subarray(0, Math.min(64, buf.length)).toString('utf8');
    if (!startsWithMagic && !head.startsWith(HEADER_PREFIX)) {
      return { sealed: false, tailMatch: null, ghostError: null, guardOk: null, version: null, valid: false };
    }

    const tailIdx = buf.indexOf(TAIL_B);
    const ghostIdx = buf.indexOf(GHOST_B);

    // body = [TAIL-HASH] 之前的全部字节（含其前面的换行）—— 与 pack 时一致
    const body = tailIdx >= 0
      ? buf.subarray(0, tailIdx)
      : (ghostIdx >= 0 ? buf.subarray(0, ghostIdx) : buf);

    let tailMatch = null;
    if (tailIdx >= 0) {
      const s0 = tailIdx + TAIL_B.length;
      let nl = buf.indexOf(0x0a, s0);
      if (nl < 0) nl = buf.length;
      const claimed = buf.subarray(s0, nl).toString('utf8').trim();
      tailMatch = claimed.length > 0 && claimed === sha256(body).toString('hex');
    }

    if (ghostIdx < 0) {
      return { sealed: true, tailMatch, ghostError: 'FEATURE_STRIPPED', guardOk: null, version: null, valid: false };
    }

    const vTagEnd = buf.indexOf(0x0a, ghostIdx);
    const vStr = buf.subarray(ghostIdx + GHOST_B.length, vTagEnd < 0 ? buf.length : vTagEnd)
      .toString('utf8').trim();
    const version = /^\d+$/.test(vStr) ? parseInt(vStr, 10) : 1;
    const zoneStart = vTagEnd < 0 ? buf.length : vTagEnd + 1;
    const zoneRaw = buf.subarray(zoneStart).toString('utf8').replace(/[\r\n]/g, '');

    const guardBody = body.subarray(startsWithMagic ? MAGIC.length : 0);
    const charCount = guardBody.toString('utf8').length;

    let ghostError;
    if (version >= 4) {
      ghostError = zoneRaw.length < V4_CHARS
        ? 'FEATURE_STRIPPED'
        : matchesV4(body, zoneRaw.substr(0, V4_CHARS), secret);
    } else if (version === 3) {
      ghostError = matchesV3(body, charCount, zoneRaw.substr(0, ZONE3_TOTAL));
    } else {
      const tailHex = sha256(body).toString('hex');
      const n = version === 2 ? ZONE_V2 : ZONE_V1;
      const z = Buffer.from(zoneRaw.substr(0, n), 'latin1');
      const good = version === 2 ? matchesV2(tailHex, charCount, z) : matchesV1(tailHex, z);
      ghostError = good ? null : 'LAYOUT_MISMATCH';
    }

    return {
      sealed: true,
      tailMatch,
      ghostError,
      guardOk: guardOk(guardBody),
      version,
      valid: tailMatch === true && ghostError === null,
    };
  },
};

// ══════════════════════════════════════════════════════════════════════════
//  自检
// ══════════════════════════════════════════════════════════════════════════
function selfTest() {
  const out = [];
  const ok = (name, cond, extra) => {
    out.push(`${cond ? 'PASS' : 'FAIL'}  ${name}${extra ? '  ' + extra : ''}`);
    return cond;
  };

  const body = Buffer.from('hello tkr ghost 你好世界 0123456789', 'utf8');
  const tBirth = 1700000000123n;

  // V1
  const tailHex = sha256(body).toString('hex');
  const z1 = stampV1(tailHex);
  ok('V1 确定性', Buffer.compare(z1, stampV1(tailHex)) === 0, `md5=${crypto.createHash('md5').update(z1).digest('hex')}`);
  ok('V1 复检通过', matchesV1(tailHex, z1) === true);
  const z1b = Buffer.from(z1); z1b[5] ^= 0xff;
  ok('V1 篡改被拒', matchesV1(tailHex, z1b) === false);

  // V2
  const z2 = stampV2(tailHex, body.length);
  ok('V2 确定性', Buffer.compare(z2, stampV2(tailHex, body.length)) === 0, `md5=${crypto.createHash('md5').update(z2).digest('hex')}`);
  ok('V2 复检通过', matchesV2(tailHex, body.length, z2) === true);
  const z2b = Buffer.from(z2); z2b[100] ^= 0x01;
  ok('V2 篡改被拒', matchesV2(tailHex, body.length, z2b) === false);

  // V3
  const z3buf = stampV3(body, body.length);
  const z3 = z3buf.toString('utf8');
  const flat3 = z3.replace(/[\r\n]/g, '');
  ok('V3 长度 518', flat3.length === ZONE3_TOTAL, `实际=${flat3.length}`);
  ok('V3 字符集合法', [...flat3].every((c) => RASTER_SET.has(c)));
  ok('V3 复检通过', matchesV3(body, body.length, flat3) === null);
  ok('V3 光栅篡改→LAYOUT', matchesV3(body, body.length, '░' + flat3.slice(1)) === 'LAYOUT_MISMATCH');
  ok('V3 锚点篡改→ANCHOR', matchesV3(body, body.length,
    flat3.slice(0, 512) + (flat3[512] === '░' ? '▒' : '░') + flat3.slice(513)) === 'ANCHOR_MISMATCH');
  ok('V3 非光栅字符→STRIPPED', matchesV3(body, body.length, 'A' + flat3.slice(1)) === 'FEATURE_STRIPPED');

  // V4
  const z4 = stampV4(body, tBirth);
  const flat4 = z4.replace(/[\r\n]/g, '');
  ok('V4 尺寸 1024', flat4.length === V4_CHARS, `实际=${flat4.length}`);
  ok('V4 32 行', z4.split('\n').length === V4_W);
  ok('V4 确定性', stampV4(body, tBirth) === z4);
  ok('V4 复检通过', matchesV4(body, flat4) === null);
  const changed = body[0] ^ 0x01;
  const body2 = Buffer.from(body); body2[0] = changed;
  ok('V4 改 body 被拒', matchesV4(body2, flat4) === 'LAYOUT_MISMATCH');
  const z4b = '░' + flat4.slice(1);
  ok('V4 改光栅被拒', matchesV4(body, z4b) === 'LAYOUT_MISMATCH' || matchesV4(body, z4b) === 'FEATURE_STRIPPED');
  const snap = v4Snapshot(body, tBirth);
  ok('V4 tBirth 可抽回', BigInt(snap.extractedTbirth) === U64(tBirth), `${snap.extractedTbirth}`);

  // guard
  ok('guard 纯 ASCII 通过', guardOk(Buffer.from('{"threat":"high","risk":"low","scheme":"x"}', 'utf8')) === true);
  ok('guard 控制字符被拒', guardOk(Buffer.from('{"threat":"\u0001high"}', 'utf8')) === false);

  // 容器
  const seal = TkrSeal.pack({ reportText: '测试报告内容', sampleSha256: 'abc123', tBirth });
  const v = TkrSeal.verify(seal.bytes);
  ok('Seal 复检 valid', v.valid === true, JSON.stringify(v));
  const tampered = Buffer.from(seal.bytes);
  tampered[30] ^= 0x01;
  const v2 = TkrSeal.verify(tampered);
  ok('Seal 篡改被发现', v2.valid === false, JSON.stringify(v2));

  const pass = out.filter((x) => x.startsWith('PASS')).length;
  console.log(out.join('\n'));
  console.log(`\n${pass}/${out.length} passed`);
  return pass === out.length;
}

module.exports = {
  VERSION, V4_VERSION,
  ZONE_V1, ZONE_V2, ZONE3_HEAD, ZONE3_INNER, ZONE3_TAIL, ZONE3_ANCHOR_LEN, ZONE3_TOTAL,
  V4_CHARS, V4_W, V4_N, V4_ROUNDS, V4_CELL_MOD, V4_TBITS,
  RASTER, MASKS, V4_A, V4_B, V4_SECRET,
  sha256, mix64, structVector64, v3Seed, guardOk, indexOfBytes,
  stampV1, matchesV1, layoutV2, stampV2, matchesV2,
  stampV3, matchesV3,
  stampV4, matchesV4, v4Snapshot,
  TkrSeal,
  selfTest,
};

if (require.main === module) {
  selfTest();
}