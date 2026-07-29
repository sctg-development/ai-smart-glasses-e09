package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public abstract class lc6 {
    public static final int c = 0;
    public final boolean a;

    @dza
    public static final a b = new a(null);

    @dza
    public static final euf d = new tp3();

    @dza
    public static final rq6 e = new rq6("sans-serif", "FontFamily.SansSerif");

    @dza
    public static final rq6 f = new rq6(ij1.n, "FontFamily.Serif");

    @dza
    public static final rq6 m = new rq6("monospace", "FontFamily.Monospace");

    @dza
    public static final rq6 C = new rq6("cursive", "FontFamily.Cursive");

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final rq6 getCursive() {
            return lc6.C;
        }

        @dza
        public final euf getDefault() {
            return lc6.d;
        }

        @dza
        public final rq6 getMonospace() {
            return lc6.m;
        }

        @dza
        public final rq6 getSansSerif() {
            return lc6.e;
        }

        @dza
        public final rq6 getSerif() {
            return lc6.f;
        }

        private a() {
        }
    }

    public interface b {
        /* JADX INFO: renamed from: resolve-DPcqOEQ$default, reason: not valid java name */
        static /* synthetic */ bff m3054resolveDPcqOEQ$default(b bVar, lc6 lc6Var, rd6 rd6Var, int i, int i2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolve-DPcqOEQ");
            }
            if ((i3 & 1) != 0) {
                lc6Var = null;
            }
            if ((i3 & 2) != 0) {
                rd6Var = rd6.b.getNormal();
            }
            if ((i3 & 4) != 0) {
                i = nd6.b.m3397getNormal_LCdwA();
            }
            if ((i3 & 8) != 0) {
                i2 = od6.b.m3579getAllGVVA2EU();
            }
            return bVar.mo3055resolveDPcqOEQ(lc6Var, rd6Var, i, i2);
        }

        @k1b
        Object preload(@dza lc6 lc6Var, @dza uy2<? super u1h> uy2Var);

        @dza
        /* JADX INFO: renamed from: resolve-DPcqOEQ, reason: not valid java name */
        bff<Object> mo3055resolveDPcqOEQ(@k1b lc6 lc6Var, @dza rd6 rd6Var, int i, int i2);
    }

    public /* synthetic */ lc6(boolean z, oo3 oo3Var) {
        this(z);
    }

    public static /* synthetic */ void getCanLoadSynchronously$annotations() {
    }

    @qz3(level = uz3.ERROR, message = "Unused property that has no meaning. Do not use.")
    public final boolean getCanLoadSynchronously() {
        return this.a;
    }

    private lc6(boolean z) {
        this.a = z;
    }
}
