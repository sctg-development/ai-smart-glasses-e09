package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class d26<T> extends vw5<T> {
    public final p1d<? extends T> b;

    public d26(p1d<? extends T> publisher) {
        this.b = publisher;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe(s);
    }
}
