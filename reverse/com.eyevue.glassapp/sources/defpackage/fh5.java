package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'f' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes5.dex */
public final class fh5 {
    public static final fh5 A1;
    public static final fh5 B1;
    public static final fh5 C;
    public static final fh5 C1;
    public static final fh5 D1;
    public static final fh5 E1;
    public static final fh5 F;
    public static final fh5 F1;
    public static final fh5 G1;
    public static final fh5 H;
    public static final fh5 H1;
    public static final fh5 I1;
    public static final fh5 J1;
    public static final fh5 K1;
    public static final fh5 L;
    public static final fh5 L1;
    public static final fh5 M;
    public static final fh5 M1;
    public static final fh5 N;
    public static final fh5 N1;
    public static final fh5 O1;
    public static final fh5 P1;
    public static final fh5 Q;
    public static final fh5 Q1;
    public static final fh5 R1;
    public static final fh5 S1;
    public static final fh5[] T1;
    public static final Type[] U1;
    public static final /* synthetic */ fh5[] V1;
    public static final fh5 X;
    public static final fh5 Y;
    public static final fh5 Z;
    public static final fh5 f;
    public static final fh5 g1;
    public static final fh5 h1;
    public static final fh5 i1;
    public static final fh5 j1;
    public static final fh5 k1;
    public static final fh5 l1;
    public static final fh5 m;
    public static final fh5 m1;
    public static final fh5 n1;
    public static final fh5 o1;
    public static final fh5 p1;
    public static final fh5 q1;
    public static final fh5 r1;
    public static final fh5 s1;
    public static final fh5 t1;
    public static final fh5 u1;
    public static final fh5 v1;
    public static final fh5 w1;
    public static final fh5 x1;
    public static final fh5 y1;
    public static final fh5 z1;
    public final i68 a;
    public final int b;
    public final b c;
    public final Class<?> d;
    public final boolean e;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[i68.values().length];
            b = iArr;
            try {
                iArr[i68.L.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[i68.N.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[i68.H.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            a = iArr2;
            try {
                iArr2[b.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum b {
        SCALAR(false),
        VECTOR(true),
        PACKED_VECTOR(true),
        MAP(false);

        public final boolean a;

        b(boolean isList) {
            this.a = isList;
        }

        public boolean isList() {
            return this.a;
        }
    }

    static {
        b bVar = b.SCALAR;
        i68 i68Var = i68.C;
        fh5 fh5Var = new fh5("DOUBLE", 0, 0, bVar, i68Var);
        f = fh5Var;
        i68 i68Var2 = i68.m;
        fh5 fh5Var2 = new fh5("FLOAT", 1, 1, bVar, i68Var2);
        m = fh5Var2;
        i68 i68Var3 = i68.f;
        fh5 fh5Var3 = new fh5("INT64", 2, 2, bVar, i68Var3);
        C = fh5Var3;
        fh5 fh5Var4 = new fh5("UINT64", 3, 3, bVar, i68Var3);
        F = fh5Var4;
        i68 i68Var4 = i68.e;
        fh5 fh5Var5 = new fh5("INT32", 4, 4, bVar, i68Var4);
        H = fh5Var5;
        fh5 fh5Var6 = new fh5("FIXED64", 5, 5, bVar, i68Var3);
        L = fh5Var6;
        fh5 fh5Var7 = new fh5("FIXED32", 6, 6, bVar, i68Var4);
        M = fh5Var7;
        i68 i68Var5 = i68.F;
        fh5 fh5Var8 = new fh5("BOOL", 7, 7, bVar, i68Var5);
        N = fh5Var8;
        i68 i68Var6 = i68.H;
        fh5 fh5Var9 = new fh5("STRING", 8, 8, bVar, i68Var6);
        Q = fh5Var9;
        i68 i68Var7 = i68.N;
        fh5 fh5Var10 = new fh5("MESSAGE", 9, 9, bVar, i68Var7);
        X = fh5Var10;
        i68 i68Var8 = i68.L;
        fh5 fh5Var11 = new fh5("BYTES", 10, 10, bVar, i68Var8);
        Y = fh5Var11;
        fh5 fh5Var12 = new fh5("UINT32", 11, 11, bVar, i68Var4);
        Z = fh5Var12;
        i68 i68Var9 = i68.M;
        fh5 fh5Var13 = new fh5("ENUM", 12, 12, bVar, i68Var9);
        g1 = fh5Var13;
        fh5 fh5Var14 = new fh5("SFIXED32", 13, 13, bVar, i68Var4);
        h1 = fh5Var14;
        fh5 fh5Var15 = new fh5("SFIXED64", 14, 14, bVar, i68Var3);
        i1 = fh5Var15;
        fh5 fh5Var16 = new fh5("SINT32", 15, 15, bVar, i68Var4);
        j1 = fh5Var16;
        fh5 fh5Var17 = new fh5("SINT64", 16, 16, bVar, i68Var3);
        k1 = fh5Var17;
        fh5 fh5Var18 = new fh5("GROUP", 17, 17, bVar, i68Var7);
        l1 = fh5Var18;
        b bVar2 = b.VECTOR;
        fh5 fh5Var19 = new fh5("DOUBLE_LIST", 18, 18, bVar2, i68Var);
        m1 = fh5Var19;
        fh5 fh5Var20 = new fh5("FLOAT_LIST", 19, 19, bVar2, i68Var2);
        n1 = fh5Var20;
        fh5 fh5Var21 = new fh5("INT64_LIST", 20, 20, bVar2, i68Var3);
        o1 = fh5Var21;
        fh5 fh5Var22 = new fh5("UINT64_LIST", 21, 21, bVar2, i68Var3);
        p1 = fh5Var22;
        fh5 fh5Var23 = new fh5("INT32_LIST", 22, 22, bVar2, i68Var4);
        q1 = fh5Var23;
        fh5 fh5Var24 = new fh5("FIXED64_LIST", 23, 23, bVar2, i68Var3);
        r1 = fh5Var24;
        fh5 fh5Var25 = new fh5("FIXED32_LIST", 24, 24, bVar2, i68Var4);
        s1 = fh5Var25;
        fh5 fh5Var26 = new fh5("BOOL_LIST", 25, 25, bVar2, i68Var5);
        t1 = fh5Var26;
        fh5 fh5Var27 = new fh5("STRING_LIST", 26, 26, bVar2, i68Var6);
        u1 = fh5Var27;
        fh5 fh5Var28 = new fh5("MESSAGE_LIST", 27, 27, bVar2, i68Var7);
        v1 = fh5Var28;
        fh5 fh5Var29 = new fh5("BYTES_LIST", 28, 28, bVar2, i68Var8);
        w1 = fh5Var29;
        fh5 fh5Var30 = new fh5("UINT32_LIST", 29, 29, bVar2, i68Var4);
        x1 = fh5Var30;
        fh5 fh5Var31 = new fh5("ENUM_LIST", 30, 30, bVar2, i68Var9);
        y1 = fh5Var31;
        fh5 fh5Var32 = new fh5("SFIXED32_LIST", 31, 31, bVar2, i68Var4);
        z1 = fh5Var32;
        fh5 fh5Var33 = new fh5("SFIXED64_LIST", 32, 32, bVar2, i68Var3);
        A1 = fh5Var33;
        fh5 fh5Var34 = new fh5("SINT32_LIST", 33, 33, bVar2, i68Var4);
        B1 = fh5Var34;
        fh5 fh5Var35 = new fh5("SINT64_LIST", 34, 34, bVar2, i68Var3);
        C1 = fh5Var35;
        b bVar3 = b.PACKED_VECTOR;
        fh5 fh5Var36 = new fh5("DOUBLE_LIST_PACKED", 35, 35, bVar3, i68Var);
        D1 = fh5Var36;
        fh5 fh5Var37 = new fh5("FLOAT_LIST_PACKED", 36, 36, bVar3, i68Var2);
        E1 = fh5Var37;
        fh5 fh5Var38 = new fh5("INT64_LIST_PACKED", 37, 37, bVar3, i68Var3);
        F1 = fh5Var38;
        fh5 fh5Var39 = new fh5("UINT64_LIST_PACKED", 38, 38, bVar3, i68Var3);
        G1 = fh5Var39;
        fh5 fh5Var40 = new fh5("INT32_LIST_PACKED", 39, 39, bVar3, i68Var4);
        H1 = fh5Var40;
        fh5 fh5Var41 = new fh5("FIXED64_LIST_PACKED", 40, 40, bVar3, i68Var3);
        I1 = fh5Var41;
        fh5 fh5Var42 = new fh5("FIXED32_LIST_PACKED", 41, 41, bVar3, i68Var4);
        J1 = fh5Var42;
        fh5 fh5Var43 = new fh5("BOOL_LIST_PACKED", 42, 42, bVar3, i68Var5);
        K1 = fh5Var43;
        fh5 fh5Var44 = new fh5("UINT32_LIST_PACKED", 43, 43, bVar3, i68Var4);
        L1 = fh5Var44;
        fh5 fh5Var45 = new fh5("ENUM_LIST_PACKED", 44, 44, bVar3, i68Var9);
        M1 = fh5Var45;
        fh5 fh5Var46 = new fh5("SFIXED32_LIST_PACKED", 45, 45, bVar3, i68Var4);
        N1 = fh5Var46;
        fh5 fh5Var47 = new fh5("SFIXED64_LIST_PACKED", 46, 46, bVar3, i68Var3);
        O1 = fh5Var47;
        fh5 fh5Var48 = new fh5("SINT32_LIST_PACKED", 47, 47, bVar3, i68Var4);
        P1 = fh5Var48;
        fh5 fh5Var49 = new fh5("SINT64_LIST_PACKED", 48, 48, bVar3, i68Var3);
        Q1 = fh5Var49;
        fh5 fh5Var50 = new fh5("GROUP_LIST", 49, 49, bVar2, i68Var7);
        R1 = fh5Var50;
        fh5 fh5Var51 = new fh5("MAP", 50, 50, b.MAP, i68.d);
        S1 = fh5Var51;
        V1 = new fh5[]{fh5Var, fh5Var2, fh5Var3, fh5Var4, fh5Var5, fh5Var6, fh5Var7, fh5Var8, fh5Var9, fh5Var10, fh5Var11, fh5Var12, fh5Var13, fh5Var14, fh5Var15, fh5Var16, fh5Var17, fh5Var18, fh5Var19, fh5Var20, fh5Var21, fh5Var22, fh5Var23, fh5Var24, fh5Var25, fh5Var26, fh5Var27, fh5Var28, fh5Var29, fh5Var30, fh5Var31, fh5Var32, fh5Var33, fh5Var34, fh5Var35, fh5Var36, fh5Var37, fh5Var38, fh5Var39, fh5Var40, fh5Var41, fh5Var42, fh5Var43, fh5Var44, fh5Var45, fh5Var46, fh5Var47, fh5Var48, fh5Var49, fh5Var50, fh5Var51};
        U1 = new Type[0];
        fh5[] fh5VarArrValues = values();
        T1 = new fh5[fh5VarArrValues.length];
        for (fh5 fh5Var52 : fh5VarArrValues) {
            T1[fh5Var52.b] = fh5Var52;
        }
    }

    private fh5(String $enum$name, int $enum$ordinal, int id, b collection, i68 javaType) {
        int i;
        super($enum$name, $enum$ordinal);
        this.b = id;
        this.c = collection;
        this.a = javaType;
        int i2 = a.a[collection.ordinal()];
        if (i2 == 1 || i2 == 2) {
            this.d = javaType.getBoxedType();
        } else {
            this.d = null;
        }
        this.e = (collection != b.SCALAR || (i = a.b[javaType.ordinal()]) == 1 || i == 2 || i == 3) ? false : true;
    }

    public static fh5 forId(int id) {
        if (id < 0) {
            return null;
        }
        fh5[] fh5VarArr = T1;
        if (id >= fh5VarArr.length) {
            return null;
        }
        return fh5VarArr[id];
    }

    private static Type getGenericSuperList(Class<?> clazz) {
        for (Type type : clazz.getGenericInterfaces()) {
            if ((type instanceof ParameterizedType) && List.class.isAssignableFrom((Class) ((ParameterizedType) type).getRawType())) {
                return type;
            }
        }
        Type genericSuperclass = clazz.getGenericSuperclass();
        if ((genericSuperclass instanceof ParameterizedType) && List.class.isAssignableFrom((Class) ((ParameterizedType) genericSuperclass).getRawType())) {
            return genericSuperclass;
        }
        return null;
    }

    private static Type getListParameter(Class<?> clazz, Type[] realTypes) {
        while (true) {
            int i = 0;
            if (clazz == List.class) {
                if (realTypes.length == 1) {
                    return realTypes[0];
                }
                throw new RuntimeException("Unable to identify parameter type for List<T>");
            }
            Type genericSuperList = getGenericSuperList(clazz);
            if (!(genericSuperList instanceof ParameterizedType)) {
                realTypes = U1;
                Class<?>[] interfaces = clazz.getInterfaces();
                int length = interfaces.length;
                while (true) {
                    if (i >= length) {
                        clazz = clazz.getSuperclass();
                        break;
                    }
                    Class<?> cls = interfaces[i];
                    if (List.class.isAssignableFrom(cls)) {
                        clazz = cls;
                        break;
                    }
                    i++;
                }
            } else {
                ParameterizedType parameterizedType = (ParameterizedType) genericSuperList;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                for (int i2 = 0; i2 < actualTypeArguments.length; i2++) {
                    Type type = actualTypeArguments[i2];
                    if (type instanceof TypeVariable) {
                        TypeVariable<Class<?>>[] typeParameters = clazz.getTypeParameters();
                        if (realTypes.length != typeParameters.length) {
                            throw new RuntimeException("Type array mismatch");
                        }
                        int i3 = 0;
                        while (true) {
                            if (i3 >= typeParameters.length) {
                                throw new RuntimeException("Unable to find replacement for " + type);
                            }
                            if (type == typeParameters[i3]) {
                                actualTypeArguments[i2] = realTypes[i3];
                                break;
                            }
                            i3++;
                        }
                    }
                }
                clazz = (Class) parameterizedType.getRawType();
                realTypes = actualTypeArguments;
            }
        }
    }

    private boolean isValidForList(Field field) {
        Class<?> type = field.getType();
        if (!this.a.getType().isAssignableFrom(type)) {
            return false;
        }
        Type[] actualTypeArguments = U1;
        if (field.getGenericType() instanceof ParameterizedType) {
            actualTypeArguments = ((ParameterizedType) field.getGenericType()).getActualTypeArguments();
        }
        Type listParameter = getListParameter(type, actualTypeArguments);
        if (listParameter instanceof Class) {
            return this.d.isAssignableFrom((Class) listParameter);
        }
        return true;
    }

    public static fh5 valueOf(String name) {
        return (fh5) Enum.valueOf(fh5.class, name);
    }

    public static fh5[] values() {
        return (fh5[]) V1.clone();
    }

    public i68 getJavaType() {
        return this.a;
    }

    public int id() {
        return this.b;
    }

    public boolean isList() {
        return this.c.isList();
    }

    public boolean isMap() {
        return this.c == b.MAP;
    }

    public boolean isPacked() {
        return b.PACKED_VECTOR.equals(this.c);
    }

    public boolean isPrimitiveScalar() {
        return this.e;
    }

    public boolean isScalar() {
        return this.c == b.SCALAR;
    }

    public boolean isValidForField(Field field) {
        return b.VECTOR.equals(this.c) ? isValidForList(field) : this.a.getType().isAssignableFrom(field.getType());
    }
}
