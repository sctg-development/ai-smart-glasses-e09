package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
public final class a84<T> extends c8e<T> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(a84.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public a84(@dza y03 y03Var, @dza uy2<? super T> uy2Var) {
        super(y03Var, uy2Var);
    }

    private final /* synthetic */ int get_decision$volatile() {
        return this._decision$volatile;
    }

    private final /* synthetic */ void loop$atomicfu(Object obj, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, gm6<? super Integer, u1h> gm6Var) {
        while (true) {
            gm6Var.invoke(Integer.valueOf(atomicIntegerFieldUpdater.get(obj)));
        }
    }

    private final /* synthetic */ void set_decision$volatile(int i) {
        this._decision$volatile = i;
    }

    private final boolean tryResume() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = e;
        do {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!e.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean trySuspend() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = e;
        do {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!e.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // defpackage.c8e, defpackage.b78
    public void a(@k1b Object obj) {
        o(obj);
    }

    @k1b
    public final Object getResult$kotlinx_coroutines_core() {
        if (trySuspend()) {
            return w08.getCOROUTINE_SUSPENDED();
        }
        Object objUnboxState = c78.unboxState(getState$kotlinx_coroutines_core());
        if (objUnboxState instanceof xi2) {
            throw ((xi2) objUnboxState).a;
        }
        return objUnboxState;
    }

    @Override // defpackage.c8e, defpackage.w0
    public void o(@k1b Object obj) {
        if (tryResume()) {
            return;
        }
        z74.resumeCancellableWith(v08.intercepted(this.d), bj2.recoverResult(obj, this.d));
    }
}
