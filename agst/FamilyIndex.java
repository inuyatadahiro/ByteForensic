package com.example.tkoyu.engine.agst;

import com.example.tkoyu.engine.EncryptionBoundaryMapper;
import com.example.tkoyu.engine.TextForensics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FamilyIndex.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\fJ\"\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\fJ?\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\b\b\u0002\u0010\u001e\u001a\u00020\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\u00172\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010!R6\u0010\u0004\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005j\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n`\bX\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u000b\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u0005j\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Lcom/example/tkoyu/engine/agst/FamilyIndex;", "", "<init>", "()V", "inverted", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "names", "", "fpSets", "", "fileCount", "", "getFileCount", "()I", "add", "", "fileId", "fileName", "fingerprints", "jaccard", "", "a", "b", "similarTo", "", "Lcom/example/tkoyu/engine/agst/FamilyHit;", "query", "topN", "minJaccard", "excludeFileId", "(Ljava/util/Set;IDLjava/lang/Long;)Ljava/util/List;", "app"}, k = TextForensics.XorTuning.EN_MIN_SPACES, mv = {EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FamilyIndex {
    public static final int $stable = 8;
    private final HashMap<Long, Set<Long>> inverted = new HashMap<>();
    private final HashMap<Long, String> names = new HashMap<>();
    private final HashMap<Long, Set<Long>> fpSets = new HashMap<>();

    public final int getFileCount() {
        return this.fpSets.size();
    }

    public final void add(long fileId, String fileName, Set<Long> set) {
        LinkedHashSet linkedHashSet;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(set, "fingerprints");
        if (set.isEmpty()) {
            return;
        }
        this.fpSets.put(Long.valueOf(fileId), set);
        this.names.put(Long.valueOf(fileId), fileName);
        Iterable iterableEntrySet = this.inverted.entrySet();
        Intrinsics.checkNotNullExpressionValue(iterableEntrySet, "<get-entries>(...)");
        Collection arrayList = new ArrayList();
        for (Object obj : iterableEntrySet) {
            if (((Set) ((Map.Entry) obj).getValue()).contains(Long.valueOf(fileId))) {
                arrayList.add(obj);
            }
        }
        Iterable iterable = (List) arrayList;
        Collection arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add((Long) ((Map.Entry) it.next()).getKey());
        }
        List removed = (List) arrayList2;
        Iterator it2 = removed.iterator();
        while (it2.hasNext()) {
            long fp = ((Number) it2.next()).longValue();
            Set<Long> set2 = this.inverted.get(Long.valueOf(fp));
            if (set2 != null) {
                set2.remove(Long.valueOf(fileId));
            }
            Set<Long> set3 = this.inverted.get(Long.valueOf(fp));
            if (set3 == null || set3.isEmpty()) {
                this.inverted.remove(Long.valueOf(fp));
            }
        }
        Iterator<Long> it3 = set.iterator();
        while (it3.hasNext()) {
            long fp2 = it3.next().longValue();
            Map map = this.inverted;
            Long lValueOf = Long.valueOf(fp2);
            Set<Long> set4 = map.get(lValueOf);
            if (set4 == null) {
                linkedHashSet = new LinkedHashSet();
                map.put(lValueOf, linkedHashSet);
            } else {
                linkedHashSet = set4;
            }
            linkedHashSet.add(Long.valueOf(fileId));
        }
    }

    public final double jaccard(Set<Long> set, Set<Long> set2) {
        Intrinsics.checkNotNullParameter(set, "a");
        Intrinsics.checkNotNullParameter(set2, "b");
        if (set.isEmpty() || set2.isEmpty()) {
            return 0.0d;
        }
        int inter = 0;
        Iterator<Long> it = set.iterator();
        while (it.hasNext()) {
            long fp = it.next().longValue();
            if (set2.contains(Long.valueOf(fp))) {
                inter++;
            }
        }
        return inter / ((set.size() + set2.size()) - inter);
    }

    public final List<FamilyHit> similarTo(Set<Long> set, int topN, double minJaccard, Long excludeFileId) {
        LinkedHashSet linkedHashSet;
        Set<Long> set2 = set;
        Intrinsics.checkNotNullParameter(set2, "query");
        if (set2.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        LinkedHashMap candidates = new LinkedHashMap();
        Iterator<Long> it = set2.iterator();
        while (it.hasNext()) {
            long fp = it.next().longValue();
            Set<Long> set3 = this.inverted.get(Long.valueOf(fp));
            if (set3 != null) {
                Iterator<Long> it2 = set3.iterator();
                while (it2.hasNext()) {
                    long fileId = it2.next().longValue();
                    if (excludeFileId == null || fileId != excludeFileId.longValue()) {
                        LinkedHashMap linkedHashMap = candidates;
                        Long lValueOf = Long.valueOf(fileId);
                        Object obj = linkedHashMap.get(lValueOf);
                        if (obj == null) {
                            linkedHashSet = new LinkedHashSet();
                            linkedHashMap.put(lValueOf, linkedHashSet);
                        } else {
                            linkedHashSet = obj;
                        }
                        ((Set) linkedHashSet).add(Long.valueOf(fp));
                    }
                }
            }
        }
        Iterable iterableEntrySet = candidates.entrySet();
        Intrinsics.checkNotNullExpressionValue(iterableEntrySet, "<get-entries>(...)");
        Iterable<Map.Entry> iterable = iterableEntrySet;
        Collection arrayList = new ArrayList();
        for (Map.Entry entry : iterable) {
            Intrinsics.checkNotNull(entry);
            LinkedHashMap candidates2 = candidates;
            Object key = entry.getKey();
            Iterable iterable2 = iterable;
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            Long l = (Long) key;
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            Set set4 = (Set) value;
            Set set5 = this.fpSets.get(l);
            FamilyHit familyHit = null;
            if (set5 != null) {
                double dJaccard = jaccard(set2, set5);
                if (dJaccard >= minJaccard) {
                    long jLongValue = l.longValue();
                    String str = this.names.get(l);
                    if (str == null) {
                        str = "未知";
                    }
                    familyHit = new FamilyHit(jLongValue, str, dJaccard, set4.size(), set5.size());
                }
            }
            if (familyHit != null) {
                arrayList.add(familyHit);
            }
            set2 = set;
            candidates = candidates2;
            iterable = iterable2;
        }
        return CollectionsKt.take(CollectionsKt.sortedWith((List) arrayList, new Comparator() { // from class: com.example.tkoyu.engine.agst.FamilyIndex$similarTo$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Double.valueOf(((FamilyHit) t2).getJaccard()), Double.valueOf(((FamilyHit) t).getJaccard()));
            }
        }), topN);
    }
}
