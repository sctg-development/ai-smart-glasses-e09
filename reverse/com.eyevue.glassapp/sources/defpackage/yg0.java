package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class yg0 extends ldd<AutoCloseable> {
    private static final long serialVersionUID = -6646144244598696847L;

    public yg0(AutoCloseable value) {
        super(value);
    }

    @Override // defpackage.ldd
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(@iya AutoCloseable value) {
        try {
            value.close();
        } catch (Throwable th) {
            throw bz4.wrapOrThrow(th);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "AutoCloseableDisposable(disposed=" + isDisposed() + ", " + get() + wja.d;
    }
}
