package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class n51<T> extends f51<T> {
    @Override // defpackage.oof
    public void onError(Throwable th) {
        if (this.a == null) {
            this.b = th;
        } else {
            exd.onError(th);
        }
        countDown();
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        if (this.a == null) {
            this.a = t;
            this.c.cancel();
            countDown();
        }
    }
}
