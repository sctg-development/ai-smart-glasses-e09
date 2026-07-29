package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class r4d<T, U, V> extends d5d implements u76<T>, l4d<U, V> {
    public final oof<? super V> K1;
    public final ywe<U> L1;
    public volatile boolean M1;
    public volatile boolean N1;
    public Throwable O1;

    public r4d(oof<? super V> actual, ywe<U> queue) {
        this.K1 = actual;
        this.L1 = queue;
    }

    public final void a(U value, boolean delayError, o84 dispose) {
        oof<? super V> oofVar = this.K1;
        ywe<U> yweVar = this.L1;
        if (fastEnter()) {
            long j = this.u1.get();
            if (j == 0) {
                dispose.dispose();
                oofVar.onError(new qfa("Could not emit buffer due to lack of requests"));
                return;
            } else {
                if (accept(oofVar, value) && j != Long.MAX_VALUE) {
                    produced(1L);
                }
                if (leave(-1) == 0) {
                    return;
                }
            }
        } else {
            yweVar.offer(value);
            if (!enter()) {
                return;
            }
        }
        n4d.drainMaxLoop(yweVar, oofVar, delayError, dispose, this);
    }

    @Override // defpackage.l4d
    public boolean accept(oof<? super V> a, U v) {
        return false;
    }

    public final void b(U value, boolean delayError, o84 dispose) {
        oof<? super V> oofVar = this.K1;
        ywe<U> yweVar = this.L1;
        if (fastEnter()) {
            long j = this.u1.get();
            if (j == 0) {
                this.M1 = true;
                dispose.dispose();
                oofVar.onError(new qfa("Could not emit buffer due to lack of requests"));
                return;
            } else if (yweVar.isEmpty()) {
                if (accept(oofVar, value) && j != Long.MAX_VALUE) {
                    produced(1L);
                }
                if (leave(-1) == 0) {
                    return;
                }
            } else {
                yweVar.offer(value);
            }
        } else {
            yweVar.offer(value);
            if (!enter()) {
                return;
            }
        }
        n4d.drainMaxLoop(yweVar, oofVar, delayError, dispose, this);
    }

    @Override // defpackage.l4d
    public final boolean cancelled() {
        return this.M1;
    }

    @Override // defpackage.l4d
    public final boolean done() {
        return this.N1;
    }

    @Override // defpackage.l4d
    public final boolean enter() {
        return this.Y.getAndIncrement() == 0;
    }

    @Override // defpackage.l4d
    public final Throwable error() {
        return this.O1;
    }

    public final boolean fastEnter() {
        return this.Y.get() == 0 && this.Y.compareAndSet(0, 1);
    }

    @Override // defpackage.l4d
    public final int leave(int m) {
        return this.Y.addAndGet(m);
    }

    @Override // defpackage.l4d
    public final long produced(long n) {
        return this.u1.addAndGet(-n);
    }

    @Override // defpackage.l4d
    public final long requested() {
        return this.u1.get();
    }

    public final void requested(long n) {
        if (bpf.validate(n)) {
            wm0.add(this.u1, n);
        }
    }
}
