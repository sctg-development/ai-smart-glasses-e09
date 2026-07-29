package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@cf7
@o1d
public final class l13 extends x0 implements h8g<String> {

    @dza
    public static final a c = new a(null);
    public final long b;

    public static final class a implements y03.c<l13> {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public l13(long j) {
        super(c);
        this.b = j;
    }

    public static /* synthetic */ l13 copy$default(l13 l13Var, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = l13Var.b;
        }
        return l13Var.copy(j);
    }

    public final long component1() {
        return this.b;
    }

    @dza
    public final l13 copy(long j) {
        return new l13(j);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l13) && this.b == ((l13) obj).b;
    }

    public final long getId() {
        return this.b;
    }

    public int hashCode() {
        return Long.hashCode(this.b);
    }

    @dza
    public String toString() {
        return "CoroutineId(" + this.b + ')';
    }

    @Override // defpackage.h8g
    public void restoreThreadContext(@dza y03 y03Var, @dza String str) {
        Thread.currentThread().setName(str);
    }

    @Override // defpackage.h8g
    @dza
    public String updateThreadContext(@dza y03 y03Var) {
        String name;
        o13 o13Var = (o13) y03Var.get(o13.c);
        if (o13Var == null || (name = o13Var.getName()) == null) {
            name = "coroutine";
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name2 = threadCurrentThread.getName();
        int iLastIndexOf$default = zlf.lastIndexOf$default((CharSequence) name2, d13.a, 0, false, 6, (Object) null);
        if (iLastIndexOf$default < 0) {
            iLastIndexOf$default = name2.length();
        }
        StringBuilder sb = new StringBuilder(name.length() + iLastIndexOf$default + 10);
        String strSubstring = name2.substring(0, iLastIndexOf$default);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append(d13.a);
        sb.append(name);
        sb.append('#');
        sb.append(this.b);
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "toString(...)");
        threadCurrentThread.setName(string);
        return name2;
    }
}
