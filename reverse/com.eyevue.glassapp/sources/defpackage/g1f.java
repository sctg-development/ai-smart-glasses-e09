package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@b55
public final class g1f<T> extends pxe<pza<T>> {
    public final pxe<T> a;

    public g1f(pxe<T> pxeVar) {
        this.a = pxeVar;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super pza<T>> m1fVar) {
        this.a.subscribe(new bq9(m1fVar));
    }
}
