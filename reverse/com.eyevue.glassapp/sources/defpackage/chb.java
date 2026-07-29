package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class chb<T> extends AtomicReference<o84> implements wgb<T>, o84 {
    private static final long serialVersionUID = -8612022020200669122L;
    public final wgb<? super T> a;
    public final AtomicReference<o84> b = new AtomicReference<>();

    public chb(wgb<? super T> downstream) {
        this.a = downstream;
    }

    @Override // defpackage.o84
    public void dispose() {
        c94.dispose(this.b);
        c94.dispose(this);
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return this.b.get() == c94.DISPOSED;
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        dispose();
        this.a.onComplete();
    }

    @Override // defpackage.wgb
    public void onError(Throwable t) {
        dispose();
        this.a.onError(t);
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        this.a.onNext(t);
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(o84 d) {
        if (c94.setOnce(this.b, d)) {
            this.a.onSubscribe(this);
        }
    }

    public void setResource(o84 resource) {
        c94.set(this, resource);
    }
}
