package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class w0f<T> extends oxe<T> {
    public final T a;

    public w0f(T value) {
        this.a = value;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> l1fVar) {
        l1fVar.onSubscribe(o84.disposed());
        l1fVar.onSuccess(this.a);
    }
}
