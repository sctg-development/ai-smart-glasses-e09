package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class b61<T> extends d51<T> {
    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        this.a = null;
        this.b = th;
        countDown();
    }

    @Override // defpackage.vgb
    public void onNext(T t) {
        this.a = t;
    }
}
