package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class r36<T, U> extends vw5<U> {
    public final p1d<T> b;
    public final im6<? super T, ? extends U> c;

    public r36(p1d<T> source, im6<? super T, ? extends U> mapper) {
        this.b = source;
        this.c = mapper;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super U> s) {
        this.b.subscribe(new n36.b(s, this.c));
    }
}
