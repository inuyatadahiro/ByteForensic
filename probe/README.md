# RSD 探针（可运行版）

`rsd/RSD.java` 是反编译的参考实现，依赖 App 内的类，不能单独编译。
这里是同一套判据的独立 Python 实现，可以拿任意 encrypt 函数去测。

```bash
python3 tkrx_probe.py /path/to/tkrx_v17.py
```

流密码的注意事项见 `rsd_probe.py` 的 docstring：不能测明文 bit，要测密钥敏感度。
