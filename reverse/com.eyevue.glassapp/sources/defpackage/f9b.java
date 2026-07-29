package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class f9b<T> extends c4b<T> {
    public final deb<T> a;

    public f9b(deb<T> source) {
        this.a = source;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(observer);
    }
}
