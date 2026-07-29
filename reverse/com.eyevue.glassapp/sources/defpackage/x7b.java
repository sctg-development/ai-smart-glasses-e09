package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class x7b<T> extends Observable<T> {
    public final Callable<? extends Throwable> a;

    public x7b(Callable<? extends Throwable> callable) {
        this.a = callable;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        try {
            th = (Throwable) d3b.requireNonNull(this.a.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th) {
            th = th;
            ez4.throwIfFatal(th);
        }
        vr4.error(th, vgbVar);
    }
}
