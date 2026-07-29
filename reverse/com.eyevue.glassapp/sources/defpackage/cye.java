package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class cye<T> extends pxe<T> {
    public final Callable<? extends o2f<? extends T>> a;

    public cye(Callable<? extends o2f<? extends T>> callable) {
        this.a = callable;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        try {
            ((o2f) d3b.requireNonNull(this.a.call(), "The singleSupplier returned a null SingleSource")).subscribe(m1fVar);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, m1fVar);
        }
    }
}
