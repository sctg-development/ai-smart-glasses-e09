package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@cz7
@fpd({fpd.a.LIBRARY_GROUP})
public final class l1c {

    @dza
    public static final a e = new a(null);
    public static final int f = 8;
    public static final int g = 255;
    public static final int h = 64;
    public static final int i = -1;

    @dza
    public String a;

    @k1b
    public aq6 b;
    public int c = -1;
    public int d = -1;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public l1c(@dza String str) {
        this.a = str;
    }

    public final char get(int i2) {
        aq6 aq6Var = this.b;
        if (aq6Var != null && i2 >= this.c) {
            int length = aq6Var.length();
            int i3 = this.c;
            return i2 < length + i3 ? aq6Var.get(i2 - i3) : this.a.charAt(i2 - ((length - this.d) + i3));
        }
        return this.a.charAt(i2);
    }

    public final int getLength() {
        aq6 aq6Var = this.b;
        return aq6Var == null ? this.a.length() : (this.a.length() - (this.d - this.c)) + aq6Var.length();
    }

    @dza
    public final String getText() {
        return this.a;
    }

    public final void replace(int i2, int i3, @dza String str) {
        if (i2 > i3) {
            throw new IllegalArgumentException(("start index must be less than or equal to end index: " + i2 + " > " + i3).toString());
        }
        if (i2 < 0) {
            throw new IllegalArgumentException(("start must be non-negative, but was " + i2).toString());
        }
        aq6 aq6Var = this.b;
        if (aq6Var != null) {
            int i4 = this.c;
            int i5 = i2 - i4;
            int i6 = i3 - i4;
            if (i5 >= 0 && i6 <= aq6Var.length()) {
                aq6Var.replace(i5, i6, str);
                return;
            }
            this.a = toString();
            this.b = null;
            this.c = -1;
            this.d = -1;
            replace(i2, i3, str);
            return;
        }
        int iMax = Math.max(255, str.length() + 128);
        char[] cArr = new char[iMax];
        int iMin = Math.min(i2, 64);
        int iMin2 = Math.min(this.a.length() - i3, 64);
        int i7 = i2 - iMin;
        dq6.toCharArray(this.a, cArr, 0, i7, i2);
        int i8 = iMax - iMin2;
        int i9 = iMin2 + i3;
        dq6.toCharArray(this.a, cArr, i8, i3, i9);
        cq6.toCharArray(str, cArr, iMin);
        this.b = new aq6(cArr, iMin + str.length(), i8);
        this.c = i7;
        this.d = i9;
    }

    public final void setText(@dza String str) {
        this.a = str;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @dza
    public String toString() {
        aq6 aq6Var = this.b;
        if (aq6Var == null) {
            return this.a;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) this.a, 0, this.c);
        aq6Var.append(sb);
        String str = this.a;
        sb.append((CharSequence) str, this.d, str.length());
        return sb.toString();
    }
}
