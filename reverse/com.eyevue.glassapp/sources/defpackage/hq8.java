package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class hq8 extends sdf {

    @dza
    public final uy2<u1h> d;

    public hq8(@dza y03 y03Var, @dza wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        super(y03Var, false);
        this.d = v08.createCoroutineUnintercepted(wm6Var, this, this);
    }

    @Override // defpackage.b78
    public void m() throws Throwable {
        to1.startCoroutineCancellable(this.d, this);
    }
}
