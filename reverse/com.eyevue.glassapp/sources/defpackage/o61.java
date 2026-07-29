package defpackage;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class o61<T> extends AtomicReference<o84> implements wgb<T>, o84 {
    public static final Object b = new Object();
    private static final long serialVersionUID = -4875965440900746268L;
    public final Queue<Object> a;

    public o61(Queue<Object> queue) {
        this.a = queue;
    }

    @Override // defpackage.o84
    public void dispose() {
        if (c94.dispose(this)) {
            this.a.offer(b);
        }
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return get() == c94.DISPOSED;
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        this.a.offer(k0b.complete());
    }

    @Override // defpackage.wgb
    public void onError(Throwable t) {
        this.a.offer(k0b.error(t));
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        this.a.offer(k0b.next(t));
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(o84 d) {
        c94.setOnce(this, d);
    }
}
