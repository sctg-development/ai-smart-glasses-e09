package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class w5e extends a1 implements Callable<Void> {
    private static final long serialVersionUID = 1811839108042568751L;

    public w5e(Runnable runnable, boolean interruptOnCancel) {
        super(runnable, interruptOnCancel);
    }

    @Override // defpackage.a1, defpackage.n6e
    public /* bridge */ /* synthetic */ Runnable getWrappedRunnable() {
        return super.getWrappedRunnable();
    }

    @Override // defpackage.a1, java.util.concurrent.atomic.AtomicReference
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // java.util.concurrent.Callable
    public Void call() {
        this.c = Thread.currentThread();
        try {
            try {
                this.a.run();
                return null;
            } finally {
                lazySet(a1.d);
                this.c = null;
            }
        } catch (Throwable th) {
            dxd.onError(th);
            throw th;
        }
    }
}
