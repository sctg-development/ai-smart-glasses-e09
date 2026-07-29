package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class w3d implements drf {

    @dza
    public final List<Object> a = new ArrayList();

    private final void saveArgsToCache(int i, Object obj) {
        int size;
        int i2 = i - 1;
        if (i2 >= this.a.size() && (size = this.a.size()) <= i2) {
            while (true) {
                this.a.add(null);
                if (size == i2) {
                    break;
                } else {
                    size++;
                }
            }
        }
        this.a.set(i2, obj);
    }

    @Override // defpackage.drf
    public void bindBlob(int i, @dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "value");
        saveArgsToCache(i, bArr);
    }

    @Override // defpackage.drf
    public void bindDouble(int i, double d) {
        saveArgsToCache(i, Double.valueOf(d));
    }

    @Override // defpackage.drf
    public void bindLong(int i, long j) {
        saveArgsToCache(i, Long.valueOf(j));
    }

    @Override // defpackage.drf
    public void bindNull(int i) {
        saveArgsToCache(i, null);
    }

    @Override // defpackage.drf
    public void bindString(int i, @dza String str) {
        t08.checkNotNullParameter(str, "value");
        saveArgsToCache(i, str);
    }

    @Override // defpackage.drf
    public void clearBindings() {
        this.a.clear();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @dza
    public final List<Object> getBindArgsCache$room_runtime_release() {
        return this.a;
    }
}
