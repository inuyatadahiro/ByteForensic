import ciphers
m = ciphers.Model('model_mixed.pkl')

def enc_bacon(t, alpha=ciphers.A26):
    return ''.join(''.join('b' if (alpha.index(c) >> (4-i)) & 1 else 'a' for i in range(5)) for c in t)

print("培根：")
for t in ("helloworld", "bacon", "forensic"):
    r = ciphers.bacon_candidates(enc_bacon(t))
    hit = [x for x in r if x['text'] == t]
    print(f"  {t:10} → {'✅ ' + str(hit[0]['alphabet']) + ' ' + hit[0]['on'] + '/' + hit[0]['off'] if hit else '❌'}")

print("多字节 XOR：")
for plain, key in [("the quick brown fox jumps over the lazy dog and then runs away", b"hack"),
                   ("ByteForensic offline analysis tool for forensic work", b"\x9f\x01\x7c\x33"),
                   ("哈基米真可爱啊，圆头耄耋太凶了。我也想养一只。", b"\x68\x03")]:
    p = plain.encode(); ct = bytes(x ^ key[i % len(key)] for i, x in enumerate(p))
    _, k, kb, pt = m.crack(ct)
    print(f"  {len(p):3}B key={key.hex():8} → k={k} {kb.hex():10} {'✅' if pt == p else '⚠️'} {pt.decode('utf-8','replace')[:38]}")
