#!/usr/bin/env python3
"""RSD 扩散探针（独立实现）

把 encrypt 当黑盒：翻转输入 1 bit，看输出的汉明距离离"理想随机"有多远。

理想值：n 位输出，翻转 1 bit 后每个输出位应独立地以 0.5 概率改变 → 均值 n/2。
判据用 z 分数，分档沿用引擎：

    |dev| > 50   CRITICAL   近零扩散（流密码/无置换/1 轮级）
    |dev| > 20   WEAK       ≈2 轮级，RK/KPA/字典有戏
    |dev| > 5    MEDIUM     ≈3 轮级，统计攻击可试
    else         STRONG     3 轮以上等效

用法：
    from rsd_probe import measure, report
    print(report(measure(my_encrypt)))
"""
import random
import statistics


def _hamming(a: bytes, b: bytes) -> int:
    return sum(bin(x ^ y).count("1") for x, y in zip(a, b))


def measure(encrypt, block: int = 16, trials: int = 200, rng=None):
    """encrypt(bytes) -> bytes；返回每个输入块翻转 1 bit 后的输出差异统计。"""
    rng = rng or random.Random(0xC0FFEE)
    diffs = []
    for _ in range(trials):
        pt = bytes(rng.randrange(256) for _ in range(block))
        bit = rng.randrange(block * 8)
        bad = bytearray(pt)
        bad[bit // 8] ^= 1 << (bit % 8)
        try:
            a, b = encrypt(pt), encrypt(bytes(bad))
        except Exception:
            continue
        if len(a) != len(b):
            continue
        diffs.append(_hamming(a, b))
    if len(diffs) < 8:
        return {"grade": "样本不足", "trials": len(diffs)}

    n = block * 8
    mean = statistics.fmean(diffs)
    sd = statistics.pstdev(diffs)
    ideal = n / 2
    # 二项分布的标准差；样本均值的标准误
    sem = (n * 0.25) ** 0.5 / max(1, len(diffs)) ** 0.5
    dev = (mean - ideal) / sem if sem else 0.0
    if dev > 50:
        grade, hint = "CRITICAL", "近零扩散（流密码/无置换/1 轮级）"
    elif dev > 20:
        grade, hint = "WEAK", "≈2 轮级：RK、已知明文、字典恢复有戏"
    elif dev > 5:
        grade, hint = "MEDIUM", "≈3 轮级：更精细的统计攻击可尝试"
    else:
        grade, hint = "STRONG", "3 轮以上等效，黑盒统计不可细分"
    return {"grade": grade, "hint": hint, "dev": dev, "mean_hamming": mean,
            "ideal": ideal, "sd": sd, "trials": len(diffs), "bits": n}


def report(r):
    if r.get("grade") == "样本不足":
        return "样本不足"
    return (f"{r['grade']}  dev={r['dev']:+.1f}  "
            f"汉明均值 {r['mean_hamming']:.1f}/{r['ideal']:.0f} bit  "
            f"(σ={r['sd']:.1f}, n={r['trials']})\n  → {r['hint']}")
