package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class ds9<T> extends gr9<T> {
    public final Callable<? extends ow9<? extends T>> a;

    public ds9(Callable<? extends ow9<? extends T>> callable) {
        this.a = callable;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        try {
            ((ow9) d3b.requireNonNull(this.a.call(), "The maybeSupplier returned a null MaybeSource")).subscribe(zv9Var);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, zv9Var);
        }
    }
}
