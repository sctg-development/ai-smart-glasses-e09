package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class my5<T, R> extends vw5<R> {
    public final p1d<T> b;
    public final im6<? super T, ? extends p1d<? extends R>> c;
    public final int d;
    public final int e;
    public final yw4 f;

    public my5(p1d<T> source, im6<? super T, ? extends p1d<? extends R>> mapper, int maxConcurrency, int prefetch, yw4 errorMode) {
        this.b = source;
        this.c = mapper;
        this.d = maxConcurrency;
        this.e = prefetch;
        this.f = errorMode;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        this.b.subscribe(new ly5.a(s, this.c, this.d, this.e, this.f));
    }
}
