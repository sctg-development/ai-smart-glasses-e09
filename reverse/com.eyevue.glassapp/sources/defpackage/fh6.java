package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public abstract class fh6 implements z8d {
    public final z8d a;

    public fh6(z8d z8dVar) {
        this.a = (z8d) bqc.checkNotNull(z8dVar, "buf");
    }

    @Override // defpackage.z8d
    public byte[] array() {
        return this.a.array();
    }

    @Override // defpackage.z8d
    public int arrayOffset() {
        return this.a.arrayOffset();
    }

    @Override // defpackage.z8d
    public boolean byteBufferSupported() {
        return this.a.byteBufferSupported();
    }

    @Override // defpackage.z8d, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // defpackage.z8d
    @i1b
    public ByteBuffer getByteBuffer() {
        return this.a.getByteBuffer();
    }

    @Override // defpackage.z8d
    public boolean hasArray() {
        return this.a.hasArray();
    }

    @Override // defpackage.z8d
    public void mark() {
        this.a.mark();
    }

    @Override // defpackage.z8d
    public boolean markSupported() {
        return this.a.markSupported();
    }

    @Override // defpackage.z8d
    public void readBytes(byte[] bArr, int i, int i2) {
        this.a.readBytes(bArr, i, i2);
    }

    @Override // defpackage.z8d
    public int readInt() {
        return this.a.readInt();
    }

    @Override // defpackage.z8d
    public int readUnsignedByte() {
        return this.a.readUnsignedByte();
    }

    @Override // defpackage.z8d
    public int readableBytes() {
        return this.a.readableBytes();
    }

    @Override // defpackage.z8d
    public void reset() {
        this.a.reset();
    }

    @Override // defpackage.z8d
    public void skipBytes(int i) {
        this.a.skipBytes(i);
    }

    public String toString() {
        return tia.toStringHelper(this).add("delegate", this.a).toString();
    }

    @Override // defpackage.z8d
    public void touch() {
        this.a.touch();
    }

    @Override // defpackage.z8d
    public void readBytes(ByteBuffer byteBuffer) {
        this.a.readBytes(byteBuffer);
    }

    @Override // defpackage.z8d
    public void readBytes(OutputStream outputStream, int i) throws IOException {
        this.a.readBytes(outputStream, i);
    }

    @Override // defpackage.z8d
    public z8d readBytes(int i) {
        return this.a.readBytes(i);
    }
}
