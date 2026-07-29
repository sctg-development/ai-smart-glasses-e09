package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@zj7
@rp4
public abstract class v3 extends u1 {

    public final class a extends v1 {
        public final b a;

        public a(int expectedInputSize) {
            this.a = new b(expectedInputSize);
        }

        @Override // defpackage.o57
        public b57 hash() {
            return v3.this.hashBytes(this.a.a(), 0, this.a.b());
        }

        @Override // defpackage.o57, defpackage.utc
        public o57 putByte(byte b) throws IOException {
            this.a.write(b);
            return this;
        }

        @Override // defpackage.v1, defpackage.o57, defpackage.utc
        public o57 putBytes(byte[] bytes, int off, int len) throws IOException {
            this.a.write(bytes, off, len);
            return this;
        }

        @Override // defpackage.v1, defpackage.o57, defpackage.utc
        public o57 putBytes(ByteBuffer bytes) {
            this.a.c(bytes);
            return this;
        }
    }

    public static final class b extends ByteArrayOutputStream {
        public b(int expectedInputSize) {
            super(expectedInputSize);
        }

        public byte[] a() {
            return ((ByteArrayOutputStream) this).buf;
        }

        public int b() {
            return ((ByteArrayOutputStream) this).count;
        }

        public void c(ByteBuffer input) {
            int iRemaining = input.remaining();
            int i = ((ByteArrayOutputStream) this).count;
            int i2 = i + iRemaining;
            byte[] bArr = ((ByteArrayOutputStream) this).buf;
            if (i2 > bArr.length) {
                ((ByteArrayOutputStream) this).buf = Arrays.copyOf(bArr, i + iRemaining);
            }
            input.get(((ByteArrayOutputStream) this).buf, ((ByteArrayOutputStream) this).count, iRemaining);
            ((ByteArrayOutputStream) this).count += iRemaining;
        }
    }

    @Override // defpackage.u1, defpackage.d57
    public b57 hashBytes(ByteBuffer input) {
        return newHasher(input.remaining()).putBytes(input).hash();
    }

    @Override // defpackage.u1, defpackage.d57
    public abstract b57 hashBytes(byte[] input, int off, int len);

    @Override // defpackage.u1, defpackage.d57
    public b57 hashInt(int input) {
        return hashBytes(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(input).array());
    }

    @Override // defpackage.u1, defpackage.d57
    public b57 hashLong(long input) {
        return hashBytes(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(input).array());
    }

    @Override // defpackage.u1, defpackage.d57
    public b57 hashString(CharSequence input, Charset charset) {
        return hashBytes(input.toString().getBytes(charset));
    }

    @Override // defpackage.u1, defpackage.d57
    public b57 hashUnencodedChars(CharSequence input) {
        int length = input.length();
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(length * 2).order(ByteOrder.LITTLE_ENDIAN);
        for (int i = 0; i < length; i++) {
            byteBufferOrder.putChar(input.charAt(i));
        }
        return hashBytes(byteBufferOrder.array());
    }

    @Override // defpackage.d57
    public o57 newHasher() {
        return newHasher(32);
    }

    @Override // defpackage.u1, defpackage.d57
    public o57 newHasher(int expectedInputSize) {
        bqc.checkArgument(expectedInputSize >= 0);
        return new a(expectedInputSize);
    }
}
