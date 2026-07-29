package defpackage;

import java.io.Closeable;

/* JADX INFO: loaded from: classes6.dex */
public final class oyf implements Closeable {
    public static final oyf a = new oyf();

    private oyf() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        u6c.stopTask();
    }
}
