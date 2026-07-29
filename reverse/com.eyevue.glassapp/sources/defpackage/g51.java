package defpackage;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/BlockingCoroutine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1#2:113\n*E\n"})
public final class g51<T> extends w0<T> {

    @dza
    public final Thread d;

    @k1b
    public final xx4 e;

    public g51(@dza y03 y03Var, @dza Thread thread, @k1b xx4 xx4Var) {
        super(y03Var, true, true);
        this.d = thread;
        this.e = xx4Var;
    }

    @Override // defpackage.b78
    public void a(@k1b Object obj) {
        if (t08.areEqual(Thread.currentThread(), this.d)) {
            return;
        }
        Thread thread = this.d;
        l5 l5Var = m5.a;
        if (l5Var != null) {
            l5Var.unpark(thread);
        } else {
            LockSupport.unpark(thread);
        }
    }

    @Override // defpackage.b78
    public boolean j() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T joinBlocking() throws Throwable {
        l5 l5Var = m5.a;
        if (l5Var != null) {
            l5Var.registerTimeLoopThread();
        }
        try {
            xx4 xx4Var = this.e;
            if (xx4Var != null) {
                xx4.incrementUseCount$default(xx4Var, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    xx4 xx4Var2 = this.e;
                    long jProcessNextEvent = xx4Var2 != null ? xx4Var2.processNextEvent() : Long.MAX_VALUE;
                    if (isCompleted()) {
                        xx4 xx4Var3 = this.e;
                        if (xx4Var3 != null) {
                            xx4.decrementUseCount$default(xx4Var3, false, 1, null);
                        }
                        l5 l5Var2 = m5.a;
                        if (l5Var2 != null) {
                            l5Var2.unregisterTimeLoopThread();
                        }
                        T t = (T) c78.unboxState(getState$kotlinx_coroutines_core());
                        xi2 xi2Var = t instanceof xi2 ? (xi2) t : null;
                        if (xi2Var == null) {
                            return t;
                        }
                        throw xi2Var.a;
                    }
                    l5 l5Var3 = m5.a;
                    if (l5Var3 != null) {
                        l5Var3.parkNanos(this, jProcessNextEvent);
                    } else {
                        LockSupport.parkNanos(this, jProcessNextEvent);
                    }
                } catch (Throwable th) {
                    xx4 xx4Var4 = this.e;
                    if (xx4Var4 != null) {
                        xx4.decrementUseCount$default(xx4Var4, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            cancelCoroutine(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            l5 l5Var4 = m5.a;
            if (l5Var4 != null) {
                l5Var4.unregisterTimeLoopThread();
            }
            throw th2;
        }
    }
}
