package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class m51<T> extends e51<T> {
    @Override // defpackage.oof
    public void onError(Throwable t) {
        if (this.a == null) {
            this.b = t;
        } else {
            dxd.onError(t);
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
