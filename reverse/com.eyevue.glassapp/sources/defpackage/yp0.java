package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class yp0<T> implements oi9<T> {
    @Override // defpackage.oi9
    @Deprecated
    public final void _dont_implement_Matcher___instead_extend_BaseMatcher_() {
    }

    @Override // defpackage.oi9
    public void describeMismatch(Object obj, i04 i04Var) {
        i04Var.appendText("was ").appendValue(obj);
    }

    public String toString() {
        return ckf.toString(this);
    }
}
