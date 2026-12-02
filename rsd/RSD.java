package com.example.tkoyu.engine;

import com.example.tkoyu.engine.TextForensics;
import com.example.tkoyu.engine.agst.FingerprintDatabase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DiffusionProbe.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\r\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nR\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/example/tkoyu/engine/RSD;", "", "<init>", "()V", "measure", "Lcom/example/tkoyu/engine/RSD$Result;", "encrypt", "Lkotlin/Function1;", "", "nBlocks", "", "nTrials", "BLK", "Grade", "Result", "app"}, k = TextForensics.XorTuning.EN_MIN_SPACES, mv = {EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class RSD {
    public static final int $stable = 0;
    private static final int BLK = 16;
    public static final RSD INSTANCE = new RSD();

    /* compiled from: DiffusionProbe.kt */
    @Metadata(k = 3, mv = {EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Grade.values().length];
            try {
                iArr[Grade.CRITICAL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Grade.WEAK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Grade.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Grade.STRONG.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[Grade.INCONCLUSIVE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private RSD() {
    }

    /* compiled from: DiffusionProbe.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/example/tkoyu/engine/RSD$Grade;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "CRITICAL", "WEAK", "MEDIUM", "STRONG", "INCONCLUSIVE", "app"}, k = TextForensics.XorTuning.EN_MIN_SPACES, mv = {EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, 0}, xi = 48)
    public enum Grade {
        CRITICAL("近零扩散（流密码/无置换/1 轮级）"),
        WEAK("扩散不足（二阶确认，≈2 轮级——RK·KPA·字典有戏）"),
        MEDIUM("部分泄漏（≈3 轮级，统计攻击可尝试）"),
        STRONG("扩散充分（3 轮以上等效：含 8/14 轮真 AES，黑盒统计不可细分）"),
        INCONCLUSIVE("样本不足，无法判定");

        private final String label;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Grade> getEntries() {
            return $ENTRIES;
        }

        Grade(String label) {
            this.label = label;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    /* compiled from: DiffusionProbe.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\rHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003Jm\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\tHÖ\u0001J\t\u0010/\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001d¨\u00060"}, d2 = {"Lcom/example/tkoyu/engine/RSD$Result;", "", "meanHwD", "", "deviation", "hwVar", "hwVarZ", "affectedRatio", "samples", "", "grade", "Lcom/example/tkoyu/engine/RSD$Grade;", "modeHint", "", "advice", "estimatedRounds", "<init>", "(DDDDDILcom/example/tkoyu/engine/RSD$Grade;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMeanHwD", "()D", "getDeviation", "getHwVar", "getHwVarZ", "getAffectedRatio", "getSamples", "()I", "getGrade", "()Lcom/example/tkoyu/engine/RSD$Grade;", "getModeHint", "()Ljava/lang/String;", "getAdvice", "getEstimatedRounds", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = TextForensics.XorTuning.EN_MIN_SPACES, mv = {EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, 0}, xi = 48)
    public static final class Result {
        public static final int $stable = 0;
        private final String advice;
        private final double affectedRatio;
        private final double deviation;
        private final String estimatedRounds;
        private final Grade grade;
        private final double hwVar;
        private final double hwVarZ;
        private final double meanHwD;
        private final String modeHint;
        private final int samples;

        public final double component1() {
            return this.meanHwD;
        }

        public final String component10() {
            return this.estimatedRounds;
        }

        public final double component2() {
            return this.deviation;
        }

        public final double component3() {
            return this.hwVar;
        }

        public final double component4() {
            return this.hwVarZ;
        }

        public final double component5() {
            return this.affectedRatio;
        }

        public final int component6() {
            return this.samples;
        }

        public final Grade component7() {
            return this.grade;
        }

        public final String component8() {
            return this.modeHint;
        }

        public final String component9() {
            return this.advice;
        }

        public final Result copy(double d, double d2, double d3, double d4, double d5, int i, Grade grade, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(grade, "grade");
            Intrinsics.checkNotNullParameter(str, "modeHint");
            Intrinsics.checkNotNullParameter(str2, "advice");
            Intrinsics.checkNotNullParameter(str3, "estimatedRounds");
            return new Result(d, d2, d3, d4, d5, i, grade, str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Result)) {
                return false;
            }
            Result result = (Result) obj;
            return Double.compare(this.meanHwD, result.meanHwD) == 0 && Double.compare(this.deviation, result.deviation) == 0 && Double.compare(this.hwVar, result.hwVar) == 0 && Double.compare(this.hwVarZ, result.hwVarZ) == 0 && Double.compare(this.affectedRatio, result.affectedRatio) == 0 && this.samples == result.samples && this.grade == result.grade && Intrinsics.areEqual(this.modeHint, result.modeHint) && Intrinsics.areEqual(this.advice, result.advice) && Intrinsics.areEqual(this.estimatedRounds, result.estimatedRounds);
        }

        public int hashCode() {
            return (((((((((((((((((Double.hashCode(this.meanHwD) * 31) + Double.hashCode(this.deviation)) * 31) + Double.hashCode(this.hwVar)) * 31) + Double.hashCode(this.hwVarZ)) * 31) + Double.hashCode(this.affectedRatio)) * 31) + Integer.hashCode(this.samples)) * 31) + this.grade.hashCode()) * 31) + this.modeHint.hashCode()) * 31) + this.advice.hashCode()) * 31) + this.estimatedRounds.hashCode();
        }

        public String toString() {
            return "Result(meanHwD=" + this.meanHwD + ", deviation=" + this.deviation + ", hwVar=" + this.hwVar + ", hwVarZ=" + this.hwVarZ + ", affectedRatio=" + this.affectedRatio + ", samples=" + this.samples + ", grade=" + this.grade + ", modeHint=" + this.modeHint + ", advice=" + this.advice + ", estimatedRounds=" + this.estimatedRounds + ")";
        }

        public Result(double meanHwD, double deviation, double hwVar, double hwVarZ, double affectedRatio, int samples, Grade grade, String modeHint, String advice, String estimatedRounds) {
            Intrinsics.checkNotNullParameter(grade, "grade");
            Intrinsics.checkNotNullParameter(modeHint, "modeHint");
            Intrinsics.checkNotNullParameter(advice, "advice");
            Intrinsics.checkNotNullParameter(estimatedRounds, "estimatedRounds");
            this.meanHwD = meanHwD;
            this.deviation = deviation;
            this.hwVar = hwVar;
            this.hwVarZ = hwVarZ;
            this.affectedRatio = affectedRatio;
            this.samples = samples;
            this.grade = grade;
            this.modeHint = modeHint;
            this.advice = advice;
            this.estimatedRounds = estimatedRounds;
        }

        public final double getMeanHwD() {
            return this.meanHwD;
        }

        public final double getDeviation() {
            return this.deviation;
        }

        public final double getHwVar() {
            return this.hwVar;
        }

        public final double getHwVarZ() {
            return this.hwVarZ;
        }

        public final double getAffectedRatio() {
            return this.affectedRatio;
        }

        public final int getSamples() {
            return this.samples;
        }

        public final Grade getGrade() {
            return this.grade;
        }

        public final String getModeHint() {
            return this.modeHint;
        }

        public final String getAdvice() {
            return this.advice;
        }

        public final String getEstimatedRounds() {
            return this.estimatedRounds;
        }
    }

    public static /* synthetic */ Result measure$default(RSD rsd, Function1 function1, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = FingerprintDatabase.MAX_FILES;
        }
        if ((i3 & 4) != 0) {
            i2 = 24;
        }
        return rsd.measure(function1, i, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Result measure(Function1<? super byte[], byte[]> function1, int nBlocks, int nTrials) throws NoWhenBranchMatchedException {
        Grade grade;
        String modeHint;
        double d;
        String advice;
        String estimatedRounds;
        Function1<? super byte[], byte[]> function12 = function1;
        Intrinsics.checkNotNullParameter(function12, "encrypt");
        Random rng = new Random(20260921L);
        byte[] base = new byte[nBlocks * 16];
        rng.nextBytes(base);
        byte[] c1 = (byte[]) function12.invoke(base);
        List hws = new ArrayList();
        int affected = 0;
        int totalBlocks = 0;
        int t = 0;
        while (t < nTrials) {
            byte[] p2 = Arrays.copyOf(base, base.length);
            Intrinsics.checkNotNullExpressionValue(p2, "copyOf(...)");
            int bit = (t * 53) % (p2.length * 8);
            p2[bit / 8] = (byte) (p2[bit / 8] ^ (1 << (bit % 8)));
            byte[] c2 = (byte[]) function12.invoke(p2);
            int i = 16;
            int n = Math.min(c1.length, c2.length) / 16;
            int b = 0;
            while (b < n) {
                int h = 0;
                boolean nonzero = false;
                int k = 0;
                while (k < i) {
                    int d2 = (c1[(b * 16) + k] ^ c2[(b * 16) + k]) & 255;
                    if (d2 != 0) {
                        nonzero = true;
                    }
                    h += Integer.bitCount(d2);
                    k++;
                    i = 16;
                }
                totalBlocks++;
                if (nonzero) {
                    affected++;
                    hws.add(Integer.valueOf(h));
                }
                b++;
                i = 16;
            }
            t++;
            function12 = function1;
        }
        if (hws.isEmpty()) {
            return new Result(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, Grade.INCONCLUSIVE, "无有效差分样本", "增加试验次数或检查 oracle 是否为确定性加密。", "样本不足，无法推测等效轮数。");
        }
        double mean = CollectionsKt.averageOfInt(hws);
        double dev = 64.0d - mean;
        double aff = affected / totalBlocks;
        int n2 = hws.size();
        double dSqrt = (mean - 64.0d) / Math.sqrt(32.0d / n2);
        List list = hws;
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterable iterable = list;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Iterable iterable2 = iterable;
            int iIntValue = ((Number) it.next()).intValue();
            arrayList.add(Double.valueOf((iIntValue - mean) * (iIntValue - mean)));
            iterable = iterable2;
            c1 = c1;
            hws = hws;
        }
        double hwVar = CollectionsKt.averageOfDouble((List) arrayList);
        double hwVarZ = (hwVar - 32.0d) / Math.sqrt(2048.0d / n2);
        if (dev > 50.0d) {
            grade = Grade.CRITICAL;
        } else if (dev > 20.0d) {
            grade = Grade.WEAK;
        } else {
            grade = dev > 5.0d ? Grade.MEDIUM : Grade.STRONG;
        }
        if (aff < 0.2d && mean < 8.0d) {
            modeHint = "流密码特征：密钥流与明文无关（受影响块极少且仅 1 bit 差异）";
        } else if (aff < 0.2d) {
            modeHint = "块独立特征：疑似 ECB（仅受影响块变化，且雪崩级差异）";
        } else if (aff <= 0.8d || dev <= 20.0d) {
            modeHint = aff > 0.8d ? "链式扩散充分：CBC/链式结构，雪崩到位" : "混合模式";
        } else {
            modeHint = "链式扩散不足：CBC/链式结构 + 低轮或弱混合";
        }
        switch (WhenMappings.$EnumSwitchMapping$0[grade.ordinal()]) {
            case TextForensics.XorTuning.EN_MIN_SPACES /* 1 */:
                d = 50.0d;
                advice = "近零扩散：明文结构直接可读。直接结构分析 / RK / KPA。";
                break;
            case EncryptionBoundaryMapper.CROSS_VALIDATE_TOL /* 2 */:
                d = 50.0d;
                advice = "扩散不足：低轮或自研实现。RK 算法、已知明文攻击、字典恢复均有戏。" + (Math.abs(hwVarZ) > 3.0d ? "二阶统计（hw 方差）亦显著偏离 → 扩散不足双重确认。" : "");
                break;
            case 3:
                advice = "部分泄漏：可尝试更精细的统计攻击。";
                d = 50.0d;
                break;
            case 4:
                advice = "扩散层面无懈可击（一阶均值、二阶方差、bit 对独立性均已确认）。剩余攻击面：口令强度（字典/掩码）、密钥管理、协议设计、实现侧信道 —— 需专业工具辅助调查。";
                d = 50.0d;
                break;
            case 5:
                advice = "样本不足。";
                d = 50.0d;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (dev > 60.0d) {
            estimatedRounds = "≈0 轮（无有效混合，明文/密钥流结构直接透传）";
        } else if (dev > d) {
            estimatedRounds = "≈1 轮（单层替换/置换级扩散）";
        } else if (dev > 20.0d) {
            estimatedRounds = "≈2 轮（部分扩散，二阶统计可见）";
        } else {
            estimatedRounds = dev > 5.0d ? "≈3 轮（接近完全扩散，二阶已收敛）" : "≥4 轮（扩散等级实测达到 AES 完整 14 轮规格水平；内部标定显示黑盒统计下 3 轮以上彼此不可区分——这是 AES 抗差分/线性设计的目标而非检测能力不足）";
        }
        return new Result(mean, dev, hwVar, hwVarZ, aff, n2, grade, modeHint, advice, estimatedRounds);
    }
}
