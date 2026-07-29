package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class t8 extends ldd<k8> {
    private static final long serialVersionUID = -8219729196779211169L;

    public t8(k8 value) {
        super(value);
    }

    @Override // defpackage.ldd
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(@iya k8 value) {
        try {
            value.run();
        } catch (Throwable th) {
            throw bz4.wrapOrThrow(th);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "ActionDisposable(disposed=" + isDisposed() + ", " + get() + wja.d;
    }
}
