package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ng2 extends he2 {
    public final sqf<?> a;

    public ng2(sqf<?> supplier) {
        this.a = supplier;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        o84 o84VarEmpty = o84.empty();
        observer.onSubscribe(o84VarEmpty);
        try {
            this.a.get();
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
