package defpackage;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public final class p42 implements c9d {
    public static final int g = 3;
    public static final int h = 7;
    public static final int i = 0;
    public final n42 c;
    public int d;
    public int e;
    public int f = 0;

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

    private p42(n42 input) {
        n42 n42Var = (n42) bx7.b(input, "input");
        this.c = n42Var;
        n42Var.d = this;
    }

    public static p42 forCodedInput(n42 input) {
        p42 p42Var = input.d;
        return p42Var != null ? p42Var : new p42(input);
    }

    private <T> void mergeGroupFieldInternal(T target, c7e<T> schema, q75 extensionRegistry) throws IOException {
        int i2 = this.e;
        this.e = jwh.a(jwh.getTagFieldNumber(this.d), 4);
        try {
            schema.mergeFrom(target, this, extensionRegistry);
            if (this.d != this.e) {
                throw i18.h();
            }
            this.e = i2;
        } catch (Throwable th) {
            this.e = i2;
            throw th;
        }
    }

    private <T> void mergeMessageFieldInternal(T target, c7e<T> schema, q75 extensionRegistry) throws IOException {
        int uInt32 = this.c.readUInt32();
        n42 n42Var = this.c;
        if (n42Var.a >= n42Var.b) {
            throw i18.i();
        }
        int iPushLimit = n42Var.pushLimit(uInt32);
        this.c.a++;
        schema.mergeFrom(target, this, extensionRegistry);
        this.c.checkLastTagWas(0);
        n42 n42Var2 = this.c;
        n42Var2.a--;
        n42Var2.popLimit(iPushLimit);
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
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    private void requirePosition(int expectedPosition) throws IOException {
        if (this.c.getTotalBytesRead() != expectedPosition) {
            throw i18.l();
        }
    }

    private void requireWireType(int requiredWireType) throws IOException {
        if (jwh.getTagWireType(this.d) != requiredWireType) {
            throw i18.e();
        }
    }

    private void verifyPackedFixed32Length(int bytes) throws IOException {
        if ((bytes & 3) != 0) {
            throw i18.h();
        }
    }

    private void verifyPackedFixed64Length(int bytes) throws IOException {
        if ((bytes & 7) != 0) {
            throw i18.h();
        }
    }

    @Override // defpackage.c9d
    public int getFieldNumber() throws IOException {
        int i2 = this.f;
        if (i2 != 0) {
            this.d = i2;
            this.f = 0;
        } else {
            this.d = this.c.readTag();
        }
        int i3 = this.d;
        if (i3 == 0 || i3 == this.e) {
            return Integer.MAX_VALUE;
        }
        return jwh.getTagFieldNumber(i3);
    }

    @Override // defpackage.c9d
    public int getTag() {
        return this.d;
    }

    @Override // defpackage.c9d
    public <T> void mergeGroupField(T target, c7e<T> schema, q75 extensionRegistry) throws IOException {
        requireWireType(3);
        mergeGroupFieldInternal(target, schema, extensionRegistry);
    }

    @Override // defpackage.c9d
    public <T> void mergeMessageField(T target, c7e<T> schema, q75 extensionRegistry) throws IOException {
        requireWireType(2);
        mergeMessageFieldInternal(target, schema, extensionRegistry);
    }

    @Override // defpackage.c9d
    public boolean readBool() throws IOException {
        requireWireType(0);
        return this.c.readBool();
    }

    @Override // defpackage.c9d
    public void readBoolList(List<Boolean> target) throws IOException {
        int tag;
        int tag2;
        if (!(target instanceof z81)) {
            int tagWireType = jwh.getTagWireType(this.d);
            if (tagWireType == 0) {
                do {
                    target.add(Boolean.valueOf(this.c.readBool()));
                    if (this.c.isAtEnd()) {
                        return;
                    } else {
                        tag = this.c.readTag();
                    }
                } while (tag == this.d);
                this.f = tag;
                return;
            }
            if (tagWireType != 2) {
                throw i18.e();
            }
            int totalBytesRead = this.c.getTotalBytesRead() + this.c.readUInt32();
            do {
                target.add(Boolean.valueOf(this.c.readBool()));
            } while (this.c.getTotalBytesRead() < totalBytesRead);
            requirePosition(totalBytesRead);
            return;
        }
        z81 z81Var = (z81) target;
        int tagWireType2 = jwh.getTagWireType(this.d);
        if (tagWireType2 == 0) {
            do {
                z81Var.addBoolean(this.c.readBool());
                if (this.c.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.c.readTag();
                }
            } while (tag2 == this.d);
            this.f = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw i18.e();
        }
        int totalBytesRead2 = this.c.getTotalBytesRead() + this.c.readUInt32();
        do {
            z81Var.addBoolean(this.c.readBool());
        } while (this.c.getTotalBytesRead() < totalBytesRead2);
        requirePosition(totalBytesRead2);
    }

    @Override // defpackage.c9d
    public vi1 readBytes() throws IOException {
        requireWireType(2);
        return this.c.readBytes();
    }

    @Override // defpackage.c9d
    public void readBytesList(List<vi1> target) throws IOException {
        int tag;
        if (jwh.getTagWireType(this.d) != 2) {
            throw i18.e();
        }
        do {
            target.add(readBytes());
            if (this.c.isAtEnd()) {
                return;
            } else {
                tag = this.c.readTag();
            }
        } while (tag == this.d);
        this.f = tag;
    }

    @Override // defpackage.c9d
    public double readDouble() throws IOException {
        requireWireType(1);
        return this.c.readDouble();
    }

    @Override // defpackage.c9d
    public void readDoubleList(List<Double> target) throws IOException {
        int tag;
        int tag2;
        if (!(target instanceof dd4)) {
            int tagWireType = jwh.getTagWireType(this.d);
            if (tagWireType == 1) {
                do {
                    target.add(Double.valueOf(this.c.readDouble()));
                    if (this.c.isAtEnd()) {
                        return;
                    } else {
                        tag = this.c.readTag();
                    }
                } while (tag == this.d);
                this.f = tag;
                return;
            }
            if (tagWireType != 2) {
                throw i18.e();
            }
            int uInt32 = this.c.readUInt32();
            verifyPackedFixed64Length(uInt32);
            int totalBytesRead = this.c.getTotalBytesRead() + uInt32;
            do {
                target.add(Double.valueOf(this.c.readDouble()));
            } while (this.c.getTotalBytesRead() < totalBytesRead);
            return;
        }
        dd4 dd4Var = (dd4) target;
        int tagWireType2 = jwh.getTagWireType(this.d);
        if (tagWireType2 == 1) {
            do {
                dd4Var.addDouble(this.c.readDouble());
                if (this.c.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.c.readTag();
                }
            } while (tag2 == this.d);
            this.f = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw i18.e();
        }
        int uInt33 = this.c.readUInt32();
        verifyPackedFixed64Length(uInt33);
        int totalBytesRead2 = this.c.getTotalBytesRead() + uInt33;
        do {
            dd4Var.addDouble(this.c.readDouble());
        } while (this.c.getTotalBytesRead() < totalBytesRead2);
    }

    @Override // defpackage.c9d
    public int readEnum() throws IOException {
        requireWireType(0);
        return this.c.readEnum();
    }

    @Override // defpackage.c9d
    public void readEnumList(List<Integer> target) throws IOException {
        int tag;
        int tag2;
        if (!(target instanceof jt7)) {
            int tagWireType = jwh.getTagWireType(this.d);
            if (tagWireType == 0) {
                do {
                    target.add(Integer.valueOf(this.c.readEnum()));
                    if (this.c.isAtEnd()) {
                        return;
                    } else {
                        tag = this.c.readTag();
                    }
                } while (tag == this.d);
                this.f = tag;
                return;
            }
            if (tagWireType != 2) {
                throw i18.e();
            }
            int totalBytesRead = this.c.getTotalBytesRead() + this.c.readUInt32();
            do {
                target.add(Integer.valueOf(this.c.readEnum()));
            } while (this.c.getTotalBytesRead() < totalBytesRead);
            requirePosition(totalBytesRead);
            return;
        }
        jt7 jt7Var = (jt7) target;
        int tagWireType2 = jwh.getTagWireType(this.d);
        if (tagWireType2 == 0) {
            do {
                jt7Var.addInt(this.c.readEnum());
                if (this.c.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.c.readTag();
                }
            } while (tag2 == this.d);
            this.f = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw i18.e();
        }
        int totalBytesRead2 = this.c.getTotalBytesRead() + this.c.readUInt32();
        do {
            jt7Var.addInt(this.c.readEnum());
        } while (this.c.getTotalBytesRead() < totalBytesRead2);
        requirePosition(totalBytesRead2);
    }

    @Override // defpackage.c9d
    public int readFixed32() throws IOException {
        requireWireType(5);
        return this.c.readFixed32();
    }

    @Override // defpackage.c9d
    public void readFixed32List(List<Integer> target) throws IOException {
        int tag;
        int tag2;
        if (!(target instanceof jt7)) {
            int tagWireType = jwh.getTagWireType(this.d);
            if (tagWireType == 2) {
                int uInt32 = this.c.readUInt32();
                verifyPackedFixed32Length(uInt32);
                int totalBytesRead = this.c.getTotalBytesRead() + uInt32;
                do {
                    target.add(Integer.valueOf(this.c.readFixed32()));
                } while (this.c.getTotalBytesRead() < totalBytesRead);
                return;
            }
            if (tagWireType != 5) {
                throw i18.e();
            }
            do {
                target.add(Integer.valueOf(this.c.readFixed32()));
                if (this.c.isAtEnd()) {
                    return;
                } else {
                    tag = this.c.readTag();
                }
            } while (tag == this.d);
            this.f = tag;
            return;
        }
        jt7 jt7Var = (jt7) target;
        int tagWireType2 = jwh.getTagWireType(this.d);
        if (tagWireType2 == 2) {
            int uInt33 = this.c.readUInt32();
            verifyPackedFixed32Length(uInt33);
            int totalBytesRead2 = this.c.getTotalBytesRead() + uInt33;
            do {
                jt7Var.addInt(this.c.readFixed32());
            } while (this.c.getTotalBytesRead() < totalBytesRead2);
            return;
        }
        if (tagWireType2 != 5) {
            throw i18.e();
        }
        do {
            jt7Var.addInt(this.c.readFixed32());
            if (this.c.isAtEnd()) {
                return;
            } else {
                tag2 = this.c.readTag();
            }
        } while (tag2 == this.d);
        this.f = tag2;
    }

    @Override // defpackage.c9d
    public long readFixed64() throws IOException {
        requireWireType(1);
        return this.c.readFixed64();
    }

    @Override // defpackage.c9d
    public void readFixed64List(List<Long> target) throws IOException {
        int tag;
        int tag2;
        if (!(target instanceof j79)) {
            int tagWireType = jwh.getTagWireType(this.d);
            if (tagWireType == 1) {
                do {
                    target.add(Long.valueOf(this.c.readFixed64()));
                    if (this.c.isAtEnd()) {
                        return;
                    } else {
                        tag = this.c.readTag();
                    }
                } while (tag == this.d);
                this.f = tag;
                return;
            }
            if (tagWireType != 2) {
                throw i18.e();
            }
            int uInt32 = this.c.readUInt32();
            verifyPackedFixed64Length(uInt32);
            int totalBytesRead = this.c.getTotalBytesRead() + uInt32;
            do {
                target.add(Long.valueOf(this.c.readFixed64()));
            } while (this.c.getTotalBytesRead() < totalBytesRead);
            return;
        }
        j79 j79Var = (j79) target;
        int tagWireType2 = jwh.getTagWireType(this.d);
        if (tagWireType2 == 1) {
            do {
                j79Var.addLong(this.c.readFixed64());
                if (this.c.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.c.readTag();
                }
            } while (tag2 == this.d);
            this.f = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw i18.e();
        }
        int uInt33 = this.c.readUInt32();
        verifyPackedFixed64Length(uInt33);
        int totalBytesRead2 = this.c.getTotalBytesRead() + uInt33;
        do {
            j79Var.addLong(this.c.readFixed64());
        } while (this.c.getTotalBytesRead() < totalBytesRead2);
    }

    @Override // defpackage.c9d
    public float readFloat() throws IOException {
        requireWireType(5);
        return this.c.readFloat();
    }

    @Override // defpackage.c9d
    public void readFloatList(List<Float> target) throws IOException {
        int tag;
        int tag2;
        if (!(target instanceof ls5)) {
            int tagWireType = jwh.getTagWireType(this.d);
            if (tagWireType == 2) {
                int uInt32 = this.c.readUInt32();
                verifyPackedFixed32Length(uInt32);
                int totalBytesRead = this.c.getTotalBytesRead() + uInt32;
                do {
                    target.add(Float.valueOf(this.c.readFloat()));
                } while (this.c.getTotalBytesRead() < totalBytesRead);
                return;
            }
            if (tagWireType != 5) {
                throw i18.e();
            }
            do {
                target.add(Float.valueOf(this.c.readFloat()));
                if (this.c.isAtEnd()) {
                    return;
                } else {
                    tag = this.c.readTag();
                }
            } while (tag == this.d);
            this.f = tag;
            return;
        }
        ls5 ls5Var = (ls5) target;
        int tagWireType2 = jwh.getTagWireType(this.d);
        if (tagWireType2 == 2) {
            int uInt33 = this.c.readUInt32();
            verifyPackedFixed32Length(uInt33);
            int totalBytesRead2 = this.c.getTotalBytesRead() + uInt33;
            do {
                ls5Var.addFloat(this.c.readFloat());
            } while (this.c.getTotalBytesRead() < totalBytesRead2);
            return;
        }
        if (tagWireType2 != 5) {
            throw i18.e();
        }
        do {
            ls5Var.addFloat(this.c.readFloat());
            if (this.c.isAtEnd()) {
                return;
            } else {
                tag2 = this.c.readTag();
            }
        } while (tag2 == this.d);
        this.f = tag2;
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
        return this.c.readInt32();
    }

    @Override // defpackage.c9d
    public void readInt32List(List<Integer> target) throws IOException {
        int tag;
        int tag2;
        if (!(target instanceof jt7)) {
            int tagWireType = jwh.getTagWireType(this.d);
            if (tagWireType == 0) {
                do {
                    target.add(Integer.valueOf(this.c.readInt32()));
                    if (this.c.isAtEnd()) {
                        return;
                    } else {
                        tag = this.c.readTag();
                    }
                } while (tag == this.d);
                this.f = tag;
                return;
            }
            if (tagWireType != 2) {
                throw i18.e();
            }
            int totalBytesRead = this.c.getTotalBytesRead() + this.c.readUInt32();
            do {
                target.add(Integer.valueOf(this.c.readInt32()));
            } while (this.c.getTotalBytesRead() < totalBytesRead);
            requirePosition(totalBytesRead);
            return;
        }
        jt7 jt7Var = (jt7) target;
        int tagWireType2 = jwh.getTagWireType(this.d);
        if (tagWireType2 == 0) {
            do {
                jt7Var.addInt(this.c.readInt32());
                if (this.c.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.c.readTag();
                }
            } while (tag2 == this.d);
            this.f = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw i18.e();
        }
        int totalBytesRead2 = this.c.getTotalBytesRead() + this.c.readUInt32();
        do {
            jt7Var.addInt(this.c.readInt32());
        } while (this.c.getTotalBytesRead() < totalBytesRead2);
        requirePosition(totalBytesRead2);
    }

    @Override // defpackage.c9d
    public long readInt64() throws IOException {
        requireWireType(0);
        return this.c.readInt64();
    }

    @Override // defpackage.c9d
    public void readInt64List(List<Long> target) throws IOException {
        int tag;
        int tag2;
        if (!(target instanceof j79)) {
            int tagWireType = jwh.getTagWireType(this.d);
            if (tagWireType == 0) {
                do {
                    target.add(Long.valueOf(this.c.readInt64()));
                    if (this.c.isAtEnd()) {
                        return;
                    } else {
                        tag = this.c.readTag();
                    }
                } while (tag == this.d);
                this.f = tag;
                return;
            }
            if (tagWireType != 2) {
                throw i18.e();
            }
            int totalBytesRead = this.c.getTotalBytesRead() + this.c.readUInt32();
            do {
                target.add(Long.valueOf(this.c.readInt64()));
            } while (this.c.getTotalBytesRead() < totalBytesRead);
            requirePosition(totalBytesRead);
            return;
        }
        j79 j79Var = (j79) target;
        int tagWireType2 = jwh.getTagWireType(this.d);
        if (tagWireType2 == 0) {
            do {
                j79Var.addLong(this.c.readInt64());
                if (this.c.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.c.readTag();
                }
            } while (tag2 == this.d);
            this.f = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw i18.e();
        }
        int totalBytesRead2 = this.c.getTotalBytesRead() + this.c.readUInt32();
        do {
            j79Var.addLong(this.c.readInt64());
        } while (this.c.getTotalBytesRead() < totalBytesRead2);
        requirePosition(totalBytesRead2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.c9d
    public <K, V> void readMap(Map<K, V> target, gf9.b<K, V> metadata, q75 extensionRegistry) throws IOException {
        requireWireType(2);
        int iPushLimit = this.c.pushLimit(this.c.readUInt32());
        Object field = metadata.b;
        Object field2 = metadata.d;
        while (true) {
            try {
                int fieldNumber = getFieldNumber();
                if (fieldNumber == Integer.MAX_VALUE || this.c.isAtEnd()) {
                    break;
                }
                if (fieldNumber == 1) {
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
            } catch (Throwable th) {
                this.c.popLimit(iPushLimit);
                throw th;
            }
        }
        target.put(field, field2);
        this.c.popLimit(iPushLimit);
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
        return this.c.readSFixed32();
    }

    @Override // defpackage.c9d
    public void readSFixed32List(List<Integer> target) throws IOException {
        int tag;
        int tag2;
        if (!(target instanceof jt7)) {
            int tagWireType = jwh.getTagWireType(this.d);
            if (tagWireType == 2) {
                int uInt32 = this.c.readUInt32();
                verifyPackedFixed32Length(uInt32);
                int totalBytesRead = this.c.getTotalBytesRead() + uInt32;
                do {
                    target.add(Integer.valueOf(this.c.readSFixed32()));
                } while (this.c.getTotalBytesRead() < totalBytesRead);
                return;
            }
            if (tagWireType != 5) {
                throw i18.e();
            }
            do {
                target.add(Integer.valueOf(this.c.readSFixed32()));
                if (this.c.isAtEnd()) {
                    return;
                } else {
                    tag = this.c.readTag();
                }
            } while (tag == this.d);
            this.f = tag;
            return;
        }
        jt7 jt7Var = (jt7) target;
        int tagWireType2 = jwh.getTagWireType(this.d);
        if (tagWireType2 == 2) {
            int uInt33 = this.c.readUInt32();
            verifyPackedFixed32Length(uInt33);
            int totalBytesRead2 = this.c.getTotalBytesRead() + uInt33;
            do {
                jt7Var.addInt(this.c.readSFixed32());
            } while (this.c.getTotalBytesRead() < totalBytesRead2);
            return;
        }
        if (tagWireType2 != 5) {
            throw i18.e();
        }
        do {
            jt7Var.addInt(this.c.readSFixed32());
            if (this.c.isAtEnd()) {
                return;
            } else {
                tag2 = this.c.readTag();
            }
        } while (tag2 == this.d);
        this.f = tag2;
    }

    @Override // defpackage.c9d
    public long readSFixed64() throws IOException {
        requireWireType(1);
        return this.c.readSFixed64();
    }

    @Override // defpackage.c9d
    public void readSFixed64List(List<Long> target) throws IOException {
        int tag;
        int tag2;
        if (!(target instanceof j79)) {
            int tagWireType = jwh.getTagWireType(this.d);
            if (tagWireType == 1) {
                do {
                    target.add(Long.valueOf(this.c.readSFixed64()));
                    if (this.c.isAtEnd()) {
                        return;
                    } else {
                        tag = this.c.readTag();
                    }
                } while (tag == this.d);
                this.f = tag;
                return;
            }
            if (tagWireType != 2) {
                throw i18.e();
            }
            int uInt32 = this.c.readUInt32();
            verifyPackedFixed64Length(uInt32);
            int totalBytesRead = this.c.getTotalBytesRead() + uInt32;
            do {
                target.add(Long.valueOf(this.c.readSFixed64()));
            } while (this.c.getTotalBytesRead() < totalBytesRead);
            return;
        }
        j79 j79Var = (j79) target;
        int tagWireType2 = jwh.getTagWireType(this.d);
        if (tagWireType2 == 1) {
            do {
                j79Var.addLong(this.c.readSFixed64());
                if (this.c.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.c.readTag();
                }
            } while (tag2 == this.d);
            this.f = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw i18.e();
        }
        int uInt33 = this.c.readUInt32();
        verifyPackedFixed64Length(uInt33);
        int totalBytesRead2 = this.c.getTotalBytesRead() + uInt33;
        do {
            j79Var.addLong(this.c.readSFixed64());
        } while (this.c.getTotalBytesRead() < totalBytesRead2);
    }

    @Override // defpackage.c9d
    public int readSInt32() throws IOException {
        requireWireType(0);
        return this.c.readSInt32();
    }

    @Override // defpackage.c9d
    public void readSInt32List(List<Integer> target) throws IOException {
        int tag;
        int tag2;
        if (!(target instanceof jt7)) {
            int tagWireType = jwh.getTagWireType(this.d);
            if (tagWireType == 0) {
                do {
                    target.add(Integer.valueOf(this.c.readSInt32()));
                    if (this.c.isAtEnd()) {
                        return;
                    } else {
                        tag = this.c.readTag();
                    }
                } while (tag == this.d);
                this.f = tag;
                return;
            }
            if (tagWireType != 2) {
                throw i18.e();
            }
            int totalBytesRead = this.c.getTotalBytesRead() + this.c.readUInt32();
            do {
                target.add(Integer.valueOf(this.c.readSInt32()));
            } while (this.c.getTotalBytesRead() < totalBytesRead);
            requirePosition(totalBytesRead);
            return;
        }
        jt7 jt7Var = (jt7) target;
        int tagWireType2 = jwh.getTagWireType(this.d);
        if (tagWireType2 == 0) {
            do {
                jt7Var.addInt(this.c.readSInt32());
                if (this.c.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.c.readTag();
                }
            } while (tag2 == this.d);
            this.f = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw i18.e();
        }
        int totalBytesRead2 = this.c.getTotalBytesRead() + this.c.readUInt32();
        do {
            jt7Var.addInt(this.c.readSInt32());
        } while (this.c.getTotalBytesRead() < totalBytesRead2);
        requirePosition(totalBytesRead2);
    }

    @Override // defpackage.c9d
    public long readSInt64() throws IOException {
        requireWireType(0);
        return this.c.readSInt64();
    }

    @Override // defpackage.c9d
    public void readSInt64List(List<Long> target) throws IOException {
        int tag;
        int tag2;
        if (!(target instanceof j79)) {
            int tagWireType = jwh.getTagWireType(this.d);
            if (tagWireType == 0) {
                do {
                    target.add(Long.valueOf(this.c.readSInt64()));
                    if (this.c.isAtEnd()) {
                        return;
                    } else {
                        tag = this.c.readTag();
                    }
                } while (tag == this.d);
                this.f = tag;
                return;
            }
            if (tagWireType != 2) {
                throw i18.e();
            }
            int totalBytesRead = this.c.getTotalBytesRead() + this.c.readUInt32();
            do {
                target.add(Long.valueOf(this.c.readSInt64()));
            } while (this.c.getTotalBytesRead() < totalBytesRead);
            requirePosition(totalBytesRead);
            return;
        }
        j79 j79Var = (j79) target;
        int tagWireType2 = jwh.getTagWireType(this.d);
        if (tagWireType2 == 0) {
            do {
                j79Var.addLong(this.c.readSInt64());
                if (this.c.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.c.readTag();
                }
            } while (tag2 == this.d);
            this.f = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw i18.e();
        }
        int totalBytesRead2 = this.c.getTotalBytesRead() + this.c.readUInt32();
        do {
            j79Var.addLong(this.c.readSInt64());
        } while (this.c.getTotalBytesRead() < totalBytesRead2);
        requirePosition(totalBytesRead2);
    }

    @Override // defpackage.c9d
    public String readString() throws IOException {
        requireWireType(2);
        return this.c.readString();
    }

    @Override // defpackage.c9d
    public void readStringList(List<String> target) throws IOException {
        readStringListInternal(target, false);
    }

    public void readStringListInternal(List<String> target, boolean requireUtf8) throws IOException {
        int tag;
        int tag2;
        if (jwh.getTagWireType(this.d) != 2) {
            throw i18.e();
        }
        if (!(target instanceof lq8) || requireUtf8) {
            do {
                target.add(requireUtf8 ? readStringRequireUtf8() : readString());
                if (this.c.isAtEnd()) {
                    return;
                } else {
                    tag = this.c.readTag();
                }
            } while (tag == this.d);
            this.f = tag;
            return;
        }
        lq8 lq8Var = (lq8) target;
        do {
            lq8Var.add(readBytes());
            if (this.c.isAtEnd()) {
                return;
            } else {
                tag2 = this.c.readTag();
            }
        } while (tag2 == this.d);
        this.f = tag2;
    }

    @Override // defpackage.c9d
    public void readStringListRequireUtf8(List<String> target) throws IOException {
        readStringListInternal(target, true);
    }

    @Override // defpackage.c9d
    public String readStringRequireUtf8() throws IOException {
        requireWireType(2);
        return this.c.readStringRequireUtf8();
    }

    @Override // defpackage.c9d
    public int readUInt32() throws IOException {
        requireWireType(0);
        return this.c.readUInt32();
    }

    @Override // defpackage.c9d
    public void readUInt32List(List<Integer> target) throws IOException {
        int tag;
        int tag2;
        if (!(target instanceof jt7)) {
            int tagWireType = jwh.getTagWireType(this.d);
            if (tagWireType == 0) {
                do {
                    target.add(Integer.valueOf(this.c.readUInt32()));
                    if (this.c.isAtEnd()) {
                        return;
                    } else {
                        tag = this.c.readTag();
                    }
                } while (tag == this.d);
                this.f = tag;
                return;
            }
            if (tagWireType != 2) {
                throw i18.e();
            }
            int totalBytesRead = this.c.getTotalBytesRead() + this.c.readUInt32();
            do {
                target.add(Integer.valueOf(this.c.readUInt32()));
            } while (this.c.getTotalBytesRead() < totalBytesRead);
            requirePosition(totalBytesRead);
            return;
        }
        jt7 jt7Var = (jt7) target;
        int tagWireType2 = jwh.getTagWireType(this.d);
        if (tagWireType2 == 0) {
            do {
                jt7Var.addInt(this.c.readUInt32());
                if (this.c.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.c.readTag();
                }
            } while (tag2 == this.d);
            this.f = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw i18.e();
        }
        int totalBytesRead2 = this.c.getTotalBytesRead() + this.c.readUInt32();
        do {
            jt7Var.addInt(this.c.readUInt32());
        } while (this.c.getTotalBytesRead() < totalBytesRead2);
        requirePosition(totalBytesRead2);
    }

    @Override // defpackage.c9d
    public long readUInt64() throws IOException {
        requireWireType(0);
        return this.c.readUInt64();
    }

    @Override // defpackage.c9d
    public void readUInt64List(List<Long> target) throws IOException {
        int tag;
        int tag2;
        if (!(target instanceof j79)) {
            int tagWireType = jwh.getTagWireType(this.d);
            if (tagWireType == 0) {
                do {
                    target.add(Long.valueOf(this.c.readUInt64()));
                    if (this.c.isAtEnd()) {
                        return;
                    } else {
                        tag = this.c.readTag();
                    }
                } while (tag == this.d);
                this.f = tag;
                return;
            }
            if (tagWireType != 2) {
                throw i18.e();
            }
            int totalBytesRead = this.c.getTotalBytesRead() + this.c.readUInt32();
            do {
                target.add(Long.valueOf(this.c.readUInt64()));
            } while (this.c.getTotalBytesRead() < totalBytesRead);
            requirePosition(totalBytesRead);
            return;
        }
        j79 j79Var = (j79) target;
        int tagWireType2 = jwh.getTagWireType(this.d);
        if (tagWireType2 == 0) {
            do {
                j79Var.addLong(this.c.readUInt64());
                if (this.c.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.c.readTag();
                }
            } while (tag2 == this.d);
            this.f = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw i18.e();
        }
        int totalBytesRead2 = this.c.getTotalBytesRead() + this.c.readUInt32();
        do {
            j79Var.addLong(this.c.readUInt64());
        } while (this.c.getTotalBytesRead() < totalBytesRead2);
        requirePosition(totalBytesRead2);
    }

    @Override // defpackage.c9d
    public boolean shouldDiscardUnknownFields() {
        return this.c.g();
    }

    @Override // defpackage.c9d
    public boolean skipField() throws IOException {
        int i2;
        if (this.c.isAtEnd() || (i2 = this.d) == this.e) {
            return false;
        }
        return this.c.skipField(i2);
    }

    private <T> T readGroup(c7e<T> schema, q75 extensionRegistry) throws IOException {
        T tNewInstance = schema.newInstance();
        mergeGroupFieldInternal(tNewInstance, schema, extensionRegistry);
        schema.makeImmutable(tNewInstance);
        return tNewInstance;
    }

    private <T> T readMessage(c7e<T> schema, q75 extensionRegistry) throws IOException {
        T tNewInstance = schema.newInstance();
        mergeMessageFieldInternal(tNewInstance, schema, extensionRegistry);
        schema.makeImmutable(tNewInstance);
        return tNewInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.c9d
    @Deprecated
    public <T> void readGroupList(List<T> target, c7e<T> schema, q75 extensionRegistry) throws IOException {
        int tag;
        if (jwh.getTagWireType(this.d) == 3) {
            int i2 = this.d;
            do {
                target.add(readGroup(schema, extensionRegistry));
                if (this.c.isAtEnd() || this.f != 0) {
                    return;
                } else {
                    tag = this.c.readTag();
                }
            } while (tag == i2);
            this.f = tag;
            return;
        }
        throw i18.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.c9d
    public <T> void readMessageList(List<T> target, c7e<T> schema, q75 extensionRegistry) throws IOException {
        int tag;
        if (jwh.getTagWireType(this.d) == 2) {
            int i2 = this.d;
            do {
                target.add(readMessage(schema, extensionRegistry));
                if (this.c.isAtEnd() || this.f != 0) {
                    return;
                } else {
                    tag = this.c.readTag();
                }
            } while (tag == i2);
            this.f = tag;
            return;
        }
        throw i18.e();
    }
}
