package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@kp4
public final class np6 extends f17 {

    /* JADX INFO: Add missing generic type declarations: [O] */
    public class a<O> implements Future<O> {
        public final /* synthetic */ Future a;
        public final /* synthetic */ bn6 b;

        public a(final Future val$input, final bn6 val$function) {
            this.a = val$input;
            this.b = val$function;
        }

        private O applyTransformation(I i) throws ExecutionException {
            try {
                return (O) this.b.apply(i);
            } catch (Throwable th) {
                throw new ExecutionException(th);
            }
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean mayInterruptIfRunning) {
            return this.a.cancel(mayInterruptIfRunning);
        }

        @Override // java.util.concurrent.Future
        public O get() throws ExecutionException, InterruptedException {
            return applyTransformation(this.a.get());
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.a.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.a.isDone();
        }

        @Override // java.util.concurrent.Future
        public O get(long timeout, TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
            return applyTransformation(this.a.get(timeout, unit));
        }
    }

    public static final class b<V> implements Runnable {
        public final Future<V> a;
        public final to6<? super V> b;

        public b(Future<V> future, to6<? super V> callback) {
            this.a = future;
            this.b = callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thTryInternalFastPathGetFailure;
            Future<V> future = this.a;
            if ((future instanceof zx7) && (thTryInternalFastPathGetFailure = ay7.tryInternalFastPathGetFailure((zx7) future)) != null) {
                this.b.onFailure(thTryInternalFastPathGetFailure);
                return;
            }
            try {
                this.b.onSuccess(np6.getDone(this.a));
            } catch (ExecutionException e) {
                this.b.onFailure(e.getCause());
            } catch (Throwable th) {
                this.b.onFailure(th);
            }
        }

        public String toString() {
            return tia.toStringHelper(this).addValue(this.b).toString();
        }
    }

    @d17
    public static final class c<V> {
        public final boolean a;
        public final qk7<lx8<? extends V>> b;

        public class a implements Callable<Void> {
            public final /* synthetic */ Runnable a;
            public final /* synthetic */ c b;

            public a(final c this$0, final Runnable val$combiner) {
                this.a = val$combiner;
                this.b = this$0;
            }

            @Override // java.util.concurrent.Callable
            @tv1
            public Void call() throws Exception {
                this.a.run();
                return null;
            }
        }

        public /* synthetic */ c(boolean z, qk7 qk7Var, a aVar) {
            this(z, qk7Var);
        }

        public <C> lx8<C> call(Callable<C> combiner, Executor executor) {
            return new pb2(this.b, this.a, executor, combiner);
        }

        public <C> lx8<C> callAsync(g90<C> combiner, Executor executor) {
            return new pb2(this.b, this.a, executor, combiner);
        }

        public lx8<?> run(final Runnable combiner, Executor executor) {
            return call(new a(this, combiner), executor);
        }

        private c(boolean allMustSucceed, qk7<lx8<? extends V>> futures) {
            this.a = allMustSucceed;
            this.b = futures;
        }
    }

    public static final class d<T> extends q1<T> {

        @tv1
        public e<T> F;

        public /* synthetic */ d(e eVar, a aVar) {
            this(eVar);
        }

        @Override // defpackage.q1, java.util.concurrent.Future
        public boolean cancel(boolean interruptIfRunning) {
            e<T> eVar = this.F;
            if (!super.cancel(interruptIfRunning)) {
                return false;
            }
            Objects.requireNonNull(eVar);
            eVar.recordOutputCancellation(interruptIfRunning);
            return true;
        }

        @Override // defpackage.q1
        public void k() {
            this.F = null;
        }

        @Override // defpackage.q1
        @tv1
        public String n() {
            e<T> eVar = this.F;
            if (eVar == null) {
                return null;
            }
            return "inputCount=[" + eVar.d.length + "], remaining=[" + eVar.c.get() + "]";
        }

        private d(e<T> state) {
            this.F = state;
        }
    }

    public static final class e<T> {
        public boolean a;
        public boolean b;
        public final AtomicInteger c;
        public final lx8<? extends T>[] d;
        public volatile int e;

        public /* synthetic */ e(lx8[] lx8VarArr, a aVar) {
            this(lx8VarArr);
        }

        public static /* synthetic */ void d(e eVar, qk7 qk7Var, int i) {
            eVar.recordInputCompletion(qk7Var, i);
        }

        private void recordCompletion() {
            if (this.c.decrementAndGet() == 0 && this.a) {
                for (lx8<? extends T> lx8Var : this.d) {
                    if (lx8Var != null) {
                        lx8Var.cancel(this.b);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void recordInputCompletion(qk7<q1<T>> delegates, int inputFutureIndex) {
            lx8<? extends T> lx8Var = this.d[inputFutureIndex];
            Objects.requireNonNull(lx8Var);
            lx8<? extends T> lx8Var2 = lx8Var;
            this.d[inputFutureIndex] = null;
            for (int i = this.e; i < delegates.size(); i++) {
                if (delegates.get(i).setFuture(lx8Var2)) {
                    recordCompletion();
                    this.e = i + 1;
                    return;
                }
            }
            this.e = delegates.size();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void recordOutputCancellation(boolean interruptIfRunning) {
            this.a = true;
            if (!interruptIfRunning) {
                this.b = false;
            }
            recordCompletion();
        }

        private e(lx8<? extends T>[] inputFutures) {
            this.a = false;
            this.b = true;
            this.e = 0;
            this.d = inputFutures;
            this.c = new AtomicInteger(inputFutures.length);
        }
    }

    public static final class f<V> extends q1.j<V> implements Runnable {

        @tv1
        @jm8
        public lx8<V> F;

        public f(final lx8<V> delegate) {
            this.F = delegate;
        }

        @Override // defpackage.q1
        public void k() {
            this.F = null;
        }

        @Override // defpackage.q1
        @tv1
        public String n() {
            lx8<V> lx8Var = this.F;
            if (lx8Var == null) {
                return null;
            }
            return "delegate=[" + lx8Var + "]";
        }

        @Override // java.lang.Runnable
        public void run() {
            lx8<V> lx8Var = this.F;
            if (lx8Var != null) {
                setFuture(lx8Var);
            }
        }
    }

    private np6() {
    }

    public static <V> void addCallback(final lx8<V> future, final to6<? super V> callback, Executor executor) {
        bqc.checkNotNull(callback);
        future.addListener(new b(future, callback), executor);
    }

    @SafeVarargs
    public static <V> lx8<List<V>> allAsList(lx8<? extends V>... futures) {
        return new d82.a(qk7.copyOf(futures), true);
    }

    @n1c.a("AVAILABLE but requires exceptionType to be Throwable.class")
    @i48
    public static <V, X extends Throwable> lx8<V> catching(lx8<? extends V> input, Class<X> exceptionType, bn6<? super X, ? extends V> fallback, Executor executor) {
        return o0.p(input, exceptionType, fallback, executor);
    }

    @n1c.a("AVAILABLE but requires exceptionType to be Throwable.class")
    @i48
    public static <V, X extends Throwable> lx8<V> catchingAsync(lx8<? extends V> input, Class<X> exceptionType, q90<? super X, ? extends V> fallback, Executor executor) {
        return o0.q(input, exceptionType, fallback, executor);
    }

    @vn1
    @g17
    @i48
    @hzb
    public static <V, X extends Exception> V getChecked(Future<V> future, Class<X> cls) throws Exception {
        return (V) rp6.f(future, cls);
    }

    @vn1
    @hzb
    public static <V> V getDone(Future<V> future) throws ExecutionException {
        bqc.checkState(future.isDone(), "Future was expected to be done: %s", future);
        return (V) o1h.getUninterruptibly(future);
    }

    @vn1
    @hzb
    public static <V> V getUnchecked(Future<V> future) {
        bqc.checkNotNull(future);
        try {
            return (V) o1h.getUninterruptibly(future);
        } catch (ExecutionException e2) {
            wrapAndThrowUnchecked(e2.getCause());
            throw new AssertionError();
        }
    }

    private static <T> lx8<? extends T>[] gwtCompatibleToArray(Iterable<? extends lx8<? extends T>> futures) {
        return (lx8[]) (futures instanceof Collection ? (Collection) futures : qk7.copyOf(futures)).toArray(new lx8[0]);
    }

    public static <V> lx8<V> immediateCancelledFuture() {
        vj7.a<Object> aVar = vj7.a.F;
        return aVar != null ? aVar : new vj7.a();
    }

    public static <V> lx8<V> immediateFailedFuture(Throwable throwable) {
        bqc.checkNotNull(throwable);
        return new vj7.b(throwable);
    }

    public static <V> lx8<V> immediateFuture(@hzb V v) {
        return v == null ? (lx8<V>) vj7.b : new vj7(v);
    }

    public static lx8<Void> immediateVoidFuture() {
        return vj7.b;
    }

    public static <T> qk7<lx8<T>> inCompletionOrder(Iterable<? extends lx8<? extends T>> futures) {
        lx8[] lx8VarArrGwtCompatibleToArray = gwtCompatibleToArray(futures);
        a aVar = null;
        final e eVar = new e(lx8VarArrGwtCompatibleToArray, aVar);
        qk7.a aVarBuilderWithExpectedSize = qk7.builderWithExpectedSize(lx8VarArrGwtCompatibleToArray.length);
        for (int i = 0; i < lx8VarArrGwtCompatibleToArray.length; i++) {
            aVarBuilderWithExpectedSize.add(new d(eVar, aVar));
        }
        final qk7<lx8<T>> qk7VarBuild = aVarBuilderWithExpectedSize.build();
        for (final int i2 = 0; i2 < lx8VarArrGwtCompatibleToArray.length; i2++) {
            lx8VarArrGwtCompatibleToArray[i2].addListener(new Runnable() { // from class: lp6
                @Override // java.lang.Runnable
                public final void run() {
                    np6.e.d(eVar, qk7VarBuild, i2);
                }
            }, sia.directExecutor());
        }
        return qk7VarBuild;
    }

    @g17
    @i48
    public static <I, O> Future<O> lazyTransform(final Future<I> input, final bn6<? super I, ? extends O> function) {
        bqc.checkNotNull(input);
        bqc.checkNotNull(function);
        return new a(input, function);
    }

    public static <V> lx8<V> nonCancellationPropagating(lx8<V> future) {
        if (future.isDone()) {
            return future;
        }
        f fVar = new f(future);
        future.addListener(fVar, sia.directExecutor());
        return fVar;
    }

    @g17
    @i48
    public static <O> lx8<O> scheduleAsync(g90<O> callable, long delay, TimeUnit timeUnit, ScheduledExecutorService executorService) {
        rsg rsgVarP = rsg.p(callable);
        final ScheduledFuture<?> scheduledFutureSchedule = executorService.schedule(rsgVarP, delay, timeUnit);
        rsgVarP.addListener(new Runnable() { // from class: mp6
            @Override // java.lang.Runnable
            public final void run() {
                scheduledFutureSchedule.cancel(false);
            }
        }, sia.directExecutor());
        return rsgVarP;
    }

    public static <O> lx8<O> submit(Callable<O> callable, Executor executor) {
        rsg rsgVarR = rsg.r(callable);
        executor.execute(rsgVarR);
        return rsgVarR;
    }

    public static <O> lx8<O> submitAsync(g90<O> callable, Executor executor) {
        rsg rsgVarP = rsg.p(callable);
        executor.execute(rsgVarP);
        return rsgVarP;
    }

    @SafeVarargs
    public static <V> lx8<List<V>> successfulAsList(lx8<? extends V>... futures) {
        return new d82.a(qk7.copyOf(futures), false);
    }

    public static <I, O> lx8<O> transform(lx8<I> input, bn6<? super I, ? extends O> function, Executor executor) {
        return n5.p(input, function, executor);
    }

    public static <I, O> lx8<O> transformAsync(lx8<I> input, q90<? super I, ? extends O> function, Executor executor) {
        return n5.q(input, function, executor);
    }

    @SafeVarargs
    public static <V> c<V> whenAllComplete(lx8<? extends V>... futures) {
        return new c<>(false, qk7.copyOf(futures), null);
    }

    @SafeVarargs
    public static <V> c<V> whenAllSucceed(lx8<? extends V>... futures) {
        return new c<>(true, qk7.copyOf(futures), null);
    }

    @g17
    @i48
    public static <V> lx8<V> withTimeout(lx8<V> delegate, long time, TimeUnit unit, ScheduledExecutorService scheduledExecutor) {
        return delegate.isDone() ? delegate : ocg.s(delegate, time, unit, scheduledExecutor);
    }

    private static void wrapAndThrowUnchecked(Throwable cause) {
        if (!(cause instanceof Error)) {
            throw new h0h(cause);
        }
        throw new b05((Error) cause);
    }

    @vn1
    @g17
    @i48
    @hzb
    public static <V, X extends Exception> V getChecked(Future<V> future, Class<X> cls, long j, TimeUnit timeUnit) throws Exception {
        return (V) rp6.g(future, cls, j, timeUnit);
    }

    public static <V> lx8<List<V>> successfulAsList(Iterable<? extends lx8<? extends V>> futures) {
        return new d82.a(qk7.copyOf(futures), false);
    }

    public static <V> c<V> whenAllComplete(Iterable<? extends lx8<? extends V>> futures) {
        return new c<>(false, qk7.copyOf(futures), null);
    }

    public static <V> c<V> whenAllSucceed(Iterable<? extends lx8<? extends V>> futures) {
        return new c<>(true, qk7.copyOf(futures), null);
    }

    public static <V> lx8<List<V>> allAsList(Iterable<? extends lx8<? extends V>> futures) {
        return new d82.a(qk7.copyOf(futures), true);
    }

    public static lx8<Void> submit(Runnable runnable, Executor executor) {
        rsg rsgVarQ = rsg.q(runnable, null);
        executor.execute(rsgVarQ);
        return rsgVarQ;
    }
}
