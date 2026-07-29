package okhttp3.internal.cache;

import defpackage.dza;
import defpackage.gm6;
import defpackage.t08;
import defpackage.u1h;
import java.io.EOFException;
import java.io.IOException;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Sink;

/* JADX INFO: loaded from: classes7.dex */
public class FaultHidingSink extends ForwardingSink {
    private boolean hasErrors;

    @dza
    private final gm6<IOException, u1h> onException;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FaultHidingSink(@dza Sink sink, @dza gm6<? super IOException, u1h> gm6Var) {
        super(sink);
        t08.checkNotNullParameter(sink, "delegate");
        t08.checkNotNullParameter(gm6Var, "onException");
        this.onException = gm6Var;
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.hasErrors) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.hasErrors = true;
            this.onException.invoke(e);
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
    public void flush() {
        if (this.hasErrors) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.hasErrors = true;
            this.onException.invoke(e);
        }
    }

    @dza
    public final gm6<IOException, u1h> getOnException() {
        return this.onException;
    }

    @Override // okio.ForwardingSink, okio.Sink
    public void write(@dza Buffer buffer, long j) throws EOFException {
        t08.checkNotNullParameter(buffer, "source");
        if (this.hasErrors) {
            buffer.skip(j);
            return;
        }
        try {
            super.write(buffer, j);
        } catch (IOException e) {
            this.hasErrors = true;
            this.onException.invoke(e);
        }
    }
}
