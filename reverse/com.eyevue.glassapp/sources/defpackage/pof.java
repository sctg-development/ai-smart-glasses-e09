package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class pof<T> implements nh2, vof {
    public final oof<? super T> a;
    public p84 b;

    public pof(oof<? super T> oofVar) {
        this.a = oofVar;
    }

    @Override // defpackage.vof
    public void cancel() {
        this.b.dispose();
    }

    @Override // defpackage.nh2
    public void onComplete() {
        this.a.onComplete();
    }

    @Override // defpackage.nh2
    public void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        if (d94.validate(this.b, p84Var)) {
            this.b = p84Var;
            this.a.onSubscribe(this);
        }
    }

    @Override // defpackage.vof
    public void request(long j) {
    }
}
