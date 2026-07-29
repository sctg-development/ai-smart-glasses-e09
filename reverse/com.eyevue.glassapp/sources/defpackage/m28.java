package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class m28<T> extends yp0<T> {
    public final String a;

    public m28() {
        this("ANYTHING");
    }

    @kd5
    public static oi9<Object> anything() {
        return new m28();
    }

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        i04Var.appendText(this.a);
    }

    @Override // defpackage.oi9
    public boolean matches(Object obj) {
        return true;
    }

    public m28(String str) {
        this.a = str;
    }

    @kd5
    public static oi9<Object> anything(String str) {
        return new m28(str);
    }
}
