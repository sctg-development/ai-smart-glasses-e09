package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
public final class xo1 extends xi2 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(xo1.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public xo1(@dza uy2<?> uy2Var, @k1b Throwable th, boolean z) {
        if (th == null) {
            th = new CancellationException("Continuation " + uy2Var + " was cancelled normally");
        }
        super(th, z);
        this._resumed$volatile = 0;
    }

    private final /* synthetic */ int get_resumed$volatile() {
        return this._resumed$volatile;
    }

    private final /* synthetic */ void set_resumed$volatile(int i) {
        this._resumed$volatile = i;
    }

    public final boolean makeResumed() {
        return c.compareAndSet(this, 0, 1);
    }
}
