package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import okio.Buffer;

/* JADX INFO: loaded from: classes6.dex */
public class ijb extends h4 {
    public final Buffer a;

    public ijb(Buffer buffer) {
        this.a = buffer;
    }

    private void fakeEofExceptionMethod() throws EOFException {
    }

    @Override // defpackage.h4, defpackage.z8d, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        this.a.clear();
    }

    @Override // defpackage.z8d
    public void readBytes(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            int i3 = this.a.read(bArr, i, i2);
            if (i3 == -1) {
                throw new IndexOutOfBoundsException("EOF trying to read " + i2 + " bytes");
            }
            i2 -= i3;
            i += i3;
        }
    }

    @Override // defpackage.z8d
    public int readUnsignedByte() {
        try {
            fakeEofExceptionMethod();
            return this.a.readByte() & 255;
        } catch (EOFException e) {
            throw new IndexOutOfBoundsException(e.getMessage());
        }
    }

    @Override // defpackage.z8d
    public int readableBytes() {
        return (int) this.a.size();
    }

    @Override // defpackage.z8d
    public void skipBytes(int i) {
        try {
            this.a.skip(i);
        } catch (EOFException e) {
            throw new IndexOutOfBoundsException(e.getMessage());
        }
    }

    @Override // defpackage.z8d
    public void readBytes(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.z8d
    public void readBytes(OutputStream outputStream, int i) throws IOException {
        this.a.writeTo(outputStream, i);
    }

    @Override // defpackage.z8d
    public z8d readBytes(int i) {
        Buffer buffer = new Buffer();
        buffer.write(this.a, i);
        return new ijb(buffer);
    }
}
