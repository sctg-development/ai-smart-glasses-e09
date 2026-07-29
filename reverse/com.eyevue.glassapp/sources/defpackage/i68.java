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
/* JADX INFO: loaded from: classes5.dex */
public final class i68 {
    public static final i68 C;
    public static final i68 F;
    public static final i68 H;
    public static final i68 L;
    public static final i68 M;
    public static final i68 N;
    public static final /* synthetic */ i68[] Q;
    public static final i68 d;
    public static final i68 e;
    public static final i68 f;
    public static final i68 m;
    public final Class<?> a;
    public final Class<?> b;
    public final Object c;

    static {
        i68 i68Var = new i68("VOID", 0, Void.class, Void.class, null);
        d = i68Var;
        Class cls = Integer.TYPE;
        i68 i68Var2 = new i68("INT", 1, cls, Integer.class, 0);
        e = i68Var2;
        i68 i68Var3 = new i68("LONG", 2, Long.TYPE, Long.class, 0L);
        f = i68Var3;
        i68 i68Var4 = new i68("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        m = i68Var4;
        i68 i68Var5 = new i68("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        C = i68Var5;
        i68 i68Var6 = new i68("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        F = i68Var6;
        i68 i68Var7 = new i68("STRING", 6, String.class, String.class, "");
        H = i68Var7;
        i68 i68Var8 = new i68("BYTE_STRING", 7, ui1.class, ui1.class, ui1.e);
        L = i68Var8;
        i68 i68Var9 = new i68("ENUM", 8, cls, Integer.class, null);
        M = i68Var9;
        i68 i68Var10 = new i68("MESSAGE", 9, Object.class, Object.class, null);
        N = i68Var10;
        Q = new i68[]{i68Var, i68Var2, i68Var3, i68Var4, i68Var5, i68Var6, i68Var7, i68Var8, i68Var9, i68Var10};
    }

    private i68(String $enum$name, int $enum$ordinal, Class type, Class boxedType, Object defaultDefault) {
        super($enum$name, $enum$ordinal);
        this.a = type;
        this.b = boxedType;
        this.c = defaultDefault;
    }

    public static i68 valueOf(String name) {
        return (i68) Enum.valueOf(i68.class, name);
    }

    public static i68[] values() {
        return (i68[]) Q.clone();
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
