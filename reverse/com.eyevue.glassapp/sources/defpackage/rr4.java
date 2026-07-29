package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public enum rr4 implements v76<Object>, vgb<Object>, zv9<Object>, m1f<Object>, nh2, vof, p84 {
    INSTANCE;

    public static <T> vgb<T> asObserver() {
        return INSTANCE;
    }

    public static <T> oof<T> asSubscriber() {
        return INSTANCE;
    }

    @Override // defpackage.vof
    public void cancel() {
    }

    @Override // defpackage.p84
    public void dispose() {
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return true;
    }

    @Override // defpackage.oof
    public void onComplete() {
    }

    @Override // defpackage.oof
    public void onError(Throwable th) {
        exd.onError(th);
    }

    @Override // defpackage.oof
    public void onNext(Object obj) {
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        p84Var.dispose();
    }

    @Override // defpackage.zv9, defpackage.m1f
    public void onSuccess(Object obj) {
    }

    @Override // defpackage.vof
    public void request(long j) {
    }

    @Override // defpackage.v76, defpackage.oof
    public void onSubscribe(vof vofVar) {
        vofVar.cancel();
    }
}
