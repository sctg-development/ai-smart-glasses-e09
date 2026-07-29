package defpackage;

import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public interface drf extends Closeable {
    void bindBlob(int i, @dza byte[] bArr);

    void bindDouble(int i, double d);

    void bindLong(int i, long j);

    void bindNull(int i);

    void bindString(int i, @dza String str);

    void clearBindings();
}
