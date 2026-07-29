package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class it9<T> extends gr9<T> {
    public final Throwable a;

    public it9(Throwable th) {
        this.a = th;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        zv9Var.onSubscribe(s94.disposed());
        zv9Var.onError(this.a);
    }
}
