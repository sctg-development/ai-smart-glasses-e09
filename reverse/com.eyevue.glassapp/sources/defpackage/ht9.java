package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ht9<T> extends fr9<T> {
    public final Throwable a;

    public ht9(Throwable error) {
        this.a = error;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        observer.onSubscribe(o84.disposed());
        observer.onError(this.a);
    }
}
