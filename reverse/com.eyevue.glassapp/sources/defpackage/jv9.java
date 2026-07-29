package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class jv9<T> extends gr9<T> implements t3e<T> {
    public final T a;

    public jv9(T t) {
        this.a = t;
    }

    @Override // defpackage.t3e, java.util.concurrent.Callable
    public T call() {
        return this.a;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        zv9Var.onSubscribe(s94.disposed());
        zv9Var.onSuccess(this.a);
    }
}
