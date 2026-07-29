package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public final class g9b<T> extends Observable<T> {
    public final eeb<T> a;

    public g9b(eeb<T> eebVar) {
        this.a = eebVar;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(vgbVar);
    }
}
