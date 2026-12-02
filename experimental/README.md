# 实验性原型

**未移植到引擎**，只用于验证算法思路，可独立运行。

| 文件 | 内容 |
|---|---|
| `ciphers.py` | 培根密码解码（26/24 字母表 × 4 种极性）、多字节 XOR 还原（字节语言模型 + 爬山 + 周期折叠） |
| `model_mixed.pkl` | 字节级 unigram + bigram 模型，64 KB，由规则库文本训练 |
| `test_ciphers.py` | 自测：3 例培根 + 3 例多字节 XOR |

```bash
cd experimental && python3 test_ciphers.py
```

## 为什么在这里

引擎里这两项有问题（培根只检测不解码、多字节 XOR 长度判错），本目录是先行的参考实现。
移植到 Kotlin 的要点写在 `docs/cipher-notes.md`。
