package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class n6g {

    @dza
    public static final uzc<m6g> a = vn2.compositionLocalOf$default(null, a.a, 1, null);
    public static final long b;

    @dza
    public static final m6g c;

    public static final class a extends ah8 implements dm6<m6g> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final m6g invoke() {
            return n6g.c;
        }
    }

    static {
        long jColor = p92.Color(4282550004L);
        b = jColor;
        c = new m6g(jColor, e92.m1583copywmQWz5c$default(jColor, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null);
    }

    @edf
    private static /* synthetic */ void getDefaultTextSelectionColors$annotations() {
    }

    @dza
    public static final uzc<m6g> getLocalTextSelectionColors() {
        return a;
    }
}
