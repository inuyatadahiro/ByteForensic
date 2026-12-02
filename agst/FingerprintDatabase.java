package com.example.tkoyu.engine.agst;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import com.example.tkoyu.engine.EncryptionBoundaryMapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FingerprintDatabase.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0006\u0010\u000e\u001a\u00020\fJ$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015J,\u0010\u0016\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00150\u00180\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015J \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00120\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u00152\u0006\u0010\u001e\u001a\u00020\u0010H\u0002J\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006!"}, d2 = {"Lcom/example/tkoyu/engine/agst/FingerprintDatabase;", "Landroid/database/sqlite/SQLiteOpenHelper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onCreate", "", "db", "Landroid/database/sqlite/SQLiteDatabase;", "onUpgrade", "oldVersion", "", "newVersion", "fileCount", "upsert", "", "fileName", "", "size", "fingerprints", "", "candidatesFor", "", "Lkotlin/Pair;", "query", "namesFor", "", "ids", "readFingerprints", "fileId", "trimToCapacity", "Companion", "app"}, k = 1, mv = {EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FingerprintDatabase extends SQLiteOpenHelper {
    private static final String DB_NAME = "agst_family.db";
    private static final int DB_VERSION = 1;
    public static final int MAX_FILES = 300;
    public static final int MAX_FPS_PER_FILE = 4096;
    private static final int TRIM_BATCH = 50;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FingerprintDatabase(Context context) {
        super(context.getApplicationContext(), DB_NAME, (SQLiteDatabase.CursorFactory) null, 1);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) throws SQLException {
        Intrinsics.checkNotNullParameter(db, "db");
        db.execSQL("CREATE TABLE family_files (\n    id INTEGER PRIMARY KEY AUTOINCREMENT,\n    name TEXT NOT NULL,\n    size INTEGER NOT NULL,\n    analyzed_at INTEGER NOT NULL\n)");
        db.execSQL("CREATE TABLE family_fps (\n    fp INTEGER NOT NULL,\n    file_id INTEGER NOT NULL,\n    PRIMARY KEY (fp, file_id)\n)");
        db.execSQL("CREATE INDEX idx_family_fp ON family_fps(fp)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) throws SQLException {
        Intrinsics.checkNotNullParameter(db, "db");
        db.execSQL("DROP TABLE IF EXISTS family_fps");
        db.execSQL("DROP TABLE IF EXISTS family_files");
        onCreate(db);
    }

    public final int fileCount() {
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT COUNT(*) FROM family_files", null);
        try {
            Cursor cursor = cursorRawQuery;
            int i = cursor.moveToFirst() ? cursor.getInt(0) : 0;
            CloseableKt.closeFinally(cursorRawQuery, (Throwable) null);
            return i;
        } finally {
        }
    }

    public final long upsert(String fileName, long size, Set<Long> set) throws SQLException {
        long fileId;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(set, "fingerprints");
        if (set.isEmpty()) {
            return -1L;
        }
        SQLiteDatabase db = getWritableDatabase();
        Intrinsics.checkNotNull(db);
        trimToCapacity(db);
        Cursor cursorQuery = db.query("family_files", new String[]{"id"}, "name = ? AND size = ?", new String[]{fileName, String.valueOf(size)}, null, null, null, "1");
        try {
            Cursor cursor = cursorQuery;
            long fileId2 = cursor.moveToFirst() ? cursor.getLong(0) : -1L;
            CloseableKt.closeFinally(cursorQuery, (Throwable) null);
            if (fileId2 < 0) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("name", fileName);
                contentValues.put("size", Long.valueOf(size));
                contentValues.put("analyzed_at", Long.valueOf(System.currentTimeMillis()));
                Unit unit = Unit.INSTANCE;
                fileId = db.insertOrThrow("family_files", null, contentValues);
            } else {
                db.delete("family_fps", "file_id = ?", new String[]{String.valueOf(fileId2)});
                fileId = fileId2;
            }
            Set capped = set.size() <= 4096 ? set : CollectionsKt.toSet(CollectionsKt.take(set, 4096));
            SQLiteStatement stmt = db.compileStatement("INSERT OR IGNORE INTO family_fps (fp, file_id) VALUES (?, ?)");
            Iterator<Long> it = capped.iterator();
            while (it.hasNext()) {
                long fp = it.next().longValue();
                stmt.bindLong(1, fp);
                stmt.bindLong(2, fileId);
                stmt.executeInsert();
            }
            stmt.close();
            return fileId;
        } finally {
        }
    }

    public final List<Pair<Long, Set<Long>>> candidatesFor(Set<Long> set) {
        Object obj;
        Intrinsics.checkNotNullParameter(set, "query");
        if (set.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Map out = new LinkedHashMap();
        Iterator it = CollectionsKt.chunked(set, 500).iterator();
        while (it.hasNext()) {
            Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT fp, file_id FROM family_fps WHERE fp IN (" + CollectionsKt.joinToString$default((List) it.next(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + ")", null);
            try {
                Cursor cursor = cursorRawQuery;
                while (cursor.moveToNext()) {
                    Map map = out;
                    Long lValueOf = Long.valueOf(cursor.getLong(1));
                    Object obj2 = map.get(lValueOf);
                    if (obj2 == null) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        map.put(lValueOf, linkedHashSet);
                        obj = linkedHashSet;
                    } else {
                        obj = obj2;
                    }
                    ((Set) obj).add(Long.valueOf(cursor.getLong(0)));
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorRawQuery, (Throwable) null);
            } finally {
            }
        }
        Map map2 = out;
        Collection arrayList = new ArrayList(map2.size());
        for (Map.Entry entry : map2.entrySet()) {
            long jLongValue = ((Number) entry.getKey()).longValue();
            arrayList.add(TuplesKt.to(Long.valueOf(jLongValue), readFingerprints(jLongValue)));
        }
        return (List) arrayList;
    }

    public final Map<Long, String> namesFor(Set<Long> set) {
        Intrinsics.checkNotNullParameter(set, "ids");
        if (set.isEmpty()) {
            return MapsKt.emptyMap();
        }
        HashMap out = new HashMap();
        Iterator it = CollectionsKt.chunked(set, 500).iterator();
        while (it.hasNext()) {
            Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT id, name FROM family_files WHERE id IN (" + CollectionsKt.joinToString$default((List) it.next(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + ")", null);
            try {
                Cursor cursor = cursorRawQuery;
                while (cursor.moveToNext()) {
                    out.put(Long.valueOf(cursor.getLong(0)), cursor.getString(1));
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorRawQuery, (Throwable) null);
            } finally {
            }
        }
        return out;
    }

    private final Set<Long> readFingerprints(long fileId) {
        HashSet out = new HashSet();
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT fp FROM family_fps WHERE file_id = ?", new String[]{String.valueOf(fileId)});
        try {
            Cursor cursor = cursorRawQuery;
            while (cursor.moveToNext()) {
                out.add(Long.valueOf(cursor.getLong(0)));
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursorRawQuery, (Throwable) null);
            return out;
        } finally {
        }
    }

    private final void trimToCapacity(SQLiteDatabase db) throws SQLException {
        Cursor cursorRawQuery = db.rawQuery("SELECT COUNT(*) FROM family_files", null);
        try {
            Cursor cursor = cursorRawQuery;
            if (cursor.moveToFirst() && cursor.getInt(0) > 300) {
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorRawQuery, (Throwable) null);
                db.execSQL("DELETE FROM family_files WHERE id IN (SELECT id FROM family_files ORDER BY analyzed_at ASC LIMIT 50)");
                db.execSQL("DELETE FROM family_fps WHERE file_id NOT IN (SELECT id FROM family_files)");
                return;
            }
            CloseableKt.closeFinally(cursorRawQuery, (Throwable) null);
        } finally {
        }
    }

    /* compiled from: FingerprintDatabase.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/example/tkoyu/engine/agst/FingerprintDatabase$Companion;", "", "<init>", "()V", "DB_NAME", "", "DB_VERSION", "", "MAX_FPS_PER_FILE", "MAX_FILES", "TRIM_BATCH", "app"}, k = 1, mv = {EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, EncryptionBoundaryMapper.CROSS_VALIDATE_TOL, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
