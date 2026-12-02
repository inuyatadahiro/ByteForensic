const G = require(require('path').join(__dirname, '..', '03_独立模块', 'tkr_ghost.js'));
const body = Buffer.from('TKoyu test body 1234567890abcdef', 'utf8');
const tailHex = G.sha256(body).toString('hex');
const tBirth = 1700000000123n;

const z1 = G.stampV1(tailHex);
const z2 = G.stampV2(tailHex, body.length);
const z3 = String(G.stampV3(body, body.length)).replace(/[\r\n]/g, '');
const snap = G.v4Snapshot(body, tBirth);

console.log(JSON.stringify({
  bodyHex: body.toString('hex'),
  tailHex,
  charCount: body.length,
  v1: z1.toString('hex'),
  v2: z2.toString('hex'),
  v3: z3,
  v4seed: snap.seed,
  v4algo: snap.algo,
  v4angle: snap.angle,
  v4tpos: snap.tpos,
}, null, 2));