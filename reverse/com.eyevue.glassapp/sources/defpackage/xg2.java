package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@b55
public final class xg2<T> extends pxe<pza<T>> {
    public final ie2 a;

    public xg2(ie2 ie2Var) {
        this.a = ie2Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super pza<T>> m1fVar) {
        this.a.subscribe(new bq9(m1fVar));
    }
}
