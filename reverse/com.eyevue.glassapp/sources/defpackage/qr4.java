package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public enum qr4 implements u76<Object>, wgb<Object>, yv9<Object>, l1f<Object>, mh2, vof, o84 {
    INSTANCE;

    public static <T> wgb<T> asObserver() {
        return INSTANCE;
    }

    public static <T> oof<T> asSubscriber() {
        return INSTANCE;
    }

    @Override // defpackage.vof
    public void cancel() {
    }

    @Override // defpackage.o84
    public void dispose() {
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return true;
    }

    @Override // defpackage.oof
    public void onComplete() {
    }

    @Override // defpackage.oof
    public void onError(Throwable t) {
        dxd.onError(t);
    }

    @Override // defpackage.oof
    public void onNext(Object t) {
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(o84 d) {
        d.dispose();
    }

    @Override // defpackage.yv9
    public void onSuccess(Object value) {
    }

    @Override // defpackage.vof
    public void request(long n) {
    }

    @Override // defpackage.u76, defpackage.oof
    public void onSubscribe(vof s) {
        s.cancel();
    }
}
