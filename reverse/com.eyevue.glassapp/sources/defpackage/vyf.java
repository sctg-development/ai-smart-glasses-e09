package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nTasks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tasks.kt\nkotlinx/coroutines/tasks/TasksKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,164:1\n351#2,11:165\n*S KotlinDebug\n*F\n+ 1 Tasks.kt\nkotlinx/coroutines/tasks/TasksKt\n*L\n136#1:165,11\n*E\n"})
public final class vyf {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements bw3<T> {
        public final /* synthetic */ ff2<T> a;

        public a(ff2<T> ff2Var) {
            this.a = ff2Var;
        }

        @Override // defpackage.s68
        @sx7
        public sw1 attachChild(uw1 uw1Var) {
            return this.a.attachChild(uw1Var);
        }

        @Override // defpackage.bw3
        public Object await(uy2<? super T> uy2Var) {
            return this.a.await(uy2Var);
        }

        @Override // defpackage.s68
        @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
        public /* synthetic */ void cancel() {
            this.a.cancel();
        }

        @Override // y03.b, defpackage.y03
        public <R> R fold(R r, wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
            return (R) this.a.fold(r, wm6Var);
        }

        @Override // y03.b, defpackage.y03
        public <E extends y03.b> E get(y03.c<E> cVar) {
            return (E) this.a.get(cVar);
        }

        @Override // defpackage.s68
        @sx7
        public CancellationException getCancellationException() {
            return this.a.getCancellationException();
        }

        @Override // defpackage.s68
        public yfe<s68> getChildren() {
            return this.a.getChildren();
        }

        @Override // defpackage.bw3
        @q55
        public T getCompleted() {
            return this.a.getCompleted();
        }

        @Override // defpackage.bw3
        @q55
        public Throwable getCompletionExceptionOrNull() {
            return this.a.getCompletionExceptionOrNull();
        }

        @Override // y03.b
        public y03.c<?> getKey() {
            return this.a.getKey();
        }

        @Override // defpackage.bw3
        public ice<T> getOnAwait() {
            return this.a.getOnAwait();
        }

        @Override // defpackage.s68
        public gce getOnJoin() {
            return this.a.getOnJoin();
        }

        @Override // defpackage.s68
        public s68 getParent() {
            return this.a.getParent();
        }

        @Override // defpackage.s68
        public b94 invokeOnCompletion(gm6<? super Throwable, u1h> gm6Var) {
            return this.a.invokeOnCompletion(gm6Var);
        }

        @Override // defpackage.s68
        public boolean isActive() {
            return this.a.isActive();
        }

        @Override // defpackage.s68
        public boolean isCancelled() {
            return this.a.isCancelled();
        }

        @Override // defpackage.s68
        public boolean isCompleted() {
            return this.a.isCompleted();
        }

        @Override // defpackage.s68
        public Object join(uy2<? super u1h> uy2Var) {
            return this.a.join(uy2Var);
        }

        @Override // y03.b, defpackage.y03
        public y03 minusKey(y03.c<?> cVar) {
            return this.a.minusKey(cVar);
        }

        @Override // defpackage.y03
        public y03 plus(y03 y03Var) {
            return this.a.plus(y03Var);
        }

        @Override // defpackage.s68
        public boolean start() {
            return this.a.start();
        }

        @Override // defpackage.s68
        public void cancel(CancellationException cancellationException) {
            this.a.cancel(cancellationException);
        }

        @Override // defpackage.s68
        @sx7
        public b94 invokeOnCompletion(boolean z, boolean z2, gm6<? super Throwable, u1h> gm6Var) {
            return this.a.invokeOnCompletion(z, z2, gm6Var);
        }

        @Override // defpackage.s68
        @qz3(level = uz3.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        public s68 plus(s68 s68Var) {
            return this.a.plus(s68Var);
        }

        @Override // defpackage.s68
        @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
        public /* synthetic */ boolean cancel(Throwable th) {
            return this.a.cancel(th);
        }
    }

    public static final class b<TResult> implements OnCompleteListener {
        public final /* synthetic */ ko1<T> a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ko1<? super T> ko1Var) {
            this.a = ko1Var;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public final void onComplete(Task<T> task) {
            Exception exception = task.getException();
            if (exception != null) {
                uy2 uy2Var = this.a;
                lpd.a aVar = lpd.b;
                uy2Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(exception)));
            } else {
                if (task.isCanceled()) {
                    ko1.a.cancel$default(this.a, null, 1, null);
                    return;
                }
                uy2 uy2Var2 = this.a;
                lpd.a aVar2 = lpd.b;
                uy2Var2.resumeWith(lpd.m3125constructorimpl(task.getResult()));
            }
        }
    }

    public static final class c implements gm6<Throwable, u1h> {
        public final /* synthetic */ CancellationTokenSource a;

        public c(CancellationTokenSource cancellationTokenSource) {
            this.a = cancellationTokenSource;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            this.a.cancel();
        }
    }

    @dza
    public static final <T> bw3<T> asDeferred(@dza Task<T> task) {
        return asDeferredImpl(task, null);
    }

    private static final <T> bw3<T> asDeferredImpl(Task<T> task, final CancellationTokenSource cancellationTokenSource) {
        final ff2 ff2VarCompletableDeferred$default = hf2.CompletableDeferred$default(null, 1, null);
        if (task.isComplete()) {
            Exception exception = task.getException();
            if (exception != null) {
                ff2VarCompletableDeferred$default.completeExceptionally(exception);
            } else if (task.isCanceled()) {
                s68.a.cancel$default((s68) ff2VarCompletableDeferred$default, (CancellationException) null, 1, (Object) null);
            } else {
                ff2VarCompletableDeferred$default.complete(task.getResult());
            }
        } else {
            task.addOnCompleteListener(i64.a, new OnCompleteListener() { // from class: syf
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task2) {
                    vyf.asDeferredImpl$lambda$1(ff2VarCompletableDeferred$default, task2);
                }
            });
        }
        if (cancellationTokenSource != null) {
            ff2VarCompletableDeferred$default.invokeOnCompletion(new gm6() { // from class: tyf
                @Override // defpackage.gm6
                public final Object invoke(Object obj) {
                    return vyf.asDeferredImpl$lambda$2(cancellationTokenSource, (Throwable) obj);
                }
            });
        }
        return new a(ff2VarCompletableDeferred$default);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void asDeferredImpl$lambda$1(ff2 ff2Var, Task task) {
        Exception exception = task.getException();
        if (exception != null) {
            ff2Var.completeExceptionally(exception);
        } else if (task.isCanceled()) {
            s68.a.cancel$default((s68) ff2Var, (CancellationException) null, 1, (Object) null);
        } else {
            ff2Var.complete(task.getResult());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h asDeferredImpl$lambda$2(CancellationTokenSource cancellationTokenSource, Throwable th) {
        cancellationTokenSource.cancel();
        return u1h.a;
    }

    @dza
    public static final <T> Task<T> asTask(@dza final bw3<? extends T> bw3Var) {
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        bw3Var.invokeOnCompletion(new gm6() { // from class: uyf
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return vyf.asTask$lambda$0(cancellationTokenSource, bw3Var, taskCompletionSource, (Throwable) obj);
            }
        });
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h asTask$lambda$0(CancellationTokenSource cancellationTokenSource, bw3 bw3Var, TaskCompletionSource taskCompletionSource, Throwable th) {
        if (th instanceof CancellationException) {
            cancellationTokenSource.cancel();
            return u1h.a;
        }
        Throwable completionExceptionOrNull = bw3Var.getCompletionExceptionOrNull();
        if (completionExceptionOrNull == null) {
            taskCompletionSource.setResult(bw3Var.getCompleted());
        } else {
            Exception runtimeExecutionException = completionExceptionOrNull instanceof Exception ? (Exception) completionExceptionOrNull : null;
            if (runtimeExecutionException == null) {
                runtimeExecutionException = new RuntimeExecutionException(completionExceptionOrNull);
            }
            taskCompletionSource.setException(runtimeExecutionException);
        }
        return u1h.a;
    }

    @k1b
    public static final <T> Object await(@dza Task<T> task, @dza uy2<? super T> uy2Var) {
        return awaitImpl(task, null, uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Object awaitImpl(Task<T> task, CancellationTokenSource cancellationTokenSource, uy2<? super T> uy2Var) throws Exception {
        if (!task.isComplete()) {
            mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
            mo1Var.initCancellability();
            task.addOnCompleteListener(i64.a, new b(mo1Var));
            if (cancellationTokenSource != null) {
                mo1Var.invokeOnCancellation(new c(cancellationTokenSource));
            }
            Object result = mo1Var.getResult();
            if (result == w08.getCOROUTINE_SUSPENDED()) {
                zi3.probeCoroutineSuspended(uy2Var);
            }
            return result;
        }
        Exception exception = task.getException();
        if (exception != null) {
            throw exception;
        }
        if (!task.isCanceled()) {
            return task.getResult();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }

    @q55
    @dza
    public static final <T> bw3<T> asDeferred(@dza Task<T> task, @dza CancellationTokenSource cancellationTokenSource) {
        return asDeferredImpl(task, cancellationTokenSource);
    }

    @q55
    @k1b
    public static final <T> Object await(@dza Task<T> task, @dza CancellationTokenSource cancellationTokenSource, @dza uy2<? super T> uy2Var) {
        return awaitImpl(task, cancellationTokenSource, uy2Var);
    }
}
