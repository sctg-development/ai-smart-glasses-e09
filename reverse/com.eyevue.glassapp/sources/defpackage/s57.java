package defpackage;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@rp4
public final class s57 extends FilterOutputStream {
    public final o57 a;

    public s57(d57 hashFunction, OutputStream out) {
        super((OutputStream) bqc.checkNotNull(out));
        this.a = (o57) bqc.checkNotNull(hashFunction.newHasher());
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        ((FilterOutputStream) this).out.close();
    }

    public b57 hash() {
        return this.a.hash();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int b) throws IOException {
        this.a.putByte((byte) b);
        ((FilterOutputStream) this).out.write(b);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bytes, int off, int len) throws IOException {
        this.a.putBytes(bytes, off, len);
        ((FilterOutputStream) this).out.write(bytes, off, len);
    }
}
