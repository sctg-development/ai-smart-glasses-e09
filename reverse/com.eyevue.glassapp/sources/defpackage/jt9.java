package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class jt9<T> extends fr9<T> {
    public final sqf<? extends Throwable> a;

    public jt9(sqf<? extends Throwable> errorSupplier) {
        this.a = errorSupplier;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        observer.onSubscribe(o84.disposed());
        try {
            th = (Throwable) bz4.nullCheck(this.a.get(), "Supplier returned a null Throwable.");
        } catch (Throwable th) {
            th = th;
            fz4.throwIfFatal(th);
        }
        observer.onError(th);
    }
}
