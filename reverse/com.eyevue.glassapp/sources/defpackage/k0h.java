package defpackage;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class k0h extends OutputStream {

    @dza
    public final FileOutputStream a;

    public k0h(@dza FileOutputStream fileOutputStream) {
        t08.checkNotNullParameter(fileOutputStream, "fileOutputStream");
        this.a = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.a.flush();
    }

    @dza
    public final FileOutputStream getFileOutputStream() {
        return this.a;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        this.a.write(i);
    }

    @Override // java.io.OutputStream
    public void write(@dza byte[] bArr) throws IOException {
        t08.checkNotNullParameter(bArr, tqh.r);
        this.a.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(@dza byte[] bArr, int i, int i2) throws IOException {
        t08.checkNotNullParameter(bArr, "bytes");
        this.a.write(bArr, i, i2);
    }
}
