package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class dvg<T> extends yp0<T> {
    public static final ydd b = new ydd("matchesSafely", 2, 0);
    public final Class<?> a;

    public dvg(Class<?> cls) {
        this.a = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yp0, defpackage.oi9
    public final void describeMismatch(Object obj, i04 i04Var) {
        if (obj == 0 || !this.a.isInstance(obj)) {
            super.describeMismatch(obj, i04Var);
        } else {
            matchesSafely(obj, i04Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oi9
    public final boolean matches(Object obj) {
        return obj != 0 && this.a.isInstance(obj) && matchesSafely(obj, new i04.a());
    }

    public abstract boolean matchesSafely(T t, i04 i04Var);

    public dvg(ydd yddVar) {
        this.a = yddVar.findExpectedType(getClass());
    }

    public dvg() {
        this(b);
    }
}
