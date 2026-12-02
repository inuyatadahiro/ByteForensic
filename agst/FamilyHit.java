package com.example.tkoyu.engine.agst;

import com.example.tkoyu.engine.EncryptionBoundaryMapper;
import com.example.tkoyu.engine.TextForensics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FamilyIndex.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/example/tkoyu/engine/agst/FamilyHit;", "", "fileId", "", "fileName", "", "jaccard", "", "sharedFps", "", "totalFps", "<init>", "(JLjava/lang/String;DII)V", "getFileId", "()J", "getFileName", "()Ljava/lang/String;", "getJaccard", "()D", "getSharedFps", "()I", "getTotalFps", "band", "getBand", "app"}, k = TextForensics.XorTuning.EN_MIN_SPACES, mv = {EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FamilyHit {
    public static final int $stable = 0;
    private final String band;
    private final long fileId;
    private final String fileName;
    private final double jaccard;
    private final int sharedFps;
    private final int totalFps;

    public FamilyHit(long fileId, String fileName, double jaccard, int sharedFps, int totalFps) {
        String str;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.fileId = fileId;
        this.fileName = fileName;
        this.jaccard = jaccard;
        this.sharedFps = sharedFps;
        this.totalFps = totalFps;
        if (this.jaccard > 0.5d) {
            str = "同源/同批次";
        } else {
            str = this.jaccard > 0.1d ? "同家族" : "弱关联";
        }
        this.band = str;
    }

    public final long getFileId() {
        return this.fileId;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final double getJaccard() {
        return this.jaccard;
    }

    public final int getSharedFps() {
        return this.sharedFps;
    }

    public final int getTotalFps() {
        return this.totalFps;
    }

    public final String getBand() {
        return this.band;
    }
}
