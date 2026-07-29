package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@kp4
public final class mm1 {
    private mm1() {
    }

    @g17
    @i48
    public static <T> g90<T> asAsyncCallable(final Callable<T> callable, final ay8 listeningExecutorService) {
        bqc.checkNotNull(callable);
        bqc.checkNotNull(listeningExecutorService);
        return new g90() { // from class: jm1
            @Override // defpackage.g90
            public final lx8 call() {
                return listeningExecutorService.submit(callable);
            }
        };
    }

    @g17
    @i48
    public static Runnable e(final Runnable task, final qqf<String> nameSupplier) {
        bqc.checkNotNull(nameSupplier);
        bqc.checkNotNull(task);
        return new Runnable() { // from class: lm1
            @Override // java.lang.Runnable
            public final void run() {
                mm1.lambda$threadRenaming$3(nameSupplier, task);
            }
        };
    }

    @g17
    @i48
    public static <T> Callable<T> f(final Callable<T> callable, final qqf<String> nameSupplier) {
        bqc.checkNotNull(nameSupplier);
        bqc.checkNotNull(callable);
        return new Callable() { // from class: im1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return mm1.lambda$threadRenaming$2(nameSupplier, callable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$returning$0(Object obj) throws Exception {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$threadRenaming$2(qqf qqfVar, Callable callable) throws Exception {
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        boolean zTrySetName = trySetName((String) qqfVar.get(), threadCurrentThread);
        try {
            return callable.call();
        } finally {
            if (zTrySetName) {
                trySetName(name, threadCurrentThread);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$threadRenaming$3(qqf qqfVar, Runnable runnable) {
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        boolean zTrySetName = trySetName((String) qqfVar.get(), threadCurrentThread);
        try {
            runnable.run();
        } finally {
            if (zTrySetName) {
                trySetName(name, threadCurrentThread);
            }
        }
    }

    public static <T> Callable<T> returning(@hzb final T value) {
        return new Callable() { // from class: km1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return mm1.lambda$returning$0(value);
            }
        };
    }

    @g17
    @i48
    private static boolean trySetName(String threadName, Thread currentThread) {
        try {
            currentThread.setName(threadName);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }
}
