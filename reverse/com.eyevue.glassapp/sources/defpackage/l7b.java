package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public final class l7b<T> extends x3<T, T> {
    public final su2<? super p84> b;
    public final j8 c;

    public l7b(Observable<T> observable, su2<? super p84> su2Var, j8 j8Var) {
        super(observable);
        this.b = su2Var;
        this.c = j8Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new f94(vgbVar, this.b, this.c));
    }
}
