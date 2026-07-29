package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class qze<T> extends oxe<T> {
    public final sqf<? extends Throwable> a;

    public qze(sqf<? extends Throwable> errorSupplier) {
        this.a = errorSupplier;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        try {
            th = (Throwable) bz4.nullCheck(this.a.get(), "Supplier returned a null Throwable.");
        } catch (Throwable th) {
            th = th;
            fz4.throwIfFatal(th);
        }
        ur4.error(th, observer);
    }
}
