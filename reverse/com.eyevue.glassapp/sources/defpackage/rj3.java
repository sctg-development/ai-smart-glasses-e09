package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
@r55
public final class rj3 extends InputStream {
    public int C;
    public int F;

    @dza
    public final InputStream a;

    @dza
    public final co0 b;
    public boolean c;
    public boolean d;

    @dza
    public final byte[] e;

    @dza
    public final byte[] f;

    @dza
    public final byte[] m;

    public rj3(@dza InputStream inputStream, @dza co0 co0Var) {
        t08.checkNotNullParameter(inputStream, "input");
        t08.checkNotNullParameter(co0Var, "base64");
        this.a = inputStream;
        this.b = co0Var;
        this.e = new byte[1];
        this.f = new byte[1024];
        this.m = new byte[1024];
    }

    private final void copyByteBufferInto(byte[] bArr, int i, int i2) {
        byte[] bArr2 = this.m;
        int i3 = this.C;
        q70.copyInto(bArr2, bArr, i, i3, i3 + i2);
        this.C += i2;
        resetByteBufferIfEmpty();
    }

    private final int decodeSymbolBufferInto(byte[] bArr, int i, int i2, int i3) {
        int i4 = this.F;
        this.F = i4 + this.b.decodeIntoByteArray(this.f, this.m, i4, 0, i3);
        int iMin = Math.min(getByteBufferLength(), i2 - i);
        copyByteBufferInto(bArr, i, iMin);
        shiftByteBufferToStartIfNeeded();
        return iMin;
    }

    private final int getByteBufferLength() {
        return this.F - this.C;
    }

    private final int handlePaddingSymbol(int i) throws IOException {
        this.f[i] = 61;
        if ((i & 3) != 2) {
            return i + 1;
        }
        int nextSymbol = readNextSymbol();
        if (nextSymbol >= 0) {
            this.f[i + 1] = (byte) nextSymbol;
        }
        return i + 2;
    }

    private final int readNextSymbol() throws IOException {
        int i;
        if (!this.b.isMimeScheme$kotlin_stdlib()) {
            return this.a.read();
        }
        do {
            i = this.a.read();
            if (i == -1) {
                break;
            }
        } while (!fo0.isInMimeAlphabet(i));
        return i;
    }

    private final void resetByteBufferIfEmpty() {
        if (this.C == this.F) {
            this.C = 0;
            this.F = 0;
        }
    }

    private final void shiftByteBufferToStartIfNeeded() {
        byte[] bArr = this.m;
        int length = bArr.length;
        int i = this.F;
        if ((this.f.length / 4) * 3 > length - i) {
            q70.copyInto(bArr, bArr, 0, this.C, i);
            this.F -= this.C;
            this.C = 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i = this.C;
        if (i < this.F) {
            int i2 = this.m[i] & 255;
            this.C = i + 1;
            resetByteBufferIfEmpty();
            return i2;
        }
        int i3 = read(this.e, 0, 1);
        if (i3 == -1) {
            return -1;
        }
        if (i3 == 1) {
            return this.e[0] & 255;
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.io.InputStream
    public int read(@dza byte[] bArr, int i, int i2) throws IOException {
        int i3;
        boolean z;
        boolean z2;
        t08.checkNotNullParameter(bArr, FirebaseAnalytics.d.z);
        if (i >= 0 && i2 >= 0 && (i3 = i + i2) <= bArr.length) {
            if (!this.c) {
                if (this.d) {
                    return -1;
                }
                if (i2 == 0) {
                    return 0;
                }
                if (getByteBufferLength() >= i2) {
                    copyByteBufferInto(bArr, i, i2);
                    return i2;
                }
                int byteBufferLength = (((i2 - getByteBufferLength()) + 2) / 3) * 4;
                int iDecodeSymbolBufferInto = i;
                while (true) {
                    z = this.d;
                    if (z || byteBufferLength <= 0) {
                        break;
                    }
                    int iMin = Math.min(this.f.length, byteBufferLength);
                    int iHandlePaddingSymbol = 0;
                    while (true) {
                        z2 = this.d;
                        if (z2 || iHandlePaddingSymbol >= iMin) {
                            break;
                        }
                        int nextSymbol = readNextSymbol();
                        if (nextSymbol == -1) {
                            this.d = true;
                        } else if (nextSymbol != 61) {
                            this.f[iHandlePaddingSymbol] = (byte) nextSymbol;
                            iHandlePaddingSymbol++;
                        } else {
                            iHandlePaddingSymbol = handlePaddingSymbol(iHandlePaddingSymbol);
                            this.d = true;
                        }
                    }
                    if (!z2 && iHandlePaddingSymbol != iMin) {
                        throw new IllegalStateException("Check failed.");
                    }
                    byteBufferLength -= iHandlePaddingSymbol;
                    iDecodeSymbolBufferInto += decodeSymbolBufferInto(bArr, iDecodeSymbolBufferInto, i3, iHandlePaddingSymbol);
                }
                if (iDecodeSymbolBufferInto == i && z) {
                    return -1;
                }
                return iDecodeSymbolBufferInto - i;
            }
            throw new IOException("The input stream is closed.");
        }
        throw new IndexOutOfBoundsException("offset: " + i + ", length: " + i2 + ", buffer size: " + bArr.length);
    }
}
