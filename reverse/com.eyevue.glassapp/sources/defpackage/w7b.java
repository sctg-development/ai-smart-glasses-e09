package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class w7b<T> extends c4b<T> {
    public final sqf<? extends Throwable> a;

    public w7b(sqf<? extends Throwable> errorSupplier) {
        this.a = errorSupplier;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        try {
            th = (Throwable) bz4.nullCheck(this.a.get(), "Supplier returned a null Throwable.");
        } catch (Throwable th) {
            th = th;
            fz4.throwIfFatal(th);
        }
        ur4.error(th, observer);
    }
}
