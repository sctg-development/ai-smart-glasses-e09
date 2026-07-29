package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
public final class i9g extends a78 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater m = AtomicIntegerFieldUpdater.newUpdater(i9g.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();

    @k1b
    public b94 f;

    private final /* synthetic */ int get_state$volatile() {
        return this._state$volatile;
    }

    private final Void invalidState(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    private final /* synthetic */ void loop$atomicfu(Object obj, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, gm6<? super Integer, u1h> gm6Var) {
        while (true) {
            gm6Var.invoke(Integer.valueOf(atomicIntegerFieldUpdater.get(obj)));
        }
    }

    private final /* synthetic */ void set_state$volatile(int i) {
        this._state$volatile = i;
    }

    public final void clearInterrupt() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = m;
        while (true) {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i != 2) {
                    if (i == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        invalidState(i);
                        throw new bg8();
                    }
                }
            } else if (m.compareAndSet(this, i, 1)) {
                b94 b94Var = this.f;
                if (b94Var != null) {
                    b94Var.dispose();
                    return;
                }
                return;
            }
        }
    }

    @Override // defpackage.a78
    public boolean getOnCancelling() {
        return true;
    }

    @Override // defpackage.a78
    public void invoke(@k1b Throwable th) {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = m;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 1 || i == 2 || i == 3) {
                    return;
                }
                invalidState(i);
                throw new bg8();
            }
        } while (!m.compareAndSet(this, i, 2));
        this.e.interrupt();
        m.set(this, 3);
    }

    public final void setup(@dza s68 s68Var) {
        int i;
        this.f = z68.invokeOnCompletion$default(s68Var, false, this, 1, null);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = m;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 2 || i == 3) {
                    return;
                }
                invalidState(i);
                throw new bg8();
            }
        } while (!m.compareAndSet(this, i, 0));
    }
}
