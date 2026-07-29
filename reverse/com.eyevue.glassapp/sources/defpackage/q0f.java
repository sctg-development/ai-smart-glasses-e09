package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class q0f<T> extends oxe<T> {
    public final n2f<T> a;

    public q0f(n2f<T> source) {
        this.a = source;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        this.a.subscribe(observer);
    }
}
