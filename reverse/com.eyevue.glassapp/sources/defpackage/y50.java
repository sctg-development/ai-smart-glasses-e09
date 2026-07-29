package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public final class y50 {
    public static final int a = 100;
    public static volatile int b = 100;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[jwh.b.values().length];
            a = iArr;
            try {
                iArr[jwh.b.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[jwh.b.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[jwh.b.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[jwh.b.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[jwh.b.m.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[jwh.b.X.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[jwh.b.C.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[jwh.b.g1.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[jwh.b.F.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[jwh.b.Z.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[jwh.b.H.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[jwh.b.h1.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[jwh.b.i1.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[jwh.b.Y.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[jwh.b.Q.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[jwh.b.L.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[jwh.b.M.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[jwh.b.N.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    private y50() {
    }

    public static int A(int tag, byte[] data, int position, int limit, bx7.l<?> list, b registers) {
        jt7 jt7Var = (jt7) list;
        int I = I(data, position, registers);
        jt7Var.addInt(n42.decodeZigZag32(registers.a));
        while (I < limit) {
            int I2 = I(data, I, registers);
            if (tag != registers.a) {
                break;
            }
            I = I(data, I2, registers);
            jt7Var.addInt(n42.decodeZigZag32(registers.a));
        }
        return I;
    }

    public static int B(int tag, byte[] data, int position, int limit, bx7.l<?> list, b registers) {
        j79 j79Var = (j79) list;
        int iL = L(data, position, registers);
        j79Var.addLong(n42.decodeZigZag64(registers.b));
        while (iL < limit) {
            int I = I(data, iL, registers);
            if (tag != registers.a) {
                break;
            }
            iL = L(data, I, registers);
            j79Var.addLong(n42.decodeZigZag64(registers.b));
        }
        return iL;
    }

    public static int C(byte[] data, int position, b registers) throws i18 {
        int I = I(data, position, registers);
        int i = registers.a;
        if (i < 0) {
            throw i18.g();
        }
        if (i == 0) {
            registers.c = "";
            return I;
        }
        registers.c = new String(data, I, i, bx7.b);
        return I + i;
    }

    public static int D(int tag, byte[] data, int position, int limit, bx7.l<?> list, b registers) throws i18 {
        int I = I(data, position, registers);
        int i = registers.a;
        if (i < 0) {
            throw i18.g();
        }
        if (i == 0) {
            list.add("");
        } else {
            list.add(new String(data, I, i, bx7.b));
            I += i;
        }
        while (I < limit) {
            int I2 = I(data, I, registers);
            if (tag != registers.a) {
                break;
            }
            I = I(data, I2, registers);
            int i2 = registers.a;
            if (i2 < 0) {
                throw i18.g();
            }
            if (i2 == 0) {
                list.add("");
            } else {
                list.add(new String(data, I, i2, bx7.b));
                I += i2;
            }
        }
        return I;
    }

    public static int E(int tag, byte[] data, int position, int limit, bx7.l<?> list, b registers) throws i18 {
        int I = I(data, position, registers);
        int i = registers.a;
        if (i < 0) {
            throw i18.g();
        }
        if (i == 0) {
            list.add("");
        } else {
            int i2 = I + i;
            if (!u7h.n(data, I, i2)) {
                throw i18.d();
            }
            list.add(new String(data, I, i, bx7.b));
            I = i2;
        }
        while (I < limit) {
            int I2 = I(data, I, registers);
            if (tag != registers.a) {
                break;
            }
            I = I(data, I2, registers);
            int i3 = registers.a;
            if (i3 < 0) {
                throw i18.g();
            }
            if (i3 == 0) {
                list.add("");
            } else {
                int i4 = I + i3;
                if (!u7h.n(data, I, i4)) {
                    throw i18.d();
                }
                list.add(new String(data, I, i3, bx7.b));
                I = i4;
            }
        }
        return I;
    }

    public static int F(byte[] data, int position, b registers) throws i18 {
        int I = I(data, position, registers);
        int i = registers.a;
        if (i < 0) {
            throw i18.g();
        }
        if (i == 0) {
            registers.c = "";
            return I;
        }
        registers.c = u7h.h(data, I, i);
        return I + i;
    }

    public static int G(int tag, byte[] data, int position, int limit, n2h unknownFields, b registers) throws i18 {
        if (jwh.getTagFieldNumber(tag) == 0) {
            throw i18.c();
        }
        int tagWireType = jwh.getTagWireType(tag);
        if (tagWireType == 0) {
            int iL = L(data, position, registers);
            unknownFields.i(tag, Long.valueOf(registers.b));
            return iL;
        }
        if (tagWireType == 1) {
            unknownFields.i(tag, Long.valueOf(j(data, position)));
            return position + 8;
        }
        if (tagWireType == 2) {
            int I = I(data, position, registers);
            int i = registers.a;
            if (i < 0) {
                throw i18.g();
            }
            if (i > data.length - I) {
                throw i18.l();
            }
            if (i == 0) {
                unknownFields.i(tag, vi1.e);
            } else {
                unknownFields.i(tag, vi1.copyFrom(data, I, i));
            }
            return I + i;
        }
        if (tagWireType != 3) {
            if (tagWireType != 5) {
                throw i18.c();
            }
            unknownFields.i(tag, Integer.valueOf(h(data, position)));
            return position + 4;
        }
        n2h n2hVarG = n2h.g();
        int i2 = (tag & (-8)) | 4;
        int i3 = registers.e + 1;
        registers.e = i3;
        checkRecursionLimit(i3);
        int i4 = 0;
        while (position < limit) {
            int I2 = I(data, position, registers);
            int i5 = registers.a;
            if (i5 == i2) {
                i4 = i5;
                position = I2;
                break;
            }
            i4 = i5;
            position = G(i5, data, I2, limit, n2hVarG, registers);
        }
        registers.e--;
        if (position > limit || i4 != i2) {
            throw i18.h();
        }
        unknownFields.i(tag, n2hVarG);
        return position;
    }

    public static int H(int firstByte, byte[] data, int position, b registers) {
        int i = firstByte & 127;
        int i2 = position + 1;
        byte b2 = data[position];
        if (b2 >= 0) {
            registers.a = i | (b2 << 7);
            return i2;
        }
        int i3 = i | ((b2 & 127) << 7);
        int i4 = position + 2;
        byte b3 = data[i2];
        if (b3 >= 0) {
            registers.a = i3 | (b3 << 14);
            return i4;
        }
        int i5 = i3 | ((b3 & 127) << 14);
        int i6 = position + 3;
        byte b4 = data[i4];
        if (b4 >= 0) {
            registers.a = i5 | (b4 << 21);
            return i6;
        }
        int i7 = i5 | ((b4 & 127) << 21);
        int i8 = position + 4;
        byte b5 = data[i6];
        if (b5 >= 0) {
            registers.a = i7 | (b5 << 28);
            return i8;
        }
        int i9 = i7 | ((b5 & 127) << 28);
        while (true) {
            int i10 = i8 + 1;
            if (data[i8] >= 0) {
                registers.a = i9;
                return i10;
            }
            i8 = i10;
        }
    }

    public static int I(byte[] data, int position, b registers) {
        int i = position + 1;
        byte b2 = data[position];
        if (b2 < 0) {
            return H(b2, data, i, registers);
        }
        registers.a = b2;
        return i;
    }

    public static int J(int tag, byte[] data, int position, int limit, bx7.l<?> list, b registers) {
        jt7 jt7Var = (jt7) list;
        int I = I(data, position, registers);
        jt7Var.addInt(registers.a);
        while (I < limit) {
            int I2 = I(data, I, registers);
            if (tag != registers.a) {
                break;
            }
            I = I(data, I2, registers);
            jt7Var.addInt(registers.a);
        }
        return I;
    }

    public static int K(long firstByte, byte[] data, int position, b registers) {
        int i = position + 1;
        byte b2 = data[position];
        long j = (firstByte & 127) | (((long) (b2 & 127)) << 7);
        int i2 = 7;
        while (b2 < 0) {
            int i3 = i + 1;
            byte b3 = data[i];
            i2 += 7;
            j |= ((long) (b3 & 127)) << i2;
            i = i3;
            b2 = b3;
        }
        registers.b = j;
        return i;
    }

    public static int L(byte[] data, int position, b registers) {
        int i = position + 1;
        long j = data[position];
        if (j < 0) {
            return K(j, data, i, registers);
        }
        registers.b = j;
        return i;
    }

    public static int M(int tag, byte[] data, int position, int limit, bx7.l<?> list, b registers) {
        j79 j79Var = (j79) list;
        int iL = L(data, position, registers);
        j79Var.addLong(registers.b);
        while (iL < limit) {
            int I = I(data, iL, registers);
            if (tag != registers.a) {
                break;
            }
            iL = L(data, I, registers);
            j79Var.addLong(registers.b);
        }
        return iL;
    }

    public static int N(Object msg, c7e schema, byte[] data, int position, int limit, int endGroup, b registers) throws IOException {
        rca rcaVar = (rca) schema;
        int i = registers.e + 1;
        registers.e = i;
        checkRecursionLimit(i);
        int iF = rcaVar.f(msg, data, position, limit, endGroup, registers);
        registers.e--;
        registers.c = msg;
        return iF;
    }

    public static int O(Object msg, c7e schema, byte[] data, int position, int limit, b registers) throws IOException {
        int iH = position + 1;
        int i = data[position];
        if (i < 0) {
            iH = H(i, data, iH, registers);
            i = registers.a;
        }
        int i2 = iH;
        if (i < 0 || i > limit - i2) {
            throw i18.l();
        }
        int i3 = registers.e + 1;
        registers.e = i3;
        checkRecursionLimit(i3);
        int i4 = i + i2;
        schema.mergeFrom(msg, data, i2, i4, registers);
        registers.e--;
        registers.c = msg;
        return i4;
    }

    public static int P(int tag, byte[] data, int position, int limit, b registers) throws i18 {
        if (jwh.getTagFieldNumber(tag) == 0) {
            throw i18.c();
        }
        int tagWireType = jwh.getTagWireType(tag);
        if (tagWireType == 0) {
            return L(data, position, registers);
        }
        if (tagWireType == 1) {
            return position + 8;
        }
        if (tagWireType == 2) {
            return I(data, position, registers) + registers.a;
        }
        if (tagWireType != 3) {
            if (tagWireType == 5) {
                return position + 4;
            }
            throw i18.c();
        }
        int i = (tag & (-8)) | 4;
        int i2 = 0;
        while (position < limit) {
            position = I(data, position, registers);
            i2 = registers.a;
            if (i2 == i) {
                break;
            }
            position = P(i2, data, position, limit, registers);
        }
        if (position > limit || i2 != i) {
            throw i18.h();
        }
        return position;
    }

    public static int a(int tag, byte[] data, int position, int limit, bx7.l<?> list, b registers) {
        z81 z81Var = (z81) list;
        int iL = L(data, position, registers);
        z81Var.addBoolean(registers.b != 0);
        while (iL < limit) {
            int I = I(data, iL, registers);
            if (tag != registers.a) {
                break;
            }
            iL = L(data, I, registers);
            z81Var.addBoolean(registers.b != 0);
        }
        return iL;
    }

    public static int b(byte[] data, int position, b registers) throws i18 {
        int I = I(data, position, registers);
        int i = registers.a;
        if (i < 0) {
            throw i18.g();
        }
        if (i > data.length - I) {
            throw i18.l();
        }
        if (i == 0) {
            registers.c = vi1.e;
            return I;
        }
        registers.c = vi1.copyFrom(data, I, i);
        return I + i;
    }

    public static int c(int tag, byte[] data, int position, int limit, bx7.l<?> list, b registers) throws i18 {
        int I = I(data, position, registers);
        int i = registers.a;
        if (i < 0) {
            throw i18.g();
        }
        if (i > data.length - I) {
            throw i18.l();
        }
        if (i == 0) {
            list.add(vi1.e);
        } else {
            list.add(vi1.copyFrom(data, I, i));
            I += i;
        }
        while (I < limit) {
            int I2 = I(data, I, registers);
            if (tag != registers.a) {
                break;
            }
            I = I(data, I2, registers);
            int i2 = registers.a;
            if (i2 < 0) {
                throw i18.g();
            }
            if (i2 > data.length - I) {
                throw i18.l();
            }
            if (i2 == 0) {
                list.add(vi1.e);
            } else {
                list.add(vi1.copyFrom(data, I, i2));
                I += i2;
            }
        }
        return I;
    }

    private static void checkRecursionLimit(int depth) throws i18 {
        if (depth >= b) {
            throw i18.i();
        }
    }

    public static double d(byte[] data, int position) {
        return Double.longBitsToDouble(j(data, position));
    }

    public static int e(int tag, byte[] data, int position, int limit, bx7.l<?> list, b registers) {
        dd4 dd4Var = (dd4) list;
        dd4Var.addDouble(d(data, position));
        int i = position + 8;
        while (i < limit) {
            int I = I(data, i, registers);
            if (tag != registers.a) {
                break;
            }
            dd4Var.addDouble(d(data, I));
            i = I + 8;
        }
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int f(int tag, byte[] data, int position, int limit, mq6.e<?, ?> message, mq6.h<?, ?> extension, l2h<n2h, n2h> unknownFieldSchema, b registers) throws IOException {
        bh5<mq6.g> bh5Var = message.extensions;
        int i = tag >>> 3;
        if (extension.d.isRepeated() && extension.d.isPacked()) {
            switch (a.a[extension.getLiteType().ordinal()]) {
                case 1:
                    dd4 dd4Var = new dd4();
                    int iS = s(data, position, dd4Var, registers);
                    bh5Var.setField(extension.d, dd4Var);
                    return iS;
                case 2:
                    ls5 ls5Var = new ls5();
                    int iV = v(data, position, ls5Var, registers);
                    bh5Var.setField(extension.d, ls5Var);
                    return iV;
                case 3:
                case 4:
                    j79 j79Var = new j79();
                    int iZ = z(data, position, j79Var, registers);
                    bh5Var.setField(extension.d, j79Var);
                    return iZ;
                case 5:
                case 6:
                    jt7 jt7Var = new jt7();
                    int iY = y(data, position, jt7Var, registers);
                    bh5Var.setField(extension.d, jt7Var);
                    return iY;
                case 7:
                case 8:
                    j79 j79Var2 = new j79();
                    int iU = u(data, position, j79Var2, registers);
                    bh5Var.setField(extension.d, j79Var2);
                    return iU;
                case 9:
                case 10:
                    jt7 jt7Var2 = new jt7();
                    int iT = t(data, position, jt7Var2, registers);
                    bh5Var.setField(extension.d, jt7Var2);
                    return iT;
                case 11:
                    z81 z81Var = new z81();
                    int iR = r(data, position, z81Var, registers);
                    bh5Var.setField(extension.d, z81Var);
                    return iR;
                case 12:
                    jt7 jt7Var3 = new jt7();
                    int iW = w(data, position, jt7Var3, registers);
                    bh5Var.setField(extension.d, jt7Var3);
                    return iW;
                case 13:
                    j79 j79Var3 = new j79();
                    int iX = x(data, position, j79Var3, registers);
                    bh5Var.setField(extension.d, j79Var3);
                    return iX;
                case 14:
                    jt7 jt7Var4 = new jt7();
                    int iY2 = y(data, position, jt7Var4, registers);
                    q7e.B(message, i, jt7Var4, extension.d.getEnumType(), null, unknownFieldSchema);
                    bh5Var.setField(extension.d, jt7Var4);
                    return iY2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + extension.d.getLiteType());
            }
        }
        Object objValueOf = null;
        if (extension.getLiteType() == jwh.b.Y) {
            position = I(data, position, registers);
            if (extension.d.getEnumType().findValueByNumber(registers.a) == null) {
                q7e.I(message, i, registers.a, null, unknownFieldSchema);
                return position;
            }
            objValueOf = Integer.valueOf(registers.a);
        } else {
            switch (a.a[extension.getLiteType().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(d(data, position));
                    position += 8;
                    break;
                case 2:
                    objValueOf = Float.valueOf(l(data, position));
                    position += 4;
                    break;
                case 3:
                case 4:
                    position = L(data, position, registers);
                    objValueOf = Long.valueOf(registers.b);
                    break;
                case 5:
                case 6:
                    position = I(data, position, registers);
                    objValueOf = Integer.valueOf(registers.a);
                    break;
                case 7:
                case 8:
                    objValueOf = Long.valueOf(j(data, position));
                    position += 8;
                    break;
                case 9:
                case 10:
                    objValueOf = Integer.valueOf(h(data, position));
                    position += 4;
                    break;
                case 11:
                    position = L(data, position, registers);
                    objValueOf = Boolean.valueOf(registers.b != 0);
                    break;
                case 12:
                    position = I(data, position, registers);
                    objValueOf = Integer.valueOf(n42.decodeZigZag32(registers.a));
                    break;
                case 13:
                    position = L(data, position, registers);
                    objValueOf = Long.valueOf(n42.decodeZigZag64(registers.b));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    position = b(data, position, registers);
                    objValueOf = registers.c;
                    break;
                case 16:
                    position = C(data, position, registers);
                    objValueOf = registers.c;
                    break;
                case 17:
                    int i2 = (i << 3) | 4;
                    c7e c7eVarSchemaFor = ezc.getInstance().schemaFor((Class) extension.getMessageDefaultInstance().getClass());
                    if (extension.isRepeated()) {
                        int iN = n(c7eVarSchemaFor, data, position, limit, i2, registers);
                        bh5Var.addRepeatedField(extension.d, registers.c);
                        return iN;
                    }
                    Object field = bh5Var.getField(extension.d);
                    if (field == null) {
                        field = c7eVarSchemaFor.newInstance();
                        bh5Var.setField(extension.d, field);
                    }
                    return N(field, c7eVarSchemaFor, data, position, limit, i2, registers);
                case 18:
                    c7e c7eVarSchemaFor2 = ezc.getInstance().schemaFor((Class) extension.getMessageDefaultInstance().getClass());
                    if (extension.isRepeated()) {
                        int iP = p(c7eVarSchemaFor2, data, position, limit, registers);
                        bh5Var.addRepeatedField(extension.d, registers.c);
                        return iP;
                    }
                    Object field2 = bh5Var.getField(extension.d);
                    if (field2 == null) {
                        field2 = c7eVarSchemaFor2.newInstance();
                        bh5Var.setField(extension.d, field2);
                    }
                    return O(field2, c7eVarSchemaFor2, data, position, limit, registers);
            }
        }
        if (extension.isRepeated()) {
            bh5Var.addRepeatedField(extension.d, objValueOf);
        } else {
            bh5Var.setField(extension.d, objValueOf);
        }
        return position;
    }

    public static int g(int tag, byte[] data, int position, int limit, Object message, lca defaultInstance, l2h<n2h, n2h> unknownFieldSchema, b registers) throws IOException {
        mq6.h hVarFindLiteExtensionByNumber = registers.d.findLiteExtensionByNumber(defaultInstance, tag >>> 3);
        if (hVarFindLiteExtensionByNumber == null) {
            return G(tag, data, position, limit, rca.a(message), registers);
        }
        mq6.e eVar = (mq6.e) message;
        eVar.i0();
        return f(tag, data, position, limit, eVar, hVarFindLiteExtensionByNumber, unknownFieldSchema, registers);
    }

    public static int h(byte[] data, int position) {
        return ((data[position + 3] & 255) << 24) | (data[position] & 255) | ((data[position + 1] & 255) << 8) | ((data[position + 2] & 255) << 16);
    }

    public static int i(int tag, byte[] data, int position, int limit, bx7.l<?> list, b registers) {
        jt7 jt7Var = (jt7) list;
        jt7Var.addInt(h(data, position));
        int i = position + 4;
        while (i < limit) {
            int I = I(data, i, registers);
            if (tag != registers.a) {
                break;
            }
            jt7Var.addInt(h(data, I));
            i = I + 4;
        }
        return i;
    }

    public static long j(byte[] data, int position) {
        return ((((long) data[position + 7]) & 255) << 56) | (((long) data[position]) & 255) | ((((long) data[position + 1]) & 255) << 8) | ((((long) data[position + 2]) & 255) << 16) | ((((long) data[position + 3]) & 255) << 24) | ((((long) data[position + 4]) & 255) << 32) | ((((long) data[position + 5]) & 255) << 40) | ((((long) data[position + 6]) & 255) << 48);
    }

    public static int k(int tag, byte[] data, int position, int limit, bx7.l<?> list, b registers) {
        j79 j79Var = (j79) list;
        j79Var.addLong(j(data, position));
        int i = position + 8;
        while (i < limit) {
            int I = I(data, i, registers);
            if (tag != registers.a) {
                break;
            }
            j79Var.addLong(j(data, I));
            i = I + 8;
        }
        return i;
    }

    public static float l(byte[] data, int position) {
        return Float.intBitsToFloat(h(data, position));
    }

    public static int m(int tag, byte[] data, int position, int limit, bx7.l<?> list, b registers) {
        ls5 ls5Var = (ls5) list;
        ls5Var.addFloat(l(data, position));
        int i = position + 4;
        while (i < limit) {
            int I = I(data, i, registers);
            if (tag != registers.a) {
                break;
            }
            ls5Var.addFloat(l(data, I));
            i = I + 4;
        }
        return i;
    }

    public static int n(c7e schema, byte[] data, int position, int limit, int endGroup, b registers) throws IOException {
        Object objNewInstance = schema.newInstance();
        int iN = N(objNewInstance, schema, data, position, limit, endGroup, registers);
        schema.makeImmutable(objNewInstance);
        registers.c = objNewInstance;
        return iN;
    }

    public static int o(c7e schema, int tag, byte[] data, int position, int limit, bx7.l<?> list, b registers) throws IOException {
        int i = (tag & (-8)) | 4;
        int iN = n(schema, data, position, limit, i, registers);
        list.add(registers.c);
        while (iN < limit) {
            int I = I(data, iN, registers);
            if (tag != registers.a) {
                break;
            }
            iN = n(schema, data, I, limit, i, registers);
            list.add(registers.c);
        }
        return iN;
    }

    public static int p(c7e schema, byte[] data, int position, int limit, b registers) throws IOException {
        Object objNewInstance = schema.newInstance();
        int iO = O(objNewInstance, schema, data, position, limit, registers);
        schema.makeImmutable(objNewInstance);
        registers.c = objNewInstance;
        return iO;
    }

    public static int q(c7e<?> schema, int tag, byte[] data, int position, int limit, bx7.l<?> list, b registers) throws IOException {
        int iP = p(schema, data, position, limit, registers);
        list.add(registers.c);
        while (iP < limit) {
            int I = I(data, iP, registers);
            if (tag != registers.a) {
                break;
            }
            iP = p(schema, data, I, limit, registers);
            list.add(registers.c);
        }
        return iP;
    }

    public static int r(byte[] data, int position, bx7.l<?> list, b registers) throws IOException {
        z81 z81Var = (z81) list;
        int I = I(data, position, registers);
        int i = registers.a + I;
        while (I < i) {
            I = L(data, I, registers);
            z81Var.addBoolean(registers.b != 0);
        }
        if (I == i) {
            return I;
        }
        throw i18.l();
    }

    public static int s(byte[] data, int position, bx7.l<?> list, b registers) throws IOException {
        dd4 dd4Var = (dd4) list;
        int I = I(data, position, registers);
        int i = registers.a + I;
        while (I < i) {
            dd4Var.addDouble(d(data, I));
            I += 8;
        }
        if (I == i) {
            return I;
        }
        throw i18.l();
    }

    public static void setRecursionLimit(int limit) {
        b = limit;
    }

    public static int t(byte[] data, int position, bx7.l<?> list, b registers) throws IOException {
        jt7 jt7Var = (jt7) list;
        int I = I(data, position, registers);
        int i = registers.a + I;
        while (I < i) {
            jt7Var.addInt(h(data, I));
            I += 4;
        }
        if (I == i) {
            return I;
        }
        throw i18.l();
    }

    public static int u(byte[] data, int position, bx7.l<?> list, b registers) throws IOException {
        j79 j79Var = (j79) list;
        int I = I(data, position, registers);
        int i = registers.a + I;
        while (I < i) {
            j79Var.addLong(j(data, I));
            I += 8;
        }
        if (I == i) {
            return I;
        }
        throw i18.l();
    }

    public static int v(byte[] data, int position, bx7.l<?> list, b registers) throws IOException {
        ls5 ls5Var = (ls5) list;
        int I = I(data, position, registers);
        int i = registers.a + I;
        while (I < i) {
            ls5Var.addFloat(l(data, I));
            I += 4;
        }
        if (I == i) {
            return I;
        }
        throw i18.l();
    }

    public static int w(byte[] data, int position, bx7.l<?> list, b registers) throws IOException {
        jt7 jt7Var = (jt7) list;
        int I = I(data, position, registers);
        int i = registers.a + I;
        while (I < i) {
            I = I(data, I, registers);
            jt7Var.addInt(n42.decodeZigZag32(registers.a));
        }
        if (I == i) {
            return I;
        }
        throw i18.l();
    }

    public static int x(byte[] data, int position, bx7.l<?> list, b registers) throws IOException {
        j79 j79Var = (j79) list;
        int I = I(data, position, registers);
        int i = registers.a + I;
        while (I < i) {
            I = L(data, I, registers);
            j79Var.addLong(n42.decodeZigZag64(registers.b));
        }
        if (I == i) {
            return I;
        }
        throw i18.l();
    }

    public static int y(byte[] data, int position, bx7.l<?> list, b registers) throws IOException {
        jt7 jt7Var = (jt7) list;
        int I = I(data, position, registers);
        int i = registers.a + I;
        while (I < i) {
            I = I(data, I, registers);
            jt7Var.addInt(registers.a);
        }
        if (I == i) {
            return I;
        }
        throw i18.l();
    }

    public static int z(byte[] data, int position, bx7.l<?> list, b registers) throws IOException {
        j79 j79Var = (j79) list;
        int I = I(data, position, registers);
        int i = registers.a + I;
        while (I < i) {
            I = L(data, I, registers);
            j79Var.addLong(registers.b);
        }
        if (I == i) {
            return I;
        }
        throw i18.l();
    }

    public static final class b {
        public int a;
        public long b;
        public Object c;
        public final q75 d;
        public int e;

        public b() {
            this.d = q75.getEmptyRegistry();
        }

        public b(q75 extensionRegistry) {
            extensionRegistry.getClass();
            this.d = extensionRegistry;
        }
    }
}
