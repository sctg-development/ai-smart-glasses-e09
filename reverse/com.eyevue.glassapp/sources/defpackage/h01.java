package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public abstract class h01 extends li1 implements szh {
    public static final int e = 4096;
    public static final int f = 1;
    public static final int g = 2;
    public final ne1 a;
    public final int b;
    public final ArrayDeque<dn> c;
    public int d;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[kwh.b.values().length];
            a = iArr;
            try {
                iArr[kwh.b.H.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[kwh.b.F.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[kwh.b.C.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[kwh.b.m.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[kwh.b.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[kwh.b.Z.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[kwh.b.g1.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[kwh.b.h1.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[kwh.b.i1.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[kwh.b.L.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[kwh.b.X.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[kwh.b.f.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[kwh.b.d.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[kwh.b.c.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[kwh.b.N.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[kwh.b.Q.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[kwh.b.Y.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public static final class b extends h01 {
        public ByteBuffer h;
        public int i;
        public int j;

        public b(ne1 alloc, int chunkSize) {
            super(alloc, chunkSize, null);
            nextBuffer();
        }

        private int bytesWrittenToCurrentBuffer() {
            return this.i - this.j;
        }

        private void nextBuffer() {
            nextBuffer(e());
        }

        private int spaceLeft() {
            return this.j + 1;
        }

        private void writeVarint32FiveBytes(int value) {
            ByteBuffer byteBuffer = this.h;
            int i = this.j;
            this.j = i - 1;
            byteBuffer.put(i, (byte) (value >>> 28));
            int i2 = this.j;
            this.j = i2 - 4;
            this.h.putInt(i2 - 3, (value & 127) | 128 | ((((value >>> 21) & 127) | 128) << 24) | ((((value >>> 14) & 127) | 128) << 16) | ((((value >>> 7) & 127) | 128) << 8));
        }

        private void writeVarint32FourBytes(int value) {
            int i = this.j;
            this.j = i - 4;
            this.h.putInt(i - 3, (value & 127) | 128 | ((266338304 & value) << 3) | (((2080768 & value) | 2097152) << 2) | (((value & 16256) | 16384) << 1));
        }

        private void writeVarint32OneByte(int value) {
            ByteBuffer byteBuffer = this.h;
            int i = this.j;
            this.j = i - 1;
            byteBuffer.put(i, (byte) value);
        }

        private void writeVarint32ThreeBytes(int value) {
            int i = this.j - 3;
            this.j = i;
            this.h.putInt(i, (((value & 127) | 128) << 8) | ((2080768 & value) << 10) | (((value & 16256) | 16384) << 9));
        }

        private void writeVarint32TwoBytes(int value) {
            int i = this.j;
            this.j = i - 2;
            this.h.putShort(i - 1, (short) ((value & 127) | 128 | ((value & 16256) << 1)));
        }

        private void writeVarint64EightBytes(long value) {
            int i = this.j;
            this.j = i - 8;
            this.h.putLong(i - 7, (value & 127) | 128 | ((71494644084506624L & value) << 7) | (((558551906910208L & value) | 562949953421312L) << 6) | (((4363686772736L & value) | 4398046511104L) << 5) | (((34091302912L & value) | 34359738368L) << 4) | (((266338304 & value) | 268435456) << 3) | (((2080768 & value) | 2097152) << 2) | (((16256 & value) | 16384) << 1));
        }

        private void writeVarint64EightBytesWithSign(long value) {
            int i = this.j;
            this.j = i - 8;
            this.h.putLong(i - 7, (value & 127) | 128 | (((71494644084506624L & value) | 72057594037927936L) << 7) | (((558551906910208L & value) | 562949953421312L) << 6) | (((4363686772736L & value) | 4398046511104L) << 5) | (((34091302912L & value) | 34359738368L) << 4) | (((266338304 & value) | 268435456) << 3) | (((2080768 & value) | 2097152) << 2) | (((16256 & value) | 16384) << 1));
        }

        private void writeVarint64FiveBytes(long value) {
            int i = this.j;
            this.j = i - 5;
            this.h.putLong(i - 7, (((value & 127) | 128) << 24) | ((34091302912L & value) << 28) | (((266338304 & value) | 268435456) << 27) | (((2080768 & value) | 2097152) << 26) | (((16256 & value) | 16384) << 25));
        }

        private void writeVarint64FourBytes(long value) {
            writeVarint32FourBytes((int) value);
        }

        private void writeVarint64NineBytes(long value) {
            ByteBuffer byteBuffer = this.h;
            int i = this.j;
            this.j = i - 1;
            byteBuffer.put(i, (byte) (value >>> 56));
            writeVarint64EightBytesWithSign(value & 72057594037927935L);
        }

        private void writeVarint64OneByte(long value) {
            writeVarint32OneByte((int) value);
        }

        private void writeVarint64SevenBytes(long value) {
            int i = this.j - 7;
            this.j = i;
            this.h.putLong(i, (((value & 127) | 128) << 8) | ((558551906910208L & value) << 14) | (((4363686772736L & value) | 4398046511104L) << 13) | (((34091302912L & value) | 34359738368L) << 12) | (((266338304 & value) | 268435456) << 11) | (((2080768 & value) | 2097152) << 10) | (((16256 & value) | 16384) << 9));
        }

        private void writeVarint64SixBytes(long value) {
            int i = this.j;
            this.j = i - 6;
            this.h.putLong(i - 7, (((value & 127) | 128) << 16) | ((4363686772736L & value) << 21) | (((34091302912L & value) | 34359738368L) << 20) | (((266338304 & value) | 268435456) << 19) | (((2080768 & value) | 2097152) << 18) | (((16256 & value) | 16384) << 17));
        }

        private void writeVarint64TenBytes(long value) {
            ByteBuffer byteBuffer = this.h;
            int i = this.j;
            this.j = i - 1;
            byteBuffer.put(i, (byte) (value >>> 63));
            ByteBuffer byteBuffer2 = this.h;
            int i2 = this.j;
            this.j = i2 - 1;
            byteBuffer2.put(i2, (byte) (((value >>> 56) & 127) | 128));
            writeVarint64EightBytesWithSign(value & 72057594037927935L);
        }

        private void writeVarint64ThreeBytes(long value) {
            writeVarint32ThreeBytes((int) value);
        }

        private void writeVarint64TwoBytes(long value) {
            writeVarint32TwoBytes((int) value);
        }

        @Override // defpackage.h01
        public void b() {
            if (this.h != null) {
                this.d += bytesWrittenToCurrentBuffer();
                v58.e(this.h, this.j + 1);
                this.h = null;
                this.j = 0;
                this.i = 0;
            }
        }

        @Override // defpackage.h01
        public int getTotalBytesWritten() {
            return this.d + bytesWrittenToCurrentBuffer();
        }

        @Override // defpackage.h01
        public void m(int size) {
            if (spaceLeft() < size) {
                nextBuffer(size);
            }
        }

        @Override // defpackage.h01
        public void n(boolean z) {
            write(z ? (byte) 1 : (byte) 0);
        }

        @Override // defpackage.h01
        public void o(int value) {
            int i = this.j;
            this.j = i - 4;
            this.h.putInt(i - 3, value);
        }

        @Override // defpackage.h01
        public void p(long value) {
            int i = this.j;
            this.j = i - 8;
            this.h.putLong(i - 7, value);
        }

        @Override // defpackage.h01
        public void q(int value) {
            if (value >= 0) {
                v(value);
            } else {
                w(value);
            }
        }

        @Override // defpackage.h01
        public void s(int value) {
            v(s42.encodeZigZag32(value));
        }

        @Override // defpackage.h01
        public void t(long value) {
            w(s42.encodeZigZag64(value));
        }

        @Override // defpackage.h01
        public void u(String in) {
            int i;
            int i2;
            int i3;
            char cCharAt;
            m(in.length());
            int length = in.length() - 1;
            this.j -= length;
            while (length >= 0 && (cCharAt = in.charAt(length)) < 128) {
                this.h.put(this.j + length, (byte) cCharAt);
                length--;
            }
            if (length == -1) {
                this.j--;
                return;
            }
            this.j += length;
            while (length >= 0) {
                char cCharAt2 = in.charAt(length);
                if (cCharAt2 < 128 && (i3 = this.j) >= 0) {
                    ByteBuffer byteBuffer = this.h;
                    this.j = i3 - 1;
                    byteBuffer.put(i3, (byte) cCharAt2);
                } else if (cCharAt2 < 2048 && (i2 = this.j) > 0) {
                    ByteBuffer byteBuffer2 = this.h;
                    this.j = i2 - 1;
                    byteBuffer2.put(i2, (byte) ((cCharAt2 & '?') | 128));
                    ByteBuffer byteBuffer3 = this.h;
                    int i4 = this.j;
                    this.j = i4 - 1;
                    byteBuffer3.put(i4, (byte) ((cCharAt2 >>> 6) | 960));
                } else if ((cCharAt2 < 55296 || 57343 < cCharAt2) && (i = this.j) > 1) {
                    ByteBuffer byteBuffer4 = this.h;
                    this.j = i - 1;
                    byteBuffer4.put(i, (byte) ((cCharAt2 & '?') | 128));
                    ByteBuffer byteBuffer5 = this.h;
                    int i5 = this.j;
                    this.j = i5 - 1;
                    byteBuffer5.put(i5, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    ByteBuffer byteBuffer6 = this.h;
                    int i6 = this.j;
                    this.j = i6 - 1;
                    byteBuffer6.put(i6, (byte) ((cCharAt2 >>> '\f') | 480));
                } else {
                    if (this.j > 2) {
                        if (length != 0) {
                            char cCharAt3 = in.charAt(length - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                ByteBuffer byteBuffer7 = this.h;
                                int i7 = this.j;
                                this.j = i7 - 1;
                                byteBuffer7.put(i7, (byte) ((codePoint & 63) | 128));
                                ByteBuffer byteBuffer8 = this.h;
                                int i8 = this.j;
                                this.j = i8 - 1;
                                byteBuffer8.put(i8, (byte) (((codePoint >>> 6) & 63) | 128));
                                ByteBuffer byteBuffer9 = this.h;
                                int i9 = this.j;
                                this.j = i9 - 1;
                                byteBuffer9.put(i9, (byte) (((codePoint >>> 12) & 63) | 128));
                                ByteBuffer byteBuffer10 = this.h;
                                int i10 = this.j;
                                this.j = i10 - 1;
                                byteBuffer10.put(i10, (byte) ((codePoint >>> 18) | 240));
                            }
                        }
                        throw new y7h.d(length - 1, length);
                    }
                    m(length);
                    length++;
                }
                length--;
            }
        }

        @Override // defpackage.h01
        public void v(int value) {
            if ((value & (-128)) == 0) {
                writeVarint32OneByte(value);
                return;
            }
            if ((value & (-16384)) == 0) {
                writeVarint32TwoBytes(value);
                return;
            }
            if (((-2097152) & value) == 0) {
                writeVarint32ThreeBytes(value);
            } else if (((-268435456) & value) == 0) {
                writeVarint32FourBytes(value);
            } else {
                writeVarint32FiveBytes(value);
            }
        }

        @Override // defpackage.h01
        public void w(long value) {
            switch (h01.computeUInt64SizeNoTag(value)) {
                case 1:
                    writeVarint64OneByte(value);
                    break;
                case 2:
                    writeVarint64TwoBytes(value);
                    break;
                case 3:
                    writeVarint64ThreeBytes(value);
                    break;
                case 4:
                    writeVarint64FourBytes(value);
                    break;
                case 5:
                    writeVarint64FiveBytes(value);
                    break;
                case 6:
                    writeVarint64SixBytes(value);
                    break;
                case 7:
                    writeVarint64SevenBytes(value);
                    break;
                case 8:
                    writeVarint64EightBytes(value);
                    break;
                case 9:
                    writeVarint64NineBytes(value);
                    break;
                case 10:
                    writeVarint64TenBytes(value);
                    break;
            }
        }

        @Override // defpackage.li1
        public void write(byte value) {
            ByteBuffer byteBuffer = this.h;
            int i = this.j;
            this.j = i - 1;
            byteBuffer.put(i, value);
        }

        @Override // defpackage.szh
        public void writeBool(int i, boolean z) {
            m(6);
            write(z ? (byte) 1 : (byte) 0);
            writeTag(i, 0);
        }

        @Override // defpackage.szh
        public void writeBytes(int fieldNumber, ui1 value) {
            try {
                value.r(this);
                m(10);
                v(value.size());
                writeTag(fieldNumber, 2);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // defpackage.szh
        @Deprecated
        public void writeEndGroup(int fieldNumber) {
            writeTag(fieldNumber, 4);
        }

        @Override // defpackage.szh
        public void writeFixed32(int fieldNumber, int value) {
            m(9);
            o(value);
            writeTag(fieldNumber, 5);
        }

        @Override // defpackage.szh
        public void writeFixed64(int fieldNumber, long value) {
            m(13);
            p(value);
            writeTag(fieldNumber, 1);
        }

        @Override // defpackage.szh
        @Deprecated
        public void writeGroup(int fieldNumber, Object value) throws IOException {
            writeTag(fieldNumber, 4);
            dzc.getInstance().writeTo(value, this);
            writeTag(fieldNumber, 3);
        }

        @Override // defpackage.szh
        public void writeInt32(int fieldNumber, int value) {
            m(15);
            q(value);
            writeTag(fieldNumber, 0);
        }

        @Override // defpackage.li1
        public void writeLazy(byte[] value, int offset, int length) {
            if (spaceLeft() < length) {
                this.d += length;
                this.c.addFirst(dn.wrap(value, offset, length));
                nextBuffer();
            } else {
                int i = this.j - length;
                this.j = i;
                v58.e(this.h, i + 1);
                this.h.put(value, offset, length);
            }
        }

        @Override // defpackage.szh
        public void writeMessage(int fieldNumber, Object value) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            dzc.getInstance().writeTo(value, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            m(10);
            v(totalBytesWritten2);
            writeTag(fieldNumber, 2);
        }

        @Override // defpackage.szh
        public void writeSInt32(int fieldNumber, int value) {
            m(10);
            s(value);
            writeTag(fieldNumber, 0);
        }

        @Override // defpackage.szh
        public void writeSInt64(int fieldNumber, long value) {
            m(15);
            t(value);
            writeTag(fieldNumber, 0);
        }

        @Override // defpackage.szh
        @Deprecated
        public void writeStartGroup(int fieldNumber) {
            writeTag(fieldNumber, 3);
        }

        @Override // defpackage.szh
        public void writeString(int fieldNumber, String value) {
            int totalBytesWritten = getTotalBytesWritten();
            u(value);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            m(10);
            v(totalBytesWritten2);
            writeTag(fieldNumber, 2);
        }

        @Override // defpackage.h01
        public void writeTag(int fieldNumber, int wireType) {
            v(kwh.a(fieldNumber, wireType));
        }

        @Override // defpackage.szh
        public void writeUInt32(int fieldNumber, int value) {
            m(10);
            v(value);
            writeTag(fieldNumber, 0);
        }

        @Override // defpackage.szh
        public void writeUInt64(int fieldNumber, long value) {
            m(15);
            w(value);
            writeTag(fieldNumber, 0);
        }

        private void nextBuffer(int capacity) {
            nextBuffer(f(capacity));
        }

        @Override // defpackage.li1
        public void write(byte[] value, int offset, int length) {
            if (spaceLeft() < length) {
                nextBuffer(length);
            }
            int i = this.j - length;
            this.j = i;
            v58.e(this.h, i + 1);
            this.h.put(value, offset, length);
        }

        private void nextBuffer(dn allocatedBuffer) {
            if (allocatedBuffer.hasNioBuffer()) {
                ByteBuffer byteBufferNioBuffer = allocatedBuffer.nioBuffer();
                if (byteBufferNioBuffer.isDirect()) {
                    b();
                    this.c.addFirst(allocatedBuffer);
                    this.h = byteBufferNioBuffer;
                    v58.c(byteBufferNioBuffer, byteBufferNioBuffer.capacity());
                    v58.e(this.h, 0);
                    this.h.order(ByteOrder.LITTLE_ENDIAN);
                    int iLimit = this.h.limit() - 1;
                    this.i = iLimit;
                    this.j = iLimit;
                    return;
                }
                throw new RuntimeException("Allocator returned non-direct buffer");
            }
            throw new RuntimeException("Allocated buffer does not have NIO buffer");
        }

        @Override // defpackage.szh
        public void writeGroup(int fieldNumber, Object value, b7e schema) throws IOException {
            writeTag(fieldNumber, 4);
            schema.writeTo(value, this);
            writeTag(fieldNumber, 3);
        }

        @Override // defpackage.li1
        public void write(ByteBuffer value) {
            int iRemaining = value.remaining();
            if (spaceLeft() < iRemaining) {
                nextBuffer(iRemaining);
            }
            int i = this.j - iRemaining;
            this.j = i;
            v58.e(this.h, i + 1);
            this.h.put(value);
        }

        @Override // defpackage.szh
        public void writeMessage(int fieldNumber, Object value, b7e schema) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            schema.writeTo(value, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            m(10);
            v(totalBytesWritten2);
            writeTag(fieldNumber, 2);
        }

        @Override // defpackage.li1
        public void writeLazy(ByteBuffer value) {
            int iRemaining = value.remaining();
            if (spaceLeft() < iRemaining) {
                this.d += iRemaining;
                this.c.addFirst(dn.wrap(value));
                nextBuffer();
            } else {
                int i = this.j - iRemaining;
                this.j = i;
                v58.e(this.h, i + 1);
                this.h.put(value);
            }
        }
    }

    public static final class c extends h01 {
        public dn h;
        public byte[] i;
        public int j;
        public int k;
        public int l;
        public int m;
        public int n;

        public c(ne1 alloc, int chunkSize) {
            super(alloc, chunkSize, null);
            nextBuffer();
        }

        private void nextBuffer() {
            nextBuffer(g());
        }

        private void writeVarint32FiveBytes(int value) {
            byte[] bArr = this.i;
            int i = this.n;
            int i2 = i - 1;
            this.n = i2;
            bArr[i] = (byte) (value >>> 28);
            int i3 = i - 2;
            this.n = i3;
            bArr[i2] = (byte) (((value >>> 21) & 127) | 128);
            int i4 = i - 3;
            this.n = i4;
            bArr[i3] = (byte) (((value >>> 14) & 127) | 128);
            int i5 = i - 4;
            this.n = i5;
            bArr[i4] = (byte) (((value >>> 7) & 127) | 128);
            this.n = i - 5;
            bArr[i5] = (byte) ((value & 127) | 128);
        }

        private void writeVarint32FourBytes(int value) {
            byte[] bArr = this.i;
            int i = this.n;
            int i2 = i - 1;
            this.n = i2;
            bArr[i] = (byte) (value >>> 21);
            int i3 = i - 2;
            this.n = i3;
            bArr[i2] = (byte) (((value >>> 14) & 127) | 128);
            int i4 = i - 3;
            this.n = i4;
            bArr[i3] = (byte) (((value >>> 7) & 127) | 128);
            this.n = i - 4;
            bArr[i4] = (byte) ((value & 127) | 128);
        }

        private void writeVarint32OneByte(int value) {
            byte[] bArr = this.i;
            int i = this.n;
            this.n = i - 1;
            bArr[i] = (byte) value;
        }

        private void writeVarint32ThreeBytes(int value) {
            byte[] bArr = this.i;
            int i = this.n;
            int i2 = i - 1;
            this.n = i2;
            bArr[i] = (byte) (value >>> 14);
            int i3 = i - 2;
            this.n = i3;
            bArr[i2] = (byte) (((value >>> 7) & 127) | 128);
            this.n = i - 3;
            bArr[i3] = (byte) ((value & 127) | 128);
        }

        private void writeVarint32TwoBytes(int value) {
            byte[] bArr = this.i;
            int i = this.n;
            int i2 = i - 1;
            this.n = i2;
            bArr[i] = (byte) (value >>> 7);
            this.n = i - 2;
            bArr[i2] = (byte) ((value & 127) | 128);
        }

        private void writeVarint64EightBytes(long value) {
            byte[] bArr = this.i;
            int i = this.n;
            int i2 = i - 1;
            this.n = i2;
            bArr[i] = (byte) (value >>> 49);
            int i3 = i - 2;
            this.n = i3;
            bArr[i2] = (byte) (((value >>> 42) & 127) | 128);
            int i4 = i - 3;
            this.n = i4;
            bArr[i3] = (byte) (((value >>> 35) & 127) | 128);
            int i5 = i - 4;
            this.n = i5;
            bArr[i4] = (byte) (((value >>> 28) & 127) | 128);
            int i6 = i - 5;
            this.n = i6;
            bArr[i5] = (byte) (((value >>> 21) & 127) | 128);
            int i7 = i - 6;
            this.n = i7;
            bArr[i6] = (byte) (((value >>> 14) & 127) | 128);
            int i8 = i - 7;
            this.n = i8;
            bArr[i7] = (byte) (((value >>> 7) & 127) | 128);
            this.n = i - 8;
            bArr[i8] = (byte) ((value & 127) | 128);
        }

        private void writeVarint64FiveBytes(long value) {
            byte[] bArr = this.i;
            int i = this.n;
            int i2 = i - 1;
            this.n = i2;
            bArr[i] = (byte) (value >>> 28);
            int i3 = i - 2;
            this.n = i3;
            bArr[i2] = (byte) (((value >>> 21) & 127) | 128);
            int i4 = i - 3;
            this.n = i4;
            bArr[i3] = (byte) (((value >>> 14) & 127) | 128);
            int i5 = i - 4;
            this.n = i5;
            bArr[i4] = (byte) (((value >>> 7) & 127) | 128);
            this.n = i - 5;
            bArr[i5] = (byte) ((value & 127) | 128);
        }

        private void writeVarint64FourBytes(long value) {
            byte[] bArr = this.i;
            int i = this.n;
            int i2 = i - 1;
            this.n = i2;
            bArr[i] = (byte) (value >>> 21);
            int i3 = i - 2;
            this.n = i3;
            bArr[i2] = (byte) (((value >>> 14) & 127) | 128);
            int i4 = i - 3;
            this.n = i4;
            bArr[i3] = (byte) (((value >>> 7) & 127) | 128);
            this.n = i - 4;
            bArr[i4] = (byte) ((value & 127) | 128);
        }

        private void writeVarint64NineBytes(long value) {
            byte[] bArr = this.i;
            int i = this.n;
            int i2 = i - 1;
            this.n = i2;
            bArr[i] = (byte) (value >>> 56);
            int i3 = i - 2;
            this.n = i3;
            bArr[i2] = (byte) (((value >>> 49) & 127) | 128);
            int i4 = i - 3;
            this.n = i4;
            bArr[i3] = (byte) (((value >>> 42) & 127) | 128);
            int i5 = i - 4;
            this.n = i5;
            bArr[i4] = (byte) (((value >>> 35) & 127) | 128);
            int i6 = i - 5;
            this.n = i6;
            bArr[i5] = (byte) (((value >>> 28) & 127) | 128);
            int i7 = i - 6;
            this.n = i7;
            bArr[i6] = (byte) (((value >>> 21) & 127) | 128);
            int i8 = i - 7;
            this.n = i8;
            bArr[i7] = (byte) (((value >>> 14) & 127) | 128);
            int i9 = i - 8;
            this.n = i9;
            bArr[i8] = (byte) (((value >>> 7) & 127) | 128);
            this.n = i - 9;
            bArr[i9] = (byte) ((value & 127) | 128);
        }

        private void writeVarint64OneByte(long value) {
            byte[] bArr = this.i;
            int i = this.n;
            this.n = i - 1;
            bArr[i] = (byte) value;
        }

        private void writeVarint64SevenBytes(long value) {
            byte[] bArr = this.i;
            int i = this.n;
            int i2 = i - 1;
            this.n = i2;
            bArr[i] = (byte) (value >>> 42);
            int i3 = i - 2;
            this.n = i3;
            bArr[i2] = (byte) (((value >>> 35) & 127) | 128);
            int i4 = i - 3;
            this.n = i4;
            bArr[i3] = (byte) (((value >>> 28) & 127) | 128);
            int i5 = i - 4;
            this.n = i5;
            bArr[i4] = (byte) (((value >>> 21) & 127) | 128);
            int i6 = i - 5;
            this.n = i6;
            bArr[i5] = (byte) (((value >>> 14) & 127) | 128);
            int i7 = i - 6;
            this.n = i7;
            bArr[i6] = (byte) (((value >>> 7) & 127) | 128);
            this.n = i - 7;
            bArr[i7] = (byte) ((value & 127) | 128);
        }

        private void writeVarint64SixBytes(long value) {
            byte[] bArr = this.i;
            int i = this.n;
            int i2 = i - 1;
            this.n = i2;
            bArr[i] = (byte) (value >>> 35);
            int i3 = i - 2;
            this.n = i3;
            bArr[i2] = (byte) (((value >>> 28) & 127) | 128);
            int i4 = i - 3;
            this.n = i4;
            bArr[i3] = (byte) (((value >>> 21) & 127) | 128);
            int i5 = i - 4;
            this.n = i5;
            bArr[i4] = (byte) (((value >>> 14) & 127) | 128);
            int i6 = i - 5;
            this.n = i6;
            bArr[i5] = (byte) (((value >>> 7) & 127) | 128);
            this.n = i - 6;
            bArr[i6] = (byte) ((value & 127) | 128);
        }

        private void writeVarint64TenBytes(long value) {
            byte[] bArr = this.i;
            int i = this.n;
            int i2 = i - 1;
            this.n = i2;
            bArr[i] = (byte) (value >>> 63);
            int i3 = i - 2;
            this.n = i3;
            bArr[i2] = (byte) (((value >>> 56) & 127) | 128);
            int i4 = i - 3;
            this.n = i4;
            bArr[i3] = (byte) (((value >>> 49) & 127) | 128);
            int i5 = i - 4;
            this.n = i5;
            bArr[i4] = (byte) (((value >>> 42) & 127) | 128);
            int i6 = i - 5;
            this.n = i6;
            bArr[i5] = (byte) (((value >>> 35) & 127) | 128);
            int i7 = i - 6;
            this.n = i7;
            bArr[i6] = (byte) (((value >>> 28) & 127) | 128);
            int i8 = i - 7;
            this.n = i8;
            bArr[i7] = (byte) (((value >>> 21) & 127) | 128);
            int i9 = i - 8;
            this.n = i9;
            bArr[i8] = (byte) (((value >>> 14) & 127) | 128);
            int i10 = i - 9;
            this.n = i10;
            bArr[i9] = (byte) (((value >>> 7) & 127) | 128);
            this.n = i - 10;
            bArr[i10] = (byte) ((value & 127) | 128);
        }

        private void writeVarint64ThreeBytes(long value) {
            byte[] bArr = this.i;
            int i = this.n;
            int i2 = i - 1;
            this.n = i2;
            bArr[i] = (byte) (((int) value) >>> 14);
            int i3 = i - 2;
            this.n = i3;
            bArr[i2] = (byte) (((value >>> 7) & 127) | 128);
            this.n = i - 3;
            bArr[i3] = (byte) ((value & 127) | 128);
        }

        private void writeVarint64TwoBytes(long value) {
            byte[] bArr = this.i;
            int i = this.n;
            int i2 = i - 1;
            this.n = i2;
            bArr[i] = (byte) (value >>> 7);
            this.n = i - 2;
            bArr[i2] = (byte) ((((int) value) & 127) | 128);
        }

        @Override // defpackage.h01
        public void b() {
            if (this.h != null) {
                this.d += bytesWrittenToCurrentBuffer();
                dn dnVar = this.h;
                dnVar.position((this.n - dnVar.arrayOffset()) + 1);
                this.h = null;
                this.n = 0;
                this.m = 0;
            }
        }

        public int bytesWrittenToCurrentBuffer() {
            return this.m - this.n;
        }

        @Override // defpackage.h01
        public int getTotalBytesWritten() {
            return this.d + bytesWrittenToCurrentBuffer();
        }

        @Override // defpackage.h01
        public void m(int size) {
            if (spaceLeft() < size) {
                nextBuffer(size);
            }
        }

        @Override // defpackage.h01
        public void n(boolean z) {
            write(z ? (byte) 1 : (byte) 0);
        }

        @Override // defpackage.h01
        public void o(int value) {
            byte[] bArr = this.i;
            int i = this.n;
            int i2 = i - 1;
            this.n = i2;
            bArr[i] = (byte) ((value >> 24) & 255);
            int i3 = i - 2;
            this.n = i3;
            bArr[i2] = (byte) ((value >> 16) & 255);
            int i4 = i - 3;
            this.n = i4;
            bArr[i3] = (byte) ((value >> 8) & 255);
            this.n = i - 4;
            bArr[i4] = (byte) (value & 255);
        }

        @Override // defpackage.h01
        public void p(long value) {
            byte[] bArr = this.i;
            int i = this.n;
            int i2 = i - 1;
            this.n = i2;
            bArr[i] = (byte) (((int) (value >> 56)) & 255);
            int i3 = i - 2;
            this.n = i3;
            bArr[i2] = (byte) (((int) (value >> 48)) & 255);
            int i4 = i - 3;
            this.n = i4;
            bArr[i3] = (byte) (((int) (value >> 40)) & 255);
            int i5 = i - 4;
            this.n = i5;
            bArr[i4] = (byte) (((int) (value >> 32)) & 255);
            int i6 = i - 5;
            this.n = i6;
            bArr[i5] = (byte) (((int) (value >> 24)) & 255);
            int i7 = i - 6;
            this.n = i7;
            bArr[i6] = (byte) (((int) (value >> 16)) & 255);
            int i8 = i - 7;
            this.n = i8;
            bArr[i7] = (byte) (((int) (value >> 8)) & 255);
            this.n = i - 8;
            bArr[i8] = (byte) (((int) value) & 255);
        }

        @Override // defpackage.h01
        public void q(int value) {
            if (value >= 0) {
                v(value);
            } else {
                w(value);
            }
        }

        @Override // defpackage.h01
        public void s(int value) {
            v(s42.encodeZigZag32(value));
        }

        public int spaceLeft() {
            return this.n - this.l;
        }

        @Override // defpackage.h01
        public void t(long value) {
            w(s42.encodeZigZag64(value));
        }

        @Override // defpackage.h01
        public void u(String in) {
            int i;
            int i2;
            int i3;
            char cCharAt;
            m(in.length());
            int length = in.length() - 1;
            this.n -= length;
            while (length >= 0 && (cCharAt = in.charAt(length)) < 128) {
                this.i[this.n + length] = (byte) cCharAt;
                length--;
            }
            if (length == -1) {
                this.n--;
                return;
            }
            this.n += length;
            while (length >= 0) {
                char cCharAt2 = in.charAt(length);
                if (cCharAt2 < 128 && (i3 = this.n) > this.l) {
                    byte[] bArr = this.i;
                    this.n = i3 - 1;
                    bArr[i3] = (byte) cCharAt2;
                } else if (cCharAt2 < 2048 && (i2 = this.n) > this.j) {
                    byte[] bArr2 = this.i;
                    int i4 = i2 - 1;
                    this.n = i4;
                    bArr2[i2] = (byte) ((cCharAt2 & '?') | 128);
                    this.n = i2 - 2;
                    bArr2[i4] = (byte) ((cCharAt2 >>> 6) | 960);
                } else if ((cCharAt2 < 55296 || 57343 < cCharAt2) && (i = this.n) > this.j + 1) {
                    byte[] bArr3 = this.i;
                    int i5 = i - 1;
                    this.n = i5;
                    bArr3[i] = (byte) ((cCharAt2 & '?') | 128);
                    int i6 = i - 2;
                    this.n = i6;
                    bArr3[i5] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    this.n = i - 3;
                    bArr3[i6] = (byte) ((cCharAt2 >>> '\f') | 480);
                } else {
                    if (this.n > this.j + 2) {
                        if (length != 0) {
                            char cCharAt3 = in.charAt(length - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                byte[] bArr4 = this.i;
                                int i7 = this.n;
                                int i8 = i7 - 1;
                                this.n = i8;
                                bArr4[i7] = (byte) ((codePoint & 63) | 128);
                                int i9 = i7 - 2;
                                this.n = i9;
                                bArr4[i8] = (byte) (((codePoint >>> 6) & 63) | 128);
                                int i10 = i7 - 3;
                                this.n = i10;
                                bArr4[i9] = (byte) (((codePoint >>> 12) & 63) | 128);
                                this.n = i7 - 4;
                                bArr4[i10] = (byte) ((codePoint >>> 18) | 240);
                            }
                        }
                        throw new y7h.d(length - 1, length);
                    }
                    m(length);
                    length++;
                }
                length--;
            }
        }

        @Override // defpackage.h01
        public void v(int value) {
            if ((value & (-128)) == 0) {
                writeVarint32OneByte(value);
                return;
            }
            if ((value & (-16384)) == 0) {
                writeVarint32TwoBytes(value);
                return;
            }
            if (((-2097152) & value) == 0) {
                writeVarint32ThreeBytes(value);
            } else if (((-268435456) & value) == 0) {
                writeVarint32FourBytes(value);
            } else {
                writeVarint32FiveBytes(value);
            }
        }

        @Override // defpackage.h01
        public void w(long value) {
            switch (h01.computeUInt64SizeNoTag(value)) {
                case 1:
                    writeVarint64OneByte(value);
                    break;
                case 2:
                    writeVarint64TwoBytes(value);
                    break;
                case 3:
                    writeVarint64ThreeBytes(value);
                    break;
                case 4:
                    writeVarint64FourBytes(value);
                    break;
                case 5:
                    writeVarint64FiveBytes(value);
                    break;
                case 6:
                    writeVarint64SixBytes(value);
                    break;
                case 7:
                    writeVarint64SevenBytes(value);
                    break;
                case 8:
                    writeVarint64EightBytes(value);
                    break;
                case 9:
                    writeVarint64NineBytes(value);
                    break;
                case 10:
                    writeVarint64TenBytes(value);
                    break;
            }
        }

        @Override // defpackage.li1
        public void write(byte value) {
            byte[] bArr = this.i;
            int i = this.n;
            this.n = i - 1;
            bArr[i] = value;
        }

        @Override // defpackage.szh
        public void writeBool(int i, boolean z) throws IOException {
            m(6);
            write(z ? (byte) 1 : (byte) 0);
            writeTag(i, 0);
        }

        @Override // defpackage.szh
        public void writeBytes(int fieldNumber, ui1 value) throws IOException {
            try {
                value.r(this);
                m(10);
                v(value.size());
                writeTag(fieldNumber, 2);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // defpackage.szh
        public void writeEndGroup(int fieldNumber) {
            writeTag(fieldNumber, 4);
        }

        @Override // defpackage.szh
        public void writeFixed32(int fieldNumber, int value) throws IOException {
            m(9);
            o(value);
            writeTag(fieldNumber, 5);
        }

        @Override // defpackage.szh
        public void writeFixed64(int fieldNumber, long value) throws IOException {
            m(13);
            p(value);
            writeTag(fieldNumber, 1);
        }

        @Override // defpackage.szh
        @Deprecated
        public void writeGroup(int fieldNumber, Object value) throws IOException {
            writeTag(fieldNumber, 4);
            dzc.getInstance().writeTo(value, this);
            writeTag(fieldNumber, 3);
        }

        @Override // defpackage.szh
        public void writeInt32(int fieldNumber, int value) throws IOException {
            m(15);
            q(value);
            writeTag(fieldNumber, 0);
        }

        @Override // defpackage.li1
        public void writeLazy(byte[] value, int offset, int length) {
            if (spaceLeft() < length) {
                this.d += length;
                this.c.addFirst(dn.wrap(value, offset, length));
                nextBuffer();
            } else {
                int i = this.n - length;
                this.n = i;
                System.arraycopy(value, offset, this.i, i + 1, length);
            }
        }

        @Override // defpackage.szh
        public void writeMessage(int fieldNumber, Object value) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            dzc.getInstance().writeTo(value, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            m(10);
            v(totalBytesWritten2);
            writeTag(fieldNumber, 2);
        }

        @Override // defpackage.szh
        public void writeSInt32(int fieldNumber, int value) throws IOException {
            m(10);
            s(value);
            writeTag(fieldNumber, 0);
        }

        @Override // defpackage.szh
        public void writeSInt64(int fieldNumber, long value) throws IOException {
            m(15);
            t(value);
            writeTag(fieldNumber, 0);
        }

        @Override // defpackage.szh
        public void writeStartGroup(int fieldNumber) {
            writeTag(fieldNumber, 3);
        }

        @Override // defpackage.szh
        public void writeString(int fieldNumber, String value) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            u(value);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            m(10);
            v(totalBytesWritten2);
            writeTag(fieldNumber, 2);
        }

        @Override // defpackage.h01
        public void writeTag(int fieldNumber, int wireType) {
            v(kwh.a(fieldNumber, wireType));
        }

        @Override // defpackage.szh
        public void writeUInt32(int fieldNumber, int value) throws IOException {
            m(10);
            v(value);
            writeTag(fieldNumber, 0);
        }

        @Override // defpackage.szh
        public void writeUInt64(int fieldNumber, long value) throws IOException {
            m(15);
            w(value);
            writeTag(fieldNumber, 0);
        }

        private void nextBuffer(int capacity) {
            nextBuffer(h(capacity));
        }

        @Override // defpackage.li1
        public void write(byte[] value, int offset, int length) {
            if (spaceLeft() < length) {
                nextBuffer(length);
            }
            int i = this.n - length;
            this.n = i;
            System.arraycopy(value, offset, this.i, i + 1, length);
        }

        private void nextBuffer(dn allocatedBuffer) {
            if (allocatedBuffer.hasArray()) {
                b();
                this.c.addFirst(allocatedBuffer);
                this.h = allocatedBuffer;
                this.i = allocatedBuffer.array();
                int iArrayOffset = allocatedBuffer.arrayOffset();
                this.k = allocatedBuffer.limit() + iArrayOffset;
                int iPosition = iArrayOffset + allocatedBuffer.position();
                this.j = iPosition;
                this.l = iPosition - 1;
                int i = this.k - 1;
                this.m = i;
                this.n = i;
                return;
            }
            throw new RuntimeException("Allocator returned non-heap buffer");
        }

        @Override // defpackage.szh
        public void writeGroup(int fieldNumber, Object value, b7e schema) throws IOException {
            writeTag(fieldNumber, 4);
            schema.writeTo(value, this);
            writeTag(fieldNumber, 3);
        }

        @Override // defpackage.li1
        public void write(ByteBuffer value) {
            int iRemaining = value.remaining();
            if (spaceLeft() < iRemaining) {
                nextBuffer(iRemaining);
            }
            int i = this.n - iRemaining;
            this.n = i;
            value.get(this.i, i + 1, iRemaining);
        }

        @Override // defpackage.li1
        public void writeLazy(ByteBuffer value) {
            int iRemaining = value.remaining();
            if (spaceLeft() < iRemaining) {
                this.d += iRemaining;
                this.c.addFirst(dn.wrap(value));
                nextBuffer();
            }
            int i = this.n - iRemaining;
            this.n = i;
            value.get(this.i, i + 1, iRemaining);
        }

        @Override // defpackage.szh
        public void writeMessage(int fieldNumber, Object value, b7e schema) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            schema.writeTo(value, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            m(10);
            v(totalBytesWritten2);
            writeTag(fieldNumber, 2);
        }
    }

    public static final class d extends h01 {
        public ByteBuffer h;
        public long i;
        public long j;
        public long k;

        public d(ne1 alloc, int chunkSize) {
            super(alloc, chunkSize, null);
            nextBuffer();
        }

        private int bufferPos() {
            return (int) (this.k - this.i);
        }

        private int bytesWrittenToCurrentBuffer() {
            return (int) (this.j - this.k);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isSupported() {
            return u3h.K();
        }

        private void nextBuffer() {
            nextBuffer(e());
        }

        private int spaceLeft() {
            return bufferPos() + 1;
        }

        private void writeVarint32FiveBytes(int value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, (byte) (value >>> 28));
            long j2 = this.k;
            this.k = j2 - 1;
            u3h.Q(j2, (byte) (((value >>> 21) & 127) | 128));
            long j3 = this.k;
            this.k = j3 - 1;
            u3h.Q(j3, (byte) (((value >>> 14) & 127) | 128));
            long j4 = this.k;
            this.k = j4 - 1;
            u3h.Q(j4, (byte) (((value >>> 7) & 127) | 128));
            long j5 = this.k;
            this.k = j5 - 1;
            u3h.Q(j5, (byte) ((value & 127) | 128));
        }

        private void writeVarint32FourBytes(int value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, (byte) (value >>> 21));
            long j2 = this.k;
            this.k = j2 - 1;
            u3h.Q(j2, (byte) (((value >>> 14) & 127) | 128));
            long j3 = this.k;
            this.k = j3 - 1;
            u3h.Q(j3, (byte) (((value >>> 7) & 127) | 128));
            long j4 = this.k;
            this.k = j4 - 1;
            u3h.Q(j4, (byte) ((value & 127) | 128));
        }

        private void writeVarint32OneByte(int value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, (byte) value);
        }

        private void writeVarint32ThreeBytes(int value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, (byte) (value >>> 14));
            long j2 = this.k;
            this.k = j2 - 1;
            u3h.Q(j2, (byte) (((value >>> 7) & 127) | 128));
            long j3 = this.k;
            this.k = j3 - 1;
            u3h.Q(j3, (byte) ((value & 127) | 128));
        }

        private void writeVarint32TwoBytes(int value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, (byte) (value >>> 7));
            long j2 = this.k;
            this.k = j2 - 1;
            u3h.Q(j2, (byte) ((value & 127) | 128));
        }

        private void writeVarint64EightBytes(long value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, (byte) (value >>> 49));
            long j2 = this.k;
            this.k = j2 - 1;
            u3h.Q(j2, (byte) (((value >>> 42) & 127) | 128));
            long j3 = this.k;
            this.k = j3 - 1;
            u3h.Q(j3, (byte) (((value >>> 35) & 127) | 128));
            long j4 = this.k;
            this.k = j4 - 1;
            u3h.Q(j4, (byte) (((value >>> 28) & 127) | 128));
            long j5 = this.k;
            this.k = j5 - 1;
            u3h.Q(j5, (byte) (((value >>> 21) & 127) | 128));
            long j6 = this.k;
            this.k = j6 - 1;
            u3h.Q(j6, (byte) (((value >>> 14) & 127) | 128));
            long j7 = this.k;
            this.k = j7 - 1;
            u3h.Q(j7, (byte) (((value >>> 7) & 127) | 128));
            long j8 = this.k;
            this.k = j8 - 1;
            u3h.Q(j8, (byte) ((value & 127) | 128));
        }

        private void writeVarint64FiveBytes(long value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, (byte) (value >>> 28));
            long j2 = this.k;
            this.k = j2 - 1;
            u3h.Q(j2, (byte) (((value >>> 21) & 127) | 128));
            long j3 = this.k;
            this.k = j3 - 1;
            u3h.Q(j3, (byte) (((value >>> 14) & 127) | 128));
            long j4 = this.k;
            this.k = j4 - 1;
            u3h.Q(j4, (byte) (((value >>> 7) & 127) | 128));
            long j5 = this.k;
            this.k = j5 - 1;
            u3h.Q(j5, (byte) ((value & 127) | 128));
        }

        private void writeVarint64FourBytes(long value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, (byte) (value >>> 21));
            long j2 = this.k;
            this.k = j2 - 1;
            u3h.Q(j2, (byte) (((value >>> 14) & 127) | 128));
            long j3 = this.k;
            this.k = j3 - 1;
            u3h.Q(j3, (byte) (((value >>> 7) & 127) | 128));
            long j4 = this.k;
            this.k = j4 - 1;
            u3h.Q(j4, (byte) ((value & 127) | 128));
        }

        private void writeVarint64NineBytes(long value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, (byte) (value >>> 56));
            long j2 = this.k;
            this.k = j2 - 1;
            u3h.Q(j2, (byte) (((value >>> 49) & 127) | 128));
            long j3 = this.k;
            this.k = j3 - 1;
            u3h.Q(j3, (byte) (((value >>> 42) & 127) | 128));
            long j4 = this.k;
            this.k = j4 - 1;
            u3h.Q(j4, (byte) (((value >>> 35) & 127) | 128));
            long j5 = this.k;
            this.k = j5 - 1;
            u3h.Q(j5, (byte) (((value >>> 28) & 127) | 128));
            long j6 = this.k;
            this.k = j6 - 1;
            u3h.Q(j6, (byte) (((value >>> 21) & 127) | 128));
            long j7 = this.k;
            this.k = j7 - 1;
            u3h.Q(j7, (byte) (((value >>> 14) & 127) | 128));
            long j8 = this.k;
            this.k = j8 - 1;
            u3h.Q(j8, (byte) (((value >>> 7) & 127) | 128));
            long j9 = this.k;
            this.k = j9 - 1;
            u3h.Q(j9, (byte) ((value & 127) | 128));
        }

        private void writeVarint64OneByte(long value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, (byte) value);
        }

        private void writeVarint64SevenBytes(long value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, (byte) (value >>> 42));
            long j2 = this.k;
            this.k = j2 - 1;
            u3h.Q(j2, (byte) (((value >>> 35) & 127) | 128));
            long j3 = this.k;
            this.k = j3 - 1;
            u3h.Q(j3, (byte) (((value >>> 28) & 127) | 128));
            long j4 = this.k;
            this.k = j4 - 1;
            u3h.Q(j4, (byte) (((value >>> 21) & 127) | 128));
            long j5 = this.k;
            this.k = j5 - 1;
            u3h.Q(j5, (byte) (((value >>> 14) & 127) | 128));
            long j6 = this.k;
            this.k = j6 - 1;
            u3h.Q(j6, (byte) (((value >>> 7) & 127) | 128));
            long j7 = this.k;
            this.k = j7 - 1;
            u3h.Q(j7, (byte) ((value & 127) | 128));
        }

        private void writeVarint64SixBytes(long value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, (byte) (value >>> 35));
            long j2 = this.k;
            this.k = j2 - 1;
            u3h.Q(j2, (byte) (((value >>> 28) & 127) | 128));
            long j3 = this.k;
            this.k = j3 - 1;
            u3h.Q(j3, (byte) (((value >>> 21) & 127) | 128));
            long j4 = this.k;
            this.k = j4 - 1;
            u3h.Q(j4, (byte) (((value >>> 14) & 127) | 128));
            long j5 = this.k;
            this.k = j5 - 1;
            u3h.Q(j5, (byte) (((value >>> 7) & 127) | 128));
            long j6 = this.k;
            this.k = j6 - 1;
            u3h.Q(j6, (byte) ((value & 127) | 128));
        }

        private void writeVarint64TenBytes(long value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, (byte) (value >>> 63));
            long j2 = this.k;
            this.k = j2 - 1;
            u3h.Q(j2, (byte) (((value >>> 56) & 127) | 128));
            long j3 = this.k;
            this.k = j3 - 1;
            u3h.Q(j3, (byte) (((value >>> 49) & 127) | 128));
            long j4 = this.k;
            this.k = j4 - 1;
            u3h.Q(j4, (byte) (((value >>> 42) & 127) | 128));
            long j5 = this.k;
            this.k = j5 - 1;
            u3h.Q(j5, (byte) (((value >>> 35) & 127) | 128));
            long j6 = this.k;
            this.k = j6 - 1;
            u3h.Q(j6, (byte) (((value >>> 28) & 127) | 128));
            long j7 = this.k;
            this.k = j7 - 1;
            u3h.Q(j7, (byte) (((value >>> 21) & 127) | 128));
            long j8 = this.k;
            this.k = j8 - 1;
            u3h.Q(j8, (byte) (((value >>> 14) & 127) | 128));
            long j9 = this.k;
            this.k = j9 - 1;
            u3h.Q(j9, (byte) (((value >>> 7) & 127) | 128));
            long j10 = this.k;
            this.k = j10 - 1;
            u3h.Q(j10, (byte) ((value & 127) | 128));
        }

        private void writeVarint64ThreeBytes(long value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, (byte) (((int) value) >>> 14));
            long j2 = this.k;
            this.k = j2 - 1;
            u3h.Q(j2, (byte) (((value >>> 7) & 127) | 128));
            long j3 = this.k;
            this.k = j3 - 1;
            u3h.Q(j3, (byte) ((value & 127) | 128));
        }

        private void writeVarint64TwoBytes(long value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, (byte) (value >>> 7));
            long j2 = this.k;
            this.k = j2 - 1;
            u3h.Q(j2, (byte) ((((int) value) & 127) | 128));
        }

        @Override // defpackage.h01
        public void b() {
            if (this.h != null) {
                this.d += bytesWrittenToCurrentBuffer();
                v58.e(this.h, bufferPos() + 1);
                this.h = null;
                this.k = 0L;
                this.j = 0L;
            }
        }

        @Override // defpackage.h01
        public int getTotalBytesWritten() {
            return this.d + bytesWrittenToCurrentBuffer();
        }

        @Override // defpackage.h01
        public void m(int size) {
            if (spaceLeft() < size) {
                nextBuffer(size);
            }
        }

        @Override // defpackage.h01
        public void n(boolean z) {
            write(z ? (byte) 1 : (byte) 0);
        }

        @Override // defpackage.h01
        public void o(int value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, (byte) ((value >> 24) & 255));
            long j2 = this.k;
            this.k = j2 - 1;
            u3h.Q(j2, (byte) ((value >> 16) & 255));
            long j3 = this.k;
            this.k = j3 - 1;
            u3h.Q(j3, (byte) ((value >> 8) & 255));
            long j4 = this.k;
            this.k = j4 - 1;
            u3h.Q(j4, (byte) (value & 255));
        }

        @Override // defpackage.h01
        public void p(long value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, (byte) (((int) (value >> 56)) & 255));
            long j2 = this.k;
            this.k = j2 - 1;
            u3h.Q(j2, (byte) (((int) (value >> 48)) & 255));
            long j3 = this.k;
            this.k = j3 - 1;
            u3h.Q(j3, (byte) (((int) (value >> 40)) & 255));
            long j4 = this.k;
            this.k = j4 - 1;
            u3h.Q(j4, (byte) (((int) (value >> 32)) & 255));
            long j5 = this.k;
            this.k = j5 - 1;
            u3h.Q(j5, (byte) (((int) (value >> 24)) & 255));
            long j6 = this.k;
            this.k = j6 - 1;
            u3h.Q(j6, (byte) (((int) (value >> 16)) & 255));
            long j7 = this.k;
            this.k = j7 - 1;
            u3h.Q(j7, (byte) (((int) (value >> 8)) & 255));
            long j8 = this.k;
            this.k = j8 - 1;
            u3h.Q(j8, (byte) (((int) value) & 255));
        }

        @Override // defpackage.h01
        public void q(int value) {
            if (value >= 0) {
                v(value);
            } else {
                w(value);
            }
        }

        @Override // defpackage.h01
        public void s(int value) {
            v(s42.encodeZigZag32(value));
        }

        @Override // defpackage.h01
        public void t(long value) {
            w(s42.encodeZigZag64(value));
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0044  */
        /* JADX WARN: Code duplicated, block: B:19:0x0048  */
        /* JADX WARN: Code duplicated, block: B:21:0x0050  */
        /* JADX WARN: Code duplicated, block: B:22:0x006b  */
        /* JADX WARN: Code duplicated, block: B:24:0x0070  */
        /* JADX WARN: Code duplicated, block: B:26:0x0075  */
        /* JADX WARN: Code duplicated, block: B:28:0x007e  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:31:0x00b2 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:32:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:34:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:37:0x0108  */
        /* JADX WARN: Code duplicated, block: B:43:0x0100 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:44:0x0100 A[SYNTHETIC] */
        @Override // defpackage.h01
        public void u(String in) {
            long j;
            char cCharAt;
            long j2;
            char cCharAt2;
            m(in.length());
            int length = in.length();
            while (true) {
                length--;
                if (length < 0 || (cCharAt2 = in.charAt(length)) >= 128) {
                    break;
                }
                long j3 = this.k;
                this.k = j3 - 1;
                u3h.Q(j3, (byte) cCharAt2);
            }
            if (length == -1) {
                return;
            }
            while (length >= 0) {
                char cCharAt3 = in.charAt(length);
                if (cCharAt3 < 128) {
                    long j4 = this.k;
                    if (j4 >= this.i) {
                        this.k = j4 - 1;
                        u3h.Q(j4, (byte) cCharAt3);
                    } else if (cCharAt3 < 2048) {
                        j2 = this.k;
                        if (j2 > this.i) {
                            this.k = j2 - 1;
                            u3h.Q(j2, (byte) ((cCharAt3 & '?') | 128));
                            long j5 = this.k;
                            this.k = j5 - 1;
                            u3h.Q(j5, (byte) ((cCharAt3 >>> 6) | 960));
                        } else if (cCharAt3 >= 55296 || 57343 < cCharAt3) {
                            j = this.k;
                            if (j > this.i + 1) {
                                this.k = j - 1;
                                u3h.Q(j, (byte) ((cCharAt3 & '?') | 128));
                                long j6 = this.k;
                                this.k = j6 - 1;
                                u3h.Q(j6, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                                long j7 = this.k;
                                this.k = j7 - 1;
                                u3h.Q(j7, (byte) ((cCharAt3 >>> '\f') | 480));
                            } else {
                                if (this.k > this.i + 2) {
                                    if (length != 0) {
                                        cCharAt = in.charAt(length - 1);
                                        if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                            length--;
                                            int codePoint = Character.toCodePoint(cCharAt, cCharAt3);
                                            long j8 = this.k;
                                            this.k = j8 - 1;
                                            u3h.Q(j8, (byte) ((codePoint & 63) | 128));
                                            long j9 = this.k;
                                            this.k = j9 - 1;
                                            u3h.Q(j9, (byte) (((codePoint >>> 6) & 63) | 128));
                                            long j10 = this.k;
                                            this.k = j10 - 1;
                                            u3h.Q(j10, (byte) (((codePoint >>> 12) & 63) | 128));
                                            long j11 = this.k;
                                            this.k = j11 - 1;
                                            u3h.Q(j11, (byte) ((codePoint >>> 18) | 240));
                                        }
                                    }
                                    throw new y7h.d(length - 1, length);
                                }
                                m(length);
                                length++;
                            }
                        } else {
                            if (this.k > this.i + 2) {
                                if (length != 0) {
                                    cCharAt = in.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint2 = Character.toCodePoint(cCharAt, cCharAt3);
                                        long j12 = this.k;
                                        this.k = j12 - 1;
                                        u3h.Q(j12, (byte) ((codePoint2 & 63) | 128));
                                        long j13 = this.k;
                                        this.k = j13 - 1;
                                        u3h.Q(j13, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        long j14 = this.k;
                                        this.k = j14 - 1;
                                        u3h.Q(j14, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j15 = this.k;
                                        this.k = j15 - 1;
                                        u3h.Q(j15, (byte) ((codePoint2 >>> 18) | 240));
                                    }
                                }
                                throw new y7h.d(length - 1, length);
                            }
                            m(length);
                            length++;
                        }
                    } else if (cCharAt3 >= 55296) {
                        j = this.k;
                        if (j > this.i + 1) {
                            this.k = j - 1;
                            u3h.Q(j, (byte) ((cCharAt3 & '?') | 128));
                            long j16 = this.k;
                            this.k = j16 - 1;
                            u3h.Q(j16, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            long j17 = this.k;
                            this.k = j17 - 1;
                            u3h.Q(j17, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.k > this.i + 2) {
                                if (length != 0) {
                                    cCharAt = in.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint3 = Character.toCodePoint(cCharAt, cCharAt3);
                                        long j18 = this.k;
                                        this.k = j18 - 1;
                                        u3h.Q(j18, (byte) ((codePoint3 & 63) | 128));
                                        long j19 = this.k;
                                        this.k = j19 - 1;
                                        u3h.Q(j19, (byte) (((codePoint3 >>> 6) & 63) | 128));
                                        long j110 = this.k;
                                        this.k = j110 - 1;
                                        u3h.Q(j110, (byte) (((codePoint3 >>> 12) & 63) | 128));
                                        long j111 = this.k;
                                        this.k = j111 - 1;
                                        u3h.Q(j111, (byte) ((codePoint3 >>> 18) | 240));
                                    }
                                }
                                throw new y7h.d(length - 1, length);
                            }
                            m(length);
                            length++;
                        }
                    } else {
                        j = this.k;
                        if (j > this.i + 1) {
                            this.k = j - 1;
                            u3h.Q(j, (byte) ((cCharAt3 & '?') | 128));
                            long j112 = this.k;
                            this.k = j112 - 1;
                            u3h.Q(j112, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            long j113 = this.k;
                            this.k = j113 - 1;
                            u3h.Q(j113, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.k > this.i + 2) {
                                if (length != 0) {
                                    cCharAt = in.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint4 = Character.toCodePoint(cCharAt, cCharAt3);
                                        long j114 = this.k;
                                        this.k = j114 - 1;
                                        u3h.Q(j114, (byte) ((codePoint4 & 63) | 128));
                                        long j115 = this.k;
                                        this.k = j115 - 1;
                                        u3h.Q(j115, (byte) (((codePoint4 >>> 6) & 63) | 128));
                                        long j116 = this.k;
                                        this.k = j116 - 1;
                                        u3h.Q(j116, (byte) (((codePoint4 >>> 12) & 63) | 128));
                                        long j117 = this.k;
                                        this.k = j117 - 1;
                                        u3h.Q(j117, (byte) ((codePoint4 >>> 18) | 240));
                                    }
                                }
                                throw new y7h.d(length - 1, length);
                            }
                            m(length);
                            length++;
                        }
                    }
                } else if (cCharAt3 < 2048) {
                    j2 = this.k;
                    if (j2 > this.i) {
                        this.k = j2 - 1;
                        u3h.Q(j2, (byte) ((cCharAt3 & '?') | 128));
                        long j20 = this.k;
                        this.k = j20 - 1;
                        u3h.Q(j20, (byte) ((cCharAt3 >>> 6) | 960));
                    } else if (cCharAt3 >= 55296) {
                        j = this.k;
                        if (j > this.i + 1) {
                            this.k = j - 1;
                            u3h.Q(j, (byte) ((cCharAt3 & '?') | 128));
                            long j118 = this.k;
                            this.k = j118 - 1;
                            u3h.Q(j118, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            long j119 = this.k;
                            this.k = j119 - 1;
                            u3h.Q(j119, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.k > this.i + 2) {
                                if (length != 0) {
                                    cCharAt = in.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint5 = Character.toCodePoint(cCharAt, cCharAt3);
                                        long j1110 = this.k;
                                        this.k = j1110 - 1;
                                        u3h.Q(j1110, (byte) ((codePoint5 & 63) | 128));
                                        long j1111 = this.k;
                                        this.k = j1111 - 1;
                                        u3h.Q(j1111, (byte) (((codePoint5 >>> 6) & 63) | 128));
                                        long j1112 = this.k;
                                        this.k = j1112 - 1;
                                        u3h.Q(j1112, (byte) (((codePoint5 >>> 12) & 63) | 128));
                                        long j1113 = this.k;
                                        this.k = j1113 - 1;
                                        u3h.Q(j1113, (byte) ((codePoint5 >>> 18) | 240));
                                    }
                                }
                                throw new y7h.d(length - 1, length);
                            }
                            m(length);
                            length++;
                        }
                    } else {
                        j = this.k;
                        if (j > this.i + 1) {
                            this.k = j - 1;
                            u3h.Q(j, (byte) ((cCharAt3 & '?') | 128));
                            long j1114 = this.k;
                            this.k = j1114 - 1;
                            u3h.Q(j1114, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            long j1115 = this.k;
                            this.k = j1115 - 1;
                            u3h.Q(j1115, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.k > this.i + 2) {
                                if (length != 0) {
                                    cCharAt = in.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint6 = Character.toCodePoint(cCharAt, cCharAt3);
                                        long j1116 = this.k;
                                        this.k = j1116 - 1;
                                        u3h.Q(j1116, (byte) ((codePoint6 & 63) | 128));
                                        long j1117 = this.k;
                                        this.k = j1117 - 1;
                                        u3h.Q(j1117, (byte) (((codePoint6 >>> 6) & 63) | 128));
                                        long j1118 = this.k;
                                        this.k = j1118 - 1;
                                        u3h.Q(j1118, (byte) (((codePoint6 >>> 12) & 63) | 128));
                                        long j1119 = this.k;
                                        this.k = j1119 - 1;
                                        u3h.Q(j1119, (byte) ((codePoint6 >>> 18) | 240));
                                    }
                                }
                                throw new y7h.d(length - 1, length);
                            }
                            m(length);
                            length++;
                        }
                    }
                } else if (cCharAt3 >= 55296) {
                    j = this.k;
                    if (j > this.i + 1) {
                        this.k = j - 1;
                        u3h.Q(j, (byte) ((cCharAt3 & '?') | 128));
                        long j11110 = this.k;
                        this.k = j11110 - 1;
                        u3h.Q(j11110, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                        long j11111 = this.k;
                        this.k = j11111 - 1;
                        u3h.Q(j11111, (byte) ((cCharAt3 >>> '\f') | 480));
                    } else {
                        if (this.k > this.i + 2) {
                            if (length != 0) {
                                cCharAt = in.charAt(length - 1);
                                if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                    length--;
                                    int codePoint7 = Character.toCodePoint(cCharAt, cCharAt3);
                                    long j11112 = this.k;
                                    this.k = j11112 - 1;
                                    u3h.Q(j11112, (byte) ((codePoint7 & 63) | 128));
                                    long j11113 = this.k;
                                    this.k = j11113 - 1;
                                    u3h.Q(j11113, (byte) (((codePoint7 >>> 6) & 63) | 128));
                                    long j11114 = this.k;
                                    this.k = j11114 - 1;
                                    u3h.Q(j11114, (byte) (((codePoint7 >>> 12) & 63) | 128));
                                    long j11115 = this.k;
                                    this.k = j11115 - 1;
                                    u3h.Q(j11115, (byte) ((codePoint7 >>> 18) | 240));
                                }
                            }
                            throw new y7h.d(length - 1, length);
                        }
                        m(length);
                        length++;
                    }
                } else {
                    j = this.k;
                    if (j > this.i + 1) {
                        this.k = j - 1;
                        u3h.Q(j, (byte) ((cCharAt3 & '?') | 128));
                        long j11116 = this.k;
                        this.k = j11116 - 1;
                        u3h.Q(j11116, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                        long j11117 = this.k;
                        this.k = j11117 - 1;
                        u3h.Q(j11117, (byte) ((cCharAt3 >>> '\f') | 480));
                    } else {
                        if (this.k > this.i + 2) {
                            if (length != 0) {
                                cCharAt = in.charAt(length - 1);
                                if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                    length--;
                                    int codePoint8 = Character.toCodePoint(cCharAt, cCharAt3);
                                    long j11118 = this.k;
                                    this.k = j11118 - 1;
                                    u3h.Q(j11118, (byte) ((codePoint8 & 63) | 128));
                                    long j11119 = this.k;
                                    this.k = j11119 - 1;
                                    u3h.Q(j11119, (byte) (((codePoint8 >>> 6) & 63) | 128));
                                    long j111110 = this.k;
                                    this.k = j111110 - 1;
                                    u3h.Q(j111110, (byte) (((codePoint8 >>> 12) & 63) | 128));
                                    long j111111 = this.k;
                                    this.k = j111111 - 1;
                                    u3h.Q(j111111, (byte) ((codePoint8 >>> 18) | 240));
                                }
                            }
                            throw new y7h.d(length - 1, length);
                        }
                        m(length);
                        length++;
                    }
                }
                length--;
            }
        }

        @Override // defpackage.h01
        public void v(int value) {
            if ((value & (-128)) == 0) {
                writeVarint32OneByte(value);
                return;
            }
            if ((value & (-16384)) == 0) {
                writeVarint32TwoBytes(value);
                return;
            }
            if (((-2097152) & value) == 0) {
                writeVarint32ThreeBytes(value);
            } else if (((-268435456) & value) == 0) {
                writeVarint32FourBytes(value);
            } else {
                writeVarint32FiveBytes(value);
            }
        }

        @Override // defpackage.h01
        public void w(long value) {
            switch (h01.computeUInt64SizeNoTag(value)) {
                case 1:
                    writeVarint64OneByte(value);
                    break;
                case 2:
                    writeVarint64TwoBytes(value);
                    break;
                case 3:
                    writeVarint64ThreeBytes(value);
                    break;
                case 4:
                    writeVarint64FourBytes(value);
                    break;
                case 5:
                    writeVarint64FiveBytes(value);
                    break;
                case 6:
                    writeVarint64SixBytes(value);
                    break;
                case 7:
                    writeVarint64SevenBytes(value);
                    break;
                case 8:
                    writeVarint64EightBytes(value);
                    break;
                case 9:
                    writeVarint64NineBytes(value);
                    break;
                case 10:
                    writeVarint64TenBytes(value);
                    break;
            }
        }

        @Override // defpackage.li1
        public void write(byte value) {
            long j = this.k;
            this.k = j - 1;
            u3h.Q(j, value);
        }

        @Override // defpackage.szh
        public void writeBool(int i, boolean z) {
            m(6);
            write(z ? (byte) 1 : (byte) 0);
            writeTag(i, 0);
        }

        @Override // defpackage.szh
        public void writeBytes(int fieldNumber, ui1 value) {
            try {
                value.r(this);
                m(10);
                v(value.size());
                writeTag(fieldNumber, 2);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // defpackage.szh
        @Deprecated
        public void writeEndGroup(int fieldNumber) {
            writeTag(fieldNumber, 4);
        }

        @Override // defpackage.szh
        public void writeFixed32(int fieldNumber, int value) {
            m(9);
            o(value);
            writeTag(fieldNumber, 5);
        }

        @Override // defpackage.szh
        public void writeFixed64(int fieldNumber, long value) {
            m(13);
            p(value);
            writeTag(fieldNumber, 1);
        }

        @Override // defpackage.szh
        public void writeGroup(int fieldNumber, Object value) throws IOException {
            writeTag(fieldNumber, 4);
            dzc.getInstance().writeTo(value, this);
            writeTag(fieldNumber, 3);
        }

        @Override // defpackage.szh
        public void writeInt32(int fieldNumber, int value) {
            m(15);
            q(value);
            writeTag(fieldNumber, 0);
        }

        @Override // defpackage.li1
        public void writeLazy(byte[] value, int offset, int length) {
            if (spaceLeft() < length) {
                this.d += length;
                this.c.addFirst(dn.wrap(value, offset, length));
                nextBuffer();
            } else {
                this.k -= (long) length;
                v58.e(this.h, bufferPos() + 1);
                this.h.put(value, offset, length);
            }
        }

        @Override // defpackage.szh
        public void writeMessage(int fieldNumber, Object value) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            dzc.getInstance().writeTo(value, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            m(10);
            v(totalBytesWritten2);
            writeTag(fieldNumber, 2);
        }

        @Override // defpackage.szh
        public void writeSInt32(int fieldNumber, int value) {
            m(10);
            s(value);
            writeTag(fieldNumber, 0);
        }

        @Override // defpackage.szh
        public void writeSInt64(int fieldNumber, long value) {
            m(15);
            t(value);
            writeTag(fieldNumber, 0);
        }

        @Override // defpackage.szh
        @Deprecated
        public void writeStartGroup(int fieldNumber) {
            writeTag(fieldNumber, 3);
        }

        @Override // defpackage.szh
        public void writeString(int fieldNumber, String value) {
            int totalBytesWritten = getTotalBytesWritten();
            u(value);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            m(10);
            v(totalBytesWritten2);
            writeTag(fieldNumber, 2);
        }

        @Override // defpackage.h01
        public void writeTag(int fieldNumber, int wireType) {
            v(kwh.a(fieldNumber, wireType));
        }

        @Override // defpackage.szh
        public void writeUInt32(int fieldNumber, int value) {
            m(10);
            v(value);
            writeTag(fieldNumber, 0);
        }

        @Override // defpackage.szh
        public void writeUInt64(int fieldNumber, long value) {
            m(15);
            w(value);
            writeTag(fieldNumber, 0);
        }

        private void nextBuffer(int capacity) {
            nextBuffer(f(capacity));
        }

        @Override // defpackage.li1
        public void write(byte[] value, int offset, int length) {
            if (spaceLeft() < length) {
                nextBuffer(length);
            }
            this.k -= (long) length;
            v58.e(this.h, bufferPos() + 1);
            this.h.put(value, offset, length);
        }

        private void nextBuffer(dn allocatedBuffer) {
            if (allocatedBuffer.hasNioBuffer()) {
                ByteBuffer byteBufferNioBuffer = allocatedBuffer.nioBuffer();
                if (byteBufferNioBuffer.isDirect()) {
                    b();
                    this.c.addFirst(allocatedBuffer);
                    this.h = byteBufferNioBuffer;
                    v58.c(byteBufferNioBuffer, byteBufferNioBuffer.capacity());
                    v58.e(this.h, 0);
                    long jK = u3h.k(this.h);
                    this.i = jK;
                    long jLimit = jK + ((long) (this.h.limit() - 1));
                    this.j = jLimit;
                    this.k = jLimit;
                    return;
                }
                throw new RuntimeException("Allocator returned non-direct buffer");
            }
            throw new RuntimeException("Allocated buffer does not have NIO buffer");
        }

        @Override // defpackage.szh
        public void writeGroup(int fieldNumber, Object value, b7e schema) throws IOException {
            writeTag(fieldNumber, 4);
            schema.writeTo(value, this);
            writeTag(fieldNumber, 3);
        }

        @Override // defpackage.li1
        public void write(ByteBuffer value) {
            int iRemaining = value.remaining();
            if (spaceLeft() < iRemaining) {
                nextBuffer(iRemaining);
            }
            this.k -= (long) iRemaining;
            v58.e(this.h, bufferPos() + 1);
            this.h.put(value);
        }

        @Override // defpackage.szh
        public void writeMessage(int fieldNumber, Object value, b7e schema) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            schema.writeTo(value, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            m(10);
            v(totalBytesWritten2);
            writeTag(fieldNumber, 2);
        }

        @Override // defpackage.li1
        public void writeLazy(ByteBuffer value) {
            int iRemaining = value.remaining();
            if (spaceLeft() < iRemaining) {
                this.d += iRemaining;
                this.c.addFirst(dn.wrap(value));
                nextBuffer();
            } else {
                this.k -= (long) iRemaining;
                v58.e(this.h, bufferPos() + 1);
                this.h.put(value);
            }
        }
    }

    public static final class e extends h01 {
        public dn h;
        public byte[] i;
        public long j;
        public long k;
        public long l;
        public long m;
        public long n;

        public e(ne1 alloc, int chunkSize) {
            super(alloc, chunkSize, null);
            nextBuffer();
        }

        private int arrayPos() {
            return (int) this.n;
        }

        public static boolean isSupported() {
            return u3h.J();
        }

        private void nextBuffer() {
            nextBuffer(g());
        }

        private void writeVarint32FiveBytes(int value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, (byte) (value >>> 28));
            byte[] bArr2 = this.i;
            long j2 = this.n;
            this.n = j2 - 1;
            u3h.S(bArr2, j2, (byte) (((value >>> 21) & 127) | 128));
            byte[] bArr3 = this.i;
            long j3 = this.n;
            this.n = j3 - 1;
            u3h.S(bArr3, j3, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr4 = this.i;
            long j4 = this.n;
            this.n = j4 - 1;
            u3h.S(bArr4, j4, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr5 = this.i;
            long j5 = this.n;
            this.n = j5 - 1;
            u3h.S(bArr5, j5, (byte) ((value & 127) | 128));
        }

        private void writeVarint32FourBytes(int value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, (byte) (value >>> 21));
            byte[] bArr2 = this.i;
            long j2 = this.n;
            this.n = j2 - 1;
            u3h.S(bArr2, j2, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr3 = this.i;
            long j3 = this.n;
            this.n = j3 - 1;
            u3h.S(bArr3, j3, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr4 = this.i;
            long j4 = this.n;
            this.n = j4 - 1;
            u3h.S(bArr4, j4, (byte) ((value & 127) | 128));
        }

        private void writeVarint32OneByte(int value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, (byte) value);
        }

        private void writeVarint32ThreeBytes(int value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, (byte) (value >>> 14));
            byte[] bArr2 = this.i;
            long j2 = this.n;
            this.n = j2 - 1;
            u3h.S(bArr2, j2, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr3 = this.i;
            long j3 = this.n;
            this.n = j3 - 1;
            u3h.S(bArr3, j3, (byte) ((value & 127) | 128));
        }

        private void writeVarint32TwoBytes(int value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, (byte) (value >>> 7));
            byte[] bArr2 = this.i;
            long j2 = this.n;
            this.n = j2 - 1;
            u3h.S(bArr2, j2, (byte) ((value & 127) | 128));
        }

        private void writeVarint64EightBytes(long value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, (byte) (value >>> 49));
            byte[] bArr2 = this.i;
            long j2 = this.n;
            this.n = j2 - 1;
            u3h.S(bArr2, j2, (byte) (((value >>> 42) & 127) | 128));
            byte[] bArr3 = this.i;
            long j3 = this.n;
            this.n = j3 - 1;
            u3h.S(bArr3, j3, (byte) (((value >>> 35) & 127) | 128));
            byte[] bArr4 = this.i;
            long j4 = this.n;
            this.n = j4 - 1;
            u3h.S(bArr4, j4, (byte) (((value >>> 28) & 127) | 128));
            byte[] bArr5 = this.i;
            long j5 = this.n;
            this.n = j5 - 1;
            u3h.S(bArr5, j5, (byte) (((value >>> 21) & 127) | 128));
            byte[] bArr6 = this.i;
            long j6 = this.n;
            this.n = j6 - 1;
            u3h.S(bArr6, j6, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr7 = this.i;
            long j7 = this.n;
            this.n = j7 - 1;
            u3h.S(bArr7, j7, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr8 = this.i;
            long j8 = this.n;
            this.n = j8 - 1;
            u3h.S(bArr8, j8, (byte) ((value & 127) | 128));
        }

        private void writeVarint64FiveBytes(long value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, (byte) (value >>> 28));
            byte[] bArr2 = this.i;
            long j2 = this.n;
            this.n = j2 - 1;
            u3h.S(bArr2, j2, (byte) (((value >>> 21) & 127) | 128));
            byte[] bArr3 = this.i;
            long j3 = this.n;
            this.n = j3 - 1;
            u3h.S(bArr3, j3, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr4 = this.i;
            long j4 = this.n;
            this.n = j4 - 1;
            u3h.S(bArr4, j4, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr5 = this.i;
            long j5 = this.n;
            this.n = j5 - 1;
            u3h.S(bArr5, j5, (byte) ((value & 127) | 128));
        }

        private void writeVarint64FourBytes(long value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, (byte) (value >>> 21));
            byte[] bArr2 = this.i;
            long j2 = this.n;
            this.n = j2 - 1;
            u3h.S(bArr2, j2, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr3 = this.i;
            long j3 = this.n;
            this.n = j3 - 1;
            u3h.S(bArr3, j3, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr4 = this.i;
            long j4 = this.n;
            this.n = j4 - 1;
            u3h.S(bArr4, j4, (byte) ((value & 127) | 128));
        }

        private void writeVarint64NineBytes(long value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, (byte) (value >>> 56));
            byte[] bArr2 = this.i;
            long j2 = this.n;
            this.n = j2 - 1;
            u3h.S(bArr2, j2, (byte) (((value >>> 49) & 127) | 128));
            byte[] bArr3 = this.i;
            long j3 = this.n;
            this.n = j3 - 1;
            u3h.S(bArr3, j3, (byte) (((value >>> 42) & 127) | 128));
            byte[] bArr4 = this.i;
            long j4 = this.n;
            this.n = j4 - 1;
            u3h.S(bArr4, j4, (byte) (((value >>> 35) & 127) | 128));
            byte[] bArr5 = this.i;
            long j5 = this.n;
            this.n = j5 - 1;
            u3h.S(bArr5, j5, (byte) (((value >>> 28) & 127) | 128));
            byte[] bArr6 = this.i;
            long j6 = this.n;
            this.n = j6 - 1;
            u3h.S(bArr6, j6, (byte) (((value >>> 21) & 127) | 128));
            byte[] bArr7 = this.i;
            long j7 = this.n;
            this.n = j7 - 1;
            u3h.S(bArr7, j7, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr8 = this.i;
            long j8 = this.n;
            this.n = j8 - 1;
            u3h.S(bArr8, j8, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr9 = this.i;
            long j9 = this.n;
            this.n = j9 - 1;
            u3h.S(bArr9, j9, (byte) ((value & 127) | 128));
        }

        private void writeVarint64OneByte(long value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, (byte) value);
        }

        private void writeVarint64SevenBytes(long value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, (byte) (value >>> 42));
            byte[] bArr2 = this.i;
            long j2 = this.n;
            this.n = j2 - 1;
            u3h.S(bArr2, j2, (byte) (((value >>> 35) & 127) | 128));
            byte[] bArr3 = this.i;
            long j3 = this.n;
            this.n = j3 - 1;
            u3h.S(bArr3, j3, (byte) (((value >>> 28) & 127) | 128));
            byte[] bArr4 = this.i;
            long j4 = this.n;
            this.n = j4 - 1;
            u3h.S(bArr4, j4, (byte) (((value >>> 21) & 127) | 128));
            byte[] bArr5 = this.i;
            long j5 = this.n;
            this.n = j5 - 1;
            u3h.S(bArr5, j5, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr6 = this.i;
            long j6 = this.n;
            this.n = j6 - 1;
            u3h.S(bArr6, j6, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr7 = this.i;
            long j7 = this.n;
            this.n = j7 - 1;
            u3h.S(bArr7, j7, (byte) ((value & 127) | 128));
        }

        private void writeVarint64SixBytes(long value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, (byte) (value >>> 35));
            byte[] bArr2 = this.i;
            long j2 = this.n;
            this.n = j2 - 1;
            u3h.S(bArr2, j2, (byte) (((value >>> 28) & 127) | 128));
            byte[] bArr3 = this.i;
            long j3 = this.n;
            this.n = j3 - 1;
            u3h.S(bArr3, j3, (byte) (((value >>> 21) & 127) | 128));
            byte[] bArr4 = this.i;
            long j4 = this.n;
            this.n = j4 - 1;
            u3h.S(bArr4, j4, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr5 = this.i;
            long j5 = this.n;
            this.n = j5 - 1;
            u3h.S(bArr5, j5, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr6 = this.i;
            long j6 = this.n;
            this.n = j6 - 1;
            u3h.S(bArr6, j6, (byte) ((value & 127) | 128));
        }

        private void writeVarint64TenBytes(long value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, (byte) (value >>> 63));
            byte[] bArr2 = this.i;
            long j2 = this.n;
            this.n = j2 - 1;
            u3h.S(bArr2, j2, (byte) (((value >>> 56) & 127) | 128));
            byte[] bArr3 = this.i;
            long j3 = this.n;
            this.n = j3 - 1;
            u3h.S(bArr3, j3, (byte) (((value >>> 49) & 127) | 128));
            byte[] bArr4 = this.i;
            long j4 = this.n;
            this.n = j4 - 1;
            u3h.S(bArr4, j4, (byte) (((value >>> 42) & 127) | 128));
            byte[] bArr5 = this.i;
            long j5 = this.n;
            this.n = j5 - 1;
            u3h.S(bArr5, j5, (byte) (((value >>> 35) & 127) | 128));
            byte[] bArr6 = this.i;
            long j6 = this.n;
            this.n = j6 - 1;
            u3h.S(bArr6, j6, (byte) (((value >>> 28) & 127) | 128));
            byte[] bArr7 = this.i;
            long j7 = this.n;
            this.n = j7 - 1;
            u3h.S(bArr7, j7, (byte) (((value >>> 21) & 127) | 128));
            byte[] bArr8 = this.i;
            long j8 = this.n;
            this.n = j8 - 1;
            u3h.S(bArr8, j8, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr9 = this.i;
            long j9 = this.n;
            this.n = j9 - 1;
            u3h.S(bArr9, j9, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr10 = this.i;
            long j10 = this.n;
            this.n = j10 - 1;
            u3h.S(bArr10, j10, (byte) ((value & 127) | 128));
        }

        private void writeVarint64ThreeBytes(long value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, (byte) (((int) value) >>> 14));
            byte[] bArr2 = this.i;
            long j2 = this.n;
            this.n = j2 - 1;
            u3h.S(bArr2, j2, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr3 = this.i;
            long j3 = this.n;
            this.n = j3 - 1;
            u3h.S(bArr3, j3, (byte) ((value & 127) | 128));
        }

        private void writeVarint64TwoBytes(long value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, (byte) (value >>> 7));
            byte[] bArr2 = this.i;
            long j2 = this.n;
            this.n = j2 - 1;
            u3h.S(bArr2, j2, (byte) ((((int) value) & 127) | 128));
        }

        @Override // defpackage.h01
        public void b() {
            if (this.h != null) {
                this.d += bytesWrittenToCurrentBuffer();
                this.h.position((arrayPos() - this.h.arrayOffset()) + 1);
                this.h = null;
                this.n = 0L;
                this.m = 0L;
            }
        }

        public int bytesWrittenToCurrentBuffer() {
            return (int) (this.m - this.n);
        }

        @Override // defpackage.h01
        public int getTotalBytesWritten() {
            return this.d + bytesWrittenToCurrentBuffer();
        }

        @Override // defpackage.h01
        public void m(int size) {
            if (spaceLeft() < size) {
                nextBuffer(size);
            }
        }

        @Override // defpackage.h01
        public void n(boolean z) {
            write(z ? (byte) 1 : (byte) 0);
        }

        @Override // defpackage.h01
        public void o(int value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, (byte) ((value >> 24) & 255));
            byte[] bArr2 = this.i;
            long j2 = this.n;
            this.n = j2 - 1;
            u3h.S(bArr2, j2, (byte) ((value >> 16) & 255));
            byte[] bArr3 = this.i;
            long j3 = this.n;
            this.n = j3 - 1;
            u3h.S(bArr3, j3, (byte) ((value >> 8) & 255));
            byte[] bArr4 = this.i;
            long j4 = this.n;
            this.n = j4 - 1;
            u3h.S(bArr4, j4, (byte) (value & 255));
        }

        @Override // defpackage.h01
        public void p(long value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, (byte) (((int) (value >> 56)) & 255));
            byte[] bArr2 = this.i;
            long j2 = this.n;
            this.n = j2 - 1;
            u3h.S(bArr2, j2, (byte) (((int) (value >> 48)) & 255));
            byte[] bArr3 = this.i;
            long j3 = this.n;
            this.n = j3 - 1;
            u3h.S(bArr3, j3, (byte) (((int) (value >> 40)) & 255));
            byte[] bArr4 = this.i;
            long j4 = this.n;
            this.n = j4 - 1;
            u3h.S(bArr4, j4, (byte) (((int) (value >> 32)) & 255));
            byte[] bArr5 = this.i;
            long j5 = this.n;
            this.n = j5 - 1;
            u3h.S(bArr5, j5, (byte) (((int) (value >> 24)) & 255));
            byte[] bArr6 = this.i;
            long j6 = this.n;
            this.n = j6 - 1;
            u3h.S(bArr6, j6, (byte) (((int) (value >> 16)) & 255));
            byte[] bArr7 = this.i;
            long j7 = this.n;
            this.n = j7 - 1;
            u3h.S(bArr7, j7, (byte) (((int) (value >> 8)) & 255));
            byte[] bArr8 = this.i;
            long j8 = this.n;
            this.n = j8 - 1;
            u3h.S(bArr8, j8, (byte) (((int) value) & 255));
        }

        @Override // defpackage.h01
        public void q(int value) {
            if (value >= 0) {
                v(value);
            } else {
                w(value);
            }
        }

        @Override // defpackage.h01
        public void s(int value) {
            v(s42.encodeZigZag32(value));
        }

        public int spaceLeft() {
            return (int) (this.n - this.l);
        }

        @Override // defpackage.h01
        public void t(long value) {
            w(s42.encodeZigZag64(value));
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0048  */
        /* JADX WARN: Code duplicated, block: B:19:0x004c  */
        /* JADX WARN: Code duplicated, block: B:21:0x0054  */
        /* JADX WARN: Code duplicated, block: B:22:0x0073  */
        /* JADX WARN: Code duplicated, block: B:24:0x0078  */
        /* JADX WARN: Code duplicated, block: B:26:0x007d  */
        /* JADX WARN: Code duplicated, block: B:28:0x0086  */
        /* JADX WARN: Code duplicated, block: B:29:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:31:0x00c0 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:32:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:34:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:37:0x011e  */
        /* JADX WARN: Code duplicated, block: B:43:0x0116 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:44:0x0116 A[SYNTHETIC] */
        @Override // defpackage.h01
        public void u(String in) {
            long j;
            char cCharAt;
            long j2;
            char cCharAt2;
            m(in.length());
            int length = in.length();
            while (true) {
                length--;
                if (length < 0 || (cCharAt2 = in.charAt(length)) >= 128) {
                    break;
                }
                byte[] bArr = this.i;
                long j3 = this.n;
                this.n = j3 - 1;
                u3h.S(bArr, j3, (byte) cCharAt2);
            }
            if (length == -1) {
                return;
            }
            while (length >= 0) {
                char cCharAt3 = in.charAt(length);
                if (cCharAt3 < 128) {
                    long j4 = this.n;
                    if (j4 > this.l) {
                        byte[] bArr2 = this.i;
                        this.n = j4 - 1;
                        u3h.S(bArr2, j4, (byte) cCharAt3);
                    } else if (cCharAt3 < 2048) {
                        j2 = this.n;
                        if (j2 > this.j) {
                            byte[] bArr3 = this.i;
                            this.n = j2 - 1;
                            u3h.S(bArr3, j2, (byte) ((cCharAt3 & '?') | 128));
                            byte[] bArr4 = this.i;
                            long j5 = this.n;
                            this.n = j5 - 1;
                            u3h.S(bArr4, j5, (byte) ((cCharAt3 >>> 6) | 960));
                        } else if (cCharAt3 >= 55296 || 57343 < cCharAt3) {
                            j = this.n;
                            if (j > this.j + 1) {
                                byte[] bArr5 = this.i;
                                this.n = j - 1;
                                u3h.S(bArr5, j, (byte) ((cCharAt3 & '?') | 128));
                                byte[] bArr6 = this.i;
                                long j6 = this.n;
                                this.n = j6 - 1;
                                u3h.S(bArr6, j6, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                                byte[] bArr7 = this.i;
                                long j7 = this.n;
                                this.n = j7 - 1;
                                u3h.S(bArr7, j7, (byte) ((cCharAt3 >>> '\f') | 480));
                            } else {
                                if (this.n > this.j + 2) {
                                    if (length != 0) {
                                        cCharAt = in.charAt(length - 1);
                                        if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                            length--;
                                            int codePoint = Character.toCodePoint(cCharAt, cCharAt3);
                                            byte[] bArr8 = this.i;
                                            long j8 = this.n;
                                            this.n = j8 - 1;
                                            u3h.S(bArr8, j8, (byte) ((codePoint & 63) | 128));
                                            byte[] bArr9 = this.i;
                                            long j9 = this.n;
                                            this.n = j9 - 1;
                                            u3h.S(bArr9, j9, (byte) (((codePoint >>> 6) & 63) | 128));
                                            byte[] bArr10 = this.i;
                                            long j10 = this.n;
                                            this.n = j10 - 1;
                                            u3h.S(bArr10, j10, (byte) (((codePoint >>> 12) & 63) | 128));
                                            byte[] bArr11 = this.i;
                                            long j11 = this.n;
                                            this.n = j11 - 1;
                                            u3h.S(bArr11, j11, (byte) ((codePoint >>> 18) | 240));
                                        }
                                    }
                                    throw new y7h.d(length - 1, length);
                                }
                                m(length);
                                length++;
                            }
                        } else {
                            if (this.n > this.j + 2) {
                                if (length != 0) {
                                    cCharAt = in.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint2 = Character.toCodePoint(cCharAt, cCharAt3);
                                        byte[] bArr12 = this.i;
                                        long j12 = this.n;
                                        this.n = j12 - 1;
                                        u3h.S(bArr12, j12, (byte) ((codePoint2 & 63) | 128));
                                        byte[] bArr13 = this.i;
                                        long j13 = this.n;
                                        this.n = j13 - 1;
                                        u3h.S(bArr13, j13, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        byte[] bArr14 = this.i;
                                        long j14 = this.n;
                                        this.n = j14 - 1;
                                        u3h.S(bArr14, j14, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        byte[] bArr15 = this.i;
                                        long j15 = this.n;
                                        this.n = j15 - 1;
                                        u3h.S(bArr15, j15, (byte) ((codePoint2 >>> 18) | 240));
                                    }
                                }
                                throw new y7h.d(length - 1, length);
                            }
                            m(length);
                            length++;
                        }
                    } else if (cCharAt3 >= 55296) {
                        j = this.n;
                        if (j > this.j + 1) {
                            byte[] bArr16 = this.i;
                            this.n = j - 1;
                            u3h.S(bArr16, j, (byte) ((cCharAt3 & '?') | 128));
                            byte[] bArr17 = this.i;
                            long j16 = this.n;
                            this.n = j16 - 1;
                            u3h.S(bArr17, j16, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            byte[] bArr18 = this.i;
                            long j17 = this.n;
                            this.n = j17 - 1;
                            u3h.S(bArr18, j17, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.n > this.j + 2) {
                                if (length != 0) {
                                    cCharAt = in.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint3 = Character.toCodePoint(cCharAt, cCharAt3);
                                        byte[] bArr19 = this.i;
                                        long j18 = this.n;
                                        this.n = j18 - 1;
                                        u3h.S(bArr19, j18, (byte) ((codePoint3 & 63) | 128));
                                        byte[] bArr110 = this.i;
                                        long j19 = this.n;
                                        this.n = j19 - 1;
                                        u3h.S(bArr110, j19, (byte) (((codePoint3 >>> 6) & 63) | 128));
                                        byte[] bArr111 = this.i;
                                        long j110 = this.n;
                                        this.n = j110 - 1;
                                        u3h.S(bArr111, j110, (byte) (((codePoint3 >>> 12) & 63) | 128));
                                        byte[] bArr112 = this.i;
                                        long j111 = this.n;
                                        this.n = j111 - 1;
                                        u3h.S(bArr112, j111, (byte) ((codePoint3 >>> 18) | 240));
                                    }
                                }
                                throw new y7h.d(length - 1, length);
                            }
                            m(length);
                            length++;
                        }
                    } else {
                        j = this.n;
                        if (j > this.j + 1) {
                            byte[] bArr113 = this.i;
                            this.n = j - 1;
                            u3h.S(bArr113, j, (byte) ((cCharAt3 & '?') | 128));
                            byte[] bArr114 = this.i;
                            long j112 = this.n;
                            this.n = j112 - 1;
                            u3h.S(bArr114, j112, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            byte[] bArr115 = this.i;
                            long j113 = this.n;
                            this.n = j113 - 1;
                            u3h.S(bArr115, j113, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.n > this.j + 2) {
                                if (length != 0) {
                                    cCharAt = in.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint4 = Character.toCodePoint(cCharAt, cCharAt3);
                                        byte[] bArr116 = this.i;
                                        long j114 = this.n;
                                        this.n = j114 - 1;
                                        u3h.S(bArr116, j114, (byte) ((codePoint4 & 63) | 128));
                                        byte[] bArr117 = this.i;
                                        long j115 = this.n;
                                        this.n = j115 - 1;
                                        u3h.S(bArr117, j115, (byte) (((codePoint4 >>> 6) & 63) | 128));
                                        byte[] bArr118 = this.i;
                                        long j116 = this.n;
                                        this.n = j116 - 1;
                                        u3h.S(bArr118, j116, (byte) (((codePoint4 >>> 12) & 63) | 128));
                                        byte[] bArr119 = this.i;
                                        long j117 = this.n;
                                        this.n = j117 - 1;
                                        u3h.S(bArr119, j117, (byte) ((codePoint4 >>> 18) | 240));
                                    }
                                }
                                throw new y7h.d(length - 1, length);
                            }
                            m(length);
                            length++;
                        }
                    }
                } else if (cCharAt3 < 2048) {
                    j2 = this.n;
                    if (j2 > this.j) {
                        byte[] bArr20 = this.i;
                        this.n = j2 - 1;
                        u3h.S(bArr20, j2, (byte) ((cCharAt3 & '?') | 128));
                        byte[] bArr21 = this.i;
                        long j20 = this.n;
                        this.n = j20 - 1;
                        u3h.S(bArr21, j20, (byte) ((cCharAt3 >>> 6) | 960));
                    } else if (cCharAt3 >= 55296) {
                        j = this.n;
                        if (j > this.j + 1) {
                            byte[] bArr1110 = this.i;
                            this.n = j - 1;
                            u3h.S(bArr1110, j, (byte) ((cCharAt3 & '?') | 128));
                            byte[] bArr1111 = this.i;
                            long j118 = this.n;
                            this.n = j118 - 1;
                            u3h.S(bArr1111, j118, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            byte[] bArr1112 = this.i;
                            long j119 = this.n;
                            this.n = j119 - 1;
                            u3h.S(bArr1112, j119, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.n > this.j + 2) {
                                if (length != 0) {
                                    cCharAt = in.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint5 = Character.toCodePoint(cCharAt, cCharAt3);
                                        byte[] bArr1113 = this.i;
                                        long j1110 = this.n;
                                        this.n = j1110 - 1;
                                        u3h.S(bArr1113, j1110, (byte) ((codePoint5 & 63) | 128));
                                        byte[] bArr1114 = this.i;
                                        long j1111 = this.n;
                                        this.n = j1111 - 1;
                                        u3h.S(bArr1114, j1111, (byte) (((codePoint5 >>> 6) & 63) | 128));
                                        byte[] bArr1115 = this.i;
                                        long j1112 = this.n;
                                        this.n = j1112 - 1;
                                        u3h.S(bArr1115, j1112, (byte) (((codePoint5 >>> 12) & 63) | 128));
                                        byte[] bArr1116 = this.i;
                                        long j1113 = this.n;
                                        this.n = j1113 - 1;
                                        u3h.S(bArr1116, j1113, (byte) ((codePoint5 >>> 18) | 240));
                                    }
                                }
                                throw new y7h.d(length - 1, length);
                            }
                            m(length);
                            length++;
                        }
                    } else {
                        j = this.n;
                        if (j > this.j + 1) {
                            byte[] bArr1117 = this.i;
                            this.n = j - 1;
                            u3h.S(bArr1117, j, (byte) ((cCharAt3 & '?') | 128));
                            byte[] bArr1118 = this.i;
                            long j1114 = this.n;
                            this.n = j1114 - 1;
                            u3h.S(bArr1118, j1114, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            byte[] bArr1119 = this.i;
                            long j1115 = this.n;
                            this.n = j1115 - 1;
                            u3h.S(bArr1119, j1115, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.n > this.j + 2) {
                                if (length != 0) {
                                    cCharAt = in.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint6 = Character.toCodePoint(cCharAt, cCharAt3);
                                        byte[] bArr11110 = this.i;
                                        long j1116 = this.n;
                                        this.n = j1116 - 1;
                                        u3h.S(bArr11110, j1116, (byte) ((codePoint6 & 63) | 128));
                                        byte[] bArr11111 = this.i;
                                        long j1117 = this.n;
                                        this.n = j1117 - 1;
                                        u3h.S(bArr11111, j1117, (byte) (((codePoint6 >>> 6) & 63) | 128));
                                        byte[] bArr11112 = this.i;
                                        long j1118 = this.n;
                                        this.n = j1118 - 1;
                                        u3h.S(bArr11112, j1118, (byte) (((codePoint6 >>> 12) & 63) | 128));
                                        byte[] bArr11113 = this.i;
                                        long j1119 = this.n;
                                        this.n = j1119 - 1;
                                        u3h.S(bArr11113, j1119, (byte) ((codePoint6 >>> 18) | 240));
                                    }
                                }
                                throw new y7h.d(length - 1, length);
                            }
                            m(length);
                            length++;
                        }
                    }
                } else if (cCharAt3 >= 55296) {
                    j = this.n;
                    if (j > this.j + 1) {
                        byte[] bArr11114 = this.i;
                        this.n = j - 1;
                        u3h.S(bArr11114, j, (byte) ((cCharAt3 & '?') | 128));
                        byte[] bArr11115 = this.i;
                        long j11110 = this.n;
                        this.n = j11110 - 1;
                        u3h.S(bArr11115, j11110, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                        byte[] bArr11116 = this.i;
                        long j11111 = this.n;
                        this.n = j11111 - 1;
                        u3h.S(bArr11116, j11111, (byte) ((cCharAt3 >>> '\f') | 480));
                    } else {
                        if (this.n > this.j + 2) {
                            if (length != 0) {
                                cCharAt = in.charAt(length - 1);
                                if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                    length--;
                                    int codePoint7 = Character.toCodePoint(cCharAt, cCharAt3);
                                    byte[] bArr11117 = this.i;
                                    long j11112 = this.n;
                                    this.n = j11112 - 1;
                                    u3h.S(bArr11117, j11112, (byte) ((codePoint7 & 63) | 128));
                                    byte[] bArr11118 = this.i;
                                    long j11113 = this.n;
                                    this.n = j11113 - 1;
                                    u3h.S(bArr11118, j11113, (byte) (((codePoint7 >>> 6) & 63) | 128));
                                    byte[] bArr11119 = this.i;
                                    long j11114 = this.n;
                                    this.n = j11114 - 1;
                                    u3h.S(bArr11119, j11114, (byte) (((codePoint7 >>> 12) & 63) | 128));
                                    byte[] bArr111110 = this.i;
                                    long j11115 = this.n;
                                    this.n = j11115 - 1;
                                    u3h.S(bArr111110, j11115, (byte) ((codePoint7 >>> 18) | 240));
                                }
                            }
                            throw new y7h.d(length - 1, length);
                        }
                        m(length);
                        length++;
                    }
                } else {
                    j = this.n;
                    if (j > this.j + 1) {
                        byte[] bArr111111 = this.i;
                        this.n = j - 1;
                        u3h.S(bArr111111, j, (byte) ((cCharAt3 & '?') | 128));
                        byte[] bArr111112 = this.i;
                        long j11116 = this.n;
                        this.n = j11116 - 1;
                        u3h.S(bArr111112, j11116, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                        byte[] bArr111113 = this.i;
                        long j11117 = this.n;
                        this.n = j11117 - 1;
                        u3h.S(bArr111113, j11117, (byte) ((cCharAt3 >>> '\f') | 480));
                    } else {
                        if (this.n > this.j + 2) {
                            if (length != 0) {
                                cCharAt = in.charAt(length - 1);
                                if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                    length--;
                                    int codePoint8 = Character.toCodePoint(cCharAt, cCharAt3);
                                    byte[] bArr111114 = this.i;
                                    long j11118 = this.n;
                                    this.n = j11118 - 1;
                                    u3h.S(bArr111114, j11118, (byte) ((codePoint8 & 63) | 128));
                                    byte[] bArr111115 = this.i;
                                    long j11119 = this.n;
                                    this.n = j11119 - 1;
                                    u3h.S(bArr111115, j11119, (byte) (((codePoint8 >>> 6) & 63) | 128));
                                    byte[] bArr111116 = this.i;
                                    long j111110 = this.n;
                                    this.n = j111110 - 1;
                                    u3h.S(bArr111116, j111110, (byte) (((codePoint8 >>> 12) & 63) | 128));
                                    byte[] bArr111117 = this.i;
                                    long j111111 = this.n;
                                    this.n = j111111 - 1;
                                    u3h.S(bArr111117, j111111, (byte) ((codePoint8 >>> 18) | 240));
                                }
                            }
                            throw new y7h.d(length - 1, length);
                        }
                        m(length);
                        length++;
                    }
                }
                length--;
            }
        }

        @Override // defpackage.h01
        public void v(int value) {
            if ((value & (-128)) == 0) {
                writeVarint32OneByte(value);
                return;
            }
            if ((value & (-16384)) == 0) {
                writeVarint32TwoBytes(value);
                return;
            }
            if (((-2097152) & value) == 0) {
                writeVarint32ThreeBytes(value);
            } else if (((-268435456) & value) == 0) {
                writeVarint32FourBytes(value);
            } else {
                writeVarint32FiveBytes(value);
            }
        }

        @Override // defpackage.h01
        public void w(long value) {
            switch (h01.computeUInt64SizeNoTag(value)) {
                case 1:
                    writeVarint64OneByte(value);
                    break;
                case 2:
                    writeVarint64TwoBytes(value);
                    break;
                case 3:
                    writeVarint64ThreeBytes(value);
                    break;
                case 4:
                    writeVarint64FourBytes(value);
                    break;
                case 5:
                    writeVarint64FiveBytes(value);
                    break;
                case 6:
                    writeVarint64SixBytes(value);
                    break;
                case 7:
                    writeVarint64SevenBytes(value);
                    break;
                case 8:
                    writeVarint64EightBytes(value);
                    break;
                case 9:
                    writeVarint64NineBytes(value);
                    break;
                case 10:
                    writeVarint64TenBytes(value);
                    break;
            }
        }

        @Override // defpackage.li1
        public void write(byte value) {
            byte[] bArr = this.i;
            long j = this.n;
            this.n = j - 1;
            u3h.S(bArr, j, value);
        }

        @Override // defpackage.szh
        public void writeBool(int i, boolean z) {
            m(6);
            write(z ? (byte) 1 : (byte) 0);
            writeTag(i, 0);
        }

        @Override // defpackage.szh
        public void writeBytes(int fieldNumber, ui1 value) {
            try {
                value.r(this);
                m(10);
                v(value.size());
                writeTag(fieldNumber, 2);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // defpackage.szh
        public void writeEndGroup(int fieldNumber) {
            writeTag(fieldNumber, 4);
        }

        @Override // defpackage.szh
        public void writeFixed32(int fieldNumber, int value) {
            m(9);
            o(value);
            writeTag(fieldNumber, 5);
        }

        @Override // defpackage.szh
        public void writeFixed64(int fieldNumber, long value) {
            m(13);
            p(value);
            writeTag(fieldNumber, 1);
        }

        @Override // defpackage.szh
        public void writeGroup(int fieldNumber, Object value) throws IOException {
            writeTag(fieldNumber, 4);
            dzc.getInstance().writeTo(value, this);
            writeTag(fieldNumber, 3);
        }

        @Override // defpackage.szh
        public void writeInt32(int fieldNumber, int value) {
            m(15);
            q(value);
            writeTag(fieldNumber, 0);
        }

        @Override // defpackage.li1
        public void writeLazy(byte[] value, int offset, int length) {
            if (offset < 0 || offset + length > value.length) {
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", Integer.valueOf(value.length), Integer.valueOf(offset), Integer.valueOf(length)));
            }
            if (spaceLeft() >= length) {
                this.n -= (long) length;
                System.arraycopy(value, offset, this.i, arrayPos() + 1, length);
            } else {
                this.d += length;
                this.c.addFirst(dn.wrap(value, offset, length));
                nextBuffer();
            }
        }

        @Override // defpackage.szh
        public void writeMessage(int fieldNumber, Object value) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            dzc.getInstance().writeTo(value, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            m(10);
            v(totalBytesWritten2);
            writeTag(fieldNumber, 2);
        }

        @Override // defpackage.szh
        public void writeSInt32(int fieldNumber, int value) {
            m(10);
            s(value);
            writeTag(fieldNumber, 0);
        }

        @Override // defpackage.szh
        public void writeSInt64(int fieldNumber, long value) {
            m(15);
            t(value);
            writeTag(fieldNumber, 0);
        }

        @Override // defpackage.szh
        public void writeStartGroup(int fieldNumber) {
            writeTag(fieldNumber, 3);
        }

        @Override // defpackage.szh
        public void writeString(int fieldNumber, String value) {
            int totalBytesWritten = getTotalBytesWritten();
            u(value);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            m(10);
            v(totalBytesWritten2);
            writeTag(fieldNumber, 2);
        }

        @Override // defpackage.h01
        public void writeTag(int fieldNumber, int wireType) {
            v(kwh.a(fieldNumber, wireType));
        }

        @Override // defpackage.szh
        public void writeUInt32(int fieldNumber, int value) {
            m(10);
            v(value);
            writeTag(fieldNumber, 0);
        }

        @Override // defpackage.szh
        public void writeUInt64(int fieldNumber, long value) {
            m(15);
            w(value);
            writeTag(fieldNumber, 0);
        }

        private void nextBuffer(int capacity) {
            nextBuffer(h(capacity));
        }

        @Override // defpackage.li1
        public void write(byte[] value, int offset, int length) {
            if (offset < 0 || offset + length > value.length) {
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", Integer.valueOf(value.length), Integer.valueOf(offset), Integer.valueOf(length)));
            }
            m(length);
            this.n -= (long) length;
            System.arraycopy(value, offset, this.i, arrayPos() + 1, length);
        }

        private void nextBuffer(dn allocatedBuffer) {
            if (allocatedBuffer.hasArray()) {
                b();
                this.c.addFirst(allocatedBuffer);
                this.h = allocatedBuffer;
                this.i = allocatedBuffer.array();
                long jArrayOffset = allocatedBuffer.arrayOffset();
                this.k = ((long) allocatedBuffer.limit()) + jArrayOffset;
                long jPosition = jArrayOffset + ((long) allocatedBuffer.position());
                this.j = jPosition;
                this.l = jPosition - 1;
                long j = this.k - 1;
                this.m = j;
                this.n = j;
                return;
            }
            throw new RuntimeException("Allocator returned non-heap buffer");
        }

        @Override // defpackage.szh
        public void writeGroup(int fieldNumber, Object value, b7e schema) throws IOException {
            writeTag(fieldNumber, 4);
            schema.writeTo(value, this);
            writeTag(fieldNumber, 3);
        }

        @Override // defpackage.szh
        public void writeMessage(int fieldNumber, Object value, b7e schema) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            schema.writeTo(value, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            m(10);
            v(totalBytesWritten2);
            writeTag(fieldNumber, 2);
        }

        @Override // defpackage.li1
        public void write(ByteBuffer value) {
            int iRemaining = value.remaining();
            m(iRemaining);
            this.n -= (long) iRemaining;
            value.get(this.i, arrayPos() + 1, iRemaining);
        }

        @Override // defpackage.li1
        public void writeLazy(ByteBuffer value) {
            int iRemaining = value.remaining();
            if (spaceLeft() < iRemaining) {
                this.d += iRemaining;
                this.c.addFirst(dn.wrap(value));
                nextBuffer();
            }
            this.n -= (long) iRemaining;
            value.get(this.i, arrayPos() + 1, iRemaining);
        }
    }

    public /* synthetic */ h01(ne1 ne1Var, int i, a aVar) {
        this(ne1Var, i);
    }

    public static boolean c() {
        return d.isSupported();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte computeUInt64SizeNoTag(long value) {
        byte b2;
        if (((-128) & value) == 0) {
            return (byte) 1;
        }
        if (value < 0) {
            return (byte) 10;
        }
        if (((-34359738368L) & value) != 0) {
            b2 = (byte) 6;
            value >>>= 28;
        } else {
            b2 = 2;
        }
        if ((p13.m1 & value) != 0) {
            b2 = (byte) (b2 + 2);
            value >>>= 14;
        }
        return (value & (-16384)) != 0 ? (byte) (b2 + 1) : b2;
    }

    public static boolean d() {
        return e.isSupported();
    }

    public static h01 i(ne1 alloc, int chunkSize) {
        return new b(alloc, chunkSize);
    }

    public static h01 j(ne1 alloc, int chunkSize) {
        return new c(alloc, chunkSize);
    }

    public static h01 k(ne1 alloc, int chunkSize) {
        if (c()) {
            return new d(alloc, chunkSize);
        }
        throw new UnsupportedOperationException("Unsafe operations not supported");
    }

    public static h01 l(ne1 alloc, int chunkSize) {
        if (d()) {
            return new e(alloc, chunkSize);
        }
        throw new UnsupportedOperationException("Unsafe operations not supported");
    }

    public static h01 newDirectInstance(ne1 alloc) {
        return newDirectInstance(alloc, 4096);
    }

    public static h01 newHeapInstance(ne1 alloc) {
        return newHeapInstance(alloc, 4096);
    }

    public static final void r(szh writer, int fieldNumber, kwh.b fieldType, Object object) throws IOException {
        switch (a.a[fieldType.ordinal()]) {
            case 1:
                writer.writeBool(fieldNumber, ((Boolean) object).booleanValue());
                return;
            case 2:
                writer.writeFixed32(fieldNumber, ((Integer) object).intValue());
                return;
            case 3:
                writer.writeFixed64(fieldNumber, ((Long) object).longValue());
                return;
            case 4:
                writer.writeInt32(fieldNumber, ((Integer) object).intValue());
                return;
            case 5:
                writer.writeInt64(fieldNumber, ((Long) object).longValue());
                return;
            case 6:
                writer.writeSFixed32(fieldNumber, ((Integer) object).intValue());
                return;
            case 7:
                writer.writeSFixed64(fieldNumber, ((Long) object).longValue());
                return;
            case 8:
                writer.writeSInt32(fieldNumber, ((Integer) object).intValue());
                return;
            case 9:
                writer.writeSInt64(fieldNumber, ((Long) object).longValue());
                return;
            case 10:
                writer.writeString(fieldNumber, (String) object);
                return;
            case 11:
                writer.writeUInt32(fieldNumber, ((Integer) object).intValue());
                return;
            case 12:
                writer.writeUInt64(fieldNumber, ((Long) object).longValue());
                return;
            case 13:
                writer.writeFloat(fieldNumber, ((Float) object).floatValue());
                return;
            case 14:
                writer.writeDouble(fieldNumber, ((Double) object).doubleValue());
                return;
            case 15:
                writer.writeMessage(fieldNumber, object);
                return;
            case 16:
                writer.writeBytes(fieldNumber, (ui1) object);
                return;
            case 17:
                if (object instanceof cx7.d) {
                    writer.writeEnum(fieldNumber, ((cx7.d) object).getNumber());
                    return;
                } else {
                    if (!(object instanceof Integer)) {
                        throw new IllegalArgumentException("Unexpected type for enum in map.");
                    }
                    writer.writeEnum(fieldNumber, ((Integer) object).intValue());
                    return;
                }
            default:
                throw new IllegalArgumentException("Unsupported map value type for: " + fieldType);
        }
    }

    private void writeBoolList_Internal(int fieldNumber, List<Boolean> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeBool(fieldNumber, list.get(size).booleanValue());
            }
            return;
        }
        m(list.size() + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            n(list.get(size2).booleanValue());
        }
        v(getTotalBytesWritten() - totalBytesWritten);
        writeTag(fieldNumber, 2);
    }

    private void writeDoubleList_Internal(int fieldNumber, List<Double> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeDouble(fieldNumber, list.get(size).doubleValue());
            }
            return;
        }
        m((list.size() * 8) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            p(Double.doubleToRawLongBits(list.get(size2).doubleValue()));
        }
        v(getTotalBytesWritten() - totalBytesWritten);
        writeTag(fieldNumber, 2);
    }

    private void writeFixed32List_Internal(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFixed32(fieldNumber, list.get(size).intValue());
            }
            return;
        }
        m((list.size() * 4) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            o(list.get(size2).intValue());
        }
        v(getTotalBytesWritten() - totalBytesWritten);
        writeTag(fieldNumber, 2);
    }

    private void writeFixed64List_Internal(int fieldNumber, List<Long> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFixed64(fieldNumber, list.get(size).longValue());
            }
            return;
        }
        m((list.size() * 8) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            p(list.get(size2).longValue());
        }
        v(getTotalBytesWritten() - totalBytesWritten);
        writeTag(fieldNumber, 2);
    }

    private void writeFloatList_Internal(int fieldNumber, List<Float> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFloat(fieldNumber, list.get(size).floatValue());
            }
            return;
        }
        m((list.size() * 4) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            o(Float.floatToRawIntBits(list.get(size2).floatValue()));
        }
        v(getTotalBytesWritten() - totalBytesWritten);
        writeTag(fieldNumber, 2);
    }

    private void writeInt32List_Internal(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeInt32(fieldNumber, list.get(size).intValue());
            }
            return;
        }
        m((list.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            q(list.get(size2).intValue());
        }
        v(getTotalBytesWritten() - totalBytesWritten);
        writeTag(fieldNumber, 2);
    }

    private void writeLazyString(int fieldNumber, Object value) throws IOException {
        if (value instanceof String) {
            writeString(fieldNumber, (String) value);
        } else {
            writeBytes(fieldNumber, (ui1) value);
        }
    }

    private void writeSInt32List_Internal(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeSInt32(fieldNumber, list.get(size).intValue());
            }
            return;
        }
        m((list.size() * 5) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            s(list.get(size2).intValue());
        }
        v(getTotalBytesWritten() - totalBytesWritten);
        writeTag(fieldNumber, 2);
    }

    private void writeSInt64List_Internal(int fieldNumber, List<Long> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeSInt64(fieldNumber, list.get(size).longValue());
            }
            return;
        }
        m((list.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            t(list.get(size2).longValue());
        }
        v(getTotalBytesWritten() - totalBytesWritten);
        writeTag(fieldNumber, 2);
    }

    private void writeUInt32List_Internal(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeUInt32(fieldNumber, list.get(size).intValue());
            }
            return;
        }
        m((list.size() * 5) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            v(list.get(size2).intValue());
        }
        v(getTotalBytesWritten() - totalBytesWritten);
        writeTag(fieldNumber, 2);
    }

    private void writeUInt64List_Internal(int fieldNumber, List<Long> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeUInt64(fieldNumber, list.get(size).longValue());
            }
            return;
        }
        m((list.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            w(list.get(size2).longValue());
        }
        v(getTotalBytesWritten() - totalBytesWritten);
        writeTag(fieldNumber, 2);
    }

    public abstract void b();

    @wn1
    public final Queue<dn> complete() {
        b();
        return this.c;
    }

    public final dn e() {
        return this.a.allocateDirectBuffer(this.b);
    }

    public final dn f(int capacity) {
        return this.a.allocateDirectBuffer(Math.max(capacity, this.b));
    }

    @Override // defpackage.szh
    public final szh.a fieldOrder() {
        return szh.a.DESCENDING;
    }

    public final dn g() {
        return this.a.allocateHeapBuffer(this.b);
    }

    public abstract int getTotalBytesWritten();

    public final dn h(int capacity) {
        return this.a.allocateHeapBuffer(Math.max(capacity, this.b));
    }

    public abstract void m(int size);

    public abstract void n(boolean value);

    public abstract void o(int value);

    public abstract void p(long value);

    public abstract void q(int value);

    public abstract void s(int value);

    public abstract void t(long value);

    public abstract void u(String in);

    public abstract void v(int value);

    public abstract void w(long value);

    @Override // defpackage.szh
    public final void writeBoolList(int fieldNumber, List<Boolean> list, boolean packed) throws IOException {
        if (list instanceof y81) {
            writeBoolList_Internal(fieldNumber, (y81) list, packed);
        } else {
            writeBoolList_Internal(fieldNumber, list, packed);
        }
    }

    @Override // defpackage.szh
    public final void writeBytesList(int fieldNumber, List<ui1> list) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            writeBytes(fieldNumber, list.get(size));
        }
    }

    @Override // defpackage.szh
    public final void writeDouble(int fieldNumber, double value) throws IOException {
        writeFixed64(fieldNumber, Double.doubleToRawLongBits(value));
    }

    @Override // defpackage.szh
    public final void writeDoubleList(int fieldNumber, List<Double> list, boolean packed) throws IOException {
        if (list instanceof cd4) {
            writeDoubleList_Internal(fieldNumber, (cd4) list, packed);
        } else {
            writeDoubleList_Internal(fieldNumber, list, packed);
        }
    }

    @Override // defpackage.szh
    public final void writeEnum(int fieldNumber, int value) throws IOException {
        writeInt32(fieldNumber, value);
    }

    @Override // defpackage.szh
    public final void writeEnumList(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        writeInt32List(fieldNumber, list, packed);
    }

    @Override // defpackage.szh
    public final void writeFixed32List(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        if (list instanceof it7) {
            writeFixed32List_Internal(fieldNumber, (it7) list, packed);
        } else {
            writeFixed32List_Internal(fieldNumber, list, packed);
        }
    }

    @Override // defpackage.szh
    public final void writeFixed64List(int fieldNumber, List<Long> list, boolean packed) throws IOException {
        if (list instanceof i79) {
            writeFixed64List_Internal(fieldNumber, (i79) list, packed);
        } else {
            writeFixed64List_Internal(fieldNumber, list, packed);
        }
    }

    @Override // defpackage.szh
    public final void writeFloat(int fieldNumber, float value) throws IOException {
        writeFixed32(fieldNumber, Float.floatToRawIntBits(value));
    }

    @Override // defpackage.szh
    public final void writeFloatList(int fieldNumber, List<Float> list, boolean packed) throws IOException {
        if (list instanceof ks5) {
            writeFloatList_Internal(fieldNumber, (ks5) list, packed);
        } else {
            writeFloatList_Internal(fieldNumber, list, packed);
        }
    }

    @Override // defpackage.szh
    @Deprecated
    public final void writeGroupList(int fieldNumber, List<?> list) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            writeGroup(fieldNumber, list.get(size));
        }
    }

    @Override // defpackage.szh
    public final void writeInt32List(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        if (list instanceof it7) {
            writeInt32List_Internal(fieldNumber, (it7) list, packed);
        } else {
            writeInt32List_Internal(fieldNumber, list, packed);
        }
    }

    @Override // defpackage.szh
    public final void writeInt64(int fieldNumber, long value) throws IOException {
        writeUInt64(fieldNumber, value);
    }

    @Override // defpackage.szh
    public final void writeInt64List(int fieldNumber, List<Long> list, boolean packed) throws IOException {
        writeUInt64List(fieldNumber, list, packed);
    }

    @Override // defpackage.szh
    public <K, V> void writeMap(int fieldNumber, hf9.b<K, V> metadata, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            int totalBytesWritten = getTotalBytesWritten();
            r(this, 2, metadata.c, entry.getValue());
            r(this, 1, metadata.a, entry.getKey());
            v(getTotalBytesWritten() - totalBytesWritten);
            writeTag(fieldNumber, 2);
        }
    }

    @Override // defpackage.szh
    public final void writeMessageList(int fieldNumber, List<?> list) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            writeMessage(fieldNumber, list.get(size));
        }
    }

    @Override // defpackage.szh
    public final void writeMessageSetItem(int fieldNumber, Object value) throws IOException {
        writeTag(1, 4);
        if (value instanceof ui1) {
            writeBytes(3, (ui1) value);
        } else {
            writeMessage(3, value);
        }
        writeUInt32(2, fieldNumber);
        writeTag(1, 3);
    }

    @Override // defpackage.szh
    public final void writeSFixed32(int fieldNumber, int value) throws IOException {
        writeFixed32(fieldNumber, value);
    }

    @Override // defpackage.szh
    public final void writeSFixed32List(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        writeFixed32List(fieldNumber, list, packed);
    }

    @Override // defpackage.szh
    public final void writeSFixed64(int fieldNumber, long value) throws IOException {
        writeFixed64(fieldNumber, value);
    }

    @Override // defpackage.szh
    public final void writeSFixed64List(int fieldNumber, List<Long> list, boolean packed) throws IOException {
        writeFixed64List(fieldNumber, list, packed);
    }

    @Override // defpackage.szh
    public final void writeSInt32List(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        if (list instanceof it7) {
            writeSInt32List_Internal(fieldNumber, (it7) list, packed);
        } else {
            writeSInt32List_Internal(fieldNumber, list, packed);
        }
    }

    @Override // defpackage.szh
    public final void writeSInt64List(int fieldNumber, List<Long> list, boolean packed) throws IOException {
        if (list instanceof i79) {
            writeSInt64List_Internal(fieldNumber, (i79) list, packed);
        } else {
            writeSInt64List_Internal(fieldNumber, list, packed);
        }
    }

    @Override // defpackage.szh
    public final void writeStringList(int fieldNumber, List<String> list) throws IOException {
        if (!(list instanceof kq8)) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeString(fieldNumber, list.get(size));
            }
            return;
        }
        kq8 kq8Var = (kq8) list;
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            writeLazyString(fieldNumber, kq8Var.getRaw(size2));
        }
    }

    public abstract void writeTag(int fieldNumber, int wireType);

    @Override // defpackage.szh
    public final void writeUInt32List(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        if (list instanceof it7) {
            writeUInt32List_Internal(fieldNumber, (it7) list, packed);
        } else {
            writeUInt32List_Internal(fieldNumber, list, packed);
        }
    }

    @Override // defpackage.szh
    public final void writeUInt64List(int fieldNumber, List<Long> list, boolean packed) throws IOException {
        if (list instanceof i79) {
            writeUInt64List_Internal(fieldNumber, (i79) list, packed);
        } else {
            writeUInt64List_Internal(fieldNumber, list, packed);
        }
    }

    private h01(ne1 alloc, int chunkSize) {
        this.c = new ArrayDeque<>(4);
        if (chunkSize <= 0) {
            throw new IllegalArgumentException("chunkSize must be > 0");
        }
        this.a = (ne1) cx7.b(alloc, "alloc");
        this.b = chunkSize;
    }

    public static h01 newDirectInstance(ne1 alloc, int chunkSize) {
        return c() ? k(alloc, chunkSize) : i(alloc, chunkSize);
    }

    public static h01 newHeapInstance(ne1 alloc, int chunkSize) {
        return d() ? l(alloc, chunkSize) : j(alloc, chunkSize);
    }

    @Override // defpackage.szh
    @Deprecated
    public final void writeGroupList(int fieldNumber, List<?> list, b7e schema) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            writeGroup(fieldNumber, list.get(size), schema);
        }
    }

    @Override // defpackage.szh
    public final void writeMessageList(int fieldNumber, List<?> list, b7e schema) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            writeMessage(fieldNumber, list.get(size), schema);
        }
    }

    private void writeBoolList_Internal(int fieldNumber, y81 list, boolean packed) throws IOException {
        if (packed) {
            m(list.size() + 10);
            int totalBytesWritten = getTotalBytesWritten();
            for (int size = list.size() - 1; size >= 0; size--) {
                n(list.getBoolean(size));
            }
            v(getTotalBytesWritten() - totalBytesWritten);
            writeTag(fieldNumber, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            writeBool(fieldNumber, list.getBoolean(size2));
        }
    }

    private void writeDoubleList_Internal(int fieldNumber, cd4 list, boolean packed) throws IOException {
        if (packed) {
            m((list.size() * 8) + 10);
            int totalBytesWritten = getTotalBytesWritten();
            for (int size = list.size() - 1; size >= 0; size--) {
                p(Double.doubleToRawLongBits(list.getDouble(size)));
            }
            v(getTotalBytesWritten() - totalBytesWritten);
            writeTag(fieldNumber, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            writeDouble(fieldNumber, list.getDouble(size2));
        }
    }

    private void writeFixed32List_Internal(int fieldNumber, it7 list, boolean packed) throws IOException {
        if (packed) {
            m((list.size() * 4) + 10);
            int totalBytesWritten = getTotalBytesWritten();
            for (int size = list.size() - 1; size >= 0; size--) {
                o(list.getInt(size));
            }
            v(getTotalBytesWritten() - totalBytesWritten);
            writeTag(fieldNumber, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            writeFixed32(fieldNumber, list.getInt(size2));
        }
    }

    private void writeFixed64List_Internal(int fieldNumber, i79 list, boolean packed) throws IOException {
        if (packed) {
            m((list.size() * 8) + 10);
            int totalBytesWritten = getTotalBytesWritten();
            for (int size = list.size() - 1; size >= 0; size--) {
                p(list.getLong(size));
            }
            v(getTotalBytesWritten() - totalBytesWritten);
            writeTag(fieldNumber, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            writeFixed64(fieldNumber, list.getLong(size2));
        }
    }

    private void writeFloatList_Internal(int fieldNumber, ks5 list, boolean packed) throws IOException {
        if (packed) {
            m((list.size() * 4) + 10);
            int totalBytesWritten = getTotalBytesWritten();
            for (int size = list.size() - 1; size >= 0; size--) {
                o(Float.floatToRawIntBits(list.getFloat(size)));
            }
            v(getTotalBytesWritten() - totalBytesWritten);
            writeTag(fieldNumber, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            writeFloat(fieldNumber, list.getFloat(size2));
        }
    }

    private void writeInt32List_Internal(int fieldNumber, it7 list, boolean packed) throws IOException {
        if (packed) {
            m((list.size() * 10) + 10);
            int totalBytesWritten = getTotalBytesWritten();
            for (int size = list.size() - 1; size >= 0; size--) {
                q(list.getInt(size));
            }
            v(getTotalBytesWritten() - totalBytesWritten);
            writeTag(fieldNumber, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            writeInt32(fieldNumber, list.getInt(size2));
        }
    }

    private void writeSInt32List_Internal(int fieldNumber, it7 list, boolean packed) throws IOException {
        if (packed) {
            m((list.size() * 5) + 10);
            int totalBytesWritten = getTotalBytesWritten();
            for (int size = list.size() - 1; size >= 0; size--) {
                s(list.getInt(size));
            }
            v(getTotalBytesWritten() - totalBytesWritten);
            writeTag(fieldNumber, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            writeSInt32(fieldNumber, list.getInt(size2));
        }
    }

    private void writeSInt64List_Internal(int fieldNumber, i79 list, boolean packed) throws IOException {
        if (packed) {
            m((list.size() * 10) + 10);
            int totalBytesWritten = getTotalBytesWritten();
            for (int size = list.size() - 1; size >= 0; size--) {
                t(list.getLong(size));
            }
            v(getTotalBytesWritten() - totalBytesWritten);
            writeTag(fieldNumber, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            writeSInt64(fieldNumber, list.getLong(size2));
        }
    }

    private void writeUInt32List_Internal(int fieldNumber, it7 list, boolean packed) throws IOException {
        if (packed) {
            m((list.size() * 5) + 10);
            int totalBytesWritten = getTotalBytesWritten();
            for (int size = list.size() - 1; size >= 0; size--) {
                v(list.getInt(size));
            }
            v(getTotalBytesWritten() - totalBytesWritten);
            writeTag(fieldNumber, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            writeUInt32(fieldNumber, list.getInt(size2));
        }
    }

    private void writeUInt64List_Internal(int fieldNumber, i79 list, boolean packed) throws IOException {
        if (packed) {
            m((list.size() * 10) + 10);
            int totalBytesWritten = getTotalBytesWritten();
            for (int size = list.size() - 1; size >= 0; size--) {
                w(list.getLong(size));
            }
            v(getTotalBytesWritten() - totalBytesWritten);
            writeTag(fieldNumber, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            writeUInt64(fieldNumber, list.getLong(size2));
        }
    }
}
