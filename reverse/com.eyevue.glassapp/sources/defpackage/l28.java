package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class l28<T> extends yp0<T> {
    public final oi9<T> a;

    public l28(oi9<T> oi9Var) {
        this.a = oi9Var;
    }

    @kd5
    public static <T> oi9<T> is(oi9<T> oi9Var) {
        return new l28(oi9Var);
    }

    @kd5
    public static <T> oi9<T> isA(Class<T> cls) {
        return is(v28.instanceOf(cls));
    }

    @Override // defpackage.yp0, defpackage.oi9
    public void describeMismatch(Object obj, i04 i04Var) {
        this.a.describeMismatch(obj, i04Var);
    }

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        i04Var.appendText("is ").appendDescriptionOf(this.a);
    }

    @Override // defpackage.oi9
    public boolean matches(Object obj) {
        return this.a.matches(obj);
    }

    @kd5
    public static <T> oi9<T> is(T t) {
        return is(u28.equalTo(t));
    }

    @kd5
    @Deprecated
    public static <T> oi9<T> is(Class<T> cls) {
        return is(v28.instanceOf(cls));
    }
}
