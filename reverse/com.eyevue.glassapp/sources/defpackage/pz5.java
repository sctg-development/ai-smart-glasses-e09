package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class pz5<T> extends ww5<T> {
    public final Callable<? extends p1d<? extends T>> b;

    public pz5(Callable<? extends p1d<? extends T>> callable) {
        this.b = callable;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        try {
            ((p1d) d3b.requireNonNull(this.b.call(), "The publisher supplied is null")).subscribe(oofVar);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            ps4.error(th, oofVar);
        }
    }
}
