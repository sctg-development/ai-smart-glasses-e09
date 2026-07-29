package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@rp4
public final class r57 extends FilterInputStream {
    public final o57 a;

    public r57(d57 hashFunction, InputStream in) {
        super((InputStream) bqc.checkNotNull(in));
        this.a = (o57) bqc.checkNotNull(hashFunction.newHasher());
    }

    public b57 hash() {
        return this.a.hash();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int readlimit) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    @vn1
    public int read() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        if (i != -1) {
            this.a.putByte((byte) i);
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        throw new IOException("reset not supported");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    @vn1
    public int read(byte[] bytes, int off, int len) throws IOException {
        int i = ((FilterInputStream) this).in.read(bytes, off, len);
        if (i != -1) {
            this.a.putBytes(bytes, off, i);
        }
        return i;
    }
}
