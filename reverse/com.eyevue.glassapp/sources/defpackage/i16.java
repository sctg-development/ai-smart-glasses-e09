package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class i16<T, R> extends vw5<R> {
    public final p1d<T> b;
    public final im6<? super T, ? extends nw9<? extends R>> c;
    public final boolean d;
    public final int e;

    public i16(p1d<T> source, im6<? super T, ? extends nw9<? extends R>> mapper, boolean delayError, int maxConcurrency) {
        this.b = source;
        this.c = mapper;
        this.d = delayError;
        this.e = maxConcurrency;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        this.b.subscribe(new h16.a(s, this.c, this.d, this.e));
    }
}
