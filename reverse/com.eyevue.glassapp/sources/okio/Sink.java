package okio;

import defpackage.dza;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public interface Sink extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    void flush() throws IOException;

    @dza
    Timeout timeout();

    void write(@dza Buffer buffer, long j) throws IOException;
}
