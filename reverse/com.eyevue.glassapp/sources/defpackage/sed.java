package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes7.dex */
public final class sed implements rr5 {
    public static final sed C;
    public static final sed F;
    public static final /* synthetic */ sed[] H;
    public static final /* synthetic */ qv4 L;
    public static final sed c;
    public static final sed d;
    public static final sed e;
    public static final sed f;
    public static final sed m;
    public final int a;
    public final int b;

    private static final /* synthetic */ sed[] $values() {
        return new sed[]{c, d, e, f, m, C, F};
    }

    static {
        int i = 2;
        c = new sed("IGNORE_CASE", 0, i, 0, 2, null);
        int i2 = 2;
        oo3 oo3Var = null;
        int i3 = 0;
        d = new sed("MULTILINE", 1, 8, i3, i2, oo3Var);
        int i4 = 2;
        oo3 oo3Var2 = null;
        int i5 = 0;
        e = new sed("LITERAL", i, 16, i5, i4, oo3Var2);
        f = new sed("UNIX_LINES", 3, 1, i3, i2, oo3Var);
        m = new sed("COMMENTS", 4, 4, i5, i4, oo3Var2);
        C = new sed("DOT_MATCHES_ALL", 5, 32, i3, i2, oo3Var);
        F = new sed("CANON_EQ", 6, 128, i5, i4, oo3Var2);
        sed[] sedVarArr$values = $values();
        H = sedVarArr$values;
        L = sv4.enumEntries(sedVarArr$values);
    }

    private sed(String str, int i, int i2, int i3) {
        super(str, i);
        this.a = i2;
        this.b = i3;
    }

    @dza
    public static qv4<sed> getEntries() {
        return L;
    }

    public static sed valueOf(String str) {
        return (sed) Enum.valueOf(sed.class, str);
    }

    public static sed[] values() {
        return (sed[]) H.clone();
    }

    @Override // defpackage.rr5
    public int getMask() {
        return this.b;
    }

    @Override // defpackage.rr5
    public int getValue() {
        return this.a;
    }

    public /* synthetic */ sed(String str, int i, int i2, int i3, int i4, oo3 oo3Var) {
        this(str, i, i2, (i4 & 2) != 0 ? i2 : i3);
    }
}
