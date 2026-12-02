package com.example.tkoyu.engine.agst;

import com.example.tkoyu.engine.EncryptionBoundaryMapper;
import com.example.tkoyu.engine.TextForensics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AgstModels.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/example/tkoyu/engine/agst/BlockStat;", "", "index", "", "fingerprint", "", "count", "label", "Lcom/example/tkoyu/engine/agst/ChunkLabel;", "<init>", "(IJILcom/example/tkoyu/engine/agst/ChunkLabel;)V", "getIndex", "()I", "getFingerprint", "()J", "getCount", "getLabel", "()Lcom/example/tkoyu/engine/agst/ChunkLabel;", "app"}, k = TextForensics.XorTuning.EN_MIN_SPACES, mv = {EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BlockStat {
    public static final int $stable = 0;
    private final int count;
    private final long fingerprint;
    private final int index;
    private final ChunkLabel label;

    public BlockStat(int index, long fingerprint, int count, ChunkLabel label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.index = index;
        this.fingerprint = fingerprint;
        this.count = count;
        this.label = label;
    }

    public final int getIndex() {
        return this.index;
    }

    public final long getFingerprint() {
        return this.fingerprint;
    }

    public final int getCount() {
        return this.count;
    }

    public final ChunkLabel getLabel() {
        return this.label;
    }
}
