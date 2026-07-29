package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public abstract class d01 implements c9d {
    public static final int c = 3;
    public static final int d = 7;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[jwh.b.values().length];
            a = iArr;
            try {
                iArr[jwh.b.H.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[jwh.b.Q.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[jwh.b.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[jwh.b.Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[jwh.b.F.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[jwh.b.C.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[jwh.b.d.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[jwh.b.m.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[jwh.b.e.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[jwh.b.N.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[jwh.b.Z.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[jwh.b.g1.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[jwh.b.h1.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[jwh.b.i1.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[jwh.b.L.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[jwh.b.X.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[jwh.b.f.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public /* synthetic */ d01(a aVar) {
        this();
    }

    public static d01 newInstance(ByteBuffer buffer, boolean bufferIsImmutable) {
        if (buffer.hasArray()) {
            return new b(buffer, bufferIsImmutable);
        }
        throw new IllegalArgumentException("Direct buffers not yet supported");
    }

    public abstract int getTotalBytesRead();

    @Override // defpackage.c9d
    public boolean shouldDiscardUnknownFields() {
        return false;
    }

    public static final class b extends d01 {
        public final boolean e;
        public final byte[] f;
        public int g;
        public final int h;
        public int i;
        public int j;
        public int k;

        public b(ByteBuffer bytebuf, boolean bufferIsImmutable) {
            super(null);
            this.e = bufferIsImmutable;
            this.f = bytebuf.array();
            int iArrayOffset = bytebuf.arrayOffset() + bytebuf.position();
            this.g = iArrayOffset;
            this.h = iArrayOffset;
            this.i = bytebuf.arrayOffset() + bytebuf.limit();
        }

        private boolean isAtEnd() {
            return this.g == this.i;
        }

        private byte readByte() throws IOException {
            int i = this.g;
            if (i == this.i) {
                throw i18.l();
            }
            byte[] bArr = this.f;
            this.g = i + 1;
            return bArr[i];
        }

        private Object readField(jwh.b fieldType, Class<?> messageType, q75 extensionRegistry) throws IOException {
            switch (a.a[fieldType.ordinal()]) {
                case 1:
                    return Boolean.valueOf(readBool());
                case 2:
                    return readBytes();
                case 3:
                    return Double.valueOf(readDouble());
                case 4:
                    return Integer.valueOf(readEnum());
                case 5:
                    return Integer.valueOf(readFixed32());
                case 6:
                    return Long.valueOf(readFixed64());
                case 7:
                    return Float.valueOf(readFloat());
                case 8:
                    return Integer.valueOf(readInt32());
                case 9:
                    return Long.valueOf(readInt64());
                case 10:
                    return readMessage(messageType, extensionRegistry);
                case 11:
                    return Integer.valueOf(readSFixed32());
                case 12:
                    return Long.valueOf(readSFixed64());
                case 13:
                    return Integer.valueOf(readSInt32());
                case 14:
                    return Long.valueOf(readSInt64());
                case 15:
                    return readStringRequireUtf8();
                case 16:
                    return Integer.valueOf(readUInt32());
                case 17:
                    return Long.valueOf(readUInt64());
                default:
                    throw new RuntimeException("unsupported field type.");
            }
        }

        private int readLittleEndian32() throws IOException {
            requireBytes(4);
            return readLittleEndian32_NoCheck();
        }

        private int readLittleEndian32_NoCheck() {
            int i = this.g;
            byte[] bArr = this.f;
            this.g = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        private long readLittleEndian64() throws IOException {
            requireBytes(8);
            return readLittleEndian64_NoCheck();
        }

        private long readLittleEndian64_NoCheck() {
            int i = this.g;
            byte[] bArr = this.f;
            this.g = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        private int readVarint32() throws IOException {
            int i;
            int i2 = this.g;
            int i3 = this.i;
            if (i3 == i2) {
                throw i18.l();
            }
            byte[] bArr = this.f;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.g = i4;
                return b;
            }
            if (i3 - i4 < 9) {
                return (int) readVarint64SlowPath();
            }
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
                                            if (bArr[i7] < 0) {
                                                throw i18.f();
                                            }
                                            i5 = i12;
                                            i = i11;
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
            this.g = i5;
            return i;
        }

        private long readVarint64SlowPath() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte b = readByte();
                j |= ((long) (b & 127)) << i;
                if ((b & 128) == 0) {
                    return j;
                }
            }
            throw i18.f();
        }

        private void requireBytes(int size) throws IOException {
            if (size < 0 || size > this.i - this.g) {
                throw i18.l();
            }
        }

        private void requirePosition(int expectedPosition) throws IOException {
            if (this.g != expectedPosition) {
                throw i18.l();
            }
        }

        private void requireWireType(int requiredWireType) throws IOException {
            if (jwh.getTagWireType(this.j) != requiredWireType) {
                throw i18.e();
            }
        }

        private void skipBytes(final int size) throws IOException {
            requireBytes(size);
            this.g += size;
        }

        private void skipGroup() throws IOException {
            int i = this.k;
            this.k = jwh.a(jwh.getTagFieldNumber(this.j), 4);
            while (getFieldNumber() != Integer.MAX_VALUE && skipField()) {
            }
            if (this.j != this.k) {
                throw i18.h();
            }
            this.k = i;
        }

        private void skipVarint() throws IOException {
            int i = this.i;
            int i2 = this.g;
            if (i - i2 >= 10) {
                byte[] bArr = this.f;
                int i3 = 0;
                while (i3 < 10) {
                    int i4 = i2 + 1;
                    if (bArr[i2] >= 0) {
                        this.g = i4;
                        return;
                    } else {
                        i3++;
                        i2 = i4;
                    }
                }
            }
            skipVarintSlowPath();
        }

        private void skipVarintSlowPath() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (readByte() >= 0) {
                    return;
                }
            }
            throw i18.f();
        }

        private void verifyPackedFixed32Length(int bytes) throws IOException {
            requireBytes(bytes);
            if ((bytes & 3) != 0) {
                throw i18.h();
            }
        }

        private void verifyPackedFixed64Length(int bytes) throws IOException {
            requireBytes(bytes);
            if ((bytes & 7) != 0) {
                throw i18.h();
            }
        }

        @Override // defpackage.c9d
        public int getFieldNumber() throws IOException {
            if (isAtEnd()) {
                return Integer.MAX_VALUE;
            }
            int varint32 = readVarint32();
            this.j = varint32;
            if (varint32 == this.k) {
                return Integer.MAX_VALUE;
            }
            return jwh.getTagFieldNumber(varint32);
        }

        @Override // defpackage.c9d
        public int getTag() {
            return this.j;
        }

        @Override // defpackage.d01
        public int getTotalBytesRead() {
            return this.g - this.h;
        }

        @Override // defpackage.c9d
        public <T> void mergeGroupField(T target, c7e<T> schema, q75 extensionRegistry) throws IOException {
            int i = this.k;
            this.k = jwh.a(jwh.getTagFieldNumber(this.j), 4);
            try {
                schema.mergeFrom(target, this, extensionRegistry);
                if (this.j != this.k) {
                    throw i18.h();
                }
                this.k = i;
            } catch (Throwable th) {
                this.k = i;
                throw th;
            }
        }

        @Override // defpackage.c9d
        public <T> void mergeMessageField(T target, c7e<T> schema, q75 extensionRegistry) throws IOException {
            int varint32 = readVarint32();
            requireBytes(varint32);
            int i = this.i;
            int i2 = this.g + varint32;
            this.i = i2;
            try {
                schema.mergeFrom(target, this, extensionRegistry);
                if (this.g != i2) {
                    throw i18.h();
                }
                this.i = i;
            } catch (Throwable th) {
                this.i = i;
                throw th;
            }
        }

        @Override // defpackage.c9d
        public boolean readBool() throws IOException {
            requireWireType(0);
            return readVarint32() != 0;
        }

        @Override // defpackage.c9d
        public void readBoolList(List<Boolean> target) throws IOException {
            int i;
            int i2;
            if (!(target instanceof z81)) {
                int tagWireType = jwh.getTagWireType(this.j);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw i18.e();
                    }
                    int varint32 = this.g + readVarint32();
                    while (this.g < varint32) {
                        target.add(Boolean.valueOf(readVarint32() != 0));
                    }
                    requirePosition(varint32);
                    return;
                }
                do {
                    target.add(Boolean.valueOf(readBool()));
                    if (isAtEnd()) {
                        return;
                    } else {
                        i = this.g;
                    }
                } while (readVarint32() == this.j);
                this.g = i;
                return;
            }
            z81 z81Var = (z81) target;
            int tagWireType2 = jwh.getTagWireType(this.j);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw i18.e();
                }
                int varint33 = this.g + readVarint32();
                while (this.g < varint33) {
                    z81Var.addBoolean(readVarint32() != 0);
                }
                requirePosition(varint33);
                return;
            }
            do {
                z81Var.addBoolean(readBool());
                if (isAtEnd()) {
                    return;
                } else {
                    i2 = this.g;
                }
            } while (readVarint32() == this.j);
            this.g = i2;
        }

        @Override // defpackage.c9d
        public vi1 readBytes() throws IOException {
            requireWireType(2);
            int varint32 = readVarint32();
            if (varint32 == 0) {
                return vi1.e;
            }
            requireBytes(varint32);
            vi1 vi1VarO = this.e ? vi1.o(this.f, this.g, varint32) : vi1.copyFrom(this.f, this.g, varint32);
            this.g += varint32;
            return vi1VarO;
        }

        @Override // defpackage.c9d
        public void readBytesList(List<vi1> target) throws IOException {
            int i;
            if (jwh.getTagWireType(this.j) != 2) {
                throw i18.e();
            }
            do {
                target.add(readBytes());
                if (isAtEnd()) {
                    return;
                } else {
                    i = this.g;
                }
            } while (readVarint32() == this.j);
            this.g = i;
        }

        @Override // defpackage.c9d
        public double readDouble() throws IOException {
            requireWireType(1);
            return Double.longBitsToDouble(readLittleEndian64());
        }

        @Override // defpackage.c9d
        public void readDoubleList(List<Double> target) throws IOException {
            int i;
            int i2;
            if (!(target instanceof dd4)) {
                int tagWireType = jwh.getTagWireType(this.j);
                if (tagWireType == 1) {
                    do {
                        target.add(Double.valueOf(readDouble()));
                        if (isAtEnd()) {
                            return;
                        } else {
                            i = this.g;
                        }
                    } while (readVarint32() == this.j);
                    this.g = i;
                    return;
                }
                if (tagWireType != 2) {
                    throw i18.e();
                }
                int varint32 = readVarint32();
                verifyPackedFixed64Length(varint32);
                int i3 = this.g + varint32;
                while (this.g < i3) {
                    target.add(Double.valueOf(Double.longBitsToDouble(readLittleEndian64_NoCheck())));
                }
                return;
            }
            dd4 dd4Var = (dd4) target;
            int tagWireType2 = jwh.getTagWireType(this.j);
            if (tagWireType2 == 1) {
                do {
                    dd4Var.addDouble(readDouble());
                    if (isAtEnd()) {
                        return;
                    } else {
                        i2 = this.g;
                    }
                } while (readVarint32() == this.j);
                this.g = i2;
                return;
            }
            if (tagWireType2 != 2) {
                throw i18.e();
            }
            int varint33 = readVarint32();
            verifyPackedFixed64Length(varint33);
            int i4 = this.g + varint33;
            while (this.g < i4) {
                dd4Var.addDouble(Double.longBitsToDouble(readLittleEndian64_NoCheck()));
            }
        }

        @Override // defpackage.c9d
        public int readEnum() throws IOException {
            requireWireType(0);
            return readVarint32();
        }

        @Override // defpackage.c9d
        public void readEnumList(List<Integer> target) throws IOException {
            int i;
            int i2;
            if (!(target instanceof jt7)) {
                int tagWireType = jwh.getTagWireType(this.j);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw i18.e();
                    }
                    int varint32 = this.g + readVarint32();
                    while (this.g < varint32) {
                        target.add(Integer.valueOf(readVarint32()));
                    }
                    return;
                }
                do {
                    target.add(Integer.valueOf(readEnum()));
                    if (isAtEnd()) {
                        return;
                    } else {
                        i = this.g;
                    }
                } while (readVarint32() == this.j);
                this.g = i;
                return;
            }
            jt7 jt7Var = (jt7) target;
            int tagWireType2 = jwh.getTagWireType(this.j);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw i18.e();
                }
                int varint33 = this.g + readVarint32();
                while (this.g < varint33) {
                    jt7Var.addInt(readVarint32());
                }
                return;
            }
            do {
                jt7Var.addInt(readEnum());
                if (isAtEnd()) {
                    return;
                } else {
                    i2 = this.g;
                }
            } while (readVarint32() == this.j);
            this.g = i2;
        }

        @Override // defpackage.c9d
        public int readFixed32() throws IOException {
            requireWireType(5);
            return readLittleEndian32();
        }

        @Override // defpackage.c9d
        public void readFixed32List(List<Integer> target) throws IOException {
            int i;
            int i2;
            if (!(target instanceof jt7)) {
                int tagWireType = jwh.getTagWireType(this.j);
                if (tagWireType == 2) {
                    int varint32 = readVarint32();
                    verifyPackedFixed32Length(varint32);
                    int i3 = this.g + varint32;
                    while (this.g < i3) {
                        target.add(Integer.valueOf(readLittleEndian32_NoCheck()));
                    }
                    return;
                }
                if (tagWireType != 5) {
                    throw i18.e();
                }
                do {
                    target.add(Integer.valueOf(readFixed32()));
                    if (isAtEnd()) {
                        return;
                    } else {
                        i = this.g;
                    }
                } while (readVarint32() == this.j);
                this.g = i;
                return;
            }
            jt7 jt7Var = (jt7) target;
            int tagWireType2 = jwh.getTagWireType(this.j);
            if (tagWireType2 == 2) {
                int varint33 = readVarint32();
                verifyPackedFixed32Length(varint33);
                int i4 = this.g + varint33;
                while (this.g < i4) {
                    jt7Var.addInt(readLittleEndian32_NoCheck());
                }
                return;
            }
            if (tagWireType2 != 5) {
                throw i18.e();
            }
            do {
                jt7Var.addInt(readFixed32());
                if (isAtEnd()) {
                    return;
                } else {
                    i2 = this.g;
                }
            } while (readVarint32() == this.j);
            this.g = i2;
        }

        @Override // defpackage.c9d
        public long readFixed64() throws IOException {
            requireWireType(1);
            return readLittleEndian64();
        }

        @Override // defpackage.c9d
        public void readFixed64List(List<Long> target) throws IOException {
            int i;
            int i2;
            if (!(target instanceof j79)) {
                int tagWireType = jwh.getTagWireType(this.j);
                if (tagWireType == 1) {
                    do {
                        target.add(Long.valueOf(readFixed64()));
                        if (isAtEnd()) {
                            return;
                        } else {
                            i = this.g;
                        }
                    } while (readVarint32() == this.j);
                    this.g = i;
                    return;
                }
                if (tagWireType != 2) {
                    throw i18.e();
                }
                int varint32 = readVarint32();
                verifyPackedFixed64Length(varint32);
                int i3 = this.g + varint32;
                while (this.g < i3) {
                    target.add(Long.valueOf(readLittleEndian64_NoCheck()));
                }
                return;
            }
            j79 j79Var = (j79) target;
            int tagWireType2 = jwh.getTagWireType(this.j);
            if (tagWireType2 == 1) {
                do {
                    j79Var.addLong(readFixed64());
                    if (isAtEnd()) {
                        return;
                    } else {
                        i2 = this.g;
                    }
                } while (readVarint32() == this.j);
                this.g = i2;
                return;
            }
            if (tagWireType2 != 2) {
                throw i18.e();
            }
            int varint33 = readVarint32();
            verifyPackedFixed64Length(varint33);
            int i4 = this.g + varint33;
            while (this.g < i4) {
                j79Var.addLong(readLittleEndian64_NoCheck());
            }
        }

        @Override // defpackage.c9d
        public float readFloat() throws IOException {
            requireWireType(5);
            return Float.intBitsToFloat(readLittleEndian32());
        }

        @Override // defpackage.c9d
        public void readFloatList(List<Float> target) throws IOException {
            int i;
            int i2;
            if (!(target instanceof ls5)) {
                int tagWireType = jwh.getTagWireType(this.j);
                if (tagWireType == 2) {
                    int varint32 = readVarint32();
                    verifyPackedFixed32Length(varint32);
                    int i3 = this.g + varint32;
                    while (this.g < i3) {
                        target.add(Float.valueOf(Float.intBitsToFloat(readLittleEndian32_NoCheck())));
                    }
                    return;
                }
                if (tagWireType != 5) {
                    throw i18.e();
                }
                do {
                    target.add(Float.valueOf(readFloat()));
                    if (isAtEnd()) {
                        return;
                    } else {
                        i = this.g;
                    }
                } while (readVarint32() == this.j);
                this.g = i;
                return;
            }
            ls5 ls5Var = (ls5) target;
            int tagWireType2 = jwh.getTagWireType(this.j);
            if (tagWireType2 == 2) {
                int varint33 = readVarint32();
                verifyPackedFixed32Length(varint33);
                int i4 = this.g + varint33;
                while (this.g < i4) {
                    ls5Var.addFloat(Float.intBitsToFloat(readLittleEndian32_NoCheck()));
                }
                return;
            }
            if (tagWireType2 != 5) {
                throw i18.e();
            }
            do {
                ls5Var.addFloat(readFloat());
                if (isAtEnd()) {
                    return;
                } else {
                    i2 = this.g;
                }
            } while (readVarint32() == this.j);
            this.g = i2;
        }

        @Override // defpackage.c9d
        @Deprecated
        public <T> T readGroup(Class<T> cls, q75 q75Var) throws IOException {
            requireWireType(3);
            return (T) readGroup(ezc.getInstance().schemaFor((Class) cls), q75Var);
        }

        @Override // defpackage.c9d
        @Deprecated
        public <T> T readGroupBySchemaWithCheck(c7e<T> c7eVar, q75 q75Var) throws IOException {
            requireWireType(3);
            return (T) readGroup(c7eVar, q75Var);
        }

        @Override // defpackage.c9d
        @Deprecated
        public <T> void readGroupList(List<T> target, Class<T> targetType, q75 extensionRegistry) throws IOException {
            readGroupList(target, ezc.getInstance().schemaFor((Class) targetType), extensionRegistry);
        }

        @Override // defpackage.c9d
        public int readInt32() throws IOException {
            requireWireType(0);
            return readVarint32();
        }

        @Override // defpackage.c9d
        public void readInt32List(List<Integer> target) throws IOException {
            int i;
            int i2;
            if (!(target instanceof jt7)) {
                int tagWireType = jwh.getTagWireType(this.j);
                if (tagWireType == 0) {
                    do {
                        target.add(Integer.valueOf(readInt32()));
                        if (isAtEnd()) {
                            return;
                        } else {
                            i = this.g;
                        }
                    } while (readVarint32() == this.j);
                    this.g = i;
                    return;
                }
                if (tagWireType != 2) {
                    throw i18.e();
                }
                int varint32 = this.g + readVarint32();
                while (this.g < varint32) {
                    target.add(Integer.valueOf(readVarint32()));
                }
                requirePosition(varint32);
                return;
            }
            jt7 jt7Var = (jt7) target;
            int tagWireType2 = jwh.getTagWireType(this.j);
            if (tagWireType2 == 0) {
                do {
                    jt7Var.addInt(readInt32());
                    if (isAtEnd()) {
                        return;
                    } else {
                        i2 = this.g;
                    }
                } while (readVarint32() == this.j);
                this.g = i2;
                return;
            }
            if (tagWireType2 != 2) {
                throw i18.e();
            }
            int varint33 = this.g + readVarint32();
            while (this.g < varint33) {
                jt7Var.addInt(readVarint32());
            }
            requirePosition(varint33);
        }

        @Override // defpackage.c9d
        public long readInt64() throws IOException {
            requireWireType(0);
            return readVarint64();
        }

        @Override // defpackage.c9d
        public void readInt64List(List<Long> target) throws IOException {
            int i;
            int i2;
            if (!(target instanceof j79)) {
                int tagWireType = jwh.getTagWireType(this.j);
                if (tagWireType == 0) {
                    do {
                        target.add(Long.valueOf(readInt64()));
                        if (isAtEnd()) {
                            return;
                        } else {
                            i = this.g;
                        }
                    } while (readVarint32() == this.j);
                    this.g = i;
                    return;
                }
                if (tagWireType != 2) {
                    throw i18.e();
                }
                int varint32 = this.g + readVarint32();
                while (this.g < varint32) {
                    target.add(Long.valueOf(readVarint64()));
                }
                requirePosition(varint32);
                return;
            }
            j79 j79Var = (j79) target;
            int tagWireType2 = jwh.getTagWireType(this.j);
            if (tagWireType2 == 0) {
                do {
                    j79Var.addLong(readInt64());
                    if (isAtEnd()) {
                        return;
                    } else {
                        i2 = this.g;
                    }
                } while (readVarint32() == this.j);
                this.g = i2;
                return;
            }
            if (tagWireType2 != 2) {
                throw i18.e();
            }
            int varint33 = this.g + readVarint32();
            while (this.g < varint33) {
                j79Var.addLong(readVarint64());
            }
            requirePosition(varint33);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.c9d
        public <K, V> void readMap(Map<K, V> target, gf9.b<K, V> metadata, q75 extensionRegistry) throws IOException {
            requireWireType(2);
            int varint32 = readVarint32();
            requireBytes(varint32);
            int i = this.i;
            this.i = this.g + varint32;
            try {
                Object field = metadata.b;
                Object field2 = metadata.d;
                while (true) {
                    int fieldNumber = getFieldNumber();
                    if (fieldNumber == Integer.MAX_VALUE) {
                        target.put(field, field2);
                        this.i = i;
                        return;
                    } else if (fieldNumber == 1) {
                        field = readField(metadata.a, null, null);
                    } else if (fieldNumber != 2) {
                        try {
                            if (!skipField()) {
                                throw new i18("Unable to parse map entry.");
                            }
                        } catch (i18.a unused) {
                            if (!skipField()) {
                                throw new i18("Unable to parse map entry.");
                            }
                        }
                    } else {
                        field2 = readField(metadata.c, metadata.d.getClass(), extensionRegistry);
                    }
                }
            } catch (Throwable th) {
                this.i = i;
                throw th;
            }
        }

        @Override // defpackage.c9d
        public <T> T readMessage(Class<T> cls, q75 q75Var) throws IOException {
            requireWireType(2);
            return (T) readMessage(ezc.getInstance().schemaFor((Class) cls), q75Var);
        }

        @Override // defpackage.c9d
        public <T> T readMessageBySchemaWithCheck(c7e<T> c7eVar, q75 q75Var) throws IOException {
            requireWireType(2);
            return (T) readMessage(c7eVar, q75Var);
        }

        @Override // defpackage.c9d
        public <T> void readMessageList(List<T> target, Class<T> targetType, q75 extensionRegistry) throws IOException {
            readMessageList(target, ezc.getInstance().schemaFor((Class) targetType), extensionRegistry);
        }

        @Override // defpackage.c9d
        public int readSFixed32() throws IOException {
            requireWireType(5);
            return readLittleEndian32();
        }

        @Override // defpackage.c9d
        public void readSFixed32List(List<Integer> target) throws IOException {
            int i;
            int i2;
            if (!(target instanceof jt7)) {
                int tagWireType = jwh.getTagWireType(this.j);
                if (tagWireType == 2) {
                    int varint32 = readVarint32();
                    verifyPackedFixed32Length(varint32);
                    int i3 = this.g + varint32;
                    while (this.g < i3) {
                        target.add(Integer.valueOf(readLittleEndian32_NoCheck()));
                    }
                    return;
                }
                if (tagWireType != 5) {
                    throw i18.e();
                }
                do {
                    target.add(Integer.valueOf(readSFixed32()));
                    if (isAtEnd()) {
                        return;
                    } else {
                        i = this.g;
                    }
                } while (readVarint32() == this.j);
                this.g = i;
                return;
            }
            jt7 jt7Var = (jt7) target;
            int tagWireType2 = jwh.getTagWireType(this.j);
            if (tagWireType2 == 2) {
                int varint33 = readVarint32();
                verifyPackedFixed32Length(varint33);
                int i4 = this.g + varint33;
                while (this.g < i4) {
                    jt7Var.addInt(readLittleEndian32_NoCheck());
                }
                return;
            }
            if (tagWireType2 != 5) {
                throw i18.e();
            }
            do {
                jt7Var.addInt(readSFixed32());
                if (isAtEnd()) {
                    return;
                } else {
                    i2 = this.g;
                }
            } while (readVarint32() == this.j);
            this.g = i2;
        }

        @Override // defpackage.c9d
        public long readSFixed64() throws IOException {
            requireWireType(1);
            return readLittleEndian64();
        }

        @Override // defpackage.c9d
        public void readSFixed64List(List<Long> target) throws IOException {
            int i;
            int i2;
            if (!(target instanceof j79)) {
                int tagWireType = jwh.getTagWireType(this.j);
                if (tagWireType == 1) {
                    do {
                        target.add(Long.valueOf(readSFixed64()));
                        if (isAtEnd()) {
                            return;
                        } else {
                            i = this.g;
                        }
                    } while (readVarint32() == this.j);
                    this.g = i;
                    return;
                }
                if (tagWireType != 2) {
                    throw i18.e();
                }
                int varint32 = readVarint32();
                verifyPackedFixed64Length(varint32);
                int i3 = this.g + varint32;
                while (this.g < i3) {
                    target.add(Long.valueOf(readLittleEndian64_NoCheck()));
                }
                return;
            }
            j79 j79Var = (j79) target;
            int tagWireType2 = jwh.getTagWireType(this.j);
            if (tagWireType2 == 1) {
                do {
                    j79Var.addLong(readSFixed64());
                    if (isAtEnd()) {
                        return;
                    } else {
                        i2 = this.g;
                    }
                } while (readVarint32() == this.j);
                this.g = i2;
                return;
            }
            if (tagWireType2 != 2) {
                throw i18.e();
            }
            int varint33 = readVarint32();
            verifyPackedFixed64Length(varint33);
            int i4 = this.g + varint33;
            while (this.g < i4) {
                j79Var.addLong(readLittleEndian64_NoCheck());
            }
        }

        @Override // defpackage.c9d
        public int readSInt32() throws IOException {
            requireWireType(0);
            return n42.decodeZigZag32(readVarint32());
        }

        @Override // defpackage.c9d
        public void readSInt32List(List<Integer> target) throws IOException {
            int i;
            int i2;
            if (!(target instanceof jt7)) {
                int tagWireType = jwh.getTagWireType(this.j);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw i18.e();
                    }
                    int varint32 = this.g + readVarint32();
                    while (this.g < varint32) {
                        target.add(Integer.valueOf(n42.decodeZigZag32(readVarint32())));
                    }
                    return;
                }
                do {
                    target.add(Integer.valueOf(readSInt32()));
                    if (isAtEnd()) {
                        return;
                    } else {
                        i = this.g;
                    }
                } while (readVarint32() == this.j);
                this.g = i;
                return;
            }
            jt7 jt7Var = (jt7) target;
            int tagWireType2 = jwh.getTagWireType(this.j);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw i18.e();
                }
                int varint33 = this.g + readVarint32();
                while (this.g < varint33) {
                    jt7Var.addInt(n42.decodeZigZag32(readVarint32()));
                }
                return;
            }
            do {
                jt7Var.addInt(readSInt32());
                if (isAtEnd()) {
                    return;
                } else {
                    i2 = this.g;
                }
            } while (readVarint32() == this.j);
            this.g = i2;
        }

        @Override // defpackage.c9d
        public long readSInt64() throws IOException {
            requireWireType(0);
            return n42.decodeZigZag64(readVarint64());
        }

        @Override // defpackage.c9d
        public void readSInt64List(List<Long> target) throws IOException {
            int i;
            int i2;
            if (!(target instanceof j79)) {
                int tagWireType = jwh.getTagWireType(this.j);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw i18.e();
                    }
                    int varint32 = this.g + readVarint32();
                    while (this.g < varint32) {
                        target.add(Long.valueOf(n42.decodeZigZag64(readVarint64())));
                    }
                    return;
                }
                do {
                    target.add(Long.valueOf(readSInt64()));
                    if (isAtEnd()) {
                        return;
                    } else {
                        i = this.g;
                    }
                } while (readVarint32() == this.j);
                this.g = i;
                return;
            }
            j79 j79Var = (j79) target;
            int tagWireType2 = jwh.getTagWireType(this.j);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw i18.e();
                }
                int varint33 = this.g + readVarint32();
                while (this.g < varint33) {
                    j79Var.addLong(n42.decodeZigZag64(readVarint64()));
                }
                return;
            }
            do {
                j79Var.addLong(readSInt64());
                if (isAtEnd()) {
                    return;
                } else {
                    i2 = this.g;
                }
            } while (readVarint32() == this.j);
            this.g = i2;
        }

        @Override // defpackage.c9d
        public String readString() throws IOException {
            return readStringInternal(false);
        }

        public String readStringInternal(boolean requireUtf8) throws IOException {
            requireWireType(2);
            int varint32 = readVarint32();
            if (varint32 == 0) {
                return "";
            }
            requireBytes(varint32);
            if (requireUtf8) {
                byte[] bArr = this.f;
                int i = this.g;
                if (!u7h.n(bArr, i, i + varint32)) {
                    throw i18.d();
                }
            }
            String str = new String(this.f, this.g, varint32, bx7.b);
            this.g += varint32;
            return str;
        }

        @Override // defpackage.c9d
        public void readStringList(List<String> target) throws IOException {
            readStringListInternal(target, false);
        }

        public void readStringListInternal(List<String> target, boolean requireUtf8) throws IOException {
            int i;
            int i2;
            if (jwh.getTagWireType(this.j) != 2) {
                throw i18.e();
            }
            if (!(target instanceof lq8) || requireUtf8) {
                do {
                    target.add(readStringInternal(requireUtf8));
                    if (isAtEnd()) {
                        return;
                    } else {
                        i = this.g;
                    }
                } while (readVarint32() == this.j);
                this.g = i;
                return;
            }
            lq8 lq8Var = (lq8) target;
            do {
                lq8Var.add(readBytes());
                if (isAtEnd()) {
                    return;
                } else {
                    i2 = this.g;
                }
            } while (readVarint32() == this.j);
            this.g = i2;
        }

        @Override // defpackage.c9d
        public void readStringListRequireUtf8(List<String> target) throws IOException {
            readStringListInternal(target, true);
        }

        @Override // defpackage.c9d
        public String readStringRequireUtf8() throws IOException {
            return readStringInternal(true);
        }

        @Override // defpackage.c9d
        public int readUInt32() throws IOException {
            requireWireType(0);
            return readVarint32();
        }

        @Override // defpackage.c9d
        public void readUInt32List(List<Integer> target) throws IOException {
            int i;
            int i2;
            if (!(target instanceof jt7)) {
                int tagWireType = jwh.getTagWireType(this.j);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw i18.e();
                    }
                    int varint32 = this.g + readVarint32();
                    while (this.g < varint32) {
                        target.add(Integer.valueOf(readVarint32()));
                    }
                    return;
                }
                do {
                    target.add(Integer.valueOf(readUInt32()));
                    if (isAtEnd()) {
                        return;
                    } else {
                        i = this.g;
                    }
                } while (readVarint32() == this.j);
                this.g = i;
                return;
            }
            jt7 jt7Var = (jt7) target;
            int tagWireType2 = jwh.getTagWireType(this.j);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw i18.e();
                }
                int varint33 = this.g + readVarint32();
                while (this.g < varint33) {
                    jt7Var.addInt(readVarint32());
                }
                return;
            }
            do {
                jt7Var.addInt(readUInt32());
                if (isAtEnd()) {
                    return;
                } else {
                    i2 = this.g;
                }
            } while (readVarint32() == this.j);
            this.g = i2;
        }

        @Override // defpackage.c9d
        public long readUInt64() throws IOException {
            requireWireType(0);
            return readVarint64();
        }

        @Override // defpackage.c9d
        public void readUInt64List(List<Long> target) throws IOException {
            int i;
            int i2;
            if (!(target instanceof j79)) {
                int tagWireType = jwh.getTagWireType(this.j);
                if (tagWireType == 0) {
                    do {
                        target.add(Long.valueOf(readUInt64()));
                        if (isAtEnd()) {
                            return;
                        } else {
                            i = this.g;
                        }
                    } while (readVarint32() == this.j);
                    this.g = i;
                    return;
                }
                if (tagWireType != 2) {
                    throw i18.e();
                }
                int varint32 = this.g + readVarint32();
                while (this.g < varint32) {
                    target.add(Long.valueOf(readVarint64()));
                }
                requirePosition(varint32);
                return;
            }
            j79 j79Var = (j79) target;
            int tagWireType2 = jwh.getTagWireType(this.j);
            if (tagWireType2 == 0) {
                do {
                    j79Var.addLong(readUInt64());
                    if (isAtEnd()) {
                        return;
                    } else {
                        i2 = this.g;
                    }
                } while (readVarint32() == this.j);
                this.g = i2;
                return;
            }
            if (tagWireType2 != 2) {
                throw i18.e();
            }
            int varint33 = this.g + readVarint32();
            while (this.g < varint33) {
                j79Var.addLong(readVarint64());
            }
            requirePosition(varint33);
        }

        public long readVarint64() throws IOException {
            long j;
            long j2;
            long j3;
            int i = this.g;
            int i2 = this.i;
            if (i2 == i) {
                throw i18.l();
            }
            byte[] bArr = this.f;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.g = i3;
                return b;
            }
            if (i2 - i3 < 9) {
                return readVarint64SlowPath();
            }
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
                                            if (bArr[i4] < 0) {
                                                throw i18.f();
                                            }
                                            i4 = i11;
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
            this.g = i4;
            return j;
        }

        @Override // defpackage.c9d
        public boolean skipField() throws IOException {
            int i;
            if (isAtEnd() || (i = this.j) == this.k) {
                return false;
            }
            int tagWireType = jwh.getTagWireType(i);
            if (tagWireType == 0) {
                skipVarint();
                return true;
            }
            if (tagWireType == 1) {
                skipBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipBytes(readVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipGroup();
                return true;
            }
            if (tagWireType != 5) {
                throw i18.e();
            }
            skipBytes(4);
            return true;
        }

        private <T> T readGroup(c7e<T> schema, q75 extensionRegistry) throws IOException {
            T tNewInstance = schema.newInstance();
            mergeGroupField(tNewInstance, schema, extensionRegistry);
            schema.makeImmutable(tNewInstance);
            return tNewInstance;
        }

        private <T> T readMessage(c7e<T> schema, q75 extensionRegistry) throws IOException {
            T tNewInstance = schema.newInstance();
            mergeMessageField(tNewInstance, schema, extensionRegistry);
            schema.makeImmutable(tNewInstance);
            return tNewInstance;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.c9d
        @Deprecated
        public <T> void readGroupList(List<T> target, c7e<T> schema, q75 extensionRegistry) throws IOException {
            int i;
            if (jwh.getTagWireType(this.j) == 3) {
                int i2 = this.j;
                do {
                    target.add(readGroup(schema, extensionRegistry));
                    if (isAtEnd()) {
                        return;
                    } else {
                        i = this.g;
                    }
                } while (readVarint32() == i2);
                this.g = i;
                return;
            }
            throw i18.e();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.c9d
        public <T> void readMessageList(List<T> target, c7e<T> schema, q75 extensionRegistry) throws IOException {
            int i;
            if (jwh.getTagWireType(this.j) == 2) {
                int i2 = this.j;
                do {
                    target.add(readMessage(schema, extensionRegistry));
                    if (isAtEnd()) {
                        return;
                    } else {
                        i = this.g;
                    }
                } while (readVarint32() == i2);
                this.g = i;
                return;
            }
            throw i18.e();
        }
    }

    private d01() {
    }
}
