package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class v5e extends b1 implements Runnable {
    private static final long serialVersionUID = 1811839108042568751L;

    public v5e(Runnable runnable) {
        super(runnable);
    }

    @Override // defpackage.b1, defpackage.m6e
    public /* bridge */ /* synthetic */ Runnable getWrappedRunnable() {
        return super.getWrappedRunnable();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b = Thread.currentThread();
        try {
            this.a.run();
            this.b = null;
        } catch (Throwable th) {
            this.b = null;
            lazySet(b1.c);
            exd.onError(th);
        }
    }
}
