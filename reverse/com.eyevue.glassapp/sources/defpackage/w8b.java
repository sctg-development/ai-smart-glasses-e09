package defpackage;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class w8b<T> extends c4b<T> {
    public final Future<? extends T> a;
    public final long b;
    public final TimeUnit c;

    public w8b(Future<? extends T> future, long timeout, TimeUnit unit) {
        this.a = future;
        this.b = timeout;
        this.c = unit;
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
            TimeUnit timeUnit = this.c;
            ew3Var.complete(bz4.nullCheck(timeUnit != null ? this.a.get(this.b, timeUnit) : this.a.get(), "Future returned a null value."));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            if (ew3Var.isDisposed()) {
                return;
            }
            observer.onError(th);
        }
    }
}
