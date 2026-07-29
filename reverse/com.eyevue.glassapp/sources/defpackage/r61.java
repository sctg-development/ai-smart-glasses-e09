package defpackage;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class r61<T> extends AtomicReference<vof> implements v76<T>, vof {
    public static final Object b = new Object();
    private static final long serialVersionUID = -4875965440900746268L;
    public final Queue<Object> a;

    public r61(Queue<Object> queue) {
        this.a = queue;
    }

    @Override // defpackage.vof
    public void cancel() {
        if (cpf.cancel(this)) {
            this.a.offer(b);
        }
    }

    public boolean isCancelled() {
        return get() == cpf.CANCELLED;
    }

    @Override // defpackage.oof
    public void onComplete() {
        this.a.offer(j0b.complete());
    }

    @Override // defpackage.oof
    public void onError(Throwable th) {
        this.a.offer(j0b.error(th));
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        this.a.offer(j0b.next(t));
    }

    @Override // defpackage.v76, defpackage.oof
    public void onSubscribe(vof vofVar) {
        if (cpf.setOnce(this, vofVar)) {
            this.a.offer(j0b.subscription(this));
        }
    }

    @Override // defpackage.vof
    public void request(long j) {
        get().request(j);
    }
}
