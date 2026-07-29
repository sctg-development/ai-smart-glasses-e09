package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
@r55
public final class xs4 extends OutputStream {

    @dza
    public final OutputStream a;

    @dza
    public final co0 b;
    public boolean c;
    public int d;

    @dza
    public final byte[] e;

    @dza
    public final byte[] f;
    public int m;

    public xs4(@dza OutputStream outputStream, @dza co0 co0Var) {
        t08.checkNotNullParameter(outputStream, "output");
        t08.checkNotNullParameter(co0Var, "base64");
        this.a = outputStream;
        this.b = co0Var;
        this.d = co0Var.isMimeScheme$kotlin_stdlib() ? 76 : -1;
        this.e = new byte[1024];
        this.f = new byte[3];
    }

    private final void checkOpen() throws IOException {
        if (this.c) {
            throw new IOException("The output stream is closed.");
        }
    }

    private final int copyIntoByteBuffer(byte[] bArr, int i, int i2) {
        int iMin = Math.min(3 - this.m, i2 - i);
        q70.copyInto(bArr, this.f, this.m, i, i + iMin);
        int i3 = this.m + iMin;
        this.m = i3;
        if (i3 == 3) {
            encodeByteBufferIntoOutput();
        }
        return iMin;
    }

    private final void encodeByteBufferIntoOutput() {
        if (encodeIntoOutput(this.f, 0, this.m) != 4) {
            throw new IllegalStateException("Check failed.");
        }
        this.m = 0;
    }

    private final int encodeIntoOutput(byte[] bArr, int i, int i2) throws IOException {
        int iEncodeIntoByteArray = this.b.encodeIntoByteArray(bArr, this.e, 0, i, i2);
        if (this.d == 0) {
            this.a.write(co0.d.getMimeLineSeparatorSymbols$kotlin_stdlib());
            this.d = 76;
            if (iEncodeIntoByteArray > 76) {
                throw new IllegalStateException("Check failed.");
            }
        }
        this.a.write(this.e, 0, iEncodeIntoByteArray);
        this.d -= iEncodeIntoByteArray;
        return iEncodeIntoByteArray;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.c) {
            return;
        }
        this.c = true;
        if (this.m != 0) {
            encodeByteBufferIntoOutput();
        }
        this.a.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        checkOpen();
        this.a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        checkOpen();
        byte[] bArr = this.f;
        int i2 = this.m;
        int i3 = i2 + 1;
        this.m = i3;
        bArr[i2] = (byte) i;
        if (i3 == 3) {
            encodeByteBufferIntoOutput();
        }
    }

    @Override // java.io.OutputStream
    public void write(@dza byte[] bArr, int i, int i2) throws IOException {
        int i3;
        t08.checkNotNullParameter(bArr, "source");
        checkOpen();
        if (i < 0 || i2 < 0 || (i3 = i + i2) > bArr.length) {
            throw new IndexOutOfBoundsException("offset: " + i + ", length: " + i2 + ", source size: " + bArr.length);
        }
        if (i2 == 0) {
            return;
        }
        int i4 = this.m;
        if (i4 < 3) {
            if (i4 != 0) {
                i += copyIntoByteBuffer(bArr, i, i3);
                if (this.m != 0) {
                    return;
                }
            }
            while (i + 3 <= i3) {
                int iMin = Math.min((this.b.isMimeScheme$kotlin_stdlib() ? this.d : this.e.length) / 4, (i3 - i) / 3);
                int i5 = (iMin * 3) + i;
                if (encodeIntoOutput(bArr, i, i5) != iMin * 4) {
                    throw new IllegalStateException("Check failed.");
                }
                i = i5;
            }
            q70.copyInto(bArr, this.f, 0, i, i3);
            this.m = i3 - i;
            return;
        }
        throw new IllegalStateException("Check failed.");
    }
}
