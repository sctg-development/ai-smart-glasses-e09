package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public enum v13 {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    public static final /* synthetic */ qv4 f = sv4.enumEntries(values());

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[v13.values().length];
            try {
                iArr[v13.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[v13.ATOMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[v13.UNDISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[v13.LAZY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    @dza
    public static qv4<v13> getEntries() {
        return f;
    }

    @sx7
    public static /* synthetic */ void isLazy$annotations() {
    }

    @sx7
    public final <R, T> void invoke(@dza wm6<? super R, ? super uy2<? super T>, ? extends Object> wm6Var, R r, @dza uy2<? super T> uy2Var) {
        int i = a.a[ordinal()];
        if (i == 1) {
            to1.startCoroutineCancellable(wm6Var, r, uy2Var);
            return;
        }
        if (i == 2) {
            zy2.startCoroutine(wm6Var, r, uy2Var);
        } else if (i == 3) {
            y0h.startCoroutineUndispatched(wm6Var, r, uy2Var);
        } else if (i != 4) {
            throw new ixa();
        }
    }

    public final boolean isLazy() {
        return this == LAZY;
    }
}
