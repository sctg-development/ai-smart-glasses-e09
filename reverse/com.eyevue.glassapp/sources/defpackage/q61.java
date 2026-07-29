package defpackage;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class q61<T> extends AtomicReference<vof> implements u76<T>, vof {
    public static final Object b = new Object();
    private static final long serialVersionUID = -4875965440900746268L;
    public final Queue<Object> a;

    public q61(Queue<Object> queue) {
        this.a = queue;
    }

    @Override // defpackage.vof
    public void cancel() {
        if (bpf.cancel(this)) {
            this.a.offer(b);
        }
    }

    public boolean isCancelled() {
        return get() == bpf.CANCELLED;
    }

    @Override // defpackage.oof
    public void onComplete() {
        this.a.offer(k0b.complete());
    }

    @Override // defpackage.oof
    public void onError(Throwable t) {
        this.a.offer(k0b.error(t));
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        this.a.offer(k0b.next(t));
    }

    @Override // defpackage.u76, defpackage.oof
    public void onSubscribe(vof s) {
        if (bpf.setOnce(this, s)) {
            this.a.offer(k0b.subscription(this));
        }
    }

    @Override // defpackage.vof
    public void request(long n) {
        get().request(n);
    }
}
