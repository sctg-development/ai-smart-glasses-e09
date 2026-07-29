package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class qy5<T, R> extends vw5<R> {
    public final p1d<T> b;
    public final im6<? super T, ? extends nw9<? extends R>> c;
    public final yw4 d;
    public final int e;

    public qy5(p1d<T> source, im6<? super T, ? extends nw9<? extends R>> mapper, yw4 errorMode, int prefetch) {
        this.b = source;
        this.c = mapper;
        this.d = errorMode;
        this.e = prefetch;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        this.b.subscribe(new py5.a(s, this.c, this.e, this.d));
    }
}
