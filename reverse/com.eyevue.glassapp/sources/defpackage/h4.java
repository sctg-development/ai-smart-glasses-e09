package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h4 implements z8d {
    public final void a(int i) {
        if (readableBytes() < i) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // defpackage.z8d
    public byte[] array() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.z8d
    public int arrayOffset() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.z8d
    public boolean byteBufferSupported() {
        return false;
    }

    @Override // defpackage.z8d, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // defpackage.z8d
    public ByteBuffer getByteBuffer() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.z8d
    public boolean hasArray() {
        return false;
    }

    @Override // defpackage.z8d
    public void mark() {
    }

    @Override // defpackage.z8d
    public boolean markSupported() {
        return false;
    }

    @Override // defpackage.z8d
    public final int readInt() {
        a(4);
        return (readUnsignedByte() << 24) | (readUnsignedByte() << 16) | (readUnsignedByte() << 8) | readUnsignedByte();
    }

    @Override // defpackage.z8d
    public void reset() {
        throw new UnsupportedOperationException();
    }
}
