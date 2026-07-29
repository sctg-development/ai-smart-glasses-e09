package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@kp4
public final class sia {

    public class a implements Runnable {
        public final /* synthetic */ BlockingQueue a;
        public final /* synthetic */ lx8 b;

        public a(final BlockingQueue val$queue, final lx8 val$future) {
            this.a = val$queue;
            this.b = val$future;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.add(this.b);
        }
    }

    public class b implements Executor {
        public final /* synthetic */ Executor a;
        public final /* synthetic */ qqf b;

        public b(final Executor val$executor, final qqf val$nameSupplier) {
            this.a = val$executor;
            this.b = val$nameSupplier;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable command) {
            this.a.execute(mm1.e(command, this.b));
        }
    }

    public class c extends syh {
        public final /* synthetic */ qqf b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ExecutorService delegate, final qqf val$nameSupplier) {
            super(delegate);
            this.b = val$nameSupplier;
        }

        @Override // defpackage.syh
        public Runnable b(Runnable command) {
            return mm1.e(command, this.b);
        }

        @Override // defpackage.syh
        public <T> Callable<T> c(Callable<T> callable) {
            return mm1.f(callable, this.b);
        }
    }

    public class d extends uyh {
        public final /* synthetic */ qqf c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ScheduledExecutorService delegate, final qqf val$nameSupplier) {
            super(delegate);
            this.c = val$nameSupplier;
        }

        @Override // defpackage.syh
        public Runnable b(Runnable command) {
            return mm1.e(command, this.c);
        }

        @Override // defpackage.syh
        public <T> Callable<T> c(Callable<T> callable) {
            return mm1.f(callable, this.c);
        }
    }

    public class e implements Executor {
        public final /* synthetic */ Executor a;
        public final /* synthetic */ q1 b;

        public e(final Executor val$delegate, final q1 val$future) {
            this.a = val$delegate;
            this.b = val$future;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable command) {
            try {
                this.a.execute(command);
            } catch (RejectedExecutionException e) {
                this.b.setException(e);
            }
        }
    }

    @g17
    @i48
    @nkh
    public static class f {

        public class a implements Runnable {
            public final /* synthetic */ ExecutorService a;
            public final /* synthetic */ long b;
            public final /* synthetic */ TimeUnit c;
            public final /* synthetic */ f d;

            public a(final f this$0, final ExecutorService val$service, final long val$terminationTimeout, final TimeUnit val$timeUnit) {
                this.a = val$service;
                this.b = val$terminationTimeout;
                this.c = val$timeUnit;
                this.d = this$0;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.a.shutdown();
                    this.a.awaitTermination(this.b, this.c);
                } catch (InterruptedException unused) {
                }
            }
        }

        public final void a(final ExecutorService service, final long terminationTimeout, final TimeUnit timeUnit) {
            bqc.checkNotNull(service);
            bqc.checkNotNull(timeUnit);
            b(sia.c("DelayedShutdownHook-for-" + service, new a(this, service, terminationTimeout, timeUnit)));
        }

        @nkh
        public void b(Thread hook) {
            Runtime.getRuntime().addShutdownHook(hook);
        }

        public final ExecutorService c(ThreadPoolExecutor executor) {
            return d(executor, 120L, TimeUnit.SECONDS);
        }

        public final ExecutorService d(ThreadPoolExecutor executor, long terminationTimeout, TimeUnit timeUnit) {
            sia.useDaemonThreadFactory(executor);
            ExecutorService executorServiceUnconfigurableExecutorService = Executors.unconfigurableExecutorService(executor);
            a(executor, terminationTimeout, timeUnit);
            return executorServiceUnconfigurableExecutorService;
        }

        public final ScheduledExecutorService e(ScheduledThreadPoolExecutor executor) {
            return f(executor, 120L, TimeUnit.SECONDS);
        }

        public final ScheduledExecutorService f(ScheduledThreadPoolExecutor executor, long terminationTimeout, TimeUnit timeUnit) {
            sia.useDaemonThreadFactory(executor);
            ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(executor);
            a(executor, terminationTimeout, timeUnit);
            return scheduledExecutorServiceUnconfigurableScheduledExecutorService;
        }
    }

    @g17
    @i48
    public static class g extends o2 {
        public final ExecutorService a;

        public g(ExecutorService delegate) {
            this.a = (ExecutorService) bqc.checkNotNull(delegate);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
            return this.a.awaitTermination(timeout, unit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable command) {
            this.a.execute(command);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.a.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.a.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List<Runnable> shutdownNow() {
            return this.a.shutdownNow();
        }

        public final String toString() {
            return super.toString() + "[" + this.a + "]";
        }
    }

    @g17
    @i48
    public static final class h extends g implements by8 {
        public final ScheduledExecutorService b;

        public static final class a<V> extends lg6.a<V> implements nx8<V> {
            public final ScheduledFuture<?> b;

            public a(lx8<V> listenableDelegate, ScheduledFuture<?> scheduledDelegate) {
                super(listenableDelegate);
                this.b = scheduledDelegate;
            }

            @Override // defpackage.bg6, java.util.concurrent.Future
            public boolean cancel(boolean mayInterruptIfRunning) {
                boolean zCancel = super.cancel(mayInterruptIfRunning);
                if (zCancel) {
                    this.b.cancel(mayInterruptIfRunning);
                }
                return zCancel;
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit unit) {
                return this.b.getDelay(unit);
            }

            @Override // java.lang.Comparable
            public int compareTo(Delayed other) {
                return this.b.compareTo(other);
            }
        }

        @g17
        @i48
        public static final class b extends q1.j<Void> implements Runnable {
            public final Runnable F;

            public b(Runnable delegate) {
                this.F = (Runnable) bqc.checkNotNull(delegate);
            }

            @Override // defpackage.q1
            public String n() {
                return "task=[" + this.F + "]";
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.F.run();
                } catch (Throwable th) {
                    setException(th);
                    throw th;
                }
            }
        }

        public h(ScheduledExecutorService delegate) {
            super(delegate);
            this.b = (ScheduledExecutorService) bqc.checkNotNull(delegate);
        }

        @Override // defpackage.by8, java.util.concurrent.ScheduledExecutorService
        public nx8<?> scheduleAtFixedRate(Runnable command, long initialDelay, long period, TimeUnit unit) {
            b bVar = new b(command);
            return new a(bVar, this.b.scheduleAtFixedRate(bVar, initialDelay, period, unit));
        }

        @Override // defpackage.by8, java.util.concurrent.ScheduledExecutorService
        public nx8<?> scheduleWithFixedDelay(Runnable command, long initialDelay, long delay, TimeUnit unit) {
            b bVar = new b(command);
            return new a(bVar, this.b.scheduleWithFixedDelay(bVar, initialDelay, delay, unit));
        }

        @Override // defpackage.by8, java.util.concurrent.ScheduledExecutorService
        public nx8<?> schedule(Runnable command, long delay, TimeUnit unit) {
            rsg rsgVarQ = rsg.q(command, null);
            return new a(rsgVarQ, this.b.schedule(rsgVarQ, delay, unit));
        }

        @Override // defpackage.by8, java.util.concurrent.ScheduledExecutorService
        public <V> nx8<V> schedule(Callable<V> callable, long delay, TimeUnit unit) {
            rsg rsgVarR = rsg.r(callable);
            return new a(rsgVarR, this.b.schedule(rsgVarR, delay, unit));
        }
    }

    private sia() {
    }

    @g17
    @i48
    public static void addDelayedShutdownHook(ExecutorService service, long terminationTimeout, TimeUnit timeUnit) {
        new f().a(service, terminationTimeout, timeUnit);
    }

    @g17
    @i48
    @hzb
    public static <T> T b(ay8 ay8Var, Collection<? extends Callable<T>> collection, boolean z, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long jNanoTime;
        long jNanoTime2;
        bqc.checkNotNull(ay8Var);
        bqc.checkNotNull(timeUnit);
        int size = collection.size();
        bqc.checkArgument(size > 0);
        ArrayList arrayListNewArrayListWithCapacity = dy8.newArrayListWithCapacity(size);
        LinkedBlockingQueue linkedBlockingQueueNewLinkedBlockingQueue = t5d.newLinkedBlockingQueue();
        long nanos = timeUnit.toNanos(j);
        if (z) {
            try {
                jNanoTime = System.nanoTime();
            } catch (Throwable th) {
                Iterator it = arrayListNewArrayListWithCapacity.iterator();
                while (it.hasNext()) {
                    ((Future) it.next()).cancel(true);
                }
                throw th;
            }
        } else {
            jNanoTime = 0;
        }
        Iterator<? extends Callable<T>> it2 = collection.iterator();
        arrayListNewArrayListWithCapacity.add(submitAndAddQueueListener(ay8Var, it2.next(), linkedBlockingQueueNewLinkedBlockingQueue));
        int i = size - 1;
        int i2 = 1;
        ExecutionException executionException = null;
        while (true) {
            Future future = (Future) linkedBlockingQueueNewLinkedBlockingQueue.poll();
            if (future != null) {
                jNanoTime2 = jNanoTime;
            } else {
                if (i > 0) {
                    i--;
                    arrayListNewArrayListWithCapacity.add(submitAndAddQueueListener(ay8Var, it2.next(), linkedBlockingQueueNewLinkedBlockingQueue));
                    i2++;
                } else {
                    if (i2 == 0) {
                        if (executionException == null) {
                            throw new ExecutionException((Throwable) null);
                        }
                        throw executionException;
                    }
                    if (z) {
                        future = (Future) linkedBlockingQueueNewLinkedBlockingQueue.poll(nanos, TimeUnit.NANOSECONDS);
                        if (future == null) {
                            throw new TimeoutException();
                        }
                        jNanoTime2 = System.nanoTime();
                        nanos -= jNanoTime2 - jNanoTime;
                    } else {
                        future = (Future) linkedBlockingQueueNewLinkedBlockingQueue.take();
                    }
                }
                jNanoTime2 = jNanoTime;
            }
            long j2 = nanos;
            int i3 = i;
            if (future != null) {
                i2--;
                try {
                    T t = (T) future.get();
                    Iterator it3 = arrayListNewArrayListWithCapacity.iterator();
                    while (it3.hasNext()) {
                        ((Future) it3.next()).cancel(true);
                    }
                    return t;
                } catch (InterruptedException e2) {
                    throw e2;
                } catch (ExecutionException e3) {
                    executionException = e3;
                    i = i3;
                    nanos = j2;
                    jNanoTime = jNanoTime2;
                } catch (Exception e4) {
                    executionException = new ExecutionException(e4);
                    i = i3;
                    nanos = j2;
                    jNanoTime = jNanoTime2;
                }
            }
            i = i3;
            nanos = j2;
            jNanoTime = jNanoTime2;
        }
    }

    @g17
    @i48
    public static Thread c(String name, Runnable runnable) {
        bqc.checkNotNull(name);
        bqc.checkNotNull(runnable);
        Thread threadNewThread = platformThreadFactory().newThread(runnable);
        Objects.requireNonNull(threadNewThread);
        try {
            threadNewThread.setName(name);
        } catch (SecurityException unused) {
        }
        return threadNewThread;
    }

    public static Executor d(final Executor delegate, final q1<?> future) {
        bqc.checkNotNull(delegate);
        bqc.checkNotNull(future);
        return delegate == directExecutor() ? delegate : new e(delegate, future);
    }

    public static Executor directExecutor() {
        return h64.INSTANCE;
    }

    @g17
    @i48
    public static Executor e(final Executor executor, final qqf<String> nameSupplier) {
        bqc.checkNotNull(executor);
        bqc.checkNotNull(nameSupplier);
        return new b(executor, nameSupplier);
    }

    @g17
    @i48
    public static ExecutorService f(final ExecutorService service, final qqf<String> nameSupplier) {
        bqc.checkNotNull(service);
        bqc.checkNotNull(nameSupplier);
        return new c(service, nameSupplier);
    }

    @g17
    @i48
    public static ScheduledExecutorService g(final ScheduledExecutorService service, final qqf<String> nameSupplier) {
        bqc.checkNotNull(service);
        bqc.checkNotNull(nameSupplier);
        return new d(service, nameSupplier);
    }

    @g17
    @i48
    public static ExecutorService getExitingExecutorService(ThreadPoolExecutor executor, long terminationTimeout, TimeUnit timeUnit) {
        return new f().d(executor, terminationTimeout, timeUnit);
    }

    @g17
    @i48
    public static ScheduledExecutorService getExitingScheduledExecutorService(ScheduledThreadPoolExecutor executor, long terminationTimeout, TimeUnit timeUnit) {
        return new f().f(executor, terminationTimeout, timeUnit);
    }

    @g17
    @i48
    private static boolean isAppEngineWithApiClasses() {
        if (System.getProperty("com.google.appengine.runtime.environment") == null) {
            return false;
        }
        try {
            Class.forName("com.google.appengine.api.utils.SystemProperty");
            return Class.forName("com.google.apphosting.api.ApiProxy").getMethod("getCurrentEnvironment", null).invoke(null, null) != null;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return false;
        }
    }

    @g17
    @i48
    public static ay8 listeningDecorator(ExecutorService delegate) {
        if (delegate instanceof ay8) {
            return (ay8) delegate;
        }
        return delegate instanceof ScheduledExecutorService ? new h((ScheduledExecutorService) delegate) : new g(delegate);
    }

    @g17
    public static ay8 newDirectExecutorService() {
        return new k64();
    }

    @g17
    public static Executor newSequentialExecutor(Executor delegate) {
        return new fhe(delegate);
    }

    @g17
    @i48
    public static ThreadFactory platformThreadFactory() {
        if (!isAppEngineWithApiClasses()) {
            return Executors.defaultThreadFactory();
        }
        try {
            return (ThreadFactory) Class.forName("com.google.appengine.api.ThreadManager").getMethod("currentRequestThreadFactory", null).invoke(null, null);
        } catch (ClassNotFoundException e2) {
            e = e2;
            throw new RuntimeException("Couldn't invoke ThreadManager.currentRequestThreadFactory", e);
        } catch (IllegalAccessException e3) {
            e = e3;
            throw new RuntimeException("Couldn't invoke ThreadManager.currentRequestThreadFactory", e);
        } catch (NoSuchMethodException e4) {
            e = e4;
            throw new RuntimeException("Couldn't invoke ThreadManager.currentRequestThreadFactory", e);
        } catch (InvocationTargetException e5) {
            throw w9g.propagate(e5.getCause());
        }
    }

    @g17
    @vn1
    @i48
    public static boolean shutdownAndAwaitTermination(ExecutorService service, long timeout, TimeUnit unit) {
        long nanos = unit.toNanos(timeout) / 2;
        service.shutdown();
        try {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            if (!service.awaitTermination(nanos, timeUnit)) {
                service.shutdownNow();
                service.awaitTermination(nanos, timeUnit);
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            service.shutdownNow();
        }
        return service.isTerminated();
    }

    @g17
    @i48
    private static <T> lx8<T> submitAndAddQueueListener(ay8 executorService, Callable<T> task, final BlockingQueue<Future<T>> queue) {
        lx8<T> lx8VarSubmit = executorService.submit((Callable) task);
        lx8VarSubmit.addListener(new a(queue, lx8VarSubmit), directExecutor());
        return lx8VarSubmit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @g17
    @i48
    public static void useDaemonThreadFactory(ThreadPoolExecutor executor) {
        executor.setThreadFactory(new n8g().setDaemon(true).setThreadFactory(executor.getThreadFactory()).build());
    }

    @g17
    @i48
    public static ExecutorService getExitingExecutorService(ThreadPoolExecutor executor) {
        return new f().c(executor);
    }

    @g17
    @i48
    public static ScheduledExecutorService getExitingScheduledExecutorService(ScheduledThreadPoolExecutor executor) {
        return new f().e(executor);
    }

    @g17
    @i48
    public static by8 listeningDecorator(ScheduledExecutorService delegate) {
        if (delegate instanceof by8) {
            return (by8) delegate;
        }
        return new h(delegate);
    }
}
