package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class q16<T> extends vw5<T> implements sqf<T> {
    public final k8 b;

    public q16(k8 action) {
        this.b = action;
    }

    @Override // defpackage.sqf
    public T get() throws Throwable {
        this.b.run();
        return null;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> subscriber) {
        uo1 uo1Var = new uo1();
        subscriber.onSubscribe(uo1Var);
        if (uo1Var.isDisposed()) {
            return;
        }
        try {
            this.b.run();
            if (uo1Var.isDisposed()) {
                return;
            }
            subscriber.onComplete();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            if (uo1Var.isDisposed()) {
                dxd.onError(th);
            } else {
                subscriber.onError(th);
            }
        }
    }
}
