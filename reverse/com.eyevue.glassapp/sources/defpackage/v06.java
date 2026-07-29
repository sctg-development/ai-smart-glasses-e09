package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class v06<T> extends vw5<T> {
    public final sqf<? extends Throwable> b;

    public v06(sqf<? extends Throwable> errorSupplier) {
        this.b = errorSupplier;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        try {
            th = (Throwable) bz4.nullCheck(this.b.get(), "Callable returned a null Throwable.");
        } catch (Throwable th) {
            th = th;
            fz4.throwIfFatal(th);
        }
        os4.error(th, s);
    }
}
