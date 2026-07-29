package defpackage;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class p61<T> extends AtomicReference<p84> implements vgb<T>, p84 {
    public static final Object b = new Object();
    private static final long serialVersionUID = -4875965440900746268L;
    public final Queue<Object> a;

    public p61(Queue<Object> queue) {
        this.a = queue;
    }

    @Override // defpackage.p84
    public void dispose() {
        if (d94.dispose(this)) {
            this.a.offer(b);
        }
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return get() == d94.DISPOSED;
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
    public void onComplete() {
        this.a.offer(j0b.complete());
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        this.a.offer(j0b.error(th));
    }

    @Override // defpackage.vgb
    public void onNext(T t) {
        this.a.offer(j0b.next(t));
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        d94.setOnce(this, p84Var);
    }
}
