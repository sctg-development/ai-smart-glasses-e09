package defpackage;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public class w43 implements Executor {
    public final ExecutorService a;
    public final Object b = new Object();
    public Task<?> c = Tasks.forResult(null);

    public w43(ExecutorService executorService) {
        this.a = executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$await$6() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task lambda$submit$0(Callable callable, Task task) throws Exception {
        return Tasks.forResult(callable.call());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task lambda$submit$1(Runnable runnable, Task task) throws Exception {
        runnable.run();
        return Tasks.forResult(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task lambda$submitTask$2(Callable callable, Task task) throws Exception {
        return (Task) callable.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task lambda$submitTask$3(Callable callable, Task task) throws Exception {
        return (Task) callable.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task lambda$submitTaskOnSuccess$4(Callable callable, Task task) throws Exception {
        return (Task) callable.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task lambda$submitTaskOnSuccess$5(SuccessContinuation successContinuation, Task task) throws Exception {
        if (task.isSuccessful()) {
            return successContinuation.then(task.getResult());
        }
        return task.getException() != null ? Tasks.forException(task.getException()) : Tasks.forCanceled();
    }

    @mkh
    public void await() throws ExecutionException, InterruptedException, TimeoutException {
        Tasks.await(submit(new Runnable() { // from class: r43
            @Override // java.lang.Runnable
            public final void run() {
                w43.lambda$await$6();
            }
        }), 30L, TimeUnit.SECONDS);
        Thread.sleep(1L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.a.execute(runnable);
    }

    public ExecutorService getExecutor() {
        return this.a;
    }

    @vn1
    public <T> Task<T> submit(final Callable<T> callable) {
        cz8 cz8Var;
        synchronized (this.b) {
            cz8Var = (Task<T>) this.c.continueWithTask(this.a, new Continuation() { // from class: q43
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return w43.lambda$submit$0(callable, task);
                }
            });
            this.c = cz8Var;
        }
        return cz8Var;
    }

    @vn1
    public <T> Task<T> submitTask(final Callable<Task<T>> callable) {
        cz8 cz8Var;
        synchronized (this.b) {
            cz8Var = (Task<T>) this.c.continueWithTask(this.a, new Continuation() { // from class: s43
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return w43.lambda$submitTask$2(callable, task);
                }
            });
            this.c = cz8Var;
        }
        return cz8Var;
    }

    @vn1
    public <T, R> Task<R> submitTaskOnSuccess(final Callable<Task<T>> callable, final SuccessContinuation<T, R> successContinuation) {
        cz8 cz8Var;
        synchronized (this.b) {
            cz8Var = (Task<R>) this.c.continueWithTask(this.a, new Continuation() { // from class: u43
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return w43.lambda$submitTaskOnSuccess$4(callable, task);
                }
            }).continueWithTask(this.a, new Continuation() { // from class: v43
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return w43.lambda$submitTaskOnSuccess$5(successContinuation, task);
                }
            });
            this.c = cz8Var;
        }
        return cz8Var;
    }

    @vn1
    public Task<Void> submit(final Runnable runnable) {
        Task taskContinueWithTask;
        synchronized (this.b) {
            taskContinueWithTask = this.c.continueWithTask(this.a, new Continuation() { // from class: p43
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return w43.lambda$submit$1(runnable, task);
                }
            });
            this.c = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    @vn1
    public <T, R> Task<R> submitTask(final Callable<Task<T>> callable, Continuation<T, Task<R>> continuation) {
        cz8 cz8Var;
        synchronized (this.b) {
            cz8Var = (Task<R>) this.c.continueWithTask(this.a, new Continuation() { // from class: t43
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return w43.lambda$submitTask$3(callable, task);
                }
            }).continueWithTask(this.a, continuation);
            this.c = cz8Var;
        }
        return cz8Var;
    }
}
