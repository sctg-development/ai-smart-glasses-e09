package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class yh1 extends InputStream {
    public ByteBuffer a;

    public yh1(ByteBuffer byteBuffer) {
        this.a = byteBuffer;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.a.remaining();
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.a.hasRemaining()) {
            return this.a.get() & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(@kya byte[] bArr, int i, int i2) throws IOException {
        if (!this.a.hasRemaining()) {
            return -1;
        }
        int iMin = Math.min(i2, this.a.remaining());
        this.a.get(bArr, i, iMin);
        return iMin;
    }
}
