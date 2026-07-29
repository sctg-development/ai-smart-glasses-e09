package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class e26<T> extends ww5<T> {
    public final p1d<? extends T> b;

    public e26(p1d<? extends T> p1dVar) {
        this.b = p1dVar;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe(oofVar);
    }
}
