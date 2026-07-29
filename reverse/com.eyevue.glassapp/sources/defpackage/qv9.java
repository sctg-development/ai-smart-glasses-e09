package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class qv9<T> extends oxe<oza<T>> {
    public final fr9<T> a;

    public qv9(fr9<T> source) {
        this.a = source;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super oza<T>> observer) {
        this.a.subscribe(new aq9(observer));
    }
}
