package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class rze<T> extends pxe<T> {
    public final Callable<? extends Throwable> a;

    public rze(Callable<? extends Throwable> callable) {
        this.a = callable;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        try {
            th = (Throwable) d3b.requireNonNull(this.a.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th) {
            th = th;
            ez4.throwIfFatal(th);
        }
        vr4.error(th, m1fVar);
    }
}
