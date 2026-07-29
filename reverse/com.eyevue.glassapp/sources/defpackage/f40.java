package defpackage;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public class f40 extends Writer {
    public final Appendable a;
    public boolean b;

    public f40(Appendable target) {
        this.a = (Appendable) bqc.checkNotNull(target);
    }

    private void checkNotClosed() throws IOException {
        if (this.b) {
            throw new IOException("Cannot write to a closed writer.");
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b = true;
        Appendable appendable = this.a;
        if (appendable instanceof Closeable) {
            ((Closeable) appendable).close();
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        checkNotClosed();
        Appendable appendable = this.a;
        if (appendable instanceof Flushable) {
            ((Flushable) appendable).flush();
        }
    }

    @Override // java.io.Writer
    public void write(char[] cbuf, int off, int len) throws IOException {
        checkNotClosed();
        this.a.append(new String(cbuf, off, len));
    }

    @Override // java.io.Writer
    public void write(int c) throws IOException {
        checkNotClosed();
        this.a.append((char) c);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c) throws IOException {
        checkNotClosed();
        this.a.append(c);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        bqc.checkNotNull(str);
        checkNotClosed();
        this.a.append(str);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(@tv1 CharSequence charSeq) throws IOException {
        checkNotClosed();
        this.a.append(charSeq);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(@tv1 CharSequence charSeq, int start, int end) throws IOException {
        checkNotClosed();
        this.a.append(charSeq, start, end);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str, int off, int len) throws IOException {
        bqc.checkNotNull(str);
        checkNotClosed();
        this.a.append(str, off, len + off);
    }
}
