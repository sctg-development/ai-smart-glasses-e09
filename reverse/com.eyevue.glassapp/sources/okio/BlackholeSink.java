package okio;

import defpackage.dza;
import defpackage.t08;
import java.io.EOFException;

/* JADX INFO: loaded from: classes7.dex */
final class BlackholeSink implements Sink {
    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() {
    }

    @Override // okio.Sink
    @dza
    public Timeout timeout() {
        return Timeout.NONE;
    }

    @Override // okio.Sink
    public void write(@dza Buffer buffer, long j) throws EOFException {
        t08.checkNotNullParameter(buffer, "source");
        buffer.skip(j);
    }
}
