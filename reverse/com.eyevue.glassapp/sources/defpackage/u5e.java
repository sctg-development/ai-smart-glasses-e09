package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class u5e extends a1 implements Runnable {
    private static final long serialVersionUID = 1811839108042568751L;

    public u5e(Runnable runnable, boolean interruptOnCancel) {
        super(runnable, interruptOnCancel);
    }

    @Override // defpackage.a1, defpackage.n6e
    public /* bridge */ /* synthetic */ Runnable getWrappedRunnable() {
        return super.getWrappedRunnable();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c = Thread.currentThread();
        try {
            this.a.run();
            this.c = null;
        } catch (Throwable th) {
            dispose();
            this.c = null;
            dxd.onError(th);
            throw th;
        }
    }

    @Override // defpackage.a1, java.util.concurrent.atomic.AtomicReference
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
