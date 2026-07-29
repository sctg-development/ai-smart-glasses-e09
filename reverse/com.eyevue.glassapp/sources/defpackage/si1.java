package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public final class si1 {
    public static final int a = 8192;
    public static final int b = 524288;
    public static final int c = 2147483639;
    public static final int d = 20;
    public static final OutputStream e = new a();

    public class a extends OutputStream {
        public String toString() {
            return "ByteStreams.nullOutputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int b) {
        }

        @Override // java.io.OutputStream
        public void write(byte[] b) {
            bqc.checkNotNull(b);
        }

        @Override // java.io.OutputStream
        public void write(byte[] b, int off, int len) {
            bqc.checkNotNull(b);
            bqc.checkPositionIndexes(off, len + off, b.length);
        }
    }

    private si1() {
    }

    public static byte[] a() {
        return new byte[8192];
    }

    public static long b(InputStream in, long n) throws IOException {
        byte[] bArr = null;
        long j = 0;
        while (j < n) {
            long j2 = n - j;
            long jSkipSafely = skipSafely(in, j2);
            if (jSkipSafely == 0) {
                int iMin = (int) Math.min(j2, 8192L);
                if (bArr == null) {
                    bArr = new byte[iMin];
                }
                jSkipSafely = in.read(bArr, 0, iMin);
                if (jSkipSafely == -1) {
                    break;
                }
            }
            j += jSkipSafely;
        }
        return j;
    }

    public static byte[] c(InputStream in, long expectedSize) throws IOException {
        bqc.checkArgument(expectedSize >= 0, "expectedSize (%s) must be non-negative", expectedSize);
        if (expectedSize > 2147483639) {
            throw new OutOfMemoryError(expectedSize + " bytes is too large to fit in a byte array");
        }
        int i = (int) expectedSize;
        byte[] bArr = new byte[i];
        int i2 = i;
        while (i2 > 0) {
            int i3 = i - i2;
            int i4 = in.read(bArr, i3, i2);
            if (i4 == -1) {
                return Arrays.copyOf(bArr, i3);
            }
            i2 -= i4;
        }
        int i5 = in.read();
        if (i5 == -1) {
            return bArr;
        }
        ArrayDeque arrayDeque = new ArrayDeque(22);
        arrayDeque.add(bArr);
        arrayDeque.add(new byte[]{(byte) i5});
        return toByteArrayInternal(in, arrayDeque, i + 1);
    }

    private static byte[] combineBuffers(Queue<byte[]> bufs, int totalLen) {
        if (bufs.isEmpty()) {
            return new byte[0];
        }
        byte[] bArrRemove = bufs.remove();
        if (bArrRemove.length == totalLen) {
            return bArrRemove;
        }
        int length = totalLen - bArrRemove.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArrRemove, totalLen);
        while (length > 0) {
            byte[] bArrRemove2 = bufs.remove();
            int iMin = Math.min(length, bArrRemove2.length);
            System.arraycopy(bArrRemove2, 0, bArrCopyOf, totalLen - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    @vn1
    public static long copy(InputStream from, OutputStream to) throws IOException {
        bqc.checkNotNull(from);
        bqc.checkNotNull(to);
        byte[] bArrA = a();
        long j = 0;
        while (true) {
            int i = from.read(bArrA);
            if (i == -1) {
                return j;
            }
            to.write(bArrA, 0, i);
            j += (long) i;
        }
    }

    @vn1
    public static long exhaust(InputStream in) throws IOException {
        byte[] bArrA = a();
        long j = 0;
        while (true) {
            long j2 = in.read(bArrA);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    public static InputStream limit(InputStream in, long limit) {
        return new d(in, limit);
    }

    public static ch1 newDataInput(byte[] bytes) {
        return newDataInput(new ByteArrayInputStream(bytes));
    }

    public static dh1 newDataOutput() {
        return newDataOutput(new ByteArrayOutputStream());
    }

    public static OutputStream nullOutputStream() {
        return e;
    }

    @vn1
    public static int read(InputStream in, byte[] b2, int off, int len) throws IOException {
        bqc.checkNotNull(in);
        bqc.checkNotNull(b2);
        if (len < 0) {
            throw new IndexOutOfBoundsException(String.format("len (%s) cannot be negative", Integer.valueOf(len)));
        }
        bqc.checkPositionIndexes(off, off + len, b2.length);
        int i = 0;
        while (i < len) {
            int i2 = in.read(b2, off + i, len - i);
            if (i2 == -1) {
                break;
            }
            i += i2;
        }
        return i;
    }

    @vn1
    @qzb
    public static <T> T readBytes(InputStream input, ni1<T> processor) throws IOException {
        int i;
        bqc.checkNotNull(input);
        bqc.checkNotNull(processor);
        byte[] bArrA = a();
        do {
            i = input.read(bArrA);
            if (i == -1) {
                break;
            }
        } while (processor.processBytes(bArrA, 0, i));
        return processor.getResult();
    }

    public static void readFully(InputStream in, byte[] b2) throws IOException {
        readFully(in, b2, 0, b2.length);
    }

    public static void skipFully(InputStream in, long n) throws IOException {
        long jB = b(in, n);
        if (jB >= n) {
            return;
        }
        throw new EOFException("reached end of stream after skipping " + jB + " bytes; " + n + " bytes expected");
    }

    private static long skipSafely(InputStream in, long n) throws IOException {
        int iAvailable = in.available();
        if (iAvailable == 0) {
            return 0L;
        }
        return in.skip(Math.min(iAvailable, n));
    }

    public static byte[] toByteArray(InputStream in) throws IOException {
        bqc.checkNotNull(in);
        return toByteArrayInternal(in, new ArrayDeque(20), 0);
    }

    private static byte[] toByteArrayInternal(InputStream in, Queue<byte[]> bufs, int totalLen) throws IOException {
        int iMin = Math.min(8192, Math.max(128, Integer.highestOneBit(totalLen) * 2));
        while (totalLen < 2147483639) {
            int iMin2 = Math.min(iMin, c - totalLen);
            byte[] bArr = new byte[iMin2];
            bufs.add(bArr);
            int i = 0;
            while (i < iMin2) {
                int i2 = in.read(bArr, i, iMin2 - i);
                if (i2 == -1) {
                    return combineBuffers(bufs, totalLen);
                }
                i += i2;
                totalLen += i2;
            }
            iMin = cu7.saturatedMultiply(iMin, iMin < 4096 ? 4 : 2);
        }
        if (in.read() == -1) {
            return combineBuffers(bufs, c);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    public static class b implements ch1 {
        public final DataInput a;

        public b(ByteArrayInputStream byteArrayInputStream) {
            this.a = new DataInputStream(byteArrayInputStream);
        }

        @Override // defpackage.ch1, java.io.DataInput
        public boolean readBoolean() {
            try {
                return this.a.readBoolean();
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // defpackage.ch1, java.io.DataInput
        public byte readByte() {
            try {
                return this.a.readByte();
            } catch (EOFException e) {
                throw new IllegalStateException(e);
            } catch (IOException e2) {
                throw new AssertionError(e2);
            }
        }

        @Override // defpackage.ch1, java.io.DataInput
        public char readChar() {
            try {
                return this.a.readChar();
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // defpackage.ch1, java.io.DataInput
        public double readDouble() {
            try {
                return this.a.readDouble();
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // defpackage.ch1, java.io.DataInput
        public float readFloat() {
            try {
                return this.a.readFloat();
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // defpackage.ch1, java.io.DataInput
        public void readFully(byte[] b) {
            try {
                this.a.readFully(b);
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // defpackage.ch1, java.io.DataInput
        public int readInt() {
            try {
                return this.a.readInt();
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // defpackage.ch1, java.io.DataInput
        @tv1
        public String readLine() {
            try {
                return this.a.readLine();
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // defpackage.ch1, java.io.DataInput
        public long readLong() {
            try {
                return this.a.readLong();
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // defpackage.ch1, java.io.DataInput
        public short readShort() {
            try {
                return this.a.readShort();
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // defpackage.ch1, java.io.DataInput
        public String readUTF() {
            try {
                return this.a.readUTF();
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // defpackage.ch1, java.io.DataInput
        public int readUnsignedByte() {
            try {
                return this.a.readUnsignedByte();
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // defpackage.ch1, java.io.DataInput
        public int readUnsignedShort() {
            try {
                return this.a.readUnsignedShort();
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // defpackage.ch1, java.io.DataInput
        public int skipBytes(int n) {
            try {
                return this.a.skipBytes(n);
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // defpackage.ch1, java.io.DataInput
        public void readFully(byte[] b, int off, int len) {
            try {
                this.a.readFully(b, off, len);
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    public static class c implements dh1 {
        public final DataOutput a;
        public final ByteArrayOutputStream b;

        public c(ByteArrayOutputStream byteArrayOutputStream) {
            this.b = byteArrayOutputStream;
            this.a = new DataOutputStream(byteArrayOutputStream);
        }

        @Override // defpackage.dh1
        public byte[] toByteArray() {
            return this.b.toByteArray();
        }

        @Override // defpackage.dh1, java.io.DataOutput
        public void write(int b) {
            try {
                this.a.write(b);
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }

        @Override // defpackage.dh1, java.io.DataOutput
        public void writeBoolean(boolean v) {
            try {
                this.a.writeBoolean(v);
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }

        @Override // defpackage.dh1, java.io.DataOutput
        public void writeByte(int v) {
            try {
                this.a.writeByte(v);
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }

        @Override // defpackage.dh1, java.io.DataOutput
        public void writeBytes(String s) {
            try {
                this.a.writeBytes(s);
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }

        @Override // defpackage.dh1, java.io.DataOutput
        public void writeChar(int v) {
            try {
                this.a.writeChar(v);
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }

        @Override // defpackage.dh1, java.io.DataOutput
        public void writeChars(String s) {
            try {
                this.a.writeChars(s);
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }

        @Override // defpackage.dh1, java.io.DataOutput
        public void writeDouble(double v) {
            try {
                this.a.writeDouble(v);
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }

        @Override // defpackage.dh1, java.io.DataOutput
        public void writeFloat(float v) {
            try {
                this.a.writeFloat(v);
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }

        @Override // defpackage.dh1, java.io.DataOutput
        public void writeInt(int v) {
            try {
                this.a.writeInt(v);
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }

        @Override // defpackage.dh1, java.io.DataOutput
        public void writeLong(long v) {
            try {
                this.a.writeLong(v);
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }

        @Override // defpackage.dh1, java.io.DataOutput
        public void writeShort(int v) {
            try {
                this.a.writeShort(v);
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }

        @Override // defpackage.dh1, java.io.DataOutput
        public void writeUTF(String s) {
            try {
                this.a.writeUTF(s);
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }

        @Override // defpackage.dh1, java.io.DataOutput
        public void write(byte[] b) {
            try {
                this.a.write(b);
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }

        @Override // defpackage.dh1, java.io.DataOutput
        public void write(byte[] b, int off, int len) {
            try {
                this.a.write(b, off, len);
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
    }

    public static ch1 newDataInput(byte[] bytes, int start) {
        bqc.checkPositionIndex(start, bytes.length);
        return newDataInput(new ByteArrayInputStream(bytes, start, bytes.length - start));
    }

    public static dh1 newDataOutput(int size) {
        if (size >= 0) {
            return newDataOutput(new ByteArrayOutputStream(size));
        }
        throw new IllegalArgumentException(String.format("Invalid size: %s", Integer.valueOf(size)));
    }

    public static void readFully(InputStream in, byte[] b2, int off, int len) throws IOException {
        int i = read(in, b2, off, len);
        if (i == len) {
            return;
        }
        throw new EOFException("reached end of stream after reading " + i + " bytes; " + len + " bytes expected");
    }

    public static final class d extends FilterInputStream {
        public long a;
        public long b;

        public d(InputStream in, long limit) {
            super(in);
            this.b = -1L;
            bqc.checkNotNull(in);
            bqc.checkArgument(limit >= 0, "limit must be non-negative");
            this.a = limit;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int available() throws IOException {
            return (int) Math.min(((FilterInputStream) this).in.available(), this.a);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void mark(int readLimit) {
            ((FilterInputStream) this).in.mark(readLimit);
            this.b = this.a;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            if (this.a == 0) {
                return -1;
            }
            int i = ((FilterInputStream) this).in.read();
            if (i != -1) {
                this.a--;
            }
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void reset() throws IOException {
            if (!((FilterInputStream) this).in.markSupported()) {
                throw new IOException("Mark not supported");
            }
            if (this.b == -1) {
                throw new IOException("Mark not set");
            }
            ((FilterInputStream) this).in.reset();
            this.a = this.b;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long n) throws IOException {
            long jSkip = ((FilterInputStream) this).in.skip(Math.min(n, this.a));
            this.a -= jSkip;
            return jSkip;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] b, int off, int len) throws IOException {
            long j = this.a;
            if (j == 0) {
                return -1;
            }
            int i = ((FilterInputStream) this).in.read(b, off, (int) Math.min(len, j));
            if (i != -1) {
                this.a -= (long) i;
            }
            return i;
        }
    }

    public static ch1 newDataInput(ByteArrayInputStream byteArrayInputStream) {
        return new b((ByteArrayInputStream) bqc.checkNotNull(byteArrayInputStream));
    }

    public static dh1 newDataOutput(ByteArrayOutputStream byteArrayOutputStream) {
        return new c((ByteArrayOutputStream) bqc.checkNotNull(byteArrayOutputStream));
    }

    @vn1
    public static long copy(ReadableByteChannel from, WritableByteChannel to) throws IOException {
        bqc.checkNotNull(from);
        bqc.checkNotNull(to);
        long jWrite = 0;
        if (from instanceof FileChannel) {
            FileChannel fileChannel = (FileChannel) from;
            long jPosition = fileChannel.position();
            long j = jPosition;
            while (true) {
                long jTransferTo = fileChannel.transferTo(j, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED, to);
                j += jTransferTo;
                fileChannel.position(j);
                if (jTransferTo <= 0 && j >= fileChannel.size()) {
                    return j - jPosition;
                }
            }
        } else {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(a());
            while (from.read(byteBufferWrap) != -1) {
                u58.b(byteBufferWrap);
                while (byteBufferWrap.hasRemaining()) {
                    jWrite += (long) to.write(byteBufferWrap);
                }
                u58.a(byteBufferWrap);
            }
            return jWrite;
        }
    }
}
