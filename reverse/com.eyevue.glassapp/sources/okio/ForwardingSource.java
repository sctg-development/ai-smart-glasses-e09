package okio;

import defpackage.bkd;
import defpackage.dza;
import defpackage.fb8;
import defpackage.qz3;
import defpackage.t08;
import defpackage.uz3;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ForwardingSource implements Source {

    @dza
    private final Source delegate;

    public ForwardingSource(@dza Source source) {
        t08.checkNotNullParameter(source, "delegate");
        this.delegate = source;
    }

    @fb8(name = "-deprecated_delegate")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "delegate", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_delegate, reason: not valid java name */
    public final Source m3766deprecated_delegate() {
        return this.delegate;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    @fb8(name = "delegate")
    @dza
    public final Source delegate() {
        return this.delegate;
    }

    @Override // okio.Source
    public long read(@dza Buffer buffer, long j) throws IOException {
        t08.checkNotNullParameter(buffer, "sink");
        return this.delegate.read(buffer, j);
    }

    @Override // okio.Source
    @dza
    public Timeout timeout() {
        return this.delegate.timeout();
    }

    @dza
    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }
}
