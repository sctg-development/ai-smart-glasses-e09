package defpackage;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class x16<T> extends vw5<T> {
    public final Future<? extends T> b;
    public final long c;
    public final TimeUnit d;

    public x16(Future<? extends T> future, long timeout, TimeUnit unit) {
        this.b = future;
        this.c = timeout;
        this.d = unit;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        kw3 kw3Var = new kw3(s);
        s.onSubscribe(kw3Var);
        try {
            TimeUnit timeUnit = this.d;
            T t = timeUnit != null ? this.b.get(this.c, timeUnit) : this.b.get();
            if (t == null) {
                s.onError(bz4.createNullPointerException("The future returned a null value."));
            } else {
                kw3Var.complete(t);
            }
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            if (kw3Var.isCancelled()) {
                return;
            }
            s.onError(th);
        }
    }
}
