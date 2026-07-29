package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.blankj.utilcode.util.f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class tk1 {
    public static final String c = "ExoPlayerCacheFileMetadata";
    public static final int d = 1;
    public static final String e = "name";
    public static final int h = 0;
    public static final int i = 1;
    public static final int j = 2;
    public static final String k = "name = ?";
    public static final String m = "(name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)";
    public final jh3 a;
    public String b;
    public static final String f = "length";
    public static final String g = "last_touch_timestamp";
    public static final String[] l = {"name", f, g};

    public tk1(jh3 jh3Var) {
        this.a = jh3Var;
    }

    @ayh
    public static void delete(jh3 jh3Var, long j2) throws gh3 {
        String hexString = Long.toHexString(j2);
        try {
            String tableName = getTableName(hexString);
            SQLiteDatabase writableDatabase = jh3Var.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                adh.removeVersion(writableDatabase, 2, hexString);
                dropTable(writableDatabase, tableName);
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e2) {
            throw new gh3(e2);
        }
    }

    private static void dropTable(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    private Cursor getCursor() {
        r80.checkNotNull(this.b);
        return this.a.getReadableDatabase().query(this.b, l, null, null, null, null, null);
    }

    private static String getTableName(String str) {
        return c + str;
    }

    @ayh
    public Map<String, sk1> getAll() throws gh3 {
        try {
            Cursor cursor = getCursor();
            try {
                HashMap map = new HashMap(cursor.getCount());
                while (cursor.moveToNext()) {
                    map.put((String) r80.checkNotNull(cursor.getString(0)), new sk1(cursor.getLong(1), cursor.getLong(2)));
                }
                cursor.close();
                return map;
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
        } catch (SQLException e2) {
            throw new gh3(e2);
        }
    }

    @ayh
    public void initialize(long j2) throws gh3 {
        try {
            String hexString = Long.toHexString(j2);
            this.b = getTableName(hexString);
            if (adh.getVersion(this.a.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    adh.setVersion(writableDatabase, 2, hexString, 1);
                    dropTable(writableDatabase, this.b);
                    writableDatabase.execSQL("CREATE TABLE " + this.b + f.z + m);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e2) {
            throw new gh3(e2);
        }
    }

    @ayh
    public void remove(String str) throws gh3 {
        r80.checkNotNull(this.b);
        try {
            this.a.getWritableDatabase().delete(this.b, k, new String[]{str});
        } catch (SQLException e2) {
            throw new gh3(e2);
        }
    }

    @ayh
    public void removeAll(Set<String> set) throws gh3 {
        r80.checkNotNull(this.b);
        try {
            SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.b, k, new String[]{it.next()});
                }
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e2) {
            throw new gh3(e2);
        }
    }

    @ayh
    public void set(String str, long j2, long j3) throws gh3 {
        r80.checkNotNull(this.b);
        try {
            SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put(f, Long.valueOf(j2));
            contentValues.put(g, Long.valueOf(j3));
            writableDatabase.replaceOrThrow(this.b, null, contentValues);
        } catch (SQLException e2) {
            throw new gh3(e2);
        }
    }
}
