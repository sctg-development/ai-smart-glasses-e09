package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class x8b<T> extends Observable<T> {
    public final Future<? extends T> a;
    public final long b;
    public final TimeUnit c;

    public x8b(Future<? extends T> future, long j, TimeUnit timeUnit) {
        this.a = future;
        this.b = j;
        this.c = timeUnit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        fw3 fw3Var = new fw3(vgbVar);
        vgbVar.onSubscribe(fw3Var);
        if (fw3Var.isDisposed()) {
            return;
        }
        try {
            TimeUnit timeUnit = this.c;
            fw3Var.complete(d3b.requireNonNull(timeUnit != null ? this.a.get(this.b, timeUnit) : this.a.get(), "Future returned null"));
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            if (fw3Var.isDisposed()) {
                return;
            }
            vgbVar.onError(th);
        }
    }
}
