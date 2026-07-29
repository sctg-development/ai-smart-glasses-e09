package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public final class a9d {
    public static final z8d a = new c(new byte[0]);

    public class a extends fh6 {
        public a(z8d z8dVar) {
            super(z8dVar);
        }

        @Override // defpackage.fh6, defpackage.z8d, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    public static class c extends h4 {
        public int a;
        public final int b;
        public final byte[] c;
        public int d;

        public c(byte[] bArr) {
            this(bArr, 0, bArr.length);
        }

        @Override // defpackage.h4, defpackage.z8d
        public byte[] array() {
            return this.c;
        }

        @Override // defpackage.h4, defpackage.z8d
        public int arrayOffset() {
            return this.a;
        }

        @Override // defpackage.h4, defpackage.z8d
        public boolean hasArray() {
            return true;
        }

        @Override // defpackage.h4, defpackage.z8d
        public void mark() {
            this.d = this.a;
        }

        @Override // defpackage.h4, defpackage.z8d
        public boolean markSupported() {
            return true;
        }

        @Override // defpackage.z8d
        public int readUnsignedByte() {
            a(1);
            byte[] bArr = this.c;
            int i = this.a;
            this.a = i + 1;
            return bArr[i] & 255;
        }

        @Override // defpackage.z8d
        public int readableBytes() {
            return this.b - this.a;
        }

        @Override // defpackage.h4, defpackage.z8d
        public void reset() {
            int i = this.d;
            if (i == -1) {
                throw new InvalidMarkException();
            }
            this.a = i;
        }

        @Override // defpackage.z8d
        public void skipBytes(int i) {
            a(i);
            this.a += i;
        }

        public c(byte[] bArr, int i, int i2) {
            this.d = -1;
            bqc.checkArgument(i >= 0, "offset must be >= 0");
            bqc.checkArgument(i2 >= 0, "length must be >= 0");
            int i3 = i2 + i;
            bqc.checkArgument(i3 <= bArr.length, "offset + length exceeds array boundary");
            this.c = (byte[]) bqc.checkNotNull(bArr, "bytes");
            this.a = i;
            this.b = i3;
        }

        @Override // defpackage.z8d
        public void readBytes(byte[] bArr, int i, int i2) {
            System.arraycopy(this.c, this.a, bArr, i, i2);
            this.a += i2;
        }

        @Override // defpackage.z8d
        public void readBytes(ByteBuffer byteBuffer) {
            bqc.checkNotNull(byteBuffer, "dest");
            int iRemaining = byteBuffer.remaining();
            a(iRemaining);
            byteBuffer.put(this.c, this.a, iRemaining);
            this.a += iRemaining;
        }

        @Override // defpackage.z8d
        public void readBytes(OutputStream outputStream, int i) throws IOException {
            a(i);
            outputStream.write(this.c, this.a, i);
            this.a += i;
        }

        @Override // defpackage.z8d
        public c readBytes(int i) {
            a(i);
            int i2 = this.a;
            this.a = i2 + i;
            return new c(this.c, i2, i);
        }
    }

    public static class d extends h4 {
        public final ByteBuffer a;

        public d(ByteBuffer byteBuffer) {
            this.a = (ByteBuffer) bqc.checkNotNull(byteBuffer, "bytes");
        }

        @Override // defpackage.h4, defpackage.z8d
        public byte[] array() {
            return this.a.array();
        }

        @Override // defpackage.h4, defpackage.z8d
        public int arrayOffset() {
            return this.a.arrayOffset() + this.a.position();
        }

        @Override // defpackage.h4, defpackage.z8d
        public boolean byteBufferSupported() {
            return true;
        }

        @Override // defpackage.h4, defpackage.z8d
        public ByteBuffer getByteBuffer() {
            return this.a.slice();
        }

        @Override // defpackage.h4, defpackage.z8d
        public boolean hasArray() {
            return this.a.hasArray();
        }

        @Override // defpackage.h4, defpackage.z8d
        public void mark() {
            this.a.mark();
        }

        @Override // defpackage.h4, defpackage.z8d
        public boolean markSupported() {
            return true;
        }

        @Override // defpackage.z8d
        public int readUnsignedByte() {
            a(1);
            return this.a.get() & 255;
        }

        @Override // defpackage.z8d
        public int readableBytes() {
            return this.a.remaining();
        }

        @Override // defpackage.h4, defpackage.z8d
        public void reset() {
            this.a.reset();
        }

        @Override // defpackage.z8d
        public void skipBytes(int i) {
            a(i);
            ByteBuffer byteBuffer = this.a;
            byteBuffer.position(byteBuffer.position() + i);
        }

        @Override // defpackage.z8d
        public void readBytes(byte[] bArr, int i, int i2) {
            a(i2);
            this.a.get(bArr, i, i2);
        }

        @Override // defpackage.z8d
        public void readBytes(ByteBuffer byteBuffer) {
            bqc.checkNotNull(byteBuffer, "dest");
            int iRemaining = byteBuffer.remaining();
            a(iRemaining);
            int iLimit = this.a.limit();
            ByteBuffer byteBuffer2 = this.a;
            byteBuffer2.limit(byteBuffer2.position() + iRemaining);
            byteBuffer.put(this.a);
            this.a.limit(iLimit);
        }

        @Override // defpackage.z8d
        public void readBytes(OutputStream outputStream, int i) throws IOException {
            a(i);
            if (hasArray()) {
                outputStream.write(array(), arrayOffset(), i);
                ByteBuffer byteBuffer = this.a;
                byteBuffer.position(byteBuffer.position() + i);
            } else {
                byte[] bArr = new byte[i];
                this.a.get(bArr);
                outputStream.write(bArr);
            }
        }

        @Override // defpackage.z8d
        public d readBytes(int i) {
            a(i);
            ByteBuffer byteBufferDuplicate = this.a.duplicate();
            byteBufferDuplicate.limit(this.a.position() + i);
            ByteBuffer byteBuffer = this.a;
            byteBuffer.position(byteBuffer.position() + i);
            return new d(byteBufferDuplicate);
        }
    }

    private a9d() {
    }

    public static z8d empty() {
        return a;
    }

    public static z8d ignoreClose(z8d z8dVar) {
        return new a(z8dVar);
    }

    public static InputStream openStream(z8d z8dVar, boolean z) {
        if (!z) {
            z8dVar = ignoreClose(z8dVar);
        }
        return new b(z8dVar);
    }

    public static byte[] readArray(z8d z8dVar) {
        bqc.checkNotNull(z8dVar, "buffer");
        int i = z8dVar.readableBytes();
        byte[] bArr = new byte[i];
        z8dVar.readBytes(bArr, 0, i);
        return bArr;
    }

    public static String readAsString(z8d z8dVar, Charset charset) {
        bqc.checkNotNull(charset, w9a.g);
        return new String(readArray(z8dVar), charset);
    }

    public static String readAsStringUtf8(z8d z8dVar) {
        return readAsString(z8dVar, uu1.c);
    }

    public static z8d wrap(byte[] bArr) {
        return new c(bArr, 0, bArr.length);
    }

    public static final class b extends InputStream implements zf8, l47, x04 {
        public z8d a;

        public b(z8d z8dVar) {
            this.a = (z8d) bqc.checkNotNull(z8dVar, "buffer");
        }

        @Override // java.io.InputStream, defpackage.zf8
        public int available() throws IOException {
            return this.a.readableBytes();
        }

        @Override // defpackage.l47
        public boolean byteBufferSupported() {
            return this.a.byteBufferSupported();
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.a.close();
        }

        @Override // defpackage.x04
        public InputStream detach() {
            z8d z8dVar = this.a;
            this.a = z8dVar.readBytes(0);
            return new b(z8dVar);
        }

        @Override // defpackage.l47
        @i1b
        public ByteBuffer getByteBuffer() {
            return this.a.getByteBuffer();
        }

        @Override // java.io.InputStream
        public void mark(int i) {
            this.a.mark();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return this.a.markSupported();
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.a.readableBytes() == 0) {
                return -1;
            }
            return this.a.readUnsignedByte();
        }

        @Override // java.io.InputStream
        public void reset() throws IOException {
            this.a.reset();
        }

        @Override // java.io.InputStream
        public long skip(long j) throws IOException {
            int iMin = (int) Math.min(this.a.readableBytes(), j);
            this.a.skipBytes(iMin);
            return iMin;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            if (this.a.readableBytes() == 0) {
                return -1;
            }
            int iMin = Math.min(this.a.readableBytes(), i2);
            this.a.readBytes(bArr, i, iMin);
            return iMin;
        }
    }

    public static z8d wrap(byte[] bArr, int i, int i2) {
        return new c(bArr, i, i2);
    }

    public static z8d wrap(ByteBuffer byteBuffer) {
        return new d(byteBuffer);
    }
}
