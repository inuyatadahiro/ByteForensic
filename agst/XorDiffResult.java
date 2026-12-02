package com.example.tkoyu.engine.agst;

import com.example.tkoyu.engine.EncryptionBoundaryMapper;
import com.example.tkoyu.engine.TextForensics;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AgstModels.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b,\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\f\u0012\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\f¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\t\u00103\u001a\u00020\u000eHÆ\u0003J\t\u00104\u001a\u00020\u0010HÆ\u0003J\t\u00105\u001a\u00020\u0012HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\u0015\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\fHÆ\u0003J\u0015\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\fHÆ\u0003J©\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00052\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\f2\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\fHÆ\u0001J\u0013\u0010:\u001a\u00020\b2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\u0003HÖ\u0001J\t\u0010=\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"¨\u0006>"}, d2 = {"Lcom/example/tkoyu/engine/agst/XorDiffResult;", "", "keyLen", "", "profileMean", "", "adjacentMean", "singleByte", "", "multiByte", "structural", "boneColumns", "", "profile", "", "signature", "", "summary", "", "adjacentProbeMean", "diffMap", "diffMapControl", "<init>", "(IDDZZZLjava/util/List;[DJLjava/lang/String;DLjava/util/List;Ljava/util/List;)V", "getKeyLen", "()I", "getProfileMean", "()D", "getAdjacentMean", "getSingleByte", "()Z", "getMultiByte", "getStructural", "getBoneColumns", "()Ljava/util/List;", "getProfile", "()[D", "getSignature", "()J", "getSummary", "()Ljava/lang/String;", "getAdjacentProbeMean", "getDiffMap", "getDiffMapControl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "app"}, k = TextForensics.XorTuning.EN_MIN_SPACES, mv = {EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class XorDiffResult {
    public static final int $stable = 8;
    private final double adjacentMean;
    private final double adjacentProbeMean;
    private final List<Integer> boneColumns;
    private final List<List<Double>> diffMap;
    private final List<List<Double>> diffMapControl;
    private final int keyLen;
    private final boolean multiByte;
    private final double[] profile;
    private final double profileMean;
    private final long signature;
    private final boolean singleByte;
    private final boolean structural;
    private final String summary;

    public static /* synthetic */ XorDiffResult copy$default(XorDiffResult xorDiffResult, int i, double d, double d2, boolean z, boolean z2, boolean z3, List list, double[] dArr, long j, String str, double d3, List list2, List list3, int i2, Object obj) {
        double d4;
        double d5;
        int i3 = (i2 & 1) != 0 ? xorDiffResult.keyLen : i;
        double d6 = (i2 & 2) != 0 ? xorDiffResult.profileMean : d;
        double d7 = (i2 & 4) != 0 ? xorDiffResult.adjacentMean : d2;
        boolean z4 = (i2 & 8) != 0 ? xorDiffResult.singleByte : z;
        boolean z5 = (i2 & 16) != 0 ? xorDiffResult.multiByte : z2;
        boolean z6 = (i2 & 32) != 0 ? xorDiffResult.structural : z3;
        List list4 = (i2 & 64) != 0 ? xorDiffResult.boneColumns : list;
        double[] dArr2 = (i2 & 128) != 0 ? xorDiffResult.profile : dArr;
        long j2 = (i2 & 256) != 0 ? xorDiffResult.signature : j;
        String str2 = (i2 & 512) != 0 ? xorDiffResult.summary : str;
        int i4 = i3;
        if ((i2 & 1024) != 0) {
            d4 = d6;
            d5 = xorDiffResult.adjacentProbeMean;
        } else {
            d4 = d6;
            d5 = d3;
        }
        return xorDiffResult.copy(i4, d4, d7, z4, z5, z6, list4, dArr2, j2, str2, d5, (i2 & 2048) != 0 ? xorDiffResult.diffMap : list2, (i2 & 4096) != 0 ? xorDiffResult.diffMapControl : list3);
    }

    public final int component1() {
        return this.keyLen;
    }

    public final String component10() {
        return this.summary;
    }

    public final double component11() {
        return this.adjacentProbeMean;
    }

    public final List<List<Double>> component12() {
        return this.diffMap;
    }

    public final List<List<Double>> component13() {
        return this.diffMapControl;
    }

    public final double component2() {
        return this.profileMean;
    }

    public final double component3() {
        return this.adjacentMean;
    }

    public final boolean component4() {
        return this.singleByte;
    }

    public final boolean component5() {
        return this.multiByte;
    }

    public final boolean component6() {
        return this.structural;
    }

    public final List<Integer> component7() {
        return this.boneColumns;
    }

    public final double[] component8() {
        return this.profile;
    }

    public final long component9() {
        return this.signature;
    }

    public final XorDiffResult copy(int i, double d, double d2, boolean z, boolean z2, boolean z3, List<Integer> list, double[] dArr, long j, String str, double d3, List<? extends List<Double>> list2, List<? extends List<Double>> list3) {
        Intrinsics.checkNotNullParameter(list, "boneColumns");
        Intrinsics.checkNotNullParameter(dArr, "profile");
        Intrinsics.checkNotNullParameter(str, "summary");
        Intrinsics.checkNotNullParameter(list2, "diffMap");
        Intrinsics.checkNotNullParameter(list3, "diffMapControl");
        return new XorDiffResult(i, d, d2, z, z2, z3, list, dArr, j, str, d3, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XorDiffResult)) {
            return false;
        }
        XorDiffResult xorDiffResult = (XorDiffResult) obj;
        return this.keyLen == xorDiffResult.keyLen && Double.compare(this.profileMean, xorDiffResult.profileMean) == 0 && Double.compare(this.adjacentMean, xorDiffResult.adjacentMean) == 0 && this.singleByte == xorDiffResult.singleByte && this.multiByte == xorDiffResult.multiByte && this.structural == xorDiffResult.structural && Intrinsics.areEqual(this.boneColumns, xorDiffResult.boneColumns) && Intrinsics.areEqual(this.profile, xorDiffResult.profile) && this.signature == xorDiffResult.signature && Intrinsics.areEqual(this.summary, xorDiffResult.summary) && Double.compare(this.adjacentProbeMean, xorDiffResult.adjacentProbeMean) == 0 && Intrinsics.areEqual(this.diffMap, xorDiffResult.diffMap) && Intrinsics.areEqual(this.diffMapControl, xorDiffResult.diffMapControl);
    }

    public int hashCode() {
        return (((((((((((((((((((((((Integer.hashCode(this.keyLen) * 31) + Double.hashCode(this.profileMean)) * 31) + Double.hashCode(this.adjacentMean)) * 31) + Boolean.hashCode(this.singleByte)) * 31) + Boolean.hashCode(this.multiByte)) * 31) + Boolean.hashCode(this.structural)) * 31) + this.boneColumns.hashCode()) * 31) + Arrays.hashCode(this.profile)) * 31) + Long.hashCode(this.signature)) * 31) + this.summary.hashCode()) * 31) + Double.hashCode(this.adjacentProbeMean)) * 31) + this.diffMap.hashCode()) * 31) + this.diffMapControl.hashCode();
    }

    public String toString() {
        return "XorDiffResult(keyLen=" + this.keyLen + ", profileMean=" + this.profileMean + ", adjacentMean=" + this.adjacentMean + ", singleByte=" + this.singleByte + ", multiByte=" + this.multiByte + ", structural=" + this.structural + ", boneColumns=" + this.boneColumns + ", profile=" + Arrays.toString(this.profile) + ", signature=" + this.signature + ", summary=" + this.summary + ", adjacentProbeMean=" + this.adjacentProbeMean + ", diffMap=" + this.diffMap + ", diffMapControl=" + this.diffMapControl + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public XorDiffResult(int keyLen, double profileMean, double adjacentMean, boolean singleByte, boolean multiByte, boolean structural, List<Integer> list, double[] profile, long signature, String summary, double adjacentProbeMean, List<? extends List<Double>> list2, List<? extends List<Double>> list3) {
        Intrinsics.checkNotNullParameter(list, "boneColumns");
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(list2, "diffMap");
        Intrinsics.checkNotNullParameter(list3, "diffMapControl");
        this.keyLen = keyLen;
        this.profileMean = profileMean;
        this.adjacentMean = adjacentMean;
        this.singleByte = singleByte;
        this.multiByte = multiByte;
        this.structural = structural;
        this.boneColumns = list;
        this.profile = profile;
        this.signature = signature;
        this.summary = summary;
        this.adjacentProbeMean = adjacentProbeMean;
        this.diffMap = list2;
        this.diffMapControl = list3;
    }

    public /* synthetic */ XorDiffResult(int i, double d, double d2, boolean z, boolean z2, boolean z3, List list, double[] dArr, long j, String str, double d3, List list2, List list3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, d, d2, z, z2, z3, list, dArr, j, str, (i2 & 1024) != 0 ? 0.0d : d3, (i2 & 2048) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 4096) != 0 ? CollectionsKt.emptyList() : list3);
    }

    public final int getKeyLen() {
        return this.keyLen;
    }

    public final double getProfileMean() {
        return this.profileMean;
    }

    public final double getAdjacentMean() {
        return this.adjacentMean;
    }

    public final boolean getSingleByte() {
        return this.singleByte;
    }

    public final boolean getMultiByte() {
        return this.multiByte;
    }

    public final boolean getStructural() {
        return this.structural;
    }

    public final List<Integer> getBoneColumns() {
        return this.boneColumns;
    }

    public final double[] getProfile() {
        return this.profile;
    }

    public final long getSignature() {
        return this.signature;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final double getAdjacentProbeMean() {
        return this.adjacentProbeMean;
    }

    public final List<List<Double>> getDiffMap() {
        return this.diffMap;
    }

    public final List<List<Double>> getDiffMapControl() {
        return this.diffMapControl;
    }
}
