package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ka0 extends AtomicLong implements vof, p84 {
    private static final long serialVersionUID = 7028635084060361255L;
    public final AtomicReference<vof> a;
    public final AtomicReference<p84> b;

    public ka0() {
        this.b = new AtomicReference<>();
        this.a = new AtomicReference<>();
    }

    @Override // defpackage.vof
    public void cancel() {
        dispose();
    }

    @Override // defpackage.p84
    public void dispose() {
        cpf.cancel(this.a);
        d94.dispose(this.b);
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return this.a.get() == cpf.CANCELLED;
    }

    public boolean replaceResource(p84 p84Var) {
        return d94.replace(this.b, p84Var);
    }

    @Override // defpackage.vof
    public void request(long j) {
        cpf.deferredRequest(this.a, this, j);
    }

    public boolean setResource(p84 p84Var) {
        return d94.set(this.b, p84Var);
    }

    public void setSubscription(vof vofVar) {
        cpf.deferredSetOnce(this.a, this, vofVar);
    }

    public ka0(p84 p84Var) {
        this();
        this.b.lazySet(p84Var);
    }
}
