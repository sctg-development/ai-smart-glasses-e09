package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ExecutionException;
import java.util.function.BiFunction;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nFuture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Future.kt\nkotlinx/coroutines/future/FutureKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,208:1\n1#2:209\n351#3,11:210\n*S KotlinDebug\n*F\n+ 1 Future.kt\nkotlinx/coroutines/future/FutureKt\n*L\n168#1:210,11\n*E\n"})
public final class bp6 {

    public static final class a implements gm6<Throwable, u1h> {
        public final /* synthetic */ CompletableFuture<T> a;
        public final /* synthetic */ wy2<T> b;

        public a(CompletableFuture<T> completableFuture, wy2<T> wy2Var) {
            this.a = completableFuture;
            this.b = wy2Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            this.a.cancel(false);
            this.b.cont = null;
        }
    }

    public static final class b implements wm6 {
        public final /* synthetic */ s68 a;

        public b(s68 s68Var) {
            this.a = s68Var;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(obj, (Throwable) obj2);
            return u1h.a;
        }

        public final void invoke(Object obj, Throwable th) {
            s68 s68Var = this.a;
            CancellationException CancellationException = null;
            if (th != null) {
                CancellationException = th instanceof CancellationException ? (CancellationException) th : null;
                if (CancellationException == null) {
                    CancellationException = pz4.CancellationException("CompletableFuture was completed exceptionally", th);
                }
            }
            s68Var.cancel(CancellationException);
        }
    }

    @dza
    public static final <T> CompletableFuture<T> asCompletableFuture(@dza final bw3<? extends T> bw3Var) {
        final CompletableFuture<T> completableFuture = new CompletableFuture<>();
        setupCancellation(bw3Var, completableFuture);
        bw3Var.invokeOnCompletion(new gm6() { // from class: wo6
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return bp6.asCompletableFuture$lambda$1(completableFuture, bw3Var, (Throwable) obj);
            }
        });
        return completableFuture;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h asCompletableFuture$lambda$1(CompletableFuture completableFuture, bw3 bw3Var, Throwable th) {
        try {
            completableFuture.complete(bw3Var.getCompleted());
        } catch (Throwable th2) {
            completableFuture.completeExceptionally(th2);
        }
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h asCompletableFuture$lambda$2(CompletableFuture completableFuture, Throwable th) {
        if (th == null) {
            completableFuture.complete(u1h.a);
        } else {
            completableFuture.completeExceptionally(th);
        }
        return u1h.a;
    }

    @dza
    public static final <T> bw3<T> asDeferred(@dza CompletionStage<T> completionStage) {
        Throwable cause;
        CompletableFuture<T> completableFuture = completionStage.toCompletableFuture();
        if (!completableFuture.isDone()) {
            final ff2 ff2VarCompletableDeferred$default = hf2.CompletableDeferred$default(null, 1, null);
            final wm6 wm6Var = new wm6() { // from class: xo6
                @Override // defpackage.wm6
                public final Object invoke(Object obj, Object obj2) {
                    return bp6.asDeferred$lambda$5(ff2VarCompletableDeferred$default, obj, (Throwable) obj2);
                }
            };
            completionStage.handle(new BiFunction() { // from class: yo6
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return wm6Var.invoke(obj, (Throwable) obj2);
                }
            });
            z68.invokeOnCompletion$default(ff2VarCompletableDeferred$default, false, new zn1(completableFuture), 1, null);
            return ff2VarCompletableDeferred$default;
        }
        try {
            return hf2.CompletableDeferred(completableFuture.get());
        } catch (Throwable th) {
            th = th;
            ExecutionException executionException = th instanceof ExecutionException ? (ExecutionException) th : null;
            if (executionException != null && (cause = executionException.getCause()) != null) {
                th = cause;
            }
            ff2 ff2VarCompletableDeferred$default2 = hf2.CompletableDeferred$default(null, 1, null);
            ff2VarCompletableDeferred$default2.completeExceptionally(th);
            return ff2VarCompletableDeferred$default2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object asDeferred$lambda$5(ff2 ff2Var, Object obj, Throwable th) {
        boolean zCompleteExceptionally;
        Throwable cause;
        try {
            if (th == null) {
                zCompleteExceptionally = ff2Var.complete(obj);
            } else {
                CompletionException completionException = th instanceof CompletionException ? (CompletionException) th : null;
                if (completionException != null && (cause = completionException.getCause()) != null) {
                    th = cause;
                }
                zCompleteExceptionally = ff2Var.completeExceptionally(th);
            }
            return Boolean.valueOf(zCompleteExceptionally);
        } catch (Throwable th2) {
            k13.handleCoroutineException(tr4.a, th2);
            return u1h.a;
        }
    }

    @k1b
    public static final <T> Object await(@dza CompletionStage<T> completionStage, @dza uy2<? super T> uy2Var) throws Throwable {
        CompletableFuture<T> completableFuture = completionStage.toCompletableFuture();
        if (completableFuture.isDone()) {
            try {
                return completableFuture.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                throw cause;
            }
        }
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        wy2 wy2Var = new wy2(mo1Var);
        completionStage.handle(wy2Var);
        mo1Var.invokeOnCancellation(new a(completableFuture, wy2Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    @dza
    public static final <T> CompletableFuture<T> future(@dza r13 r13Var, @dza y03 y03Var, @dza v13 v13Var, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var) {
        if (v13Var.isLazy()) {
            throw new IllegalArgumentException((v13Var + " start is not supported").toString());
        }
        y03 y03VarNewCoroutineContext = d13.newCoroutineContext(r13Var, y03Var);
        CompletableFuture<T> completableFuture = new CompletableFuture<>();
        qg2 qg2Var = new qg2(y03VarNewCoroutineContext, completableFuture);
        completableFuture.handle((BiFunction) qg2Var);
        qg2Var.start(v13Var, qg2Var, wm6Var);
        return completableFuture;
    }

    public static /* synthetic */ CompletableFuture future$default(r13 r13Var, y03 y03Var, v13 v13Var, wm6 wm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            y03Var = tr4.a;
        }
        if ((i & 2) != 0) {
            v13Var = v13.DEFAULT;
        }
        return future(r13Var, y03Var, v13Var, wm6Var);
    }

    private static final void setupCancellation(s68 s68Var, CompletableFuture<?> completableFuture) {
        final b bVar = new b(s68Var);
        completableFuture.handle(new BiFunction() { // from class: ap6
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return bp6.setupCancellation$lambda$3(bVar, obj, (Throwable) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h setupCancellation$lambda$3(wm6 wm6Var, Object obj, Throwable th) {
        return (u1h) wm6Var.invoke(obj, th);
    }

    @dza
    public static final CompletableFuture<u1h> asCompletableFuture(@dza s68 s68Var) {
        final CompletableFuture<u1h> completableFuture = new CompletableFuture<>();
        setupCancellation(s68Var, completableFuture);
        s68Var.invokeOnCompletion(new gm6() { // from class: zo6
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return bp6.asCompletableFuture$lambda$2(completableFuture, (Throwable) obj);
            }
        });
        return completableFuture;
    }
}
