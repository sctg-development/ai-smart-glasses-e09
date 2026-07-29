package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class f26<T> extends vw5<T> implements sqf<T> {
    public final Runnable b;

    public f26(Runnable run) {
        this.b = run;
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
