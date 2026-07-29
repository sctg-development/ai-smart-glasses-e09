package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class d36<T> extends ww5<T> implements t3e<T> {
    public final T b;

    public d36(T t) {
        this.b = t;
    }

    @Override // defpackage.t3e, java.util.concurrent.Callable
    public T call() {
        return this.b;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        oofVar.onSubscribe(new v3e(oofVar, this.b));
    }
}
