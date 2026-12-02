package com.example.tkoyu.engine.agst;

import com.example.tkoyu.engine.EncryptionBoundaryMapper;
import com.example.tkoyu.engine.TextForensics;
import kotlin.Metadata;

/* compiled from: AgstModels.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/example/tkoyu/engine/agst/AgstScale;", "", "blockSize", "", "totalBlocks", "uniqueBlocks", "repetitionRatio", "", "topRepeatCount", "peakLag", "peakStrength", "<init>", "(IIIDIII)V", "getBlockSize", "()I", "getTotalBlocks", "getUniqueBlocks", "getRepetitionRatio", "()D", "getTopRepeatCount", "getPeakLag", "getPeakStrength", "app"}, k = TextForensics.XorTuning.EN_MIN_SPACES, mv = {EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AgstScale {
    public static final int $stable = 0;
    private final int blockSize;
    private final int peakLag;
    private final int peakStrength;
    private final double repetitionRatio;
    private final int topRepeatCount;
    private final int totalBlocks;
    private final int uniqueBlocks;

    public AgstScale(int blockSize, int totalBlocks, int uniqueBlocks, double repetitionRatio, int topRepeatCount, int peakLag, int peakStrength) {
        this.blockSize = blockSize;
        this.totalBlocks = totalBlocks;
        this.uniqueBlocks = uniqueBlocks;
        this.repetitionRatio = repetitionRatio;
        this.topRepeatCount = topRepeatCount;
        this.peakLag = peakLag;
        this.peakStrength = peakStrength;
    }

    public final int getBlockSize() {
        return this.blockSize;
    }

    public final int getTotalBlocks() {
        return this.totalBlocks;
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
}
