package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class s86<T> extends ww5<T> {
    public final p1d<T> b;
    public final long c;

    public s86(p1d<T> p1dVar, long j) {
        this.b = p1dVar;
        this.c = j;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe(new j86.a(oofVar, this.c));
    }
}
