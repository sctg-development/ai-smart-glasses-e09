package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class bab<T> extends c4b<T> implements w3e<T> {
    public final T a;

    public bab(final T value) {
        this.a = value;
    }

    @Override // defpackage.w3e, defpackage.sqf
    public T get() {
        return this.a;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        cdb.a aVar = new cdb.a(observer, this.a);
        observer.onSubscribe(aVar);
        aVar.run();
    }
}
