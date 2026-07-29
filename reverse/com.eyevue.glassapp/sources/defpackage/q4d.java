package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class q4d<T, U, V> extends a5d implements vgb<T>, vbb<U, V> {
    public final vgb<? super V> u1;
    public final zwe<U> v1;
    public volatile boolean w1;
    public volatile boolean x1;
    public Throwable y1;

    public q4d(vgb<? super V> vgbVar, zwe<U> zweVar) {
        this.u1 = vgbVar;
        this.v1 = zweVar;
    }

    public final void a(U u, boolean z, p84 p84Var) {
        vgb<? super V> vgbVar = this.u1;
        zwe<U> zweVar = this.v1;
        if (this.Y.get() == 0 && this.Y.compareAndSet(0, 1)) {
            accept(vgbVar, u);
            if (leave(-1) == 0) {
                return;
            }
        } else {
            zweVar.offer(u);
            if (!enter()) {
                return;
            }
        }
        o4d.drainLoop(zweVar, vgbVar, z, p84Var, this);
    }

    public void accept(vgb<? super V> vgbVar, U u) {
    }

    public final void b(U u, boolean z, p84 p84Var) {
        vgb<? super V> vgbVar = this.u1;
        zwe<U> zweVar = this.v1;
        if (this.Y.get() != 0 || !this.Y.compareAndSet(0, 1)) {
            zweVar.offer(u);
            if (!enter()) {
                return;
            }
        } else if (zweVar.isEmpty()) {
            accept(vgbVar, u);
            if (leave(-1) == 0) {
                return;
            }
        } else {
            zweVar.offer(u);
        }
        o4d.drainLoop(zweVar, vgbVar, z, p84Var, this);
    }

    @Override // defpackage.vbb
    public final boolean cancelled() {
        return this.w1;
    }

    @Override // defpackage.vbb
    public final boolean done() {
        return this.x1;
    }

    @Override // defpackage.vbb
    public final boolean enter() {
        return this.Y.getAndIncrement() == 0;
    }

    @Override // defpackage.vbb
    public final Throwable error() {
        return this.y1;
    }

    public final boolean fastEnter() {
        return this.Y.get() == 0 && this.Y.compareAndSet(0, 1);
    }

    @Override // defpackage.vbb
    public final int leave(int i) {
        return this.Y.addAndGet(i);
    }
}
