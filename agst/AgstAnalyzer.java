package com.example.tkoyu.engine.agst;

import android.content.Context;
import android.net.Uri;
import com.example.tkoyu.engine.EncryptionBoundaryMapper;
import com.example.tkoyu.engine.ForensicEngine;
import com.example.tkoyu.engine.TextForensics;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: AgstAnalyzer.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ,\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015J:\u0010\u0016\u001a\u0004\u0018\u0001H\u0017\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u0002H\u00170\u0019H\u0082\b¢\u0006\u0002\u0010\u001bJ\"\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u000fH\u0002J,\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\"2\u0006\u0010#\u001a\u00020\u0005H\u0002J\u0014\u0010$\u001a\u00020%*\u00020\u001a2\u0006\u0010&\u001a\u00020'H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/example/tkoyu/engine/agst/AgstAnalyzer;", "", "<init>", "()V", "MIN_BYTES", "", "MAX_BYTES", "MIN_ENTROPY", "", "MIN_FAMILY_JACCARD", "shouldRun", "", "r", "Lcom/example/tkoyu/engine/ForensicEngine$AnalysisResult;", "run", "Lcom/example/tkoyu/engine/agst/AgstResult;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "store", "Lcom/example/tkoyu/engine/agst/FingerprintDatabase;", "withStream", "T", "block", "Lkotlin/Function1;", "Ljava/io/InputStream;", "(Landroid/content/Context;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "withDualChannel", "base", "familyHits", "", "Lcom/example/tkoyu/engine/agst/FamilyHit;", "queryFps", "", "excludeFileId", "readPrefix", "", "limit", "", "app"}, k = TextForensics.XorTuning.EN_MIN_SPACES, mv = {EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AgstAnalyzer {
    public static final int $stable = 0;
    public static final AgstAnalyzer INSTANCE = new AgstAnalyzer();
    private static final long MAX_BYTES = 33554432;
    private static final long MIN_BYTES = 16;
    private static final double MIN_ENTROPY = 7.0d;
    private static final double MIN_FAMILY_JACCARD = 0.05d;

    /* compiled from: AgstAnalyzer.kt */
    @Metadata(k = 3, mv = {EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ForensicEngine.Level.values().length];
            try {
                iArr[ForensicEngine.Level.FORMAT_DETERMINED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ForensicEngine.Level.CATEGORY_DETERMINED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AgstAnalyzer() {
    }

    public final boolean shouldRun(ForensicEngine.AnalysisResult r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (r.getSize() < MIN_BYTES || r.getSize() > MAX_BYTES || r.getSize() % MIN_BYTES != 0 || r.getEntropy() < MIN_ENTROPY || r.getTextForensics() != null) {
            return false;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[r.getLevel().ordinal()]) {
            case EncryptionBoundaryMapper.CROSS_VALIDATE_TOL /* 2 */:
                if (!StringsKt.startsWith$default(r.getTopType(), "未知", false, 2, (Object) null)) {
                }
                break;
        }
        return false;
    }

    public static /* synthetic */ AgstResult run$default(AgstAnalyzer agstAnalyzer, Context context, Uri uri, ForensicEngine.AnalysisResult analysisResult, FingerprintDatabase fingerprintDatabase, int i, Object obj) {
        if ((i & 8) != 0) {
            fingerprintDatabase = null;
        }
        return agstAnalyzer.run(context, uri, analysisResult, fingerprintDatabase);
    }

    public final AgstResult run(Context context, Uri uri, ForensicEngine.AnalysisResult r, FingerprintDatabase store) throws FileNotFoundException {
        AgstResult agstResultTranscribe$default;
        XorDiffResult xorDiffResult;
        AgstResult agstResultCopy$default;
        int bs;
        AgstResult agstResultTranscribe$default2;
        InputStream inputStream;
        Throwable th;
        InputStream inputStream2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        ForensicEngine.AnalysisResult analysisResult = r;
        Intrinsics.checkNotNullParameter(analysisResult, "r");
        AgstResult agstResult = null;
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                InputStream inputStream3 = inputStreamOpenInputStream;
                try {
                    agstResultTranscribe$default = AgstCore.transcribe$default(AgstCore.INSTANCE, inputStream3, analysisResult.getSize(), 16, 0, 0, 24, null);
                    CloseableKt.closeFinally(inputStream3, (Throwable) null);
                } finally {
                }
            } else {
                agstResultTranscribe$default = null;
            }
            if (agstResultTranscribe$default == null) {
                return null;
            }
            AgstResult base = agstResultTranscribe$default;
            ArrayList scaleViews = new ArrayList(3);
            scaleViews.add(new AgstScale(base.getBlockSize(), base.getTotalBlocks(), base.getUniqueBlocks(), base.getRepetitionRatio(), base.getTopRepeatCount(), base.getPeakLag(), base.getPeakStrength()));
            int[] iArr = {64, 256};
            int i = 0;
            while (i < 2) {
                int bs2 = iArr[i];
                InputStream inputStreamOpenInputStream2 = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream2 != null) {
                    InputStream inputStream4 = inputStreamOpenInputStream2;
                    try {
                        inputStream2 = inputStream4;
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = inputStream4;
                    }
                    try {
                        AgstCore agstCore = AgstCore.INSTANCE;
                        try {
                            long size = analysisResult.getSize();
                            bs = bs2;
                            inputStream = inputStream4;
                            try {
                                agstResultTranscribe$default2 = AgstCore.transcribe$default(agstCore, inputStream2, size, bs, 0, 0, 24, null);
                                CloseableKt.closeFinally(inputStream, (Throwable) null);
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    throw th;
                                } catch (Throwable th4) {
                                    CloseableKt.closeFinally(inputStream, th);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            inputStream = inputStream4;
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        inputStream = inputStream4;
                        th = th;
                        throw th;
                    }
                } else {
                    bs = bs2;
                    agstResultTranscribe$default2 = null;
                }
                if (agstResultTranscribe$default2 != null) {
                    AgstResult s = agstResultTranscribe$default2;
                    scaleViews.add(new AgstScale(bs, s.getTotalBlocks(), s.getUniqueBlocks(), s.getRepetitionRatio(), s.getTopRepeatCount(), s.getPeakLag(), s.getPeakStrength()));
                }
                i++;
                analysisResult = r;
            }
            AgstResult agstResultCopy$default2 = AgstResult.copy$default(base, null, 0, 0, 0, 0, 0.0d, 0, 0, 0, 0, null, null, null, null, null, scaleViews, null, null, 229375, null);
            AgstResult agstResultWithDualChannel = withDualChannel(context, uri, agstResultCopy$default2);
            if (agstResultWithDualChannel == null) {
                agstResultWithDualChannel = agstResultCopy$default2;
            }
            AgstResult agstResultCopy$default3 = agstResultWithDualChannel;
            if (store != null && agstResultCopy$default3.getHasStructure()) {
                Iterable blocks = agstResultCopy$default3.getBlocks();
                Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(blocks, 10));
                Iterator it = blocks.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((BlockStat) it.next()).getFingerprint()));
                }
                Set fps = CollectionsKt.toSet((List) arrayList);
                long fileId = store.upsert(r.getFileName(), r.getSize(), fps);
                if (fileId >= 0) {
                    agstResultCopy$default3 = AgstResult.copy$default(agstResultCopy$default3, null, 0, 0, 0, 0, 0.0d, 0, 0, 0, 0, null, null, null, null, null, null, familyHits(store, fps, fileId), null, 196607, null);
                }
            }
            InputStream inputStreamOpenInputStream3 = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream3 != null) {
                InputStream inputStream5 = inputStreamOpenInputStream3;
                try {
                    try {
                        byte[] prefix = INSTANCE.readPrefix(inputStream5, 65536);
                        XorDiffResult xorDiffResultXorDiffAnalysis = prefix.length < 512 ? null : AgstCore.INSTANCE.xorDiffAnalysis(prefix);
                        CloseableKt.closeFinally(inputStream5, (Throwable) null);
                        xorDiffResult = xorDiffResultXorDiffAnalysis;
                    } catch (Throwable th7) {
                        th = th7;
                        agstResult = null;
                        Throwable th8 = th;
                        try {
                            throw th8;
                        } catch (Throwable th9) {
                            CloseableKt.closeFinally(inputStream5, th8);
                            throw th9;
                        }
                    }
                } catch (Throwable th10) {
                    th = th10;
                }
            } else {
                xorDiffResult = null;
            }
            if (xorDiffResult == null || (agstResultCopy$default = AgstResult.copy$default(agstResultCopy$default3, null, 0, 0, 0, 0, 0.0d, 0, 0, 0, 0, null, null, null, null, null, null, null, xorDiffResult, 131071, null)) == null) {
                agstResultCopy$default = agstResultCopy$default3;
            }
            return agstResultCopy$default;
        } catch (Exception e) {
            return agstResult;
        }
    }

    private final <T> T withStream(Context context, Uri uri, Function1<? super InputStream, ? extends T> function1) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            return null;
        }
        InputStream inputStream = inputStreamOpenInputStream;
        try {
            T t = (T) function1.invoke(inputStream);
            CloseableKt.closeFinally(inputStream, (Throwable) null);
            return t;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStream, th);
                throw th2;
            }
        }
    }

    private final AgstResult withDualChannel(Context context, Uri uri, AgstResult base) {
        InputStream inputStreamOpenInputStream;
        int[] iArrWindowAutocorr;
        String strDualChannel;
        int blockBytes = base.getBlockSize() * base.getPeakLag();
        if (base.getPeakLag() <= 1 || blockBytes > 512 || (inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri)) == null) {
            return null;
        }
        InputStream inputStream = inputStreamOpenInputStream;
        try {
            byte[] prefix = INSTANCE.readPrefix(inputStream, 65536);
            AgstResult agstResultCopy$default = (prefix.length >= 32 && (strDualChannel = AgstCore.INSTANCE.dualChannel(base.getPeakLag(), base.getBlockSize(), (iArrWindowAutocorr = AgstCore.INSTANCE.windowAutocorr(prefix, 16, blockBytes)))) != null) ? AgstResult.copy$default(base, null, 0, 0, 0, 0, 0.0d, 0, 0, 0, 0, null, null, null, Integer.valueOf(((Number) AgstCore.INSTANCE.windowPeak(iArrWindowAutocorr).component1()).intValue()), strDualChannel, null, null, null, 237567, null) : null;
            CloseableKt.closeFinally(inputStream, (Throwable) null);
            return agstResultCopy$default;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStream, th);
                throw th2;
            }
        }
    }

    private final List<FamilyHit> familyHits(FingerprintDatabase store, Set<Long> set, long excludeFileId) {
        if (set.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List candidates = store.candidatesFor(set);
        if (candidates.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List list = candidates;
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((Number) ((Pair) it.next()).getFirst()).longValue()));
        }
        Map names = store.namesFor(CollectionsKt.toSet((List) arrayList));
        FamilyIndex index = new FamilyIndex();
        for (Pair<Long, Set<Long>> pair : candidates) {
            long fileId = ((Number) pair.component1()).longValue();
            Set fps = (Set) pair.component2();
            String str = names.get(Long.valueOf(fileId));
            if (str == null) {
                str = "未知";
            }
            index.add(fileId, str, fps);
        }
        return index.similarTo(set, 3, MIN_FAMILY_JACCARD, Long.valueOf(excludeFileId));
    }

    private final byte[] readPrefix(InputStream $this$readPrefix, int limit) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buf = new byte[8192];
        int remaining = limit;
        while (remaining > 0) {
            int n = $this$readPrefix.read(buf, 0, Math.min(buf.length, remaining));
            if (n < 0) {
                break;
            }
            out.write(buf, 0, n);
            remaining -= n;
        }
        byte[] byteArray = out.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
