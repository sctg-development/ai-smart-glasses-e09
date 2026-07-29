package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a27 extends wd9 implements pw3 {
    public /* synthetic */ a27(oo3 oo3Var) {
        this();
    }

    @Override // defpackage.pw3
    @qz3(level = uz3.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @k1b
    public Object delay(long j, @dza uy2<? super u1h> uy2Var) {
        return pw3.a.delay(this, j, uy2Var);
    }

    @Override // defpackage.wd9
    @dza
    public abstract a27 getImmediate();

    @Override // defpackage.pw3
    @dza
    public b94 invokeOnTimeout(long j, @dza Runnable runnable, @dza y03 y03Var) {
        return pw3.a.invokeOnTimeout(this, j, runnable, y03Var);
    }

    private a27() {
    }
}
