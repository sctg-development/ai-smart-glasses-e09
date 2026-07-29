package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public final class cab<T> extends Observable<T> implements t3e<T> {
    public final T a;

    public cab(T t) {
        this.a = t;
    }

    @Override // defpackage.t3e, java.util.concurrent.Callable
    public T call() {
        return this.a;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        bdb.a aVar = new bdb.a(vgbVar, this.a);
        vgbVar.onSubscribe(aVar);
        aVar.run();
    }
}
