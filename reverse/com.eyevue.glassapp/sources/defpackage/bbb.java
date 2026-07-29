package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public final class bbb extends Observable<Object> {
    public static final Observable<Object> a = new bbb();

    private bbb() {
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super Object> vgbVar) {
        vgbVar.onSubscribe(vr4.NEVER);
    }
}
