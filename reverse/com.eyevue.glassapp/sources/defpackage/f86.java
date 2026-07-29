package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class f86<T, R> extends vw5<R> {
    public final p1d<T> b;
    public final im6<? super T, ? extends nw9<? extends R>> c;
    public final boolean d;

    public f86(p1d<T> source, im6<? super T, ? extends nw9<? extends R>> mapper, boolean delayErrors) {
        this.b = source;
        this.c = mapper;
        this.d = delayErrors;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        this.b.subscribe(new e86.a(s, this.c, this.d));
    }
}
