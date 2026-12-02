package com.tkoyu.tkrghost

import java.security.MessageDigest

/**
 * ============================================================================
 *  TkrGhost — 报告防伪光栅 / Report Seal Raster  (V1 → V4)
 * ============================================================================
 *
 *  来源：TKoyu Toolbox v2.4.0 的 ReportPackager.TkrGhost，逐行解耦重写。
 *  无 Android 依赖，纯 JVM（只用 java.security.MessageDigest + UTF-8）。
 *  行为与原实现逐位一致：相同 body / tBirth 必然产出相同 zone。
 *
 *  ── 设计意图 ────────────────────────────────────────────────────────────
 *  TkrGhost 不是加密，是「可自证的结构化水印」：
 *
 *    1. 从一个不可预测的种子（SHA-256 / FNV-1a / xorshift）派生一组参数；
 *    2. 用这些参数把一小块固定长度的缓冲区（zone）按「段」涂成光栅；
 *    3. 光栅本身可读（'.', ':', '░', '▒', '▓', '█'），看起来像排版噪声；
 *    4. 复检 = 用同一 body 重算一遍光栅，逐位比对。
 *       改一个字节 → 种子变 → 光栅全变 → 对不上。
 *
 *  因为没有秘密（除了 V4 的 32 字节 secret），它靠的是「body 自身参与派生」：
 *  想伪造一份能通过校验的报告，必须知道原始 body 的精确字节。
 *
 *  ── 四代演进 ────────────────────────────────────────────────────────────
 *   V1  64  B   字节光栅    段起点/长度/填充值全部来自 tailHex 前几字节
 *   V2  512 B   字节光栅    引入 FNV 混合 + charCount + 掩码表（8 种位模式）
 *   V3  518 字符 可见字符光栅 512 光栅 + 6 字锚点，xorshift64* 流
 *   V4  1024 字符 魔方光栅   8×8×8 立方体旋转洗牌 + 置换 + 64 bit LSB 嵌 tBirth
 *
 *  ── 光栅区是怎么形成的（三代各自的方法） ────────────────────────────────
 *   V1：把 tailHex 解成字节 h，取 h[0] 决定「段数」和「填充值」；
 *       循环 segs 次，用 h 的字节算出每段的起点 pos 和长度 len(1..4)；
 *       把 fill（0x00 或 0xFF）写进 zone[pos .. pos+len)，越界回卷。
 *
 *   V2：先算 s1=FNV(h)、s2=(charCount*GOLDEN)^s1、s3=mix(s2,charCount)；
 *       段数 = (s1>>>5)%8+3（3..10 段）；
 *       每段起点 = ((s2 >> ((i*7)%57)) & 511)*3 + i*41，再 %512；
 *       每段长度 = ((s3 >> ((i*11+3)%57)) & 7)+1（1..8）；
 *       填充值 = MASKS[(h[0]>>>5) & 7]，八种位模式让光栅成纹理而非纯色块。
 *
 *   V3：seed = mix(SHA256(body), charCount, structVector64(body))；
 *       xorshift64* 先吐 512 个字节铺满 zone；
 *       再吐 3 个字节决定「锚点落在哪个子区(头64/中256/尾192)、锚点位置、锚点值」；
 *       512 个字节各自映射成 6 档字符（%6），末尾追加 6 字锚点 → 518 字。
 *       每 64 字插一个换行，视觉上是一段「排版噪声」。
 *
 *   V4：seed = SHA256(SHA256(body) || be8(tBirth))；
 *       用 secret 派生 algo(0..3) 与 angle(0..7)；
 *       建 8×8×8 立方体，每格 nextMod(64)；
 *       循环 64 轮：随机选轴(x/y/z)、随机层(0..7)、随机 1..3 个 90° 旋转，
 *                   然后把该轮「对角样本」(cube[i*16], i=0..31) 吸回 PRNG（absorb）；
 *       拆成 1024 个值（每格 ÷8、%8 两个字符），按 angle 的置换重排；
 *       最后把 tBirth 的 64 个 bit 写进 64 个 LSB 位置（tpos 也是 secret 派生的）。
 *
 *  ── 怎么复检 ────────────────────────────────────────────────────────────
 *   matchesV1/V2/V3/V4 都是「重算 + 比对」：
 *     V1/V2  逐字节比较，任何差异 → false
 *     V3     先查字符集（非 RASTER 字符 → FEATURE_STRIPPED）
 *            → 512 字光栅不符 → LAYOUT_MISMATCH
 *            → 6 字锚点不符 → ANCHOR_MISMATCH
 *     V4     先查 1024 字是否都在对应行的字符池里（→ FEATURE_STRIPPED）
 *            → 从 LSB 抽回 tBirth（所以 tBirth 也被保护）
 *            → 用抽回的 tBirth 重算整块 → 不等 → LAYOUT_MISMATCH
 *
 *   guardOk() 是另一层：确保 body 是纯 ASCII、且 threat/risk/scheme
 *   三个关键字段周围 ±24 字节没有混入控制字符 —— 防止往结论字段里塞二进制。
 *
 *  ── 可选：容器层 ────────────────────────────────────────────────────────
 *   文件底部 TkrSeal 给出完整的 pack/verify 流程（MAGIC、[TAIL-HASH]、
 *   [GHOST-V] 标记的位置关系），复检时 zone 就是从这里切出来的。
 */
object TkrGhost {

    // ── 全局常量 ────────────────────────────────────────────────────────────
    const val VERSION = 3                 // 默认标记版本（历史遗留）
    const val V4_VERSION = 4

    const val ZONE_V1 = 64
    const val ZONE_V2 = 512
    const val ZONE3_HEAD = 64
    const val ZONE3_INNER = 256
    const val ZONE3_TAIL = 192
    const val ZONE3_ANCHOR_LEN = 6
    const val ZONE3_TOTAL = 518           // 512 + 6

    const val V4_CHARS = 1024
    const val V4_W = 32
    const val V4_N = 8
    const val V4_ROUNDS = 64
    const val V4_ALGO_VARIANTS = 4
    const val V4_CELL_MOD = 64
    const val V4_TBITS = 64

    private const val FNV_OFF = -3750763034362895579L
    private const val FNV_PRM = 1099511628211L
    private const val GOLDEN = 2654435761L
    private const val GOLDEN64 = -7046029254386353131L
    private const val XS_MUL = 2685821657736338717L
    private const val XS_DEFAULT = GOLDEN64

    /** V3 的可见字符表：'.' ':' '░' '▒' '▓' '█' */
    private val RASTER = charArrayOf('.', ':', '\u2591', '\u2592', '\u2593', '\u2588')
    private val RASTER_SET: Set<Char> = RASTER.toSet()

    /** V2 的八种位模式掩码 */
    private val MASKS = intArrayOf(0, 255, 170, 85, 19, 55, 204, 153)

    /** 需要保持「纯文本」的关键字段 */
    private val GUARD_FIELDS = arrayOf("threat", "risk", "scheme")
    private const val GUARD_WINDOW = 24

    /** V4 偶数行字符池 */
    private val V4_A = charArrayOf(
        '\u2591', '\u2592', '\u2593', '\u2588',
        '\u2580', '\u2584', '\u258C', '\u2590'
    )

    /** V4 奇数行字符池 */
    private val V4_B = charArrayOf(
        '\u259A', '\u259E', '\u2599', '\u259C',
        '\u2598', '\u259D', '\u2596', '\u2597'
    )

    /** V4 主密钥（32 字节）。换成别的值 → 所有 V4 戳全部失效。 */
    // ⚠️ 演示密钥（公开仓库不放生产密钥）。生产请通过参数传入自己的 32 字节 secret。
    val V4_SECRET: ByteArray = byteArrayOf(243, 7, 69, 52, 169, 251, 244, 50, 142, 161, 156, 87, 33, 81, 118, 99, 74, 196, 135, 79, 89, 134, 96, 49, 71, 111, 125, 233, 169, 35, 6, 249)

    // ── 小工具 ──────────────────────────────────────────────────────────────

    private fun sha256(vararg parts: ByteArray): ByteArray {
        val md = MessageDigest.getInstance("SHA-256")
        for (p in parts) md.update(p)
        return md.digest()
    }

    private fun be8(v: Long): ByteArray {
        val b = ByteArray(8)
        for (i in 0 until 8) b[i] = ((v ushr ((7 - i) * 8)) and 255).toByte()
        return b
    }

    private fun hexToBytes(hex: String): ByteArray {
        val out = ByteArray(hex.length / 2)
        for (i in out.indices) out[i] = hex.substring(i * 2, i * 2 + 2).toInt(16).toByte()
        return out
    }

    private fun toHex(b: ByteArray): String {
        val sb = StringBuilder(b.size * 2)
        for (x in b) sb.append(String.format("%02x", x))
        return sb.toString()
    }

    /** FNV-1a over min(8, h.size) bytes —— 只吃前 8 字节 */
    private fun mix64(h: ByteArray): Long {
        var acc = FNV_OFF
        val n = if (h.size < 8) h.size else 8
        for (i in 0 until n) {
            acc = ((h[i].toInt() and 255).toLong() xor acc) * FNV_PRM
        }
        return acc
    }

    private fun pad8(b: ByteArray): ByteArray =
        if (b.size >= 8) b else b + ByteArray(8 - b.size)

    // ══════════════════════════════════════════════════════════════════════
    //  V1 — 64 字节光栅
    // ══════════════════════════════════════════════════════════════════════

    /**
     * V1 光栅：段数 2..5，段长 1..4，填充值 0x00 或 0xFF。
     * 段位置 = (h[(i*2)%n] + i*17) % 64
     * 段长度 = (h[(i*2+1)%n] & 3) + 1
     */
    fun stampV1(tailHex: String): ByteArray {
        val h = hexToBytes(tailHex)
        val zone = ByteArray(ZONE_V1)
        if (h.isEmpty()) return zone
        val v0 = h[0].toInt() and 255
        val fill = if ((v0 and 1) != 1) 0xFF.toByte() else 0x00.toByte()
        val segs = (v0 shr 6) + 2
        for (i in 0 until segs) {
            val pos = ((h[(i * 2) % h.size].toInt() and 255) + i * 17) % ZONE_V1
            val len = (h[(i * 2 + 1) % h.size].toInt() and 3) + 1
            for (k in 0 until len) zone[(pos + k) % ZONE_V1] = fill
        }
        return zone
    }

    fun matchesV1(tailHex: String, zone: ByteArray): Boolean {
        if (zone.size < ZONE_V1 || tailHex.length < 4) return false
        val expect = stampV1(tailHex)
        for (i in 0 until ZONE_V1) if (zone[i] != expect[i]) return false
        return true
    }

    // ══════════════════════════════════════════════════════════════════════
    //  V2 — 512 字节光栅（带掩码表）
    // ══════════════════════════════════════════════════════════════════════

    data class Layout(
        val zone: Int,
        val mask: Byte,
        val count: Int,
        val start: IntArray,
        val len: IntArray
    )

    fun layoutV2(tailHex: String, charCount: Int): Layout {
        val h = hexToBytes(tailHex)
        val s1 = mix64(h)
        val s2 = ((charCount.toLong() * GOLDEN) xor s1) and Long.MAX_VALUE
        val s3 = Long.MAX_VALUE and (((s2 ushr 29) xor s2) xor (charCount.toLong() shl 7))
        val mask = MASKS[((h[0].toInt() and 255) ushr 5) % MASKS.size].toByte()
        val count = ((s1 ushr 5) % 8).toInt() + 3
        val start = IntArray(count) { i ->
            ((((s2 ushr ((i * 7) % 57)).toInt() and 511) * 3) + i * 41) % ZONE_V2
        }
        val len = IntArray(count) { i ->
            ((s3 ushr (((i * 11) + 3) % 57)).toInt() and 7) + 1
        }
        return Layout(ZONE_V2, mask, count, start, len)
    }

    fun stampV2(tailHex: String, charCount: Int): ByteArray {
        val L = layoutV2(tailHex, charCount)
        val zone = ByteArray(L.zone)
        for (i in 0 until L.count) {
            val len = L.len[i]
            for (k in 0 until len) zone[(L.start[i] + k) % L.zone] = L.mask
        }
        return zone
    }

    fun matchesV2(tailHex: String, charCount: Int, zone: ByteArray): Boolean {
        if (zone.size < ZONE_V2 || tailHex.length < 4) return false
        val expect = stampV2(tailHex, charCount)
        for (i in 0 until ZONE_V2) if (zone[i] != expect[i]) return false
        return true
    }

    // ══════════════════════════════════════════════════════════════════════
    //  V3 — 518 字符可见光栅 + 6 字锚点
    // ══════════════════════════════════════════════════════════════════════

    /** xorshift64*（13/7/17 之外的那组移位：12/25/27） */
    private class XsPrng(seed: Long) {
        private var s: Long = if (seed == 0L) XS_DEFAULT else seed

        fun nextByte(): Int {
            var x = s
            x = x xor (x ushr 12)
            x = x xor (x shl 25)
            x = x xor (x ushr 27)
            s = x
            return ((x * XS_MUL) and 255L).toInt()
        }
    }

    /** 头 8 + 尾 8 + 中 8，三段 FNV 累积 */
    private fun structVector64(body: ByteArray): Long {
        if (body.isEmpty()) return 0L
        val n = body.size
        val mid = (n / 2) - 4
        val chunks = listOf(
            pad8(body.copyOfRange(0, minOf(8, n))),
            pad8(body.copyOfRange(maxOf(0, n - 8), n)),
            pad8(body.copyOfRange(maxOf(0, mid), minOf(n, maxOf(0, mid) + 8)))
        )
        var acc = FNV_OFF
        for (chunk in chunks) {
            for (b in chunk) acc = ((b.toInt() and 255).toLong() xor acc) * FNV_PRM
        }
        return acc
    }

    private fun v3Seed(body: ByteArray, charCount: Int): Long {
        val rawHash = sha256(body)
        val s1 = mix64(rawHash)
        val s2 = (charCount.toLong() * XS_DEFAULT) xor s1
        val svec = structVector64(body)
        return ((s2 ushr 29) xor s2) xor (svec shl 7)
    }

    /** 512 光栅 + 6 字锚点，每 64 字一个换行 */
    fun stampV3(body: ByteArray, charCount: Int): ByteArray {
        val seed = v3Seed(body, charCount)
        val prng = XsPrng(seed)

        val zone = ByteArray(512) { prng.nextByte().toByte() }

        val base = RASTER.size
        val az = prng.nextByte() % 3
        val pick = prng.nextByte()
        val span = when (az) {
            0 -> ZONE3_HEAD
            1 -> ZONE3_INNER
            else -> ZONE3_TAIL
        }
        val ap = pick % span
        val av = prng.nextByte()

        val anchor = StringBuilder(ZONE3_ANCHOR_LEN)
        anchor.append(RASTER[az % base])
        var p = ap
        repeat(4) {
            anchor.append(RASTER[p % base])
            p /= base
        }
        anchor.append(RASTER[av % base])

        val maskChars = StringBuilder(512)
        for (b in zone) maskChars.append(RASTER[(b.toInt() and 255) % base])

        val full = maskChars.toString() + anchor.toString()
        return full.chunked(64).joinToString("\n").toByteArray(Charsets.UTF_8)
    }

    /**
     * 复检 V3。
     * @return null 表示通过，否则返回错误码：FEATURE_STRIPPED / LAYOUT_MISMATCH / ANCHOR_MISMATCH
     */
    fun matchesV3(body: ByteArray, charCount: Int, zoneStr: String): String? {
        for (ch in zoneStr) if (ch !in RASTER_SET) return "FEATURE_STRIPPED"
        if (zoneStr.length < ZONE3_TOTAL) return "FEATURE_STRIPPED"

        val expected = String(stampV3(body, charCount), Charsets.UTF_8)
            .filter { it != '\n' && it != '\r' }

        val zoneLen = ZONE3_TOTAL - ZONE3_ANCHOR_LEN   // 512
        if (zoneStr.substring(0, zoneLen) != expected.substring(0, zoneLen)) {
            return "LAYOUT_MISMATCH"
        }
        if (zoneStr.substring(zoneLen, ZONE3_TOTAL) != expected.substring(zoneLen, ZONE3_TOTAL)) {
            return "ANCHOR_MISMATCH"
        }
        return null
    }

    /**
     * body 结构守卫：全 ASCII 可打印，且 threat/risk/scheme 周围 ±24 字节干净。
     * 防的是「往结论字段里塞二进制来骗过文本比对」。
     */
    fun guardOk(body: ByteArray, window: Int = GUARD_WINDOW): Boolean {
        fun printable(c: Int) = (c in 0x20..0x7E) || c == 9 || c == 10 || c == 13

        for (b in body) {
            val c = b.toInt() and 255
            if (!printable(c) || c == 255 || c == 254) return false
        }
        for (field in GUARD_FIELDS) {
            val needle = field.toByteArray(Charsets.UTF_8)
            var idx = indexOf(body, needle, 0)
            while (idx >= 0) {
                val lo = maxOf(0, idx - window)
                val hi = minOf(body.size, idx + needle.size + window)
                for (i in lo until hi) {
                    val c = body[i].toInt() and 255
                    if (!printable(c) || c == 255 || c == 254) return false
                }
                idx = indexOf(body, needle, idx + 1)
            }
        }
        return true
    }

    private fun indexOf(hay: ByteArray, needle: ByteArray, from: Int): Int {
        if (needle.isEmpty() || hay.size < needle.size) return -1
        val last = hay.size - needle.size
        var i = from
        if (i > last) return -1
        while (i <= last) {
            var j = 0
            while (j < needle.size && hay[i + j] == needle[j]) j++
            if (j == needle.size) return i
            i++
        }
        return -1
    }

    // ══════════════════════════════════════════════════════════════════════
    //  V4 — 1024 字符魔方光栅 + 64 bit LSB
    // ══════════════════════════════════════════════════════════════════════

    /** 计数器模式 SHA-256 流（secret 可 absorb，形成前向保密链） */
    private class V4Prng(seed32: ByteArray) {
        private var s: ByteArray = seed32.copyOf()
        private var ctr: Long = 0
        private var buf: ByteArray = ByteArray(0)

        private fun fill(n: Int) {
            while (buf.size < n) {
                val md = MessageDigest.getInstance("SHA-256")
                md.update(s)
                md.update(be8(ctr))
                buf += md.digest()
                ctr++
            }
        }

        fun nextBytes(n: Int): ByteArray {
            fill(n)
            val out = buf.copyOfRange(0, n)
            buf = buf.copyOfRange(n, buf.size)
            return out
        }

        fun nextMod(m: Int): Int {
            val b = nextBytes(4)
            val u = ((b[0].toInt() and 255).toLong() shl 24) or
                ((b[1].toInt() and 255).toLong() shl 16) or
                ((b[2].toInt() and 255).toLong() shl 8) or
                (b[3].toInt() and 255).toLong()
            return (u % m).toInt()
        }

        fun absorb(data: ByteArray) {
            val md = MessageDigest.getInstance("SHA-256")
            md.update(s)
            md.update(data)
            s = md.digest()
            ctr = 0
            buf = ByteArray(0)
        }
    }

    private val v4PermCache = arrayOfNulls<IntArray>(8)
    private val v4TposCache = HashMap<String, IntArray>()

    private fun v4DeriveSeed(body: ByteArray, tBirth: Long): ByteArray =
        sha256(sha256(body), be8(tBirth))

    private fun v4DeriveAlgo(secret: ByteArray): Int =
        (sha256("algo".toByteArray(), secret)[0].toInt() and 255) % V4_ALGO_VARIANTS

    private fun v4DeriveCamera(secret: ByteArray, tBirth: Long): Int =
        sha256(secret.copyOfRange(8, 24), be8(tBirth))[0].toInt() and 255 and 7

    /** 64 个 LSB 位置（在 1024 个字符里），来自 secret */
    private fun v4DeriveTpos(secret: ByteArray): IntArray {
        val prng = V4Prng(sha256("tpos".toByteArray(), secret))
        val perm = IntArray(V4_CHARS) { it }
        for (i in 0 until 64) {
            val j = prng.nextMod(V4_CHARS - i) + i
            val t = perm[i]; perm[i] = perm[j]; perm[j] = t
        }
        return perm.copyOfRange(0, 64)
    }

    private fun v4Tpos(secret: ByteArray): IntArray {
        val key = toHex(secret)
        return v4TposCache.getOrPut(key) { v4DeriveTpos(secret) }
    }

    /** angle 对应的 1024 全排列（缓存在 v4PermCache） */
    private fun v4Perm(angle: Int): IntArray {
        v4PermCache[angle]?.let { return it }
        val prng = V4Prng(sha256("perm".toByteArray(), byteArrayOf(angle.toByte())))
        val p = IntArray(V4_CHARS) { it }
        for (i in V4_CHARS - 1 downTo 1) {
            val j = prng.nextMod(i + 1)
            val t = p[i]; p[i] = p[j]; p[j] = t
        }
        v4PermCache[angle] = p
        return p
    }

    /** 512 格，每格 0..63 */
    private fun v4BuildCube(prng: V4Prng): IntArray =
        IntArray(512) { prng.nextMod(V4_CELL_MOD) }

    /**
     * 绕 axis 轴、第 layer 层，旋转 quarter×90°。
     * 索引约定：idx(x,y,z) = x*64 + y*8 + z
     */
    private fun v4RotateLayer(cube: IntArray, axis: Int, layer: Int, quarter: Int): IntArray {
        val q = quarter % 4
        if (q == 0) return cube
        val out = cube.copyOf()

        fun rot2(a0: Int, b0: Int): Pair<Int, Int> {
            var a = a0
            var b = b0
            repeat(q) {
                val t = 7 - b
                b = a
                a = t
            }
            return a to b
        }

        when (axis) {
            0 -> { // 绕 x 轴：固定 x=layer，在 (y,z) 平面转
                for (y in 0 until 8) {
                    for (z in 0 until 8) {
                        val (yy, zz) = rot2(y, z)
                        out[y * 8 + layer * 64 + z] = cube[yy * 8 + layer * 64 + zz]
                    }
                }
            }
            1 -> { // 绕 y 轴：固定 y=layer，在 (x,z) 平面转
                for (x in 0 until 8) {
                    for (z in 0 until 8) {
                        val (xx, zz) = rot2(x, z)
                        out[x * 64 + layer * 8 + z] = cube[xx * 64 + layer * 8 + zz]
                    }
                }
            }
            else -> { // 绕 z 轴：固定 z=layer，在 (x,y) 平面转
                for (x in 0 until 8) {
                    for (y in 0 until 8) {
                        val (xx, yy) = rot2(x, y)
                        out[x * 64 + y * 8 + layer] = cube[xx * 64 + yy * 8 + layer]
                    }
                }
            }
        }
        return out
    }

    /** 每格拆成 (÷8, %8) 两个值 → 1024，再按 angle 置换 */
    private fun v4Squeeze(cube: IntArray, angle: Int): ByteArray {
        val vals = ByteArray(V4_CHARS)
        for (i in cube.indices) {
            vals[i * 2] = (cube[i] / 8).toByte()
            vals[i * 2 + 1] = (cube[i] % 8).toByte()
        }
        val perm = v4Perm(angle)
        return ByteArray(V4_CHARS) { i -> vals[perm[i]] }
    }

    /** 把 tBirth 的 64 个 bit 写进 tpos 指定位置的 LSB */
    private fun v4EmbedTbirth(base: ByteArray, tBirth: Long, tpos: IntArray): ByteArray {
        val out = base.copyOf()
        for (k in 0 until V4_TBITS) {
            val bit = ((tBirth ushr k) and 1L).toInt()
            val p = tpos[k]
            if ((out[p].toInt() and 1) != bit) out[p] = (out[p].toInt() xor 1).toByte()
        }
        return out
    }

    private fun v4ExtractTbirth(matrix: ByteArray, tpos: IntArray): Long {
        var t = 0L
        for (k in 0 until V4_TBITS) {
            t = t or (((matrix[tpos[k]].toInt() and 1).toLong()) shl k)
        }
        return t
    }

    /**
     * 魔方主循环：建方块 → 64 轮「旋层 + 吸血」→ 挤出 1024。
     * 吸血（absorb）让每一轮的结果污染 PRNG 状态，所以整块有雪崩性。
     */
    private fun v4GenerateBase(body: ByteArray, tBirth: Long, secret: ByteArray): ByteArray {
        val seed = v4DeriveSeed(body, tBirth)
        val algo = v4DeriveAlgo(secret)
        val angle = v4DeriveCamera(secret, tBirth)

        val prng = V4Prng(seed + byteArrayOf(algo.toByte()))
        var cube = v4BuildCube(prng)

        repeat(V4_ROUNDS) {
            cube = v4RotateLayer(cube, prng.nextMod(3), prng.nextMod(8), prng.nextMod(3) + 1)
            val col = ByteArray(V4_W) { i -> (cube[i * 16] and 255).toByte() }
            prng.absorb(col)
        }
        return v4Squeeze(cube, angle)
    }

    private fun v4Generate(body: ByteArray, tBirth: Long, secret: ByteArray): ByteArray =
        v4EmbedTbirth(v4GenerateBase(body, tBirth, secret), tBirth, v4Tpos(secret))

    /** 生成 32 行 × 32 字符的可见光栅（行间 \n，共 1055 字符） */
    fun stampV4(body: ByteArray, tBirth: Long, secret: ByteArray = V4_SECRET): ByteArray {
        val matrix = v4Generate(body, tBirth, secret)
        val sb = StringBuilder(V4_CHARS + V4_W)
        for (r in 0 until V4_W) {
            val pool = if (r % 2 == 0) V4_A else V4_B
            for (c in 0 until V4_W) {
                sb.append(pool[matrix[r * V4_W + c].toInt() and 255])
            }
            if (r < V4_W - 1) sb.append('\n')
        }
        return sb.toString().toByteArray(Charsets.UTF_8)
    }

    fun stampV4String(body: ByteArray, tBirth: Long, secret: ByteArray = V4_SECRET): String =
        String(stampV4(body, tBirth, secret), Charsets.UTF_8)

    /**
     * 复检 V4。zoneStr 是去掉换行后的 1024 字符。
     * @return null 通过；否则 FEATURE_STRIPPED / LAYOUT_MISMATCH
     */
    fun matchesV4(body: ByteArray, zoneStr: String, secret: ByteArray = V4_SECRET): String? {
        if (zoneStr.length < V4_CHARS) return "FEATURE_STRIPPED"

        val matrix = ByteArray(V4_CHARS)
        for (i in 0 until V4_CHARS) {
            val pool = if ((i / V4_W) % 2 == 0) V4_A else V4_B
            val idx = pool.indexOf(zoneStr[i])
            if (idx < 0) return "FEATURE_STRIPPED"
            matrix[i] = idx.toByte()
        }

        val tpos = v4Tpos(secret)
        val tExtract = v4ExtractTbirth(matrix, tpos)
        val base = v4GenerateBase(body, tExtract, secret)
        val expected = v4EmbedTbirth(base, tExtract, tpos)

        for (i in 0 until V4_CHARS) if (expected[i] != matrix[i]) return "LAYOUT_MISMATCH"
        return null
    }

    /** 调试：把 V4 的派生参数一次性 dump 出来（不进生产链路） */
    fun v4Snapshot(body: ByteArray, tBirth: Long, secret: ByteArray = V4_SECRET): Map<String, Any> {
        val seed = v4DeriveSeed(body, tBirth)
        val algo = v4DeriveAlgo(secret)
        val angle = v4DeriveCamera(secret, tBirth)
        val tpos = v4Tpos(secret)
        val base = v4GenerateBase(body, tBirth, secret)
        val matrix = v4EmbedTbirth(base, tBirth, tpos)
        return linkedMapOf(
            "seed" to toHex(seed),
            "algo" to algo,
            "angle" to angle,
            "tpos" to tpos.toList(),
            "extractedTbirth" to v4ExtractTbirth(matrix, tpos),
            "inputTbirth" to tBirth,
            "matrixHash" to toHex(sha256(matrix))
        )
    }
}

/**
 * ============================================================================
 *  TkrSeal — 容器层（pack / verify）
 * ============================================================================
 *  TkrGhost 的 zone 不是悬空的，它被塞在报告文件的固定位置：
 *
 *  ┌────────────────────────────────────────────────────────────┐
 *  │ 0x89 'B' 'E' 'F' 0D 0A 1A 0A        ← MAGIC (8B)           │
 *  │ [BEF-HEADER] TKoyu Forensic Report v{ver}\n                 │
 *  │ [SHA256-SAMPLE] {sha or N/A}\n                              │
 *  │ [CHAIN-OF-CUSTODY] {time}\n                                 │
 *  │ [ANALYSIS-DATA]\n                                           │
 *  │ { "…": …, "report_text": "…" }\n    ← ── body 到此为止 ──  │
 *  │ [TAIL-HASH] {sha256(body)}\n        ← 尾部自证               │
 *  │ [GHOST-V] 4\n                       ← 版本标记               │
 *  │ <1055 字符的 V4 光栅>               ← zone 从这里开始       │
 *  └────────────────────────────────────────────────────────────┘
 *
 *  注意：[TAIL-HASH] 算的是 body（MAGIC + 头部 + ANALYSIS），
 *  而 V4 的 zone 也是对同一个 body 派生 —— 两者互不覆盖，形成双重自证。
 *
 *  历史版本（V1/V2/V3）的 zone 长度分别是 64 / 512 / 518，
 *  且用 charCount（body 去掉 MAGIC 后的 UTF-16 字符数）参与派生。
 */
object TkrSeal {

    val MAGIC = byteArrayOf(-119, 66, 69, 70, 13, 10, 26, 10)      // \x89BEF\r\n\x1a\n
    val CIPHER_MAGIC = byteArrayOf(-119, 66, 69, 67, 13, 10, 26, 10) // \x89BEC\r\n\x1a\n

    const val HEADER_PREFIX = "[BEF-HEADER]"
    const val HEAD_TAG8 = "[BEF-HEA"
    const val TAIL_TAG = "[TAIL-HASH]"
    const val TXT_HEADER_PREFIX = "[BEF-HEADER-TXT]"
    const val TXT_BODY_SEP = "---- BYTEFORENSIC REPORT BODY ----"
    const val GHOST_TAG = "[GHOST-V] "
    const val GHOST_VERSION = 4

    fun sha256Hex(data: ByteArray): String {
        val d = MessageDigest.getInstance("SHA-256").digest(data)
        val sb = StringBuilder(d.size * 2)
        for (b in d) sb.append(String.format("%02x", b))
        return sb.toString()
    }

    data class Seal(val bytes: ByteArray, val tailHash: String, val ghostZone: String)

    /**
     * 打包：生成 body → 算 tailHash → 追加 [TAIL-HASH] → 写版本标记 → 贴 V4 光栅。
     * @param charCount 用于 V2/V3 派生；V4 不需要，传 0 即可。
     */
    fun pack(
        reportText: String,
        analysisJson: String?,
        sampleSha256: String,
        chainTime: String,
        generatorVersion: String,
        tBirth: Long,
        secret: ByteArray = TkrGhost.V4_SECRET
    ): Seal {
        val header = buildString {
            append(HEADER_PREFIX).append(" TKoyu Forensic Report v").append(generatorVersion).append('\n')
            append("[SHA256-SAMPLE] ").append(if (sampleSha256.isBlank()) "N/A" else sampleSha256).append('\n')
            append("[CHAIN-OF-CUSTODY] ").append(chainTime).append('\n')
            append("[ANALYSIS-DATA]\n")
            append(buildAnalysisJson(reportText, analysisJson)).append('\n')
        }
        val body = MAGIC + header.toByteArray(Charsets.UTF_8)
        val tail = sha256Hex(body)

        val ghostZone = TkrGhost.stampV4String(body, tBirth, secret)

        var full = body
        full += ("$TAIL_TAG $tail\n").toByteArray(Charsets.UTF_8)
        full += ("$GHOST_TAG$GHOST_VERSION\n").toByteArray(Charsets.UTF_8)
        full += ghostZone.toByteArray(Charsets.UTF_8)

        return Seal(full, tail, ghostZone)
    }

    private fun buildAnalysisJson(reportText: String, analysisJson: String?): String {
        val esc = reportText
            .replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\n", "\\n")
            .replace("\r", "")
            .replace("\t", "\\t")
        val core = analysisJson?.trim()?.removePrefix("{")?.removeSuffix("}")?.trim()
        val sb = StringBuilder()
        sb.append("{\n")
        if (!core.isNullOrBlank()) sb.append(core).append(",\n")
        sb.append("\"report_text\": \"").append(esc).append("\"\n}")
        return sb.toString()
    }

    data class VerifyResult(
        val isSealedReport: Boolean,
        val tailMatch: Boolean?,
        val ghostError: String?,
        val guardOk: Boolean?,
        val version: Int?
    ) {
        val valid: Boolean get() = isSealedReport && tailMatch == true && ghostError == null
    }

    /**
     * 复检：定位 → 校 tail → 切 zone → 调对应版本的 matches。
     */
    fun verify(bytes: ByteArray, secret: ByteArray = TkrGhost.V4_SECRET): VerifyResult {
        val text = String(bytes, Charsets.UTF_8)
        if (!text.startsWith(HEADER_PREFIX) && !bytes.startsWithPrefix(MAGIC)) {
            return VerifyResult(false, null, null, null, null)
        }

        // 1) 尾部自证
        val tailIdx = text.indexOf(TAIL_TAG)
        val ghostIdx = text.indexOf(GHOST_TAG)
        val tailMatch: Boolean? = if (tailIdx >= 0) {
            val start = tailIdx + TAIL_TAG.length + 1
            val nl = text.indexOf('\n', start)
            val claimed = if (nl > start) text.substring(start, nl).trim() else ""
            // body 截止到 [TAIL-HASH] 之前（去掉尾部换行）
            val bodyEnd = text.lastIndexOf('\n', tailIdx).let { if (it < 0) tailIdx else it }
            val body = text.substring(0, bodyEnd).toByteArray(Charsets.UTF_8)
            claimed.isNotEmpty() && claimed == sha256Hex(body)
        } else null

        if (ghostIdx < 0) return VerifyResult(true, tailMatch, "FEATURE_STRIPPED", null, null)

        // 2) 版本
        val vTagEnd = text.indexOf('\n', ghostIdx).let { if (it < 0) text.length else it }
        val vStr = text.substring(ghostIdx + GHOST_TAG.length, vTagEnd).trim()
        val version = vStr.toIntOrNull() ?: 1

        // 3) zone（去掉换行）
        val zoneRaw = text.substring(vTagEnd).filter { it != '\n' && it != '\r' }
        val body = text.substring(0, ghostIdx).toByteArray(Charsets.UTF_8)
        val charCount = String(body.copyOfRange(if (body.startsWithPrefix(MAGIC)) MAGIC.size else 0, body.size), Charsets.UTF_8).length

        val ghostError: String? = when {
            version >= 4 -> {
                if (zoneRaw.length < TkrGhost.V4_CHARS) "FEATURE_STRIPPED"
                else TkrGhost.matchesV4(body, zoneRaw.substring(0, TkrGhost.V4_CHARS), secret)
            }
            version == 3 -> TkrGhost.matchesV3(body, charCount, zoneRaw.take(TkrGhost.ZONE3_TOTAL))
            version == 2 -> {
                val z = zoneRaw.take(TkrGhost.ZONE_V2).toByteArray(Charsets.ISO_8859_1)
                if (TkrGhost.matchesV2(sha256Hex(body), charCount, z)) null else "LAYOUT_MISMATCH"
            }
            else -> {
                val z = zoneRaw.take(TkrGhost.ZONE_V1).toByteArray(Charsets.ISO_8859_1)
                if (TkrGhost.matchesV1(sha256Hex(body), z)) null else "LAYOUT_MISMATCH"
            }
        }

        return VerifyResult(true, tailMatch, ghostError, TkrGhost.guardOk(body), version)
    }

    private fun ByteArray.startsWithPrefix(p: ByteArray): Boolean {
        if (size < p.size) return false
        for (i in p.indices) if (this[i] != p[i]) return false
        return true
    }
}