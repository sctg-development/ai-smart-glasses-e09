package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class ba0 {
    public final ArrayList<d> c = new ArrayList<>();
    public final ArrayList<b> b = new ArrayList<>();
    public final c a = new c();

    public class b {
        public final d a;
        public final long b;
        public final Runnable c;
        public ScheduledFuture d;

        /* JADX INFO: Access modifiers changed from: private */
        public void handleDelayElapsed() {
            ba0.this.verifyIsCurrentThread();
            if (this.d != null) {
                markDone();
                this.c.run();
            }
        }

        private void markDone() {
            n80.hardAssert(this.d != null, "Caller should have verified scheduledFuture is non-null.", new Object[0]);
            this.d = null;
            ba0.this.removeDelayedTask(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void start(long j) {
            this.d = ba0.this.a.schedule(new Runnable() { // from class: ca0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.handleDelayElapsed();
                }
            }, j, TimeUnit.MILLISECONDS);
        }

        public void cancel() {
            ba0.this.verifyIsCurrentThread();
            ScheduledFuture scheduledFuture = this.d;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                markDone();
            }
        }

        public void e() {
            handleDelayElapsed();
        }

        private b(d dVar, long j, Runnable runnable) {
            this.a = dVar;
            this.b = j;
            this.c = runnable;
        }
    }

    public class c implements Executor {
        public final ScheduledThreadPoolExecutor a;
        public boolean b;
        public final Thread c;

        public class a extends ScheduledThreadPoolExecutor {
            public final /* synthetic */ ba0 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, ThreadFactory threadFactory, ba0 ba0Var) {
                super(i, threadFactory);
                this.a = ba0Var;
            }

            @Override // java.util.concurrent.ThreadPoolExecutor
            public void afterExecute(Runnable runnable, Throwable th) {
                super.afterExecute(runnable, th);
                if (th == null && (runnable instanceof Future)) {
                    Future future = (Future) runnable;
                    try {
                        if (future.isDone()) {
                            future.get();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    } catch (CancellationException unused2) {
                    } catch (ExecutionException e) {
                        th = e.getCause();
                    }
                }
                if (th != null) {
                    ba0.this.panic(th);
                }
            }
        }

        public class b implements Runnable, ThreadFactory {
            public final CountDownLatch a;
            public Runnable b;

            private b() {
                this.a = new CountDownLatch(1);
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(@kya Runnable runnable) {
                n80.hardAssert(this.b == null, "Only one thread may be created in an AsyncQueue.", new Object[0]);
                this.b = runnable;
                this.a.countDown();
                return c.this.c;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.a.await();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
                this.b.run();
            }
        }

        @nrf({"ThreadPoolCreation"})
        public c() {
            b bVar = new b();
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(bVar);
            this.c = threadNewThread;
            threadNewThread.setName("FirestoreWorker");
            threadNewThread.setDaemon(true);
            threadNewThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: ea0
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    this.a.lambda$new$0(thread, th);
                }
            });
            a aVar = new a(1, bVar, ba0.this);
            this.a = aVar;
            aVar.setKeepAliveTime(3L, TimeUnit.SECONDS);
            this.b = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized Task<Void> executeAndInitiateShutdown(final Runnable runnable) {
            if (!isShuttingDown()) {
                Task<Void> taskExecuteAndReportResult = executeAndReportResult(new Callable() { // from class: da0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return ba0.c.lambda$executeAndInitiateShutdown$2(runnable);
                    }
                });
                this.b = true;
                return taskExecuteAndReportResult;
            }
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            taskCompletionSource.setResult(null);
            return taskCompletionSource.getTask();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <T> Task<T> executeAndReportResult(final Callable<T> callable) {
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            try {
                execute(new Runnable() { // from class: fa0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ba0.c.lambda$executeAndReportResult$1(taskCompletionSource, callable);
                    }
                });
            } catch (RejectedExecutionException unused) {
                x59.warn(ba0.class.getSimpleName(), "Refused to enqueue task after panic", new Object[0]);
            }
            return taskCompletionSource.getTask();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized boolean isShuttingDown() {
            return this.b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Void lambda$executeAndInitiateShutdown$2(Runnable runnable) throws Exception {
            runnable.run();
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$executeAndReportResult$1(TaskCompletionSource taskCompletionSource, Callable callable) {
            try {
                taskCompletionSource.setResult(callable.call());
            } catch (Exception e) {
                taskCompletionSource.setException(e);
                throw new RuntimeException(e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(Thread thread, Throwable th) {
            ba0.this.panic(th);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized ScheduledFuture<?> schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.b) {
                return null;
            }
            return this.a.schedule(runnable, j, timeUnit);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCorePoolSize(int i) {
            this.a.setCorePoolSize(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void shutdownNow() {
            this.a.shutdownNow();
        }

        @Override // java.util.concurrent.Executor
        public synchronized void execute(Runnable runnable) {
            if (!this.b) {
                this.a.execute(runnable);
            }
        }

        public void executeEvenAfterShutdown(Runnable runnable) {
            try {
                this.a.execute(runnable);
            } catch (RejectedExecutionException unused) {
                x59.warn(ba0.class.getSimpleName(), "Refused to enqueue task after panic", new Object[0]);
            }
        }
    }

    public enum d {
        ALL,
        LISTEN_STREAM_IDLE,
        LISTEN_STREAM_CONNECTION_BACKOFF,
        WRITE_STREAM_IDLE,
        WRITE_STREAM_CONNECTION_BACKOFF,
        HEALTH_CHECK_TIMEOUT,
        ONLINE_STATE_TIMEOUT,
        GARBAGE_COLLECTION,
        RETRY_TRANSACTION,
        CONNECTIVITY_ATTEMPT_TIMER,
        INDEX_BACKFILL
    }

    public static <TResult> Task<TResult> callTask(final Executor executor, final Callable<Task<TResult>> callable) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        executor.execute(new Runnable() { // from class: aa0
            @Override // java.lang.Runnable
            public final void run() {
                ba0.lambda$callTask$1(callable, executor, taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    private b createAndScheduleDelayedTask(d dVar, long j, Runnable runnable) {
        b bVar = new b(dVar, System.currentTimeMillis() + j, runnable);
        bVar.start(j);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void lambda$callTask$0(TaskCompletionSource taskCompletionSource, Task task) throws Exception {
        if (task.isSuccessful()) {
            taskCompletionSource.setResult(task.getResult());
            return null;
        }
        taskCompletionSource.setException(task.getException());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$callTask$1(Callable callable, Executor executor, final TaskCompletionSource taskCompletionSource) {
        try {
            ((Task) callable.call()).continueWith(executor, new Continuation() { // from class: w90
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return ba0.lambda$callTask$0(taskCompletionSource, task);
                }
            });
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        } catch (Throwable th) {
            taskCompletionSource.setException(new IllegalStateException("Unhandled throwable in callTask.", th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void lambda$enqueue$2(Runnable runnable) throws Exception {
        runnable.run();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$panic$3(Throwable th) {
        if (!(th instanceof OutOfMemoryError)) {
            throw new RuntimeException("Internal error in Cloud Firestore (26.0.2).", th);
        }
        OutOfMemoryError outOfMemoryError = new OutOfMemoryError("Firestore (26.0.2) ran out of memory. Check your queries to make sure they are not loading an excessive amount of data.");
        outOfMemoryError.initCause(th);
        throw outOfMemoryError;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$runDelayedTasksUntil$5(b bVar, b bVar2) {
        return Long.compare(bVar.b, bVar2.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runDelayedTasksUntil$6(d dVar) {
        n80.hardAssert(dVar == d.ALL || containsDelayedTask(dVar), "Attempted to run tasks until missing TimerId: %s", dVar);
        Collections.sort(this.b, new Comparator() { // from class: u90
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ba0.lambda$runDelayedTasksUntil$5((ba0.b) obj, (ba0.b) obj2);
            }
        });
        for (b bVar : new ArrayList(this.b)) {
            bVar.e();
            if (dVar != d.ALL && bVar.a == dVar) {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$runSync$4(Runnable runnable, Throwable[] thArr, Semaphore semaphore) {
        try {
            runnable.run();
        } catch (Throwable th) {
            thArr[0] = th;
        }
        semaphore.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeDelayedTask(b bVar) {
        n80.hardAssert(this.b.remove(bVar), "Delayed task not found.", new Object[0]);
    }

    @mkh
    public boolean containsDelayedTask(d dVar) {
        Iterator<b> it = this.b.iterator();
        while (it.hasNext()) {
            if (it.next().a == dVar) {
                return true;
            }
        }
        return false;
    }

    @aw1
    public <T> Task<T> enqueue(Callable<T> callable) {
        return this.a.executeAndReportResult(callable);
    }

    public b enqueueAfterDelay(d dVar, long j, Runnable runnable) {
        if (this.c.contains(dVar)) {
            j = 0;
        }
        b bVarCreateAndScheduleDelayedTask = createAndScheduleDelayedTask(dVar, j, runnable);
        this.b.add(bVarCreateAndScheduleDelayedTask);
        return bVarCreateAndScheduleDelayedTask;
    }

    public void enqueueAndForget(Runnable runnable) {
        enqueue(runnable);
    }

    public void enqueueAndForgetEvenAfterShutdown(Runnable runnable) {
        this.a.executeEvenAfterShutdown(runnable);
    }

    public Task<Void> enqueueAndInitiateShutdown(Runnable runnable) {
        return this.a.executeAndInitiateShutdown(runnable);
    }

    public Executor getExecutor() {
        return this.a;
    }

    public boolean isShuttingDown() {
        return this.a.isShuttingDown();
    }

    public void panic(final Throwable th) {
        this.a.shutdownNow();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: x90
            @Override // java.lang.Runnable
            public final void run() {
                ba0.lambda$panic$3(th);
            }
        });
    }

    @mkh
    public void runDelayedTasksUntil(final d dVar) throws InterruptedException {
        runSync(new Runnable() { // from class: v90
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$runDelayedTasksUntil$6(dVar);
            }
        });
    }

    @mkh
    public void runSync(final Runnable runnable) throws InterruptedException {
        final Semaphore semaphore = new Semaphore(0);
        final Throwable[] thArr = new Throwable[1];
        enqueueAndForget(new Runnable() { // from class: z90
            @Override // java.lang.Runnable
            public final void run() {
                ba0.lambda$runSync$4(runnable, thArr, semaphore);
            }
        });
        semaphore.acquire(1);
        if (thArr[0] != null) {
            throw new RuntimeException("Synchronous task failed", thArr[0]);
        }
    }

    public void shutdown() {
        this.a.setCorePoolSize(0);
    }

    @mkh
    public void skipDelaysForTimerId(d dVar) {
        this.c.add(dVar);
    }

    public void verifyIsCurrentThread() {
        Thread threadCurrentThread = Thread.currentThread();
        if (this.a.c != threadCurrentThread) {
            throw n80.fail("We are running on the wrong thread. Expected to be on the AsyncQueue thread %s/%d but was %s/%d", this.a.c.getName(), Long.valueOf(this.a.c.getId()), threadCurrentThread.getName(), Long.valueOf(threadCurrentThread.getId()));
        }
    }

    @aw1
    public Task<Void> enqueue(final Runnable runnable) {
        return enqueue(new Callable() { // from class: y90
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ba0.lambda$enqueue$2(runnable);
            }
        });
    }
}
