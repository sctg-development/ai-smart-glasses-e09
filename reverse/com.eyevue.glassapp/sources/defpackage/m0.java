package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
@rp4
public abstract class m0 extends v1 {
    public final ByteBuffer a = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

    @vn1
    private o57 update(int bytes) {
        try {
            d(this.a.array(), 0, bytes);
            return this;
        } finally {
            t58.a(this.a);
        }
    }

    public abstract void a(byte b);

    public void b(ByteBuffer b) {
        if (b.hasArray()) {
            d(b.array(), b.arrayOffset() + b.position(), b.remaining());
            t58.d(b, b.limit());
        } else {
            for (int iRemaining = b.remaining(); iRemaining > 0; iRemaining--) {
                a(b.get());
            }
        }
    }

    public void c(byte[] b) {
        d(b, 0, b.length);
    }

    public void d(byte[] b, int off, int len) {
        for (int i = off; i < off + len; i++) {
            a(b[i]);
        }
    }

    @Override // defpackage.o57, defpackage.utc
    @vn1
    public o57 putByte(byte b) {
        a(b);
        return this;
    }

    @Override // defpackage.v1, defpackage.o57, defpackage.utc
    @vn1
    public o57 putChar(char c) {
        this.a.putChar(c);
        return update(2);
    }

    @Override // defpackage.v1, defpackage.o57, defpackage.utc
    @vn1
    public o57 putInt(int i) {
        this.a.putInt(i);
        return update(4);
    }

    @Override // defpackage.v1, defpackage.o57, defpackage.utc
    @vn1
    public o57 putLong(long l) {
        this.a.putLong(l);
        return update(8);
    }

    @Override // defpackage.v1, defpackage.o57, defpackage.utc
    @vn1
    public o57 putShort(short s) {
        this.a.putShort(s);
        return update(2);
    }

    @Override // defpackage.v1, defpackage.o57, defpackage.utc
    @vn1
    public o57 putBytes(byte[] bytes) {
        bqc.checkNotNull(bytes);
        c(bytes);
        return this;
    }

    @Override // defpackage.v1, defpackage.o57, defpackage.utc
    @vn1
    public o57 putBytes(byte[] bytes, int off, int len) {
        bqc.checkPositionIndexes(off, off + len, bytes.length);
        d(bytes, off, len);
        return this;
    }

    @Override // defpackage.v1, defpackage.o57, defpackage.utc
    @vn1
    public o57 putBytes(ByteBuffer bytes) {
        b(bytes);
        return this;
    }
}
