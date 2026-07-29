package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class pk8<E> extends gc1<E> {

    @dza
    public final uy2<u1h> e;

    public pk8(@dza y03 y03Var, @dza dc1<E> dc1Var, @dza wm6<? super yvc<? super E>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        super(y03Var, dc1Var, false);
        this.e = v08.createCoroutineUnintercepted(wm6Var, this, this);
    }

    @Override // defpackage.b78
    public void m() throws Throwable {
        to1.startCoroutineCancellable(this.e, this);
    }

    @Override // defpackage.gc1, defpackage.dc1
    @dza
    public bad<E> openSubscription() {
        bad<E> badVarOpenSubscription = q().openSubscription();
        start();
        return badVarOpenSubscription;
    }
}
