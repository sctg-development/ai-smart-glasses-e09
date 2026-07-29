package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class pdf {
    public static final int c = 0;
    public final int a;

    @dza
    public static final a b = new a(null);

    @dza
    public static final pdf d = new pdf(0);

    @dza
    public static final pdf e = new pdf(1);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final pdf getFullLine() {
            return pdf.d;
        }

        @dza
        public final pdf getSingleLane() {
            return pdf.e;
        }

        private a() {
        }
    }

    private pdf(int i) {
        this.a = i;
    }

    public final int getValue$foundation_release() {
        return this.a;
    }
}
