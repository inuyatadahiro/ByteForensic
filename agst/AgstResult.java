package com.example.tkoyu.engine.agst;

import com.example.tkoyu.engine.EncryptionBoundaryMapper;
import com.example.tkoyu.engine.EntropyProbe;
import com.example.tkoyu.engine.TextForensics;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AgstModels.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001B»\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0010\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0012\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0012\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\nHÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0003J\t\u0010I\u001a\u00020\u0010HÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u00102J\u000b\u0010K\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00180\u0012HÆ\u0003J\u000f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0012HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u001cHÆ\u0003JÜ\u0001\u0010O\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00122\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00122\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÆ\u0001¢\u0006\u0002\u0010PJ\u0013\u0010Q\u001a\u00020:2\b\u0010R\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010S\u001a\u00020\u0005HÖ\u0001J\t\u0010T\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0014\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b0\u0010-R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u00103\u001a\u0004\b1\u00102R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b4\u0010-R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0012¢\u0006\b\n\u0000\u001a\u0004\b5\u0010/R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0012¢\u0006\b\n\u0000\u001a\u0004\b6\u0010/R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u00109\u001a\u00020:8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006U"}, d2 = {"Lcom/example/tkoyu/engine/agst/AgstResult;", "", "mode", "Lcom/example/tkoyu/engine/agst/ModeGuess;", "blockSize", "", "totalBlocks", "tailRemainder", "uniqueBlocks", "repetitionRatio", "", "topRepeatCount", "peakLag", "peakStrength", "periodBlocks", "aliasHint", "", "blocks", "", "Lcom/example/tkoyu/engine/agst/BlockStat;", "summary", "windowPeakBytes", "dualChannel", "scales", "Lcom/example/tkoyu/engine/agst/AgstScale;", "familyHits", "Lcom/example/tkoyu/engine/agst/FamilyHit;", "xorDiff", "Lcom/example/tkoyu/engine/agst/XorDiffResult;", "<init>", "(Lcom/example/tkoyu/engine/agst/ModeGuess;IIIIDIIIILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/example/tkoyu/engine/agst/XorDiffResult;)V", "getMode", "()Lcom/example/tkoyu/engine/agst/ModeGuess;", "getBlockSize", "()I", "getTotalBlocks", "getTailRemainder", "getUniqueBlocks", "getRepetitionRatio", "()D", "getTopRepeatCount", "getPeakLag", "getPeakStrength", "getPeriodBlocks", "getAliasHint", "()Ljava/lang/String;", "getBlocks", "()Ljava/util/List;", "getSummary", "getWindowPeakBytes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDualChannel", "getScales", "getFamilyHits", "getXorDiff", "()Lcom/example/tkoyu/engine/agst/XorDiffResult;", "hasStructure", "", "getHasStructure", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Lcom/example/tkoyu/engine/agst/ModeGuess;IIIIDIIIILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/example/tkoyu/engine/agst/XorDiffResult;)Lcom/example/tkoyu/engine/agst/AgstResult;", "equals", "other", "hashCode", "toString", "app"}, k = TextForensics.XorTuning.EN_MIN_SPACES, mv = {EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AgstResult {
    public static final int $stable = 8;
    private final String aliasHint;
    private final int blockSize;
    private final List<BlockStat> blocks;
    private final String dualChannel;
    private final List<FamilyHit> familyHits;
    private final ModeGuess mode;
    private final int peakLag;
    private final int peakStrength;
    private final int periodBlocks;
    private final double repetitionRatio;
    private final List<AgstScale> scales;
    private final String summary;
    private final int tailRemainder;
    private final int topRepeatCount;
    private final int totalBlocks;
    private final int uniqueBlocks;
    private final Integer windowPeakBytes;
    private final XorDiffResult xorDiff;

    public static /* synthetic */ AgstResult copy$default(AgstResult agstResult, ModeGuess modeGuess, int i, int i2, int i3, int i4, double d, int i5, int i6, int i7, int i8, String str, List list, String str2, Integer num, String str3, List list2, List list3, XorDiffResult xorDiffResult, int i9, Object obj) {
        XorDiffResult xorDiffResult2;
        List list4;
        ModeGuess modeGuess2 = (i9 & 1) != 0 ? agstResult.mode : modeGuess;
        int i10 = (i9 & 2) != 0 ? agstResult.blockSize : i;
        int i11 = (i9 & 4) != 0 ? agstResult.totalBlocks : i2;
        int i12 = (i9 & 8) != 0 ? agstResult.tailRemainder : i3;
        int i13 = (i9 & 16) != 0 ? agstResult.uniqueBlocks : i4;
        double d2 = (i9 & 32) != 0 ? agstResult.repetitionRatio : d;
        int i14 = (i9 & 64) != 0 ? agstResult.topRepeatCount : i5;
        int i15 = (i9 & 128) != 0 ? agstResult.peakLag : i6;
        int i16 = (i9 & 256) != 0 ? agstResult.peakStrength : i7;
        int i17 = (i9 & 512) != 0 ? agstResult.periodBlocks : i8;
        String str4 = (i9 & 1024) != 0 ? agstResult.aliasHint : str;
        List list5 = (i9 & 2048) != 0 ? agstResult.blocks : list;
        String str5 = (i9 & 4096) != 0 ? agstResult.summary : str2;
        ModeGuess modeGuess3 = modeGuess2;
        Integer num2 = (i9 & 8192) != 0 ? agstResult.windowPeakBytes : num;
        String str6 = (i9 & EntropyProbe.MIN_BYTES_FOR_CURVE) != 0 ? agstResult.dualChannel : str3;
        List list6 = (i9 & 32768) != 0 ? agstResult.scales : list2;
        List list7 = (i9 & 65536) != 0 ? agstResult.familyHits : list3;
        if ((i9 & 131072) != 0) {
            list4 = list7;
            xorDiffResult2 = agstResult.xorDiff;
        } else {
            xorDiffResult2 = xorDiffResult;
            list4 = list7;
        }
        return agstResult.copy(modeGuess3, i10, i11, i12, i13, d2, i14, i15, i16, i17, str4, list5, str5, num2, str6, list6, list4, xorDiffResult2);
    }

    public final ModeGuess component1() {
        return this.mode;
    }

    public final int component10() {
        return this.periodBlocks;
    }

    public final String component11() {
        return this.aliasHint;
    }

    public final List<BlockStat> component12() {
        return this.blocks;
    }

    public final String component13() {
        return this.summary;
    }

    public final Integer component14() {
        return this.windowPeakBytes;
    }

    public final String component15() {
        return this.dualChannel;
    }

    public final List<AgstScale> component16() {
        return this.scales;
    }

    public final List<FamilyHit> component17() {
        return this.familyHits;
    }

    public final XorDiffResult component18() {
        return this.xorDiff;
    }

    public final int component2() {
        return this.blockSize;
    }

    public final int component3() {
        return this.totalBlocks;
    }

    public final int component4() {
        return this.tailRemainder;
    }

    public final int component5() {
        return this.uniqueBlocks;
    }

    public final double component6() {
        return this.repetitionRatio;
    }

    public final int component7() {
        return this.topRepeatCount;
    }

    public final int component8() {
        return this.peakLag;
    }

    public final int component9() {
        return this.peakStrength;
    }

    public final AgstResult copy(ModeGuess modeGuess, int i, int i2, int i3, int i4, double d, int i5, int i6, int i7, int i8, String str, List<BlockStat> list, String str2, Integer num, String str3, List<AgstScale> list2, List<FamilyHit> list3, XorDiffResult xorDiffResult) {
        Intrinsics.checkNotNullParameter(modeGuess, "mode");
        Intrinsics.checkNotNullParameter(list, "blocks");
        Intrinsics.checkNotNullParameter(str2, "summary");
        Intrinsics.checkNotNullParameter(list2, "scales");
        Intrinsics.checkNotNullParameter(list3, "familyHits");
        return new AgstResult(modeGuess, i, i2, i3, i4, d, i5, i6, i7, i8, str, list, str2, num, str3, list2, list3, xorDiffResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AgstResult)) {
            return false;
        }
        AgstResult agstResult = (AgstResult) obj;
        return this.mode == agstResult.mode && this.blockSize == agstResult.blockSize && this.totalBlocks == agstResult.totalBlocks && this.tailRemainder == agstResult.tailRemainder && this.uniqueBlocks == agstResult.uniqueBlocks && Double.compare(this.repetitionRatio, agstResult.repetitionRatio) == 0 && this.topRepeatCount == agstResult.topRepeatCount && this.peakLag == agstResult.peakLag && this.peakStrength == agstResult.peakStrength && this.periodBlocks == agstResult.periodBlocks && Intrinsics.areEqual(this.aliasHint, agstResult.aliasHint) && Intrinsics.areEqual(this.blocks, agstResult.blocks) && Intrinsics.areEqual(this.summary, agstResult.summary) && Intrinsics.areEqual(this.windowPeakBytes, agstResult.windowPeakBytes) && Intrinsics.areEqual(this.dualChannel, agstResult.dualChannel) && Intrinsics.areEqual(this.scales, agstResult.scales) && Intrinsics.areEqual(this.familyHits, agstResult.familyHits) && Intrinsics.areEqual(this.xorDiff, agstResult.xorDiff);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((this.mode.hashCode() * 31) + Integer.hashCode(this.blockSize)) * 31) + Integer.hashCode(this.totalBlocks)) * 31) + Integer.hashCode(this.tailRemainder)) * 31) + Integer.hashCode(this.uniqueBlocks)) * 31) + Double.hashCode(this.repetitionRatio)) * 31) + Integer.hashCode(this.topRepeatCount)) * 31) + Integer.hashCode(this.peakLag)) * 31) + Integer.hashCode(this.peakStrength)) * 31) + Integer.hashCode(this.periodBlocks)) * 31) + (this.aliasHint == null ? 0 : this.aliasHint.hashCode())) * 31) + this.blocks.hashCode()) * 31) + this.summary.hashCode()) * 31) + (this.windowPeakBytes == null ? 0 : this.windowPeakBytes.hashCode())) * 31) + (this.dualChannel == null ? 0 : this.dualChannel.hashCode())) * 31) + this.scales.hashCode()) * 31) + this.familyHits.hashCode()) * 31) + (this.xorDiff != null ? this.xorDiff.hashCode() : 0);
    }

    public String toString() {
        return "AgstResult(mode=" + this.mode + ", blockSize=" + this.blockSize + ", totalBlocks=" + this.totalBlocks + ", tailRemainder=" + this.tailRemainder + ", uniqueBlocks=" + this.uniqueBlocks + ", repetitionRatio=" + this.repetitionRatio + ", topRepeatCount=" + this.topRepeatCount + ", peakLag=" + this.peakLag + ", peakStrength=" + this.peakStrength + ", periodBlocks=" + this.periodBlocks + ", aliasHint=" + this.aliasHint + ", blocks=" + this.blocks + ", summary=" + this.summary + ", windowPeakBytes=" + this.windowPeakBytes + ", dualChannel=" + this.dualChannel + ", scales=" + this.scales + ", familyHits=" + this.familyHits + ", xorDiff=" + this.xorDiff + ")";
    }

    public AgstResult(ModeGuess mode, int blockSize, int totalBlocks, int tailRemainder, int uniqueBlocks, double repetitionRatio, int topRepeatCount, int peakLag, int peakStrength, int periodBlocks, String aliasHint, List<BlockStat> list, String summary, Integer windowPeakBytes, String dualChannel, List<AgstScale> list2, List<FamilyHit> list3, XorDiffResult xorDiff) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(list, "blocks");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(list2, "scales");
        Intrinsics.checkNotNullParameter(list3, "familyHits");
        this.mode = mode;
        this.blockSize = blockSize;
        this.totalBlocks = totalBlocks;
        this.tailRemainder = tailRemainder;
        this.uniqueBlocks = uniqueBlocks;
        this.repetitionRatio = repetitionRatio;
        this.topRepeatCount = topRepeatCount;
        this.peakLag = peakLag;
        this.peakStrength = peakStrength;
        this.periodBlocks = periodBlocks;
        this.aliasHint = aliasHint;
        this.blocks = list;
        this.summary = summary;
        this.windowPeakBytes = windowPeakBytes;
        this.dualChannel = dualChannel;
        this.scales = list2;
        this.familyHits = list3;
        this.xorDiff = xorDiff;
    }

    public /* synthetic */ AgstResult(ModeGuess modeGuess, int i, int i2, int i3, int i4, double d, int i5, int i6, int i7, int i8, String str, List list, String str2, Integer num, String str3, List list2, List list3, XorDiffResult xorDiffResult, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(modeGuess, i, i2, i3, i4, d, i5, i6, i7, i8, str, list, str2, (i9 & 8192) != 0 ? null : num, (i9 & EntropyProbe.MIN_BYTES_FOR_CURVE) != 0 ? null : str3, (32768 & i9) != 0 ? CollectionsKt.emptyList() : list2, (65536 & i9) != 0 ? CollectionsKt.emptyList() : list3, (i9 & 131072) != 0 ? null : xorDiffResult);
    }

    public final ModeGuess getMode() {
        return this.mode;
    }

    public final int getBlockSize() {
        return this.blockSize;
    }

    public final int getTotalBlocks() {
        return this.totalBlocks;
    }

    public final int getTailRemainder() {
        return this.tailRemainder;
    }

    public final int getUniqueBlocks() {
        return this.uniqueBlocks;
    }

    public final double getRepetitionRatio() {
        return this.repetitionRatio;
    }

    public final int getTopRepeatCount() {
        return this.topRepeatCount;
    }

    public final int getPeakLag() {
        return this.peakLag;
    }

    public final int getPeakStrength() {
        return this.peakStrength;
    }

    public final int getPeriodBlocks() {
        return this.periodBlocks;
    }

    public final String getAliasHint() {
        return this.aliasHint;
    }

    public final List<BlockStat> getBlocks() {
        return this.blocks;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final Integer getWindowPeakBytes() {
        return this.windowPeakBytes;
    }

    public final String getDualChannel() {
        return this.dualChannel;
    }

    public final List<AgstScale> getScales() {
        return this.scales;
    }

    public final List<FamilyHit> getFamilyHits() {
        return this.familyHits;
    }

    public final XorDiffResult getXorDiff() {
        return this.xorDiff;
    }

    public final boolean getHasStructure() {
        return this.topRepeatCount >= 2 || this.peakStrength > 0;
    }
}
