package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class s42 extends li1 {
    public static final Logger c = Logger.getLogger(s42.class.getName());
    public static final boolean d = u3h.J();

    @Deprecated
    public static final int e = 4;
    public static final int f = 4096;
    public u42 a;
    public boolean b;

    public static abstract class b extends s42 {
        public final byte[] g;
        public final int h;
        public int i;
        public int j;

        public b(int bufferSize) {
            super();
            if (bufferSize < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(bufferSize, 20)];
            this.g = bArr;
            this.h = bArr.length;
        }

        @Override // defpackage.s42
        public final int getTotalBytesWritten() {
            return this.j;
        }

        public final void q(byte value) {
            byte[] bArr = this.g;
            int i = this.i;
            this.i = i + 1;
            bArr[i] = value;
            this.j++;
        }

        public final void r(int value) {
            byte[] bArr = this.g;
            int i = this.i;
            int i2 = i + 1;
            this.i = i2;
            bArr[i] = (byte) (value & 255);
            int i3 = i + 2;
            this.i = i3;
            bArr[i2] = (byte) ((value >> 8) & 255);
            int i4 = i + 3;
            this.i = i4;
            bArr[i3] = (byte) ((value >> 16) & 255);
            this.i = i + 4;
            bArr[i4] = (byte) ((value >> 24) & 255);
            this.j += 4;
        }

        public final void s(long value) {
            byte[] bArr = this.g;
            int i = this.i;
            int i2 = i + 1;
            this.i = i2;
            bArr[i] = (byte) (value & 255);
            int i3 = i + 2;
            this.i = i3;
            bArr[i2] = (byte) ((value >> 8) & 255);
            int i4 = i + 3;
            this.i = i4;
            bArr[i3] = (byte) ((value >> 16) & 255);
            int i5 = i + 4;
            this.i = i5;
            bArr[i4] = (byte) (255 & (value >> 24));
            int i6 = i + 5;
            this.i = i6;
            bArr[i5] = (byte) (((int) (value >> 32)) & 255);
            int i7 = i + 6;
            this.i = i7;
            bArr[i6] = (byte) (((int) (value >> 40)) & 255);
            int i8 = i + 7;
            this.i = i8;
            bArr[i7] = (byte) (((int) (value >> 48)) & 255);
            this.i = i + 8;
            bArr[i8] = (byte) (((int) (value >> 56)) & 255);
            this.j += 8;
        }

        @Override // defpackage.s42
        public final int spaceLeft() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }

        public final void t(final int value) {
            if (value >= 0) {
                v(value);
            } else {
                w(value);
            }
        }

        public final void u(final int fieldNumber, final int wireType) {
            v(kwh.a(fieldNumber, wireType));
        }

        public final void v(int value) {
            if (!s42.d) {
                while ((value & (-128)) != 0) {
                    byte[] bArr = this.g;
                    int i = this.i;
                    this.i = i + 1;
                    bArr[i] = (byte) ((value & 127) | 128);
                    this.j++;
                    value >>>= 7;
                }
                byte[] bArr2 = this.g;
                int i2 = this.i;
                this.i = i2 + 1;
                bArr2[i2] = (byte) value;
                this.j++;
                return;
            }
            long j = this.i;
            while ((value & (-128)) != 0) {
                byte[] bArr3 = this.g;
                int i3 = this.i;
                this.i = i3 + 1;
                u3h.S(bArr3, i3, (byte) ((value & 127) | 128));
                value >>>= 7;
            }
            byte[] bArr4 = this.g;
            int i4 = this.i;
            this.i = i4 + 1;
            u3h.S(bArr4, i4, (byte) value);
            this.j += (int) (((long) this.i) - j);
        }

        public final void w(long value) {
            if (!s42.d) {
                while ((value & (-128)) != 0) {
                    byte[] bArr = this.g;
                    int i = this.i;
                    this.i = i + 1;
                    bArr[i] = (byte) ((((int) value) & 127) | 128);
                    this.j++;
                    value >>>= 7;
                }
                byte[] bArr2 = this.g;
                int i2 = this.i;
                this.i = i2 + 1;
                bArr2[i2] = (byte) value;
                this.j++;
                return;
            }
            long j = this.i;
            while ((value & (-128)) != 0) {
                byte[] bArr3 = this.g;
                int i3 = this.i;
                this.i = i3 + 1;
                u3h.S(bArr3, i3, (byte) ((((int) value) & 127) | 128));
                value >>>= 7;
            }
            byte[] bArr4 = this.g;
            int i4 = this.i;
            this.i = i4 + 1;
            u3h.S(bArr4, i4, (byte) value);
            this.j += (int) (((long) this.i) - j);
        }
    }

    public static class c extends s42 {
        public final byte[] g;
        public final int h;
        public final int i;
        public int j;

        public c(byte[] buffer, int offset, int length) {
            super();
            if (buffer == null) {
                throw new NullPointerException("buffer");
            }
            int i = offset + length;
            if ((offset | length | (buffer.length - i)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(buffer.length), Integer.valueOf(offset), Integer.valueOf(length)));
            }
            this.g = buffer;
            this.h = offset;
            this.j = offset;
            this.i = i;
        }

        @Override // defpackage.s42
        public void flush() {
        }

        @Override // defpackage.s42
        public final int getTotalBytesWritten() {
            return this.j - this.h;
        }

        @Override // defpackage.s42
        public final void o(final int fieldNumber, final mca value, b7e schema) throws IOException {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(((e3) value).e(schema));
            schema.writeTo(value, this.a);
        }

        @Override // defpackage.s42
        public final void p(final mca value, b7e schema) throws IOException {
            writeUInt32NoTag(((e3) value).e(schema));
            schema.writeTo(value, this.a);
        }

        @Override // defpackage.s42
        public final int spaceLeft() {
            return this.i - this.j;
        }

        @Override // defpackage.s42, defpackage.li1
        public final void write(byte value) throws IOException {
            try {
                byte[] bArr = this.g;
                int i = this.j;
                this.j = i + 1;
                bArr[i] = value;
            } catch (IndexOutOfBoundsException e) {
                throw new f(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.j), Integer.valueOf(this.i), 1), e);
            }
        }

        @Override // defpackage.s42
        public final void writeBool(int i, boolean z) throws IOException {
            writeTag(i, 0);
            write(z ? (byte) 1 : (byte) 0);
        }

        @Override // defpackage.s42
        public final void writeByteArray(final int fieldNumber, final byte[] value) throws IOException {
            writeByteArray(fieldNumber, value, 0, value.length);
        }

        @Override // defpackage.s42
        public final void writeByteArrayNoTag(final byte[] value, int offset, int length) throws IOException {
            writeUInt32NoTag(length);
            write(value, offset, length);
        }

        @Override // defpackage.s42
        public final void writeByteBuffer(final int fieldNumber, final ByteBuffer value) throws IOException {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(value.capacity());
            writeRawBytes(value);
        }

        @Override // defpackage.s42
        public final void writeBytes(final int fieldNumber, final ui1 value) throws IOException {
            writeTag(fieldNumber, 2);
            writeBytesNoTag(value);
        }

        @Override // defpackage.s42
        public final void writeBytesNoTag(final ui1 value) throws IOException {
            writeUInt32NoTag(value.size());
            value.o(this);
        }

        @Override // defpackage.s42
        public final void writeFixed32(final int fieldNumber, final int value) throws IOException {
            writeTag(fieldNumber, 5);
            writeFixed32NoTag(value);
        }

        @Override // defpackage.s42
        public final void writeFixed32NoTag(int value) throws IOException {
            try {
                byte[] bArr = this.g;
                int i = this.j;
                int i2 = i + 1;
                this.j = i2;
                bArr[i] = (byte) (value & 255);
                int i3 = i + 2;
                this.j = i3;
                bArr[i2] = (byte) ((value >> 8) & 255);
                int i4 = i + 3;
                this.j = i4;
                bArr[i3] = (byte) ((value >> 16) & 255);
                this.j = i + 4;
                bArr[i4] = (byte) ((value >> 24) & 255);
            } catch (IndexOutOfBoundsException e) {
                throw new f(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.j), Integer.valueOf(this.i), 1), e);
            }
        }

        @Override // defpackage.s42
        public final void writeFixed64(final int fieldNumber, final long value) throws IOException {
            writeTag(fieldNumber, 1);
            writeFixed64NoTag(value);
        }

        @Override // defpackage.s42
        public final void writeFixed64NoTag(long value) throws IOException {
            try {
                byte[] bArr = this.g;
                int i = this.j;
                int i2 = i + 1;
                this.j = i2;
                bArr[i] = (byte) (((int) value) & 255);
                int i3 = i + 2;
                this.j = i3;
                bArr[i2] = (byte) (((int) (value >> 8)) & 255);
                int i4 = i + 3;
                this.j = i4;
                bArr[i3] = (byte) (((int) (value >> 16)) & 255);
                int i5 = i + 4;
                this.j = i5;
                bArr[i4] = (byte) (((int) (value >> 24)) & 255);
                int i6 = i + 5;
                this.j = i6;
                bArr[i5] = (byte) (((int) (value >> 32)) & 255);
                int i7 = i + 6;
                this.j = i7;
                bArr[i6] = (byte) (((int) (value >> 40)) & 255);
                int i8 = i + 7;
                this.j = i8;
                bArr[i7] = (byte) (((int) (value >> 48)) & 255);
                this.j = i + 8;
                bArr[i8] = (byte) (((int) (value >> 56)) & 255);
            } catch (IndexOutOfBoundsException e) {
                throw new f(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.j), Integer.valueOf(this.i), 1), e);
            }
        }

        @Override // defpackage.s42
        public final void writeInt32(final int fieldNumber, final int value) throws IOException {
            writeTag(fieldNumber, 0);
            writeInt32NoTag(value);
        }

        @Override // defpackage.s42
        public final void writeInt32NoTag(int value) throws IOException {
            if (value >= 0) {
                writeUInt32NoTag(value);
            } else {
                writeUInt64NoTag(value);
            }
        }

        @Override // defpackage.s42, defpackage.li1
        public final void writeLazy(byte[] value, int offset, int length) throws IOException {
            write(value, offset, length);
        }

        @Override // defpackage.s42
        public final void writeMessage(final int fieldNumber, final mca value) throws IOException {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value);
        }

        @Override // defpackage.s42
        public final void writeMessageNoTag(final mca value) throws IOException {
            writeUInt32NoTag(value.getSerializedSize());
            value.writeTo(this);
        }

        @Override // defpackage.s42
        public final void writeMessageSetExtension(final int fieldNumber, final mca value) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeMessage(3, value);
            writeTag(1, 4);
        }

        @Override // defpackage.s42
        public final void writeRawBytes(final ByteBuffer value) throws IOException {
            if (value.hasArray()) {
                write(value.array(), value.arrayOffset(), value.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = value.duplicate();
            v58.a(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // defpackage.s42
        public final void writeRawMessageSetExtension(final int fieldNumber, final ui1 value) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeBytes(3, value);
            writeTag(1, 4);
        }

        @Override // defpackage.s42
        public final void writeString(final int fieldNumber, final String value) throws IOException {
            writeTag(fieldNumber, 2);
            writeStringNoTag(value);
        }

        @Override // defpackage.s42
        public final void writeStringNoTag(String value) throws IOException {
            int i = this.j;
            try {
                int iComputeUInt32SizeNoTag = s42.computeUInt32SizeNoTag(value.length() * 3);
                int iComputeUInt32SizeNoTag2 = s42.computeUInt32SizeNoTag(value.length());
                if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                    int i2 = i + iComputeUInt32SizeNoTag2;
                    this.j = i2;
                    int i3 = y7h.i(value, this.g, i2, spaceLeft());
                    this.j = i;
                    writeUInt32NoTag((i3 - i) - iComputeUInt32SizeNoTag2);
                    this.j = i3;
                } else {
                    writeUInt32NoTag(y7h.k(value));
                    this.j = y7h.i(value, this.g, this.j, spaceLeft());
                }
            } catch (IndexOutOfBoundsException e) {
                throw new f(e);
            } catch (y7h.d e2) {
                this.j = i;
                h(value, e2);
            }
        }

        @Override // defpackage.s42
        public final void writeTag(final int fieldNumber, final int wireType) throws IOException {
            writeUInt32NoTag(kwh.a(fieldNumber, wireType));
        }

        @Override // defpackage.s42
        public final void writeUInt32(final int fieldNumber, final int value) throws IOException {
            writeTag(fieldNumber, 0);
            writeUInt32NoTag(value);
        }

        @Override // defpackage.s42
        public final void writeUInt32NoTag(int value) throws IOException {
            while ((value & (-128)) != 0) {
                try {
                    byte[] bArr = this.g;
                    int i = this.j;
                    this.j = i + 1;
                    bArr[i] = (byte) ((value & 127) | 128);
                    value >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new f(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.j), Integer.valueOf(this.i), 1), e);
                }
            }
            byte[] bArr2 = this.g;
            int i2 = this.j;
            this.j = i2 + 1;
            bArr2[i2] = (byte) value;
        }

        @Override // defpackage.s42
        public final void writeUInt64(final int fieldNumber, final long value) throws IOException {
            writeTag(fieldNumber, 0);
            writeUInt64NoTag(value);
        }

        @Override // defpackage.s42
        public final void writeUInt64NoTag(long value) throws IOException {
            if (s42.d && spaceLeft() >= 10) {
                while ((value & (-128)) != 0) {
                    byte[] bArr = this.g;
                    int i = this.j;
                    this.j = i + 1;
                    u3h.S(bArr, i, (byte) ((((int) value) & 127) | 128));
                    value >>>= 7;
                }
                byte[] bArr2 = this.g;
                int i2 = this.j;
                this.j = i2 + 1;
                u3h.S(bArr2, i2, (byte) value);
                return;
            }
            while ((value & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.g;
                    int i3 = this.j;
                    this.j = i3 + 1;
                    bArr3[i3] = (byte) ((((int) value) & 127) | 128);
                    value >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new f(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.j), Integer.valueOf(this.i), 1), e);
                }
            }
            byte[] bArr4 = this.g;
            int i4 = this.j;
            this.j = i4 + 1;
            bArr4[i4] = (byte) value;
        }

        @Override // defpackage.s42
        public final void writeByteArray(final int fieldNumber, final byte[] value, final int offset, final int length) throws IOException {
            writeTag(fieldNumber, 2);
            writeByteArrayNoTag(value, offset, length);
        }

        @Override // defpackage.s42, defpackage.li1
        public final void writeLazy(ByteBuffer value) throws IOException {
            write(value);
        }

        @Override // defpackage.s42, defpackage.li1
        public final void write(byte[] value, int offset, int length) throws IOException {
            try {
                System.arraycopy(value, offset, this.g, this.j, length);
                this.j += length;
            } catch (IndexOutOfBoundsException e) {
                throw new f(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.j), Integer.valueOf(this.i), Integer.valueOf(length)), e);
            }
        }

        @Override // defpackage.s42, defpackage.li1
        public final void write(ByteBuffer value) throws IOException {
            int iRemaining = value.remaining();
            try {
                value.get(this.g, this.j, iRemaining);
                this.j += iRemaining;
            } catch (IndexOutOfBoundsException e) {
                throw new f(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.j), Integer.valueOf(this.i), Integer.valueOf(iRemaining)), e);
            }
        }
    }

    public static final class d extends b {
        public final li1 k;

        public d(li1 out, int bufferSize) {
            super(bufferSize);
            if (out == null) {
                throw new NullPointerException("out");
            }
            this.k = out;
        }

        private void doFlush() throws IOException {
            this.k.write(this.g, 0, this.i);
            this.i = 0;
        }

        private void flushIfNotAvailable(int requiredSize) throws IOException {
            if (this.h - this.i < requiredSize) {
                doFlush();
            }
        }

        @Override // defpackage.s42
        public void flush() throws IOException {
            if (this.i > 0) {
                doFlush();
            }
        }

        @Override // defpackage.s42
        public void o(final int fieldNumber, final mca value, b7e schema) throws IOException {
            writeTag(fieldNumber, 2);
            p(value, schema);
        }

        @Override // defpackage.s42
        public void p(final mca value, b7e schema) throws IOException {
            writeUInt32NoTag(((e3) value).e(schema));
            schema.writeTo(value, this.a);
        }

        @Override // defpackage.s42, defpackage.li1
        public void write(byte value) throws IOException {
            if (this.i == this.h) {
                doFlush();
            }
            q(value);
        }

        @Override // defpackage.s42
        public void writeBool(int i, boolean z) throws IOException {
            flushIfNotAvailable(11);
            u(i, 0);
            q(z ? (byte) 1 : (byte) 0);
        }

        @Override // defpackage.s42
        public void writeByteArray(final int fieldNumber, final byte[] value) throws IOException {
            writeByteArray(fieldNumber, value, 0, value.length);
        }

        @Override // defpackage.s42
        public void writeByteArrayNoTag(final byte[] value, int offset, int length) throws IOException {
            writeUInt32NoTag(length);
            write(value, offset, length);
        }

        @Override // defpackage.s42
        public void writeByteBuffer(final int fieldNumber, final ByteBuffer value) throws IOException {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(value.capacity());
            writeRawBytes(value);
        }

        @Override // defpackage.s42
        public void writeBytes(final int fieldNumber, final ui1 value) throws IOException {
            writeTag(fieldNumber, 2);
            writeBytesNoTag(value);
        }

        @Override // defpackage.s42
        public void writeBytesNoTag(final ui1 value) throws IOException {
            writeUInt32NoTag(value.size());
            value.o(this);
        }

        @Override // defpackage.s42
        public void writeFixed32(final int fieldNumber, final int value) throws IOException {
            flushIfNotAvailable(14);
            u(fieldNumber, 5);
            r(value);
        }

        @Override // defpackage.s42
        public void writeFixed32NoTag(final int value) throws IOException {
            flushIfNotAvailable(4);
            r(value);
        }

        @Override // defpackage.s42
        public void writeFixed64(final int fieldNumber, final long value) throws IOException {
            flushIfNotAvailable(18);
            u(fieldNumber, 1);
            s(value);
        }

        @Override // defpackage.s42
        public void writeFixed64NoTag(final long value) throws IOException {
            flushIfNotAvailable(8);
            s(value);
        }

        @Override // defpackage.s42
        public void writeInt32(final int fieldNumber, final int value) throws IOException {
            flushIfNotAvailable(20);
            u(fieldNumber, 0);
            t(value);
        }

        @Override // defpackage.s42
        public void writeInt32NoTag(int value) throws IOException {
            if (value >= 0) {
                writeUInt32NoTag(value);
            } else {
                writeUInt64NoTag(value);
            }
        }

        @Override // defpackage.s42, defpackage.li1
        public void writeLazy(byte[] value, int offset, int length) throws IOException {
            flush();
            this.k.writeLazy(value, offset, length);
            this.j += length;
        }

        @Override // defpackage.s42
        public void writeMessage(final int fieldNumber, final mca value) throws IOException {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value);
        }

        @Override // defpackage.s42
        public void writeMessageNoTag(final mca value) throws IOException {
            writeUInt32NoTag(value.getSerializedSize());
            value.writeTo(this);
        }

        @Override // defpackage.s42
        public void writeMessageSetExtension(final int fieldNumber, final mca value) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeMessage(3, value);
            writeTag(1, 4);
        }

        @Override // defpackage.s42
        public void writeRawBytes(final ByteBuffer value) throws IOException {
            if (value.hasArray()) {
                write(value.array(), value.arrayOffset(), value.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = value.duplicate();
            v58.a(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // defpackage.s42
        public void writeRawMessageSetExtension(final int fieldNumber, final ui1 value) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeBytes(3, value);
            writeTag(1, 4);
        }

        @Override // defpackage.s42
        public void writeString(final int fieldNumber, final String value) throws IOException {
            writeTag(fieldNumber, 2);
            writeStringNoTag(value);
        }

        @Override // defpackage.s42
        public void writeStringNoTag(String value) throws IOException {
            int length = value.length() * 3;
            int iComputeUInt32SizeNoTag = s42.computeUInt32SizeNoTag(length);
            int i = iComputeUInt32SizeNoTag + length;
            int i2 = this.h;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int i3 = y7h.i(value, bArr, 0, length);
                writeUInt32NoTag(i3);
                writeLazy(bArr, 0, i3);
                return;
            }
            if (i > i2 - this.i) {
                doFlush();
            }
            int i4 = this.i;
            try {
                int iComputeUInt32SizeNoTag2 = s42.computeUInt32SizeNoTag(value.length());
                if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                    int i5 = i4 + iComputeUInt32SizeNoTag2;
                    this.i = i5;
                    int i6 = y7h.i(value, this.g, i5, this.h - i5);
                    this.i = i4;
                    int i7 = (i6 - i4) - iComputeUInt32SizeNoTag2;
                    v(i7);
                    this.i = i6;
                    this.j += i7;
                } else {
                    int iK = y7h.k(value);
                    v(iK);
                    this.i = y7h.i(value, this.g, this.i, iK);
                    this.j += iK;
                }
            } catch (IndexOutOfBoundsException e) {
                throw new f(e);
            } catch (y7h.d e2) {
                this.j -= this.i - i4;
                this.i = i4;
                h(value, e2);
            }
        }

        @Override // defpackage.s42
        public void writeTag(final int fieldNumber, final int wireType) throws IOException {
            writeUInt32NoTag(kwh.a(fieldNumber, wireType));
        }

        @Override // defpackage.s42
        public void writeUInt32(final int fieldNumber, final int value) throws IOException {
            flushIfNotAvailable(20);
            u(fieldNumber, 0);
            v(value);
        }

        @Override // defpackage.s42
        public void writeUInt32NoTag(int value) throws IOException {
            flushIfNotAvailable(5);
            v(value);
        }

        @Override // defpackage.s42
        public void writeUInt64(final int fieldNumber, final long value) throws IOException {
            flushIfNotAvailable(20);
            u(fieldNumber, 0);
            w(value);
        }

        @Override // defpackage.s42
        public void writeUInt64NoTag(long value) throws IOException {
            flushIfNotAvailable(10);
            w(value);
        }

        @Override // defpackage.s42
        public void writeByteArray(final int fieldNumber, final byte[] value, final int offset, final int length) throws IOException {
            writeTag(fieldNumber, 2);
            writeByteArrayNoTag(value, offset, length);
        }

        @Override // defpackage.s42, defpackage.li1
        public void write(byte[] value, int offset, int length) throws IOException {
            flush();
            this.k.write(value, offset, length);
            this.j += length;
        }

        @Override // defpackage.s42, defpackage.li1
        public void writeLazy(ByteBuffer value) throws IOException {
            flush();
            int iRemaining = value.remaining();
            this.k.writeLazy(value);
            this.j += iRemaining;
        }

        @Override // defpackage.s42, defpackage.li1
        public void write(ByteBuffer value) throws IOException {
            flush();
            int iRemaining = value.remaining();
            this.k.write(value);
            this.j += iRemaining;
        }
    }

    public static final class e extends c {
        public final ByteBuffer k;
        public int l;

        public e(ByteBuffer byteBuffer) {
            super(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            this.k = byteBuffer;
            this.l = byteBuffer.position();
        }

        @Override // s42.c, defpackage.s42
        public void flush() {
            v58.e(this.k, this.l + getTotalBytesWritten());
        }
    }

    public static class f extends IOException {
        public static final String a = "CodedOutputStream was writing to a flat byte array and ran out of space.";
        private static final long serialVersionUID = -6947486886997889499L;

        public f() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public f(String explanationMessage) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + explanationMessage);
        }

        public f(Throwable cause) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", cause);
        }

        public f(String explanationMessage, Throwable cause) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + explanationMessage, cause);
        }
    }

    public static final class g extends b {
        public final OutputStream k;

        public g(OutputStream out, int bufferSize) {
            super(bufferSize);
            if (out == null) {
                throw new NullPointerException("out");
            }
            this.k = out;
        }

        private void doFlush() throws IOException {
            this.k.write(this.g, 0, this.i);
            this.i = 0;
        }

        private void flushIfNotAvailable(int requiredSize) throws IOException {
            if (this.h - this.i < requiredSize) {
                doFlush();
            }
        }

        @Override // defpackage.s42
        public void flush() throws IOException {
            if (this.i > 0) {
                doFlush();
            }
        }

        @Override // defpackage.s42
        public void o(final int fieldNumber, final mca value, b7e schema) throws IOException {
            writeTag(fieldNumber, 2);
            p(value, schema);
        }

        @Override // defpackage.s42
        public void p(final mca value, b7e schema) throws IOException {
            writeUInt32NoTag(((e3) value).e(schema));
            schema.writeTo(value, this.a);
        }

        @Override // defpackage.s42, defpackage.li1
        public void write(byte value) throws IOException {
            if (this.i == this.h) {
                doFlush();
            }
            q(value);
        }

        @Override // defpackage.s42
        public void writeBool(int i, boolean z) throws IOException {
            flushIfNotAvailable(11);
            u(i, 0);
            q(z ? (byte) 1 : (byte) 0);
        }

        @Override // defpackage.s42
        public void writeByteArray(final int fieldNumber, final byte[] value) throws IOException {
            writeByteArray(fieldNumber, value, 0, value.length);
        }

        @Override // defpackage.s42
        public void writeByteArrayNoTag(final byte[] value, int offset, int length) throws IOException {
            writeUInt32NoTag(length);
            write(value, offset, length);
        }

        @Override // defpackage.s42
        public void writeByteBuffer(final int fieldNumber, final ByteBuffer value) throws IOException {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(value.capacity());
            writeRawBytes(value);
        }

        @Override // defpackage.s42
        public void writeBytes(final int fieldNumber, final ui1 value) throws IOException {
            writeTag(fieldNumber, 2);
            writeBytesNoTag(value);
        }

        @Override // defpackage.s42
        public void writeBytesNoTag(final ui1 value) throws IOException {
            writeUInt32NoTag(value.size());
            value.o(this);
        }

        @Override // defpackage.s42
        public void writeFixed32(final int fieldNumber, final int value) throws IOException {
            flushIfNotAvailable(14);
            u(fieldNumber, 5);
            r(value);
        }

        @Override // defpackage.s42
        public void writeFixed32NoTag(final int value) throws IOException {
            flushIfNotAvailable(4);
            r(value);
        }

        @Override // defpackage.s42
        public void writeFixed64(final int fieldNumber, final long value) throws IOException {
            flushIfNotAvailable(18);
            u(fieldNumber, 1);
            s(value);
        }

        @Override // defpackage.s42
        public void writeFixed64NoTag(final long value) throws IOException {
            flushIfNotAvailable(8);
            s(value);
        }

        @Override // defpackage.s42
        public void writeInt32(final int fieldNumber, final int value) throws IOException {
            flushIfNotAvailable(20);
            u(fieldNumber, 0);
            t(value);
        }

        @Override // defpackage.s42
        public void writeInt32NoTag(int value) throws IOException {
            if (value >= 0) {
                writeUInt32NoTag(value);
            } else {
                writeUInt64NoTag(value);
            }
        }

        @Override // defpackage.s42, defpackage.li1
        public void writeLazy(byte[] value, int offset, int length) throws IOException {
            write(value, offset, length);
        }

        @Override // defpackage.s42
        public void writeMessage(final int fieldNumber, final mca value) throws IOException {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value);
        }

        @Override // defpackage.s42
        public void writeMessageNoTag(final mca value) throws IOException {
            writeUInt32NoTag(value.getSerializedSize());
            value.writeTo(this);
        }

        @Override // defpackage.s42
        public void writeMessageSetExtension(final int fieldNumber, final mca value) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeMessage(3, value);
            writeTag(1, 4);
        }

        @Override // defpackage.s42
        public void writeRawBytes(final ByteBuffer value) throws IOException {
            if (value.hasArray()) {
                write(value.array(), value.arrayOffset(), value.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = value.duplicate();
            v58.a(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // defpackage.s42
        public void writeRawMessageSetExtension(final int fieldNumber, final ui1 value) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeBytes(3, value);
            writeTag(1, 4);
        }

        @Override // defpackage.s42
        public void writeString(final int fieldNumber, final String value) throws IOException {
            writeTag(fieldNumber, 2);
            writeStringNoTag(value);
        }

        @Override // defpackage.s42
        public void writeStringNoTag(String value) throws IOException {
            int iK;
            try {
                int length = value.length() * 3;
                int iComputeUInt32SizeNoTag = s42.computeUInt32SizeNoTag(length);
                int i = iComputeUInt32SizeNoTag + length;
                int i2 = this.h;
                if (i > i2) {
                    byte[] bArr = new byte[length];
                    int i3 = y7h.i(value, bArr, 0, length);
                    writeUInt32NoTag(i3);
                    writeLazy(bArr, 0, i3);
                    return;
                }
                if (i > i2 - this.i) {
                    doFlush();
                }
                int iComputeUInt32SizeNoTag2 = s42.computeUInt32SizeNoTag(value.length());
                int i4 = this.i;
                try {
                    if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                        int i5 = i4 + iComputeUInt32SizeNoTag2;
                        this.i = i5;
                        int i6 = y7h.i(value, this.g, i5, this.h - i5);
                        this.i = i4;
                        iK = (i6 - i4) - iComputeUInt32SizeNoTag2;
                        v(iK);
                        this.i = i6;
                    } else {
                        iK = y7h.k(value);
                        v(iK);
                        this.i = y7h.i(value, this.g, this.i, iK);
                    }
                    this.j += iK;
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new f(e);
                } catch (y7h.d e2) {
                    this.j -= this.i - i4;
                    this.i = i4;
                    throw e2;
                }
            } catch (y7h.d e3) {
                h(value, e3);
            }
        }

        @Override // defpackage.s42
        public void writeTag(final int fieldNumber, final int wireType) throws IOException {
            writeUInt32NoTag(kwh.a(fieldNumber, wireType));
        }

        @Override // defpackage.s42
        public void writeUInt32(final int fieldNumber, final int value) throws IOException {
            flushIfNotAvailable(20);
            u(fieldNumber, 0);
            v(value);
        }

        @Override // defpackage.s42
        public void writeUInt32NoTag(int value) throws IOException {
            flushIfNotAvailable(5);
            v(value);
        }

        @Override // defpackage.s42
        public void writeUInt64(final int fieldNumber, final long value) throws IOException {
            flushIfNotAvailable(20);
            u(fieldNumber, 0);
            w(value);
        }

        @Override // defpackage.s42
        public void writeUInt64NoTag(long value) throws IOException {
            flushIfNotAvailable(10);
            w(value);
        }

        @Override // defpackage.s42
        public void writeByteArray(final int fieldNumber, final byte[] value, final int offset, final int length) throws IOException {
            writeTag(fieldNumber, 2);
            writeByteArrayNoTag(value, offset, length);
        }

        @Override // defpackage.s42, defpackage.li1
        public void writeLazy(ByteBuffer value) throws IOException {
            write(value);
        }

        @Override // defpackage.s42, defpackage.li1
        public void write(byte[] value, int offset, int length) throws IOException {
            int i = this.h;
            int i2 = this.i;
            if (i - i2 >= length) {
                System.arraycopy(value, offset, this.g, i2, length);
                this.i += length;
                this.j += length;
                return;
            }
            int i3 = i - i2;
            System.arraycopy(value, offset, this.g, i2, i3);
            int i4 = offset + i3;
            int i5 = length - i3;
            this.i = this.h;
            this.j += i3;
            doFlush();
            if (i5 <= this.h) {
                System.arraycopy(value, i4, this.g, 0, i5);
                this.i = i5;
            } else {
                this.k.write(value, i4, i5);
            }
            this.j += i5;
        }

        @Override // defpackage.s42, defpackage.li1
        public void write(ByteBuffer value) throws IOException {
            int iRemaining = value.remaining();
            int i = this.h;
            int i2 = this.i;
            if (i - i2 >= iRemaining) {
                value.get(this.g, i2, iRemaining);
                this.i += iRemaining;
                this.j += iRemaining;
                return;
            }
            int i3 = i - i2;
            value.get(this.g, i2, i3);
            int i4 = iRemaining - i3;
            this.i = this.h;
            this.j += i3;
            doFlush();
            while (true) {
                int i5 = this.h;
                if (i4 > i5) {
                    value.get(this.g, 0, i5);
                    this.k.write(this.g, 0, this.h);
                    int i6 = this.h;
                    i4 -= i6;
                    this.j += i6;
                } else {
                    value.get(this.g, 0, i4);
                    this.i = i4;
                    this.j += i4;
                    return;
                }
            }
        }
    }

    public static final class h extends s42 {
        public final ByteBuffer g;
        public final ByteBuffer h;
        public final int i;

        public h(ByteBuffer buffer) {
            super();
            this.g = buffer;
            this.h = buffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            this.i = buffer.position();
        }

        private void encode(String value) throws IOException {
            try {
                y7h.j(value, this.h);
            } catch (IndexOutOfBoundsException e) {
                throw new f(e);
            }
        }

        @Override // defpackage.s42
        public void flush() {
            v58.e(this.g, this.h.position());
        }

        @Override // defpackage.s42
        public int getTotalBytesWritten() {
            return this.h.position() - this.i;
        }

        @Override // defpackage.s42
        public void o(final int fieldNumber, final mca value, b7e schema) throws IOException {
            writeTag(fieldNumber, 2);
            p(value, schema);
        }

        @Override // defpackage.s42
        public void p(final mca value, b7e schema) throws IOException {
            writeUInt32NoTag(((e3) value).e(schema));
            schema.writeTo(value, this.a);
        }

        @Override // defpackage.s42
        public int spaceLeft() {
            return this.h.remaining();
        }

        @Override // defpackage.s42, defpackage.li1
        public void write(byte value) throws IOException {
            try {
                this.h.put(value);
            } catch (BufferOverflowException e) {
                throw new f(e);
            }
        }

        @Override // defpackage.s42
        public void writeBool(int i, boolean z) throws IOException {
            writeTag(i, 0);
            write(z ? (byte) 1 : (byte) 0);
        }

        @Override // defpackage.s42
        public void writeByteArray(final int fieldNumber, final byte[] value) throws IOException {
            writeByteArray(fieldNumber, value, 0, value.length);
        }

        @Override // defpackage.s42
        public void writeByteArrayNoTag(final byte[] value, int offset, int length) throws IOException {
            writeUInt32NoTag(length);
            write(value, offset, length);
        }

        @Override // defpackage.s42
        public void writeByteBuffer(final int fieldNumber, final ByteBuffer value) throws IOException {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(value.capacity());
            writeRawBytes(value);
        }

        @Override // defpackage.s42
        public void writeBytes(final int fieldNumber, final ui1 value) throws IOException {
            writeTag(fieldNumber, 2);
            writeBytesNoTag(value);
        }

        @Override // defpackage.s42
        public void writeBytesNoTag(final ui1 value) throws IOException {
            writeUInt32NoTag(value.size());
            value.o(this);
        }

        @Override // defpackage.s42
        public void writeFixed32(final int fieldNumber, final int value) throws IOException {
            writeTag(fieldNumber, 5);
            writeFixed32NoTag(value);
        }

        @Override // defpackage.s42
        public void writeFixed32NoTag(int value) throws IOException {
            try {
                this.h.putInt(value);
            } catch (BufferOverflowException e) {
                throw new f(e);
            }
        }

        @Override // defpackage.s42
        public void writeFixed64(final int fieldNumber, final long value) throws IOException {
            writeTag(fieldNumber, 1);
            writeFixed64NoTag(value);
        }

        @Override // defpackage.s42
        public void writeFixed64NoTag(long value) throws IOException {
            try {
                this.h.putLong(value);
            } catch (BufferOverflowException e) {
                throw new f(e);
            }
        }

        @Override // defpackage.s42
        public void writeInt32(final int fieldNumber, final int value) throws IOException {
            writeTag(fieldNumber, 0);
            writeInt32NoTag(value);
        }

        @Override // defpackage.s42
        public void writeInt32NoTag(int value) throws IOException {
            if (value >= 0) {
                writeUInt32NoTag(value);
            } else {
                writeUInt64NoTag(value);
            }
        }

        @Override // defpackage.s42, defpackage.li1
        public void writeLazy(byte[] value, int offset, int length) throws IOException {
            write(value, offset, length);
        }

        @Override // defpackage.s42
        public void writeMessage(final int fieldNumber, final mca value) throws IOException {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value);
        }

        @Override // defpackage.s42
        public void writeMessageNoTag(final mca value) throws IOException {
            writeUInt32NoTag(value.getSerializedSize());
            value.writeTo(this);
        }

        @Override // defpackage.s42
        public void writeMessageSetExtension(final int fieldNumber, final mca value) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeMessage(3, value);
            writeTag(1, 4);
        }

        @Override // defpackage.s42
        public void writeRawBytes(final ByteBuffer value) throws IOException {
            if (value.hasArray()) {
                write(value.array(), value.arrayOffset(), value.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = value.duplicate();
            v58.a(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // defpackage.s42
        public void writeRawMessageSetExtension(final int fieldNumber, final ui1 value) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeBytes(3, value);
            writeTag(1, 4);
        }

        @Override // defpackage.s42
        public void writeString(final int fieldNumber, final String value) throws IOException {
            writeTag(fieldNumber, 2);
            writeStringNoTag(value);
        }

        @Override // defpackage.s42
        public void writeStringNoTag(String value) throws IOException {
            int iPosition = this.h.position();
            try {
                int iComputeUInt32SizeNoTag = s42.computeUInt32SizeNoTag(value.length() * 3);
                int iComputeUInt32SizeNoTag2 = s42.computeUInt32SizeNoTag(value.length());
                if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                    int iPosition2 = this.h.position() + iComputeUInt32SizeNoTag2;
                    v58.e(this.h, iPosition2);
                    encode(value);
                    int iPosition3 = this.h.position();
                    v58.e(this.h, iPosition);
                    writeUInt32NoTag(iPosition3 - iPosition2);
                    v58.e(this.h, iPosition3);
                } else {
                    writeUInt32NoTag(y7h.k(value));
                    encode(value);
                }
            } catch (y7h.d e) {
                v58.e(this.h, iPosition);
                h(value, e);
            } catch (IllegalArgumentException e2) {
                throw new f(e2);
            }
        }

        @Override // defpackage.s42
        public void writeTag(final int fieldNumber, final int wireType) throws IOException {
            writeUInt32NoTag(kwh.a(fieldNumber, wireType));
        }

        @Override // defpackage.s42
        public void writeUInt32(final int fieldNumber, final int value) throws IOException {
            writeTag(fieldNumber, 0);
            writeUInt32NoTag(value);
        }

        @Override // defpackage.s42
        public void writeUInt32NoTag(int value) throws IOException {
            while ((value & (-128)) != 0) {
                try {
                    this.h.put((byte) ((value & 127) | 128));
                    value >>>= 7;
                } catch (BufferOverflowException e) {
                    throw new f(e);
                }
            }
            this.h.put((byte) value);
        }

        @Override // defpackage.s42
        public void writeUInt64(final int fieldNumber, final long value) throws IOException {
            writeTag(fieldNumber, 0);
            writeUInt64NoTag(value);
        }

        @Override // defpackage.s42
        public void writeUInt64NoTag(long value) throws IOException {
            while (((-128) & value) != 0) {
                try {
                    this.h.put((byte) ((((int) value) & 127) | 128));
                    value >>>= 7;
                } catch (BufferOverflowException e) {
                    throw new f(e);
                }
            }
            this.h.put((byte) value);
        }

        @Override // defpackage.s42
        public void writeByteArray(final int fieldNumber, final byte[] value, final int offset, final int length) throws IOException {
            writeTag(fieldNumber, 2);
            writeByteArrayNoTag(value, offset, length);
        }

        @Override // defpackage.s42, defpackage.li1
        public void writeLazy(ByteBuffer value) throws IOException {
            write(value);
        }

        @Override // defpackage.s42, defpackage.li1
        public void write(byte[] value, int offset, int length) throws IOException {
            try {
                this.h.put(value, offset, length);
            } catch (IndexOutOfBoundsException e) {
                throw new f(e);
            } catch (BufferOverflowException e2) {
                throw new f(e2);
            }
        }

        @Override // defpackage.s42, defpackage.li1
        public void write(ByteBuffer value) throws IOException {
            try {
                this.h.put(value);
            } catch (BufferOverflowException e) {
                throw new f(e);
            }
        }
    }

    public static final class i extends s42 {
        public final ByteBuffer g;
        public final ByteBuffer h;
        public final long i;
        public final long j;
        public final long k;
        public final long l;
        public long m;

        public i(ByteBuffer buffer) {
            super();
            this.g = buffer;
            this.h = buffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            long jK = u3h.k(buffer);
            this.i = jK;
            long jPosition = ((long) buffer.position()) + jK;
            this.j = jPosition;
            long jLimit = jK + ((long) buffer.limit());
            this.k = jLimit;
            this.l = jLimit - 10;
            this.m = jPosition;
        }

        private int bufferPos(long pos) {
            return (int) (pos - this.i);
        }

        public static boolean isSupported() {
            return u3h.K();
        }

        private void repositionBuffer(long pos) {
            v58.e(this.h, bufferPos(pos));
        }

        @Override // defpackage.s42
        public void flush() {
            v58.e(this.g, bufferPos(this.m));
        }

        @Override // defpackage.s42
        public int getTotalBytesWritten() {
            return (int) (this.m - this.j);
        }

        @Override // defpackage.s42
        public void o(int fieldNumber, mca value, b7e schema) throws IOException {
            writeTag(fieldNumber, 2);
            p(value, schema);
        }

        @Override // defpackage.s42
        public void p(mca value, b7e schema) throws IOException {
            writeUInt32NoTag(((e3) value).e(schema));
            schema.writeTo(value, this.a);
        }

        @Override // defpackage.s42
        public int spaceLeft() {
            return (int) (this.k - this.m);
        }

        @Override // defpackage.s42, defpackage.li1
        public void write(byte value) throws IOException {
            long j = this.m;
            if (j >= this.k) {
                throw new f(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.m), Long.valueOf(this.k), 1));
            }
            this.m = 1 + j;
            u3h.Q(j, value);
        }

        @Override // defpackage.s42
        public void writeBool(int i, boolean z) throws IOException {
            writeTag(i, 0);
            write(z ? (byte) 1 : (byte) 0);
        }

        @Override // defpackage.s42
        public void writeByteArray(int fieldNumber, byte[] value) throws IOException {
            writeByteArray(fieldNumber, value, 0, value.length);
        }

        @Override // defpackage.s42
        public void writeByteArrayNoTag(byte[] value, int offset, int length) throws IOException {
            writeUInt32NoTag(length);
            write(value, offset, length);
        }

        @Override // defpackage.s42
        public void writeByteBuffer(int fieldNumber, ByteBuffer value) throws IOException {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(value.capacity());
            writeRawBytes(value);
        }

        @Override // defpackage.s42
        public void writeBytes(int fieldNumber, ui1 value) throws IOException {
            writeTag(fieldNumber, 2);
            writeBytesNoTag(value);
        }

        @Override // defpackage.s42
        public void writeBytesNoTag(ui1 value) throws IOException {
            writeUInt32NoTag(value.size());
            value.o(this);
        }

        @Override // defpackage.s42
        public void writeFixed32(int fieldNumber, int value) throws IOException {
            writeTag(fieldNumber, 5);
            writeFixed32NoTag(value);
        }

        @Override // defpackage.s42
        public void writeFixed32NoTag(int value) throws IOException {
            this.h.putInt(bufferPos(this.m), value);
            this.m += 4;
        }

        @Override // defpackage.s42
        public void writeFixed64(int fieldNumber, long value) throws IOException {
            writeTag(fieldNumber, 1);
            writeFixed64NoTag(value);
        }

        @Override // defpackage.s42
        public void writeFixed64NoTag(long value) throws IOException {
            this.h.putLong(bufferPos(this.m), value);
            this.m += 8;
        }

        @Override // defpackage.s42
        public void writeInt32(int fieldNumber, int value) throws IOException {
            writeTag(fieldNumber, 0);
            writeInt32NoTag(value);
        }

        @Override // defpackage.s42
        public void writeInt32NoTag(int value) throws IOException {
            if (value >= 0) {
                writeUInt32NoTag(value);
            } else {
                writeUInt64NoTag(value);
            }
        }

        @Override // defpackage.s42, defpackage.li1
        public void writeLazy(byte[] value, int offset, int length) throws IOException {
            write(value, offset, length);
        }

        @Override // defpackage.s42
        public void writeMessage(int fieldNumber, mca value) throws IOException {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value);
        }

        @Override // defpackage.s42
        public void writeMessageNoTag(mca value) throws IOException {
            writeUInt32NoTag(value.getSerializedSize());
            value.writeTo(this);
        }

        @Override // defpackage.s42
        public void writeMessageSetExtension(int fieldNumber, mca value) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeMessage(3, value);
            writeTag(1, 4);
        }

        @Override // defpackage.s42
        public void writeRawBytes(ByteBuffer value) throws IOException {
            if (value.hasArray()) {
                write(value.array(), value.arrayOffset(), value.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = value.duplicate();
            v58.a(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // defpackage.s42
        public void writeRawMessageSetExtension(int fieldNumber, ui1 value) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeBytes(3, value);
            writeTag(1, 4);
        }

        @Override // defpackage.s42
        public void writeString(int fieldNumber, String value) throws IOException {
            writeTag(fieldNumber, 2);
            writeStringNoTag(value);
        }

        @Override // defpackage.s42
        public void writeStringNoTag(String value) throws IOException {
            long j = this.m;
            try {
                int iComputeUInt32SizeNoTag = s42.computeUInt32SizeNoTag(value.length() * 3);
                int iComputeUInt32SizeNoTag2 = s42.computeUInt32SizeNoTag(value.length());
                if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                    int iBufferPos = bufferPos(this.m) + iComputeUInt32SizeNoTag2;
                    v58.e(this.h, iBufferPos);
                    y7h.j(value, this.h);
                    int iPosition = this.h.position() - iBufferPos;
                    writeUInt32NoTag(iPosition);
                    this.m += (long) iPosition;
                } else {
                    int iK = y7h.k(value);
                    writeUInt32NoTag(iK);
                    repositionBuffer(this.m);
                    y7h.j(value, this.h);
                    this.m += (long) iK;
                }
            } catch (IndexOutOfBoundsException e) {
                throw new f(e);
            } catch (y7h.d e2) {
                this.m = j;
                repositionBuffer(j);
                h(value, e2);
            } catch (IllegalArgumentException e3) {
                throw new f(e3);
            }
        }

        @Override // defpackage.s42
        public void writeTag(int fieldNumber, int wireType) throws IOException {
            writeUInt32NoTag(kwh.a(fieldNumber, wireType));
        }

        @Override // defpackage.s42
        public void writeUInt32(int fieldNumber, int value) throws IOException {
            writeTag(fieldNumber, 0);
            writeUInt32NoTag(value);
        }

        @Override // defpackage.s42
        public void writeUInt32NoTag(int value) throws IOException {
            if (this.m <= this.l) {
                while ((value & (-128)) != 0) {
                    long j = this.m;
                    this.m = j + 1;
                    u3h.Q(j, (byte) ((value & 127) | 128));
                    value >>>= 7;
                }
                long j2 = this.m;
                this.m = 1 + j2;
                u3h.Q(j2, (byte) value);
                return;
            }
            while (true) {
                long j3 = this.m;
                if (j3 >= this.k) {
                    throw new f(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.m), Long.valueOf(this.k), 1));
                }
                if ((value & (-128)) == 0) {
                    this.m = 1 + j3;
                    u3h.Q(j3, (byte) value);
                    return;
                } else {
                    this.m = j3 + 1;
                    u3h.Q(j3, (byte) ((value & 127) | 128));
                    value >>>= 7;
                }
            }
        }

        @Override // defpackage.s42
        public void writeUInt64(int fieldNumber, long value) throws IOException {
            writeTag(fieldNumber, 0);
            writeUInt64NoTag(value);
        }

        @Override // defpackage.s42
        public void writeUInt64NoTag(long value) throws IOException {
            if (this.m <= this.l) {
                while ((value & (-128)) != 0) {
                    long j = this.m;
                    this.m = j + 1;
                    u3h.Q(j, (byte) ((((int) value) & 127) | 128));
                    value >>>= 7;
                }
                long j2 = this.m;
                this.m = 1 + j2;
                u3h.Q(j2, (byte) value);
                return;
            }
            while (true) {
                long j3 = this.m;
                if (j3 >= this.k) {
                    throw new f(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.m), Long.valueOf(this.k), 1));
                }
                if ((value & (-128)) == 0) {
                    this.m = 1 + j3;
                    u3h.Q(j3, (byte) value);
                    return;
                } else {
                    this.m = j3 + 1;
                    u3h.Q(j3, (byte) ((((int) value) & 127) | 128));
                    value >>>= 7;
                }
            }
        }

        @Override // defpackage.s42
        public void writeByteArray(int fieldNumber, byte[] value, int offset, int length) throws IOException {
            writeTag(fieldNumber, 2);
            writeByteArrayNoTag(value, offset, length);
        }

        @Override // defpackage.s42, defpackage.li1
        public void writeLazy(ByteBuffer value) throws IOException {
            write(value);
        }

        @Override // defpackage.s42, defpackage.li1
        public void write(byte[] value, int offset, int length) throws IOException {
            if (value != null && offset >= 0 && length >= 0 && value.length - length >= offset) {
                long j = length;
                long j2 = this.k - j;
                long j3 = this.m;
                if (j2 >= j3) {
                    u3h.n(value, offset, j3, j);
                    this.m += j;
                    return;
                }
            }
            if (value == null) {
                throw new NullPointerException("value");
            }
            throw new f(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.m), Long.valueOf(this.k), Integer.valueOf(length)));
        }

        @Override // defpackage.s42, defpackage.li1
        public void write(ByteBuffer value) throws IOException {
            try {
                int iRemaining = value.remaining();
                repositionBuffer(this.m);
                this.h.put(value);
                this.m += (long) iRemaining;
            } catch (BufferOverflowException e) {
                throw new f(e);
            }
        }
    }

    @Deprecated
    public static int b(final int fieldNumber, final mca value, b7e schema) {
        return (computeTagSize(fieldNumber) * 2) + c(value, schema);
    }

    @Deprecated
    public static int c(final mca value, b7e schema) {
        return ((e3) value).e(schema);
    }

    public static int computeBoolSize(final int fieldNumber, final boolean value) {
        return computeTagSize(fieldNumber) + computeBoolSizeNoTag(value);
    }

    public static int computeBoolSizeNoTag(final boolean unused) {
        return 1;
    }

    public static int computeByteArraySize(final int fieldNumber, final byte[] value) {
        return computeTagSize(fieldNumber) + computeByteArraySizeNoTag(value);
    }

    public static int computeByteArraySizeNoTag(final byte[] value) {
        return d(value.length);
    }

    public static int computeByteBufferSize(final int fieldNumber, final ByteBuffer value) {
        return computeTagSize(fieldNumber) + computeByteBufferSizeNoTag(value);
    }

    public static int computeByteBufferSizeNoTag(final ByteBuffer value) {
        return d(value.capacity());
    }

    public static int computeBytesSize(final int fieldNumber, final ui1 value) {
        return computeTagSize(fieldNumber) + computeBytesSizeNoTag(value);
    }

    public static int computeBytesSizeNoTag(final ui1 value) {
        return d(value.size());
    }

    public static int computeDoubleSize(final int fieldNumber, final double value) {
        return computeTagSize(fieldNumber) + computeDoubleSizeNoTag(value);
    }

    public static int computeDoubleSizeNoTag(final double unused) {
        return 8;
    }

    public static int computeEnumSize(final int fieldNumber, final int value) {
        return computeTagSize(fieldNumber) + computeEnumSizeNoTag(value);
    }

    public static int computeEnumSizeNoTag(final int value) {
        return computeInt32SizeNoTag(value);
    }

    public static int computeFixed32Size(final int fieldNumber, final int value) {
        return computeTagSize(fieldNumber) + computeFixed32SizeNoTag(value);
    }

    public static int computeFixed32SizeNoTag(final int unused) {
        return 4;
    }

    public static int computeFixed64Size(final int fieldNumber, final long value) {
        return computeTagSize(fieldNumber) + computeFixed64SizeNoTag(value);
    }

    public static int computeFixed64SizeNoTag(final long unused) {
        return 8;
    }

    public static int computeFloatSize(final int fieldNumber, final float value) {
        return computeTagSize(fieldNumber) + computeFloatSizeNoTag(value);
    }

    public static int computeFloatSizeNoTag(final float unused) {
        return 4;
    }

    @Deprecated
    public static int computeGroupSize(final int fieldNumber, final mca value) {
        return (computeTagSize(fieldNumber) * 2) + value.getSerializedSize();
    }

    @yp7(replacement = "value.getSerializedSize()")
    @Deprecated
    public static int computeGroupSizeNoTag(final mca value) {
        return value.getSerializedSize();
    }

    public static int computeInt32Size(final int fieldNumber, final int value) {
        return computeTagSize(fieldNumber) + computeInt32SizeNoTag(value);
    }

    public static int computeInt32SizeNoTag(final int value) {
        if (value >= 0) {
            return computeUInt32SizeNoTag(value);
        }
        return 10;
    }

    public static int computeInt64Size(final int fieldNumber, final long value) {
        return computeTagSize(fieldNumber) + computeInt64SizeNoTag(value);
    }

    public static int computeInt64SizeNoTag(final long value) {
        return computeUInt64SizeNoTag(value);
    }

    public static int computeLazyFieldMessageSetExtensionSize(final int fieldNumber, final uk8 value) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, fieldNumber) + computeLazyFieldSize(3, value);
    }

    public static int computeLazyFieldSize(final int fieldNumber, final uk8 value) {
        return computeTagSize(fieldNumber) + computeLazyFieldSizeNoTag(value);
    }

    public static int computeLazyFieldSizeNoTag(final uk8 value) {
        return d(value.getSerializedSize());
    }

    public static int computeMessageSetExtensionSize(final int fieldNumber, final mca value) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, fieldNumber) + computeMessageSize(3, value);
    }

    public static int computeMessageSize(final int fieldNumber, final mca value) {
        return computeTagSize(fieldNumber) + computeMessageSizeNoTag(value);
    }

    public static int computeMessageSizeNoTag(final mca value) {
        return d(value.getSerializedSize());
    }

    public static int computeRawMessageSetExtensionSize(final int fieldNumber, final ui1 value) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, fieldNumber) + computeBytesSize(3, value);
    }

    @yp7(imports = {"com.google.protobuf.CodedOutputStream"}, replacement = "CodedOutputStream.computeUInt32SizeNoTag(value)")
    @Deprecated
    public static int computeRawVarint32Size(final int value) {
        return computeUInt32SizeNoTag(value);
    }

    @yp7(imports = {"com.google.protobuf.CodedOutputStream"}, replacement = "CodedOutputStream.computeUInt64SizeNoTag(value)")
    @Deprecated
    public static int computeRawVarint64Size(long value) {
        return computeUInt64SizeNoTag(value);
    }

    public static int computeSFixed32Size(final int fieldNumber, final int value) {
        return computeTagSize(fieldNumber) + computeSFixed32SizeNoTag(value);
    }

    public static int computeSFixed32SizeNoTag(final int unused) {
        return 4;
    }

    public static int computeSFixed64Size(final int fieldNumber, final long value) {
        return computeTagSize(fieldNumber) + computeSFixed64SizeNoTag(value);
    }

    public static int computeSFixed64SizeNoTag(final long unused) {
        return 8;
    }

    public static int computeSInt32Size(final int fieldNumber, final int value) {
        return computeTagSize(fieldNumber) + computeSInt32SizeNoTag(value);
    }

    public static int computeSInt32SizeNoTag(final int value) {
        return computeUInt32SizeNoTag(encodeZigZag32(value));
    }

    public static int computeSInt64Size(final int fieldNumber, final long value) {
        return computeTagSize(fieldNumber) + computeSInt64SizeNoTag(value);
    }

    public static int computeSInt64SizeNoTag(final long value) {
        return computeUInt64SizeNoTag(encodeZigZag64(value));
    }

    public static int computeStringSize(final int fieldNumber, final String value) {
        return computeTagSize(fieldNumber) + computeStringSizeNoTag(value);
    }

    public static int computeStringSizeNoTag(final String value) {
        int length;
        try {
            length = y7h.k(value);
        } catch (y7h.d unused) {
            length = value.getBytes(cx7.b).length;
        }
        return d(length);
    }

    public static int computeTagSize(final int fieldNumber) {
        return computeUInt32SizeNoTag(kwh.a(fieldNumber, 0));
    }

    public static int computeUInt32Size(final int fieldNumber, final int value) {
        return computeTagSize(fieldNumber) + computeUInt32SizeNoTag(value);
    }

    public static int computeUInt32SizeNoTag(final int value) {
        if ((value & (-128)) == 0) {
            return 1;
        }
        if ((value & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & value) == 0) {
            return 3;
        }
        return (value & (-268435456)) == 0 ? 4 : 5;
    }

    public static int computeUInt64Size(final int fieldNumber, final long value) {
        return computeTagSize(fieldNumber) + computeUInt64SizeNoTag(value);
    }

    public static int computeUInt64SizeNoTag(long value) {
        int i2;
        if (((-128) & value) == 0) {
            return 1;
        }
        if (value < 0) {
            return 10;
        }
        if (((-34359738368L) & value) != 0) {
            value >>>= 28;
            i2 = 6;
        } else {
            i2 = 2;
        }
        if ((p13.m1 & value) != 0) {
            i2 += 2;
            value >>>= 14;
        }
        return (value & (-16384)) != 0 ? i2 + 1 : i2;
    }

    public static int d(int fieldLength) {
        return computeUInt32SizeNoTag(fieldLength) + fieldLength;
    }

    public static int e(final int fieldNumber, final mca value, final b7e schema) {
        return computeTagSize(fieldNumber) + f(value, schema);
    }

    public static int encodeZigZag32(final int n) {
        return (n >> 31) ^ (n << 1);
    }

    public static long encodeZigZag64(final long n) {
        return (n >> 63) ^ (n << 1);
    }

    public static int f(final mca value, final b7e schema) {
        return d(((e3) value).e(schema));
    }

    public static int g(int dataLength) {
        if (dataLength > 4096) {
            return 4096;
        }
        return dataLength;
    }

    public static s42 j(li1 byteOutput, int bufferSize) {
        if (bufferSize >= 0) {
            return new d(byteOutput, bufferSize);
        }
        throw new IllegalArgumentException("bufferSize must be positive");
    }

    public static s42 k(ByteBuffer buffer) {
        return new h(buffer);
    }

    public static s42 l(ByteBuffer buffer) {
        return new i(buffer);
    }

    public static s42 newInstance(final OutputStream output) {
        return newInstance(output, 4096);
    }

    public final void checkNoSpaceLeft() {
        if (spaceLeft() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void flush() throws IOException;

    public abstract int getTotalBytesWritten();

    public final void h(String value, y7h.d cause) throws IOException {
        c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) cause);
        byte[] bytes = value.getBytes(cx7.b);
        try {
            writeUInt32NoTag(bytes.length);
            writeLazy(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e2) {
            throw new f(e2);
        }
    }

    public boolean i() {
        return this.b;
    }

    @Deprecated
    public final void m(final int fieldNumber, final mca value, b7e schema) throws IOException {
        writeTag(fieldNumber, 3);
        n(value, schema);
        writeTag(fieldNumber, 4);
    }

    @Deprecated
    public final void n(final mca value, b7e schema) throws IOException {
        schema.writeTo(value, this.a);
    }

    public abstract void o(final int fieldNumber, final mca value, b7e schema) throws IOException;

    public abstract void p(final mca value, b7e schema) throws IOException;

    public abstract int spaceLeft();

    public void useDeterministicSerialization() {
        this.b = true;
    }

    @Override // defpackage.li1
    public abstract void write(byte value) throws IOException;

    @Override // defpackage.li1
    public abstract void write(ByteBuffer value) throws IOException;

    @Override // defpackage.li1
    public abstract void write(byte[] value, int offset, int length) throws IOException;

    public abstract void writeBool(int fieldNumber, boolean value) throws IOException;

    public final void writeBoolNoTag(boolean z) throws IOException {
        write(z ? (byte) 1 : (byte) 0);
    }

    public abstract void writeByteArray(int fieldNumber, byte[] value) throws IOException;

    public abstract void writeByteArray(int fieldNumber, byte[] value, int offset, int length) throws IOException;

    public final void writeByteArrayNoTag(final byte[] value) throws IOException {
        writeByteArrayNoTag(value, 0, value.length);
    }

    public abstract void writeByteArrayNoTag(final byte[] value, final int offset, final int length) throws IOException;

    public abstract void writeByteBuffer(int fieldNumber, ByteBuffer value) throws IOException;

    public abstract void writeBytes(int fieldNumber, ui1 value) throws IOException;

    public abstract void writeBytesNoTag(final ui1 value) throws IOException;

    public final void writeDouble(final int fieldNumber, final double value) throws IOException {
        writeFixed64(fieldNumber, Double.doubleToRawLongBits(value));
    }

    public final void writeDoubleNoTag(final double value) throws IOException {
        writeFixed64NoTag(Double.doubleToRawLongBits(value));
    }

    public final void writeEnum(final int fieldNumber, final int value) throws IOException {
        writeInt32(fieldNumber, value);
    }

    public final void writeEnumNoTag(final int value) throws IOException {
        writeInt32NoTag(value);
    }

    public abstract void writeFixed32(int fieldNumber, int value) throws IOException;

    public abstract void writeFixed32NoTag(int value) throws IOException;

    public abstract void writeFixed64(int fieldNumber, long value) throws IOException;

    public abstract void writeFixed64NoTag(long value) throws IOException;

    public final void writeFloat(final int fieldNumber, final float value) throws IOException {
        writeFixed32(fieldNumber, Float.floatToRawIntBits(value));
    }

    public final void writeFloatNoTag(final float value) throws IOException {
        writeFixed32NoTag(Float.floatToRawIntBits(value));
    }

    @Deprecated
    public final void writeGroup(final int fieldNumber, final mca value) throws IOException {
        writeTag(fieldNumber, 3);
        writeGroupNoTag(value);
        writeTag(fieldNumber, 4);
    }

    @Deprecated
    public final void writeGroupNoTag(final mca value) throws IOException {
        value.writeTo(this);
    }

    public abstract void writeInt32(int fieldNumber, int value) throws IOException;

    public abstract void writeInt32NoTag(final int value) throws IOException;

    public final void writeInt64(final int fieldNumber, final long value) throws IOException {
        writeUInt64(fieldNumber, value);
    }

    public final void writeInt64NoTag(final long value) throws IOException {
        writeUInt64NoTag(value);
    }

    @Override // defpackage.li1
    public abstract void writeLazy(ByteBuffer value) throws IOException;

    @Override // defpackage.li1
    public abstract void writeLazy(byte[] value, int offset, int length) throws IOException;

    public abstract void writeMessage(final int fieldNumber, final mca value) throws IOException;

    public abstract void writeMessageNoTag(final mca value) throws IOException;

    public abstract void writeMessageSetExtension(final int fieldNumber, final mca value) throws IOException;

    public final void writeRawByte(final byte value) throws IOException {
        write(value);
    }

    public abstract void writeRawBytes(final ByteBuffer value) throws IOException;

    public final void writeRawBytes(final byte[] value) throws IOException {
        write(value, 0, value.length);
    }

    @yp7(replacement = "this.writeFixed32NoTag(value)")
    @Deprecated
    public final void writeRawLittleEndian32(final int value) throws IOException {
        writeFixed32NoTag(value);
    }

    @yp7(replacement = "this.writeFixed64NoTag(value)")
    @Deprecated
    public final void writeRawLittleEndian64(final long value) throws IOException {
        writeFixed64NoTag(value);
    }

    public abstract void writeRawMessageSetExtension(final int fieldNumber, final ui1 value) throws IOException;

    @yp7(replacement = "this.writeUInt32NoTag(value)")
    @Deprecated
    public final void writeRawVarint32(int value) throws IOException {
        writeUInt32NoTag(value);
    }

    @yp7(replacement = "this.writeUInt64NoTag(value)")
    @Deprecated
    public final void writeRawVarint64(long value) throws IOException {
        writeUInt64NoTag(value);
    }

    public final void writeSFixed32(final int fieldNumber, final int value) throws IOException {
        writeFixed32(fieldNumber, value);
    }

    public final void writeSFixed32NoTag(final int value) throws IOException {
        writeFixed32NoTag(value);
    }

    public final void writeSFixed64(final int fieldNumber, final long value) throws IOException {
        writeFixed64(fieldNumber, value);
    }

    public final void writeSFixed64NoTag(final long value) throws IOException {
        writeFixed64NoTag(value);
    }

    public final void writeSInt32(final int fieldNumber, final int value) throws IOException {
        writeUInt32(fieldNumber, encodeZigZag32(value));
    }

    public final void writeSInt32NoTag(final int value) throws IOException {
        writeUInt32NoTag(encodeZigZag32(value));
    }

    public final void writeSInt64(final int fieldNumber, final long value) throws IOException {
        writeUInt64(fieldNumber, encodeZigZag64(value));
    }

    public final void writeSInt64NoTag(final long value) throws IOException {
        writeUInt64NoTag(encodeZigZag64(value));
    }

    public abstract void writeString(int fieldNumber, String value) throws IOException;

    public abstract void writeStringNoTag(String value) throws IOException;

    public abstract void writeTag(int fieldNumber, int wireType) throws IOException;

    public abstract void writeUInt32(int fieldNumber, int value) throws IOException;

    public abstract void writeUInt32NoTag(int value) throws IOException;

    public abstract void writeUInt64(int fieldNumber, long value) throws IOException;

    public abstract void writeUInt64NoTag(long value) throws IOException;

    private s42() {
    }

    public static s42 newInstance(final OutputStream output, final int bufferSize) {
        return new g(output, bufferSize);
    }

    public final void writeRawByte(final int value) throws IOException {
        write((byte) value);
    }

    public final void writeRawBytes(final byte[] value, int offset, int length) throws IOException {
        write(value, offset, length);
    }

    public static s42 newInstance(final byte[] flatArray) {
        return newInstance(flatArray, 0, flatArray.length);
    }

    public final void writeRawBytes(final ui1 value) throws IOException {
        value.o(this);
    }

    public static s42 newInstance(final byte[] flatArray, final int offset, final int length) {
        return new c(flatArray, offset, length);
    }

    public static s42 newInstance(ByteBuffer buffer) {
        if (buffer.hasArray()) {
            return new e(buffer);
        }
        if (buffer.isDirect() && !buffer.isReadOnly()) {
            if (i.isSupported()) {
                return l(buffer);
            }
            return k(buffer);
        }
        throw new IllegalArgumentException("ByteBuffer is read-only");
    }

    @Deprecated
    public static s42 newInstance(ByteBuffer byteBuffer, int unused) {
        return newInstance(byteBuffer);
    }
}
