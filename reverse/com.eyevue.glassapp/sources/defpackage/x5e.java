package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class x5e extends b1 implements Callable<Void> {
    private static final long serialVersionUID = 1811839108042568751L;

    public x5e(Runnable runnable) {
        super(runnable);
    }

    @Override // defpackage.b1, defpackage.m6e
    public /* bridge */ /* synthetic */ Runnable getWrappedRunnable() {
        return super.getWrappedRunnable();
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        this.b = Thread.currentThread();
        try {
            this.a.run();
            return null;
        } finally {
            lazySet(b1.c);
            this.b = null;
        }
    }
}
