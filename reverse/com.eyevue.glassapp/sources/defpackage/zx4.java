package defpackage;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes7.dex */
public abstract class zx4 extends xx4 {
    @dza
    public abstract Thread c();

    public void d(long j, @dza yx4.c cVar) {
        kp3.F.schedule(j, cVar);
    }

    public final void e() {
        Thread threadC = c();
        if (Thread.currentThread() != threadC) {
            l5 l5Var = m5.a;
            if (l5Var != null) {
                l5Var.unpark(threadC);
            } else {
                LockSupport.unpark(threadC);
            }
        }
    }
}
