package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class adh {
    public static final int a = -1;
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 1000;
    public static final String f = "ExoPlayerVersions";
    public static final String g = "feature";
    public static final String h = "instance_uid";
    public static final String i = "version";
    public static final String j = "feature = ? AND instance_uid = ?";
    public static final String k = "PRIMARY KEY (feature, instance_uid)";
    public static final String l = "CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))";

    static {
        o1a.registerModule("media3.database");
    }

    private adh() {
    }

    private static String[] featureAndInstanceUidArguments(int i2, String str) {
        return new String[]{Integer.toString(i2), str};
    }

    public static int getVersion(SQLiteDatabase sQLiteDatabase, int i2, String str) throws gh3 {
        try {
            if (!x8h.tableExists(sQLiteDatabase, f)) {
                return -1;
            }
            Cursor cursorQuery = sQLiteDatabase.query(f, new String[]{"version"}, j, featureAndInstanceUidArguments(i2, str), null, null, null);
            try {
                if (cursorQuery.getCount() == 0) {
                    cursorQuery.close();
                    return -1;
                }
                cursorQuery.moveToNext();
                int i3 = cursorQuery.getInt(0);
                cursorQuery.close();
                return i3;
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
            throw new gh3(e);
        } catch (SQLException e2) {
            throw new gh3(e2);
        }
    }

    public static void removeVersion(SQLiteDatabase sQLiteDatabase, int i2, String str) throws gh3 {
        try {
            if (x8h.tableExists(sQLiteDatabase, f)) {
                sQLiteDatabase.delete(f, j, featureAndInstanceUidArguments(i2, str));
            }
        } catch (SQLException e2) {
            throw new gh3(e2);
        }
    }

    public static void setVersion(SQLiteDatabase sQLiteDatabase, int i2, String str, int i3) throws gh3 {
        try {
            sQLiteDatabase.execSQL(l);
            ContentValues contentValues = new ContentValues();
            contentValues.put(g, Integer.valueOf(i2));
            contentValues.put(h, str);
            contentValues.put("version", Integer.valueOf(i3));
            sQLiteDatabase.replaceOrThrow(f, null, contentValues);
        } catch (SQLException e2) {
            throw new gh3(e2);
        }
    }
}
