package okio;

import defpackage.bkd;
import defpackage.dza;
import defpackage.fb8;
import defpackage.qz3;
import defpackage.t08;
import defpackage.uz3;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ForwardingSink implements Sink {

    @dza
    private final Sink delegate;

    public ForwardingSink(@dza Sink sink) {
        t08.checkNotNullParameter(sink, "delegate");
        this.delegate = sink;
    }

    @fb8(name = "-deprecated_delegate")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "delegate", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_delegate, reason: not valid java name */
    public final Sink m3765deprecated_delegate() {
        return this.delegate;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    @fb8(name = "delegate")
    @dza
    public final Sink delegate() {
        return this.delegate;
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        this.delegate.flush();
    }

    @Override // okio.Sink
    @dza
    public Timeout timeout() {
        return this.delegate.timeout();
    }

    @dza
    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }

    @Override // okio.Sink
    public void write(@dza Buffer buffer, long j) throws IOException {
        t08.checkNotNullParameter(buffer, "source");
        this.delegate.write(buffer, j);
    }
}
