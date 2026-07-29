package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class cvd extends mdd<Runnable> {
    private static final long serialVersionUID = -8219729196779211169L;

    public cvd(Runnable runnable) {
        super(runnable);
    }

    @Override // defpackage.mdd
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(@hya Runnable runnable) {
        runnable.run();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "RunnableDisposable(disposed=" + isDisposed() + ", " + get() + wja.d;
    }
}
