package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class a61<T> extends c51<T> {
    @Override // defpackage.wgb
    public void onError(Throwable t) {
        this.a = null;
        this.b = t;
        countDown();
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        this.a = t;
    }
}
