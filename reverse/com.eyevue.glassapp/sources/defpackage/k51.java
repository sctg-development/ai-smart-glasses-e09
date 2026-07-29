package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class k51<T> extends c51<T> {
    @Override // defpackage.wgb
    public void onError(Throwable t) {
        if (this.a == null) {
            this.b = t;
        }
        countDown();
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        if (this.a == null) {
            this.a = t;
            this.c.dispose();
            countDown();
        }
    }
}
