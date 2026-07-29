package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class f1f<T> extends oxe<oza<T>> {
    public final oxe<T> a;

    public f1f(oxe<T> source) {
        this.a = source;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super oza<T>> observer) {
        this.a.subscribe(new aq9(observer));
    }
}
