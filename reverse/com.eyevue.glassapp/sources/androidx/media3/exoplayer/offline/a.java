package androidx.media3.exoplayer.offline;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.StreamKey;
import com.watchfun.voicenotes.CommonWebViewActivity;
import defpackage.adh;
import defpackage.be4;
import defpackage.f4h;
import defpackage.g2;
import defpackage.gh3;
import defpackage.hfa;
import defpackage.je4;
import defpackage.jf4;
import defpackage.jh3;
import defpackage.jo7;
import defpackage.k07;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.r80;
import defpackage.x8h;
import defpackage.xyh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class a implements xyh {
    public static final int A = 4;
    public static final int B = 5;
    public static final int C = 6;
    public static final int D = 7;
    public static final int E = 8;
    public static final int F = 9;
    public static final int G = 10;
    public static final int H = 11;
    public static final int I = 12;
    public static final int J = 13;
    public static final int K = 14;
    public static final String L = "id = ?";
    public static final String M = "state = 2";
    public static final String P = "(id TEXT PRIMARY KEY NOT NULL,mime_type TEXT,uri TEXT NOT NULL,stream_keys TEXT NOT NULL,custom_cache_key TEXT,data BLOB NOT NULL,state INTEGER NOT NULL,start_time_ms INTEGER NOT NULL,update_time_ms INTEGER NOT NULL,content_length INTEGER NOT NULL,stop_reason INTEGER NOT NULL,failure_reason INTEGER NOT NULL,percent_downloaded REAL NOT NULL,bytes_downloaded INTEGER NOT NULL,key_set_id BLOB NOT NULL)";
    public static final String Q = "1";
    public static final String f = "ExoPlayerDownloads";

    @mkh
    public static final int g = 3;
    public static final String h = "id";
    public static final String m = "data";
    public static final String r = "stop_reason";
    public static final int w = 0;
    public static final int x = 1;
    public static final int y = 2;
    public static final int z = 3;
    public final String a;
    public final String b;
    public final jh3 c;
    public final Object d;

    @k07("initializationLock")
    public boolean e;
    public static final String N = getStateQuery(3, 4);
    public static final String i = "mime_type";
    public static final String j = "uri";
    public static final String k = "stream_keys";
    public static final String l = "custom_cache_key";
    public static final String n = "state";
    public static final String o = "start_time_ms";
    public static final String p = "update_time_ms";
    public static final String q = "content_length";
    public static final String s = "failure_reason";
    public static final String t = "percent_downloaded";
    public static final String u = "bytes_downloaded";
    public static final String v = "key_set_id";
    public static final String[] O = {"id", i, j, k, l, "data", n, o, p, q, "stop_reason", s, t, u, v};

    public static final class b implements je4 {
        public final Cursor a;

        @Override // defpackage.je4, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.a.close();
        }

        @Override // defpackage.je4
        public int getCount() {
            return this.a.getCount();
        }

        @Override // defpackage.je4
        public be4 getDownload() {
            return a.getDownloadForCurrentRow(this.a);
        }

        @Override // defpackage.je4
        public int getPosition() {
            return this.a.getPosition();
        }

        @Override // defpackage.je4
        public boolean isClosed() {
            return this.a.isClosed();
        }

        @Override // defpackage.je4
        public boolean moveToPosition(int i) {
            return this.a.moveToPosition(i);
        }

        private b(Cursor cursor) {
            this.a = cursor;
        }
    }

    public a(jh3 jh3Var) {
        this(jh3Var, "");
    }

    @mkh
    public static String b(List<StreamKey> list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            StreamKey streamKey = list.get(i2);
            sb.append(streamKey.a);
            sb.append(jo7.c);
            sb.append(streamKey.b);
            sb.append(jo7.c);
            sb.append(streamKey.c);
            sb.append(g2.g);
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    private static List<StreamKey> decodeStreamKeys(@l1b String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        for (String str2 : x8h.split(str, ",")) {
            String[] strArrSplit = x8h.split(str2, "\\.");
            r80.checkState(strArrSplit.length == 3);
            arrayList.add(new StreamKey(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2])));
        }
        return arrayList;
    }

    private void ensureInitialized() throws gh3 {
        synchronized (this.d) {
            if (this.e) {
                return;
            }
            try {
                int version = adh.getVersion(this.c.getReadableDatabase(), 0, this.a);
                if (version != 3) {
                    SQLiteDatabase writableDatabase = this.c.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        adh.setVersion(writableDatabase, 0, this.a, 3);
                        List<be4> listLoadDownloadsFromVersion2 = version == 2 ? loadDownloadsFromVersion2(writableDatabase) : new ArrayList<>();
                        writableDatabase.execSQL("DROP TABLE IF EXISTS " + this.b);
                        writableDatabase.execSQL("CREATE TABLE " + this.b + com.blankj.utilcode.util.f.z + P);
                        Iterator<be4> it = listLoadDownloadsFromVersion2.iterator();
                        while (it.hasNext()) {
                            putDownloadInternal(it.next(), writableDatabase);
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                this.e = true;
            } catch (SQLException e) {
                throw new gh3(e);
            }
        }
    }

    private Cursor getCursor(String str, @l1b String[] strArr) throws gh3 {
        try {
            return this.c.getReadableDatabase().query(this.b, O, str, strArr, null, null, "start_time_ms ASC");
        } catch (SQLiteException e) {
            throw new gh3(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static be4 getDownloadForCurrentRow(Cursor cursor) {
        byte[] blob = cursor.getBlob(14);
        DownloadRequest.b streamKeys = new DownloadRequest.b((String) r80.checkNotNull(cursor.getString(0)), Uri.parse((String) r80.checkNotNull(cursor.getString(2)))).setMimeType(cursor.getString(1)).setStreamKeys(decodeStreamKeys(cursor.getString(3)));
        if (blob.length <= 0) {
            blob = null;
        }
        DownloadRequest downloadRequestBuild = streamKeys.setKeySetId(blob).setCustomCacheKey(cursor.getString(4)).setData(cursor.getBlob(5)).build();
        jf4 jf4Var = new jf4();
        jf4Var.a = cursor.getLong(13);
        jf4Var.b = cursor.getFloat(12);
        int i2 = cursor.getInt(6);
        return new be4(downloadRequestBuild, i2, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i2 == 4 ? cursor.getInt(11) : 0, jf4Var);
    }

    private static be4 getDownloadForCurrentRowV2(Cursor cursor) {
        DownloadRequest downloadRequestBuild = new DownloadRequest.b((String) r80.checkNotNull(cursor.getString(0)), Uri.parse((String) r80.checkNotNull(cursor.getString(2)))).setMimeType(inferMimeType(cursor.getString(1))).setStreamKeys(decodeStreamKeys(cursor.getString(3))).setCustomCacheKey(cursor.getString(4)).setData(cursor.getBlob(5)).build();
        jf4 jf4Var = new jf4();
        jf4Var.a = cursor.getLong(13);
        jf4Var.b = cursor.getFloat(12);
        int i2 = cursor.getInt(6);
        return new be4(downloadRequestBuild, i2, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i2 == 4 ? cursor.getInt(11) : 0, jf4Var);
    }

    private static String getStateQuery(int... iArr) {
        if (iArr.length == 0) {
            return "1";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(n);
        sb.append(" IN (");
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (i2 > 0) {
                sb.append(g2.g);
            }
            sb.append(iArr[i2]);
        }
        sb.append(')');
        return sb.toString();
    }

    private static String inferMimeType(@l1b String str) {
        if ("dash".equals(str)) {
            return hfa.v0;
        }
        if ("hls".equals(str)) {
            return hfa.w0;
        }
        return "ss".equals(str) ? hfa.x0 : hfa.F;
    }

    private List<be4> loadDownloadsFromVersion2(SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        if (!x8h.tableExists(sQLiteDatabase, this.b)) {
            return arrayList;
        }
        Cursor cursorQuery = sQLiteDatabase.query(this.b, new String[]{"id", CommonWebViewActivity.N, j, k, l, "data", n, o, p, q, "stop_reason", s, t, u}, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(getDownloadForCurrentRowV2(cursorQuery));
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    private void putDownloadInternal(be4 be4Var, SQLiteDatabase sQLiteDatabase) {
        byte[] bArr = be4Var.a.e;
        if (bArr == null) {
            bArr = x8h.f;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", be4Var.a.a);
        contentValues.put(i, be4Var.a.c);
        contentValues.put(j, be4Var.a.b.toString());
        contentValues.put(k, b(be4Var.a.d));
        contentValues.put(l, be4Var.a.f);
        contentValues.put("data", be4Var.a.m);
        contentValues.put(n, Integer.valueOf(be4Var.b));
        contentValues.put(o, Long.valueOf(be4Var.c));
        contentValues.put(p, Long.valueOf(be4Var.d));
        contentValues.put(q, Long.valueOf(be4Var.e));
        contentValues.put("stop_reason", Integer.valueOf(be4Var.f));
        contentValues.put(s, Integer.valueOf(be4Var.g));
        contentValues.put(t, Float.valueOf(be4Var.getPercentDownloaded()));
        contentValues.put(u, Long.valueOf(be4Var.getBytesDownloaded()));
        contentValues.put(v, bArr);
        sQLiteDatabase.replaceOrThrow(this.b, null, contentValues);
    }

    @Override // defpackage.se4
    @l1b
    public be4 getDownload(String str) throws gh3 {
        ensureInitialized();
        try {
            Cursor cursor = getCursor("id = ?", new String[]{str});
            try {
                if (cursor.getCount() == 0) {
                    cursor.close();
                    return null;
                }
                cursor.moveToNext();
                be4 downloadForCurrentRow = getDownloadForCurrentRow(cursor);
                cursor.close();
                return downloadForCurrentRow;
            } catch (Throwable th) {
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (SQLiteException e) {
            throw new gh3(e);
        }
        throw new gh3(e);
    }

    @Override // defpackage.se4
    public je4 getDownloads(int... iArr) throws gh3 {
        ensureInitialized();
        return new b(getCursor(getStateQuery(iArr), null));
    }

    @Override // defpackage.xyh
    public void putDownload(be4 be4Var) throws gh3 {
        ensureInitialized();
        try {
            putDownloadInternal(be4Var, this.c.getWritableDatabase());
        } catch (SQLiteException e) {
            throw new gh3(e);
        }
    }

    @Override // defpackage.xyh
    public void removeDownload(String str) throws gh3 {
        ensureInitialized();
        try {
            this.c.getWritableDatabase().delete(this.b, "id = ?", new String[]{str});
        } catch (SQLiteException e) {
            throw new gh3(e);
        }
    }

    @Override // defpackage.xyh
    public void setDownloadingStatesToQueued() throws gh3 {
        ensureInitialized();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(n, (Integer) 0);
            this.c.getWritableDatabase().update(this.b, contentValues, M, null);
        } catch (SQLException e) {
            throw new gh3(e);
        }
    }

    @Override // defpackage.xyh
    public void setStatesToRemoving() throws gh3 {
        ensureInitialized();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(n, (Integer) 5);
            contentValues.put(s, (Integer) 0);
            this.c.getWritableDatabase().update(this.b, contentValues, null, null);
        } catch (SQLException e) {
            throw new gh3(e);
        }
    }

    @Override // defpackage.xyh
    public void setStopReason(int i2) throws gh3 {
        ensureInitialized();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i2));
            this.c.getWritableDatabase().update(this.b, contentValues, N, null);
        } catch (SQLException e) {
            throw new gh3(e);
        }
    }

    public a(jh3 jh3Var, String str) {
        this.a = str;
        this.c = jh3Var;
        this.b = f + str;
        this.d = new Object();
    }

    @Override // defpackage.xyh
    public void setStopReason(String str, int i2) throws gh3 {
        ensureInitialized();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i2));
            this.c.getWritableDatabase().update(this.b, contentValues, N + " AND id = ?", new String[]{str});
        } catch (SQLException e) {
            throw new gh3(e);
        }
    }
}
