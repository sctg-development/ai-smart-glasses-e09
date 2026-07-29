package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class c61<T> extends e51<T> {
    @Override // defpackage.oof
    public void onError(Throwable t) {
        this.a = null;
        this.b = t;
        countDown();
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        this.a = t;
    }
}
