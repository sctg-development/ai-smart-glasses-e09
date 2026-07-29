package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class og2 extends he2 {
    public final zh2 a;

    public og2(zh2 source) {
        this.a = source;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        this.a.subscribe(observer);
    }
}
