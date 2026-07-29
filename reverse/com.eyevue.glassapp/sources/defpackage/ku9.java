package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ku9<T> extends fr9<T> implements sqf<T> {
    public final k8 a;

    public ku9(k8 action) {
        this.a = action;
    }

    @Override // defpackage.sqf
    public T get() throws Throwable {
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
