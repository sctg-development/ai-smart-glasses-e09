package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class o13 extends x0 {

    @dza
    public static final a c = new a(null);

    @dza
    public final String b;

    public static final class a implements y03.c<o13> {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public o13(@dza String str) {
        super(c);
        this.b = str;
    }

    public static /* synthetic */ o13 copy$default(o13 o13Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = o13Var.b;
        }
        return o13Var.copy(str);
    }

    @dza
    public final String component1() {
        return this.b;
    }

    @dza
    public final o13 copy(@dza String str) {
        return new o13(str);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o13) && t08.areEqual(this.b, ((o13) obj).b);
    }

    @dza
    public final String getName() {
        return this.b;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    @dza
    public String toString() {
        return "CoroutineName(" + this.b + ')';
    }
}
