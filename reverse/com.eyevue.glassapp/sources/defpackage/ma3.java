package defpackage;

import android.database.Cursor;
import android.database.CursorWrapper;
import android.database.MatrixCursor;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "CursorUtil")
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public final class ma3 {

    public static final class a extends CursorWrapper {
        public final /* synthetic */ String[] a;
        public final /* synthetic */ int[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Cursor cursor, String[] strArr, int[] iArr) {
            super(cursor);
            this.a = strArr;
            this.b = iArr;
        }

        @Override // android.database.CursorWrapper, android.database.Cursor
        public int getColumnIndex(@dza String str) {
            t08.checkNotNullParameter(str, "columnName");
            String[] strArr = this.a;
            int[] iArr = this.b;
            int length = strArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int i3 = i2 + 1;
                if (ulf.equals(strArr[i], str, true)) {
                    return iArr[i2];
                }
                i++;
                i2 = i3;
            }
            return super.getColumnIndex(str);
        }
    }

    @dza
    public static final Cursor copyAndClose(@dza Cursor cursor) {
        t08.checkNotNullParameter(cursor, "c");
        try {
            MatrixCursor matrixCursor = new MatrixCursor(cursor.getColumnNames(), cursor.getCount());
            while (cursor.moveToNext()) {
                Object[] objArr = new Object[cursor.getColumnCount()];
                int columnCount = cursor.getColumnCount();
                for (int i = 0; i < columnCount; i++) {
                    int type = cursor.getType(i);
                    if (type == 0) {
                        objArr[i] = null;
                    } else if (type == 1) {
                        objArr[i] = Long.valueOf(cursor.getLong(i));
                    } else if (type == 2) {
                        objArr[i] = Double.valueOf(cursor.getDouble(i));
                    } else if (type == 3) {
                        objArr[i] = cursor.getString(i);
                    } else {
                        if (type != 4) {
                            throw new IllegalStateException();
                        }
                        objArr[i] = cursor.getBlob(i);
                    }
                }
                matrixCursor.addRow(objArr);
            }
            g32.closeFinally(cursor, null);
            return matrixCursor;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(cursor, th);
                throw th2;
            }
        }
    }

    private static final int findColumnIndexBySuffix(Cursor cursor, String str) {
        return -1;
    }

    public static final int getColumnIndex(@dza Cursor cursor, @dza String str) {
        t08.checkNotNullParameter(cursor, "c");
        t08.checkNotNullParameter(str, "name");
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = cursor.getColumnIndex('`' + str + '`');
        return columnIndex2 >= 0 ? columnIndex2 : findColumnIndexBySuffix(cursor, str);
    }

    public static final int getColumnIndexOrThrow(@dza Cursor cursor, @dza String str) {
        String strJoinToString$default;
        t08.checkNotNullParameter(cursor, "c");
        t08.checkNotNullParameter(str, "name");
        int columnIndex = getColumnIndex(cursor, str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames = cursor.getColumnNames();
            t08.checkNotNullExpressionValue(columnNames, "c.columnNames");
            strJoinToString$default = a80.joinToString$default(columnNames, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (gm6) null, 63, (Object) null);
        } catch (Exception unused) {
            strJoinToString$default = "unknown";
        }
        throw new IllegalArgumentException("column '" + str + "' does not exist. Available columns: " + strJoinToString$default);
    }

    public static final <R> R useCursor(@dza Cursor cursor, @dza gm6<? super Cursor, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cursor, "<this>");
        t08.checkNotNullParameter(gm6Var, "block");
        try {
            R rInvoke = gm6Var.invoke(cursor);
            wp7.finallyStart(1);
            g32.closeFinally(cursor, null);
            wp7.finallyEnd(1);
            return rInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wp7.finallyStart(1);
                g32.closeFinally(cursor, th);
                wp7.finallyEnd(1);
                throw th2;
            }
        }
    }

    @dza
    public static final Cursor wrapMappedColumns(@dza Cursor cursor, @dza String[] strArr, @dza int[] iArr) {
        t08.checkNotNullParameter(cursor, "cursor");
        t08.checkNotNullParameter(strArr, "columnNames");
        t08.checkNotNullParameter(iArr, "mapping");
        if (strArr.length == iArr.length) {
            return new a(cursor, strArr, iArr);
        }
        throw new IllegalStateException("Expected columnNames.length == mapping.length");
    }

    @mkh(otherwise = 2)
    public static final int findColumnIndexBySuffix(@dza String[] strArr, @dza String str) {
        t08.checkNotNullParameter(strArr, "columnNames");
        t08.checkNotNullParameter(str, "name");
        String str2 = jo7.c + str;
        String str3 = jo7.c + str + '`';
        int length = strArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            String str4 = strArr[i];
            int i3 = i2 + 1;
            if (str4.length() >= str.length() + 2) {
                if (ulf.endsWith$default(str4, str2, false, 2, null)) {
                    return i2;
                }
                if (str4.charAt(0) == '`' && ulf.endsWith$default(str4, str3, false, 2, null)) {
                    return i2;
                }
            }
            i++;
            i2 = i3;
        }
        return -1;
    }
}
