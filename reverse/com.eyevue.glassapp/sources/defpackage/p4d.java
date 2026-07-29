package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class p4d<T, U, V> extends y4d implements wgb<T>, ubb<U, V> {
    public final wgb<? super V> u1;
    public final ywe<U> v1;
    public volatile boolean w1;
    public volatile boolean x1;
    public Throwable y1;

    public p4d(wgb<? super V> actual, ywe<U> queue) {
        this.u1 = actual;
        this.v1 = queue;
    }

    public final void a(U value, boolean delayError, o84 dispose) {
        wgb<? super V> wgbVar = this.u1;
        ywe<U> yweVar = this.v1;
        if (this.Y.get() == 0 && this.Y.compareAndSet(0, 1)) {
            accept(wgbVar, value);
            if (leave(-1) == 0) {
                return;
            }
        } else {
            yweVar.offer(value);
            if (!enter()) {
                return;
            }
        }
        n4d.drainLoop(yweVar, wgbVar, delayError, dispose, this);
    }

    public void accept(wgb<? super V> a, U v) {
    }

    public final void b(U value, boolean delayError, o84 disposable) {
        wgb<? super V> wgbVar = this.u1;
        ywe<U> yweVar = this.v1;
        if (this.Y.get() != 0 || !this.Y.compareAndSet(0, 1)) {
            yweVar.offer(value);
            if (!enter()) {
                return;
            }
        } else if (yweVar.isEmpty()) {
            accept(wgbVar, value);
            if (leave(-1) == 0) {
                return;
            }
        } else {
            yweVar.offer(value);
        }
        n4d.drainLoop(yweVar, wgbVar, delayError, disposable, this);
    }

    @Override // defpackage.ubb
    public final boolean cancelled() {
        return this.w1;
    }

    @Override // defpackage.ubb
    public final boolean done() {
        return this.x1;
    }

    @Override // defpackage.ubb
    public final boolean enter() {
        return this.Y.getAndIncrement() == 0;
    }

    @Override // defpackage.ubb
    public final Throwable error() {
        return this.y1;
    }

    @Override // defpackage.ubb
    public final int leave(int m) {
        return this.Y.addAndGet(m);
    }
}
