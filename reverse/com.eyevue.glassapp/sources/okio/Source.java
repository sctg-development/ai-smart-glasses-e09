package okio;

import defpackage.dza;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public interface Source extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    long read(@dza Buffer buffer, long j) throws IOException;

    @dza
    Timeout timeout();
}
