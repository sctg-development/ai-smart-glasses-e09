package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class m16<T, R> extends vw5<R> {
    public final p1d<T> b;
    public final im6<? super T, ? extends n2f<? extends R>> c;
    public final boolean d;
    public final int e;

    public m16(p1d<T> source, im6<? super T, ? extends n2f<? extends R>> mapper, boolean delayError, int maxConcurrency) {
        this.b = source;
        this.c = mapper;
        this.d = delayError;
        this.e = maxConcurrency;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        this.b.subscribe(new l16.a(s, this.c, this.d, this.e));
    }
}
