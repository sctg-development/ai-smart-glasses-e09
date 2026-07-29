package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@b55
public final class rv9<T> extends pxe<pza<T>> {
    public final gr9<T> a;

    public rv9(gr9<T> gr9Var) {
        this.a = gr9Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super pza<T>> m1fVar) {
        this.a.subscribe(new bq9(m1fVar));
    }
}
