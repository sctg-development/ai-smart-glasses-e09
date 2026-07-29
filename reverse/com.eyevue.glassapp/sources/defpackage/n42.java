package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n42 {
    public static final int f = 4096;
    public static final int g = Integer.MAX_VALUE;
    public static volatile int h = 100;
    public int a;
    public int b;
    public int c;
    public p42 d;
    public boolean e;

    public static final class b extends n42 {
        public final byte[] i;
        public final boolean j;
        public int k;
        public int l;
        public int m;
        public int n;
        public int o;
        public boolean p;
        public int q;

        private void recomputeBufferSizeAfterLimit() {
            int i = this.k + this.l;
            this.k = i;
            int i2 = i - this.n;
            int i3 = this.q;
            if (i2 <= i3) {
                this.l = 0;
                return;
            }
            int i4 = i2 - i3;
            this.l = i4;
            this.k = i - i4;
        }

        private void skipRawVarint() throws IOException {
            if (this.k - this.m >= 10) {
                skipRawVarintFastPath();
            } else {
                skipRawVarintSlowPath();
            }
        }

        private void skipRawVarintFastPath() throws IOException {
            for (int i = 0; i < 10; i++) {
                byte[] bArr = this.i;
                int i2 = this.m;
                this.m = i2 + 1;
                if (bArr[i2] >= 0) {
                    return;
                }
            }
            throw i18.f();
        }

        private void skipRawVarintSlowPath() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw i18.f();
        }

        @Override // defpackage.n42
        public void checkLastTagWas(final int value) throws i18 {
            if (this.o != value) {
                throw i18.b();
            }
        }

        @Override // defpackage.n42
        public void enableAliasing(boolean enabled) {
            this.p = enabled;
        }

        @Override // defpackage.n42
        public long f() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte rawByte = readRawByte();
                j |= ((long) (rawByte & 127)) << i;
                if ((rawByte & 128) == 0) {
                    return j;
                }
            }
            throw i18.f();
        }

        @Override // defpackage.n42
        public int getBytesUntilLimit() {
            int i = this.q;
            if (i == Integer.MAX_VALUE) {
                return -1;
            }
            return i - getTotalBytesRead();
        }

        @Override // defpackage.n42
        public int getLastTag() {
            return this.o;
        }

        @Override // defpackage.n42
        public int getTotalBytesRead() {
            return this.m - this.n;
        }

        @Override // defpackage.n42
        public boolean isAtEnd() throws IOException {
            return this.m == this.k;
        }

        @Override // defpackage.n42
        public void popLimit(final int oldLimit) {
            this.q = oldLimit;
            recomputeBufferSizeAfterLimit();
        }

        @Override // defpackage.n42
        public int pushLimit(int byteLimit) throws i18 {
            if (byteLimit < 0) {
                throw i18.g();
            }
            int totalBytesRead = byteLimit + getTotalBytesRead();
            if (totalBytesRead < 0) {
                throw i18.h();
            }
            int i = this.q;
            if (totalBytesRead > i) {
                throw i18.l();
            }
            this.q = totalBytesRead;
            recomputeBufferSizeAfterLimit();
            return i;
        }

        @Override // defpackage.n42
        public boolean readBool() throws IOException {
            return readRawVarint64() != 0;
        }

        @Override // defpackage.n42
        public byte[] readByteArray() throws IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // defpackage.n42
        public ByteBuffer readByteBuffer() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i = this.k;
                int i2 = this.m;
                if (rawVarint32 <= i - i2) {
                    ByteBuffer byteBufferWrap = (this.j || !this.p) ? ByteBuffer.wrap(Arrays.copyOfRange(this.i, i2, i2 + rawVarint32)) : ByteBuffer.wrap(this.i, i2, rawVarint32).slice();
                    this.m += rawVarint32;
                    return byteBufferWrap;
                }
            }
            if (rawVarint32 == 0) {
                return bx7.f;
            }
            if (rawVarint32 < 0) {
                throw i18.g();
            }
            throw i18.l();
        }

        @Override // defpackage.n42
        public vi1 readBytes() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i = this.k;
                int i2 = this.m;
                if (rawVarint32 <= i - i2) {
                    vi1 vi1VarO = (this.j && this.p) ? vi1.o(this.i, i2, rawVarint32) : vi1.copyFrom(this.i, i2, rawVarint32);
                    this.m += rawVarint32;
                    return vi1VarO;
                }
            }
            return rawVarint32 == 0 ? vi1.e : vi1.n(readRawBytes(rawVarint32));
        }

        @Override // defpackage.n42
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // defpackage.n42
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // defpackage.n42
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // defpackage.n42
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // defpackage.n42
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // defpackage.n42
        public void readGroup(final int fieldNumber, final lca.a builder, final q75 extensionRegistry) throws IOException {
            checkRecursionLimit();
            this.a++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(jwh.a(fieldNumber, 4));
            this.a--;
        }

        @Override // defpackage.n42
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // defpackage.n42
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // defpackage.n42
        public void readMessage(final lca.a builder, final q75 extensionRegistry) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.a++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(0);
            this.a--;
            if (getBytesUntilLimit() != 0) {
                throw i18.l();
            }
            popLimit(iPushLimit);
        }

        @Override // defpackage.n42
        public byte readRawByte() throws IOException {
            int i = this.m;
            if (i == this.k) {
                throw i18.l();
            }
            byte[] bArr = this.i;
            this.m = i + 1;
            return bArr[i];
        }

        @Override // defpackage.n42
        public byte[] readRawBytes(final int length) throws IOException {
            if (length > 0) {
                int i = this.k;
                int i2 = this.m;
                if (length <= i - i2) {
                    int i3 = length + i2;
                    this.m = i3;
                    return Arrays.copyOfRange(this.i, i2, i3);
                }
            }
            if (length > 0) {
                throw i18.l();
            }
            if (length == 0) {
                return bx7.e;
            }
            throw i18.g();
        }

        @Override // defpackage.n42
        public int readRawLittleEndian32() throws IOException {
            int i = this.m;
            if (this.k - i < 4) {
                throw i18.l();
            }
            byte[] bArr = this.i;
            this.m = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        @Override // defpackage.n42
        public long readRawLittleEndian64() throws IOException {
            int i = this.m;
            if (this.k - i < 8) {
                throw i18.l();
            }
            byte[] bArr = this.i;
            this.m = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        @Override // defpackage.n42
        public int readRawVarint32() throws IOException {
            int i;
            int i2 = this.m;
            int i3 = this.k;
            if (i3 != i2) {
                byte[] bArr = this.i;
                int i4 = i2 + 1;
                byte b = bArr[i2];
                if (b >= 0) {
                    this.m = i4;
                    return b;
                }
                if (i3 - i4 >= 9) {
                    int i5 = i2 + 2;
                    int i6 = (bArr[i4] << 7) ^ b;
                    if (i6 < 0) {
                        i = i6 ^ (-128);
                    } else {
                        int i7 = i2 + 3;
                        int i8 = (bArr[i5] << 14) ^ i6;
                        if (i8 >= 0) {
                            i = i8 ^ 16256;
                        } else {
                            int i9 = i2 + 4;
                            int i10 = i8 ^ (bArr[i7] << 21);
                            if (i10 < 0) {
                                i = (-2080896) ^ i10;
                            } else {
                                i7 = i2 + 5;
                                byte b2 = bArr[i9];
                                int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                                if (b2 < 0) {
                                    i9 = i2 + 6;
                                    if (bArr[i7] < 0) {
                                        i7 = i2 + 7;
                                        if (bArr[i9] < 0) {
                                            i9 = i2 + 8;
                                            if (bArr[i7] < 0) {
                                                i7 = i2 + 9;
                                                if (bArr[i9] < 0) {
                                                    int i12 = i2 + 10;
                                                    if (bArr[i7] >= 0) {
                                                        i5 = i12;
                                                        i = i11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = i11;
                                }
                                i = i11;
                            }
                            i5 = i9;
                        }
                        i5 = i7;
                    }
                    this.m = i5;
                    return i;
                }
            }
            return (int) f();
        }

        @Override // defpackage.n42
        public long readRawVarint64() throws IOException {
            long j;
            long j2;
            long j3;
            int i = this.m;
            int i2 = this.k;
            if (i2 != i) {
                byte[] bArr = this.i;
                int i3 = i + 1;
                byte b = bArr[i];
                if (b >= 0) {
                    this.m = i3;
                    return b;
                }
                if (i2 - i3 >= 9) {
                    int i4 = i + 2;
                    int i5 = (bArr[i3] << 7) ^ b;
                    if (i5 < 0) {
                        j = i5 ^ (-128);
                    } else {
                        int i6 = i + 3;
                        int i7 = (bArr[i4] << 14) ^ i5;
                        if (i7 >= 0) {
                            j = i7 ^ 16256;
                            i4 = i6;
                        } else {
                            int i8 = i + 4;
                            int i9 = i7 ^ (bArr[i6] << 21);
                            if (i9 < 0) {
                                long j4 = (-2080896) ^ i9;
                                i4 = i8;
                                j = j4;
                            } else {
                                long j5 = i9;
                                i4 = i + 5;
                                long j6 = j5 ^ (((long) bArr[i8]) << 28);
                                if (j6 >= 0) {
                                    j3 = 266354560;
                                } else {
                                    int i10 = i + 6;
                                    long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                    if (j7 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        i4 = i + 7;
                                        j6 = j7 ^ (((long) bArr[i10]) << 42);
                                        if (j6 >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            i10 = i + 8;
                                            j7 = j6 ^ (((long) bArr[i4]) << 49);
                                            if (j7 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                i4 = i + 9;
                                                long j8 = (j7 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                                if (j8 < 0) {
                                                    int i11 = i + 10;
                                                    if (bArr[i4] >= 0) {
                                                        i4 = i11;
                                                    }
                                                }
                                                j = j8;
                                            }
                                        }
                                    }
                                    j = j7 ^ j2;
                                    i4 = i10;
                                }
                                j = j6 ^ j3;
                            }
                        }
                    }
                    this.m = i4;
                    return j;
                }
            }
            return f();
        }

        @Override // defpackage.n42
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // defpackage.n42
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // defpackage.n42
        public int readSInt32() throws IOException {
            return n42.decodeZigZag32(readRawVarint32());
        }

        @Override // defpackage.n42
        public long readSInt64() throws IOException {
            return n42.decodeZigZag64(readRawVarint64());
        }

        @Override // defpackage.n42
        public String readString() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i = this.k;
                int i2 = this.m;
                if (rawVarint32 <= i - i2) {
                    String str = new String(this.i, i2, rawVarint32, bx7.b);
                    this.m += rawVarint32;
                    return str;
                }
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 < 0) {
                throw i18.g();
            }
            throw i18.l();
        }

        @Override // defpackage.n42
        public String readStringRequireUtf8() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i = this.k;
                int i2 = this.m;
                if (rawVarint32 <= i - i2) {
                    String strH = u7h.h(this.i, i2, rawVarint32);
                    this.m += rawVarint32;
                    return strH;
                }
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 <= 0) {
                throw i18.g();
            }
            throw i18.l();
        }

        @Override // defpackage.n42
        public int readTag() throws IOException {
            if (isAtEnd()) {
                this.o = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.o = rawVarint32;
            if (jwh.getTagFieldNumber(rawVarint32) != 0) {
                return this.o;
            }
            throw i18.c();
        }

        @Override // defpackage.n42
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // defpackage.n42
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // defpackage.n42
        @Deprecated
        public void readUnknownGroup(final int fieldNumber, final lca.a builder) throws IOException {
            readGroup(fieldNumber, builder, q75.getEmptyRegistry());
        }

        @Override // defpackage.n42
        public void resetSizeCounter() {
            this.n = this.m;
        }

        @Override // defpackage.n42
        public boolean skipField(final int tag) throws IOException {
            int tagWireType = jwh.getTagWireType(tag);
            if (tagWireType == 0) {
                skipRawVarint();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(jwh.a(jwh.getTagFieldNumber(tag), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw i18.e();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // defpackage.n42
        public void skipRawBytes(final int length) throws IOException {
            if (length >= 0) {
                int i = this.k;
                int i2 = this.m;
                if (length <= i - i2) {
                    this.m = i2 + length;
                    return;
                }
            }
            if (length >= 0) {
                throw i18.l();
            }
            throw i18.g();
        }

        private b(final byte[] buffer, final int offset, final int len, boolean immutable) {
            super();
            this.q = Integer.MAX_VALUE;
            this.i = buffer;
            this.k = len + offset;
            this.m = offset;
            this.n = offset;
            this.j = immutable;
        }

        @Override // defpackage.n42
        public <T extends lca> T readGroup(final int fieldNumber, final z0c<T> parser, final q75 extensionRegistry) throws IOException {
            checkRecursionLimit();
            this.a++;
            T partialFrom = parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(jwh.a(fieldNumber, 4));
            this.a--;
            return partialFrom;
        }

        @Override // defpackage.n42
        public boolean skipField(final int tag, final r42 output) throws IOException {
            int tagWireType = jwh.getTagWireType(tag);
            if (tagWireType == 0) {
                long int64 = readInt64();
                output.writeUInt32NoTag(tag);
                output.writeUInt64NoTag(int64);
                return true;
            }
            if (tagWireType == 1) {
                long rawLittleEndian64 = readRawLittleEndian64();
                output.writeUInt32NoTag(tag);
                output.writeFixed64NoTag(rawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                vi1 bytes = readBytes();
                output.writeUInt32NoTag(tag);
                output.writeBytesNoTag(bytes);
                return true;
            }
            if (tagWireType == 3) {
                output.writeUInt32NoTag(tag);
                skipMessage(output);
                int iA = jwh.a(jwh.getTagFieldNumber(tag), 4);
                checkLastTagWas(iA);
                output.writeUInt32NoTag(iA);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int rawLittleEndian32 = readRawLittleEndian32();
                output.writeUInt32NoTag(tag);
                output.writeFixed32NoTag(rawLittleEndian32);
                return true;
            }
            throw i18.e();
        }

        @Override // defpackage.n42
        public <T extends lca> T readMessage(final z0c<T> parser, final q75 extensionRegistry) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.a++;
            T partialFrom = parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(0);
            this.a--;
            if (getBytesUntilLimit() == 0) {
                popLimit(iPushLimit);
                return partialFrom;
            }
            throw i18.l();
        }
    }

    public static final class c extends n42 {
        public final Iterable<ByteBuffer> i;
        public final Iterator<ByteBuffer> j;
        public ByteBuffer k;
        public final boolean l;
        public boolean m;
        public int n;
        public int o;
        public int p;
        public int q;
        public int r;
        public int s;
        public long t;
        public long u;
        public long v;
        public long w;

        private long currentRemaining() {
            return this.w - this.t;
        }

        private void getNextByteBuffer() throws i18 {
            if (!this.j.hasNext()) {
                throw i18.l();
            }
            tryGetNextByteBuffer();
        }

        private void readRawBytesTo(byte[] bytes, int offset, final int length) throws IOException {
            if (length < 0 || length > remaining()) {
                if (length > 0) {
                    throw i18.l();
                }
                if (length != 0) {
                    throw i18.g();
                }
                return;
            }
            int i = length;
            while (i > 0) {
                if (currentRemaining() == 0) {
                    getNextByteBuffer();
                }
                int iMin = Math.min(i, (int) currentRemaining());
                long j = iMin;
                v3h.m(this.t, bytes, (length - i) + offset, j);
                i -= iMin;
                this.t += j;
            }
        }

        private void recomputeBufferSizeAfterLimit() {
            int i = this.n + this.o;
            this.n = i;
            int i2 = i - this.s;
            int i3 = this.p;
            if (i2 <= i3) {
                this.o = 0;
                return;
            }
            int i4 = i2 - i3;
            this.o = i4;
            this.n = i - i4;
        }

        private int remaining() {
            return (int) ((((long) (this.n - this.r)) - this.t) + this.u);
        }

        private void skipRawVarint() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw i18.f();
        }

        private ByteBuffer slice(int begin, int end) throws IOException {
            int iPosition = this.k.position();
            int iLimit = this.k.limit();
            ByteBuffer byteBuffer = this.k;
            try {
                try {
                    byteBuffer.position(begin);
                    byteBuffer.limit(end);
                    ByteBuffer byteBufferSlice = this.k.slice();
                    byteBuffer.position(iPosition);
                    byteBuffer.limit(iLimit);
                    return byteBufferSlice;
                } catch (IllegalArgumentException unused) {
                    throw i18.l();
                }
            } catch (Throwable th) {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
                throw th;
            }
        }

        private void tryGetNextByteBuffer() {
            ByteBuffer next = this.j.next();
            this.k = next;
            this.r += (int) (this.t - this.u);
            long jPosition = next.position();
            this.t = jPosition;
            this.u = jPosition;
            this.w = this.k.limit();
            long jK = v3h.k(this.k);
            this.v = jK;
            this.t += jK;
            this.u += jK;
            this.w += jK;
        }

        @Override // defpackage.n42
        public void checkLastTagWas(final int value) throws i18 {
            if (this.q != value) {
                throw i18.b();
            }
        }

        @Override // defpackage.n42
        public void enableAliasing(boolean enabled) {
            this.m = enabled;
        }

        @Override // defpackage.n42
        public long f() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte rawByte = readRawByte();
                j |= ((long) (rawByte & 127)) << i;
                if ((rawByte & 128) == 0) {
                    return j;
                }
            }
            throw i18.f();
        }

        @Override // defpackage.n42
        public int getBytesUntilLimit() {
            int i = this.p;
            if (i == Integer.MAX_VALUE) {
                return -1;
            }
            return i - getTotalBytesRead();
        }

        @Override // defpackage.n42
        public int getLastTag() {
            return this.q;
        }

        @Override // defpackage.n42
        public int getTotalBytesRead() {
            return (int) ((((long) (this.r - this.s)) + this.t) - this.u);
        }

        @Override // defpackage.n42
        public boolean isAtEnd() throws IOException {
            return (((long) this.r) + this.t) - this.u == ((long) this.n);
        }

        @Override // defpackage.n42
        public void popLimit(final int oldLimit) {
            this.p = oldLimit;
            recomputeBufferSizeAfterLimit();
        }

        @Override // defpackage.n42
        public int pushLimit(int byteLimit) throws i18 {
            if (byteLimit < 0) {
                throw i18.g();
            }
            int totalBytesRead = byteLimit + getTotalBytesRead();
            int i = this.p;
            if (totalBytesRead > i) {
                throw i18.l();
            }
            this.p = totalBytesRead;
            recomputeBufferSizeAfterLimit();
            return i;
        }

        @Override // defpackage.n42
        public boolean readBool() throws IOException {
            return readRawVarint64() != 0;
        }

        @Override // defpackage.n42
        public byte[] readByteArray() throws IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // defpackage.n42
        public ByteBuffer readByteBuffer() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                long j = rawVarint32;
                if (j <= currentRemaining()) {
                    if (this.l || !this.m) {
                        byte[] bArr = new byte[rawVarint32];
                        v3h.m(this.t, bArr, 0L, j);
                        this.t += j;
                        return ByteBuffer.wrap(bArr);
                    }
                    long j2 = this.t + j;
                    this.t = j2;
                    long j3 = this.v;
                    return slice((int) ((j2 - j3) - j), (int) (j2 - j3));
                }
            }
            if (rawVarint32 > 0 && rawVarint32 <= remaining()) {
                byte[] bArr2 = new byte[rawVarint32];
                readRawBytesTo(bArr2, 0, rawVarint32);
                return ByteBuffer.wrap(bArr2);
            }
            if (rawVarint32 == 0) {
                return bx7.f;
            }
            if (rawVarint32 < 0) {
                throw i18.g();
            }
            throw i18.l();
        }

        @Override // defpackage.n42
        public vi1 readBytes() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                long j = rawVarint32;
                long j2 = this.w;
                long j3 = this.t;
                if (j <= j2 - j3) {
                    if (this.l && this.m) {
                        int i = (int) (j3 - this.v);
                        vi1 vi1VarM = vi1.m(slice(i, rawVarint32 + i));
                        this.t += j;
                        return vi1VarM;
                    }
                    byte[] bArr = new byte[rawVarint32];
                    v3h.m(j3, bArr, 0L, j);
                    this.t += j;
                    return vi1.n(bArr);
                }
            }
            if (rawVarint32 <= 0 || rawVarint32 > remaining()) {
                if (rawVarint32 == 0) {
                    return vi1.e;
                }
                if (rawVarint32 < 0) {
                    throw i18.g();
                }
                throw i18.l();
            }
            if (!this.l || !this.m) {
                byte[] bArr2 = new byte[rawVarint32];
                readRawBytesTo(bArr2, 0, rawVarint32);
                return vi1.n(bArr2);
            }
            ArrayList arrayList = new ArrayList();
            while (rawVarint32 > 0) {
                if (currentRemaining() == 0) {
                    getNextByteBuffer();
                }
                int iMin = Math.min(rawVarint32, (int) currentRemaining());
                int i2 = (int) (this.t - this.v);
                arrayList.add(vi1.m(slice(i2, i2 + iMin)));
                rawVarint32 -= iMin;
                this.t += (long) iMin;
            }
            return vi1.copyFrom(arrayList);
        }

        @Override // defpackage.n42
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // defpackage.n42
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // defpackage.n42
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // defpackage.n42
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // defpackage.n42
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // defpackage.n42
        public void readGroup(final int fieldNumber, final lca.a builder, final q75 extensionRegistry) throws IOException {
            checkRecursionLimit();
            this.a++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(jwh.a(fieldNumber, 4));
            this.a--;
        }

        @Override // defpackage.n42
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // defpackage.n42
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // defpackage.n42
        public void readMessage(final lca.a builder, final q75 extensionRegistry) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.a++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(0);
            this.a--;
            if (getBytesUntilLimit() != 0) {
                throw i18.l();
            }
            popLimit(iPushLimit);
        }

        @Override // defpackage.n42
        public byte readRawByte() throws IOException {
            if (currentRemaining() == 0) {
                getNextByteBuffer();
            }
            long j = this.t;
            this.t = 1 + j;
            return v3h.s(j);
        }

        @Override // defpackage.n42
        public byte[] readRawBytes(final int length) throws IOException {
            if (length >= 0) {
                long j = length;
                if (j <= currentRemaining()) {
                    byte[] bArr = new byte[length];
                    v3h.m(this.t, bArr, 0L, j);
                    this.t += j;
                    return bArr;
                }
            }
            if (length >= 0 && length <= remaining()) {
                byte[] bArr2 = new byte[length];
                readRawBytesTo(bArr2, 0, length);
                return bArr2;
            }
            if (length > 0) {
                throw i18.l();
            }
            if (length == 0) {
                return bx7.e;
            }
            throw i18.g();
        }

        @Override // defpackage.n42
        public int readRawLittleEndian32() throws IOException {
            if (currentRemaining() < 4) {
                return (readRawByte() & 255) | ((readRawByte() & 255) << 8) | ((readRawByte() & 255) << 16) | ((readRawByte() & 255) << 24);
            }
            long j = this.t;
            this.t = 4 + j;
            return ((v3h.s(j + 3) & 255) << 24) | (v3h.s(j) & 255) | ((v3h.s(1 + j) & 255) << 8) | ((v3h.s(2 + j) & 255) << 16);
        }

        @Override // defpackage.n42
        public long readRawLittleEndian64() throws IOException {
            long rawByte;
            byte rawByte2;
            if (currentRemaining() >= 8) {
                long j = this.t;
                this.t = 8 + j;
                rawByte = (((long) v3h.s(j)) & 255) | ((((long) v3h.s(1 + j)) & 255) << 8) | ((((long) v3h.s(2 + j)) & 255) << 16) | ((((long) v3h.s(3 + j)) & 255) << 24) | ((((long) v3h.s(4 + j)) & 255) << 32) | ((((long) v3h.s(5 + j)) & 255) << 40) | ((((long) v3h.s(6 + j)) & 255) << 48);
                rawByte2 = v3h.s(j + 7);
            } else {
                rawByte = (((long) readRawByte()) & 255) | ((((long) readRawByte()) & 255) << 8) | ((((long) readRawByte()) & 255) << 16) | ((((long) readRawByte()) & 255) << 24) | ((((long) readRawByte()) & 255) << 32) | ((((long) readRawByte()) & 255) << 40) | ((((long) readRawByte()) & 255) << 48);
                rawByte2 = readRawByte();
            }
            return ((((long) rawByte2) & 255) << 56) | rawByte;
        }

        @Override // defpackage.n42
        public int readRawVarint32() throws IOException {
            int i;
            long j = this.t;
            if (this.w != j) {
                long j2 = j + 1;
                byte bS = v3h.s(j);
                if (bS >= 0) {
                    this.t++;
                    return bS;
                }
                if (this.w - this.t >= 10) {
                    long j3 = 2 + j;
                    int iS = (v3h.s(j2) << 7) ^ bS;
                    if (iS < 0) {
                        i = iS ^ (-128);
                    } else {
                        long j4 = 3 + j;
                        int iS2 = (v3h.s(j3) << 14) ^ iS;
                        if (iS2 >= 0) {
                            i = iS2 ^ 16256;
                        } else {
                            long j5 = 4 + j;
                            int iS3 = iS2 ^ (v3h.s(j4) << 21);
                            if (iS3 < 0) {
                                i = (-2080896) ^ iS3;
                            } else {
                                j4 = 5 + j;
                                byte bS2 = v3h.s(j5);
                                int i2 = (iS3 ^ (bS2 << 28)) ^ 266354560;
                                if (bS2 < 0) {
                                    j5 = 6 + j;
                                    if (v3h.s(j4) < 0) {
                                        j4 = 7 + j;
                                        if (v3h.s(j5) < 0) {
                                            j5 = 8 + j;
                                            if (v3h.s(j4) < 0) {
                                                j4 = 9 + j;
                                                if (v3h.s(j5) < 0) {
                                                    long j6 = j + 10;
                                                    if (v3h.s(j4) >= 0) {
                                                        i = i2;
                                                        j3 = j6;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = i2;
                                }
                                i = i2;
                            }
                            j3 = j5;
                        }
                        j3 = j4;
                    }
                    this.t = j3;
                    return i;
                }
            }
            return (int) f();
        }

        @Override // defpackage.n42
        public long readRawVarint64() throws IOException {
            long j;
            long j2;
            long j3;
            long j4 = this.t;
            if (this.w != j4) {
                long j5 = j4 + 1;
                byte bS = v3h.s(j4);
                if (bS >= 0) {
                    this.t++;
                    return bS;
                }
                if (this.w - this.t >= 10) {
                    long j6 = 2 + j4;
                    int iS = (v3h.s(j5) << 7) ^ bS;
                    if (iS < 0) {
                        j = iS ^ (-128);
                    } else {
                        long j7 = 3 + j4;
                        int iS2 = (v3h.s(j6) << 14) ^ iS;
                        if (iS2 >= 0) {
                            j = iS2 ^ 16256;
                            j6 = j7;
                        } else {
                            long j8 = 4 + j4;
                            int iS3 = iS2 ^ (v3h.s(j7) << 21);
                            if (iS3 < 0) {
                                j = (-2080896) ^ iS3;
                                j6 = j8;
                            } else {
                                long j9 = 5 + j4;
                                long jS = (((long) v3h.s(j8)) << 28) ^ ((long) iS3);
                                if (jS >= 0) {
                                    j3 = 266354560;
                                } else {
                                    long j10 = 6 + j4;
                                    long jS2 = jS ^ (((long) v3h.s(j9)) << 35);
                                    if (jS2 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        j9 = 7 + j4;
                                        jS = jS2 ^ (((long) v3h.s(j10)) << 42);
                                        if (jS >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            j10 = 8 + j4;
                                            jS2 = jS ^ (((long) v3h.s(j9)) << 49);
                                            if (jS2 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                j9 = 9 + j4;
                                                long jS3 = (jS2 ^ (((long) v3h.s(j10)) << 56)) ^ 71499008037633920L;
                                                if (jS3 < 0) {
                                                    long j11 = j4 + 10;
                                                    if (v3h.s(j9) >= 0) {
                                                        j = jS3;
                                                        j6 = j11;
                                                    }
                                                } else {
                                                    j = jS3;
                                                    j6 = j9;
                                                }
                                            }
                                        }
                                    }
                                    j = j2 ^ jS2;
                                    j6 = j10;
                                }
                                j = j3 ^ jS;
                                j6 = j9;
                            }
                        }
                    }
                    this.t = j6;
                    return j;
                }
            }
            return f();
        }

        @Override // defpackage.n42
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // defpackage.n42
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // defpackage.n42
        public int readSInt32() throws IOException {
            return n42.decodeZigZag32(readRawVarint32());
        }

        @Override // defpackage.n42
        public long readSInt64() throws IOException {
            return n42.decodeZigZag64(readRawVarint64());
        }

        @Override // defpackage.n42
        public String readString() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                long j = rawVarint32;
                long j2 = this.w;
                long j3 = this.t;
                if (j <= j2 - j3) {
                    byte[] bArr = new byte[rawVarint32];
                    v3h.m(j3, bArr, 0L, j);
                    String str = new String(bArr, bx7.b);
                    this.t += j;
                    return str;
                }
            }
            if (rawVarint32 > 0 && rawVarint32 <= remaining()) {
                byte[] bArr2 = new byte[rawVarint32];
                readRawBytesTo(bArr2, 0, rawVarint32);
                return new String(bArr2, bx7.b);
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 < 0) {
                throw i18.g();
            }
            throw i18.l();
        }

        @Override // defpackage.n42
        public String readStringRequireUtf8() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                long j = rawVarint32;
                long j2 = this.w;
                long j3 = this.t;
                if (j <= j2 - j3) {
                    String strG = u7h.g(this.k, (int) (j3 - this.u), rawVarint32);
                    this.t += j;
                    return strG;
                }
            }
            if (rawVarint32 >= 0 && rawVarint32 <= remaining()) {
                byte[] bArr = new byte[rawVarint32];
                readRawBytesTo(bArr, 0, rawVarint32);
                return u7h.h(bArr, 0, rawVarint32);
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 <= 0) {
                throw i18.g();
            }
            throw i18.l();
        }

        @Override // defpackage.n42
        public int readTag() throws IOException {
            if (isAtEnd()) {
                this.q = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.q = rawVarint32;
            if (jwh.getTagFieldNumber(rawVarint32) != 0) {
                return this.q;
            }
            throw i18.c();
        }

        @Override // defpackage.n42
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // defpackage.n42
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // defpackage.n42
        @Deprecated
        public void readUnknownGroup(final int fieldNumber, final lca.a builder) throws IOException {
            readGroup(fieldNumber, builder, q75.getEmptyRegistry());
        }

        @Override // defpackage.n42
        public void resetSizeCounter() {
            this.s = (int) ((((long) this.r) + this.t) - this.u);
        }

        @Override // defpackage.n42
        public boolean skipField(final int tag) throws IOException {
            int tagWireType = jwh.getTagWireType(tag);
            if (tagWireType == 0) {
                skipRawVarint();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(jwh.a(jwh.getTagFieldNumber(tag), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw i18.e();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // defpackage.n42
        public void skipRawBytes(final int length) throws IOException {
            if (length < 0 || length > (((long) (this.n - this.r)) - this.t) + this.u) {
                if (length >= 0) {
                    throw i18.l();
                }
                throw i18.g();
            }
            while (length > 0) {
                if (currentRemaining() == 0) {
                    getNextByteBuffer();
                }
                int iMin = Math.min(length, (int) currentRemaining());
                length -= iMin;
                this.t += (long) iMin;
            }
        }

        private c(Iterable<ByteBuffer> inputBufs, int size, boolean immutableFlag) {
            super();
            this.p = Integer.MAX_VALUE;
            this.n = size;
            this.i = inputBufs;
            this.j = inputBufs.iterator();
            this.l = immutableFlag;
            this.r = 0;
            this.s = 0;
            if (size != 0) {
                tryGetNextByteBuffer();
                return;
            }
            this.k = bx7.f;
            this.t = 0L;
            this.u = 0L;
            this.w = 0L;
            this.v = 0L;
        }

        @Override // defpackage.n42
        public <T extends lca> T readGroup(final int fieldNumber, final z0c<T> parser, final q75 extensionRegistry) throws IOException {
            checkRecursionLimit();
            this.a++;
            T partialFrom = parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(jwh.a(fieldNumber, 4));
            this.a--;
            return partialFrom;
        }

        @Override // defpackage.n42
        public boolean skipField(final int tag, final r42 output) throws IOException {
            int tagWireType = jwh.getTagWireType(tag);
            if (tagWireType == 0) {
                long int64 = readInt64();
                output.writeUInt32NoTag(tag);
                output.writeUInt64NoTag(int64);
                return true;
            }
            if (tagWireType == 1) {
                long rawLittleEndian64 = readRawLittleEndian64();
                output.writeUInt32NoTag(tag);
                output.writeFixed64NoTag(rawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                vi1 bytes = readBytes();
                output.writeUInt32NoTag(tag);
                output.writeBytesNoTag(bytes);
                return true;
            }
            if (tagWireType == 3) {
                output.writeUInt32NoTag(tag);
                skipMessage(output);
                int iA = jwh.a(jwh.getTagFieldNumber(tag), 4);
                checkLastTagWas(iA);
                output.writeUInt32NoTag(iA);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int rawLittleEndian32 = readRawLittleEndian32();
                output.writeUInt32NoTag(tag);
                output.writeFixed32NoTag(rawLittleEndian32);
                return true;
            }
            throw i18.e();
        }

        @Override // defpackage.n42
        public <T extends lca> T readMessage(final z0c<T> parser, final q75 extensionRegistry) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.a++;
            T partialFrom = parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(0);
            this.a--;
            if (getBytesUntilLimit() == 0) {
                popLimit(iPushLimit);
                return partialFrom;
            }
            throw i18.l();
        }
    }

    public static final class d extends n42 {
        public final InputStream i;
        public final byte[] j;
        public int k;
        public int l;
        public int m;
        public int n;
        public int o;
        public int p;
        public a q;

        public interface a {
            void onRefill();
        }

        public class b implements a {
            public int a;
            public ByteArrayOutputStream b;

            private b() {
                this.a = d.this.m;
            }

            public ByteBuffer a() {
                ByteArrayOutputStream byteArrayOutputStream = this.b;
                if (byteArrayOutputStream == null) {
                    return ByteBuffer.wrap(d.this.j, this.a, d.this.m - this.a);
                }
                byteArrayOutputStream.write(d.this.j, this.a, d.this.m);
                return ByteBuffer.wrap(this.b.toByteArray());
            }

            @Override // n42.d.a
            public void onRefill() {
                if (this.b == null) {
                    this.b = new ByteArrayOutputStream();
                }
                this.b.write(d.this.j, this.a, d.this.m - this.a);
                this.a = 0;
            }
        }

        private static int available(InputStream input) throws IOException {
            try {
                return input.available();
            } catch (i18 e) {
                e.j();
                throw e;
            }
        }

        private static int read(InputStream input, byte[] data, int offset, int length) throws IOException {
            try {
                return input.read(data, offset, length);
            } catch (i18 e) {
                e.j();
                throw e;
            }
        }

        private vi1 readBytesSlowPath(final int size) throws IOException {
            byte[] rawBytesSlowPathOneChunk = readRawBytesSlowPathOneChunk(size);
            if (rawBytesSlowPathOneChunk != null) {
                return vi1.copyFrom(rawBytesSlowPathOneChunk);
            }
            int i = this.m;
            int i2 = this.k;
            int length = i2 - i;
            this.o += i2;
            this.m = 0;
            this.k = 0;
            List<byte[]> rawBytesSlowPathRemainingChunks = readRawBytesSlowPathRemainingChunks(size - length);
            byte[] bArr = new byte[size];
            System.arraycopy(this.j, i, bArr, 0, length);
            for (byte[] bArr2 : rawBytesSlowPathRemainingChunks) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return vi1.n(bArr);
        }

        private byte[] readRawBytesSlowPath(final int size, boolean ensureNoLeakedReferences) throws IOException {
            byte[] rawBytesSlowPathOneChunk = readRawBytesSlowPathOneChunk(size);
            if (rawBytesSlowPathOneChunk != null) {
                return ensureNoLeakedReferences ? (byte[]) rawBytesSlowPathOneChunk.clone() : rawBytesSlowPathOneChunk;
            }
            int i = this.m;
            int i2 = this.k;
            int length = i2 - i;
            this.o += i2;
            this.m = 0;
            this.k = 0;
            List<byte[]> rawBytesSlowPathRemainingChunks = readRawBytesSlowPathRemainingChunks(size - length);
            byte[] bArr = new byte[size];
            System.arraycopy(this.j, i, bArr, 0, length);
            for (byte[] bArr2 : rawBytesSlowPathRemainingChunks) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] readRawBytesSlowPathOneChunk(final int size) throws IOException {
            if (size == 0) {
                return bx7.e;
            }
            if (size < 0) {
                throw i18.g();
            }
            int i = this.o;
            int i2 = this.m;
            int i3 = i + i2 + size;
            if (i3 - this.c > 0) {
                throw i18.k();
            }
            int i4 = this.p;
            if (i3 > i4) {
                skipRawBytes((i4 - i) - i2);
                throw i18.l();
            }
            int i5 = this.k - i2;
            int i6 = size - i5;
            if (i6 >= 4096 && i6 > available(this.i)) {
                return null;
            }
            byte[] bArr = new byte[size];
            System.arraycopy(this.j, this.m, bArr, 0, i5);
            this.o += this.k;
            this.m = 0;
            this.k = 0;
            while (i5 < size) {
                int i7 = read(this.i, bArr, i5, size - i5);
                if (i7 == -1) {
                    throw i18.l();
                }
                this.o += i7;
                i5 += i7;
            }
            return bArr;
        }

        private List<byte[]> readRawBytesSlowPathRemainingChunks(int sizeLeft) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (sizeLeft > 0) {
                int iMin = Math.min(sizeLeft, 4096);
                byte[] bArr = new byte[iMin];
                int i = 0;
                while (i < iMin) {
                    int i2 = this.i.read(bArr, i, iMin - i);
                    if (i2 == -1) {
                        throw i18.l();
                    }
                    this.o += i2;
                    i += i2;
                }
                sizeLeft -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void recomputeBufferSizeAfterLimit() {
            int i = this.k + this.l;
            this.k = i;
            int i2 = this.o + i;
            int i3 = this.p;
            if (i2 <= i3) {
                this.l = 0;
                return;
            }
            int i4 = i2 - i3;
            this.l = i4;
            this.k = i - i4;
        }

        private void refillBuffer(int n) throws IOException {
            if (tryRefillBuffer(n)) {
                return;
            }
            if (n <= (this.c - this.o) - this.m) {
                throw i18.l();
            }
            throw i18.k();
        }

        private static long skip(InputStream input, long length) throws IOException {
            try {
                return input.skip(length);
            } catch (i18 e) {
                e.j();
                throw e;
            }
        }

        private void skipRawBytesSlowPath(final int size) throws IOException {
            if (size < 0) {
                throw i18.g();
            }
            int i = this.o;
            int i2 = this.m;
            int i3 = i + i2 + size;
            int i4 = this.p;
            if (i3 > i4) {
                skipRawBytes((i4 - i) - i2);
                throw i18.l();
            }
            int i5 = 0;
            if (this.q == null) {
                this.o = i + i2;
                int i6 = this.k - i2;
                this.k = 0;
                this.m = 0;
                i5 = i6;
                while (i5 < size) {
                    try {
                        long j = size - i5;
                        long jSkip = skip(this.i, j);
                        if (jSkip < 0 || jSkip > j) {
                            throw new IllegalStateException(this.i.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                        }
                        if (jSkip == 0) {
                            break;
                        } else {
                            i5 += (int) jSkip;
                        }
                    } catch (Throwable th) {
                        this.o += i5;
                        recomputeBufferSizeAfterLimit();
                        throw th;
                    }
                }
                this.o += i5;
                recomputeBufferSizeAfterLimit();
            }
            if (i5 >= size) {
                return;
            }
            int i7 = this.k;
            int i8 = i7 - this.m;
            this.m = i7;
            refillBuffer(1);
            while (true) {
                int i9 = size - i8;
                int i10 = this.k;
                if (i9 <= i10) {
                    this.m = i9;
                    return;
                } else {
                    i8 += i10;
                    this.m = i10;
                    refillBuffer(1);
                }
            }
        }

        private void skipRawVarint() throws IOException {
            if (this.k - this.m >= 10) {
                skipRawVarintFastPath();
            } else {
                skipRawVarintSlowPath();
            }
        }

        private void skipRawVarintFastPath() throws IOException {
            for (int i = 0; i < 10; i++) {
                byte[] bArr = this.j;
                int i2 = this.m;
                this.m = i2 + 1;
                if (bArr[i2] >= 0) {
                    return;
                }
            }
            throw i18.f();
        }

        private void skipRawVarintSlowPath() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw i18.f();
        }

        private boolean tryRefillBuffer(int n) throws IOException {
            int i = this.m;
            if (i + n <= this.k) {
                throw new IllegalStateException("refillBuffer() called when " + n + " bytes were already available in buffer");
            }
            int i2 = this.c;
            int i3 = this.o;
            if (n > (i2 - i3) - i || i3 + i + n > this.p) {
                return false;
            }
            a aVar = this.q;
            if (aVar != null) {
                aVar.onRefill();
            }
            int i4 = this.m;
            if (i4 > 0) {
                int i5 = this.k;
                if (i5 > i4) {
                    byte[] bArr = this.j;
                    System.arraycopy(bArr, i4, bArr, 0, i5 - i4);
                }
                this.o += i4;
                this.k -= i4;
                this.m = 0;
            }
            InputStream inputStream = this.i;
            byte[] bArr2 = this.j;
            int i6 = this.k;
            int i7 = read(inputStream, bArr2, i6, Math.min(bArr2.length - i6, (this.c - this.o) - i6));
            if (i7 == 0 || i7 < -1 || i7 > this.j.length) {
                throw new IllegalStateException(this.i.getClass() + "#read(byte[]) returned invalid result: " + i7 + "\nThe InputStream implementation is buggy.");
            }
            if (i7 <= 0) {
                return false;
            }
            this.k += i7;
            recomputeBufferSizeAfterLimit();
            if (this.k >= n) {
                return true;
            }
            return tryRefillBuffer(n);
        }

        @Override // defpackage.n42
        public void checkLastTagWas(final int value) throws i18 {
            if (this.n != value) {
                throw i18.b();
            }
        }

        @Override // defpackage.n42
        public void enableAliasing(boolean enabled) {
        }

        @Override // defpackage.n42
        public long f() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte rawByte = readRawByte();
                j |= ((long) (rawByte & 127)) << i;
                if ((rawByte & 128) == 0) {
                    return j;
                }
            }
            throw i18.f();
        }

        @Override // defpackage.n42
        public int getBytesUntilLimit() {
            int i = this.p;
            if (i == Integer.MAX_VALUE) {
                return -1;
            }
            return i - (this.o + this.m);
        }

        @Override // defpackage.n42
        public int getLastTag() {
            return this.n;
        }

        @Override // defpackage.n42
        public int getTotalBytesRead() {
            return this.o + this.m;
        }

        @Override // defpackage.n42
        public boolean isAtEnd() throws IOException {
            return this.m == this.k && !tryRefillBuffer(1);
        }

        @Override // defpackage.n42
        public void popLimit(final int oldLimit) {
            this.p = oldLimit;
            recomputeBufferSizeAfterLimit();
        }

        @Override // defpackage.n42
        public int pushLimit(int byteLimit) throws i18 {
            if (byteLimit < 0) {
                throw i18.g();
            }
            int i = byteLimit + this.o + this.m;
            if (i < 0) {
                throw i18.h();
            }
            int i2 = this.p;
            if (i > i2) {
                throw i18.l();
            }
            this.p = i;
            recomputeBufferSizeAfterLimit();
            return i2;
        }

        @Override // defpackage.n42
        public boolean readBool() throws IOException {
            return readRawVarint64() != 0;
        }

        @Override // defpackage.n42
        public byte[] readByteArray() throws IOException {
            int rawVarint32 = readRawVarint32();
            int i = this.k;
            int i2 = this.m;
            if (rawVarint32 > i - i2 || rawVarint32 <= 0) {
                if (rawVarint32 >= 0) {
                    return readRawBytesSlowPath(rawVarint32, false);
                }
                throw i18.g();
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(this.j, i2, i2 + rawVarint32);
            this.m += rawVarint32;
            return bArrCopyOfRange;
        }

        @Override // defpackage.n42
        public ByteBuffer readByteBuffer() throws IOException {
            int rawVarint32 = readRawVarint32();
            int i = this.k;
            int i2 = this.m;
            if (rawVarint32 <= i - i2 && rawVarint32 > 0) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(Arrays.copyOfRange(this.j, i2, i2 + rawVarint32));
                this.m += rawVarint32;
                return byteBufferWrap;
            }
            if (rawVarint32 == 0) {
                return bx7.f;
            }
            if (rawVarint32 >= 0) {
                return ByteBuffer.wrap(readRawBytesSlowPath(rawVarint32, true));
            }
            throw i18.g();
        }

        @Override // defpackage.n42
        public vi1 readBytes() throws IOException {
            int rawVarint32 = readRawVarint32();
            int i = this.k;
            int i2 = this.m;
            if (rawVarint32 <= i - i2 && rawVarint32 > 0) {
                vi1 vi1VarCopyFrom = vi1.copyFrom(this.j, i2, rawVarint32);
                this.m += rawVarint32;
                return vi1VarCopyFrom;
            }
            if (rawVarint32 == 0) {
                return vi1.e;
            }
            if (rawVarint32 >= 0) {
                return readBytesSlowPath(rawVarint32);
            }
            throw i18.g();
        }

        @Override // defpackage.n42
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // defpackage.n42
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // defpackage.n42
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // defpackage.n42
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // defpackage.n42
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // defpackage.n42
        public void readGroup(final int fieldNumber, final lca.a builder, final q75 extensionRegistry) throws IOException {
            checkRecursionLimit();
            this.a++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(jwh.a(fieldNumber, 4));
            this.a--;
        }

        @Override // defpackage.n42
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // defpackage.n42
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // defpackage.n42
        public void readMessage(final lca.a builder, final q75 extensionRegistry) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.a++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(0);
            this.a--;
            if (getBytesUntilLimit() != 0) {
                throw i18.l();
            }
            popLimit(iPushLimit);
        }

        @Override // defpackage.n42
        public byte readRawByte() throws IOException {
            if (this.m == this.k) {
                refillBuffer(1);
            }
            byte[] bArr = this.j;
            int i = this.m;
            this.m = i + 1;
            return bArr[i];
        }

        @Override // defpackage.n42
        public byte[] readRawBytes(final int size) throws IOException {
            int i = this.m;
            if (size > this.k - i || size <= 0) {
                return readRawBytesSlowPath(size, false);
            }
            int i2 = size + i;
            this.m = i2;
            return Arrays.copyOfRange(this.j, i, i2);
        }

        @Override // defpackage.n42
        public int readRawLittleEndian32() throws IOException {
            int i = this.m;
            if (this.k - i < 4) {
                refillBuffer(4);
                i = this.m;
            }
            byte[] bArr = this.j;
            this.m = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        @Override // defpackage.n42
        public long readRawLittleEndian64() throws IOException {
            int i = this.m;
            if (this.k - i < 8) {
                refillBuffer(8);
                i = this.m;
            }
            byte[] bArr = this.j;
            this.m = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        @Override // defpackage.n42
        public int readRawVarint32() throws IOException {
            int i;
            int i2 = this.m;
            int i3 = this.k;
            if (i3 != i2) {
                byte[] bArr = this.j;
                int i4 = i2 + 1;
                byte b2 = bArr[i2];
                if (b2 >= 0) {
                    this.m = i4;
                    return b2;
                }
                if (i3 - i4 >= 9) {
                    int i5 = i2 + 2;
                    int i6 = (bArr[i4] << 7) ^ b2;
                    if (i6 < 0) {
                        i = i6 ^ (-128);
                    } else {
                        int i7 = i2 + 3;
                        int i8 = (bArr[i5] << 14) ^ i6;
                        if (i8 >= 0) {
                            i = i8 ^ 16256;
                        } else {
                            int i9 = i2 + 4;
                            int i10 = i8 ^ (bArr[i7] << 21);
                            if (i10 < 0) {
                                i = (-2080896) ^ i10;
                            } else {
                                i7 = i2 + 5;
                                byte b3 = bArr[i9];
                                int i11 = (i10 ^ (b3 << 28)) ^ 266354560;
                                if (b3 < 0) {
                                    i9 = i2 + 6;
                                    if (bArr[i7] < 0) {
                                        i7 = i2 + 7;
                                        if (bArr[i9] < 0) {
                                            i9 = i2 + 8;
                                            if (bArr[i7] < 0) {
                                                i7 = i2 + 9;
                                                if (bArr[i9] < 0) {
                                                    int i12 = i2 + 10;
                                                    if (bArr[i7] >= 0) {
                                                        i5 = i12;
                                                        i = i11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = i11;
                                }
                                i = i11;
                            }
                            i5 = i9;
                        }
                        i5 = i7;
                    }
                    this.m = i5;
                    return i;
                }
            }
            return (int) f();
        }

        @Override // defpackage.n42
        public long readRawVarint64() throws IOException {
            long j;
            long j2;
            long j3;
            int i = this.m;
            int i2 = this.k;
            if (i2 != i) {
                byte[] bArr = this.j;
                int i3 = i + 1;
                byte b2 = bArr[i];
                if (b2 >= 0) {
                    this.m = i3;
                    return b2;
                }
                if (i2 - i3 >= 9) {
                    int i4 = i + 2;
                    int i5 = (bArr[i3] << 7) ^ b2;
                    if (i5 < 0) {
                        j = i5 ^ (-128);
                    } else {
                        int i6 = i + 3;
                        int i7 = (bArr[i4] << 14) ^ i5;
                        if (i7 >= 0) {
                            j = i7 ^ 16256;
                            i4 = i6;
                        } else {
                            int i8 = i + 4;
                            int i9 = i7 ^ (bArr[i6] << 21);
                            if (i9 < 0) {
                                long j4 = (-2080896) ^ i9;
                                i4 = i8;
                                j = j4;
                            } else {
                                long j5 = i9;
                                i4 = i + 5;
                                long j6 = j5 ^ (((long) bArr[i8]) << 28);
                                if (j6 >= 0) {
                                    j3 = 266354560;
                                } else {
                                    int i10 = i + 6;
                                    long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                    if (j7 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        i4 = i + 7;
                                        j6 = j7 ^ (((long) bArr[i10]) << 42);
                                        if (j6 >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            i10 = i + 8;
                                            j7 = j6 ^ (((long) bArr[i4]) << 49);
                                            if (j7 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                i4 = i + 9;
                                                long j8 = (j7 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                                if (j8 < 0) {
                                                    int i11 = i + 10;
                                                    if (bArr[i4] >= 0) {
                                                        i4 = i11;
                                                    }
                                                }
                                                j = j8;
                                            }
                                        }
                                    }
                                    j = j7 ^ j2;
                                    i4 = i10;
                                }
                                j = j6 ^ j3;
                            }
                        }
                    }
                    this.m = i4;
                    return j;
                }
            }
            return f();
        }

        @Override // defpackage.n42
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // defpackage.n42
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // defpackage.n42
        public int readSInt32() throws IOException {
            return n42.decodeZigZag32(readRawVarint32());
        }

        @Override // defpackage.n42
        public long readSInt64() throws IOException {
            return n42.decodeZigZag64(readRawVarint64());
        }

        @Override // defpackage.n42
        public String readString() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i = this.k;
                int i2 = this.m;
                if (rawVarint32 <= i - i2) {
                    String str = new String(this.j, i2, rawVarint32, bx7.b);
                    this.m += rawVarint32;
                    return str;
                }
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 < 0) {
                throw i18.g();
            }
            if (rawVarint32 > this.k) {
                return new String(readRawBytesSlowPath(rawVarint32, false), bx7.b);
            }
            refillBuffer(rawVarint32);
            String str2 = new String(this.j, this.m, rawVarint32, bx7.b);
            this.m += rawVarint32;
            return str2;
        }

        @Override // defpackage.n42
        public String readStringRequireUtf8() throws IOException {
            byte[] rawBytesSlowPath;
            int rawVarint32 = readRawVarint32();
            int i = this.m;
            int i2 = this.k;
            if (rawVarint32 <= i2 - i && rawVarint32 > 0) {
                rawBytesSlowPath = this.j;
                this.m = i + rawVarint32;
            } else {
                if (rawVarint32 == 0) {
                    return "";
                }
                if (rawVarint32 < 0) {
                    throw i18.g();
                }
                i = 0;
                if (rawVarint32 <= i2) {
                    refillBuffer(rawVarint32);
                    rawBytesSlowPath = this.j;
                    this.m = rawVarint32;
                } else {
                    rawBytesSlowPath = readRawBytesSlowPath(rawVarint32, false);
                }
            }
            return u7h.h(rawBytesSlowPath, i, rawVarint32);
        }

        @Override // defpackage.n42
        public int readTag() throws IOException {
            if (isAtEnd()) {
                this.n = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.n = rawVarint32;
            if (jwh.getTagFieldNumber(rawVarint32) != 0) {
                return this.n;
            }
            throw i18.c();
        }

        @Override // defpackage.n42
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // defpackage.n42
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // defpackage.n42
        @Deprecated
        public void readUnknownGroup(final int fieldNumber, final lca.a builder) throws IOException {
            readGroup(fieldNumber, builder, q75.getEmptyRegistry());
        }

        @Override // defpackage.n42
        public void resetSizeCounter() {
            this.o = -this.m;
        }

        @Override // defpackage.n42
        public boolean skipField(final int tag) throws IOException {
            int tagWireType = jwh.getTagWireType(tag);
            if (tagWireType == 0) {
                skipRawVarint();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(jwh.a(jwh.getTagFieldNumber(tag), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw i18.e();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // defpackage.n42
        public void skipRawBytes(final int size) throws IOException {
            int i = this.k;
            int i2 = this.m;
            if (size > i - i2 || size < 0) {
                skipRawBytesSlowPath(size);
            } else {
                this.m = i2 + size;
            }
        }

        private d(final InputStream input, int bufferSize) {
            super();
            this.p = Integer.MAX_VALUE;
            this.q = null;
            bx7.b(input, "input");
            this.i = input;
            this.j = new byte[bufferSize];
            this.k = 0;
            this.m = 0;
            this.o = 0;
        }

        @Override // defpackage.n42
        public <T extends lca> T readGroup(final int fieldNumber, final z0c<T> parser, final q75 extensionRegistry) throws IOException {
            checkRecursionLimit();
            this.a++;
            T partialFrom = parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(jwh.a(fieldNumber, 4));
            this.a--;
            return partialFrom;
        }

        @Override // defpackage.n42
        public boolean skipField(final int tag, final r42 output) throws IOException {
            int tagWireType = jwh.getTagWireType(tag);
            if (tagWireType == 0) {
                long int64 = readInt64();
                output.writeUInt32NoTag(tag);
                output.writeUInt64NoTag(int64);
                return true;
            }
            if (tagWireType == 1) {
                long rawLittleEndian64 = readRawLittleEndian64();
                output.writeUInt32NoTag(tag);
                output.writeFixed64NoTag(rawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                vi1 bytes = readBytes();
                output.writeUInt32NoTag(tag);
                output.writeBytesNoTag(bytes);
                return true;
            }
            if (tagWireType == 3) {
                output.writeUInt32NoTag(tag);
                skipMessage(output);
                int iA = jwh.a(jwh.getTagFieldNumber(tag), 4);
                checkLastTagWas(iA);
                output.writeUInt32NoTag(iA);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int rawLittleEndian32 = readRawLittleEndian32();
                output.writeUInt32NoTag(tag);
                output.writeFixed32NoTag(rawLittleEndian32);
                return true;
            }
            throw i18.e();
        }

        @Override // defpackage.n42
        public <T extends lca> T readMessage(final z0c<T> parser, final q75 extensionRegistry) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.a++;
            T partialFrom = parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(0);
            this.a--;
            if (getBytesUntilLimit() == 0) {
                popLimit(iPushLimit);
                return partialFrom;
            }
            throw i18.l();
        }
    }

    public static final class e extends n42 {
        public final ByteBuffer i;
        public final boolean j;
        public final long k;
        public long l;
        public long m;
        public long n;
        public int o;
        public int p;
        public boolean q;
        public int r;

        private int bufferPos(long pos) {
            return (int) (pos - this.k);
        }

        public static boolean i() {
            return v3h.K();
        }

        private void recomputeBufferSizeAfterLimit() {
            long j = this.l + ((long) this.o);
            this.l = j;
            int i = (int) (j - this.n);
            int i2 = this.r;
            if (i <= i2) {
                this.o = 0;
                return;
            }
            int i3 = i - i2;
            this.o = i3;
            this.l = j - ((long) i3);
        }

        private int remaining() {
            return (int) (this.l - this.m);
        }

        private void skipRawVarint() throws IOException {
            if (remaining() >= 10) {
                skipRawVarintFastPath();
            } else {
                skipRawVarintSlowPath();
            }
        }

        private void skipRawVarintFastPath() throws IOException {
            for (int i = 0; i < 10; i++) {
                long j = this.m;
                this.m = 1 + j;
                if (v3h.s(j) >= 0) {
                    return;
                }
            }
            throw i18.f();
        }

        private void skipRawVarintSlowPath() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw i18.f();
        }

        private ByteBuffer slice(long begin, long end) throws IOException {
            int iPosition = this.i.position();
            int iLimit = this.i.limit();
            ByteBuffer byteBuffer = this.i;
            try {
                try {
                    byteBuffer.position(bufferPos(begin));
                    byteBuffer.limit(bufferPos(end));
                    ByteBuffer byteBufferSlice = this.i.slice();
                    byteBuffer.position(iPosition);
                    byteBuffer.limit(iLimit);
                    return byteBufferSlice;
                } catch (IllegalArgumentException e) {
                    i18 i18VarL = i18.l();
                    i18VarL.initCause(e);
                    throw i18VarL;
                }
            } catch (Throwable th) {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
                throw th;
            }
        }

        @Override // defpackage.n42
        public void checkLastTagWas(final int value) throws i18 {
            if (this.p != value) {
                throw i18.b();
            }
        }

        @Override // defpackage.n42
        public void enableAliasing(boolean enabled) {
            this.q = enabled;
        }

        @Override // defpackage.n42
        public long f() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte rawByte = readRawByte();
                j |= ((long) (rawByte & 127)) << i;
                if ((rawByte & 128) == 0) {
                    return j;
                }
            }
            throw i18.f();
        }

        @Override // defpackage.n42
        public int getBytesUntilLimit() {
            int i = this.r;
            if (i == Integer.MAX_VALUE) {
                return -1;
            }
            return i - getTotalBytesRead();
        }

        @Override // defpackage.n42
        public int getLastTag() {
            return this.p;
        }

        @Override // defpackage.n42
        public int getTotalBytesRead() {
            return (int) (this.m - this.n);
        }

        @Override // defpackage.n42
        public boolean isAtEnd() throws IOException {
            return this.m == this.l;
        }

        @Override // defpackage.n42
        public void popLimit(final int oldLimit) {
            this.r = oldLimit;
            recomputeBufferSizeAfterLimit();
        }

        @Override // defpackage.n42
        public int pushLimit(int byteLimit) throws i18 {
            if (byteLimit < 0) {
                throw i18.g();
            }
            int totalBytesRead = byteLimit + getTotalBytesRead();
            int i = this.r;
            if (totalBytesRead > i) {
                throw i18.l();
            }
            this.r = totalBytesRead;
            recomputeBufferSizeAfterLimit();
            return i;
        }

        @Override // defpackage.n42
        public boolean readBool() throws IOException {
            return readRawVarint64() != 0;
        }

        @Override // defpackage.n42
        public byte[] readByteArray() throws IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // defpackage.n42
        public ByteBuffer readByteBuffer() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 <= 0 || rawVarint32 > remaining()) {
                if (rawVarint32 == 0) {
                    return bx7.f;
                }
                if (rawVarint32 < 0) {
                    throw i18.g();
                }
                throw i18.l();
            }
            if (this.j || !this.q) {
                byte[] bArr = new byte[rawVarint32];
                long j = rawVarint32;
                v3h.m(this.m, bArr, 0L, j);
                this.m += j;
                return ByteBuffer.wrap(bArr);
            }
            long j2 = this.m;
            long j3 = rawVarint32;
            ByteBuffer byteBufferSlice = slice(j2, j2 + j3);
            this.m += j3;
            return byteBufferSlice;
        }

        @Override // defpackage.n42
        public vi1 readBytes() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 <= 0 || rawVarint32 > remaining()) {
                if (rawVarint32 == 0) {
                    return vi1.e;
                }
                if (rawVarint32 < 0) {
                    throw i18.g();
                }
                throw i18.l();
            }
            if (this.j && this.q) {
                long j = this.m;
                long j2 = rawVarint32;
                ByteBuffer byteBufferSlice = slice(j, j + j2);
                this.m += j2;
                return vi1.m(byteBufferSlice);
            }
            byte[] bArr = new byte[rawVarint32];
            long j3 = rawVarint32;
            v3h.m(this.m, bArr, 0L, j3);
            this.m += j3;
            return vi1.n(bArr);
        }

        @Override // defpackage.n42
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // defpackage.n42
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // defpackage.n42
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // defpackage.n42
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // defpackage.n42
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // defpackage.n42
        public void readGroup(final int fieldNumber, final lca.a builder, final q75 extensionRegistry) throws IOException {
            checkRecursionLimit();
            this.a++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(jwh.a(fieldNumber, 4));
            this.a--;
        }

        @Override // defpackage.n42
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // defpackage.n42
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // defpackage.n42
        public void readMessage(final lca.a builder, final q75 extensionRegistry) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.a++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(0);
            this.a--;
            if (getBytesUntilLimit() != 0) {
                throw i18.l();
            }
            popLimit(iPushLimit);
        }

        @Override // defpackage.n42
        public byte readRawByte() throws IOException {
            long j = this.m;
            if (j == this.l) {
                throw i18.l();
            }
            this.m = 1 + j;
            return v3h.s(j);
        }

        @Override // defpackage.n42
        public byte[] readRawBytes(final int length) throws IOException {
            if (length < 0 || length > remaining()) {
                if (length > 0) {
                    throw i18.l();
                }
                if (length == 0) {
                    return bx7.e;
                }
                throw i18.g();
            }
            byte[] bArr = new byte[length];
            long j = this.m;
            long j2 = length;
            slice(j, j + j2).get(bArr);
            this.m += j2;
            return bArr;
        }

        @Override // defpackage.n42
        public int readRawLittleEndian32() throws IOException {
            long j = this.m;
            if (this.l - j < 4) {
                throw i18.l();
            }
            this.m = 4 + j;
            return ((v3h.s(j + 3) & 255) << 24) | (v3h.s(j) & 255) | ((v3h.s(1 + j) & 255) << 8) | ((v3h.s(2 + j) & 255) << 16);
        }

        @Override // defpackage.n42
        public long readRawLittleEndian64() throws IOException {
            long j = this.m;
            if (this.l - j < 8) {
                throw i18.l();
            }
            this.m = 8 + j;
            return ((((long) v3h.s(j + 7)) & 255) << 56) | (((long) v3h.s(j)) & 255) | ((((long) v3h.s(1 + j)) & 255) << 8) | ((((long) v3h.s(2 + j)) & 255) << 16) | ((((long) v3h.s(3 + j)) & 255) << 24) | ((((long) v3h.s(4 + j)) & 255) << 32) | ((((long) v3h.s(5 + j)) & 255) << 40) | ((((long) v3h.s(6 + j)) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (defpackage.v3h.s(r3) < 0) goto L34;
         */
        @Override // defpackage.n42
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int readRawVarint32() throws java.io.IOException {
            /*
                r9 = this;
                long r0 = r9.m
                long r2 = r9.l
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto La
                goto L8e
            La:
                r2 = 1
                long r2 = r2 + r0
                byte r4 = defpackage.v3h.s(r0)
                if (r4 < 0) goto L16
                r9.m = r2
                return r4
            L16:
                long r5 = r9.l
                long r5 = r5 - r2
                r7 = 9
                int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r5 >= 0) goto L21
                goto L8e
            L21:
                r5 = 2
                long r5 = r5 + r0
                byte r2 = defpackage.v3h.s(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L31
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L98
            L31:
                r3 = 3
                long r3 = r3 + r0
                byte r5 = defpackage.v3h.s(r5)
                int r5 = r5 << 14
                r2 = r2 ^ r5
                if (r2 < 0) goto L41
                r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
            L3f:
                r5 = r3
                goto L98
            L41:
                r5 = 4
                long r5 = r5 + r0
                byte r3 = defpackage.v3h.s(r3)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L52
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L98
            L52:
                r3 = 5
                long r3 = r3 + r0
                byte r5 = defpackage.v3h.s(r5)
                int r6 = r5 << 28
                r2 = r2 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r2 = r2 ^ r6
                if (r5 >= 0) goto L96
                r5 = 6
                long r5 = r5 + r0
                byte r3 = defpackage.v3h.s(r3)
                if (r3 >= 0) goto L94
                r3 = 7
                long r3 = r3 + r0
                byte r5 = defpackage.v3h.s(r5)
                if (r5 >= 0) goto L96
                r5 = 8
                long r5 = r5 + r0
                byte r3 = defpackage.v3h.s(r3)
                if (r3 >= 0) goto L94
                long r3 = r0 + r7
                byte r5 = defpackage.v3h.s(r5)
                if (r5 >= 0) goto L96
                r5 = 10
                long r5 = r5 + r0
                byte r0 = defpackage.v3h.s(r3)
                if (r0 >= 0) goto L94
            L8e:
                long r0 = r9.f()
                int r0 = (int) r0
                return r0
            L94:
                r0 = r2
                goto L98
            L96:
                r0 = r2
                goto L3f
            L98:
                r9.m = r5
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: n42.e.readRawVarint32():int");
        }

        @Override // defpackage.n42
        public long readRawVarint64() throws IOException {
            long j;
            long j2;
            long j3;
            int i;
            long j4 = this.m;
            if (this.l != j4) {
                long j5 = 1 + j4;
                byte bS = v3h.s(j4);
                if (bS >= 0) {
                    this.m = j5;
                    return bS;
                }
                if (this.l - j5 >= 9) {
                    long j6 = 2 + j4;
                    int iS = (v3h.s(j5) << 7) ^ bS;
                    if (iS >= 0) {
                        long j7 = 3 + j4;
                        int iS2 = iS ^ (v3h.s(j6) << 14);
                        if (iS2 >= 0) {
                            j = iS2 ^ 16256;
                            j6 = j7;
                        } else {
                            j6 = 4 + j4;
                            int iS3 = iS2 ^ (v3h.s(j7) << 21);
                            if (iS3 < 0) {
                                i = (-2080896) ^ iS3;
                            } else {
                                long j8 = 5 + j4;
                                long jS = ((long) iS3) ^ (((long) v3h.s(j6)) << 28);
                                if (jS >= 0) {
                                    j3 = 266354560;
                                } else {
                                    long j9 = 6 + j4;
                                    long jS2 = jS ^ (((long) v3h.s(j8)) << 35);
                                    if (jS2 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        j8 = 7 + j4;
                                        jS = jS2 ^ (((long) v3h.s(j9)) << 42);
                                        if (jS >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            j9 = 8 + j4;
                                            jS2 = jS ^ (((long) v3h.s(j8)) << 49);
                                            if (jS2 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                long j10 = j4 + 9;
                                                long jS3 = (jS2 ^ (((long) v3h.s(j9)) << 56)) ^ 71499008037633920L;
                                                if (jS3 < 0) {
                                                    long j11 = j4 + 10;
                                                    if (v3h.s(j10) >= 0) {
                                                        j6 = j11;
                                                        j = jS3;
                                                    }
                                                } else {
                                                    j = jS3;
                                                    j6 = j10;
                                                }
                                            }
                                        }
                                    }
                                    j = j2 ^ jS2;
                                    j6 = j9;
                                }
                                j = j3 ^ jS;
                                j6 = j8;
                            }
                        }
                        this.m = j6;
                        return j;
                    }
                    i = iS ^ (-128);
                    j = i;
                    this.m = j6;
                    return j;
                }
            }
            return f();
        }

        @Override // defpackage.n42
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // defpackage.n42
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // defpackage.n42
        public int readSInt32() throws IOException {
            return n42.decodeZigZag32(readRawVarint32());
        }

        @Override // defpackage.n42
        public long readSInt64() throws IOException {
            return n42.decodeZigZag64(readRawVarint64());
        }

        @Override // defpackage.n42
        public String readString() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 <= 0 || rawVarint32 > remaining()) {
                if (rawVarint32 == 0) {
                    return "";
                }
                if (rawVarint32 < 0) {
                    throw i18.g();
                }
                throw i18.l();
            }
            byte[] bArr = new byte[rawVarint32];
            long j = rawVarint32;
            v3h.m(this.m, bArr, 0L, j);
            String str = new String(bArr, bx7.b);
            this.m += j;
            return str;
        }

        @Override // defpackage.n42
        public String readStringRequireUtf8() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0 && rawVarint32 <= remaining()) {
                String strG = u7h.g(this.i, bufferPos(this.m), rawVarint32);
                this.m += (long) rawVarint32;
                return strG;
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 <= 0) {
                throw i18.g();
            }
            throw i18.l();
        }

        @Override // defpackage.n42
        public int readTag() throws IOException {
            if (isAtEnd()) {
                this.p = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.p = rawVarint32;
            if (jwh.getTagFieldNumber(rawVarint32) != 0) {
                return this.p;
            }
            throw i18.c();
        }

        @Override // defpackage.n42
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // defpackage.n42
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // defpackage.n42
        @Deprecated
        public void readUnknownGroup(final int fieldNumber, final lca.a builder) throws IOException {
            readGroup(fieldNumber, builder, q75.getEmptyRegistry());
        }

        @Override // defpackage.n42
        public void resetSizeCounter() {
            this.n = this.m;
        }

        @Override // defpackage.n42
        public boolean skipField(final int tag) throws IOException {
            int tagWireType = jwh.getTagWireType(tag);
            if (tagWireType == 0) {
                skipRawVarint();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(jwh.a(jwh.getTagFieldNumber(tag), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw i18.e();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // defpackage.n42
        public void skipRawBytes(final int length) throws IOException {
            if (length >= 0 && length <= remaining()) {
                this.m += (long) length;
            } else {
                if (length >= 0) {
                    throw i18.l();
                }
                throw i18.g();
            }
        }

        private e(ByteBuffer buffer, boolean immutable) {
            super();
            this.r = Integer.MAX_VALUE;
            this.i = buffer;
            long jK = v3h.k(buffer);
            this.k = jK;
            this.l = ((long) buffer.limit()) + jK;
            long jPosition = jK + ((long) buffer.position());
            this.m = jPosition;
            this.n = jPosition;
            this.j = immutable;
        }

        @Override // defpackage.n42
        public <T extends lca> T readGroup(final int fieldNumber, final z0c<T> parser, final q75 extensionRegistry) throws IOException {
            checkRecursionLimit();
            this.a++;
            T partialFrom = parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(jwh.a(fieldNumber, 4));
            this.a--;
            return partialFrom;
        }

        @Override // defpackage.n42
        public boolean skipField(final int tag, final r42 output) throws IOException {
            int tagWireType = jwh.getTagWireType(tag);
            if (tagWireType == 0) {
                long int64 = readInt64();
                output.writeUInt32NoTag(tag);
                output.writeUInt64NoTag(int64);
                return true;
            }
            if (tagWireType == 1) {
                long rawLittleEndian64 = readRawLittleEndian64();
                output.writeUInt32NoTag(tag);
                output.writeFixed64NoTag(rawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                vi1 bytes = readBytes();
                output.writeUInt32NoTag(tag);
                output.writeBytesNoTag(bytes);
                return true;
            }
            if (tagWireType == 3) {
                output.writeUInt32NoTag(tag);
                skipMessage(output);
                int iA = jwh.a(jwh.getTagFieldNumber(tag), 4);
                checkLastTagWas(iA);
                output.writeUInt32NoTag(iA);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int rawLittleEndian32 = readRawLittleEndian32();
                output.writeUInt32NoTag(tag);
                output.writeFixed32NoTag(rawLittleEndian32);
                return true;
            }
            throw i18.e();
        }

        @Override // defpackage.n42
        public <T extends lca> T readMessage(final z0c<T> parser, final q75 extensionRegistry) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.a++;
            T partialFrom = parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(0);
            this.a--;
            if (getBytesUntilLimit() == 0) {
                popLimit(iPushLimit);
                return partialFrom;
            }
            throw i18.l();
        }
    }

    public static n42 b(final Iterable<ByteBuffer> bufs, final boolean bufferIsImmutable) {
        int i = 0;
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : bufs) {
            iRemaining += byteBuffer.remaining();
            i = byteBuffer.hasArray() ? i | 1 : byteBuffer.isDirect() ? i | 2 : i | 4;
        }
        return i == 2 ? new c(bufs, iRemaining, bufferIsImmutable) : newInstance(new d48(bufs));
    }

    public static n42 c(ByteBuffer buf, boolean bufferIsImmutable) {
        if (buf.hasArray()) {
            return d(buf.array(), buf.arrayOffset() + buf.position(), buf.remaining(), bufferIsImmutable);
        }
        if (buf.isDirect() && e.i()) {
            return new e(buf, bufferIsImmutable);
        }
        int iRemaining = buf.remaining();
        byte[] bArr = new byte[iRemaining];
        buf.duplicate().get(bArr);
        return d(bArr, 0, iRemaining, true);
    }

    public static n42 d(final byte[] buf, final int off, final int len, final boolean bufferIsImmutable) {
        b bVar = new b(buf, off, len, bufferIsImmutable);
        try {
            bVar.pushLimit(len);
            return bVar;
        } catch (i18 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static int decodeZigZag32(final int n) {
        return (-(n & 1)) ^ (n >>> 1);
    }

    public static long decodeZigZag64(final long n) {
        return (-(n & 1)) ^ (n >>> 1);
    }

    public static int e(final InputStream input) throws IOException {
        int i = input.read();
        if (i != -1) {
            return readRawVarint32(i, input);
        }
        throw i18.l();
    }

    public static n42 newInstance(final InputStream input) {
        return newInstance(input, 4096);
    }

    public static int readRawVarint32(final int firstByte, final InputStream input) throws IOException {
        if ((firstByte & 128) == 0) {
            return firstByte;
        }
        int i = firstByte & 127;
        int i2 = 7;
        while (i2 < 32) {
            int i3 = input.read();
            if (i3 == -1) {
                throw i18.l();
            }
            i |= (i3 & 127) << i2;
            if ((i3 & 128) == 0) {
                return i;
            }
            i2 += 7;
        }
        while (i2 < 64) {
            int i4 = input.read();
            if (i4 == -1) {
                throw i18.l();
            }
            if ((i4 & 128) == 0) {
                return i;
            }
            i2 += 7;
        }
        throw i18.f();
    }

    public final void a() {
        this.e = true;
    }

    public abstract void checkLastTagWas(final int value) throws i18;

    public void checkRecursionLimit() throws i18 {
        if (this.a >= this.b) {
            throw i18.i();
        }
    }

    public abstract void enableAliasing(boolean enabled);

    public abstract long f() throws IOException;

    public final boolean g() {
        return this.e;
    }

    public abstract int getBytesUntilLimit();

    public abstract int getLastTag();

    public abstract int getTotalBytesRead();

    public final void h() {
        this.e = false;
    }

    public abstract boolean isAtEnd() throws IOException;

    public abstract void popLimit(final int oldLimit);

    public abstract int pushLimit(int byteLimit) throws i18;

    public abstract boolean readBool() throws IOException;

    public abstract byte[] readByteArray() throws IOException;

    public abstract ByteBuffer readByteBuffer() throws IOException;

    public abstract vi1 readBytes() throws IOException;

    public abstract double readDouble() throws IOException;

    public abstract int readEnum() throws IOException;

    public abstract int readFixed32() throws IOException;

    public abstract long readFixed64() throws IOException;

    public abstract float readFloat() throws IOException;

    public abstract <T extends lca> T readGroup(final int fieldNumber, final z0c<T> parser, final q75 extensionRegistry) throws IOException;

    public abstract void readGroup(final int fieldNumber, final lca.a builder, final q75 extensionRegistry) throws IOException;

    public abstract int readInt32() throws IOException;

    public abstract long readInt64() throws IOException;

    public abstract <T extends lca> T readMessage(final z0c<T> parser, final q75 extensionRegistry) throws IOException;

    public abstract void readMessage(final lca.a builder, final q75 extensionRegistry) throws IOException;

    public abstract byte readRawByte() throws IOException;

    public abstract byte[] readRawBytes(final int size) throws IOException;

    public abstract int readRawLittleEndian32() throws IOException;

    public abstract long readRawLittleEndian64() throws IOException;

    public abstract int readRawVarint32() throws IOException;

    public abstract long readRawVarint64() throws IOException;

    public abstract int readSFixed32() throws IOException;

    public abstract long readSFixed64() throws IOException;

    public abstract int readSInt32() throws IOException;

    public abstract long readSInt64() throws IOException;

    public abstract String readString() throws IOException;

    public abstract String readStringRequireUtf8() throws IOException;

    public abstract int readTag() throws IOException;

    public abstract int readUInt32() throws IOException;

    public abstract long readUInt64() throws IOException;

    @Deprecated
    public abstract void readUnknownGroup(final int fieldNumber, final lca.a builder) throws IOException;

    public abstract void resetSizeCounter();

    public final int setRecursionLimit(final int limit) {
        if (limit >= 0) {
            int i = this.b;
            this.b = limit;
            return i;
        }
        throw new IllegalArgumentException("Recursion limit cannot be negative: " + limit);
    }

    public final int setSizeLimit(final int limit) {
        if (limit >= 0) {
            int i = this.c;
            this.c = limit;
            return i;
        }
        throw new IllegalArgumentException("Size limit cannot be negative: " + limit);
    }

    public abstract boolean skipField(final int tag) throws IOException;

    @Deprecated
    public abstract boolean skipField(final int tag, final r42 output) throws IOException;

    public void skipMessage() throws IOException {
        boolean zSkipField;
        do {
            int tag = readTag();
            if (tag == 0) {
                return;
            }
            checkRecursionLimit();
            this.a++;
            zSkipField = skipField(tag);
            this.a--;
        } while (zSkipField);
    }

    public abstract void skipRawBytes(final int size) throws IOException;

    private n42() {
        this.b = h;
        this.c = Integer.MAX_VALUE;
        this.e = false;
    }

    public static n42 newInstance(final InputStream input, int bufferSize) {
        if (bufferSize > 0) {
            return input == null ? newInstance(bx7.e) : new d(input, bufferSize);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static n42 newInstance(final Iterable<ByteBuffer> input) {
        if (!e.i()) {
            return newInstance(new d48(input));
        }
        return b(input, false);
    }

    public void skipMessage(r42 output) throws IOException {
        boolean zSkipField;
        do {
            int tag = readTag();
            if (tag == 0) {
                return;
            }
            checkRecursionLimit();
            this.a++;
            zSkipField = skipField(tag, output);
            this.a--;
        } while (zSkipField);
    }

    public static n42 newInstance(final byte[] buf) {
        return newInstance(buf, 0, buf.length);
    }

    public static n42 newInstance(final byte[] buf, final int off, final int len) {
        return d(buf, off, len, false);
    }

    public static n42 newInstance(ByteBuffer buf) {
        return c(buf, false);
    }
}
