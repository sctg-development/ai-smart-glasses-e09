package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class n1f<T> extends fr9<T> {
    public final oxe<T> a;
    public final tqc<? super Throwable> b;

    public n1f(oxe<T> source, tqc<? super Throwable> predicate) {
        this.a = source;
        this.b = predicate;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new bw9.a(observer, this.b));
    }
}
