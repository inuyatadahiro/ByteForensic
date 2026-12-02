# ByteForensic

**在本地读懂一个你不认识的二进制文件**：它是什么、从哪来、被谁改过、有没有被加密或隐藏。

纯离线，不联网，不上传。要 AI 解释时才需要联网——`bf-mcp` 把那一步接出去。

---

## 三条原则

| 原则 | 含义 |
|---|---|
| **离线** | 格式识别、密码学分析、报告生成全部在本机完成。核心代码里不允许出现任何出站连接 |
| **可验证** | 报告带 TkrGhost 光栅封印，一个字节的改动就会让整块图形变形。算法公开，任何人可独立复算 |
| **AI 只解释不判定** | 所有机器判定必须可回溯到「规则命中 + 命中字段 + 哈希」。模型负责把链条翻译成人话，不负责下结论 |

---

## 能力

### 已实现

| 能力 | 说明 |
|---|---|
| **格式识别** | 12,697 个唯一格式名、25,368 条注册记录，按魔数 / 偏移 / 结构 / 扩展名四路判定 |
| **来源溯源** | 9,349 条溯源规则：JPEG 生成器特征（3,348）、APK 构建与打包特征（1,621）、编译器与加壳目标（2,040） |
| **文本密码分析** | 编码识别（Base64/Hex/URL/QP）、古典密码（凯撒/维吉尼亚/Atbash/摩斯）、哈希族、字符集与乱码模式 |
| **XOR 还原** | 单字节与流式 XOR。**18 字节以上单键稳定还原**，12 字节降级为候选列表；样本变长后自动切卡方/重合指数，更快也更准 |
| **加密边界探测** | AGST：块统计、lag 自相关、分块标注、异或差分，定位明文/密文交界与密钥周期 |
| **扩散探针** | RSD：黑盒判断私有加密的等效轮数（1/2/3+/充分），直接给出能否用 RK/KPA 打 |
| **容器风险** | ZIP / RAR / 7z / PDF / Phar 结构风险、嵌套深度、可执行载荷 |
| **IV 重用检测** | 同一密钥下 IV 重复导致的可解性 |
| **ECB 透视** | 分组重复与内部结构可视化 |
| **可见水印识别** | 豆包 / 即梦等 AI 生成水印模板匹配 |
| **il2cpp 辅助** | 为 Unity 样本的 dump 与符号恢复提供结构化前置信息 |
| **报告封印** | TkrGhost V4：1024 字符光栅 + 64 bit 时间锚 + 三级复检 |

### 计划中

- 音乐 / 视频 / 图片的 AI 溯源与隐写判别（实验性）
- 多语种密码特征扩展（当前中文权重重，英文待加强）
- V5 签名体系：Ed25519 自签 + 跨报告链

---

## 仓库结构

| 路径 | 内容 |
|---|---|
| `tkrghost/tkr_ghost.js` | TkrGhost JS 实现，753 行，零依赖 |
| `tkrghost/TkrGhost.kt` | TkrGhost Kotlin 实现，804 行，纯 JVM |
| `agst/*.java` | AGST 参考实现，11 类 2,017 行 |
| `rsd/RSD.java` | RSD 扩散探针，360 行 |
| `tools/TK类目录.md` | 引擎类与函数对照表 |
| `experimental/` | 培根与多字节 XOR 的参考实现（未移植） |
| `docs/cipher-notes.md` | 上面两项移植到 Kotlin 的要点 |
| **规则库** | 单独仓库：[byteforensic-rules](https://github.com/inuyatadahiro/byteforensic-rules) |

---

## 快速开始

```bash
git clone https://github.com/inuyatadahiro/ByteForensic
cd ByteForensic
node tkrghost/tkr_ghost.js      # 自检 23 项
```

```js
const G = require('./tkrghost/tkr_ghost.js');

const body = Buffer.from('报告正文…');
const zone = G.stampV4(body, 1700000000123n);  // 32 行字符画
const err  = G.matchesV4(body, zone);          // null = 未被篡改
const seal = G.TkrSeal.verify(bytes);          // { valid, tailMatch, ghostError, version }
```

---

## TkrGhost 版本

| 版本 | 光栅区 | 做法 |
|---|---|---|
| V1 | 64 B | 段数与填充取自哈希首字节 |
| V2 | 512 B | FNV → 移位抽取段位置，掩码填充 |
| V3 | 518 字 | xorshift64\* 铺 512 字节 + 6 字锚点 |
| **V4** | **1024 字** | 8×8×8 魔方 → 64 轮旋层 absorb → 挤出 → 嵌入 64 bit 时间锚 |

### 密钥政策

`V4_SECRET` 是这套方案**唯一的秘密**。仓库里放的是演示密钥，只能跑自检。
生产环境必须自带 secret 并通过 `stampV4(body, tBirth, secret)` 传入——**密钥泄露等于防伪失效**。

---

## 已知边界

1. `guardOk` 只认 `0x20..0x7E`，含中文的 body 恒为 `false`——设计如此。
2. 短的纯英文样本（≤12 字节）单键还原不可靠，频率模型在 10 字母上基本失效。
3. AES / DES / ChaCha20 等现代算法只做**识别**（点名到算法与模式），不承诺破解——密文与随机不可区分是设计目标，没有指纹可寻。
4. 引擎主体（96 个类）尚未开源，本仓库只含 TkrGhost、AGST 与工具。

---

## 许可

代码 MIT。规则库 CC BY-SA 4.0，独立授权。
