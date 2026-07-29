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
/* JADX INFO: loaded from: classes3.dex */
public final class eh5 {
    public static final eh5 A1;
    public static final eh5 B1;
    public static final eh5 C;
    public static final eh5 C1;
    public static final eh5 D1;
    public static final eh5 E1;
    public static final eh5 F;
    public static final eh5 F1;
    public static final eh5 G1;
    public static final eh5 H;
    public static final eh5 H1;
    public static final eh5 I1;
    public static final eh5 J1;
    public static final eh5 K1;
    public static final eh5 L;
    public static final eh5 L1;
    public static final eh5 M;
    public static final eh5 M1;
    public static final eh5 N;
    public static final eh5 N1;
    public static final eh5 O1;
    public static final eh5 P1;
    public static final eh5 Q;
    public static final eh5 Q1;
    public static final eh5 R1;
    public static final eh5 S1;
    public static final eh5[] T1;
    public static final Type[] U1;
    public static final /* synthetic */ eh5[] V1;
    public static final eh5 X;
    public static final eh5 Y;
    public static final eh5 Z;
    public static final eh5 f;
    public static final eh5 g1;
    public static final eh5 h1;
    public static final eh5 i1;
    public static final eh5 j1;
    public static final eh5 k1;
    public static final eh5 l1;
    public static final eh5 m;
    public static final eh5 m1;
    public static final eh5 n1;
    public static final eh5 o1;
    public static final eh5 p1;
    public static final eh5 q1;
    public static final eh5 r1;
    public static final eh5 s1;
    public static final eh5 t1;
    public static final eh5 u1;
    public static final eh5 v1;
    public static final eh5 w1;
    public static final eh5 x1;
    public static final eh5 y1;
    public static final eh5 z1;
    public final j68 a;
    public final int b;
    public final b c;
    public final Class<?> d;
    public final boolean e;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[j68.values().length];
            b = iArr;
            try {
                iArr[j68.L.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[j68.N.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[j68.H.ordinal()] = 3;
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
        j68 j68Var = j68.C;
        eh5 eh5Var = new eh5("DOUBLE", 0, 0, bVar, j68Var);
        f = eh5Var;
        j68 j68Var2 = j68.m;
        eh5 eh5Var2 = new eh5("FLOAT", 1, 1, bVar, j68Var2);
        m = eh5Var2;
        j68 j68Var3 = j68.f;
        eh5 eh5Var3 = new eh5("INT64", 2, 2, bVar, j68Var3);
        C = eh5Var3;
        eh5 eh5Var4 = new eh5("UINT64", 3, 3, bVar, j68Var3);
        F = eh5Var4;
        j68 j68Var4 = j68.e;
        eh5 eh5Var5 = new eh5("INT32", 4, 4, bVar, j68Var4);
        H = eh5Var5;
        eh5 eh5Var6 = new eh5("FIXED64", 5, 5, bVar, j68Var3);
        L = eh5Var6;
        eh5 eh5Var7 = new eh5("FIXED32", 6, 6, bVar, j68Var4);
        M = eh5Var7;
        j68 j68Var5 = j68.F;
        eh5 eh5Var8 = new eh5("BOOL", 7, 7, bVar, j68Var5);
        N = eh5Var8;
        j68 j68Var6 = j68.H;
        eh5 eh5Var9 = new eh5("STRING", 8, 8, bVar, j68Var6);
        Q = eh5Var9;
        j68 j68Var7 = j68.N;
        eh5 eh5Var10 = new eh5("MESSAGE", 9, 9, bVar, j68Var7);
        X = eh5Var10;
        j68 j68Var8 = j68.L;
        eh5 eh5Var11 = new eh5("BYTES", 10, 10, bVar, j68Var8);
        Y = eh5Var11;
        eh5 eh5Var12 = new eh5("UINT32", 11, 11, bVar, j68Var4);
        Z = eh5Var12;
        j68 j68Var9 = j68.M;
        eh5 eh5Var13 = new eh5("ENUM", 12, 12, bVar, j68Var9);
        g1 = eh5Var13;
        eh5 eh5Var14 = new eh5("SFIXED32", 13, 13, bVar, j68Var4);
        h1 = eh5Var14;
        eh5 eh5Var15 = new eh5("SFIXED64", 14, 14, bVar, j68Var3);
        i1 = eh5Var15;
        eh5 eh5Var16 = new eh5("SINT32", 15, 15, bVar, j68Var4);
        j1 = eh5Var16;
        eh5 eh5Var17 = new eh5("SINT64", 16, 16, bVar, j68Var3);
        k1 = eh5Var17;
        eh5 eh5Var18 = new eh5("GROUP", 17, 17, bVar, j68Var7);
        l1 = eh5Var18;
        b bVar2 = b.VECTOR;
        eh5 eh5Var19 = new eh5("DOUBLE_LIST", 18, 18, bVar2, j68Var);
        m1 = eh5Var19;
        eh5 eh5Var20 = new eh5("FLOAT_LIST", 19, 19, bVar2, j68Var2);
        n1 = eh5Var20;
        eh5 eh5Var21 = new eh5("INT64_LIST", 20, 20, bVar2, j68Var3);
        o1 = eh5Var21;
        eh5 eh5Var22 = new eh5("UINT64_LIST", 21, 21, bVar2, j68Var3);
        p1 = eh5Var22;
        eh5 eh5Var23 = new eh5("INT32_LIST", 22, 22, bVar2, j68Var4);
        q1 = eh5Var23;
        eh5 eh5Var24 = new eh5("FIXED64_LIST", 23, 23, bVar2, j68Var3);
        r1 = eh5Var24;
        eh5 eh5Var25 = new eh5("FIXED32_LIST", 24, 24, bVar2, j68Var4);
        s1 = eh5Var25;
        eh5 eh5Var26 = new eh5("BOOL_LIST", 25, 25, bVar2, j68Var5);
        t1 = eh5Var26;
        eh5 eh5Var27 = new eh5("STRING_LIST", 26, 26, bVar2, j68Var6);
        u1 = eh5Var27;
        eh5 eh5Var28 = new eh5("MESSAGE_LIST", 27, 27, bVar2, j68Var7);
        v1 = eh5Var28;
        eh5 eh5Var29 = new eh5("BYTES_LIST", 28, 28, bVar2, j68Var8);
        w1 = eh5Var29;
        eh5 eh5Var30 = new eh5("UINT32_LIST", 29, 29, bVar2, j68Var4);
        x1 = eh5Var30;
        eh5 eh5Var31 = new eh5("ENUM_LIST", 30, 30, bVar2, j68Var9);
        y1 = eh5Var31;
        eh5 eh5Var32 = new eh5("SFIXED32_LIST", 31, 31, bVar2, j68Var4);
        z1 = eh5Var32;
        eh5 eh5Var33 = new eh5("SFIXED64_LIST", 32, 32, bVar2, j68Var3);
        A1 = eh5Var33;
        eh5 eh5Var34 = new eh5("SINT32_LIST", 33, 33, bVar2, j68Var4);
        B1 = eh5Var34;
        eh5 eh5Var35 = new eh5("SINT64_LIST", 34, 34, bVar2, j68Var3);
        C1 = eh5Var35;
        b bVar3 = b.PACKED_VECTOR;
        eh5 eh5Var36 = new eh5("DOUBLE_LIST_PACKED", 35, 35, bVar3, j68Var);
        D1 = eh5Var36;
        eh5 eh5Var37 = new eh5("FLOAT_LIST_PACKED", 36, 36, bVar3, j68Var2);
        E1 = eh5Var37;
        eh5 eh5Var38 = new eh5("INT64_LIST_PACKED", 37, 37, bVar3, j68Var3);
        F1 = eh5Var38;
        eh5 eh5Var39 = new eh5("UINT64_LIST_PACKED", 38, 38, bVar3, j68Var3);
        G1 = eh5Var39;
        eh5 eh5Var40 = new eh5("INT32_LIST_PACKED", 39, 39, bVar3, j68Var4);
        H1 = eh5Var40;
        eh5 eh5Var41 = new eh5("FIXED64_LIST_PACKED", 40, 40, bVar3, j68Var3);
        I1 = eh5Var41;
        eh5 eh5Var42 = new eh5("FIXED32_LIST_PACKED", 41, 41, bVar3, j68Var4);
        J1 = eh5Var42;
        eh5 eh5Var43 = new eh5("BOOL_LIST_PACKED", 42, 42, bVar3, j68Var5);
        K1 = eh5Var43;
        eh5 eh5Var44 = new eh5("UINT32_LIST_PACKED", 43, 43, bVar3, j68Var4);
        L1 = eh5Var44;
        eh5 eh5Var45 = new eh5("ENUM_LIST_PACKED", 44, 44, bVar3, j68Var9);
        M1 = eh5Var45;
        eh5 eh5Var46 = new eh5("SFIXED32_LIST_PACKED", 45, 45, bVar3, j68Var4);
        N1 = eh5Var46;
        eh5 eh5Var47 = new eh5("SFIXED64_LIST_PACKED", 46, 46, bVar3, j68Var3);
        O1 = eh5Var47;
        eh5 eh5Var48 = new eh5("SINT32_LIST_PACKED", 47, 47, bVar3, j68Var4);
        P1 = eh5Var48;
        eh5 eh5Var49 = new eh5("SINT64_LIST_PACKED", 48, 48, bVar3, j68Var3);
        Q1 = eh5Var49;
        eh5 eh5Var50 = new eh5("GROUP_LIST", 49, 49, bVar2, j68Var7);
        R1 = eh5Var50;
        eh5 eh5Var51 = new eh5("MAP", 50, 50, b.MAP, j68.d);
        S1 = eh5Var51;
        V1 = new eh5[]{eh5Var, eh5Var2, eh5Var3, eh5Var4, eh5Var5, eh5Var6, eh5Var7, eh5Var8, eh5Var9, eh5Var10, eh5Var11, eh5Var12, eh5Var13, eh5Var14, eh5Var15, eh5Var16, eh5Var17, eh5Var18, eh5Var19, eh5Var20, eh5Var21, eh5Var22, eh5Var23, eh5Var24, eh5Var25, eh5Var26, eh5Var27, eh5Var28, eh5Var29, eh5Var30, eh5Var31, eh5Var32, eh5Var33, eh5Var34, eh5Var35, eh5Var36, eh5Var37, eh5Var38, eh5Var39, eh5Var40, eh5Var41, eh5Var42, eh5Var43, eh5Var44, eh5Var45, eh5Var46, eh5Var47, eh5Var48, eh5Var49, eh5Var50, eh5Var51};
        U1 = new Type[0];
        eh5[] eh5VarArrValues = values();
        T1 = new eh5[eh5VarArrValues.length];
        for (eh5 eh5Var52 : eh5VarArrValues) {
            T1[eh5Var52.b] = eh5Var52;
        }
    }

    private eh5(String $enum$name, int $enum$ordinal, int id, b collection, j68 javaType) {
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

    public static eh5 forId(int id) {
        if (id < 0) {
            return null;
        }
        eh5[] eh5VarArr = T1;
        if (id >= eh5VarArr.length) {
            return null;
        }
        return eh5VarArr[id];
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

    public static eh5 valueOf(String name) {
        return (eh5) Enum.valueOf(eh5.class, name);
    }

    public static eh5[] values() {
        return (eh5[]) V1.clone();
    }

    public j68 getJavaType() {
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
