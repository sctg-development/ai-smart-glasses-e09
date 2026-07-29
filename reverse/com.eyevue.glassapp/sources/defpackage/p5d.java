package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class p5d<T> implements wgb<T>, io1 {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final s7b<T> b;
    public final o5d c;

    public p5d(s7b<T> s7bVar, o5d o5dVar) {
        this.b = s7bVar;
        this.c = o5dVar;
        s7bVar.setCancellable(this);
    }

    @Override // defpackage.io1
    public synchronized void cancel() {
        this.a.set(true);
    }

    public synchronized boolean isWrappedEmitterUnsubscribed() {
        return this.a.get();
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        this.c.release();
        this.b.onComplete();
    }

    @Override // defpackage.wgb
    public void onError(Throwable th) {
        this.c.release();
        this.b.tryOnError(th);
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        this.b.onNext(t);
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(o84 o84Var) {
    }
}
