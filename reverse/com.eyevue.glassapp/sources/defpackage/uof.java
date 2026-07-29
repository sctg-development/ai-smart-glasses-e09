package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class uof<T> extends AtomicReference<p84> implements v76<T>, p84, vof {
    private static final long serialVersionUID = -8612022020200669122L;
    public final oof<? super T> a;
    public final AtomicReference<vof> b = new AtomicReference<>();

    public uof(oof<? super T> oofVar) {
        this.a = oofVar;
    }

    @Override // defpackage.vof
    public void cancel() {
        dispose();
    }

    @Override // defpackage.p84
    public void dispose() {
        cpf.cancel(this.b);
        d94.dispose(this);
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return this.b.get() == cpf.CANCELLED;
    }

    @Override // defpackage.oof
    public void onComplete() {
        d94.dispose(this);
        this.a.onComplete();
    }

    @Override // defpackage.oof
    public void onError(Throwable th) {
        d94.dispose(this);
        this.a.onError(th);
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        this.a.onNext(t);
    }

    @Override // defpackage.v76, defpackage.oof
    public void onSubscribe(vof vofVar) {
        if (cpf.setOnce(this.b, vofVar)) {
            this.a.onSubscribe(this);
        }
    }

    @Override // defpackage.vof
    public void request(long j) {
        if (cpf.validate(j)) {
            this.b.get().request(j);
        }
    }

    public void setResource(p84 p84Var) {
        d94.set(this, p84Var);
    }
}
