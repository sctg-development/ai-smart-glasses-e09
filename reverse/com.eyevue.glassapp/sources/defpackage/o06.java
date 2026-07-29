package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class o06<T> extends fr9<T> {
    public final p1d<T> a;
    public final long b;

    public o06(p1d<T> source, long index) {
        this.a = source;
        this.b = index;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new n06.a(observer, this.b));
    }
}
