package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ie2 implements ai2 {
    @yv1
    @p6e("none")
    @hya
    public static ie2 amb(Iterable<? extends ai2> iterable) {
        d3b.requireNonNull(iterable, "sources is null");
        return exd.onAssembly(new je2(null, iterable));
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 ambArray(ai2... ai2VarArr) {
        d3b.requireNonNull(ai2VarArr, "sources is null");
        if (ai2VarArr.length == 0) {
            return complete();
        }
        return ai2VarArr.length == 1 ? wrap(ai2VarArr[0]) : exd.onAssembly(new je2(ai2VarArr, null));
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 complete() {
        return exd.onAssembly(vf2.a);
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 concat(Iterable<? extends ai2> iterable) {
        d3b.requireNonNull(iterable, "sources is null");
        return exd.onAssembly(new xe2(iterable));
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 concatArray(ai2... ai2VarArr) {
        d3b.requireNonNull(ai2VarArr, "sources is null");
        if (ai2VarArr.length == 0) {
            return complete();
        }
        return ai2VarArr.length == 1 ? wrap(ai2VarArr[0]) : exd.onAssembly(new ve2(ai2VarArr));
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 create(sh2 sh2Var) {
        d3b.requireNonNull(sh2Var, "source is null");
        return exd.onAssembly(new bf2(sh2Var));
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 defer(Callable<? extends ai2> callable) {
        d3b.requireNonNull(callable, "completableSupplier");
        return exd.onAssembly(new ef2(callable));
    }

    @yv1
    @p6e("none")
    @hya
    private ie2 doOnLifecycle(su2<? super p84> su2Var, su2<? super Throwable> su2Var2, j8 j8Var, j8 j8Var2, j8 j8Var3, j8 j8Var4) {
        d3b.requireNonNull(su2Var, "onSubscribe is null");
        d3b.requireNonNull(su2Var2, "onError is null");
        d3b.requireNonNull(j8Var, "onComplete is null");
        d3b.requireNonNull(j8Var2, "onTerminate is null");
        d3b.requireNonNull(j8Var3, "onAfterTerminate is null");
        d3b.requireNonNull(j8Var4, "onDispose is null");
        return exd.onAssembly(new vh2(this, su2Var, su2Var2, j8Var, j8Var2, j8Var3, j8Var4));
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 error(Callable<? extends Throwable> callable) {
        d3b.requireNonNull(callable, "errorSupplier is null");
        return exd.onAssembly(new zf2(callable));
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 fromAction(j8 j8Var) {
        d3b.requireNonNull(j8Var, "run is null");
        return exd.onAssembly(new bg2(j8Var));
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 fromCallable(Callable<?> callable) {
        d3b.requireNonNull(callable, "callable is null");
        return exd.onAssembly(new dg2(callable));
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 fromFuture(Future<?> future) {
        d3b.requireNonNull(future, "future is null");
        return fromAction(ho6.futureAction(future));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> ie2 fromMaybe(ow9<T> ow9Var) {
        d3b.requireNonNull(ow9Var, "maybe is null");
        return exd.onAssembly(new cv9(ow9Var));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> ie2 fromObservable(eeb<T> eebVar) {
        d3b.requireNonNull(eebVar, "observable is null");
        return exd.onAssembly(new fg2(eebVar));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public static <T> ie2 fromPublisher(p1d<T> p1dVar) {
        d3b.requireNonNull(p1dVar, "publisher is null");
        return exd.onAssembly(new hg2(p1dVar));
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 fromRunnable(Runnable runnable) {
        d3b.requireNonNull(runnable, "run is null");
        return exd.onAssembly(new kg2(runnable));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> ie2 fromSingle(o2f<T> o2fVar) {
        d3b.requireNonNull(o2fVar, "single is null");
        return exd.onAssembly(new lg2(o2fVar));
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 merge(Iterable<? extends ai2> iterable) {
        d3b.requireNonNull(iterable, "sources is null");
        return exd.onAssembly(new gh2(iterable));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    private static ie2 merge0(p1d<? extends ai2> p1dVar, int i, boolean z) {
        d3b.requireNonNull(p1dVar, "sources is null");
        d3b.verifyPositive(i, "maxConcurrency");
        return exd.onAssembly(new yg2(p1dVar, i, z));
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 mergeArray(ai2... ai2VarArr) {
        d3b.requireNonNull(ai2VarArr, "sources is null");
        if (ai2VarArr.length == 0) {
            return complete();
        }
        return ai2VarArr.length == 1 ? wrap(ai2VarArr[0]) : exd.onAssembly(new ah2(ai2VarArr));
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 mergeArrayDelayError(ai2... ai2VarArr) {
        d3b.requireNonNull(ai2VarArr, "sources is null");
        return exd.onAssembly(new dh2(ai2VarArr));
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 mergeDelayError(Iterable<? extends ai2> iterable) {
        d3b.requireNonNull(iterable, "sources is null");
        return exd.onAssembly(new fh2(iterable));
    }

    @yv1
    @p6e("none")
    public static ie2 never() {
        return exd.onAssembly(jh2.a);
    }

    @yv1
    @p6e("custom")
    @hya
    private ie2 timeout0(long j, TimeUnit timeUnit, d6e d6eVar, ai2 ai2Var) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new hi2(this, j, timeUnit, d6eVar, ai2Var));
    }

    @yv1
    @p6e("io.reactivex:computation")
    public static ie2 timer(long j, TimeUnit timeUnit) {
        return timer(j, timeUnit, v6e.computation());
    }

    private static NullPointerException toNpe(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 unsafeCreate(ai2 ai2Var) {
        d3b.requireNonNull(ai2Var, "source is null");
        if (ai2Var instanceof ie2) {
            throw new IllegalArgumentException("Use of unsafeCreate(Completable)!");
        }
        return exd.onAssembly(new pg2(ai2Var));
    }

    @yv1
    @p6e("none")
    public static <R> ie2 using(Callable<R> callable, fm6<? super R, ? extends ai2> fm6Var, su2<? super R> su2Var) {
        return using(callable, fm6Var, su2Var, true);
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 wrap(ai2 ai2Var) {
        d3b.requireNonNull(ai2Var, "source is null");
        return ai2Var instanceof ie2 ? exd.onAssembly((ie2) ai2Var) : exd.onAssembly(new pg2(ai2Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final ie2 ambWith(ai2 ai2Var) {
        d3b.requireNonNull(ai2Var, "other is null");
        return ambArray(this, ai2Var);
    }

    @yv1
    @p6e("none")
    @hya
    public final <T> Observable<T> andThen(eeb<T> eebVar) {
        d3b.requireNonNull(eebVar, "next is null");
        return exd.onAssembly(new ne2(this, eebVar));
    }

    @yv1
    @p6e("none")
    public final <R> R as(@hya af2<? extends R> af2Var) {
        return (R) ((af2) d3b.requireNonNull(af2Var, "converter is null")).apply(this);
    }

    @p6e("none")
    public final void blockingAwait() {
        f61 f61Var = new f61();
        subscribe(f61Var);
        f61Var.blockingGet();
    }

    @yv1
    @g1b
    @p6e("none")
    public final Throwable blockingGet() {
        f61 f61Var = new f61();
        subscribe(f61Var);
        return f61Var.blockingGetError();
    }

    @yv1
    @p6e("none")
    public final ie2 cache() {
        return exd.onAssembly(new re2(this));
    }

    @yv1
    @p6e("none")
    public final ie2 compose(si2 si2Var) {
        return wrap(((si2) d3b.requireNonNull(si2Var, "transformer is null")).apply(this));
    }

    @yv1
    @p6e("none")
    @hya
    public final ie2 concatWith(ai2 ai2Var) {
        d3b.requireNonNull(ai2Var, "other is null");
        return exd.onAssembly(new le2(this, ai2Var));
    }

    @yv1
    @p6e("io.reactivex:computation")
    public final ie2 delay(long j, TimeUnit timeUnit) {
        return delay(j, timeUnit, v6e.computation(), false);
    }

    @yv1
    @b55
    @p6e("io.reactivex:computation")
    public final ie2 delaySubscription(long j, TimeUnit timeUnit) {
        return delaySubscription(j, timeUnit, v6e.computation());
    }

    @yv1
    @p6e("none")
    public final ie2 doAfterTerminate(j8 j8Var) {
        su2<? super p84> su2VarEmptyConsumer = ho6.emptyConsumer();
        su2<? super Throwable> su2VarEmptyConsumer2 = ho6.emptyConsumer();
        j8 j8Var2 = ho6.c;
        return doOnLifecycle(su2VarEmptyConsumer, su2VarEmptyConsumer2, j8Var2, j8Var2, j8Var, j8Var2);
    }

    @yv1
    @p6e("none")
    @hya
    public final ie2 doFinally(j8 j8Var) {
        d3b.requireNonNull(j8Var, "onFinally is null");
        return exd.onAssembly(new of2(this, j8Var));
    }

    @yv1
    @p6e("none")
    public final ie2 doOnComplete(j8 j8Var) {
        su2<? super p84> su2VarEmptyConsumer = ho6.emptyConsumer();
        su2<? super Throwable> su2VarEmptyConsumer2 = ho6.emptyConsumer();
        j8 j8Var2 = ho6.c;
        return doOnLifecycle(su2VarEmptyConsumer, su2VarEmptyConsumer2, j8Var, j8Var2, j8Var2, j8Var2);
    }

    @yv1
    @p6e("none")
    public final ie2 doOnDispose(j8 j8Var) {
        su2<? super p84> su2VarEmptyConsumer = ho6.emptyConsumer();
        su2<? super Throwable> su2VarEmptyConsumer2 = ho6.emptyConsumer();
        j8 j8Var2 = ho6.c;
        return doOnLifecycle(su2VarEmptyConsumer, su2VarEmptyConsumer2, j8Var2, j8Var2, j8Var2, j8Var);
    }

    @yv1
    @p6e("none")
    public final ie2 doOnError(su2<? super Throwable> su2Var) {
        su2<? super p84> su2VarEmptyConsumer = ho6.emptyConsumer();
        j8 j8Var = ho6.c;
        return doOnLifecycle(su2VarEmptyConsumer, su2Var, j8Var, j8Var, j8Var, j8Var);
    }

    @yv1
    @p6e("none")
    @hya
    public final ie2 doOnEvent(su2<? super Throwable> su2Var) {
        d3b.requireNonNull(su2Var, "onEvent is null");
        return exd.onAssembly(new qf2(this, su2Var));
    }

    @yv1
    @p6e("none")
    public final ie2 doOnSubscribe(su2<? super p84> su2Var) {
        su2<? super Throwable> su2VarEmptyConsumer = ho6.emptyConsumer();
        j8 j8Var = ho6.c;
        return doOnLifecycle(su2Var, su2VarEmptyConsumer, j8Var, j8Var, j8Var, j8Var);
    }

    @yv1
    @p6e("none")
    public final ie2 doOnTerminate(j8 j8Var) {
        su2<? super p84> su2VarEmptyConsumer = ho6.emptyConsumer();
        su2<? super Throwable> su2VarEmptyConsumer2 = ho6.emptyConsumer();
        j8 j8Var2 = ho6.c;
        return doOnLifecycle(su2VarEmptyConsumer, su2VarEmptyConsumer2, j8Var2, j8Var, j8Var2, j8Var2);
    }

    @yv1
    @p6e("none")
    public final ie2 hide() {
        return exd.onAssembly(new rg2(this));
    }

    @yv1
    @p6e("none")
    @hya
    public final ie2 lift(uh2 uh2Var) {
        d3b.requireNonNull(uh2Var, "onLift is null");
        return exd.onAssembly(new vg2(this, uh2Var));
    }

    @yv1
    @b55
    @p6e("none")
    public final <T> pxe<pza<T>> materialize() {
        return exd.onAssembly(new xg2(this));
    }

    @yv1
    @p6e("none")
    @hya
    public final ie2 mergeWith(ai2 ai2Var) {
        d3b.requireNonNull(ai2Var, "other is null");
        return mergeArray(this, ai2Var);
    }

    @yv1
    @p6e("custom")
    @hya
    public final ie2 observeOn(d6e d6eVar) {
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new kh2(this, d6eVar));
    }

    @yv1
    @p6e("none")
    public final ie2 onErrorComplete() {
        return onErrorComplete(ho6.alwaysTrue());
    }

    @yv1
    @p6e("none")
    @hya
    public final ie2 onErrorResumeNext(fm6<? super Throwable, ? extends ai2> fm6Var) {
        d3b.requireNonNull(fm6Var, "errorMapper is null");
        return exd.onAssembly(new xh2(this, fm6Var));
    }

    @yv1
    @p6e("none")
    public final ie2 onTerminateDetach() {
        return exd.onAssembly(new kf2(this));
    }

    @yv1
    @p6e("none")
    public final ie2 repeat() {
        return fromPublisher(toFlowable().repeat());
    }

    @yv1
    @p6e("none")
    public final ie2 repeatUntil(l91 l91Var) {
        return fromPublisher(toFlowable().repeatUntil(l91Var));
    }

    @yv1
    @p6e("none")
    public final ie2 repeatWhen(fm6<? super ww5<Object>, ? extends p1d<?>> fm6Var) {
        return fromPublisher(toFlowable().repeatWhen(fm6Var));
    }

    @yv1
    @p6e("none")
    public final ie2 retry() {
        return fromPublisher(toFlowable().retry());
    }

    @yv1
    @p6e("none")
    public final ie2 retryWhen(fm6<? super ww5<Throwable>, ? extends p1d<?>> fm6Var) {
        return fromPublisher(toFlowable().retryWhen(fm6Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final ie2 startWith(ai2 ai2Var) {
        d3b.requireNonNull(ai2Var, "other is null");
        return concatArray(ai2Var, this);
    }

    @p6e("none")
    public final p84 subscribe() {
        pr4 pr4Var = new pr4();
        subscribe(pr4Var);
        return pr4Var;
    }

    public abstract void subscribeActual(nh2 nh2Var);

    @yv1
    @p6e("custom")
    @hya
    public final ie2 subscribeOn(d6e d6eVar) {
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new di2(this, d6eVar));
    }

    @yv1
    @p6e("none")
    public final <E extends nh2> E subscribeWith(E e) {
        subscribe(e);
        return e;
    }

    @yv1
    @p6e("none")
    @hya
    public final ie2 takeUntil(ai2 ai2Var) {
        d3b.requireNonNull(ai2Var, "other is null");
        return exd.onAssembly(new fi2(this, ai2Var));
    }

    @yv1
    @p6e("none")
    public final a0g<Void> test() {
        a0g<Void> a0gVar = new a0g<>();
        subscribe(a0gVar);
        return a0gVar;
    }

    @yv1
    @p6e("io.reactivex:computation")
    public final ie2 timeout(long j, TimeUnit timeUnit) {
        return timeout0(j, timeUnit, v6e.computation(), null);
    }

    @yv1
    @p6e("none")
    public final <U> U to(fm6<? super ie2, U> fm6Var) {
        try {
            return (U) ((fm6) d3b.requireNonNull(fm6Var, "converter is null")).apply(this);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            throw az4.wrapOrThrow(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <T> ww5<T> toFlowable() {
        return this instanceof mo6 ? ((mo6) this).fuseToFlowable() : exd.onAssembly(new mi2(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @yv1
    @p6e("none")
    public final <T> gr9<T> toMaybe() {
        return this instanceof oo6 ? ((oo6) this).fuseToMaybe() : exd.onAssembly(new ou9(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @yv1
    @p6e("none")
    public final <T> Observable<T> toObservable() {
        return this instanceof qo6 ? ((qo6) this).fuseToObservable() : exd.onAssembly(new ni2(this));
    }

    @yv1
    @p6e("none")
    @hya
    public final <T> pxe<T> toSingle(Callable<? extends T> callable) {
        d3b.requireNonNull(callable, "completionValueSupplier is null");
        return exd.onAssembly(new pi2(this, callable, null));
    }

    @yv1
    @p6e("none")
    @hya
    public final <T> pxe<T> toSingleDefault(T t) {
        d3b.requireNonNull(t, "completionValue is null");
        return exd.onAssembly(new pi2(this, null, t));
    }

    @yv1
    @p6e("custom")
    @hya
    public final ie2 unsubscribeOn(d6e d6eVar) {
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new mf2(this, d6eVar));
    }

    @yv1
    @p6e("custom")
    @hya
    public static ie2 timer(long j, TimeUnit timeUnit, d6e d6eVar) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new ji2(j, timeUnit, d6eVar));
    }

    @yv1
    @p6e("none")
    @hya
    public static <R> ie2 using(Callable<R> callable, fm6<? super R, ? extends ai2> fm6Var, su2<? super R> su2Var, boolean z) {
        d3b.requireNonNull(callable, "resourceSupplier is null");
        d3b.requireNonNull(fm6Var, "completableFunction is null");
        d3b.requireNonNull(su2Var, "disposer is null");
        return exd.onAssembly(new ti2(callable, fm6Var, su2Var, z));
    }

    @yv1
    @p6e("custom")
    public final ie2 delay(long j, TimeUnit timeUnit, d6e d6eVar) {
        return delay(j, timeUnit, d6eVar, false);
    }

    @yv1
    @b55
    @p6e("custom")
    public final ie2 delaySubscription(long j, TimeUnit timeUnit, d6e d6eVar) {
        return timer(j, timeUnit, d6eVar).andThen(this);
    }

    @yv1
    @p6e("none")
    @hya
    public final ie2 onErrorComplete(sqc<? super Throwable> sqcVar) {
        d3b.requireNonNull(sqcVar, "predicate is null");
        return exd.onAssembly(new oh2(this, sqcVar));
    }

    @yv1
    @p6e("none")
    public final ie2 repeat(long j) {
        return fromPublisher(toFlowable().repeat(j));
    }

    @yv1
    @p6e("none")
    public final ie2 retry(iz0<? super Integer, ? super Throwable> iz0Var) {
        return fromPublisher(toFlowable().retry(iz0Var));
    }

    @yv1
    @p6e("io.reactivex:computation")
    @hya
    public final ie2 timeout(long j, TimeUnit timeUnit, ai2 ai2Var) {
        d3b.requireNonNull(ai2Var, "other is null");
        return timeout0(j, timeUnit, v6e.computation(), ai2Var);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static ie2 concat(p1d<? extends ai2> p1dVar) {
        return concat(p1dVar, 2);
    }

    @yv1
    @p6e("none")
    @hya
    public static ie2 error(Throwable th) {
        d3b.requireNonNull(th, "error is null");
        return exd.onAssembly(new xf2(th));
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public static ie2 merge(p1d<? extends ai2> p1dVar) {
        return merge0(p1dVar, Integer.MAX_VALUE, false);
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public static ie2 mergeDelayError(p1d<? extends ai2> p1dVar) {
        return merge0(p1dVar, Integer.MAX_VALUE, true);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <T> ww5<T> andThen(p1d<T> p1dVar) {
        d3b.requireNonNull(p1dVar, "next is null");
        return exd.onAssembly(new pe2(this, p1dVar));
    }

    @yv1
    @p6e("custom")
    @hya
    public final ie2 delay(long j, TimeUnit timeUnit, d6e d6eVar, boolean z) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new if2(this, j, timeUnit, d6eVar, z));
    }

    @yv1
    @p6e("none")
    public final ie2 retry(long j) {
        return fromPublisher(toFlowable().retry(j));
    }

    @yv1
    @p6e("none")
    @hya
    public final <T> Observable<T> startWith(Observable<T> observable) {
        d3b.requireNonNull(observable, "other is null");
        return observable.concatWith(toObservable());
    }

    @Override // defpackage.ai2
    @p6e("none")
    public final void subscribe(nh2 nh2Var) {
        d3b.requireNonNull(nh2Var, "observer is null");
        try {
            nh2 nh2VarOnSubscribe = exd.onSubscribe(this, nh2Var);
            d3b.requireNonNull(nh2VarOnSubscribe, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            subscribeActual(nh2VarOnSubscribe);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            exd.onError(th);
            throw toNpe(th);
        }
    }

    @yv1
    @p6e("none")
    public final a0g<Void> test(boolean z) {
        a0g<Void> a0gVar = new a0g<>();
        if (z) {
            a0gVar.cancel();
        }
        subscribe(a0gVar);
        return a0gVar;
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static ie2 concat(p1d<? extends ai2> p1dVar, int i) {
        d3b.requireNonNull(p1dVar, "sources is null");
        d3b.verifyPositive(i, "prefetch");
        return exd.onAssembly(new te2(p1dVar, i));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static ie2 merge(p1d<? extends ai2> p1dVar, int i) {
        return merge0(p1dVar, i, false);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static ie2 mergeDelayError(p1d<? extends ai2> p1dVar, int i) {
        return merge0(p1dVar, i, true);
    }

    @yv1
    @p6e("none")
    @hya
    public final boolean blockingAwait(long j, TimeUnit timeUnit) {
        d3b.requireNonNull(timeUnit, "unit is null");
        f61 f61Var = new f61();
        subscribe(f61Var);
        return f61Var.blockingAwait(j, timeUnit);
    }

    @yv1
    @g1b
    @p6e("none")
    public final Throwable blockingGet(long j, TimeUnit timeUnit) {
        d3b.requireNonNull(timeUnit, "unit is null");
        f61 f61Var = new f61();
        subscribe(f61Var);
        return f61Var.blockingGetError(j, timeUnit);
    }

    @yv1
    @p6e("none")
    public final ie2 retry(long j, sqc<? super Throwable> sqcVar) {
        return fromPublisher(toFlowable().retry(j, sqcVar));
    }

    @yv1
    @p6e("custom")
    public final ie2 timeout(long j, TimeUnit timeUnit, d6e d6eVar) {
        return timeout0(j, timeUnit, d6eVar, null);
    }

    @yv1
    @p6e("none")
    @hya
    public final <T> pxe<T> andThen(o2f<T> o2fVar) {
        d3b.requireNonNull(o2fVar, "next is null");
        return exd.onAssembly(new fye(o2fVar, this));
    }

    @yv1
    @p6e("none")
    public final ie2 retry(sqc<? super Throwable> sqcVar) {
        return fromPublisher(toFlowable().retry(sqcVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <T> ww5<T> startWith(p1d<T> p1dVar) {
        d3b.requireNonNull(p1dVar, "other is null");
        return toFlowable().startWith((p1d) p1dVar);
    }

    @yv1
    @p6e("custom")
    @hya
    public final ie2 timeout(long j, TimeUnit timeUnit, d6e d6eVar, ai2 ai2Var) {
        d3b.requireNonNull(ai2Var, "other is null");
        return timeout0(j, timeUnit, d6eVar, ai2Var);
    }

    @yv1
    @p6e("none")
    @hya
    public final <T> gr9<T> andThen(ow9<T> ow9Var) {
        d3b.requireNonNull(ow9Var, "next is null");
        return exd.onAssembly(new ks9(ow9Var, this));
    }

    @yv1
    @p6e("none")
    public final ie2 andThen(ai2 ai2Var) {
        d3b.requireNonNull(ai2Var, "next is null");
        return exd.onAssembly(new le2(this, ai2Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final p84 subscribe(j8 j8Var, su2<? super Throwable> su2Var) {
        d3b.requireNonNull(su2Var, "onError is null");
        d3b.requireNonNull(j8Var, "onComplete is null");
        pm1 pm1Var = new pm1(su2Var, j8Var);
        subscribe(pm1Var);
        return pm1Var;
    }

    @yv1
    @p6e("none")
    @hya
    public final p84 subscribe(j8 j8Var) {
        d3b.requireNonNull(j8Var, "onComplete is null");
        pm1 pm1Var = new pm1(j8Var);
        subscribe(pm1Var);
        return pm1Var;
    }
}
