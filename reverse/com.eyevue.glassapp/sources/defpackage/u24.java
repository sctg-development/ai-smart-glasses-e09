package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class u24<T> extends yp0<T> {
    @Override // defpackage.yp0, defpackage.oi9
    public final void describeMismatch(Object obj, i04 i04Var) {
        matches(obj, i04Var);
    }

    @Override // defpackage.oi9
    public final boolean matches(Object obj) {
        return matches(obj, i04.a);
    }

    public abstract boolean matches(Object obj, i04 i04Var);
}
