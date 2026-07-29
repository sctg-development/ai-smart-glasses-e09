package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class s4d<T, U, V> extends e5d implements v76<T>, m4d<U, V> {
    public final oof<? super V> K1;
    public final zwe<U> L1;
    public volatile boolean M1;
    public volatile boolean N1;
    public Throwable O1;

    public s4d(oof<? super V> oofVar, zwe<U> zweVar) {
        this.K1 = oofVar;
        this.L1 = zweVar;
    }

    public final void a(U u, boolean z, p84 p84Var) {
        oof<? super V> oofVar = this.K1;
        zwe<U> zweVar = this.L1;
        if (fastEnter()) {
            long j = this.u1.get();
            if (j == 0) {
                p84Var.dispose();
                oofVar.onError(new rfa("Could not emit buffer due to lack of requests"));
                return;
            } else {
                if (accept(oofVar, u) && j != Long.MAX_VALUE) {
                    produced(1L);
                }
                if (leave(-1) == 0) {
                    return;
                }
            }
        } else {
            zweVar.offer(u);
            if (!enter()) {
                return;
            }
        }
        o4d.drainMaxLoop(zweVar, oofVar, z, p84Var, this);
    }

    public boolean accept(oof<? super V> oofVar, U u) {
        return false;
    }

    public final void b(U u, boolean z, p84 p84Var) {
        oof<? super V> oofVar = this.K1;
        zwe<U> zweVar = this.L1;
        if (fastEnter()) {
            long j = this.u1.get();
            if (j == 0) {
                this.M1 = true;
                p84Var.dispose();
                oofVar.onError(new rfa("Could not emit buffer due to lack of requests"));
                return;
            } else if (zweVar.isEmpty()) {
                if (accept(oofVar, u) && j != Long.MAX_VALUE) {
                    produced(1L);
                }
                if (leave(-1) == 0) {
                    return;
                }
            } else {
                zweVar.offer(u);
            }
        } else {
            zweVar.offer(u);
            if (!enter()) {
                return;
            }
        }
        o4d.drainMaxLoop(zweVar, oofVar, z, p84Var, this);
    }

    @Override // defpackage.m4d
    public final boolean cancelled() {
        return this.M1;
    }

    @Override // defpackage.m4d
    public final boolean done() {
        return this.N1;
    }

    @Override // defpackage.m4d
    public final boolean enter() {
        return this.Y.getAndIncrement() == 0;
    }

    @Override // defpackage.m4d
    public final Throwable error() {
        return this.O1;
    }

    public final boolean fastEnter() {
        return this.Y.get() == 0 && this.Y.compareAndSet(0, 1);
    }

    @Override // defpackage.m4d
    public final int leave(int i) {
        return this.Y.addAndGet(i);
    }

    @Override // defpackage.m4d
    public final long produced(long j) {
        return this.u1.addAndGet(-j);
    }

    @Override // defpackage.m4d
    public final long requested() {
        return this.u1.get();
    }

    public final void requested(long j) {
        if (cpf.validate(j)) {
            xm0.add(this.u1, j);
        }
    }
}
