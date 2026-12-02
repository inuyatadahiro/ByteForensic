# ByteForensic — 文件取证与报告防伪算法

两个独立算法组件，从 TKoyu Toolbox v2.4.0（旧名） 中解耦出来，可脱离 Android 单独使用。

| 组件 | 语言 | 作用 |
|---|---|---|
| **TkrGhost** | Node / Kotlin | 把报告正文压成「光栅区」（32×32 块字符），任何一字节改动都会让整块图形变形，用于报告防篡改 |
| **AGST** | Kotlin | 加密边界探测：块统计、lag 自相关、分块标注、异或差分分析，用来定位明文/密文交界与密钥周期 |

## TkrGhost

`tkrghost/tkr_ghost.js`（753 行，无依赖）与 `tkrghost/TkrGhost.kt`（804 行，纯 JVM）逐位等价，
64 位运算在 JS 侧全部用 `BigInt` 精确模拟。

```js
const G = require('./tkrghost/tkr_ghost.js');

const body  = Buffer.from('报告正文…');
const zone  = G.stampV4(body, 1700000000123n);  // 32 行字符画
const err   = G.matchesV4(body, zone);          // null = 未被篡改
const seal  = G.TkrSeal.verify(fileBytes);      // { valid, tailMatch, ghostError, version }

G.selfTest();  // 23 项自检
```

### 版本

| 版本 | 光栅区 | 做法 |
|---|---|---|
| V1 | 64 B | `h[0]` 决定段数（2..5）与填充值，段起点/长度取自哈希字节 |
| V2 | 512 B | `FNV(h)` → `s2`/`s3`，3..10 段，段位置由移位抽取决定，填充取自掩码表 |
| V3 | 518 字 | `seed = mix(SHA256(body), charCount, structVec)`，xorshift64\* 铺 512 字节后映射到 6 档字符，尾部追加 6 字锚点（区/位/值） |
| V4 | 1024 字 | 8×8×8 魔方 → 64 轮随机旋层 + absorb 形成前向保密链 → 挤出 1024 → 置换 → 把 `tBirth` 的 64 bit 写进 64 个 LSB 位置 |

V4 是当前版本；V1–V3 保留用于历史报告复检。

### 密钥

`V4_SECRET`（32 字节）是这套方案**唯一的秘密**：

- 仓库里放的是**演示密钥**，只能用来跑自检和本地实验；
- 生产环境必须自带 secret，通过 `stampV4(body, tBirth, secret)` 传入；
- 一旦生产密钥泄露，任何人都能伪造 V4 戳，防篡改即失效。

## AGST

`agst/` 下 11 个类，约 2,000 行（jadx 反编译产物，是**参考实现**：依赖 App 内的 `EncryptionBoundaryMapper`、
`TextForensics` 等类，不能单独编译，算法结构完整可读）：

```
AgstCore              主流程：probeMode / fingerprint / scanBlocks / transcribe
AgstAnalyzer          分析器入口
AgstScale / AgstResult  刻度与结果模型
FingerprintDatabase   指纹库
BlockStat / ChunkLabel  分块统计与标注
ModeGuess / XorDiffResult / FamilyIndex / FamilyHit  模式猜测与差分结果
```

核心量：块大小 16（AES 对齐）、lag 自相关、峰值检测、块标签、异或差分（共质数步长采样）、
分块熵与显著度。

## 测试

```bash
node tkrghost/tkr_ghost.js          # TkrGhost 自检 23 项
python3 tools/verify_py.py          # Python 独立实现对拍
```

## 已知限制

1. `guardOk` 只认 `0x20..0x7E`，含中文的 body 恒为 `false`——设计如此，不是 bug。
2. App 端其余 96 个类暂未开源。
3. 反编译源码不含原始注释与 gradle 工程壳。

## 相关仓库

| 仓库 | 内容 | 许可 |
|---|---|---|
| [ByteForensic](https://github.com/inuyatadahiro/ByteForensic) | 算法：TkrGhost、AGST | MIT |
| [byteforensic-rules](https://github.com/inuyatadahiro/byteforensic-rules) | 规则库：29 个 YAML（格式 / 密码特征 / 语法 / 溯源） | CC BY-SA 4.0 |

## 许可

代码 MIT，见 [LICENSE](LICENSE)。规则库单独授权，见上表。
