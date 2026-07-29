package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class y28<T> extends yp0<T> {
    public final T a;

    public y28(T t) {
        this.a = t;
    }

    @kd5
    public static <T> oi9<T> sameInstance(T t) {
        return new y28(t);
    }

    @kd5
    public static <T> oi9<T> theInstance(T t) {
        return new y28(t);
    }

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        i04Var.appendText("sameInstance(").appendValue(this.a).appendText(wja.d);
    }

    @Override // defpackage.oi9
    public boolean matches(Object obj) {
        return obj == this.a;
    }
}
