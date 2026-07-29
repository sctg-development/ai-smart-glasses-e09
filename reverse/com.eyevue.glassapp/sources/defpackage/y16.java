package defpackage;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class y16<T> extends ww5<T> {
    public final Future<? extends T> b;
    public final long c;
    public final TimeUnit d;

    public y16(Future<? extends T> future, long j, TimeUnit timeUnit) {
        this.b = future;
        this.c = j;
        this.d = timeUnit;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        lw3 lw3Var = new lw3(oofVar);
        oofVar.onSubscribe(lw3Var);
        try {
            TimeUnit timeUnit = this.d;
            T t = timeUnit != null ? this.b.get(this.c, timeUnit) : this.b.get();
            if (t == null) {
                oofVar.onError(new NullPointerException("The future returned null"));
            } else {
                lw3Var.complete(t);
            }
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            if (lw3Var.isCancelled()) {
                return;
            }
            oofVar.onError(th);
        }
    }
}
