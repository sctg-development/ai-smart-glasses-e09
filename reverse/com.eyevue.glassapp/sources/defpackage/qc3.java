package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class qc3<T> extends yp0<T> {
    public final String a;

    public qc3(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Description should be non null!");
        }
        this.a = str;
    }

    @Override // defpackage.hee
    public final void describeTo(i04 i04Var) {
        i04Var.appendText(this.a);
    }
}
