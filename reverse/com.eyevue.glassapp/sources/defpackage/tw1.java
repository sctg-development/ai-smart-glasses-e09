package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class tw1 extends a78 implements sw1 {

    @dza
    @cb8
    public final uw1 e;

    public tw1(@dza uw1 uw1Var) {
        this.e = uw1Var;
    }

    @Override // defpackage.sw1
    public boolean childCancelled(@dza Throwable th) {
        return getJob().childCancelled(th);
    }

    @Override // defpackage.a78
    public boolean getOnCancelling() {
        return true;
    }

    @Override // defpackage.sw1
    @dza
    public s68 getParent() {
        return getJob();
    }

    @Override // defpackage.a78
    public void invoke(@k1b Throwable th) {
        this.e.parentCancelled(getJob());
    }
}
