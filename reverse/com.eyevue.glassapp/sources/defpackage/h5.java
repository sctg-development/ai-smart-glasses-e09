package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
@rp4
public abstract class h5 extends v1 {
    public final ByteBuffer a;
    public final int b;
    public final int c;

    public h5(int chunkSize) {
        this(chunkSize, chunkSize);
    }

    private void munch() {
        t58.b(this.a);
        while (this.a.remaining() >= this.c) {
            b(this.a);
        }
        this.a.compact();
    }

    private void munchIfFull() {
        if (this.a.remaining() < 8) {
            munch();
        }
    }

    @vn1
    private o57 putBytesInternal(ByteBuffer readBuffer) {
        if (readBuffer.remaining() <= this.a.remaining()) {
            this.a.put(readBuffer);
            munchIfFull();
            return this;
        }
        int iPosition = this.b - this.a.position();
        for (int i = 0; i < iPosition; i++) {
            this.a.put(readBuffer.get());
        }
        munch();
        while (readBuffer.remaining() >= this.c) {
            b(readBuffer);
        }
        this.a.put(readBuffer);
        return this;
    }

    public abstract b57 a();

    public abstract void b(ByteBuffer bb);

    public void c(ByteBuffer bb) {
        t58.d(bb, bb.limit());
        t58.c(bb, this.c + 7);
        while (true) {
            int iPosition = bb.position();
            int i = this.c;
            if (iPosition >= i) {
                t58.c(bb, i);
                t58.b(bb);
                b(bb);
                return;
            }
            bb.putLong(0L);
        }
    }

    @Override // defpackage.o57
    public final b57 hash() {
        munch();
        t58.b(this.a);
        if (this.a.remaining() > 0) {
            c(this.a);
            ByteBuffer byteBuffer = this.a;
            t58.d(byteBuffer, byteBuffer.limit());
        }
        return a();
    }

    public h5(int chunkSize, int bufferSize) {
        bqc.checkArgument(bufferSize % chunkSize == 0);
        this.a = ByteBuffer.allocate(bufferSize + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.b = bufferSize;
        this.c = chunkSize;
    }

    @Override // defpackage.o57, defpackage.utc
    @vn1
    public final o57 putByte(byte b) {
        this.a.put(b);
        munchIfFull();
        return this;
    }

    @Override // defpackage.v1, defpackage.o57, defpackage.utc
    @vn1
    public final o57 putChar(char c) {
        this.a.putChar(c);
        munchIfFull();
        return this;
    }

    @Override // defpackage.v1, defpackage.o57, defpackage.utc
    @vn1
    public final o57 putInt(int i) {
        this.a.putInt(i);
        munchIfFull();
        return this;
    }

    @Override // defpackage.v1, defpackage.o57, defpackage.utc
    @vn1
    public final o57 putLong(long l) {
        this.a.putLong(l);
        munchIfFull();
        return this;
    }

    @Override // defpackage.v1, defpackage.o57, defpackage.utc
    @vn1
    public final o57 putShort(short s) {
        this.a.putShort(s);
        munchIfFull();
        return this;
    }

    @Override // defpackage.v1, defpackage.o57, defpackage.utc
    @vn1
    public final o57 putBytes(byte[] bytes, int off, int len) {
        return putBytesInternal(ByteBuffer.wrap(bytes, off, len).order(ByteOrder.LITTLE_ENDIAN));
    }

    @Override // defpackage.v1, defpackage.o57, defpackage.utc
    @vn1
    public final o57 putBytes(ByteBuffer readBuffer) {
        ByteOrder byteOrderOrder = readBuffer.order();
        try {
            readBuffer.order(ByteOrder.LITTLE_ENDIAN);
            return putBytesInternal(readBuffer);
        } finally {
            readBuffer.order(byteOrderOrder);
        }
    }
}
