package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class bz2 extends AtomicBoolean implements Runnable {

    @dza
    public final uy2<u1h> a;

    /* JADX WARN: Multi-variable type inference failed */
    public bz2(@dza uy2<? super u1h> uy2Var) {
        super(false);
        this.a = uy2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (compareAndSet(false, true)) {
            uy2<u1h> uy2Var = this.a;
            lpd.a aVar = lpd.b;
            uy2Var.resumeWith(lpd.m3125constructorimpl(u1h.a));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    @dza
    public String toString() {
        return "ContinuationRunnable(ran = " + get() + ')';
    }
}
