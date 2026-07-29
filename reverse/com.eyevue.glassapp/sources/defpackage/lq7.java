package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class lq7<T> extends AtomicReference<p84> implements vgb<T>, p84 {
    private static final long serialVersionUID = -5417183359794346637L;
    public final nq7<T> a;
    public final int b;
    public fxe<T> c;
    public volatile boolean d;
    public int e;

    public lq7(nq7<T> nq7Var, int i) {
        this.a = nq7Var;
        this.b = i;
    }

    @Override // defpackage.p84
    public void dispose() {
        d94.dispose(this);
    }

    public int fusionMode() {
        return this.e;
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return d94.isDisposed(get());
    }

    public boolean isDone() {
        return this.d;
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
    public void onComplete() {
        this.a.innerComplete(this);
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        this.a.innerError(this, th);
    }

    @Override // defpackage.vgb
    public void onNext(T t) {
        if (this.e == 0) {
            this.a.innerNext(this, t);
        } else {
            this.a.drain();
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        if (d94.setOnce(this, p84Var)) {
            if (p84Var instanceof k4d) {
                k4d k4dVar = (k4d) p84Var;
                int iRequestFusion = k4dVar.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.e = iRequestFusion;
                    this.c = k4dVar;
                    this.d = true;
                    this.a.innerComplete(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.e = iRequestFusion;
                    this.c = k4dVar;
                    return;
                }
            }
            this.c = o4d.createQueue(-this.b);
        }
    }

    public fxe<T> queue() {
        return this.c;
    }

    public void setDone() {
        this.d = true;
    }
}
