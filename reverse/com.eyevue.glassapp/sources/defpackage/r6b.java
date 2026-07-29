package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class r6b<T> extends Observable<T> {
    public final Callable<? extends eeb<? extends T>> a;

    public r6b(Callable<? extends eeb<? extends T>> callable) {
        this.a = callable;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        try {
            ((eeb) d3b.requireNonNull(this.a.call(), "null ObservableSource supplied")).subscribe(vgbVar);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, vgbVar);
        }
    }
}
