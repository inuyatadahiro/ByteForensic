#!/usr/bin/env python3
"""把 TKRX 的密钥流发生器接到 RSD 探针上。

TKRX 是流式构造：只翻转明文 bit，输出只会跟着翻同一个 bit（扩散 = 1 bit，
必然 CRITICAL，没有意义）。真正要看的是「输入的密钥材料改 1 bit，密钥流
变多少」——所以这里把 key 当输入，把 16 字节密钥流当输出。

    python3 tkrx_probe.py /path/to/tkrx_v17.py
"""
import sys
sys.path.insert(0, '/root/workspace')
sys.path.insert(0, '/root/workspace/rsd')

import rsd_probe


def build_encrypt(tkrx, salt, nonce, pre):
    def encrypt(block: bytes) -> bytes:
        d = tkrx.derive_all(block, bytes(32), salt)
        return tkrx._gen_stream(bytes(16), d["flow"], nonce, d["enc"], d["iv"],
                                pre=pre, pres_key=d["pres"], height_key=d["height"])[:16]
    return encrypt


def main(path):
    import importlib.util
    spec = importlib.util.spec_from_file_location("tkrx", path)
    tkrx = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(tkrx)
    salt, nonce, pre = bytes(range(16)), bytes(range(16, 32)), bytes(32)
    r = rsd_probe.measure(build_encrypt(tkrx, salt, nonce, pre), block=16, trials=60)
    print("TKRX 密钥敏感度（密钥改 1 bit → 16 字节密钥流差异）")
    print(rsd_probe.report(r))


if __name__ == "__main__":
    main(sys.argv[1] if len(sys.argv) > 1 else "/root/workspace/tkrx.py")
