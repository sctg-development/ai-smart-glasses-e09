package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class r86<T> extends vw5<T> {
    public final p1d<T> b;
    public final long c;

    public r86(p1d<T> source, long limit) {
        this.b = source;
        this.c = limit;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe(new k86.a(s, this.c));
    }
}
