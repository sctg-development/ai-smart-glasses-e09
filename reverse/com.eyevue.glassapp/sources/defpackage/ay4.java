package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class ay4 {
    @dza
    public static final xx4 createEventLoop() {
        return new i51(Thread.currentThread());
    }

    @sx7
    @ty3
    @o1d
    public static final boolean isIoDispatcherThread(@dza Thread thread) {
        if (thread instanceof p13.c) {
            return ((p13.c) thread).isIo();
        }
        return false;
    }

    public static final void platformAutoreleasePool(@dza dm6<u1h> dm6Var) {
        dm6Var.invoke();
    }

    @sx7
    public static final long processNextEventInCurrentThread() {
        xx4 xx4VarCurrentOrNull$kotlinx_coroutines_core = r8g.a.currentOrNull$kotlinx_coroutines_core();
        if (xx4VarCurrentOrNull$kotlinx_coroutines_core != null) {
            return xx4VarCurrentOrNull$kotlinx_coroutines_core.processNextEvent();
        }
        return Long.MAX_VALUE;
    }

    @sx7
    @ty3
    @o1d
    public static final long runSingleTaskFromCurrentSystemDispatcher() {
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread instanceof p13.c) {
            return ((p13.c) threadCurrentThread).runSingleTask();
        }
        throw new IllegalStateException("Expected CoroutineScheduler.Worker, but got " + threadCurrentThread);
    }
}
