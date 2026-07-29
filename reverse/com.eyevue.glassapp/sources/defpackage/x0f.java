package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class x0f<T> extends pxe<T> {
    public final T a;

    public x0f(T t) {
        this.a = t;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        m1fVar.onSubscribe(s94.disposed());
        m1fVar.onSuccess(this.a);
    }
}
