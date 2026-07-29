package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class ve1 extends OutputStream {

    @kya
    public final OutputStream a;
    public byte[] b;
    public v60 c;
    public int d;

    public ve1(@kya OutputStream outputStream, @kya v60 v60Var) {
        this(outputStream, v60Var, 65536);
    }

    private void flushBuffer() throws IOException {
        int i = this.d;
        if (i > 0) {
            this.a.write(this.b, 0, i);
            this.d = 0;
        }
    }

    private void maybeFlushBuffer() throws IOException {
        if (this.d == this.b.length) {
            flushBuffer();
        }
    }

    private void release() {
        byte[] bArr = this.b;
        if (bArr != null) {
            this.c.put(bArr);
            this.b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.a.close();
            release();
        } catch (Throwable th) {
            this.a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        flushBuffer();
        this.a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.b;
        int i2 = this.d;
        this.d = i2 + 1;
        bArr[i2] = (byte) i;
        maybeFlushBuffer();
    }

    @mkh
    public ve1(@kya OutputStream outputStream, v60 v60Var, int i) {
        this.a = outputStream;
        this.c = v60Var;
        this.b = (byte[]) v60Var.get(i, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(@kya byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(@kya byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.d;
            if (i6 == 0 && i4 >= this.b.length) {
                this.a.write(bArr, i5, i4);
                return;
            }
            int iMin = Math.min(i4, this.b.length - i6);
            System.arraycopy(bArr, i5, this.b, this.d, iMin);
            this.d += iMin;
            i3 += iMin;
            maybeFlushBuffer();
        } while (i3 < i2);
    }
}
