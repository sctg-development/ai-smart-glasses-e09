package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class dhb<T> extends AtomicReference<p84> implements vgb<T>, p84 {
    private static final long serialVersionUID = -8612022020200669122L;
    public final vgb<? super T> a;
    public final AtomicReference<p84> b = new AtomicReference<>();

    public dhb(vgb<? super T> vgbVar) {
        this.a = vgbVar;
    }

    @Override // defpackage.p84
    public void dispose() {
        d94.dispose(this.b);
        d94.dispose(this);
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return this.b.get() == d94.DISPOSED;
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
    public void onComplete() {
        dispose();
        this.a.onComplete();
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        dispose();
        this.a.onError(th);
    }

    @Override // defpackage.vgb
    public void onNext(T t) {
        this.a.onNext(t);
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        if (d94.setOnce(this.b, p84Var)) {
            this.a.onSubscribe(this);
        }
    }

    public void setResource(p84 p84Var) {
        d94.set(this, p84Var);
    }
}
