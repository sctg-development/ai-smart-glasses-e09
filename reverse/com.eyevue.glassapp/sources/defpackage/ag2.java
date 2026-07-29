package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ag2 extends he2 {
    public final k8 a;

    public ag2(k8 run) {
        this.a = run;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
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
