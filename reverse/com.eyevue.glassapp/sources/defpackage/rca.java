package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public final class rca<T> implements c7e<T> {
    public static final int A = 256;
    public static final int B = 512;
    public static final int C = 1024;
    public static final int D = 2048;
    public static final int E = 4096;
    public static final int F = 51;
    public static final int r = 3;
    public static final int s = 20;
    public static final int t = 1048575;
    public static final int u = 267386880;
    public static final int v = 268435456;
    public static final int w = 536870912;
    public static final int x = Integer.MIN_VALUE;
    public static final int y = 1048575;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final lca e;
    public final boolean f;
    public final boolean g;
    public final bzc h;
    public final boolean i;
    public final int[] j;
    public final int k;
    public final int l;
    public final uva m;
    public final bw8 n;
    public final l2h<?, ?> o;
    public final u75<?> p;
    public final of9 q;
    public static final int[] z = new int[0];
    public static final Unsafe G = v3h.I();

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
                a[jwh.b.F.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[jwh.b.Z.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[jwh.b.C.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[jwh.b.g1.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[jwh.b.d.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[jwh.b.Y.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[jwh.b.m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[jwh.b.X.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[jwh.b.e.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[jwh.b.f.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[jwh.b.N.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[jwh.b.h1.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[jwh.b.i1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[jwh.b.L.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private rca(int[] buffer, Object[] objects, int minFieldNumber, int maxFieldNumber, lca defaultInstance, bzc syntax, boolean useCachedSizeField, int[] intArray, int checkInitialized, int mapFieldPositions, uva newInstanceSchema, bw8 listFieldSchema, l2h<?, ?> unknownFieldSchema, u75<?> extensionSchema, of9 mapFieldSchema) {
        this.a = buffer;
        this.b = objects;
        this.c = minFieldNumber;
        this.d = maxFieldNumber;
        this.g = defaultInstance instanceof mq6;
        this.h = syntax;
        this.f = extensionSchema != null && extensionSchema.e(defaultInstance);
        this.i = useCachedSizeField;
        this.j = intArray;
        this.k = checkInitialized;
        this.l = mapFieldPositions;
        this.m = newInstanceSchema;
        this.n = listFieldSchema;
        this.o = unknownFieldSchema;
        this.p = extensionSchema;
        this.e = defaultInstance;
        this.q = mapFieldSchema;
    }

    public static n2h a(Object message) {
        mq6 mq6Var = (mq6) message;
        n2h n2hVar = mq6Var.unknownFields;
        if (n2hVar != n2h.getDefaultInstance()) {
            return n2hVar;
        }
        n2h n2hVarG = n2h.g();
        mq6Var.unknownFields = n2hVarG;
        return n2hVarG;
    }

    private boolean arePresentForEquals(T message, T other, int pos) {
        return isFieldPresent(message, pos) == isFieldPresent(other, pos);
    }

    private static <T> boolean booleanAt(T message, long offset) {
        return v3h.q(message, offset);
    }

    public static <T> rca<T> c(Class<T> messageClass, hca messageInfo, uva newInstanceSchema, bw8 listFieldSchema, l2h<?, ?> unknownFieldSchema, u75<?> extensionSchema, of9 mapFieldSchema) {
        return messageInfo instanceof f7d ? e((f7d) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema) : d((inf) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    private static void checkMutable(Object message) {
        if (isMutable(message)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + message);
    }

    public static <T> rca<T> d(inf messageInfo, uva newInstanceSchema, bw8 listFieldSchema, l2h<?, ?> unknownFieldSchema, u75<?> extensionSchema, of9 mapFieldSchema) {
        int fieldNumber;
        int fieldNumber2;
        lg5[] fields = messageInfo.getFields();
        if (fields.length == 0) {
            fieldNumber = 0;
            fieldNumber2 = 0;
        } else {
            fieldNumber = fields[0].getFieldNumber();
            fieldNumber2 = fields[fields.length - 1].getFieldNumber();
        }
        int length = fields.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i = 0;
        int i2 = 0;
        for (lg5 lg5Var : fields) {
            if (lg5Var.getType() == eh5.S1) {
                i++;
            } else if (lg5Var.getType().id() >= 18 && lg5Var.getType().id() <= 49) {
                i2++;
            }
        }
        int[] iArr2 = i > 0 ? new int[i] : null;
        int[] iArr3 = i2 > 0 ? new int[i2] : null;
        int[] checkInitialized = messageInfo.getCheckInitialized();
        if (checkInitialized == null) {
            checkInitialized = z;
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i3 < fields.length) {
            lg5 lg5Var2 = fields[i3];
            int fieldNumber3 = lg5Var2.getFieldNumber();
            storeFieldData(lg5Var2, iArr, i4, objArr);
            if (i5 < checkInitialized.length && checkInitialized[i5] == fieldNumber3) {
                checkInitialized[i5] = i4;
                i5++;
            }
            if (lg5Var2.getType() == eh5.S1) {
                iArr2[i6] = i4;
                i6++;
            } else {
                if (lg5Var2.getType().id() >= 18 && lg5Var2.getType().id() <= 49) {
                    iArr3[i7] = (int) v3h.N(lg5Var2.getField());
                    i7++;
                }
                i3++;
                i4 += 3;
            }
            i3++;
            i4 += 3;
        }
        if (iArr2 == null) {
            iArr2 = z;
        }
        if (iArr3 == null) {
            iArr3 = z;
        }
        int[] iArr4 = new int[checkInitialized.length + iArr2.length + iArr3.length];
        System.arraycopy(checkInitialized, 0, iArr4, 0, checkInitialized.length);
        System.arraycopy(iArr2, 0, iArr4, checkInitialized.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, checkInitialized.length + iArr2.length, iArr3.length);
        return new rca<>(iArr, objArr, fieldNumber, fieldNumber2, messageInfo.getDefaultInstance(), messageInfo.getSyntax(), true, iArr4, checkInitialized.length, checkInitialized.length + iArr2.length, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int decodeMapEntry(byte[] data, int position, int limit, gf9.b<K, V> metadata, Map<K, V> target, y50.b registers) throws IOException {
        int iH;
        int I = y50.I(data, position, registers);
        int i = registers.a;
        if (i < 0 || i > limit - I) {
            throw i18.l();
        }
        int i2 = I + i;
        Object obj = metadata.b;
        Object obj2 = metadata.d;
        while (I < i2) {
            int i3 = I + 1;
            int i4 = data[I];
            if (i4 < 0) {
                iH = y50.H(i4, data, i3, registers);
                i4 = registers.a;
            } else {
                iH = i3;
            }
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i5 != 1) {
                if (i5 == 2 && i6 == metadata.c.getWireType()) {
                    I = decodeMapEntryValue(data, iH, limit, metadata.c, metadata.d.getClass(), registers);
                    obj2 = registers.c;
                } else {
                    I = y50.P(i4, data, iH, limit, registers);
                }
            } else if (i6 == metadata.a.getWireType()) {
                I = decodeMapEntryValue(data, iH, limit, metadata.a, null, registers);
                obj = registers.c;
            } else {
                I = y50.P(i4, data, iH, limit, registers);
            }
        }
        if (I != i2) {
            throw i18.h();
        }
        target.put(obj, obj2);
        return i2;
    }

    private int decodeMapEntryValue(byte[] data, int position, int limit, jwh.b fieldType, Class<?> messageType, y50.b registers) throws IOException {
        switch (a.a[fieldType.ordinal()]) {
            case 1:
                int iL = y50.L(data, position, registers);
                registers.c = Boolean.valueOf(registers.b != 0);
                return iL;
            case 2:
                return y50.b(data, position, registers);
            case 3:
                registers.c = Double.valueOf(y50.d(data, position));
                return position + 8;
            case 4:
            case 5:
                registers.c = Integer.valueOf(y50.h(data, position));
                return position + 4;
            case 6:
            case 7:
                registers.c = Long.valueOf(y50.j(data, position));
                return position + 8;
            case 8:
                registers.c = Float.valueOf(y50.l(data, position));
                return position + 4;
            case 9:
            case 10:
            case 11:
                int I = y50.I(data, position, registers);
                registers.c = Integer.valueOf(registers.a);
                return I;
            case 12:
            case 13:
                int iL2 = y50.L(data, position, registers);
                registers.c = Long.valueOf(registers.b);
                return iL2;
            case 14:
                return y50.p(ezc.getInstance().schemaFor((Class) messageType), data, position, limit, registers);
            case 15:
                int I2 = y50.I(data, position, registers);
                registers.c = Integer.valueOf(n42.decodeZigZag32(registers.a));
                return I2;
            case 16:
                int iL3 = y50.L(data, position, registers);
                registers.c = Long.valueOf(n42.decodeZigZag64(registers.b));
                return iL3;
            case 17:
                return y50.F(data, position, registers);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private static <T> double doubleAt(T message, long offset) {
        return v3h.v(message, offset);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0249  */
    /* JADX WARN: Code duplicated, block: B:123:0x024e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0264  */
    /* JADX WARN: Code duplicated, block: B:127:0x0267  */
    public static <T> rca<T> e(f7d messageInfo, uva newInstanceSchema, bw8 listFieldSchema, l2h<?, ?> unknownFieldSchema, u75<?> extensionSchema, of9 mapFieldSchema) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        int i15;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int i19;
        int i20;
        int iObjectFieldOffset2;
        Field fieldReflectField;
        int i21;
        char cCharAt9;
        int i22;
        int i23;
        int i24;
        Object obj;
        Field fieldReflectField2;
        int i25;
        Object obj2;
        Field fieldReflectField3;
        int i26;
        char cCharAt10;
        int i27;
        char cCharAt11;
        int i28;
        char cCharAt12;
        int i29;
        char cCharAt13;
        String strB = messageInfo.b();
        int length = strB.length();
        char c = 55296;
        if (strB.charAt(0) >= 55296) {
            int i30 = 1;
            while (true) {
                i = i30 + 1;
                if (strB.charAt(i30) < 55296) {
                    break;
                }
                i30 = i;
            }
        } else {
            i = 1;
        }
        int i31 = i + 1;
        int iCharAt3 = strB.charAt(i);
        if (iCharAt3 >= 55296) {
            int i32 = iCharAt3 & nu2.r;
            int i33 = 13;
            while (true) {
                i29 = i31 + 1;
                cCharAt13 = strB.charAt(i31);
                if (cCharAt13 < 55296) {
                    break;
                }
                i32 |= (cCharAt13 & 8191) << i33;
                i33 += 13;
                i31 = i29;
            }
            iCharAt3 = i32 | (cCharAt13 << i33);
            i31 = i29;
        }
        if (iCharAt3 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            i5 = 0;
            i6 = 0;
            i2 = 0;
            i4 = 0;
            iArr = z;
            i3 = 0;
        } else {
            int i34 = i31 + 1;
            int iCharAt4 = strB.charAt(i31);
            if (iCharAt4 >= 55296) {
                int i35 = iCharAt4 & nu2.r;
                int i36 = 13;
                while (true) {
                    i14 = i34 + 1;
                    cCharAt8 = strB.charAt(i34);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i35 |= (cCharAt8 & 8191) << i36;
                    i36 += 13;
                    i34 = i14;
                }
                iCharAt4 = i35 | (cCharAt8 << i36);
                i34 = i14;
            }
            int i37 = i34 + 1;
            int iCharAt5 = strB.charAt(i34);
            if (iCharAt5 >= 55296) {
                int i38 = iCharAt5 & nu2.r;
                int i39 = 13;
                while (true) {
                    i13 = i37 + 1;
                    cCharAt7 = strB.charAt(i37);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt7 & 8191) << i39;
                    i39 += 13;
                    i37 = i13;
                }
                iCharAt5 = i38 | (cCharAt7 << i39);
                i37 = i13;
            }
            int i40 = i37 + 1;
            int iCharAt6 = strB.charAt(i37);
            if (iCharAt6 >= 55296) {
                int i41 = iCharAt6 & nu2.r;
                int i42 = 13;
                while (true) {
                    i12 = i40 + 1;
                    cCharAt6 = strB.charAt(i40);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt6 & 8191) << i42;
                    i42 += 13;
                    i40 = i12;
                }
                iCharAt6 = i41 | (cCharAt6 << i42);
                i40 = i12;
            }
            int i43 = i40 + 1;
            int iCharAt7 = strB.charAt(i40);
            if (iCharAt7 >= 55296) {
                int i44 = iCharAt7 & nu2.r;
                int i45 = 13;
                while (true) {
                    i11 = i43 + 1;
                    cCharAt5 = strB.charAt(i43);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt5 & 8191) << i45;
                    i45 += 13;
                    i43 = i11;
                }
                iCharAt7 = i44 | (cCharAt5 << i45);
                i43 = i11;
            }
            int i46 = i43 + 1;
            iCharAt = strB.charAt(i43);
            if (iCharAt >= 55296) {
                int i47 = iCharAt & nu2.r;
                int i48 = 13;
                while (true) {
                    i10 = i46 + 1;
                    cCharAt4 = strB.charAt(i46);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt4 & 8191) << i48;
                    i48 += 13;
                    i46 = i10;
                }
                iCharAt = i47 | (cCharAt4 << i48);
                i46 = i10;
            }
            int i49 = i46 + 1;
            iCharAt2 = strB.charAt(i46);
            if (iCharAt2 >= 55296) {
                int i50 = iCharAt2 & nu2.r;
                int i51 = 13;
                while (true) {
                    i9 = i49 + 1;
                    cCharAt3 = strB.charAt(i49);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt3 & 8191) << i51;
                    i51 += 13;
                    i49 = i9;
                }
                iCharAt2 = i50 | (cCharAt3 << i51);
                i49 = i9;
            }
            int i52 = i49 + 1;
            int iCharAt8 = strB.charAt(i49);
            if (iCharAt8 >= 55296) {
                int i53 = iCharAt8 & nu2.r;
                int i54 = 13;
                while (true) {
                    i8 = i52 + 1;
                    cCharAt2 = strB.charAt(i52);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt2 & 8191) << i54;
                    i54 += 13;
                    i52 = i8;
                }
                iCharAt8 = i53 | (cCharAt2 << i54);
                i52 = i8;
            }
            int i55 = i52 + 1;
            int iCharAt9 = strB.charAt(i52);
            if (iCharAt9 >= 55296) {
                int i56 = iCharAt9 & nu2.r;
                int i57 = 13;
                while (true) {
                    i7 = i55 + 1;
                    cCharAt = strB.charAt(i55);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i56 |= (cCharAt & 8191) << i57;
                    i57 += 13;
                    i55 = i7;
                }
                iCharAt9 = i56 | (cCharAt << i57);
                i55 = i7;
            }
            i2 = (iCharAt4 * 2) + iCharAt5;
            i3 = iCharAt4;
            iArr = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i4 = iCharAt9;
            i31 = i55;
            i5 = iCharAt6;
            i6 = iCharAt7;
        }
        Unsafe unsafe = G;
        Object[] objArrA = messageInfo.a();
        Class<?> cls = messageInfo.getDefaultInstance().getClass();
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i58 = i4 + iCharAt2;
        int i59 = i4;
        int i60 = i58;
        int i61 = 0;
        int i62 = 0;
        while (i31 < length) {
            int i63 = i31 + 1;
            int iCharAt10 = strB.charAt(i31);
            if (iCharAt10 >= c) {
                int i64 = iCharAt10 & nu2.r;
                int i65 = i63;
                int i66 = 13;
                while (true) {
                    i28 = i65 + 1;
                    cCharAt12 = strB.charAt(i65);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i64 |= (cCharAt12 & 8191) << i66;
                    i66 += 13;
                    i65 = i28;
                }
                iCharAt10 = i64 | (cCharAt12 << i66);
                i15 = i28;
            } else {
                i15 = i63;
            }
            int i67 = i15 + 1;
            int iCharAt11 = strB.charAt(i15);
            if (iCharAt11 >= c) {
                int i68 = iCharAt11 & nu2.r;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i27 = i69 + 1;
                    cCharAt11 = strB.charAt(i69);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i68 |= (cCharAt11 & 8191) << i70;
                    i70 += 13;
                    i69 = i27;
                }
                iCharAt11 = i68 | (cCharAt11 << i70);
                i16 = i27;
            } else {
                i16 = i67;
            }
            int i71 = iCharAt11 & 255;
            int i72 = length;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i61] = i62;
                i61++;
            }
            int i73 = i61;
            if (i71 >= 51) {
                int i74 = i16 + 1;
                int iCharAt12 = strB.charAt(i16);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i75 = iCharAt12 & nu2.r;
                    int i76 = 13;
                    while (true) {
                        i26 = i74 + 1;
                        cCharAt10 = strB.charAt(i74);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i75 |= (cCharAt10 & 8191) << i76;
                        i76 += 13;
                        i74 = i26;
                        c2 = 55296;
                    }
                    iCharAt12 = i75 | (cCharAt10 << i76);
                    i74 = i26;
                }
                int i77 = i71 - 51;
                int i78 = i74;
                if (i77 == 9 || i77 == 17) {
                    i23 = i2 + 1;
                    objArr[((i62 / 3) * 2) + 1] = objArrA[i2];
                } else {
                    if (i77 == 12 && (messageInfo.getSyntax().equals(bzc.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i23 = i2 + 1;
                        objArr[((i62 / 3) * 2) + 1] = objArrA[i2];
                    }
                    i24 = iCharAt12 * 2;
                    obj = objArrA[i24];
                    if (obj instanceof Field) {
                        fieldReflectField2 = (Field) obj;
                    } else {
                        fieldReflectField2 = reflectField(cls, (String) obj);
                        objArrA[i24] = fieldReflectField2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField2);
                    i25 = i24 + 1;
                    obj2 = objArrA[i25];
                    if (obj2 instanceof Field) {
                        fieldReflectField3 = (Field) obj2;
                    } else {
                        fieldReflectField3 = reflectField(cls, (String) obj2);
                        objArrA[i25] = fieldReflectField3;
                    }
                    i18 = i6;
                    i17 = i2;
                    i19 = i78;
                    strB = strB;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField3);
                    i20 = 0;
                }
                i2 = i23;
                i24 = iCharAt12 * 2;
                obj = objArrA[i24];
                if (obj instanceof Field) {
                    fieldReflectField2 = (Field) obj;
                } else {
                    fieldReflectField2 = reflectField(cls, (String) obj);
                    objArrA[i24] = fieldReflectField2;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField2);
                i25 = i24 + 1;
                obj2 = objArrA[i25];
                if (obj2 instanceof Field) {
                    fieldReflectField3 = (Field) obj2;
                } else {
                    fieldReflectField3 = reflectField(cls, (String) obj2);
                    objArrA[i25] = fieldReflectField3;
                }
                i18 = i6;
                i17 = i2;
                i19 = i78;
                strB = strB;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField3);
                i20 = 0;
            } else {
                i17 = i2 + 1;
                Field fieldReflectField4 = reflectField(cls, (String) objArrA[i2]);
                if (i71 == 9 || i71 == 17) {
                    i18 = i6;
                    objArr[((i62 / 3) * 2) + 1] = fieldReflectField4.getType();
                } else {
                    if (i71 == 27 || i71 == 49) {
                        i18 = i6;
                        i22 = i2 + 2;
                        objArr[((i62 / 3) * 2) + 1] = objArrA[i17];
                    } else if (i71 == 12 || i71 == 30 || i71 == 44) {
                        i18 = i6;
                        if (messageInfo.getSyntax() == bzc.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i22 = i2 + 2;
                            objArr[((i62 / 3) * 2) + 1] = objArrA[i17];
                        }
                    } else {
                        if (i71 == 50) {
                            int i79 = i59 + 1;
                            iArr[i59] = i62;
                            int i80 = (i62 / 3) * 2;
                            int i81 = i2 + 2;
                            objArr[i80] = objArrA[i17];
                            if ((iCharAt11 & 2048) != 0) {
                                i17 = i2 + 3;
                                objArr[i80 + 1] = objArrA[i81];
                                i59 = i79;
                            } else {
                                i59 = i79;
                                i17 = i81;
                            }
                        }
                        i18 = i6;
                    }
                    i17 = i22;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldReflectField4);
                if ((iCharAt11 & 4096) == 0 || i71 > 17) {
                    iObjectFieldOffset = 1048575;
                    i19 = i16;
                    i20 = 0;
                } else {
                    i19 = i16 + 1;
                    int iCharAt13 = strB.charAt(i16);
                    if (iCharAt13 >= 55296) {
                        int i82 = iCharAt13 & nu2.r;
                        int i83 = 13;
                        while (true) {
                            i21 = i19 + 1;
                            cCharAt9 = strB.charAt(i19);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i82 |= (cCharAt9 & 8191) << i83;
                            i83 += 13;
                            i19 = i21;
                        }
                        iCharAt13 = i82 | (cCharAt9 << i83);
                        i19 = i21;
                    }
                    int i84 = (i3 * 2) + (iCharAt13 / 32);
                    Object obj3 = objArrA[i84];
                    if (obj3 instanceof Field) {
                        fieldReflectField = (Field) obj3;
                    } else {
                        fieldReflectField = reflectField(cls, (String) obj3);
                        objArrA[i84] = fieldReflectField;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField);
                    i20 = iCharAt13 % 32;
                }
                if (i71 >= 18 && i71 <= 49) {
                    iArr[i60] = iObjectFieldOffset3;
                    i60++;
                }
                iObjectFieldOffset2 = iObjectFieldOffset3;
            }
            int i85 = i62 + 1;
            iArr2[i62] = iCharAt10;
            int i86 = i62 + 2;
            int i87 = i3;
            iArr2[i85] = iObjectFieldOffset2 | (i71 << 20) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0);
            i62 += 3;
            iArr2[i86] = iObjectFieldOffset | (i20 << 20);
            i31 = i19;
            strB = strB;
            i2 = i17;
            length = i72;
            i6 = i18;
            i61 = i73;
            i3 = i87;
            i5 = i5;
            c = 55296;
        }
        return new rca<>(iArr2, objArr, i5, i6, messageInfo.getDefaultInstance(), messageInfo.getSyntax(), false, iArr, i4, i58, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    private <UT, UB> UB filterMapUnknownEnumValues(Object obj, int i, UB ub, l2h<UT, UB> l2hVar, Object obj2) {
        bx7.e enumFieldVerifier;
        int iNumberAt = numberAt(i);
        Object objF = v3h.F(obj, offset(typeAndOffsetAt(i)));
        return (objF == null || (enumFieldVerifier = getEnumFieldVerifier(i)) == null) ? ub : (UB) filterUnknownEnumMap(i, iNumberAt, this.q.forMutableMapData(objF), enumFieldVerifier, ub, l2hVar, obj2);
    }

    private <K, V, UT, UB> UB filterUnknownEnumMap(int i, int i2, Map<K, V> map, bx7.e eVar, UB ub, l2h<UT, UB> l2hVar, Object obj) {
        gf9.b<?, ?> bVarForMapMetadata = this.q.forMapMetadata(getMapFieldDefaultEntry(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = l2hVar.f(obj);
                }
                vi1.h hVarG = vi1.g(gf9.a(bVarForMapMetadata, next.getKey(), next.getValue()));
                try {
                    gf9.e(hVarG.getCodedOutput(), bVarForMapMetadata, next.getKey(), next.getValue());
                    l2hVar.d(ub, i2, hVarG.build());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    private static <T> float floatAt(T message, long offset) {
        return v3h.x(message, offset);
    }

    private bx7.e getEnumFieldVerifier(int pos) {
        return (bx7.e) this.b[((pos / 3) * 2) + 1];
    }

    private Object getMapFieldDefaultEntry(int pos) {
        return this.b[(pos / 3) * 2];
    }

    private c7e getMessageFieldSchema(int pos) {
        int i = (pos / 3) * 2;
        c7e c7eVar = (c7e) this.b[i];
        if (c7eVar != null) {
            return c7eVar;
        }
        c7e<T> c7eVarSchemaFor = ezc.getInstance().schemaFor((Class) this.b[i + 1]);
        this.b[i] = c7eVarSchemaFor;
        return c7eVarSchemaFor;
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(l2h<UT, UB> schema, T message) {
        return schema.h(schema.g(message));
    }

    private static <T> int intAt(T message, long offset) {
        return v3h.A(message, offset);
    }

    private static boolean isEnforceUtf8(int value) {
        return (value & 536870912) != 0;
    }

    private boolean isFieldPresent(T message, int pos, int presenceFieldOffset, int presenceField, int presenceMask) {
        if (presenceFieldOffset == 1048575) {
            return isFieldPresent(message, pos);
        }
        return (presenceField & presenceMask) != 0;
    }

    private static boolean isLegacyEnumIsClosed(int value) {
        return (value & Integer.MIN_VALUE) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean isListInitialized(Object message, int typeAndOffset, int pos) {
        List list = (List) v3h.F(message, offset(typeAndOffset));
        if (list.isEmpty()) {
            return true;
        }
        c7e messageFieldSchema = getMessageFieldSchema(pos);
        for (int i = 0; i < list.size(); i++) {
            if (!messageFieldSchema.isInitialized(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [c7e] */
    private boolean isMapInitialized(T t2, int i, int i2) {
        Map<?, ?> mapForMapData = this.q.forMapData(v3h.F(t2, offset(i)));
        if (mapForMapData.isEmpty()) {
            return true;
        }
        if (this.q.forMapMetadata(getMapFieldDefaultEntry(i2)).c.getJavaType() != jwh.c.MESSAGE) {
            return true;
        }
        ?? SchemaFor = 0;
        for (Object obj : mapForMapData.values()) {
            if (SchemaFor == 0) {
                SchemaFor = SchemaFor;
                SchemaFor = ezc.getInstance().schemaFor((Class) obj.getClass());
            }
            SchemaFor = SchemaFor;
            if (!SchemaFor.isInitialized(obj)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isMutable(Object message) {
        if (message == null) {
            return false;
        }
        if (message instanceof mq6) {
            return ((mq6) message).D();
        }
        return true;
    }

    private boolean isOneofCaseEqual(T message, T other, int pos) {
        long jPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(pos) & 1048575;
        return v3h.A(message, jPresenceMaskAndOffsetAt) == v3h.A(other, jPresenceMaskAndOffsetAt);
    }

    private boolean isOneofPresent(T message, int fieldNumber, int pos) {
        return v3h.A(message, (long) (presenceMaskAndOffsetAt(pos) & 1048575)) == fieldNumber;
    }

    private static boolean isRequired(int value) {
        return (value & 268435456) != 0;
    }

    private static <T> long longAt(T message, long offset) {
        return v3h.D(message, offset);
    }

    /* JADX WARN: Code duplicated, block: B:170:0x064b A[Catch: all -> 0x0671, TRY_LEAVE, TryCatch #0 {all -> 0x0671, blocks: (B:168:0x0645, B:170:0x064b, B:182:0x0675, B:183:0x067a), top: B:204:0x0645 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0658 A[LOOP:2: B:173:0x0654->B:175:0x0658, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:177:0x066d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0673 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x0675 A[Catch: all -> 0x0671, TRY_ENTER, TryCatch #0 {all -> 0x0671, blocks: (B:168:0x0645, B:170:0x064b, B:182:0x0675, B:183:0x067a), top: B:204:0x0645 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x0687 A[LOOP:3: B:186:0x0683->B:188:0x0687, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:190:0x069c  */
    /* JADX WARN: Code duplicated, block: B:198:0x06b1 A[LOOP:4: B:196:0x06ad->B:198:0x06b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:200:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:227:0x0651 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x0680 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends bh5.c<ET>> void mergeFromHelper(l2h<UT, UB> unknownFieldSchema, u75<ET> extensionSchema, T message, c9d reader, q75 extensionRegistry) throws Throwable {
        T t2;
        l2h l2hVar;
        int i;
        Object objFilterMapUnknownEnumValues;
        T t3;
        q75 q75Var;
        int i2;
        Object objFilterMapUnknownEnumValues2;
        int i3;
        Object objFilterMapUnknownEnumValues3;
        Object obj;
        l2h l2hVar2 = unknownFieldSchema;
        T t4 = message;
        q75 q75Var2 = extensionRegistry;
        Object objF = null;
        Object obj2 = null;
        while (true) {
            try {
                int fieldNumber = reader.getFieldNumber();
                int iPositionForFieldNumber = positionForFieldNumber(fieldNumber);
                if (iPositionForFieldNumber >= 0) {
                    t2 = t4;
                    try {
                        int iTypeAndOffsetAt = typeAndOffsetAt(iPositionForFieldNumber);
                        try {
                            switch (type(iTypeAndOffsetAt)) {
                                case 0:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    v3h.T(t2, offset(iTypeAndOffsetAt), reader.readDouble());
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 1:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    v3h.V(t2, offset(iTypeAndOffsetAt), reader.readFloat());
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 2:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    v3h.b0(t2, offset(iTypeAndOffsetAt), reader.readInt64());
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 3:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    v3h.b0(t2, offset(iTypeAndOffsetAt), reader.readUInt64());
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 4:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    v3h.Y(t2, offset(iTypeAndOffsetAt), reader.readInt32());
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 5:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    v3h.b0(t2, offset(iTypeAndOffsetAt), reader.readFixed64());
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 6:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    v3h.Y(t2, offset(iTypeAndOffsetAt), reader.readFixed32());
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 7:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    v3h.O(t2, offset(iTypeAndOffsetAt), reader.readBool());
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 8:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    readString(t2, iTypeAndOffsetAt, reader);
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 9:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    lca lcaVar = (lca) mutableMessageFieldForMerge(t2, iPositionForFieldNumber);
                                    reader.mergeMessageField(lcaVar, getMessageFieldSchema(iPositionForFieldNumber), q75Var);
                                    storeMessageField(t2, iPositionForFieldNumber, lcaVar);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 10:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    v3h.d0(t2, offset(iTypeAndOffsetAt), reader.readBytes());
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 11:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    v3h.Y(t2, offset(iTypeAndOffsetAt), reader.readUInt32());
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 12:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    int i4 = reader.readEnum();
                                    bx7.e enumFieldVerifier = getEnumFieldVerifier(iPositionForFieldNumber);
                                    if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i4)) {
                                        v3h.Y(t2, offset(iTypeAndOffsetAt), i4);
                                        setFieldPresent(t2, iPositionForFieldNumber);
                                        objF = obj;
                                    } else {
                                        objF = q7e.I(t2, fieldNumber, i4, obj, l2hVar);
                                    }
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 13:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    v3h.Y(t2, offset(iTypeAndOffsetAt), reader.readSFixed32());
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 14:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    v3h.b0(t2, offset(iTypeAndOffsetAt), reader.readSFixed64());
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 15:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    v3h.Y(t2, offset(iTypeAndOffsetAt), reader.readSInt32());
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 16:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    v3h.b0(t2, offset(iTypeAndOffsetAt), reader.readSInt64());
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 17:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    lca lcaVar2 = (lca) mutableMessageFieldForMerge(t2, iPositionForFieldNumber);
                                    reader.mergeGroupField(lcaVar2, getMessageFieldSchema(iPositionForFieldNumber), q75Var);
                                    storeMessageField(t2, iPositionForFieldNumber, lcaVar2);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 18:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readDoubleList(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 19:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readFloatList(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 20:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readInt64List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 21:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readUInt64List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 22:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readInt32List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 23:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readFixed64List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 24:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readFixed32List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 25:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readBoolList(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 26:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    readStringList(t2, iTypeAndOffsetAt, reader);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 27:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    readMessageList(message, iTypeAndOffsetAt, reader, getMessageFieldSchema(iPositionForFieldNumber), extensionRegistry);
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 28:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readBytesList(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 29:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readUInt32List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 30:
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    List<Integer> listMutableListAt = this.n.mutableListAt(t2, offset(iTypeAndOffsetAt));
                                    reader.readEnumList(listMutableListAt);
                                    objF = q7e.C(message, fieldNumber, listMutableListAt, getEnumFieldVerifier(iPositionForFieldNumber), objF, unknownFieldSchema);
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 31:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readSFixed32List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 32:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readSFixed64List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 33:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readSInt32List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 34:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readSInt64List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 35:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readDoubleList(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 36:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readFloatList(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 37:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readInt64List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 38:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readUInt64List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 39:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readInt32List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 40:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readFixed64List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 41:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readFixed32List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 42:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readBoolList(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 43:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readUInt32List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 44:
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    List<Integer> listMutableListAt2 = this.n.mutableListAt(t2, offset(iTypeAndOffsetAt));
                                    reader.readEnumList(listMutableListAt2);
                                    objF = q7e.C(message, fieldNumber, listMutableListAt2, getEnumFieldVerifier(iPositionForFieldNumber), objF, unknownFieldSchema);
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 45:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readSFixed32List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 46:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readSFixed64List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 47:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readSInt32List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 48:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    reader.readSInt64List(this.n.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 49:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    try {
                                        readGroupList(message, offset(iTypeAndOffsetAt), reader, getMessageFieldSchema(iPositionForFieldNumber), extensionRegistry);
                                        objF = obj;
                                    } catch (i18.a unused) {
                                        objF = obj;
                                        try {
                                            if (!l2hVar.p(reader)) {
                                                if (objF == null) {
                                                    objF = l2hVar.f(t2);
                                                }
                                                if (!l2hVar.l(objF, reader, 0)) {
                                                    objFilterMapUnknownEnumValues2 = objF;
                                                    for (i2 = this.k; i2 < this.l; i2++) {
                                                        objFilterMapUnknownEnumValues2 = filterMapUnknownEnumValues(message, this.j[i2], objFilterMapUnknownEnumValues2, unknownFieldSchema, message);
                                                    }
                                                    if (objFilterMapUnknownEnumValues2 != null) {
                                                        l2hVar.n(t2, objFilterMapUnknownEnumValues2);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            } else if (!reader.skipField()) {
                                                objFilterMapUnknownEnumValues3 = objF;
                                                for (i3 = this.k; i3 < this.l; i3++) {
                                                    objFilterMapUnknownEnumValues3 = filterMapUnknownEnumValues(message, this.j[i3], objFilterMapUnknownEnumValues3, unknownFieldSchema, message);
                                                }
                                                if (objFilterMapUnknownEnumValues3 != null) {
                                                    l2hVar.n(t2, objFilterMapUnknownEnumValues3);
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        objF = obj;
                                        objFilterMapUnknownEnumValues = objF;
                                        for (i = this.k; i < this.l; i++) {
                                            objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(message, this.j[i], objFilterMapUnknownEnumValues, unknownFieldSchema, message);
                                        }
                                        if (objFilterMapUnknownEnumValues != null) {
                                            l2hVar.n(t2, objFilterMapUnknownEnumValues);
                                        }
                                        throw th;
                                    }
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 50:
                                    obj = objF;
                                    q75Var = q75Var2;
                                    try {
                                        mergeMap(message, iPositionForFieldNumber, getMapFieldDefaultEntry(iPositionForFieldNumber), extensionRegistry, reader);
                                        l2hVar = l2hVar2;
                                        objF = obj;
                                    } catch (i18.a unused2) {
                                        l2hVar = l2hVar2;
                                        objF = obj;
                                        if (!l2hVar.p(reader)) {
                                            if (objF == null) {
                                                objF = l2hVar.f(t2);
                                            }
                                            if (!l2hVar.l(objF, reader, 0)) {
                                                objFilterMapUnknownEnumValues2 = objF;
                                                while (i2 < this.l) {
                                                    objFilterMapUnknownEnumValues2 = filterMapUnknownEnumValues(message, this.j[i2], objFilterMapUnknownEnumValues2, unknownFieldSchema, message);
                                                }
                                                if (objFilterMapUnknownEnumValues2 != null) {
                                                    l2hVar.n(t2, objFilterMapUnknownEnumValues2);
                                                    return;
                                                }
                                                return;
                                            }
                                        } else if (!reader.skipField()) {
                                            objFilterMapUnknownEnumValues3 = objF;
                                            while (i3 < this.l) {
                                                objFilterMapUnknownEnumValues3 = filterMapUnknownEnumValues(message, this.j[i3], objFilterMapUnknownEnumValues3, unknownFieldSchema, message);
                                            }
                                            if (objFilterMapUnknownEnumValues3 != null) {
                                                l2hVar.n(t2, objFilterMapUnknownEnumValues3);
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        l2hVar = l2hVar2;
                                        objF = obj;
                                        objFilterMapUnknownEnumValues = objF;
                                        while (i < this.l) {
                                            objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(message, this.j[i], objFilterMapUnknownEnumValues, unknownFieldSchema, message);
                                        }
                                        if (objFilterMapUnknownEnumValues != null) {
                                            l2hVar.n(t2, objFilterMapUnknownEnumValues);
                                        }
                                        throw th;
                                    }
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 51:
                                    v3h.d0(t2, offset(iTypeAndOffsetAt), Double.valueOf(reader.readDouble()));
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 52:
                                    v3h.d0(t2, offset(iTypeAndOffsetAt), Float.valueOf(reader.readFloat()));
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 53:
                                    v3h.d0(t2, offset(iTypeAndOffsetAt), Long.valueOf(reader.readInt64()));
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 54:
                                    v3h.d0(t2, offset(iTypeAndOffsetAt), Long.valueOf(reader.readUInt64()));
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 55:
                                    v3h.d0(t2, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readInt32()));
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 56:
                                    v3h.d0(t2, offset(iTypeAndOffsetAt), Long.valueOf(reader.readFixed64()));
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 57:
                                    v3h.d0(t2, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readFixed32()));
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 58:
                                    v3h.d0(t2, offset(iTypeAndOffsetAt), Boolean.valueOf(reader.readBool()));
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 59:
                                    readString(t2, iTypeAndOffsetAt, reader);
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 60:
                                    lca lcaVar3 = (lca) mutableOneofMessageFieldForMerge(t2, fieldNumber, iPositionForFieldNumber);
                                    reader.mergeMessageField(lcaVar3, getMessageFieldSchema(iPositionForFieldNumber), q75Var2);
                                    storeOneofMessageField(t2, fieldNumber, iPositionForFieldNumber, lcaVar3);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 61:
                                    v3h.d0(t2, offset(iTypeAndOffsetAt), reader.readBytes());
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 62:
                                    v3h.d0(t2, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readUInt32()));
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 63:
                                    int i5 = reader.readEnum();
                                    bx7.e enumFieldVerifier2 = getEnumFieldVerifier(iPositionForFieldNumber);
                                    if (enumFieldVerifier2 != null && !enumFieldVerifier2.isInRange(i5)) {
                                        objF = q7e.I(t2, fieldNumber, i5, objF, l2hVar2);
                                        q75Var = q75Var2;
                                        l2hVar = l2hVar2;
                                        q75Var2 = q75Var;
                                        l2hVar2 = l2hVar;
                                        t4 = t2;
                                    }
                                    v3h.d0(t2, offset(iTypeAndOffsetAt), Integer.valueOf(i5));
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 64:
                                    v3h.d0(t2, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readSFixed32()));
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 65:
                                    v3h.d0(t2, offset(iTypeAndOffsetAt), Long.valueOf(reader.readSFixed64()));
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 66:
                                    v3h.d0(t2, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readSInt32()));
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 67:
                                    v3h.d0(t2, offset(iTypeAndOffsetAt), Long.valueOf(reader.readSInt64()));
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                case 68:
                                    lca lcaVar4 = (lca) mutableOneofMessageFieldForMerge(t2, fieldNumber, iPositionForFieldNumber);
                                    reader.mergeGroupField(lcaVar4, getMessageFieldSchema(iPositionForFieldNumber), q75Var2);
                                    storeOneofMessageField(t2, fieldNumber, iPositionForFieldNumber, lcaVar4);
                                    obj = objF;
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    objF = obj;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                                default:
                                    if (objF == null) {
                                        try {
                                            objF = l2hVar2.f(t2);
                                            break;
                                        } catch (i18.a unused3) {
                                            q75Var = q75Var2;
                                            l2hVar = l2hVar2;
                                            if (!l2hVar.p(reader)) {
                                                if (objF == null) {
                                                    objF = l2hVar.f(t2);
                                                }
                                                if (!l2hVar.l(objF, reader, 0)) {
                                                    objFilterMapUnknownEnumValues2 = objF;
                                                    while (i2 < this.l) {
                                                        objFilterMapUnknownEnumValues2 = filterMapUnknownEnumValues(message, this.j[i2], objFilterMapUnknownEnumValues2, unknownFieldSchema, message);
                                                    }
                                                    if (objFilterMapUnknownEnumValues2 != null) {
                                                        l2hVar.n(t2, objFilterMapUnknownEnumValues2);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            } else if (!reader.skipField()) {
                                                objFilterMapUnknownEnumValues3 = objF;
                                                while (i3 < this.l) {
                                                    objFilterMapUnknownEnumValues3 = filterMapUnknownEnumValues(message, this.j[i3], objFilterMapUnknownEnumValues3, unknownFieldSchema, message);
                                                }
                                                if (objFilterMapUnknownEnumValues3 != null) {
                                                    l2hVar.n(t2, objFilterMapUnknownEnumValues3);
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            l2hVar = l2hVar2;
                                            objFilterMapUnknownEnumValues = objF;
                                            while (i < this.l) {
                                                objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(message, this.j[i], objFilterMapUnknownEnumValues, unknownFieldSchema, message);
                                            }
                                            if (objFilterMapUnknownEnumValues != null) {
                                                l2hVar.n(t2, objFilterMapUnknownEnumValues);
                                            }
                                            throw th;
                                        }
                                    }
                                    if (!l2hVar2.l(objF, reader, 0)) {
                                        Object objFilterMapUnknownEnumValues4 = objF;
                                        for (int i6 = this.k; i6 < this.l; i6++) {
                                            objFilterMapUnknownEnumValues4 = filterMapUnknownEnumValues(message, this.j[i6], objFilterMapUnknownEnumValues4, unknownFieldSchema, message);
                                        }
                                        if (objFilterMapUnknownEnumValues4 != null) {
                                            l2hVar2.n(t2, objFilterMapUnknownEnumValues4);
                                            return;
                                        }
                                        return;
                                    }
                                    q75Var = q75Var2;
                                    l2hVar = l2hVar2;
                                    q75Var2 = q75Var;
                                    l2hVar2 = l2hVar;
                                    t4 = t2;
                                    break;
                            }
                        } catch (i18.a unused4) {
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } else {
                    if (fieldNumber == Integer.MAX_VALUE) {
                        Object objFilterMapUnknownEnumValues5 = objF;
                        for (int i7 = this.k; i7 < this.l; i7++) {
                            objFilterMapUnknownEnumValues5 = filterMapUnknownEnumValues(message, this.j[i7], objFilterMapUnknownEnumValues5, unknownFieldSchema, message);
                        }
                        if (objFilterMapUnknownEnumValues5 != null) {
                            l2hVar2.n(t4, objFilterMapUnknownEnumValues5);
                            return;
                        }
                        return;
                    }
                    try {
                        Object objB = !this.f ? null : extensionSchema.b(q75Var2, this.e, fieldNumber);
                        if (objB != null) {
                            Object objD = obj2 == null ? extensionSchema.d(message) : obj2;
                            t3 = t4;
                            try {
                                objF = extensionSchema.g(message, reader, objB, extensionRegistry, objD, objF, unknownFieldSchema);
                                obj2 = objD;
                            } catch (Throwable th6) {
                                th = th6;
                                t2 = t3;
                                l2hVar = l2hVar2;
                                objFilterMapUnknownEnumValues = objF;
                                while (i < this.l) {
                                    objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(message, this.j[i], objFilterMapUnknownEnumValues, unknownFieldSchema, message);
                                }
                                if (objFilterMapUnknownEnumValues != null) {
                                    l2hVar.n(t2, objFilterMapUnknownEnumValues);
                                }
                                throw th;
                            }
                        } else {
                            t3 = t4;
                            if (!l2hVar2.p(reader)) {
                                if (objF == null) {
                                    objF = l2hVar2.f(t3);
                                }
                                if (!l2hVar2.l(objF, reader, 0)) {
                                }
                            } else if (!reader.skipField()) {
                            }
                        }
                        t4 = t3;
                    } catch (Throwable th7) {
                        th = th7;
                        t2 = t4;
                        l2hVar = l2hVar2;
                        objFilterMapUnknownEnumValues = objF;
                        while (i < this.l) {
                            objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(message, this.j[i], objFilterMapUnknownEnumValues, unknownFieldSchema, message);
                        }
                        if (objFilterMapUnknownEnumValues != null) {
                            l2hVar.n(t2, objFilterMapUnknownEnumValues);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th8) {
                th = th8;
            }
            objFilterMapUnknownEnumValues = objF;
            while (i < this.l) {
                objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(message, this.j[i], objFilterMapUnknownEnumValues, unknownFieldSchema, message);
            }
            if (objFilterMapUnknownEnumValues != null) {
                l2hVar.n(t2, objFilterMapUnknownEnumValues);
            }
            throw th;
        }
        int i8 = this.k;
        Object objFilterMapUnknownEnumValues6 = objF;
        while (i8 < this.l) {
            objFilterMapUnknownEnumValues6 = filterMapUnknownEnumValues(message, this.j[i8], objFilterMapUnknownEnumValues6, unknownFieldSchema, message);
            i8++;
            t3 = t3;
        }
        T t5 = t3;
        if (objFilterMapUnknownEnumValues6 != null) {
            l2hVar2.n(t5, objFilterMapUnknownEnumValues6);
        }
    }

    private final <K, V> void mergeMap(Object message, int pos, Object mapDefaultEntry, q75 extensionRegistry, c9d reader) throws IOException {
        long jOffset = offset(typeAndOffsetAt(pos));
        Object objF = v3h.F(message, jOffset);
        if (objF == null) {
            objF = this.q.newMapField(mapDefaultEntry);
            v3h.d0(message, jOffset, objF);
        } else if (this.q.isImmutable(objF)) {
            Object objNewMapField = this.q.newMapField(mapDefaultEntry);
            this.q.mergeFrom(objNewMapField, objF);
            v3h.d0(message, jOffset, objNewMapField);
            objF = objNewMapField;
        }
        reader.readMap(this.q.forMutableMapData(objF), this.q.forMapMetadata(mapDefaultEntry), extensionRegistry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void mergeMessage(T targetParent, T sourceParent, int pos) {
        if (isFieldPresent(sourceParent, pos)) {
            long jOffset = offset(typeAndOffsetAt(pos));
            Unsafe unsafe = G;
            Object object = unsafe.getObject(sourceParent, jOffset);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + numberAt(pos) + " is present but null: " + sourceParent);
            }
            c7e messageFieldSchema = getMessageFieldSchema(pos);
            if (!isFieldPresent(targetParent, pos)) {
                if (isMutable(object)) {
                    Object objNewInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(objNewInstance, object);
                    unsafe.putObject(targetParent, jOffset, objNewInstance);
                } else {
                    unsafe.putObject(targetParent, jOffset, object);
                }
                setFieldPresent(targetParent, pos);
                return;
            }
            Object object2 = unsafe.getObject(targetParent, jOffset);
            if (!isMutable(object2)) {
                Object objNewInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(targetParent, jOffset, objNewInstance2);
                object2 = objNewInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void mergeOneofMessage(T targetParent, T sourceParent, int pos) {
        int iNumberAt = numberAt(pos);
        if (isOneofPresent(sourceParent, iNumberAt, pos)) {
            long jOffset = offset(typeAndOffsetAt(pos));
            Unsafe unsafe = G;
            Object object = unsafe.getObject(sourceParent, jOffset);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + numberAt(pos) + " is present but null: " + sourceParent);
            }
            c7e messageFieldSchema = getMessageFieldSchema(pos);
            if (!isOneofPresent(targetParent, iNumberAt, pos)) {
                if (isMutable(object)) {
                    Object objNewInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(objNewInstance, object);
                    unsafe.putObject(targetParent, jOffset, objNewInstance);
                } else {
                    unsafe.putObject(targetParent, jOffset, object);
                }
                setOneofPresent(targetParent, iNumberAt, pos);
                return;
            }
            Object object2 = unsafe.getObject(targetParent, jOffset);
            if (!isMutable(object2)) {
                Object objNewInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(targetParent, jOffset, objNewInstance2);
                object2 = objNewInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
        }
    }

    private void mergeSingleField(T message, T other, int pos) {
        int iTypeAndOffsetAt = typeAndOffsetAt(pos);
        long jOffset = offset(iTypeAndOffsetAt);
        int iNumberAt = numberAt(pos);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                if (isFieldPresent(other, pos)) {
                    v3h.T(message, jOffset, v3h.v(other, jOffset));
                    setFieldPresent(message, pos);
                }
                break;
            case 1:
                if (isFieldPresent(other, pos)) {
                    v3h.V(message, jOffset, v3h.x(other, jOffset));
                    setFieldPresent(message, pos);
                }
                break;
            case 2:
                if (isFieldPresent(other, pos)) {
                    v3h.b0(message, jOffset, v3h.D(other, jOffset));
                    setFieldPresent(message, pos);
                }
                break;
            case 3:
                if (isFieldPresent(other, pos)) {
                    v3h.b0(message, jOffset, v3h.D(other, jOffset));
                    setFieldPresent(message, pos);
                }
                break;
            case 4:
                if (isFieldPresent(other, pos)) {
                    v3h.Y(message, jOffset, v3h.A(other, jOffset));
                    setFieldPresent(message, pos);
                }
                break;
            case 5:
                if (isFieldPresent(other, pos)) {
                    v3h.b0(message, jOffset, v3h.D(other, jOffset));
                    setFieldPresent(message, pos);
                }
                break;
            case 6:
                if (isFieldPresent(other, pos)) {
                    v3h.Y(message, jOffset, v3h.A(other, jOffset));
                    setFieldPresent(message, pos);
                }
                break;
            case 7:
                if (isFieldPresent(other, pos)) {
                    v3h.O(message, jOffset, v3h.q(other, jOffset));
                    setFieldPresent(message, pos);
                }
                break;
            case 8:
                if (isFieldPresent(other, pos)) {
                    v3h.d0(message, jOffset, v3h.F(other, jOffset));
                    setFieldPresent(message, pos);
                }
                break;
            case 9:
                mergeMessage(message, other, pos);
                break;
            case 10:
                if (isFieldPresent(other, pos)) {
                    v3h.d0(message, jOffset, v3h.F(other, jOffset));
                    setFieldPresent(message, pos);
                }
                break;
            case 11:
                if (isFieldPresent(other, pos)) {
                    v3h.Y(message, jOffset, v3h.A(other, jOffset));
                    setFieldPresent(message, pos);
                }
                break;
            case 12:
                if (isFieldPresent(other, pos)) {
                    v3h.Y(message, jOffset, v3h.A(other, jOffset));
                    setFieldPresent(message, pos);
                }
                break;
            case 13:
                if (isFieldPresent(other, pos)) {
                    v3h.Y(message, jOffset, v3h.A(other, jOffset));
                    setFieldPresent(message, pos);
                }
                break;
            case 14:
                if (isFieldPresent(other, pos)) {
                    v3h.b0(message, jOffset, v3h.D(other, jOffset));
                    setFieldPresent(message, pos);
                }
                break;
            case 15:
                if (isFieldPresent(other, pos)) {
                    v3h.Y(message, jOffset, v3h.A(other, jOffset));
                    setFieldPresent(message, pos);
                }
                break;
            case 16:
                if (isFieldPresent(other, pos)) {
                    v3h.b0(message, jOffset, v3h.D(other, jOffset));
                    setFieldPresent(message, pos);
                }
                break;
            case 17:
                mergeMessage(message, other, pos);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.n.mergeListsAt(message, other, jOffset);
                break;
            case 50:
                q7e.F(this.q, message, other, jOffset);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (isOneofPresent(other, iNumberAt, pos)) {
                    v3h.d0(message, jOffset, v3h.F(other, jOffset));
                    setOneofPresent(message, iNumberAt, pos);
                }
                break;
            case 60:
                mergeOneofMessage(message, other, pos);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (isOneofPresent(other, iNumberAt, pos)) {
                    v3h.d0(message, jOffset, v3h.F(other, jOffset));
                    setOneofPresent(message, iNumberAt, pos);
                }
                break;
            case 68:
                mergeOneofMessage(message, other, pos);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object mutableMessageFieldForMerge(T message, int pos) {
        c7e messageFieldSchema = getMessageFieldSchema(pos);
        long jOffset = offset(typeAndOffsetAt(pos));
        if (!isFieldPresent(message, pos)) {
            return messageFieldSchema.newInstance();
        }
        Object object = G.getObject(message, jOffset);
        if (isMutable(object)) {
            return object;
        }
        Object objNewInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object mutableOneofMessageFieldForMerge(T message, int fieldNumber, int pos) {
        c7e messageFieldSchema = getMessageFieldSchema(pos);
        if (!isOneofPresent(message, fieldNumber, pos)) {
            return messageFieldSchema.newInstance();
        }
        Object object = G.getObject(message, offset(typeAndOffsetAt(pos)));
        if (isMutable(object)) {
            return object;
        }
        Object objNewInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    private int numberAt(int pos) {
        return this.a[pos];
    }

    private static long offset(int value) {
        return value & 1048575;
    }

    private static <T> boolean oneofBooleanAt(T message, long offset) {
        return ((Boolean) v3h.F(message, offset)).booleanValue();
    }

    private static <T> double oneofDoubleAt(T message, long offset) {
        return ((Double) v3h.F(message, offset)).doubleValue();
    }

    private static <T> float oneofFloatAt(T message, long offset) {
        return ((Float) v3h.F(message, offset)).floatValue();
    }

    private static <T> int oneofIntAt(T message, long offset) {
        return ((Integer) v3h.F(message, offset)).intValue();
    }

    private static <T> long oneofLongAt(T message, long offset) {
        return ((Long) v3h.F(message, offset)).longValue();
    }

    private <K, V> int parseMapField(T message, byte[] data, int position, int limit, int bufferPosition, long fieldOffset, y50.b registers) throws IOException {
        Unsafe unsafe = G;
        Object mapFieldDefaultEntry = getMapFieldDefaultEntry(bufferPosition);
        Object object = unsafe.getObject(message, fieldOffset);
        if (this.q.isImmutable(object)) {
            Object objNewMapField = this.q.newMapField(mapFieldDefaultEntry);
            this.q.mergeFrom(objNewMapField, object);
            unsafe.putObject(message, fieldOffset, objNewMapField);
            object = objNewMapField;
        }
        return decodeMapEntry(data, position, limit, this.q.forMapMetadata(mapFieldDefaultEntry), this.q.forMutableMapData(object), registers);
    }

    private int parseOneofField(T message, byte[] data, int position, int limit, int tag, int number, int wireType, int typeAndOffset, int fieldType, long fieldOffset, int bufferPosition, y50.b registers) throws IOException {
        Unsafe unsafe = G;
        long j = this.a[bufferPosition + 2] & 1048575;
        switch (fieldType) {
            case 51:
                if (wireType != 1) {
                    return position;
                }
                unsafe.putObject(message, fieldOffset, Double.valueOf(y50.d(data, position)));
                int i = position + 8;
                unsafe.putInt(message, j, number);
                return i;
            case 52:
                if (wireType != 5) {
                    return position;
                }
                unsafe.putObject(message, fieldOffset, Float.valueOf(y50.l(data, position)));
                int i2 = position + 4;
                unsafe.putInt(message, j, number);
                return i2;
            case 53:
            case 54:
                if (wireType != 0) {
                    return position;
                }
                int iL = y50.L(data, position, registers);
                unsafe.putObject(message, fieldOffset, Long.valueOf(registers.b));
                unsafe.putInt(message, j, number);
                return iL;
            case 55:
            case 62:
                if (wireType != 0) {
                    return position;
                }
                int I = y50.I(data, position, registers);
                unsafe.putObject(message, fieldOffset, Integer.valueOf(registers.a));
                unsafe.putInt(message, j, number);
                return I;
            case 56:
            case 65:
                if (wireType != 1) {
                    return position;
                }
                unsafe.putObject(message, fieldOffset, Long.valueOf(y50.j(data, position)));
                int i3 = position + 8;
                unsafe.putInt(message, j, number);
                return i3;
            case 57:
            case 64:
                if (wireType != 5) {
                    return position;
                }
                unsafe.putObject(message, fieldOffset, Integer.valueOf(y50.h(data, position)));
                int i4 = position + 4;
                unsafe.putInt(message, j, number);
                return i4;
            case 58:
                if (wireType != 0) {
                    return position;
                }
                int iL2 = y50.L(data, position, registers);
                unsafe.putObject(message, fieldOffset, Boolean.valueOf(registers.b != 0));
                unsafe.putInt(message, j, number);
                return iL2;
            case 59:
                if (wireType != 2) {
                    return position;
                }
                int I2 = y50.I(data, position, registers);
                int i5 = registers.a;
                if (i5 == 0) {
                    unsafe.putObject(message, fieldOffset, "");
                } else {
                    if ((typeAndOffset & 536870912) != 0 && !u7h.n(data, I2, I2 + i5)) {
                        throw i18.d();
                    }
                    unsafe.putObject(message, fieldOffset, new String(data, I2, i5, bx7.b));
                    I2 += i5;
                }
                unsafe.putInt(message, j, number);
                return I2;
            case 60:
                if (wireType != 2) {
                    return position;
                }
                Object objMutableOneofMessageFieldForMerge = mutableOneofMessageFieldForMerge(message, number, bufferPosition);
                int iO = y50.O(objMutableOneofMessageFieldForMerge, getMessageFieldSchema(bufferPosition), data, position, limit, registers);
                storeOneofMessageField(message, number, bufferPosition, objMutableOneofMessageFieldForMerge);
                return iO;
            case 61:
                if (wireType != 2) {
                    return position;
                }
                int iB = y50.b(data, position, registers);
                unsafe.putObject(message, fieldOffset, registers.c);
                unsafe.putInt(message, j, number);
                return iB;
            case 63:
                if (wireType != 0) {
                    return position;
                }
                int I3 = y50.I(data, position, registers);
                int i6 = registers.a;
                bx7.e enumFieldVerifier = getEnumFieldVerifier(bufferPosition);
                if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i6)) {
                    unsafe.putObject(message, fieldOffset, Integer.valueOf(i6));
                    unsafe.putInt(message, j, number);
                } else {
                    a(message).i(tag, Long.valueOf(i6));
                }
                return I3;
            case 66:
                if (wireType != 0) {
                    return position;
                }
                int I4 = y50.I(data, position, registers);
                unsafe.putObject(message, fieldOffset, Integer.valueOf(n42.decodeZigZag32(registers.a)));
                unsafe.putInt(message, j, number);
                return I4;
            case 67:
                if (wireType != 0) {
                    return position;
                }
                int iL3 = y50.L(data, position, registers);
                unsafe.putObject(message, fieldOffset, Long.valueOf(n42.decodeZigZag64(registers.b)));
                unsafe.putInt(message, j, number);
                return iL3;
            case 68:
                if (wireType != 3) {
                    return position;
                }
                Object objMutableOneofMessageFieldForMerge2 = mutableOneofMessageFieldForMerge(message, number, bufferPosition);
                int iN = y50.N(objMutableOneofMessageFieldForMerge2, getMessageFieldSchema(bufferPosition), data, position, limit, (tag & (-8)) | 4, registers);
                storeOneofMessageField(message, number, bufferPosition, objMutableOneofMessageFieldForMerge2);
                return iN;
            default:
                return position;
        }
    }

    private int parseRepeatedField(T message, byte[] data, int position, int limit, int tag, int number, int wireType, int bufferPosition, long typeAndOffset, int fieldType, long fieldOffset, y50.b registers) throws IOException {
        int iJ;
        Unsafe unsafe = G;
        bx7.l lVarMutableCopyWithCapacity2 = (bx7.l) unsafe.getObject(message, fieldOffset);
        if (!lVarMutableCopyWithCapacity2.isModifiable()) {
            int size = lVarMutableCopyWithCapacity2.size();
            lVarMutableCopyWithCapacity2 = lVarMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            unsafe.putObject(message, fieldOffset, lVarMutableCopyWithCapacity2);
        }
        switch (fieldType) {
            case 18:
            case 35:
                if (wireType == 2) {
                    return y50.s(data, position, lVarMutableCopyWithCapacity2, registers);
                }
                return wireType == 1 ? y50.e(tag, data, position, limit, lVarMutableCopyWithCapacity2, registers) : position;
            case 19:
            case 36:
                if (wireType == 2) {
                    return y50.v(data, position, lVarMutableCopyWithCapacity2, registers);
                }
                return wireType == 5 ? y50.m(tag, data, position, limit, lVarMutableCopyWithCapacity2, registers) : position;
            case 20:
            case 21:
            case 37:
            case 38:
                if (wireType == 2) {
                    return y50.z(data, position, lVarMutableCopyWithCapacity2, registers);
                }
                return wireType == 0 ? y50.M(tag, data, position, limit, lVarMutableCopyWithCapacity2, registers) : position;
            case 22:
            case 29:
            case 39:
            case 43:
                if (wireType == 2) {
                    return y50.y(data, position, lVarMutableCopyWithCapacity2, registers);
                }
                return wireType == 0 ? y50.J(tag, data, position, limit, lVarMutableCopyWithCapacity2, registers) : position;
            case 23:
            case 32:
            case 40:
            case 46:
                if (wireType == 2) {
                    return y50.u(data, position, lVarMutableCopyWithCapacity2, registers);
                }
                return wireType == 1 ? y50.k(tag, data, position, limit, lVarMutableCopyWithCapacity2, registers) : position;
            case 24:
            case 31:
            case 41:
            case 45:
                if (wireType == 2) {
                    return y50.t(data, position, lVarMutableCopyWithCapacity2, registers);
                }
                return wireType == 5 ? y50.i(tag, data, position, limit, lVarMutableCopyWithCapacity2, registers) : position;
            case 25:
            case 42:
                if (wireType == 2) {
                    return y50.r(data, position, lVarMutableCopyWithCapacity2, registers);
                }
                return wireType == 0 ? y50.a(tag, data, position, limit, lVarMutableCopyWithCapacity2, registers) : position;
            case 26:
                if (wireType == 2) {
                    return (typeAndOffset & 536870912) == 0 ? y50.D(tag, data, position, limit, lVarMutableCopyWithCapacity2, registers) : y50.E(tag, data, position, limit, lVarMutableCopyWithCapacity2, registers);
                }
                return position;
            case 27:
                return wireType == 2 ? y50.q(getMessageFieldSchema(bufferPosition), tag, data, position, limit, lVarMutableCopyWithCapacity2, registers) : position;
            case 28:
                return wireType == 2 ? y50.c(tag, data, position, limit, lVarMutableCopyWithCapacity2, registers) : position;
            case 30:
            case 44:
                if (wireType == 2) {
                    iJ = y50.y(data, position, lVarMutableCopyWithCapacity2, registers);
                } else {
                    if (wireType != 0) {
                        return position;
                    }
                    iJ = y50.J(tag, data, position, limit, lVarMutableCopyWithCapacity2, registers);
                }
                q7e.C(message, number, lVarMutableCopyWithCapacity2, getEnumFieldVerifier(bufferPosition), null, this.o);
                return iJ;
            case 33:
            case 47:
                if (wireType == 2) {
                    return y50.w(data, position, lVarMutableCopyWithCapacity2, registers);
                }
                return wireType == 0 ? y50.A(tag, data, position, limit, lVarMutableCopyWithCapacity2, registers) : position;
            case 34:
            case 48:
                if (wireType == 2) {
                    return y50.x(data, position, lVarMutableCopyWithCapacity2, registers);
                }
                return wireType == 0 ? y50.B(tag, data, position, limit, lVarMutableCopyWithCapacity2, registers) : position;
            case 49:
                return wireType == 3 ? y50.o(getMessageFieldSchema(bufferPosition), tag, data, position, limit, lVarMutableCopyWithCapacity2, registers) : position;
            default:
                return position;
        }
    }

    private int positionForFieldNumber(final int number) {
        if (number < this.c || number > this.d) {
            return -1;
        }
        return slowPositionForFieldNumber(number, 0);
    }

    private int presenceMaskAndOffsetAt(int pos) {
        return this.a[pos + 2];
    }

    private <E> void readGroupList(Object message, long offset, c9d reader, c7e<E> schema, q75 extensionRegistry) throws IOException {
        reader.readGroupList(this.n.mutableListAt(message, offset), schema, extensionRegistry);
    }

    private <E> void readMessageList(Object message, int typeAndOffset, c9d reader, c7e<E> schema, q75 extensionRegistry) throws IOException {
        reader.readMessageList(this.n.mutableListAt(message, offset(typeAndOffset)), schema, extensionRegistry);
    }

    private void readString(Object message, int typeAndOffset, c9d reader) throws IOException {
        if (isEnforceUtf8(typeAndOffset)) {
            v3h.d0(message, offset(typeAndOffset), reader.readStringRequireUtf8());
        } else if (this.g) {
            v3h.d0(message, offset(typeAndOffset), reader.readString());
        } else {
            v3h.d0(message, offset(typeAndOffset), reader.readBytes());
        }
    }

    private void readStringList(Object message, int typeAndOffset, c9d reader) throws IOException {
        if (isEnforceUtf8(typeAndOffset)) {
            reader.readStringListRequireUtf8(this.n.mutableListAt(message, offset(typeAndOffset)));
        } else {
            reader.readStringList(this.n.mutableListAt(message, offset(typeAndOffset)));
        }
    }

    private static Field reflectField(Class<?> messageClass, String fieldName) {
        try {
            return messageClass.getDeclaredField(fieldName);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = messageClass.getDeclaredFields();
            for (Field field : declaredFields) {
                if (fieldName.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + fieldName + " for " + messageClass.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private void setFieldPresent(T message, int pos) {
        int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(pos);
        long j = 1048575 & iPresenceMaskAndOffsetAt;
        if (j == 1048575) {
            return;
        }
        v3h.Y(message, j, (1 << (iPresenceMaskAndOffsetAt >>> 20)) | v3h.A(message, j));
    }

    private void setOneofPresent(T message, int fieldNumber, int pos) {
        v3h.Y(message, presenceMaskAndOffsetAt(pos) & 1048575, fieldNumber);
    }

    private int slowPositionForFieldNumber(final int number, int min) {
        int length = (this.a.length / 3) - 1;
        while (min <= length) {
            int i = (length + min) >>> 1;
            int i2 = i * 3;
            int iNumberAt = numberAt(i2);
            if (number == iNumberAt) {
                return i2;
            }
            if (number < iNumberAt) {
                length = i - 1;
            } else {
                min = i + 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0084  */
    /* JADX WARN: Code duplicated, block: B:28:0x009e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:31:0x00af  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    private static void storeFieldData(lg5 fi, int[] buffer, int bufferIndex, Object[] objects) {
        int iN;
        int iId;
        long jN;
        int iN2;
        int iNumberOfTrailingZeros;
        int i;
        Class<?> messageFieldClass;
        int i2;
        iob oneof = fi.getOneof();
        if (oneof == null) {
            eh5 type = fi.getType();
            iN = (int) v3h.N(fi.getField());
            iId = type.id();
            if (!type.isList() && !type.isMap()) {
                Field presenceField = fi.getPresenceField();
                iN2 = presenceField == null ? 1048575 : (int) v3h.N(presenceField);
                iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(fi.getPresenceMask());
            } else if (fi.getCachedSizeField() == null) {
                iN2 = 0;
                iNumberOfTrailingZeros = 0;
            } else {
                jN = v3h.N(fi.getCachedSizeField());
            }
            buffer[bufferIndex] = fi.getFieldNumber();
            int i3 = bufferIndex + 1;
            if (fi.isEnforceUtf8()) {
                i = 536870912;
            } else {
                i = 0;
            }
            buffer[i3] = (fi.isRequired() ? 268435456 : 0) | i | (iId << 20) | iN;
            buffer[bufferIndex + 2] = iN2 | (iNumberOfTrailingZeros << 20);
            messageFieldClass = fi.getMessageFieldClass();
            if (fi.getMapDefaultEntry() != null) {
                if (messageFieldClass != null) {
                    objects[((bufferIndex / 3) * 2) + 1] = messageFieldClass;
                    return;
                } else {
                    if (fi.getEnumVerifier() != null) {
                        objects[((bufferIndex / 3) * 2) + 1] = fi.getEnumVerifier();
                        return;
                    }
                    return;
                }
            }
            i2 = (bufferIndex / 3) * 2;
            objects[i2] = fi.getMapDefaultEntry();
            if (messageFieldClass != null) {
                objects[i2 + 1] = messageFieldClass;
            } else if (fi.getEnumVerifier() != null) {
                objects[i2 + 1] = fi.getEnumVerifier();
            }
        }
        iId = fi.getType().id() + 51;
        iN = (int) v3h.N(oneof.getValueField());
        jN = v3h.N(oneof.getCaseField());
        iN2 = (int) jN;
        iNumberOfTrailingZeros = 0;
        buffer[bufferIndex] = fi.getFieldNumber();
        int i4 = bufferIndex + 1;
        if (fi.isEnforceUtf8()) {
            i = 536870912;
        } else {
            i = 0;
        }
        buffer[i4] = (fi.isRequired() ? 268435456 : 0) | i | (iId << 20) | iN;
        buffer[bufferIndex + 2] = iN2 | (iNumberOfTrailingZeros << 20);
        messageFieldClass = fi.getMessageFieldClass();
        if (fi.getMapDefaultEntry() != null) {
            if (messageFieldClass != null) {
                objects[((bufferIndex / 3) * 2) + 1] = messageFieldClass;
                return;
            } else {
                if (fi.getEnumVerifier() != null) {
                    objects[((bufferIndex / 3) * 2) + 1] = fi.getEnumVerifier();
                    return;
                }
                return;
            }
        }
        i2 = (bufferIndex / 3) * 2;
        objects[i2] = fi.getMapDefaultEntry();
        if (messageFieldClass != null) {
            objects[i2 + 1] = messageFieldClass;
        } else if (fi.getEnumVerifier() != null) {
            objects[i2 + 1] = fi.getEnumVerifier();
        }
    }

    private void storeMessageField(T message, int pos, Object field) {
        G.putObject(message, offset(typeAndOffsetAt(pos)), field);
        setFieldPresent(message, pos);
    }

    private void storeOneofMessageField(T message, int fieldNumber, int pos, Object field) {
        G.putObject(message, offset(typeAndOffsetAt(pos)), field);
        setOneofPresent(message, fieldNumber, pos);
    }

    private static int type(int value) {
        return (value & 267386880) >>> 20;
    }

    private int typeAndOffsetAt(int pos) {
        return this.a[pos + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    private void writeFieldsInAscendingOrder(T message, rzh writer) throws IOException {
        Map.Entry<?, ?> entry;
        Iterator it;
        int i;
        Map.Entry<?, ?> entry2;
        int i2;
        int i3;
        Map.Entry<?, ?> entry3;
        boolean z2;
        if (this.f) {
            bh5<T> bh5VarC = this.p.c(message);
            if (bh5VarC.l()) {
                entry = null;
                it = null;
            } else {
                Iterator it2 = bh5VarC.iterator();
                entry = (Map.Entry) it2.next();
                it = it2;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = this.a.length;
        Unsafe unsafe = G;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < length) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i7);
            int iNumberAt = numberAt(i7);
            int iType = type(iTypeAndOffsetAt);
            if (iType <= 17) {
                int i8 = this.a[i7 + 2];
                int i9 = i8 & i4;
                if (i9 != i5) {
                    i6 = i9 == i4 ? 0 : unsafe.getInt(message, i9);
                    i5 = i9;
                } else {
                    entry = entry;
                }
                int i10 = 1 << (i8 >>> 20);
                i = i5;
                i2 = i10;
                entry2 = entry;
            } else {
                i = i5;
                entry2 = entry;
                i2 = 0;
            }
            int i11 = i6;
            while (entry2 != null && this.p.a(entry2) <= iNumberAt) {
                this.p.j(writer, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jOffset = offset(iTypeAndOffsetAt);
            switch (iType) {
                case 0:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writer.writeDouble(iNumberAt, doubleAt(message, jOffset));
                    }
                    break;
                case 1:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writer.writeFloat(iNumberAt, floatAt(message, jOffset));
                    }
                    break;
                case 2:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writer.writeInt64(iNumberAt, unsafe.getLong(message, jOffset));
                    }
                    break;
                case 3:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writer.writeUInt64(iNumberAt, unsafe.getLong(message, jOffset));
                    }
                    break;
                case 4:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writer.writeInt32(iNumberAt, unsafe.getInt(message, jOffset));
                    }
                    break;
                case 5:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writer.writeFixed64(iNumberAt, unsafe.getLong(message, jOffset));
                    }
                    break;
                case 6:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writer.writeFixed32(iNumberAt, unsafe.getInt(message, jOffset));
                    }
                    break;
                case 7:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writer.writeBool(iNumberAt, booleanAt(message, jOffset));
                    }
                    break;
                case 8:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writeString(iNumberAt, unsafe.getObject(message, jOffset), writer);
                    }
                    break;
                case 9:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writer.writeMessage(iNumberAt, unsafe.getObject(message, jOffset), getMessageFieldSchema(i7));
                    }
                    break;
                case 10:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writer.writeBytes(iNumberAt, (vi1) unsafe.getObject(message, jOffset));
                    }
                    break;
                case 11:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writer.writeUInt32(iNumberAt, unsafe.getInt(message, jOffset));
                    }
                    break;
                case 12:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writer.writeEnum(iNumberAt, unsafe.getInt(message, jOffset));
                    }
                    break;
                case 13:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writer.writeSFixed32(iNumberAt, unsafe.getInt(message, jOffset));
                    }
                    break;
                case 14:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writer.writeSFixed64(iNumberAt, unsafe.getLong(message, jOffset));
                    }
                    break;
                case 15:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writer.writeSInt32(iNumberAt, unsafe.getInt(message, jOffset));
                    }
                    break;
                case 16:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writer.writeSInt64(iNumberAt, unsafe.getLong(message, jOffset));
                    }
                    break;
                case 17:
                    entry3 = entry2;
                    i3 = length;
                    if (isFieldPresent(message, i7, i, i11, i2)) {
                        writer.writeGroup(iNumberAt, unsafe.getObject(message, jOffset), getMessageFieldSchema(i7));
                    }
                    break;
                case 18:
                    z2 = false;
                    q7e.writeDoubleList(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 19:
                    z2 = false;
                    q7e.writeFloatList(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 20:
                    z2 = false;
                    q7e.writeInt64List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 21:
                    z2 = false;
                    q7e.writeUInt64List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 22:
                    z2 = false;
                    q7e.writeInt32List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 23:
                    z2 = false;
                    q7e.writeFixed64List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 24:
                    z2 = false;
                    q7e.writeFixed32List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 25:
                    z2 = false;
                    q7e.writeBoolList(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 26:
                    q7e.writeStringList(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 27:
                    q7e.writeMessageList(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, getMessageFieldSchema(i7));
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 28:
                    q7e.writeBytesList(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 29:
                    z2 = false;
                    q7e.writeUInt32List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 30:
                    z2 = false;
                    q7e.writeEnumList(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 31:
                    z2 = false;
                    q7e.writeSFixed32List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 32:
                    z2 = false;
                    q7e.writeSFixed64List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 33:
                    z2 = false;
                    q7e.writeSInt32List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 34:
                    z2 = false;
                    q7e.writeSInt64List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 35:
                    q7e.writeDoubleList(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 36:
                    q7e.writeFloatList(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 37:
                    q7e.writeInt64List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 38:
                    q7e.writeUInt64List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 39:
                    q7e.writeInt32List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 40:
                    q7e.writeFixed64List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 41:
                    q7e.writeFixed32List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 42:
                    q7e.writeBoolList(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 43:
                    q7e.writeUInt32List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 44:
                    q7e.writeEnumList(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 45:
                    q7e.writeSFixed32List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 46:
                    q7e.writeSFixed64List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 47:
                    q7e.writeSInt32List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 48:
                    q7e.writeSInt64List(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 49:
                    q7e.writeGroupList(numberAt(i7), (List) unsafe.getObject(message, jOffset), writer, getMessageFieldSchema(i7));
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 50:
                    writeMapHelper(writer, iNumberAt, unsafe.getObject(message, jOffset), i7);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 51:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(message, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 52:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(message, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 53:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(message, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 54:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(message, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 55:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(message, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 56:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(message, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 57:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(message, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 58:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(message, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 59:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writeString(iNumberAt, unsafe.getObject(message, jOffset), writer);
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 60:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writer.writeMessage(iNumberAt, unsafe.getObject(message, jOffset), getMessageFieldSchema(i7));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 61:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writer.writeBytes(iNumberAt, (vi1) unsafe.getObject(message, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 62:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(message, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 63:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(message, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 64:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(message, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 65:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(message, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 66:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(message, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 67:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(message, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 68:
                    if (isOneofPresent(message, iNumberAt, i7)) {
                        writer.writeGroup(iNumberAt, unsafe.getObject(message, jOffset), getMessageFieldSchema(i7));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                default:
                    i3 = length;
                    entry3 = entry2;
                    break;
            }
            i7 += 3;
            i5 = i;
            entry = entry3;
            i6 = i11;
            length = i3;
            i4 = 1048575;
        }
        while (entry != null) {
            this.p.j(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        writeUnknownInMessageTo(this.o, message, writer);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void writeFieldsInDescendingOrder(T message, rzh writer) throws IOException {
        Iterator itJ;
        Map.Entry<?, ?> entry;
        writeUnknownInMessageTo(this.o, message, writer);
        if (this.f) {
            bh5<T> bh5VarC = this.p.c(message);
            if (bh5VarC.l()) {
                itJ = null;
                entry = null;
            } else {
                itJ = bh5VarC.j();
                entry = (Map.Entry) itJ.next();
            }
        } else {
            itJ = null;
            entry = null;
        }
        for (int length = this.a.length - 3; length >= 0; length -= 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(length);
            int iNumberAt = numberAt(length);
            while (entry != null && this.p.a(entry) > iNumberAt) {
                this.p.j(writer, entry);
                entry = itJ.hasNext() ? (Map.Entry) itJ.next() : null;
            }
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    if (isFieldPresent(message, length)) {
                        writer.writeDouble(iNumberAt, doubleAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 1:
                    if (isFieldPresent(message, length)) {
                        writer.writeFloat(iNumberAt, floatAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 2:
                    if (isFieldPresent(message, length)) {
                        writer.writeInt64(iNumberAt, longAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 3:
                    if (isFieldPresent(message, length)) {
                        writer.writeUInt64(iNumberAt, longAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 4:
                    if (isFieldPresent(message, length)) {
                        writer.writeInt32(iNumberAt, intAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 5:
                    if (isFieldPresent(message, length)) {
                        writer.writeFixed64(iNumberAt, longAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 6:
                    if (isFieldPresent(message, length)) {
                        writer.writeFixed32(iNumberAt, intAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 7:
                    if (isFieldPresent(message, length)) {
                        writer.writeBool(iNumberAt, booleanAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 8:
                    if (isFieldPresent(message, length)) {
                        writeString(iNumberAt, v3h.F(message, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 9:
                    if (isFieldPresent(message, length)) {
                        writer.writeMessage(iNumberAt, v3h.F(message, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 10:
                    if (isFieldPresent(message, length)) {
                        writer.writeBytes(iNumberAt, (vi1) v3h.F(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 11:
                    if (isFieldPresent(message, length)) {
                        writer.writeUInt32(iNumberAt, intAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 12:
                    if (isFieldPresent(message, length)) {
                        writer.writeEnum(iNumberAt, intAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 13:
                    if (isFieldPresent(message, length)) {
                        writer.writeSFixed32(iNumberAt, intAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 14:
                    if (isFieldPresent(message, length)) {
                        writer.writeSFixed64(iNumberAt, longAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 15:
                    if (isFieldPresent(message, length)) {
                        writer.writeSInt32(iNumberAt, intAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 16:
                    if (isFieldPresent(message, length)) {
                        writer.writeSInt64(iNumberAt, longAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 17:
                    if (isFieldPresent(message, length)) {
                        writer.writeGroup(iNumberAt, v3h.F(message, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 18:
                    q7e.writeDoubleList(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 19:
                    q7e.writeFloatList(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 20:
                    q7e.writeInt64List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 21:
                    q7e.writeUInt64List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 22:
                    q7e.writeInt32List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 23:
                    q7e.writeFixed64List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 24:
                    q7e.writeFixed32List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 25:
                    q7e.writeBoolList(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 26:
                    q7e.writeStringList(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 27:
                    q7e.writeMessageList(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(length));
                    break;
                case 28:
                    q7e.writeBytesList(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 29:
                    q7e.writeUInt32List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 30:
                    q7e.writeEnumList(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 31:
                    q7e.writeSFixed32List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 32:
                    q7e.writeSFixed64List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 33:
                    q7e.writeSInt32List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 34:
                    q7e.writeSInt64List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 35:
                    q7e.writeDoubleList(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 36:
                    q7e.writeFloatList(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 37:
                    q7e.writeInt64List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 38:
                    q7e.writeUInt64List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 39:
                    q7e.writeInt32List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 40:
                    q7e.writeFixed64List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 41:
                    q7e.writeFixed32List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 42:
                    q7e.writeBoolList(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 43:
                    q7e.writeUInt32List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 44:
                    q7e.writeEnumList(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 45:
                    q7e.writeSFixed32List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 46:
                    q7e.writeSFixed64List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 47:
                    q7e.writeSInt32List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 48:
                    q7e.writeSInt64List(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 49:
                    q7e.writeGroupList(numberAt(length), (List) v3h.F(message, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(length));
                    break;
                case 50:
                    writeMapHelper(writer, iNumberAt, v3h.F(message, offset(iTypeAndOffsetAt)), length);
                    break;
                case 51:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 52:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 53:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 54:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 55:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 56:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 57:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 58:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 59:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writeString(iNumberAt, v3h.F(message, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 60:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writer.writeMessage(iNumberAt, v3h.F(message, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 61:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writer.writeBytes(iNumberAt, (vi1) v3h.F(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 62:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 63:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 64:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 65:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 66:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 67:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(message, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 68:
                    if (isOneofPresent(message, iNumberAt, length)) {
                        writer.writeGroup(iNumberAt, v3h.F(message, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.p.j(writer, entry);
            entry = itJ.hasNext() ? (Map.Entry) itJ.next() : null;
        }
    }

    private <K, V> void writeMapHelper(rzh writer, int number, Object mapField, int pos) throws IOException {
        if (mapField != null) {
            writer.writeMap(number, this.q.forMapMetadata(getMapFieldDefaultEntry(pos)), this.q.forMapData(mapField));
        }
    }

    private void writeString(int fieldNumber, Object value, rzh writer) throws IOException {
        if (value instanceof String) {
            writer.writeString(fieldNumber, (String) value);
        } else {
            writer.writeBytes(fieldNumber, (vi1) value);
        }
    }

    private <UT, UB> void writeUnknownInMessageTo(l2h<UT, UB> schema, T message, rzh writer) throws IOException {
        schema.s(schema.g(message), writer);
    }

    public int b() {
        return this.a.length * 3;
    }

    @Override // defpackage.c7e
    public boolean equals(T message, T other) {
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            if (!equals(message, other, i)) {
                return false;
            }
        }
        if (!this.o.g(message).equals(this.o.g(other))) {
            return false;
        }
        if (this.f) {
            return this.p.c(message).equals(this.p.c(other));
        }
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x009a. Please report as an issue. */
    @xn1
    public int f(T message, byte[] data, int position, int limit, int endDelimited, y50.b registers) throws IOException {
        Unsafe unsafe;
        rca<T> rcaVar;
        int i;
        int i2;
        int i3;
        int i4;
        T t2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        byte[] bArr;
        int i12;
        int i13;
        byte b;
        byte[] bArr2;
        int iL;
        int i14;
        int i15;
        rca<T> rcaVar2 = this;
        T t3 = message;
        byte[] bArr3 = data;
        limit = limit;
        endDelimited = endDelimited;
        y50.b bVar = registers;
        checkMutable(message);
        Unsafe unsafe2 = G;
        int iG = position;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = -1;
        int i20 = 1048575;
        while (true) {
            if (iG < limit) {
                int i21 = iG + 1;
                byte b2 = bArr3[iG];
                if (b2 < 0) {
                    int iH = y50.H(b2, bArr3, i21, bVar);
                    i5 = bVar.a;
                    i21 = iH;
                } else {
                    i5 = b2;
                }
                int i22 = i5 >>> 3;
                int i23 = i5 & 7;
                int iPositionForFieldNumber = i22 > i19 ? rcaVar2.positionForFieldNumber(i22, i16 / 3) : rcaVar2.positionForFieldNumber(i22);
                if (iPositionForFieldNumber == -1) {
                    i6 = i22;
                    i7 = i21;
                    i2 = i5;
                    i8 = i18;
                    i9 = i20;
                    unsafe = unsafe2;
                    endDelimited = endDelimited;
                    i10 = 0;
                } else {
                    int i24 = rcaVar2.a[iPositionForFieldNumber + 1];
                    int iType = type(i24);
                    long jOffset = offset(i24);
                    int i25 = i5;
                    if (iType <= 17) {
                        int i26 = rcaVar2.a[iPositionForFieldNumber + 2];
                        int i27 = 1 << (i26 >>> 20);
                        int i28 = 1048575;
                        int i29 = i26 & 1048575;
                        if (i29 != i20) {
                            if (i20 != 1048575) {
                                unsafe2.putInt(t3, i20, i18);
                                i28 = 1048575;
                            }
                            i9 = i29;
                            i11 = i29 == i28 ? 0 : unsafe2.getInt(t3, i29);
                        } else {
                            i11 = i18;
                            i9 = i20;
                        }
                        switch (iType) {
                            case 0:
                                bArr = data;
                                i6 = i22;
                                i12 = iPositionForFieldNumber;
                                i13 = i25;
                                b = -1;
                                if (i23 == 1) {
                                    v3h.T(t3, jOffset, y50.d(bArr, i21));
                                    iG = i21 + 8;
                                    i18 = i11 | i27;
                                    i16 = i12;
                                    bArr3 = bArr;
                                    i17 = i13;
                                    i20 = i9;
                                    i19 = i6;
                                } else {
                                    endDelimited = endDelimited;
                                    i7 = i21;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i8 = i11;
                                    i2 = i13;
                                }
                                break;
                            case 1:
                                bArr = data;
                                i6 = i22;
                                i12 = iPositionForFieldNumber;
                                i13 = i25;
                                b = -1;
                                if (i23 == 5) {
                                    v3h.V(t3, jOffset, y50.l(bArr, i21));
                                    iG = i21 + 4;
                                    i18 = i11 | i27;
                                    i16 = i12;
                                    bArr3 = bArr;
                                    i17 = i13;
                                    i20 = i9;
                                    i19 = i6;
                                } else {
                                    endDelimited = endDelimited;
                                    i7 = i21;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i8 = i11;
                                    i2 = i13;
                                }
                                break;
                            case 2:
                            case 3:
                                bArr2 = data;
                                i6 = i22;
                                i12 = iPositionForFieldNumber;
                                i13 = i25;
                                b = -1;
                                if (i23 == 0) {
                                    iL = y50.L(bArr2, i21, bVar);
                                    unsafe2.putLong(message, jOffset, bVar.b);
                                    i18 = i11 | i27;
                                    i16 = i12;
                                    bArr3 = bArr2;
                                    iG = iL;
                                    i17 = i13;
                                    i20 = i9;
                                    i19 = i6;
                                } else {
                                    endDelimited = endDelimited;
                                    i7 = i21;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i8 = i11;
                                    i2 = i13;
                                }
                                break;
                            case 4:
                            case 11:
                                bArr = data;
                                i6 = i22;
                                i12 = iPositionForFieldNumber;
                                i13 = i25;
                                b = -1;
                                if (i23 == 0) {
                                    iG = y50.I(bArr, i21, bVar);
                                    unsafe2.putInt(t3, jOffset, bVar.a);
                                    i18 = i11 | i27;
                                    i16 = i12;
                                    bArr3 = bArr;
                                    i17 = i13;
                                    i20 = i9;
                                    i19 = i6;
                                } else {
                                    endDelimited = endDelimited;
                                    i7 = i21;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i8 = i11;
                                    i2 = i13;
                                }
                                break;
                            case 5:
                            case 14:
                                bArr = data;
                                i6 = i22;
                                i12 = iPositionForFieldNumber;
                                i13 = i25;
                                b = -1;
                                if (i23 == 1) {
                                    unsafe2.putLong(message, jOffset, y50.j(bArr, i21));
                                    iG = i21 + 8;
                                    i18 = i11 | i27;
                                    i16 = i12;
                                    bArr3 = bArr;
                                    i17 = i13;
                                    i20 = i9;
                                    i19 = i6;
                                } else {
                                    endDelimited = endDelimited;
                                    i7 = i21;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i8 = i11;
                                    i2 = i13;
                                }
                                break;
                            case 6:
                            case 13:
                                bArr = data;
                                i6 = i22;
                                i12 = iPositionForFieldNumber;
                                i13 = i25;
                                b = -1;
                                if (i23 == 5) {
                                    unsafe2.putInt(t3, jOffset, y50.h(bArr, i21));
                                    iG = i21 + 4;
                                    i18 = i11 | i27;
                                    i16 = i12;
                                    bArr3 = bArr;
                                    i17 = i13;
                                    i20 = i9;
                                    i19 = i6;
                                } else {
                                    endDelimited = endDelimited;
                                    i7 = i21;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i8 = i11;
                                    i2 = i13;
                                }
                                break;
                            case 7:
                                bArr = data;
                                i6 = i22;
                                i12 = iPositionForFieldNumber;
                                i13 = i25;
                                b = -1;
                                if (i23 == 0) {
                                    iG = y50.L(bArr, i21, bVar);
                                    v3h.O(t3, jOffset, bVar.b != 0);
                                    i18 = i11 | i27;
                                    i16 = i12;
                                    bArr3 = bArr;
                                    i17 = i13;
                                    i20 = i9;
                                    i19 = i6;
                                } else {
                                    endDelimited = endDelimited;
                                    i7 = i21;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i8 = i11;
                                    i2 = i13;
                                }
                                break;
                            case 8:
                                bArr = data;
                                i6 = i22;
                                i12 = iPositionForFieldNumber;
                                i13 = i25;
                                b = -1;
                                if (i23 == 2) {
                                    iG = isEnforceUtf8(i24) ? y50.F(bArr, i21, bVar) : y50.C(bArr, i21, bVar);
                                    unsafe2.putObject(t3, jOffset, bVar.c);
                                    i18 = i11 | i27;
                                    i16 = i12;
                                    bArr3 = bArr;
                                    i17 = i13;
                                    i20 = i9;
                                    i19 = i6;
                                } else {
                                    endDelimited = endDelimited;
                                    i7 = i21;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i8 = i11;
                                    i2 = i13;
                                }
                                break;
                            case 9:
                                bArr = data;
                                i6 = i22;
                                i12 = iPositionForFieldNumber;
                                i13 = i25;
                                b = -1;
                                if (i23 == 2) {
                                    Object objMutableMessageFieldForMerge = rcaVar2.mutableMessageFieldForMerge(t3, i12);
                                    iG = y50.O(objMutableMessageFieldForMerge, rcaVar2.getMessageFieldSchema(i12), data, i21, limit, registers);
                                    rcaVar2.storeMessageField(t3, i12, objMutableMessageFieldForMerge);
                                    i18 = i11 | i27;
                                    i16 = i12;
                                    bArr3 = bArr;
                                    i17 = i13;
                                    i20 = i9;
                                    i19 = i6;
                                } else {
                                    endDelimited = endDelimited;
                                    i7 = i21;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i8 = i11;
                                    i2 = i13;
                                }
                                break;
                            case 10:
                                bArr = data;
                                i6 = i22;
                                i12 = iPositionForFieldNumber;
                                i13 = i25;
                                b = -1;
                                if (i23 == 2) {
                                    iG = y50.b(bArr, i21, bVar);
                                    unsafe2.putObject(t3, jOffset, bVar.c);
                                    i18 = i11 | i27;
                                    i16 = i12;
                                    bArr3 = bArr;
                                    i17 = i13;
                                    i20 = i9;
                                    i19 = i6;
                                } else {
                                    endDelimited = endDelimited;
                                    i7 = i21;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i8 = i11;
                                    i2 = i13;
                                }
                                break;
                            case 12:
                                bArr = data;
                                i6 = i22;
                                i12 = iPositionForFieldNumber;
                                i13 = i25;
                                b = -1;
                                if (i23 == 0) {
                                    iG = y50.I(bArr, i21, bVar);
                                    int i30 = bVar.a;
                                    bx7.e enumFieldVerifier = rcaVar2.getEnumFieldVerifier(i12);
                                    if (!isLegacyEnumIsClosed(i24) || enumFieldVerifier == null || enumFieldVerifier.isInRange(i30)) {
                                        unsafe2.putInt(t3, jOffset, i30);
                                        i18 = i11 | i27;
                                        i16 = i12;
                                        bArr3 = bArr;
                                        i17 = i13;
                                        i20 = i9;
                                        i19 = i6;
                                    } else {
                                        a(message).i(i13, Long.valueOf(i30));
                                        endDelimited = endDelimited;
                                        i16 = i12;
                                        i18 = i11;
                                        i17 = i13;
                                        i20 = i9;
                                        i19 = i6;
                                        bArr3 = bArr;
                                    }
                                } else {
                                    endDelimited = endDelimited;
                                    i7 = i21;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i8 = i11;
                                    i2 = i13;
                                }
                                break;
                            case 15:
                                bArr = data;
                                i6 = i22;
                                i12 = iPositionForFieldNumber;
                                i13 = i25;
                                b = -1;
                                if (i23 == 0) {
                                    iG = y50.I(bArr, i21, bVar);
                                    unsafe2.putInt(t3, jOffset, n42.decodeZigZag32(bVar.a));
                                    i18 = i11 | i27;
                                    i16 = i12;
                                    bArr3 = bArr;
                                    i17 = i13;
                                    i20 = i9;
                                    i19 = i6;
                                } else {
                                    endDelimited = endDelimited;
                                    i7 = i21;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i8 = i11;
                                    i2 = i13;
                                }
                                break;
                            case 16:
                                i6 = i22;
                                i12 = iPositionForFieldNumber;
                                i13 = i25;
                                b = -1;
                                bArr2 = data;
                                if (i23 == 0) {
                                    iL = y50.L(bArr2, i21, bVar);
                                    unsafe2.putLong(message, jOffset, n42.decodeZigZag64(bVar.b));
                                    i18 = i11 | i27;
                                    i16 = i12;
                                    bArr3 = bArr2;
                                    iG = iL;
                                    i17 = i13;
                                    i20 = i9;
                                    i19 = i6;
                                } else {
                                    endDelimited = endDelimited;
                                    i7 = i21;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i8 = i11;
                                    i2 = i13;
                                }
                                break;
                            case 17:
                                if (i23 == 3) {
                                    Object objMutableMessageFieldForMerge2 = rcaVar2.mutableMessageFieldForMerge(t3, iPositionForFieldNumber);
                                    i6 = i22;
                                    i13 = i25;
                                    iG = y50.N(objMutableMessageFieldForMerge2, rcaVar2.getMessageFieldSchema(iPositionForFieldNumber), data, i21, limit, (i22 << 3) | 4, registers);
                                    rcaVar2.storeMessageField(t3, iPositionForFieldNumber, objMutableMessageFieldForMerge2);
                                    i18 = i11 | i27;
                                    bArr3 = data;
                                    i16 = iPositionForFieldNumber;
                                    i17 = i13;
                                    i20 = i9;
                                    i19 = i6;
                                } else {
                                    i6 = i22;
                                    i13 = i25;
                                    b = -1;
                                    i12 = iPositionForFieldNumber;
                                    endDelimited = endDelimited;
                                    i7 = i21;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i8 = i11;
                                    i2 = i13;
                                }
                                break;
                            default:
                                i6 = i22;
                                i12 = iPositionForFieldNumber;
                                i13 = i25;
                                b = -1;
                                endDelimited = endDelimited;
                                i7 = i21;
                                i10 = i12;
                                unsafe = unsafe2;
                                i8 = i11;
                                i2 = i13;
                                break;
                        }
                    } else {
                        i6 = i22;
                        int i31 = i20;
                        i8 = i18;
                        if (iType != 27) {
                            i9 = i31;
                            if (iType <= 49) {
                                int i32 = i21;
                                unsafe = unsafe2;
                                i10 = iPositionForFieldNumber;
                                i15 = i25;
                                iG = parseRepeatedField(message, data, i21, limit, i25, i6, i23, iPositionForFieldNumber, i24, iType, jOffset, registers);
                                if (iG != i32) {
                                    rcaVar2 = this;
                                    t3 = message;
                                    bArr3 = data;
                                    endDelimited = endDelimited;
                                    bVar = registers;
                                    i17 = i15;
                                    i18 = i8;
                                    i16 = i10;
                                    i20 = i9;
                                    i19 = i6;
                                    unsafe2 = unsafe;
                                } else {
                                    i7 = iG;
                                    i2 = i15;
                                }
                            } else {
                                i14 = i21;
                                unsafe = unsafe2;
                                i10 = iPositionForFieldNumber;
                                i15 = i25;
                                if (iType != 50) {
                                    iG = parseOneofField(message, data, i14, limit, i15, i6, i23, i24, iType, jOffset, i10, registers);
                                    if (iG != i14) {
                                        rcaVar2 = this;
                                        t3 = message;
                                        bArr3 = data;
                                        endDelimited = endDelimited;
                                        bVar = registers;
                                        i17 = i15;
                                        i18 = i8;
                                        i16 = i10;
                                        i20 = i9;
                                        i19 = i6;
                                        unsafe2 = unsafe;
                                    } else {
                                        i7 = iG;
                                        i2 = i15;
                                    }
                                } else if (i23 == 2) {
                                    iG = parseMapField(message, data, i14, limit, i10, jOffset, registers);
                                    if (iG != i14) {
                                        rcaVar2 = this;
                                        t3 = message;
                                        bArr3 = data;
                                        endDelimited = endDelimited;
                                        bVar = registers;
                                        i17 = i15;
                                        i18 = i8;
                                        i16 = i10;
                                        i20 = i9;
                                        i19 = i6;
                                        unsafe2 = unsafe;
                                    } else {
                                        i7 = iG;
                                        i2 = i15;
                                    }
                                }
                            }
                        } else if (i23 == 2) {
                            bx7.l lVarMutableCopyWithCapacity2 = (bx7.l) unsafe2.getObject(t3, jOffset);
                            if (!lVarMutableCopyWithCapacity2.isModifiable()) {
                                int size = lVarMutableCopyWithCapacity2.size();
                                lVarMutableCopyWithCapacity2 = lVarMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(t3, jOffset, lVarMutableCopyWithCapacity2);
                            }
                            iG = y50.q(rcaVar2.getMessageFieldSchema(iPositionForFieldNumber), i25, data, i21, limit, lVarMutableCopyWithCapacity2, registers);
                            endDelimited = endDelimited;
                            i16 = iPositionForFieldNumber;
                            i17 = i25;
                            i18 = i8;
                            i20 = i31;
                            i19 = i6;
                            bArr3 = data;
                        } else {
                            i9 = i31;
                            i14 = i21;
                            unsafe = unsafe2;
                            i10 = iPositionForFieldNumber;
                            i15 = i25;
                        }
                        i7 = i14;
                        i2 = i15;
                    }
                }
                if (i2 != endDelimited || endDelimited == 0) {
                    iG = (!this.f || registers.d == q75.getEmptyRegistry()) ? y50.G(i2, data, i7, limit, a(message), registers) : y50.g(i2, data, i7, limit, message, this.e, this.o, registers);
                    t3 = message;
                    bArr3 = data;
                    i17 = i2;
                    rcaVar2 = this;
                    bVar = registers;
                    i18 = i8;
                    i16 = i10;
                    i20 = i9;
                    i19 = i6;
                    unsafe2 = unsafe;
                    endDelimited = endDelimited;
                } else {
                    i4 = 1048575;
                    rcaVar = this;
                    i = i7;
                    i18 = i8;
                    i3 = i9;
                }
            } else {
                int i33 = i20;
                unsafe = unsafe2;
                endDelimited = endDelimited;
                rcaVar = rcaVar2;
                i = iG;
                i2 = i17;
                i3 = i33;
                i4 = 1048575;
            }
        }
        if (i3 != i4) {
            t2 = message;
            unsafe.putInt(t2, i3, i18);
        } else {
            t2 = message;
        }
        n2h n2hVar = null;
        for (int i34 = rcaVar.k; i34 < rcaVar.l; i34++) {
            n2hVar = (n2h) filterMapUnknownEnumValues(message, rcaVar.j[i34], n2hVar, rcaVar.o, message);
        }
        if (n2hVar != null) {
            rcaVar.o.n(t2, n2hVar);
        }
        if (endDelimited == 0) {
            if (i != limit) {
                throw i18.h();
            }
        } else if (i > limit || i2 != endDelimited) {
            throw i18.h();
        }
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0079 A[PHI: r12
      0x0079: PHI (r12v4 int) = 
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v8 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v9 int)
      (r12v1 int)
     binds: [B:21:0x0060, B:225:0x0560, B:222:0x054a, B:216:0x0522, B:213:0x0503, B:210:0x04e6, B:207:0x04cb, B:204:0x04b0, B:201:0x0498, B:198:0x0482, B:195:0x0468, B:192:0x044d, B:189:0x042c, B:165:0x032e, B:159:0x0310, B:153:0x02f2, B:147:0x02d4, B:141:0x02b6, B:135:0x0298, B:129:0x027a, B:123:0x025c, B:117:0x023e, B:111:0x0221, B:105:0x0204, B:99:0x01e7, B:93:0x01ca, B:86:0x01aa, B:81:0x0176, B:78:0x016a, B:75:0x015a, B:72:0x014a, B:69:0x013a, B:66:0x012e, B:63:0x0122, B:60:0x0116, B:54:0x00f8, B:51:0x00e5, B:48:0x00d4, B:45:0x00c5, B:42:0x00b6, B:40:0x00b0, B:38:0x00a9, B:35:0x009e, B:32:0x008f, B:29:0x0080, B:26:0x0078, B:24:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.c7e
    public int getSerializedSize(T message) {
        int i;
        int i2;
        int i3;
        int iComputeDoubleSize;
        int iComputeBoolSize;
        int iComputeSFixed32Size;
        boolean z2;
        int iF;
        int i4;
        int iComputeTagSize;
        int iComputeUInt32SizeNoTag;
        Unsafe unsafe = G;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i8 < this.a.length) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i8);
            int iType = type(iTypeAndOffsetAt);
            int iNumberAt = numberAt(i8);
            int i10 = this.a[i8 + 2];
            int i11 = i10 & i5;
            if (iType <= 17) {
                if (i11 != i6) {
                    i7 = i11 == i5 ? 0 : unsafe.getInt(message, i11);
                    i6 = i11;
                }
                i = i6;
                i2 = i7;
                i3 = 1 << (i10 >>> 20);
            } else {
                i = i6;
                i2 = i7;
                i3 = 0;
            }
            long jOffset = offset(iTypeAndOffsetAt);
            if (iType < eh5.D1.id() || iType > eh5.Q1.id()) {
                i11 = 0;
            }
            switch (iType) {
                case 0:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        iComputeDoubleSize = r42.computeDoubleSize(iNumberAt, 0.0d);
                        i9 += iComputeDoubleSize;
                    }
                    break;
                case 1:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        iComputeDoubleSize = r42.computeFloatSize(iNumberAt, 0.0f);
                        i9 += iComputeDoubleSize;
                    }
                    break;
                case 2:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        iComputeDoubleSize = r42.computeInt64Size(iNumberAt, unsafe.getLong(message, jOffset));
                        i9 += iComputeDoubleSize;
                    }
                    break;
                case 3:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        iComputeDoubleSize = r42.computeUInt64Size(iNumberAt, unsafe.getLong(message, jOffset));
                        i9 += iComputeDoubleSize;
                    }
                    break;
                case 4:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        iComputeDoubleSize = r42.computeInt32Size(iNumberAt, unsafe.getInt(message, jOffset));
                        i9 += iComputeDoubleSize;
                    }
                    break;
                case 5:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        iComputeDoubleSize = r42.computeFixed64Size(iNumberAt, 0L);
                        i9 += iComputeDoubleSize;
                    }
                    break;
                case 6:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        iComputeDoubleSize = r42.computeFixed32Size(iNumberAt, 0);
                        i9 += iComputeDoubleSize;
                    }
                    break;
                case 7:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        iComputeBoolSize = r42.computeBoolSize(iNumberAt, true);
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 8:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        Object object = unsafe.getObject(message, jOffset);
                        iComputeBoolSize = object instanceof vi1 ? r42.computeBytesSize(iNumberAt, (vi1) object) : r42.computeStringSize(iNumberAt, (String) object);
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 9:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        iComputeBoolSize = q7e.p(iNumberAt, unsafe.getObject(message, jOffset), getMessageFieldSchema(i8));
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 10:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        iComputeBoolSize = r42.computeBytesSize(iNumberAt, (vi1) unsafe.getObject(message, jOffset));
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 11:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        iComputeBoolSize = r42.computeUInt32Size(iNumberAt, unsafe.getInt(message, jOffset));
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 12:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        iComputeBoolSize = r42.computeEnumSize(iNumberAt, unsafe.getInt(message, jOffset));
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 13:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        iComputeSFixed32Size = r42.computeSFixed32Size(iNumberAt, 0);
                        i9 += iComputeSFixed32Size;
                    }
                    break;
                case 14:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        iComputeBoolSize = r42.computeSFixed64Size(iNumberAt, 0L);
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 15:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        iComputeBoolSize = r42.computeSInt32Size(iNumberAt, unsafe.getInt(message, jOffset));
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 16:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        iComputeBoolSize = r42.computeSInt64Size(iNumberAt, unsafe.getLong(message, jOffset));
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 17:
                    if (isFieldPresent(message, i8, i, i2, i3)) {
                        iComputeBoolSize = r42.b(iNumberAt, (lca) unsafe.getObject(message, jOffset), getMessageFieldSchema(i8));
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 18:
                    iComputeBoolSize = q7e.h(iNumberAt, (List) unsafe.getObject(message, jOffset), false);
                    i9 += iComputeBoolSize;
                    break;
                case 19:
                    z2 = false;
                    iF = q7e.f(iNumberAt, (List) unsafe.getObject(message, jOffset), false);
                    i9 += iF;
                    break;
                case 20:
                    z2 = false;
                    iF = q7e.n(iNumberAt, (List) unsafe.getObject(message, jOffset), false);
                    i9 += iF;
                    break;
                case 21:
                    z2 = false;
                    iF = q7e.z(iNumberAt, (List) unsafe.getObject(message, jOffset), false);
                    i9 += iF;
                    break;
                case 22:
                    z2 = false;
                    iF = q7e.l(iNumberAt, (List) unsafe.getObject(message, jOffset), false);
                    i9 += iF;
                    break;
                case 23:
                    z2 = false;
                    iF = q7e.h(iNumberAt, (List) unsafe.getObject(message, jOffset), false);
                    i9 += iF;
                    break;
                case 24:
                    z2 = false;
                    iF = q7e.f(iNumberAt, (List) unsafe.getObject(message, jOffset), false);
                    i9 += iF;
                    break;
                case 25:
                    z2 = false;
                    iF = q7e.a(iNumberAt, (List) unsafe.getObject(message, jOffset), false);
                    i9 += iF;
                    break;
                case 26:
                    iComputeBoolSize = q7e.w(iNumberAt, (List) unsafe.getObject(message, jOffset));
                    i9 += iComputeBoolSize;
                    break;
                case 27:
                    iComputeBoolSize = q7e.r(iNumberAt, (List) unsafe.getObject(message, jOffset), getMessageFieldSchema(i8));
                    i9 += iComputeBoolSize;
                    break;
                case 28:
                    iComputeBoolSize = q7e.c(iNumberAt, (List) unsafe.getObject(message, jOffset));
                    i9 += iComputeBoolSize;
                    break;
                case 29:
                    iComputeBoolSize = q7e.x(iNumberAt, (List) unsafe.getObject(message, jOffset), false);
                    i9 += iComputeBoolSize;
                    break;
                case 30:
                    z2 = false;
                    iF = q7e.d(iNumberAt, (List) unsafe.getObject(message, jOffset), false);
                    i9 += iF;
                    break;
                case 31:
                    z2 = false;
                    iF = q7e.f(iNumberAt, (List) unsafe.getObject(message, jOffset), false);
                    i9 += iF;
                    break;
                case 32:
                    z2 = false;
                    iF = q7e.h(iNumberAt, (List) unsafe.getObject(message, jOffset), false);
                    i9 += iF;
                    break;
                case 33:
                    z2 = false;
                    iF = q7e.s(iNumberAt, (List) unsafe.getObject(message, jOffset), false);
                    i9 += iF;
                    break;
                case 34:
                    z2 = false;
                    iF = q7e.u(iNumberAt, (List) unsafe.getObject(message, jOffset), false);
                    i9 += iF;
                    break;
                case 35:
                    i4 = q7e.i((List) unsafe.getObject(message, jOffset));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(message, i11, i4);
                        }
                        iComputeTagSize = r42.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = r42.computeUInt32SizeNoTag(i4);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i4;
                        i9 += iComputeSFixed32Size;
                    }
                    break;
                case 36:
                    i4 = q7e.g((List) unsafe.getObject(message, jOffset));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(message, i11, i4);
                        }
                        iComputeTagSize = r42.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = r42.computeUInt32SizeNoTag(i4);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i4;
                        i9 += iComputeSFixed32Size;
                    }
                    break;
                case 37:
                    i4 = q7e.o((List) unsafe.getObject(message, jOffset));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(message, i11, i4);
                        }
                        iComputeTagSize = r42.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = r42.computeUInt32SizeNoTag(i4);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i4;
                        i9 += iComputeSFixed32Size;
                    }
                    break;
                case 38:
                    i4 = q7e.A((List) unsafe.getObject(message, jOffset));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(message, i11, i4);
                        }
                        iComputeTagSize = r42.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = r42.computeUInt32SizeNoTag(i4);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i4;
                        i9 += iComputeSFixed32Size;
                    }
                    break;
                case 39:
                    i4 = q7e.m((List) unsafe.getObject(message, jOffset));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(message, i11, i4);
                        }
                        iComputeTagSize = r42.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = r42.computeUInt32SizeNoTag(i4);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i4;
                        i9 += iComputeSFixed32Size;
                    }
                    break;
                case 40:
                    i4 = q7e.i((List) unsafe.getObject(message, jOffset));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(message, i11, i4);
                        }
                        iComputeTagSize = r42.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = r42.computeUInt32SizeNoTag(i4);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i4;
                        i9 += iComputeSFixed32Size;
                    }
                    break;
                case 41:
                    i4 = q7e.g((List) unsafe.getObject(message, jOffset));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(message, i11, i4);
                        }
                        iComputeTagSize = r42.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = r42.computeUInt32SizeNoTag(i4);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i4;
                        i9 += iComputeSFixed32Size;
                    }
                    break;
                case 42:
                    i4 = q7e.b((List) unsafe.getObject(message, jOffset));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(message, i11, i4);
                        }
                        iComputeTagSize = r42.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = r42.computeUInt32SizeNoTag(i4);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i4;
                        i9 += iComputeSFixed32Size;
                    }
                    break;
                case 43:
                    i4 = q7e.y((List) unsafe.getObject(message, jOffset));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(message, i11, i4);
                        }
                        iComputeTagSize = r42.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = r42.computeUInt32SizeNoTag(i4);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i4;
                        i9 += iComputeSFixed32Size;
                    }
                    break;
                case 44:
                    i4 = q7e.e((List) unsafe.getObject(message, jOffset));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(message, i11, i4);
                        }
                        iComputeTagSize = r42.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = r42.computeUInt32SizeNoTag(i4);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i4;
                        i9 += iComputeSFixed32Size;
                    }
                    break;
                case 45:
                    i4 = q7e.g((List) unsafe.getObject(message, jOffset));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(message, i11, i4);
                        }
                        iComputeTagSize = r42.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = r42.computeUInt32SizeNoTag(i4);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i4;
                        i9 += iComputeSFixed32Size;
                    }
                    break;
                case 46:
                    i4 = q7e.i((List) unsafe.getObject(message, jOffset));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(message, i11, i4);
                        }
                        iComputeTagSize = r42.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = r42.computeUInt32SizeNoTag(i4);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i4;
                        i9 += iComputeSFixed32Size;
                    }
                    break;
                case 47:
                    i4 = q7e.t((List) unsafe.getObject(message, jOffset));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(message, i11, i4);
                        }
                        iComputeTagSize = r42.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = r42.computeUInt32SizeNoTag(i4);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i4;
                        i9 += iComputeSFixed32Size;
                    }
                    break;
                case 48:
                    i4 = q7e.v((List) unsafe.getObject(message, jOffset));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(message, i11, i4);
                        }
                        iComputeTagSize = r42.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = r42.computeUInt32SizeNoTag(i4);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i4;
                        i9 += iComputeSFixed32Size;
                    }
                    break;
                case 49:
                    iComputeBoolSize = q7e.k(iNumberAt, (List) unsafe.getObject(message, jOffset), getMessageFieldSchema(i8));
                    i9 += iComputeBoolSize;
                    break;
                case 50:
                    iComputeBoolSize = this.q.getSerializedSize(iNumberAt, unsafe.getObject(message, jOffset), getMapFieldDefaultEntry(i8));
                    i9 += iComputeBoolSize;
                    break;
                case 51:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        iComputeBoolSize = r42.computeDoubleSize(iNumberAt, 0.0d);
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 52:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        iComputeBoolSize = r42.computeFloatSize(iNumberAt, 0.0f);
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 53:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        iComputeBoolSize = r42.computeInt64Size(iNumberAt, oneofLongAt(message, jOffset));
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 54:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        iComputeBoolSize = r42.computeUInt64Size(iNumberAt, oneofLongAt(message, jOffset));
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 55:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        iComputeBoolSize = r42.computeInt32Size(iNumberAt, oneofIntAt(message, jOffset));
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 56:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        iComputeBoolSize = r42.computeFixed64Size(iNumberAt, 0L);
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 57:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        iComputeSFixed32Size = r42.computeFixed32Size(iNumberAt, 0);
                        i9 += iComputeSFixed32Size;
                    }
                    break;
                case 58:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        iComputeBoolSize = r42.computeBoolSize(iNumberAt, true);
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 59:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        Object object2 = unsafe.getObject(message, jOffset);
                        iComputeBoolSize = object2 instanceof vi1 ? r42.computeBytesSize(iNumberAt, (vi1) object2) : r42.computeStringSize(iNumberAt, (String) object2);
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 60:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        iComputeBoolSize = q7e.p(iNumberAt, unsafe.getObject(message, jOffset), getMessageFieldSchema(i8));
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 61:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        iComputeBoolSize = r42.computeBytesSize(iNumberAt, (vi1) unsafe.getObject(message, jOffset));
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 62:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        iComputeBoolSize = r42.computeUInt32Size(iNumberAt, oneofIntAt(message, jOffset));
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 63:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        iComputeBoolSize = r42.computeEnumSize(iNumberAt, oneofIntAt(message, jOffset));
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 64:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        iComputeSFixed32Size = r42.computeSFixed32Size(iNumberAt, 0);
                        i9 += iComputeSFixed32Size;
                    }
                    break;
                case 65:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        iComputeBoolSize = r42.computeSFixed64Size(iNumberAt, 0L);
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 66:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        iComputeBoolSize = r42.computeSInt32Size(iNumberAt, oneofIntAt(message, jOffset));
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 67:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        iComputeBoolSize = r42.computeSInt64Size(iNumberAt, oneofLongAt(message, jOffset));
                        i9 += iComputeBoolSize;
                    }
                    break;
                case 68:
                    if (isOneofPresent(message, iNumberAt, i8)) {
                        iComputeBoolSize = r42.b(iNumberAt, (lca) unsafe.getObject(message, jOffset), getMessageFieldSchema(i8));
                        i9 += iComputeBoolSize;
                    }
                    break;
                default:
                    break;
            }
            i8 += 3;
            i6 = i;
            i7 = i2;
            i5 = 1048575;
        }
        int unknownFieldsSerializedSize = i9 + getUnknownFieldsSerializedSize(this.o, message);
        return this.f ? unknownFieldsSerializedSize + this.p.c(message).getSerializedSize() : unknownFieldsSerializedSize;
    }

    @Override // defpackage.c7e
    public int hashCode(T message) {
        int i;
        int iHashLong;
        int length = this.a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i3);
            int iNumberAt = numberAt(i3);
            long jOffset = offset(iTypeAndOffsetAt);
            int iHashCode = 37;
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    i = i2 * 53;
                    iHashLong = bx7.hashLong(Double.doubleToLongBits(v3h.v(message, jOffset)));
                    i2 = i + iHashLong;
                    break;
                case 1:
                    i = i2 * 53;
                    iHashLong = Float.floatToIntBits(v3h.x(message, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 2:
                    i = i2 * 53;
                    iHashLong = bx7.hashLong(v3h.D(message, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 3:
                    i = i2 * 53;
                    iHashLong = bx7.hashLong(v3h.D(message, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 4:
                    i = i2 * 53;
                    iHashLong = v3h.A(message, jOffset);
                    i2 = i + iHashLong;
                    break;
                case 5:
                    i = i2 * 53;
                    iHashLong = bx7.hashLong(v3h.D(message, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 6:
                    i = i2 * 53;
                    iHashLong = v3h.A(message, jOffset);
                    i2 = i + iHashLong;
                    break;
                case 7:
                    i = i2 * 53;
                    iHashLong = bx7.hashBoolean(v3h.q(message, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 8:
                    i = i2 * 53;
                    iHashLong = ((String) v3h.F(message, jOffset)).hashCode();
                    i2 = i + iHashLong;
                    break;
                case 9:
                    Object objF = v3h.F(message, jOffset);
                    if (objF != null) {
                        iHashCode = objF.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iHashLong = v3h.F(message, jOffset).hashCode();
                    i2 = i + iHashLong;
                    break;
                case 11:
                    i = i2 * 53;
                    iHashLong = v3h.A(message, jOffset);
                    i2 = i + iHashLong;
                    break;
                case 12:
                    i = i2 * 53;
                    iHashLong = v3h.A(message, jOffset);
                    i2 = i + iHashLong;
                    break;
                case 13:
                    i = i2 * 53;
                    iHashLong = v3h.A(message, jOffset);
                    i2 = i + iHashLong;
                    break;
                case 14:
                    i = i2 * 53;
                    iHashLong = bx7.hashLong(v3h.D(message, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 15:
                    i = i2 * 53;
                    iHashLong = v3h.A(message, jOffset);
                    i2 = i + iHashLong;
                    break;
                case 16:
                    i = i2 * 53;
                    iHashLong = bx7.hashLong(v3h.D(message, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 17:
                    Object objF2 = v3h.F(message, jOffset);
                    if (objF2 != null) {
                        iHashCode = objF2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iHashLong = v3h.F(message, jOffset).hashCode();
                    i2 = i + iHashLong;
                    break;
                case 50:
                    i = i2 * 53;
                    iHashLong = v3h.F(message, jOffset).hashCode();
                    i2 = i + iHashLong;
                    break;
                case 51:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = bx7.hashLong(Double.doubleToLongBits(oneofDoubleAt(message, jOffset)));
                        i2 = i + iHashLong;
                    }
                    break;
                case 52:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = Float.floatToIntBits(oneofFloatAt(message, jOffset));
                        i2 = i + iHashLong;
                    }
                    break;
                case 53:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = bx7.hashLong(oneofLongAt(message, jOffset));
                        i2 = i + iHashLong;
                    }
                    break;
                case 54:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = bx7.hashLong(oneofLongAt(message, jOffset));
                        i2 = i + iHashLong;
                    }
                    break;
                case 55:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(message, jOffset);
                        i2 = i + iHashLong;
                    }
                    break;
                case 56:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = bx7.hashLong(oneofLongAt(message, jOffset));
                        i2 = i + iHashLong;
                    }
                    break;
                case 57:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(message, jOffset);
                        i2 = i + iHashLong;
                    }
                    break;
                case 58:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = bx7.hashBoolean(oneofBooleanAt(message, jOffset));
                        i2 = i + iHashLong;
                    }
                    break;
                case 59:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = ((String) v3h.F(message, jOffset)).hashCode();
                        i2 = i + iHashLong;
                    }
                    break;
                case 60:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = v3h.F(message, jOffset).hashCode();
                        i2 = i + iHashLong;
                    }
                    break;
                case 61:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = v3h.F(message, jOffset).hashCode();
                        i2 = i + iHashLong;
                    }
                    break;
                case 62:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(message, jOffset);
                        i2 = i + iHashLong;
                    }
                    break;
                case 63:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(message, jOffset);
                        i2 = i + iHashLong;
                    }
                    break;
                case 64:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(message, jOffset);
                        i2 = i + iHashLong;
                    }
                    break;
                case 65:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = bx7.hashLong(oneofLongAt(message, jOffset));
                        i2 = i + iHashLong;
                    }
                    break;
                case 66:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(message, jOffset);
                        i2 = i + iHashLong;
                    }
                    break;
                case 67:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = bx7.hashLong(oneofLongAt(message, jOffset));
                        i2 = i + iHashLong;
                    }
                    break;
                case 68:
                    if (isOneofPresent(message, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = v3h.F(message, jOffset).hashCode();
                        i2 = i + iHashLong;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.o.g(message).hashCode();
        return this.f ? (iHashCode2 * 53) + this.p.c(message).hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:58:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa A[SYNTHETIC] */
    @Override // defpackage.c7e
    public final boolean isInitialized(T message) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.k) {
            int i6 = this.j[i5];
            int iNumberAt = numberAt(i6);
            int iTypeAndOffsetAt = typeAndOffsetAt(i6);
            int i7 = this.a[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i3) {
                if (i8 != 1048575) {
                    i4 = G.getInt(message, i8);
                }
                i2 = i4;
                i = i8;
            } else {
                i = i3;
                i2 = i4;
            }
            if (isRequired(iTypeAndOffsetAt) && !isFieldPresent(message, i6, i, i2, i9)) {
                return false;
            }
            int iType = type(iTypeAndOffsetAt);
            if (iType == 9 || iType == 17) {
                if (isFieldPresent(message, i6, i, i2, i9) && !isInitialized(message, iTypeAndOffsetAt, getMessageFieldSchema(i6))) {
                    return false;
                }
            } else if (iType == 27) {
                if (!isListInitialized(message, iTypeAndOffsetAt, i6)) {
                    return false;
                }
            } else if (iType == 60 || iType == 68) {
                if (isOneofPresent(message, iNumberAt, i6) && !isInitialized(message, iTypeAndOffsetAt, getMessageFieldSchema(i6))) {
                    return false;
                }
            } else if (iType != 49) {
                if (iType == 50 && !isMapInitialized(message, iTypeAndOffsetAt, i6)) {
                    return false;
                }
            } else if (!isListInitialized(message, iTypeAndOffsetAt, i6)) {
                return false;
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        return !this.f || this.p.c(message).isInitialized();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x007c A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.c7e
    public void makeImmutable(T message) {
        if (isMutable(message)) {
            if (message instanceof mq6) {
                mq6 mq6Var = (mq6) message;
                mq6Var.k();
                mq6Var.j();
                mq6Var.F();
            }
            int length = this.a.length;
            for (int i = 0; i < length; i += 3) {
                int iTypeAndOffsetAt = typeAndOffsetAt(i);
                long jOffset = offset(iTypeAndOffsetAt);
                int iType = type(iTypeAndOffsetAt);
                if (iType != 9) {
                    if (iType != 60 && iType != 68) {
                        switch (iType) {
                            case 17:
                                if (isFieldPresent(message, i)) {
                                    getMessageFieldSchema(i).makeImmutable(G.getObject(message, jOffset));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.n.makeImmutableListAt(message, jOffset);
                                break;
                            case 50:
                                Unsafe unsafe = G;
                                Object object = unsafe.getObject(message, jOffset);
                                if (object != null) {
                                    unsafe.putObject(message, jOffset, this.q.toImmutable(object));
                                }
                                break;
                        }
                    } else if (isOneofPresent(message, numberAt(i), i)) {
                        getMessageFieldSchema(i).makeImmutable(G.getObject(message, jOffset));
                    }
                } else if (isFieldPresent(message, i)) {
                    getMessageFieldSchema(i).makeImmutable(G.getObject(message, jOffset));
                }
            }
            this.o.j(message);
            if (this.f) {
                this.p.f(message);
            }
        }
    }

    @Override // defpackage.c7e
    public void mergeFrom(T message, T other) {
        checkMutable(message);
        other.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            mergeSingleField(message, other, i);
        }
        q7e.G(this.o, message, other);
        if (this.f) {
            q7e.E(this.p, message, other);
        }
    }

    @Override // defpackage.c7e
    public T newInstance() {
        return (T) this.m.newInstance(this.e);
    }

    @Override // defpackage.c7e
    public void writeTo(T message, rzh writer) throws IOException {
        if (writer.fieldOrder() == rzh.a.DESCENDING) {
            writeFieldsInDescendingOrder(message, writer);
        } else {
            writeFieldsInAscendingOrder(message, writer);
        }
    }

    private boolean isFieldPresent(T message, int pos) {
        int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(pos);
        long j = 1048575 & iPresenceMaskAndOffsetAt;
        if (j != 1048575) {
            return (v3h.A(message, j) & (1 << (iPresenceMaskAndOffsetAt >>> 20))) != 0;
        }
        int iTypeAndOffsetAt = typeAndOffsetAt(pos);
        long jOffset = offset(iTypeAndOffsetAt);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                return Double.doubleToRawLongBits(v3h.v(message, jOffset)) != 0;
            case 1:
                return Float.floatToRawIntBits(v3h.x(message, jOffset)) != 0;
            case 2:
                return v3h.D(message, jOffset) != 0;
            case 3:
                return v3h.D(message, jOffset) != 0;
            case 4:
                return v3h.A(message, jOffset) != 0;
            case 5:
                return v3h.D(message, jOffset) != 0;
            case 6:
                return v3h.A(message, jOffset) != 0;
            case 7:
                return v3h.q(message, jOffset);
            case 8:
                Object objF = v3h.F(message, jOffset);
                if (objF instanceof String) {
                    return !((String) objF).isEmpty();
                }
                if (objF instanceof vi1) {
                    return !vi1.e.equals(objF);
                }
                throw new IllegalArgumentException();
            case 9:
                return v3h.F(message, jOffset) != null;
            case 10:
                return !vi1.e.equals(v3h.F(message, jOffset));
            case 11:
                return v3h.A(message, jOffset) != 0;
            case 12:
                return v3h.A(message, jOffset) != 0;
            case 13:
                return v3h.A(message, jOffset) != 0;
            case 14:
                return v3h.D(message, jOffset) != 0;
            case 15:
                return v3h.A(message, jOffset) != 0;
            case 16:
                return v3h.D(message, jOffset) != 0;
            case 17:
                return v3h.F(message, jOffset) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private int positionForFieldNumber(final int number, final int min) {
        if (number < this.c || number > this.d) {
            return -1;
        }
        return slowPositionForFieldNumber(number, min);
    }

    @Override // defpackage.c7e
    public void mergeFrom(T message, c9d reader, q75 extensionRegistry) throws Throwable {
        extensionRegistry.getClass();
        checkMutable(message);
        mergeFromHelper(this.o, this.p, message, reader, extensionRegistry);
    }

    private boolean equals(T message, T other, int pos) {
        int iTypeAndOffsetAt = typeAndOffsetAt(pos);
        long jOffset = offset(iTypeAndOffsetAt);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                return arePresentForEquals(message, other, pos) && Double.doubleToLongBits(v3h.v(message, jOffset)) == Double.doubleToLongBits(v3h.v(other, jOffset));
            case 1:
                return arePresentForEquals(message, other, pos) && Float.floatToIntBits(v3h.x(message, jOffset)) == Float.floatToIntBits(v3h.x(other, jOffset));
            case 2:
                return arePresentForEquals(message, other, pos) && v3h.D(message, jOffset) == v3h.D(other, jOffset);
            case 3:
                return arePresentForEquals(message, other, pos) && v3h.D(message, jOffset) == v3h.D(other, jOffset);
            case 4:
                return arePresentForEquals(message, other, pos) && v3h.A(message, jOffset) == v3h.A(other, jOffset);
            case 5:
                return arePresentForEquals(message, other, pos) && v3h.D(message, jOffset) == v3h.D(other, jOffset);
            case 6:
                return arePresentForEquals(message, other, pos) && v3h.A(message, jOffset) == v3h.A(other, jOffset);
            case 7:
                return arePresentForEquals(message, other, pos) && v3h.q(message, jOffset) == v3h.q(other, jOffset);
            case 8:
                return arePresentForEquals(message, other, pos) && q7e.H(v3h.F(message, jOffset), v3h.F(other, jOffset));
            case 9:
                return arePresentForEquals(message, other, pos) && q7e.H(v3h.F(message, jOffset), v3h.F(other, jOffset));
            case 10:
                return arePresentForEquals(message, other, pos) && q7e.H(v3h.F(message, jOffset), v3h.F(other, jOffset));
            case 11:
                return arePresentForEquals(message, other, pos) && v3h.A(message, jOffset) == v3h.A(other, jOffset);
            case 12:
                return arePresentForEquals(message, other, pos) && v3h.A(message, jOffset) == v3h.A(other, jOffset);
            case 13:
                return arePresentForEquals(message, other, pos) && v3h.A(message, jOffset) == v3h.A(other, jOffset);
            case 14:
                return arePresentForEquals(message, other, pos) && v3h.D(message, jOffset) == v3h.D(other, jOffset);
            case 15:
                return arePresentForEquals(message, other, pos) && v3h.A(message, jOffset) == v3h.A(other, jOffset);
            case 16:
                return arePresentForEquals(message, other, pos) && v3h.D(message, jOffset) == v3h.D(other, jOffset);
            case 17:
                return arePresentForEquals(message, other, pos) && q7e.H(v3h.F(message, jOffset), v3h.F(other, jOffset));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return q7e.H(v3h.F(message, jOffset), v3h.F(other, jOffset));
            case 50:
                return q7e.H(v3h.F(message, jOffset), v3h.F(other, jOffset));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return isOneofCaseEqual(message, other, pos) && q7e.H(v3h.F(message, jOffset), v3h.F(other, jOffset));
            default:
                return true;
        }
    }

    @Override // defpackage.c7e
    public void mergeFrom(T message, byte[] data, int position, int limit, y50.b registers) throws IOException {
        f(message, data, position, limit, 0, registers);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean isInitialized(Object message, int typeAndOffset, c7e schema) {
        return schema.isInitialized(v3h.F(message, offset(typeAndOffset)));
    }
}
