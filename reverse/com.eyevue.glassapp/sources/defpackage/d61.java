package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class d61<T> extends f51<T> {
    @Override // defpackage.oof
    public void onError(Throwable th) {
        this.a = null;
        this.b = th;
        countDown();
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        this.a = t;
    }
}
