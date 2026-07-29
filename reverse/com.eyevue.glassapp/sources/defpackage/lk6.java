package defpackage;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: loaded from: classes3.dex */
public class lk6 implements drf {

    @dza
    public final SQLiteProgram a;

    public lk6(@dza SQLiteProgram sQLiteProgram) {
        t08.checkNotNullParameter(sQLiteProgram, "delegate");
        this.a = sQLiteProgram;
    }

    @Override // defpackage.drf
    public void bindBlob(int i, @dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "value");
        this.a.bindBlob(i, bArr);
    }

    @Override // defpackage.drf
    public void bindDouble(int i, double d) {
        this.a.bindDouble(i, d);
    }

    @Override // defpackage.drf
    public void bindLong(int i, long j) {
        this.a.bindLong(i, j);
    }

    @Override // defpackage.drf
    public void bindNull(int i) {
        this.a.bindNull(i);
    }

    @Override // defpackage.drf
    public void bindString(int i, @dza String str) {
        t08.checkNotNullParameter(str, "value");
        this.a.bindString(i, str);
    }

    @Override // defpackage.drf
    public void clearBindings() {
        this.a.clearBindings();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }
}
