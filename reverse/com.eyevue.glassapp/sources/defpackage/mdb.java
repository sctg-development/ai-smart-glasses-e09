package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class mdb<T> extends w3<T, T> {
    public mdb(c4b<T> upstream) {
        super(upstream);
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(new oie(observer));
    }
}
