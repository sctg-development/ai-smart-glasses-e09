package defpackage;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
public final class fv8 {

    @si3(c = "kotlinx.coroutines.flow.LintKt$retry$1", f = "Lint.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<Throwable, uy2<? super Boolean>, Object> {
        public int a;

        public a(uy2<? super a> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return new a(uy2Var);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return fb1.boxBoolean(true);
        }

        @Override // defpackage.wm6
        public final Object invoke(Throwable th, uy2<? super Boolean> uy2Var) {
            return ((a) create(th, uy2Var)).invokeSuspend(u1h.a);
        }
    }

    public static /* synthetic */ iu5 a(tqe tqeVar, long j, wm6 wm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j = Long.MAX_VALUE;
        }
        if ((i & 2) != 0) {
            wm6Var = new a(null);
        }
        t08.checkNotNull(tqeVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.retry>");
        return mv5.retry(tqeVar, j, wm6Var);
    }

    @qz3(level = uz3.ERROR, message = "cancel() is resolved into the extension of outer CoroutineScope which is likely to be an error.Use currentCoroutineContext().cancel() instead or specify the receiver of cancel() explicitly", replaceWith = @bkd(expression = "currentCoroutineContext().cancel(cause)", imports = {}))
    public static final void cancel(@dza dv5<?> dv5Var, @k1b CancellationException cancellationException) {
        mv5.noImpl();
        throw new bg8();
    }

    public static /* synthetic */ void cancel$default(dv5 dv5Var, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        cancel(dv5Var, cancellationException);
    }

    @qz3(level = uz3.ERROR, message = "Applying 'cancellable' to a SharedFlow has no effect. See the SharedFlow documentation on Operator Fusion.", replaceWith = @bkd(expression = "this", imports = {}))
    @dza
    public static final <T> iu5<T> cancellable(@dza tqe<? extends T> tqeVar) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.WARNING, message = "SharedFlow never completes, so this operator typically has not effect, it can only catch exceptions from 'onSubscribe' operator", replaceWith = @bkd(expression = "this", imports = {}))
    @bq7
    /* JADX INFO: renamed from: catch, reason: not valid java name */
    private static final <T> iu5<T> m1909catch(tqe<? extends T> tqeVar, an6<? super dv5<? super T>, ? super Throwable, ? super uy2<? super u1h>, ? extends Object> an6Var) {
        t08.checkNotNull(tqeVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.catch>");
        return mv5.m3309catch(tqeVar, an6Var);
    }

    @qz3(level = uz3.ERROR, message = "Applying 'conflate' to StateFlow has no effect. See the StateFlow documentation on Operator Fusion.", replaceWith = @bkd(expression = "this", imports = {}))
    @dza
    public static final <T> iu5<T> conflate(@dza eff<? extends T> effVar) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.WARNING, message = "SharedFlow never completes, so this terminal operation never completes.")
    @bq7
    private static final <T> Object count(tqe<? extends T> tqeVar, uy2<? super Integer> uy2Var) {
        t08.checkNotNull(tqeVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.count>");
        wp7.mark(0);
        Object objCount = mv5.count(tqeVar, uy2Var);
        wp7.mark(1);
        return objCount;
    }

    @qz3(level = uz3.ERROR, message = "Applying 'distinctUntilChanged' to StateFlow has no effect. See the StateFlow documentation on Operator Fusion.", replaceWith = @bkd(expression = "this", imports = {}))
    @dza
    public static final <T> iu5<T> distinctUntilChanged(@dza eff<? extends T> effVar) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Applying 'flowOn' to SharedFlow has no effect. See the SharedFlow documentation on Operator Fusion.", replaceWith = @bkd(expression = "this", imports = {}))
    @dza
    public static final <T> iu5<T> flowOn(@dza tqe<? extends T> tqeVar, @dza y03 y03Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @dza
    public static final y03 getCoroutineContext(@dza dv5<?> dv5Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "coroutineContext is resolved into the property of outer CoroutineScope which is likely to be an error.Use currentCoroutineContext() instead or specify the receiver of coroutineContext explicitly", replaceWith = @bkd(expression = "currentCoroutineContext()", imports = {}))
    public static /* synthetic */ void getCoroutineContext$annotations(dv5 dv5Var) {
    }

    public static final boolean isActive(@dza dv5<?> dv5Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "isActive is resolved into the extension of outer CoroutineScope which is likely to be an error.Use currentCoroutineContext().isActive or cancellable() operator instead or specify the receiver of isActive explicitly. Additionally, flow {} builder emissions are cancellable by default.", replaceWith = @bkd(expression = "currentCoroutineContext().isActive", imports = {}))
    public static /* synthetic */ void isActive$annotations(dv5 dv5Var) {
    }

    @qz3(level = uz3.WARNING, message = "SharedFlow never completes, so this operator has no effect.", replaceWith = @bkd(expression = "this", imports = {}))
    @bq7
    private static final <T> iu5<T> retry(tqe<? extends T> tqeVar, long j, wm6<? super Throwable, ? super uy2<? super Boolean>, ? extends Object> wm6Var) {
        t08.checkNotNull(tqeVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.retry>");
        return mv5.retry(tqeVar, j, wm6Var);
    }

    @qz3(level = uz3.WARNING, message = "SharedFlow never completes, so this operator has no effect.", replaceWith = @bkd(expression = "this", imports = {}))
    @bq7
    private static final <T> iu5<T> retryWhen(tqe<? extends T> tqeVar, en6<? super dv5<? super T>, ? super Throwable, ? super Long, ? super uy2<? super Boolean>, ? extends Object> en6Var) {
        t08.checkNotNull(tqeVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.retryWhen>");
        return mv5.retryWhen(tqeVar, en6Var);
    }

    @qz3(level = uz3.WARNING, message = "SharedFlow never completes, so this terminal operation never completes.")
    @bq7
    private static final <T> Object toList(tqe<? extends T> tqeVar, uy2<? super List<? extends T>> uy2Var) {
        t08.checkNotNull(tqeVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.toList>");
        wp7.mark(0);
        Object list$default = qv5.toList$default(tqeVar, null, uy2Var, 1, null);
        wp7.mark(1);
        return list$default;
    }

    @qz3(level = uz3.WARNING, message = "SharedFlow never completes, so this terminal operation never completes.")
    @bq7
    private static final <T> Object toSet(tqe<? extends T> tqeVar, uy2<? super Set<? extends T>> uy2Var) {
        t08.checkNotNull(tqeVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.toSet>");
        wp7.mark(0);
        Object set$default = qv5.toSet$default(tqeVar, null, uy2Var, 1, null);
        wp7.mark(1);
        return set$default;
    }

    @bq7
    private static final <T> Object toList(tqe<? extends T> tqeVar, List<T> list, uy2<?> uy2Var) {
        t08.checkNotNull(tqeVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.toList>");
        wp7.mark(0);
        mv5.toList(tqeVar, list, uy2Var);
        wp7.mark(1);
        throw new IllegalStateException("this code is supposed to be unreachable");
    }

    @bq7
    private static final <T> Object toSet(tqe<? extends T> tqeVar, Set<T> set, uy2<?> uy2Var) {
        t08.checkNotNull(tqeVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.toSet>");
        wp7.mark(0);
        mv5.toSet(tqeVar, set, uy2Var);
        wp7.mark(1);
        throw new IllegalStateException("this code is supposed to be unreachable");
    }
}
