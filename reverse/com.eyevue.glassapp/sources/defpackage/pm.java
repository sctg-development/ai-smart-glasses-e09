package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public abstract class pm {

    @dza
    public static final a b = new a(null);
    public static final int c = 0;
    public static final int d = Integer.MIN_VALUE;

    @dza
    public final wm6<Integer, Integer, Integer> a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ pm(wm6 wm6Var, oo3 oo3Var) {
        this(wm6Var);
    }

    @dza
    public final wm6<Integer, Integer, Integer> getMerger$ui_release() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private pm(wm6<? super Integer, ? super Integer, Integer> wm6Var) {
        this.a = wm6Var;
    }
}
