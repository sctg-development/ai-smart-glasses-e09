package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class tu9<T> extends fr9<T> implements sqf<T> {
    public final Runnable a;

    public tu9(Runnable runnable) {
        this.a = runnable;
    }

    @Override // defpackage.sqf
    public T get() {
        this.a.run();
        return null;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        o84 o84VarEmpty = o84.empty();
        observer.onSubscribe(o84VarEmpty);
        if (o84VarEmpty.isDisposed()) {
            return;
        }
        try {
            this.a.run();
            if (o84VarEmpty.isDisposed()) {
                return;
            }
            observer.onComplete();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            if (o84VarEmpty.isDisposed()) {
                dxd.onError(th);
            } else {
                observer.onError(th);
            }
        }
    }
}
