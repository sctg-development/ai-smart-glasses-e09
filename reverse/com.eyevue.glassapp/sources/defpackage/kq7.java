package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class kq7<T> extends AtomicReference<o84> implements wgb<T>, o84 {
    private static final long serialVersionUID = -5417183359794346637L;
    public final mq7<T> a;
    public final int b;
    public exe<T> c;
    public volatile boolean d;
    public int e;

    public kq7(mq7<T> parent, int prefetch) {
        this.a = parent;
        this.b = prefetch;
    }

    @Override // defpackage.o84
    public void dispose() {
        c94.dispose(this);
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return c94.isDisposed(get());
    }

    public boolean isDone() {
        return this.d;
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        this.a.innerComplete(this);
    }

    @Override // defpackage.wgb
    public void onError(Throwable t) {
        this.a.innerError(this, t);
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        if (this.e == 0) {
            this.a.innerNext(this, t);
        } else {
            this.a.drain();
        }
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(o84 d) {
        if (c94.setOnce(this, d)) {
            if (d instanceof j4d) {
                j4d j4dVar = (j4d) d;
                int iRequestFusion = j4dVar.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.e = iRequestFusion;
                    this.c = j4dVar;
                    this.d = true;
                    this.a.innerComplete(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.e = iRequestFusion;
                    this.c = j4dVar;
                    return;
                }
            }
            this.c = n4d.createQueue(-this.b);
        }
    }

    public exe<T> queue() {
        return this.c;
    }

    public void setDone() {
        this.d = true;
    }
}
