package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class w06<T> extends ww5<T> {
    public final Callable<? extends Throwable> b;

    public w06(Callable<? extends Throwable> callable) {
        this.b = callable;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        try {
            th = (Throwable) d3b.requireNonNull(this.b.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th) {
            th = th;
            ez4.throwIfFatal(th);
        }
        ps4.error(th, oofVar);
    }
}
