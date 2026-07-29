package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class c48 extends InputStream {
    public int C;
    public long F;
    public Iterator<ByteBuffer> a;
    public ByteBuffer b;
    public int c = 0;
    public int d;
    public int e;
    public boolean f;
    public byte[] m;

    public c48(Iterable<ByteBuffer> data) {
        this.a = data.iterator();
        for (ByteBuffer byteBuffer : data) {
            this.c++;
        }
        this.d = -1;
        if (getNextByteBuffer()) {
            return;
        }
        this.b = cx7.f;
        this.d = 0;
        this.e = 0;
        this.F = 0L;
    }

    private boolean getNextByteBuffer() {
        this.d++;
        if (!this.a.hasNext()) {
            return false;
        }
        ByteBuffer next = this.a.next();
        this.b = next;
        this.e = next.position();
        if (this.b.hasArray()) {
            this.f = true;
            this.m = this.b.array();
            this.C = this.b.arrayOffset();
        } else {
            this.f = false;
            this.F = u3h.k(this.b);
            this.m = null;
        }
        return true;
    }

    private void updateCurrentByteBufferPos(int numberOfBytesRead) {
        int i = this.e + numberOfBytesRead;
        this.e = i;
        if (i == this.b.limit()) {
            getNextByteBuffer();
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.d == this.c) {
            return -1;
        }
        if (this.f) {
            int i = this.m[this.e + this.C] & 255;
            updateCurrentByteBufferPos(1);
            return i;
        }
        int iS = u3h.s(((long) this.e) + this.F) & 255;
        updateCurrentByteBufferPos(1);
        return iS;
    }

    @Override // java.io.InputStream
    public int read(byte[] output, int offset, int length) throws IOException {
        if (this.d == this.c) {
            return -1;
        }
        int iLimit = this.b.limit();
        int i = this.e;
        int i2 = iLimit - i;
        if (length > i2) {
            length = i2;
        }
        if (this.f) {
            System.arraycopy(this.m, i + this.C, output, offset, length);
            updateCurrentByteBufferPos(length);
        } else {
            int iPosition = this.b.position();
            v58.e(this.b, this.e);
            this.b.get(output, offset, length);
            v58.e(this.b, iPosition);
            updateCurrentByteBufferPos(length);
        }
        return length;
    }
}
