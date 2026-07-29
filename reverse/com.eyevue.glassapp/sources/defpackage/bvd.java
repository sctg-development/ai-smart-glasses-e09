package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class bvd extends ldd<Runnable> {
    private static final long serialVersionUID = -8219729196779211169L;

    public bvd(Runnable value) {
        super(value);
    }

    @Override // defpackage.ldd
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(@iya Runnable value) {
        value.run();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "RunnableDisposable(disposed=" + isDisposed() + ", " + get() + wja.d;
    }
}
