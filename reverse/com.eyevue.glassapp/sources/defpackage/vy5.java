package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class vy5<T, R> extends vw5<R> {
    public final p1d<T> b;
    public final im6<? super T, ? extends n2f<? extends R>> c;
    public final yw4 d;
    public final int e;

    public vy5(p1d<T> source, im6<? super T, ? extends n2f<? extends R>> mapper, yw4 errorMode, int prefetch) {
        this.b = source;
        this.c = mapper;
        this.d = errorMode;
        this.e = prefetch;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        this.b.subscribe(new uy5.a(s, this.c, this.e, this.d));
    }
}
