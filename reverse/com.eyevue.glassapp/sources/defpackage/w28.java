package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class w28<T> extends yp0<T> {
    public final oi9<T> a;

    public w28(oi9<T> oi9Var) {
        this.a = oi9Var;
    }

    @kd5
    public static <T> oi9<T> not(oi9<T> oi9Var) {
        return new w28(oi9Var);
    }

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        i04Var.appendText("not ").appendDescriptionOf(this.a);
    }

    @Override // defpackage.oi9
    public boolean matches(Object obj) {
        return !this.a.matches(obj);
    }

    @kd5
    public static <T> oi9<T> not(T t) {
        return not(u28.equalTo(t));
    }
}
