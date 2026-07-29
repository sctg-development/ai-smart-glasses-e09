package defpackage;

import android.database.Cursor;

/* JADX INFO: loaded from: classes.dex */
public final class ja3 {
    @k1b
    public static final byte[] getBlobOrNull(@dza Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return cursor.getBlob(i);
    }

    @k1b
    public static final Double getDoubleOrNull(@dza Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Double.valueOf(cursor.getDouble(i));
    }

    @k1b
    public static final Float getFloatOrNull(@dza Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Float.valueOf(cursor.getFloat(i));
    }

    @k1b
    public static final Integer getIntOrNull(@dza Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Integer.valueOf(cursor.getInt(i));
    }

    @k1b
    public static final Long getLongOrNull(@dza Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i));
    }

    @k1b
    public static final Short getShortOrNull(@dza Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Short.valueOf(cursor.getShort(i));
    }

    @k1b
    public static final String getStringOrNull(@dza Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return cursor.getString(i);
    }
}
