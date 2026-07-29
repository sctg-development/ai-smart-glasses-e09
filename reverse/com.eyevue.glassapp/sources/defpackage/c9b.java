package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class c9b<T> extends c4b<T> implements sqf<T> {
    public final Runnable a;

    public c9b(Runnable run) {
        this.a = run;
    }

    @Override // defpackage.sqf
    public T get() throws Throwable {
        this.a.run();
        return null;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        uo1 uo1Var = new uo1();
        observer.onSubscribe(uo1Var);
        if (uo1Var.isDisposed()) {
            return;
        }
        try {
            this.a.run();
            if (uo1Var.isDisposed()) {
                return;
            }
            observer.onComplete();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            if (uo1Var.isDisposed()) {
                dxd.onError(th);
            } else {
                observer.onError(th);
            }
        }
    }
}
