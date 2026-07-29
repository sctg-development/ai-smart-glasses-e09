package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class fcb<T, R> extends pxe<R> {
    public final eeb<T> a;
    public final Callable<R> b;
    public final fz0<R, ? super T, R> c;

    public fcb(eeb<T> eebVar, Callable<R> callable, fz0<R, ? super T, R> fz0Var) {
        this.a = eebVar;
        this.b = callable;
        this.c = fz0Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super R> m1fVar) {
        try {
            this.a.subscribe(new ccb.a(m1fVar, this.c, d3b.requireNonNull(this.b.call(), "The seedSupplier returned a null value")));
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, m1fVar);
        }
    }
}
