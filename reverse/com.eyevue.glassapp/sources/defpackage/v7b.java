package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public final class v7b extends Observable<Object> implements t3e<Object> {
    public static final Observable<Object> a = new v7b();

    private v7b() {
    }

    @Override // defpackage.t3e, java.util.concurrent.Callable
    public Object call() {
        return null;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super Object> vgbVar) {
        vr4.complete(vgbVar);
    }
}
