package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class s8b<T> extends c4b<T> implements sqf<T> {
    public final Callable<? extends T> a;

    public s8b(Callable<? extends T> callable) {
        this.a = callable;
    }

    @Override // defpackage.sqf
    public T get() throws Throwable {
        return (T) bz4.nullCheck(this.a.call(), "The Callable returned a null value.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        ew3 ew3Var = new ew3(observer);
        observer.onSubscribe(ew3Var);
        if (ew3Var.isDisposed()) {
            return;
        }
        try {
            ew3Var.complete(bz4.nullCheck(this.a.call(), "Callable returned a null value."));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            if (ew3Var.isDisposed()) {
                dxd.onError(th);
            } else {
                observer.onError(th);
            }
        }
    }
}
