package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class fvg<T> extends yp0<T> {
    public static final ydd b = new ydd("matchesSafely", 1, 0);
    public final Class<?> a;

    public fvg() {
        this(b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yp0, defpackage.oi9
    public final void describeMismatch(Object obj, i04 i04Var) {
        if (obj == 0) {
            super.describeMismatch(obj, i04Var);
        } else if (this.a.isInstance(obj)) {
            describeMismatchSafely(obj, i04Var);
        } else {
            i04Var.appendText("was a ").appendText(obj.getClass().getName()).appendText(" (").appendValue(obj).appendText(wja.d);
        }
    }

    public void describeMismatchSafely(T t, i04 i04Var) {
        super.describeMismatch(t, i04Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oi9
    public final boolean matches(Object obj) {
        return obj != 0 && this.a.isInstance(obj) && matchesSafely(obj);
    }

    public abstract boolean matchesSafely(T t);

    public fvg(Class<?> cls) {
        this.a = cls;
    }

    public fvg(ydd yddVar) {
        this.a = yddVar.findExpectedType(getClass());
    }
}
