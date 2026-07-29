package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class s36<T, U> extends ww5<U> {
    public final p1d<T> b;
    public final fm6<? super T, ? extends U> c;

    public s36(p1d<T> p1dVar, fm6<? super T, ? extends U> fm6Var) {
        this.b = p1dVar;
        this.c = fm6Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super U> oofVar) {
        this.b.subscribe(new m36.b(oofVar, this.c));
    }
}
