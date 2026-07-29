package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class x28<T> extends yp0<T> {
    @kd5
    public static oi9<Object> notNullValue() {
        return w28.not((oi9) nullValue());
    }

    @kd5
    public static oi9<Object> nullValue() {
        return new x28();
    }

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        i04Var.appendText("null");
    }

    @Override // defpackage.oi9
    public boolean matches(Object obj) {
        return obj == null;
    }

    @kd5
    public static <T> oi9<T> notNullValue(Class<T> cls) {
        return w28.not(nullValue(cls));
    }

    @kd5
    public static <T> oi9<T> nullValue(Class<T> cls) {
        return new x28();
    }
}
