package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class wg2<T> extends oxe<oza<T>> {
    public final he2 a;

    public wg2(he2 source) {
        this.a = source;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super oza<T>> observer) {
        this.a.subscribe(new aq9(observer));
    }
}
