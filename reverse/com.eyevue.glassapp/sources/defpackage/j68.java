package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class j68 {
    public static final j68 C;
    public static final j68 F;
    public static final j68 H;
    public static final j68 L;
    public static final j68 M;
    public static final j68 N;
    public static final /* synthetic */ j68[] Q;
    public static final j68 d;
    public static final j68 e;
    public static final j68 f;
    public static final j68 m;
    public final Class<?> a;
    public final Class<?> b;
    public final Object c;

    static {
        j68 j68Var = new j68("VOID", 0, Void.class, Void.class, null);
        d = j68Var;
        Class cls = Integer.TYPE;
        j68 j68Var2 = new j68("INT", 1, cls, Integer.class, 0);
        e = j68Var2;
        j68 j68Var3 = new j68("LONG", 2, Long.TYPE, Long.class, 0L);
        f = j68Var3;
        j68 j68Var4 = new j68("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        m = j68Var4;
        j68 j68Var5 = new j68("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        C = j68Var5;
        j68 j68Var6 = new j68("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        F = j68Var6;
        j68 j68Var7 = new j68("STRING", 6, String.class, String.class, "");
        H = j68Var7;
        j68 j68Var8 = new j68("BYTE_STRING", 7, vi1.class, vi1.class, vi1.e);
        L = j68Var8;
        j68 j68Var9 = new j68("ENUM", 8, cls, Integer.class, null);
        M = j68Var9;
        j68 j68Var10 = new j68("MESSAGE", 9, Object.class, Object.class, null);
        N = j68Var10;
        Q = new j68[]{j68Var, j68Var2, j68Var3, j68Var4, j68Var5, j68Var6, j68Var7, j68Var8, j68Var9, j68Var10};
    }

    private j68(String $enum$name, int $enum$ordinal, Class type, Class boxedType, Object defaultDefault) {
        super($enum$name, $enum$ordinal);
        this.a = type;
        this.b = boxedType;
        this.c = defaultDefault;
    }

    public static j68 valueOf(String name) {
        return (j68) Enum.valueOf(j68.class, name);
    }

    public static j68[] values() {
        return (j68[]) Q.clone();
    }

    public Class<?> getBoxedType() {
        return this.b;
    }

    public Object getDefaultDefault() {
        return this.c;
    }

    public Class<?> getType() {
        return this.a;
    }

    public boolean isValidType(Class<?> t) {
        return this.a.isAssignableFrom(t);
    }
}
