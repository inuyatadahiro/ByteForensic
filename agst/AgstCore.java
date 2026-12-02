package com.example.tkoyu.engine.agst;

import com.example.tkoyu.engine.EncryptionBoundaryMapper;
import com.example.tkoyu.engine.TextForensics;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: AgstCore.kt */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0013\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001HB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J\"\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u0005J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0005J\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001d2\u0006\u0010\u001e\u001a\u00020\u0018J\u0018\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005J \u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u00102\b\b\u0002\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005J\u001a\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001d2\u0006\u0010\u001e\u001a\u00020\u0018J \u0010)\u001a\u0004\u0018\u00010 2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0018J(\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010\u0019\u001a\u00020\u001a2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000500J\u001c\u00101\u001a\u00020 2\f\u00102\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010\u0015\u001a\u00020\u0005J \u00109\u001a\u00020:2\u0006\u0010%\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\u00052\b\b\u0002\u0010<\u001a\u00020\u0005J6\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040-0-2\u0006\u0010%\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\u00052\b\b\u0002\u0010<\u001a\u00020\u00052\b\b\u0002\u0010>\u001a\u00020\u0005J\u0018\u0010?\u001a\u0002042\u0006\u0010@\u001a\u00020\u00182\u0006\u0010A\u001a\u00020\u0005H\u0002J\u000e\u0010B\u001a\u00020\r2\u0006\u0010C\u001a\u00020:J\u0010\u0010D\u001a\u0004\u0018\u00010E2\u0006\u0010%\u001a\u00020\u0010J4\u0010F\u001a\u00020G2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000204X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000204X\u0086T¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/example/tkoyu/engine/agst/AgstCore;", "", "<init>", "()V", "AES_BLOCK", "", "DEFAULT_MAX_K", "DEFAULT_MAX_BLOCKS", "PERIODIC_THRESHOLD", "HEADER_CAP", "probeMode", "Lcom/example/tkoyu/engine/agst/ModeGuess;", "size", "", "fingerprint", "block", "", "scanBlocks", "Lcom/example/tkoyu/engine/agst/AgstCore$ScanData;", "input", "Ljava/io/InputStream;", "blockSize", "maxBlocks", "lagAutocorr", "", "fps", "", "kMax", "detectPeak", "Lkotlin/Pair;", "ac", "aliasHint", "", "peakLag", "DUAL_CHANNEL_MAX_BYTES", "WINDOW_DATA_LIMIT", "windowAutocorr", "data", "wsize", "kMaxBytes", "windowPeak", "dualChannel", "blockPeakLag", "winAc", "labelChunks", "", "Lcom/example/tkoyu/engine/agst/BlockStat;", "counts", "", "summarize", "blocks", "DIFF_STRUCTURAL_THRESHOLD", "", "DIFF_BONE_THRESHOLD", "XOR_SAMPLE_BLOCKS", "DIFF_COPRIME_STRIDE", "ALIAS_MARGIN", "diffProfile", "", "kLen", "stride", "diffMap", "rows", "shannonOf", "freq", "total", "profileSignature", "profile", "xorDiffAnalysis", "Lcom/example/tkoyu/engine/agst/XorDiffResult;", "transcribe", "Lcom/example/tkoyu/engine/agst/AgstResult;", "ScanData", "app"}, k = TextForensics.XorTuning.EN_MIN_SPACES, mv = {EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AgstCore {
    public static final int $stable = 0;
    public static final int AES_BLOCK = 16;
    public static final double ALIAS_MARGIN = 0.5d;
    public static final int DEFAULT_MAX_BLOCKS = 1000000;
    public static final int DEFAULT_MAX_K = 64;
    public static final double DIFF_BONE_THRESHOLD = 3.0d;
    public static final int DIFF_COPRIME_STRIDE = 17;
    public static final double DIFF_STRUCTURAL_THRESHOLD = 6.0d;
    public static final int DUAL_CHANNEL_MAX_BYTES = 512;
    private static final int HEADER_CAP = 8;
    public static final AgstCore INSTANCE = new AgstCore();
    private static final int PERIODIC_THRESHOLD = 5;
    public static final int WINDOW_DATA_LIMIT = 65536;
    public static final int XOR_SAMPLE_BLOCKS = 4096;

    /* compiled from: AgstCore.kt */
    @Metadata(k = 3, mv = {EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChunkLabel.values().length];
            try {
                iArr[ChunkLabel.HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ChunkLabel.PERIODIC.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ChunkLabel.DATA.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ChunkLabel.PADDING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AgstCore() {
    }

    public final ModeGuess probeMode(long size) {
        return size <= 0 ? ModeGuess.UNKNOWN : size % 16 == 0 ? ModeGuess.BLOCK_ALIGNED : ModeGuess.STREAM_LIKE;
    }

    public final long fingerprint(byte[] block) {
        Intrinsics.checkNotNullParameter(block, "block");
        long h = -3750763034362895579L;
        for (byte b : block) {
            h = (h ^ (b & 255)) * 1099511628211L;
        }
        return h;
    }

    /* compiled from: AgstCore.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/example/tkoyu/engine/agst/AgstCore$ScanData;", "", "fingerprints", "", "counts", "", "", "", "fullBlocks", "tailRemainder", "<init>", "([JLjava/util/Map;II)V", "getFingerprints", "()[J", "getCounts", "()Ljava/util/Map;", "getFullBlocks", "()I", "getTailRemainder", "app"}, k = TextForensics.XorTuning.EN_MIN_SPACES, mv = {EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, 0}, xi = 48)
    public static final class ScanData {
        public static final int $stable = 8;
        private final Map<Long, Integer> counts;
        private final long[] fingerprints;
        private final int fullBlocks;
        private final int tailRemainder;

        public ScanData(long[] fingerprints, Map<Long, Integer> map, int fullBlocks, int tailRemainder) {
            Intrinsics.checkNotNullParameter(fingerprints, "fingerprints");
            Intrinsics.checkNotNullParameter(map, "counts");
            this.fingerprints = fingerprints;
            this.counts = map;
            this.fullBlocks = fullBlocks;
            this.tailRemainder = tailRemainder;
        }

        public final long[] getFingerprints() {
            return this.fingerprints;
        }

        public final Map<Long, Integer> getCounts() {
            return this.counts;
        }

        public final int getFullBlocks() {
            return this.fullBlocks;
        }

        public final int getTailRemainder() {
            return this.tailRemainder;
        }
    }

    public static /* synthetic */ ScanData scanBlocks$default(AgstCore agstCore, InputStream inputStream, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 16;
        }
        if ((i3 & 4) != 0) {
            i2 = DEFAULT_MAX_BLOCKS;
        }
        return agstCore.scanBlocks(inputStream, i, i2);
    }

    public final ScanData scanBlocks(InputStream input, int blockSize, int maxBlocks) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        ArrayList fps = new ArrayList(Math.min(maxBlocks, 65536));
        HashMap counts = new HashMap();
        byte[] buf = new byte[blockSize];
        int guarded = 0;
        int remainder = 0;
        while (true) {
            if (guarded >= maxBlocks) {
                break;
            }
            int filled = 0;
            while (filled < blockSize) {
                int n = input.read(buf, filled, blockSize - filled);
                if (n < 0) {
                    break;
                }
                filled += n;
            }
            if (filled < blockSize) {
                remainder = filled;
                break;
            }
            long fp = fingerprint(buf);
            fps.add(Long.valueOf(fp));
            HashMap map = counts;
            Long lValueOf = Long.valueOf(fp);
            Integer num = (Integer) counts.get(Long.valueOf(fp));
            map.put(lValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
            guarded++;
        }
        if (guarded == maxBlocks && input.read() >= 0) {
            remainder = -1;
        }
        return new ScanData(CollectionsKt.toLongArray(fps), counts, guarded, remainder);
    }

    public static /* synthetic */ int[] lagAutocorr$default(AgstCore agstCore, long[] jArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 64;
        }
        return agstCore.lagAutocorr(jArr, i);
    }

    public final int[] lagAutocorr(long[] fps, int kMax) {
        Intrinsics.checkNotNullParameter(fps, "fps");
        int n = fps.length;
        int[] out = new int[kMax + 1];
        int k = 1;
        if (1 <= kMax) {
            while (true) {
                int limit = n - k;
                int c = 0;
                for (int i = 0; i < limit; i++) {
                    if (fps[i] == fps[i + k]) {
                        c++;
                    }
                }
                out[k] = c;
                if (k == kMax) {
                    break;
                }
                k++;
            }
        }
        return out;
    }

    public final Pair<Integer, Integer> detectPeak(int[] ac) {
        Intrinsics.checkNotNullParameter(ac, "ac");
        int bestK = 1;
        int bestV = 0;
        int length = ac.length;
        for (int k = 1; k < length; k++) {
            if (ac[k] > bestV) {
                bestV = ac[k];
                bestK = k;
            }
        }
        return TuplesKt.to(Integer.valueOf(bestK), Integer.valueOf(bestV));
    }

    public final String aliasHint(int peakLag, int blockSize) {
        if (peakLag <= 1) {
            return null;
        }
        long obsBytes = peakLag * blockSize;
        return "观测周期 " + obsBytes + " B（" + peakLag + " 块）。按混叠定律 lcm(P,16)=" + obsBytes + "，真实周期 P 是 " + obsBytes + " 的因子" + (obsBytes % 16 != 0 ? "；P 非 16 倍数，需滑动窗口反解" : "") + "。若 P 与 " + obsBytes + " 相等则结构完全对齐。";
    }

    public static /* synthetic */ int[] windowAutocorr$default(AgstCore agstCore, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 16;
        }
        return agstCore.windowAutocorr(bArr, i, i2);
    }

    public final int[] windowAutocorr(byte[] data, int wsize, int kMaxBytes) {
        Intrinsics.checkNotNullParameter(data, "data");
        int n = data.length;
        boolean z = false;
        if (1 <= kMaxBytes && kMaxBytes < 513) {
            z = true;
        }
        if (!z) {
            throw new IllegalArgumentException(("滑窗滞后超限 " + kMaxBytes).toString());
        }
        int[] out = new int[kMaxBytes + 1];
        if (n < wsize * 2) {
            return out;
        }
        int k = 1;
        if (1 <= kMaxBytes) {
            while (true) {
                int limit = ((n - k) - wsize) + 1;
                int c = 0;
                for (int i = 0; i < limit; i++) {
                    boolean eq = true;
                    int j = 0;
                    while (true) {
                        if (j >= wsize) {
                            break;
                        }
                        if (data[i + j] == data[i + k + j]) {
                            j++;
                        } else {
                            eq = false;
                            break;
                        }
                    }
                    if (eq) {
                        c++;
                    }
                }
                out[k] = c;
                if (k == kMaxBytes) {
                    break;
                }
                k++;
            }
        }
        return out;
    }

    public final Pair<Integer, Integer> windowPeak(int[] ac) {
        Intrinsics.checkNotNullParameter(ac, "ac");
        int bestK = 1;
        int bestV = 0;
        int length = ac.length;
        for (int k = 1; k < length; k++) {
            if (ac[k] > bestV) {
                bestV = ac[k];
                bestK = k;
            }
        }
        return TuplesKt.to(Integer.valueOf(bestK), Integer.valueOf(bestV));
    }

    public final String dualChannel(int blockPeakLag, int blockSize, int[] winAc) {
        Intrinsics.checkNotNullParameter(winAc, "winAc");
        Pair<Integer, Integer> pairWindowPeak = windowPeak(winAc);
        int winLag = ((Number) pairWindowPeak.component1()).intValue();
        int winStrength = ((Number) pairWindowPeak.component2()).intValue();
        if (winStrength == 0) {
            return null;
        }
        int blockBytes = blockPeakLag * blockSize;
        if (winLag == blockBytes) {
            return "块级峰 " + blockPeakLag + " 块（" + blockBytes + "B）与滑窗峰 " + winLag + "B 重合——周期 " + blockBytes + "B 完全对齐，结构确认。";
        }
        if (blockBytes % winLag == 0) {
            return "块级峰 " + blockBytes + "B（混叠）与滑窗峰 " + winLag + "B（" + blockBytes + " 的真因子）——非对齐周期反解成功，真实周期 " + winLag + "B。";
        }
        return "双通道分歧：块级峰 " + blockBytes + "B，滑窗峰 " + winLag + "B，无整除关系——结构异常，需人工复核（引擎不假装知道）。";
    }

    public final List<BlockStat> labelChunks(long[] fps, Map<Long, Integer> map) {
        ChunkLabel chunkLabel;
        Intrinsics.checkNotNullParameter(fps, "fps");
        Intrinsics.checkNotNullParameter(map, "counts");
        int n = fps.length;
        ArrayList labels = new ArrayList(n);
        int i = 0;
        while (true) {
            if (i >= n) {
                break;
            }
            Integer num = map.get(Long.valueOf(fps[i]));
            int c = num != null ? num.intValue() : 1;
            if (c >= PERIODIC_THRESHOLD) {
                chunkLabel = ChunkLabel.PERIODIC;
            } else {
                chunkLabel = c >= 2 ? ChunkLabel.PADDING : ChunkLabel.DATA;
            }
            labels.add(chunkLabel);
            i++;
        }
        Iterable iterableValues = map.values();
        boolean z = false;
        if (!(iterableValues instanceof Collection) || !((Collection) iterableValues).isEmpty()) {
            Iterator it = iterableValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if ((((Number) it.next()).intValue() >= 2 ? 1 : 0) != 0) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            int headerCap = Math.min(8, (n / 10) + 1);
            for (int i2 = 0; i2 < n && i2 < headerCap; i2++) {
                Integer num2 = map.get(Long.valueOf(fps[i2]));
                if ((num2 != null ? num2.intValue() : 1) != 1) {
                    break;
                }
                labels.set(i2, ChunkLabel.HEADER);
            }
        }
        ArrayList arrayList = labels;
        Collection arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        int i3 = 0;
        for (Object obj : arrayList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ChunkLabel chunkLabel2 = (ChunkLabel) obj;
            int i5 = i3;
            long j = fps[i5];
            Integer num3 = map.get(Long.valueOf(fps[i5]));
            arrayList2.add(new BlockStat(i5, j, num3 != null ? num3.intValue() : 1, chunkLabel2));
            i3 = i4;
        }
        return (List) arrayList2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String summarize(List<BlockStat> list, int blockSize) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(list, "blocks");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int n = list.size();
        while (i < n) {
            int j = i;
            while (j < n && list.get(j).getLabel() == list.get(i).getLabel()) {
                j++;
            }
            int bytes = (j - i) * blockSize;
            switch (WhenMappings.$EnumSwitchMapping$0[list.get(i).getLabel().ordinal()]) {
                case TextForensics.XorTuning.EN_MIN_SPACES /* 1 */:
                    sb.append("头部 " + bytes + "B 唯一块（疑似头部/元数据区）; ");
                    break;
                case EncryptionBoundaryMapper.CROSS_VALIDATE_TOL /* 2 */:
                    sb.append("周期块×" + (j - i) + "（重复≥5 次，疑似模板/固定字段）; ");
                    break;
                case 3:
                    sb.append("数据 " + bytes + "B 唯一块（未归类）; ");
                    break;
                case 4:
                    sb.append("填充 " + bytes + "B 重复块（疑似对齐/模板）; ");
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            i = j;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.removeSuffix(string, "; ");
    }

    public static /* synthetic */ double[] diffProfile$default(AgstCore agstCore, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 16;
        }
        return agstCore.diffProfile(bArr, i, i2);
    }

    public final double[] diffProfile(byte[] data, int kLen, int stride) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (stride <= kLen) {
            return new double[0];
        }
        int nBlocks = data.length / stride;
        if (nBlocks == 0) {
            return new double[0];
        }
        int cols = stride - kLen;
        int[][] freq = new int[cols][];
        for (int i = 0; i < cols; i++) {
            freq[i] = new int[256];
        }
        for (int b = 0; b < nBlocks; b++) {
            int off = b * stride;
            for (int j = 0; j < cols; j++) {
                int[] iArr = freq[j];
                int i2 = (data[off + j] ^ data[(off + j) + kLen]) & 255;
                iArr[i2] = iArr[i2] + 1;
            }
        }
        double[] dArr = new double[cols];
        for (int i3 = 0; i3 < cols; i3++) {
            dArr[i3] = INSTANCE.shannonOf(freq[i3], nBlocks);
        }
        return dArr;
    }

    public static /* synthetic */ List diffMap$default(AgstCore agstCore, byte[] bArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 16;
        }
        if ((i4 & 8) != 0) {
            i3 = 8;
        }
        return agstCore.diffMap(bArr, i, i2, i3);
    }

    public final List<List<Double>> diffMap(byte[] data, int kLen, int stride, int rows) {
        byte[] bArr = data;
        int i = kLen;
        Intrinsics.checkNotNullParameter(bArr, "data");
        if (stride <= i || rows <= 0) {
            return CollectionsKt.emptyList();
        }
        int nBlocks = bArr.length / stride;
        if (nBlocks < rows) {
            return CollectionsKt.emptyList();
        }
        int cols = stride - i;
        ArrayList out = new ArrayList(rows);
        int r = 0;
        while (r < rows) {
            int from = (r * nBlocks) / rows;
            int to = Math.max(from + 1, ((r + 1) * nBlocks) / rows);
            int cnt = to - from;
            int[][] freq = new int[cols][];
            for (int i2 = 0; i2 < cols; i2++) {
                freq[i2] = new int[256];
            }
            for (int b = from; b < to; b++) {
                int off = b * stride;
                for (int j = 0; j < cols; j++) {
                    int[] iArr = freq[j];
                    int i3 = (bArr[off + j] ^ bArr[(off + j) + i]) & 255;
                    iArr[i3] = iArr[i3] + 1;
                }
            }
            ArrayList arrayList = new ArrayList(cols);
            for (int i4 = 0; i4 < cols; i4++) {
                arrayList.add(Double.valueOf(8.0d - INSTANCE.shannonOf(freq[i4], cnt)));
            }
            out.add(arrayList);
            r++;
            bArr = data;
            i = kLen;
        }
        return out;
    }

    private final double shannonOf(int[] freq, int total) {
        double e = 0.0d;
        for (int c : freq) {
            if (c != 0) {
                double p = c / total;
                e -= (Math.log(p) / Math.log(2.0d)) * p;
            }
        }
        return e;
    }

    public final long profileSignature(double[] profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        long sig = 0;
        int cols = Math.min(profile.length, 15);
        for (int i = 0; i < cols; i++) {
            int q = RangesKt.coerceIn((int) ((profile[i] / 8.0d) * 16.0d), 0, 15);
            sig = (sig << 4) | q;
        }
        return sig;
    }

    public final XorDiffResult xorDiffAnalysis(byte[] data) {
        String str;
        int i;
        String str2;
        Intrinsics.checkNotNullParameter(data, "data");
        int nBlocks = data.length / 16;
        if (nBlocks < 32) {
            return null;
        }
        double[] r1 = diffProfile$default(this, data, 1, 0, 4, null);
        if (r1.length == 0) {
            return null;
        }
        double adjacentMean = ArraysKt.average(r1);
        int bestK = 1;
        double bestMean = adjacentMean;
        for (int k = 2; k < 16; k++) {
            double[] p = diffProfile$default(this, data, k, 0, 4, null);
            if (!(p.length == 0)) {
                double m = ArraysKt.average(p);
                if (m < bestMean) {
                    bestMean = m;
                    bestK = k;
                }
            }
        }
        double d = 6.0d;
        boolean structural = bestMean < 6.0d;
        Iterable indices = ArraysKt.getIndices(r1);
        Collection arrayList = new ArrayList();
        for (Object obj : indices) {
            double d2 = d;
            if ((r1[((Number) obj).intValue()] < 3.0d ? 1 : 0) != 0) {
                arrayList.add(obj);
            }
            d = d2;
        }
        List boneColumns = (List) arrayList;
        boolean single = structural && adjacentMean < d;
        boolean multi = structural && !single && bestK > 1;
        double[] probe = diffProfile(data, 1, 17);
        double adjacentProbeMean = probe.length == 0 ? adjacentMean : ArraysKt.average(probe);
        boolean aliasingSuspect = adjacentProbeMean - adjacentMean > 0.5d;
        if (!structural) {
            String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(bestMean)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            str = "差分通道无结构信号：剖面平均熵 " + str3 + " bits ≈ 随机基线 8，疑似 AES / 真随机 / 压缩数据（XOR 通道无信号）";
        } else if (single) {
            String str4 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(adjacentMean)}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            str = "块内差分保留结构（相邻熵 " + str4 + " bits）——疑似单字节 XOR 流，常数密钥对差分完全透明";
        } else if (multi) {
            String str5 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(bestMean)}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            String str6 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(adjacentMean)}, 1));
            Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
            str = "差分结构存在，最优周期 k=" + bestK + "（跨周期熵 " + str5 + " bits，相邻熵 " + str6 + " bits）——疑似多字节 XOR 密钥周期 k=" + bestK + "，或定长周期明文结构（二者数学上不可区分，报告不硬断）";
        } else {
            String str7 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(bestMean)}, 1));
            Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
            str = "差分结构存在（剖面 " + str7 + " bits）";
        }
        if (aliasingSuspect) {
            i = 1;
            String str8 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(adjacentProbeMean)}, 1));
            Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
            String str9 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(adjacentProbeMean - adjacentMean)}, 1));
            Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
            str2 = "；⚠ 步长混叠自检：互质步长相邻熵 " + str8 + " bits（比默认步长高 " + str9 + "）——kLen ∈ {4,8,16} 时默认 16 步长会失明，本结论请交叉验证";
        } else {
            i = 1;
            str2 = "";
        }
        String summary = str + str2;
        int bestK2 = bestK;
        return new XorDiffResult(bestK2, bestMean, adjacentMean, single, multi, structural, boneColumns, r1, profileSignature(r1), summary, adjacentProbeMean, diffMap$default(this, data, bestK2, 0, 0, 12, null), diffMap$default(this, data, bestK2 + 1 < 16 ? bestK2 + 1 : i, 0, 0, 12, null));
    }

    public static /* synthetic */ AgstResult transcribe$default(AgstCore agstCore, InputStream inputStream, long j, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i = 16;
        }
        if ((i4 & 8) != 0) {
            i2 = 64;
        }
        if ((i4 & 16) != 0) {
            i3 = DEFAULT_MAX_BLOCKS;
        }
        return agstCore.transcribe(inputStream, j, i, i2, i3);
    }

    public final AgstResult transcribe(InputStream input, long size, int blockSize, int kMax, int maxBlocks) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        if (!(blockSize == 16 || blockSize == 64 || blockSize == 256)) {
            throw new IllegalArgumentException("blockSize 只支持 16/64/256（多尺度光栅采样）".toString());
        }
        int iIntValue = 0;
        ModeGuess mode = probeMode(size);
        ScanData scan = scanBlocks(input, blockSize, maxBlocks);
        int total = scan.getFullBlocks();
        int unique = scan.getCounts().size();
        double repetitionRatio = total == 0 ? 0.0d : 1.0d - (unique / total);
        Integer num = (Integer) CollectionsKt.maxOrNull(scan.getCounts().values());
        if (num != null) {
            iIntValue = num.intValue();
        }
        int topRepeat = iIntValue;
        int[] ac = lagAutocorr(scan.getFingerprints(), kMax);
        Pair<Integer, Integer> pairDetectPeak = detectPeak(ac);
        int lag = ((Number) pairDetectPeak.component1()).intValue();
        int strength = ((Number) pairDetectPeak.component2()).intValue();
        List blocks = labelChunks(scan.getFingerprints(), scan.getCounts());
        String hint = aliasHint(lag, blockSize);
        return new AgstResult(mode, blockSize, total, scan.getTailRemainder(), unique, repetitionRatio, topRepeat, lag, strength, lag, hint, blocks, summarize(blocks, blockSize), null, null, null, null, null, 253952, null);
    }
}
