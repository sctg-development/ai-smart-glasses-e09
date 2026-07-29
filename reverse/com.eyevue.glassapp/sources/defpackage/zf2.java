package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class zf2 extends ie2 {
    public final Callable<? extends Throwable> a;

    public zf2(Callable<? extends Throwable> callable) {
        this.a = callable;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        try {
            th = (Throwable) d3b.requireNonNull(this.a.call(), "The error returned is null");
        } catch (Throwable th) {
            th = th;
            ez4.throwIfFatal(th);
        }
        vr4.error(th, nh2Var);
    }
}
