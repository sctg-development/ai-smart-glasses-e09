package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class li2<T> extends vw5<T> {
    public final zh2 b;

    public li2(zh2 source) {
        this.b = source;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe(new v16.a(s));
    }
}
