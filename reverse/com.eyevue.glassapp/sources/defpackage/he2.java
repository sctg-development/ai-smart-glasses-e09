package defpackage;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class he2 implements zh2 {
    @zv1
    @o6e("none")
    @iya
    public static he2 amb(@iya Iterable<? extends zh2> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new ke2(null, sources));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static he2 ambArray(@iya zh2... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return complete();
        }
        return sources.length == 1 ? wrap(sources[0]) : dxd.onAssembly(new ke2(sources, null));
    }

    @iya
    @zv1
    @o6e("none")
    public static he2 complete() {
        return dxd.onAssembly(uf2.a);
    }

    @zv1
    @o6e("none")
    @iya
    public static he2 concat(@iya Iterable<? extends zh2> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new ye2(sources));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static he2 concatArray(@iya zh2... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return complete();
        }
        return sources.length == 1 ? wrap(sources[0]) : dxd.onAssembly(new we2(sources));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static he2 concatArrayDelayError(@iya zh2... sources) {
        return vw5.fromArray(sources).concatMapCompletableDelayError(io6.identity(), true, 2);
    }

    @zv1
    @o6e("none")
    @iya
    public static he2 concatDelayError(@iya Iterable<? extends zh2> sources) {
        return vw5.fromIterable(sources).concatMapCompletableDelayError(io6.identity());
    }

    @iya
    @zv1
    @o6e("none")
    public static he2 create(@iya rh2 source) {
        Objects.requireNonNull(source, "source is null");
        return dxd.onAssembly(new cf2(source));
    }

    @zv1
    @o6e("none")
    @iya
    public static he2 defer(@iya sqf<? extends zh2> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return dxd.onAssembly(new df2(supplier));
    }

    @zv1
    @o6e("none")
    @iya
    public static he2 error(@iya sqf<? extends Throwable> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return dxd.onAssembly(new yf2(supplier));
    }

    @iya
    @zv1
    @o6e("none")
    public static he2 fromAction(@iya k8 action) {
        Objects.requireNonNull(action, "action is null");
        return dxd.onAssembly(new ag2(action));
    }

    @zv1
    @o6e("none")
    @iya
    public static he2 fromCallable(@iya Callable<?> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return dxd.onAssembly(new cg2(callable));
    }

    @zv1
    @o6e("none")
    @iya
    public static he2 fromCompletionStage(@iya CompletionStage<?> stage) {
        Objects.requireNonNull(stage, "stage is null");
        return dxd.onAssembly(new eg2(stage));
    }

    @zv1
    @o6e("none")
    @iya
    public static he2 fromFuture(@iya Future<?> future) {
        Objects.requireNonNull(future, "future is null");
        return fromAction(io6.futureAction(future));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> he2 fromMaybe(@iya nw9<T> maybe) {
        Objects.requireNonNull(maybe, "maybe is null");
        return dxd.onAssembly(new dv9(maybe));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> he2 fromObservable(@iya deb<T> observable) {
        Objects.requireNonNull(observable, "observable is null");
        return dxd.onAssembly(new gg2(observable));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public static <T> he2 fromPublisher(@iya p1d<T> publisher) {
        Objects.requireNonNull(publisher, "publisher is null");
        return dxd.onAssembly(new ig2(publisher));
    }

    @iya
    @zv1
    @o6e("none")
    public static he2 fromRunnable(@iya Runnable run) {
        Objects.requireNonNull(run, "run is null");
        return dxd.onAssembly(new jg2(run));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> he2 fromSingle(@iya n2f<T> single) {
        Objects.requireNonNull(single, "single is null");
        return dxd.onAssembly(new mg2(single));
    }

    @zv1
    @o6e("none")
    @iya
    public static he2 fromSupplier(@iya sqf<?> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return dxd.onAssembly(new ng2(supplier));
    }

    @zv1
    @o6e("none")
    @iya
    public static he2 merge(@iya Iterable<? extends zh2> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new hh2(sources));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    private static he2 merge0(@iya p1d<? extends zh2> sources, int maxConcurrency, boolean delayErrors) {
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        return dxd.onAssembly(new zg2(sources, maxConcurrency, delayErrors));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static he2 mergeArray(@iya zh2... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return complete();
        }
        return sources.length == 1 ? wrap(sources[0]) : dxd.onAssembly(new bh2(sources));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static he2 mergeArrayDelayError(@iya zh2... sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new ch2(sources));
    }

    @zv1
    @o6e("none")
    @iya
    public static he2 mergeDelayError(@iya Iterable<? extends zh2> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new eh2(sources));
    }

    @iya
    @zv1
    @o6e("none")
    public static he2 never() {
        return dxd.onAssembly(ih2.a);
    }

    @zv1
    @o6e("none")
    @iya
    public static oxe<Boolean> sequenceEqual(@iya zh2 source1, @iya zh2 source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return mergeArrayDelayError(source1, source2).andThen(oxe.just(Boolean.TRUE));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public static he2 switchOnNext(@iya p1d<? extends zh2> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new c86(sources, io6.identity(), false));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public static he2 switchOnNextDelayError(@iya p1d<? extends zh2> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new c86(sources, io6.identity(), true));
    }

    @iya
    @zv1
    @o6e("custom")
    private he2 timeout0(long timeout, TimeUnit unit, e6e scheduler, zh2 fallback) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new ii2(this, timeout, unit, scheduler, fallback));
    }

    @iya
    @zv1
    @o6e("io.reactivex:computation")
    public static he2 timer(long delay, @iya TimeUnit unit) {
        return timer(delay, unit, u6e.computation());
    }

    private static NullPointerException toNpe(Throwable ex) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(ex);
        return nullPointerException;
    }

    @iya
    @zv1
    @o6e("none")
    public static he2 unsafeCreate(@iya zh2 onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        if (onSubscribe instanceof he2) {
            throw new IllegalArgumentException("Use of unsafeCreate(Completable)!");
        }
        return dxd.onAssembly(new og2(onSubscribe));
    }

    @zv1
    @o6e("none")
    @iya
    public static <R> he2 using(@iya sqf<R> resourceSupplier, @iya im6<? super R, ? extends zh2> sourceSupplier, @iya tu2<? super R> resourceCleanup) {
        return using(resourceSupplier, sourceSupplier, resourceCleanup, true);
    }

    @iya
    @zv1
    @o6e("none")
    public static he2 wrap(@iya zh2 source) {
        Objects.requireNonNull(source, "source is null");
        return source instanceof he2 ? dxd.onAssembly((he2) source) : dxd.onAssembly(new og2(source));
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 ambWith(@iya zh2 other) {
        Objects.requireNonNull(other, "other is null");
        return ambArray(this, other);
    }

    @zv1
    @o6e("none")
    @iya
    public final <T> c4b<T> andThen(@iya deb<T> next) {
        Objects.requireNonNull(next, "next is null");
        return dxd.onAssembly(new oe2(this, next));
    }

    @o6e("none")
    public final void blockingAwait() {
        e61 e61Var = new e61();
        subscribe(e61Var);
        e61Var.blockingGet();
    }

    @o6e("none")
    public final void blockingSubscribe() {
        blockingSubscribe(io6.c, io6.e);
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 cache() {
        return dxd.onAssembly(new se2(this));
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 compose(@iya ri2 transformer) {
        Objects.requireNonNull(transformer, "transformer is null");
        return wrap(transformer.apply(this));
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 concatWith(@iya zh2 other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new me2(this, other));
    }

    @iya
    @zv1
    @o6e("io.reactivex:computation")
    public final he2 delay(long time, @iya TimeUnit unit) {
        return delay(time, unit, u6e.computation(), false);
    }

    @iya
    @zv1
    @o6e("io.reactivex:computation")
    public final he2 delaySubscription(long time, @iya TimeUnit unit) {
        return delaySubscription(time, unit, u6e.computation());
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 doAfterTerminate(@iya k8 onAfterTerminate) {
        tu2<? super o84> tu2VarEmptyConsumer = io6.emptyConsumer();
        tu2<? super Throwable> tu2VarEmptyConsumer2 = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return doOnLifecycle(tu2VarEmptyConsumer, tu2VarEmptyConsumer2, k8Var, k8Var, onAfterTerminate, k8Var);
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 doFinally(@iya k8 onFinally) {
        Objects.requireNonNull(onFinally, "onFinally is null");
        return dxd.onAssembly(new pf2(this, onFinally));
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 doOnComplete(@iya k8 onComplete) {
        tu2<? super o84> tu2VarEmptyConsumer = io6.emptyConsumer();
        tu2<? super Throwable> tu2VarEmptyConsumer2 = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return doOnLifecycle(tu2VarEmptyConsumer, tu2VarEmptyConsumer2, onComplete, k8Var, k8Var, k8Var);
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 doOnDispose(@iya k8 onDispose) {
        tu2<? super o84> tu2VarEmptyConsumer = io6.emptyConsumer();
        tu2<? super Throwable> tu2VarEmptyConsumer2 = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return doOnLifecycle(tu2VarEmptyConsumer, tu2VarEmptyConsumer2, k8Var, k8Var, k8Var, onDispose);
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 doOnError(@iya tu2<? super Throwable> onError) {
        tu2<? super o84> tu2VarEmptyConsumer = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return doOnLifecycle(tu2VarEmptyConsumer, onError, k8Var, k8Var, k8Var, k8Var);
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 doOnEvent(@iya tu2<? super Throwable> onEvent) {
        Objects.requireNonNull(onEvent, "onEvent is null");
        return dxd.onAssembly(new rf2(this, onEvent));
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 doOnLifecycle(@iya tu2<? super o84> onSubscribe, @iya k8 onDispose) {
        tu2<? super Throwable> tu2VarEmptyConsumer = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return doOnLifecycle(onSubscribe, tu2VarEmptyConsumer, k8Var, k8Var, k8Var, onDispose);
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 doOnSubscribe(@iya tu2<? super o84> onSubscribe) {
        tu2<? super Throwable> tu2VarEmptyConsumer = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return doOnLifecycle(onSubscribe, tu2VarEmptyConsumer, k8Var, k8Var, k8Var, k8Var);
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 doOnTerminate(@iya k8 onTerminate) {
        tu2<? super o84> tu2VarEmptyConsumer = io6.emptyConsumer();
        tu2<? super Throwable> tu2VarEmptyConsumer2 = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return doOnLifecycle(tu2VarEmptyConsumer, tu2VarEmptyConsumer2, k8Var, onTerminate, k8Var, k8Var);
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 hide() {
        return dxd.onAssembly(new sg2(this));
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 lift(@iya th2 onLift) {
        Objects.requireNonNull(onLift, "onLift is null");
        return dxd.onAssembly(new ug2(this, onLift));
    }

    @iya
    @zv1
    @o6e("none")
    public final <T> oxe<oza<T>> materialize() {
        return dxd.onAssembly(new wg2(this));
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 mergeWith(@iya zh2 other) {
        Objects.requireNonNull(other, "other is null");
        return mergeArray(this, other);
    }

    @iya
    @zv1
    @o6e("custom")
    public final he2 observeOn(@iya e6e scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new lh2(this, scheduler));
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 onErrorComplete() {
        return onErrorComplete(io6.alwaysTrue());
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 onErrorResumeNext(@iya im6<? super Throwable, ? extends zh2> fallbackSupplier) {
        Objects.requireNonNull(fallbackSupplier, "fallbackSupplier is null");
        return dxd.onAssembly(new yh2(this, fallbackSupplier));
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 onErrorResumeWith(@iya zh2 fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return onErrorResumeNext(io6.justFunction(fallback));
    }

    @zv1
    @o6e("none")
    @iya
    public final <T> fr9<T> onErrorReturn(@iya im6<? super Throwable, ? extends T> itemSupplier) {
        Objects.requireNonNull(itemSupplier, "itemSupplier is null");
        return dxd.onAssembly(new qh2(this, itemSupplier));
    }

    @zv1
    @o6e("none")
    @iya
    public final <T> fr9<T> onErrorReturnItem(@iya T item) {
        Objects.requireNonNull(item, "item is null");
        return onErrorReturn(io6.justFunction(item));
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 onTerminateDetach() {
        return dxd.onAssembly(new lf2(this));
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 repeat() {
        return fromPublisher(toFlowable().repeat());
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 repeatUntil(@iya j91 stop) {
        return fromPublisher(toFlowable().repeatUntil(stop));
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 repeatWhen(@iya im6<? super vw5<Object>, ? extends p1d<?>> handler) {
        return fromPublisher(toFlowable().repeatWhen(handler));
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 retry() {
        return fromPublisher(toFlowable().retry());
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 retryUntil(@iya j91 stop) {
        Objects.requireNonNull(stop, "stop is null");
        return retry(Long.MAX_VALUE, io6.predicateReverseFor(stop));
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 retryWhen(@iya im6<? super vw5<Throwable>, ? extends p1d<?>> handler) {
        return fromPublisher(toFlowable().retryWhen(handler));
    }

    @o6e("none")
    public final void safeSubscribe(@iya mh2 observer) {
        Objects.requireNonNull(observer, "observer is null");
        subscribe(new c2e(observer));
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 startWith(@iya zh2 other) {
        Objects.requireNonNull(other, "other is null");
        return concatArray(other, this);
    }

    @iya
    @o6e("none")
    public final o84 subscribe() {
        or4 or4Var = new or4();
        subscribe(or4Var);
        return or4Var;
    }

    public abstract void subscribeActual(@iya mh2 observer);

    @iya
    @zv1
    @o6e("custom")
    public final he2 subscribeOn(@iya e6e scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new ei2(this, scheduler));
    }

    @zv1
    @o6e("none")
    @iya
    public final <E extends mh2> E subscribeWith(E observer) {
        subscribe(observer);
        return observer;
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 takeUntil(@iya zh2 other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new gi2(this, other));
    }

    @iya
    @zv1
    @o6e("none")
    public final b0g<Void> test() {
        b0g<Void> b0gVar = new b0g<>();
        subscribe(b0gVar);
        return b0gVar;
    }

    @iya
    @zv1
    @o6e("io.reactivex:computation")
    public final he2 timeout(long timeout, @iya TimeUnit unit) {
        return timeout0(timeout, unit, u6e.computation(), null);
    }

    @zv1
    @o6e("none")
    public final <R> R to(@iya ze2<? extends R> converter) {
        Objects.requireNonNull(converter, "converter is null");
        return converter.apply(this);
    }

    @zv1
    @o6e("none")
    @iya
    public final <T> CompletionStage<T> toCompletionStage(T defaultItem) {
        return (CompletionStage) subscribeWith(new aj2(true, defaultItem));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <T> vw5<T> toFlowable() {
        return this instanceof lo6 ? ((lo6) this).fuseToFlowable() : dxd.onAssembly(new li2(this));
    }

    @iya
    @zv1
    @o6e("none")
    public final Future<Void> toFuture() {
        return (Future) subscribeWith(new dp6());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @iya
    @zv1
    @o6e("none")
    public final <T> fr9<T> toMaybe() {
        return this instanceof no6 ? ((no6) this).fuseToMaybe() : dxd.onAssembly(new pu9(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @iya
    @zv1
    @o6e("none")
    public final <T> c4b<T> toObservable() {
        return this instanceof po6 ? ((po6) this).fuseToObservable() : dxd.onAssembly(new oi2(this));
    }

    @zv1
    @o6e("none")
    @iya
    public final <T> oxe<T> toSingle(@iya sqf<? extends T> completionValueSupplier) {
        Objects.requireNonNull(completionValueSupplier, "completionValueSupplier is null");
        return dxd.onAssembly(new qi2(this, completionValueSupplier, null));
    }

    @zv1
    @o6e("none")
    @iya
    public final <T> oxe<T> toSingleDefault(T completionValue) {
        Objects.requireNonNull(completionValue, "completionValue is null");
        return dxd.onAssembly(new qi2(this, null, completionValue));
    }

    @iya
    @zv1
    @o6e("custom")
    public final he2 unsubscribeOn(@iya e6e scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new nf2(this, scheduler));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static he2 concatDelayError(@iya p1d<? extends zh2> sources) {
        return concatDelayError(sources, 2);
    }

    @zv1
    @o6e("none")
    @iya
    private he2 doOnLifecycle(final tu2<? super o84> onSubscribe, final tu2<? super Throwable> onError, final k8 onComplete, final k8 onTerminate, final k8 onAfterTerminate, final k8 onDispose) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        Objects.requireNonNull(onTerminate, "onTerminate is null");
        Objects.requireNonNull(onAfterTerminate, "onAfterTerminate is null");
        Objects.requireNonNull(onDispose, "onDispose is null");
        return dxd.onAssembly(new wh2(this, onSubscribe, onError, onComplete, onTerminate, onAfterTerminate, onDispose));
    }

    @iya
    @zv1
    @o6e("custom")
    public static he2 timer(long delay, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new ki2(delay, unit, scheduler));
    }

    @zv1
    @o6e("none")
    @iya
    public static <R> he2 using(@iya sqf<R> resourceSupplier, @iya im6<? super R, ? extends zh2> sourceSupplier, @iya tu2<? super R> resourceCleanup, boolean eager) {
        Objects.requireNonNull(resourceSupplier, "resourceSupplier is null");
        Objects.requireNonNull(sourceSupplier, "sourceSupplier is null");
        Objects.requireNonNull(resourceCleanup, "resourceCleanup is null");
        return dxd.onAssembly(new ui2(resourceSupplier, sourceSupplier, resourceCleanup, eager));
    }

    @o6e("none")
    public final void blockingSubscribe(@iya k8 onComplete) {
        blockingSubscribe(onComplete, io6.e);
    }

    @iya
    @zv1
    @o6e("custom")
    public final he2 delay(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return delay(time, unit, scheduler, false);
    }

    @iya
    @zv1
    @o6e("custom")
    public final he2 delaySubscription(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return timer(time, unit, scheduler).andThen(this);
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 onErrorComplete(@iya tqc<? super Throwable> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new ph2(this, predicate));
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 repeat(long times) {
        return fromPublisher(toFlowable().repeat(times));
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 retry(@iya hz0<? super Integer, ? super Throwable> predicate) {
        return fromPublisher(toFlowable().retry(predicate));
    }

    @iya
    @zv1
    @o6e("io.reactivex:computation")
    public final he2 timeout(long timeout, @iya TimeUnit unit, @iya zh2 fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return timeout0(timeout, unit, u6e.computation(), fallback);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static he2 concat(@iya p1d<? extends zh2> sources) {
        return concat(sources, 2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static he2 concatDelayError(@iya p1d<? extends zh2> sources, int prefetch) {
        return vw5.fromPublisher(sources).concatMapCompletableDelayError(io6.identity(), true, prefetch);
    }

    @iya
    @zv1
    @o6e("none")
    public static he2 error(@iya Throwable throwable) {
        Objects.requireNonNull(throwable, "throwable is null");
        return dxd.onAssembly(new wf2(throwable));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public static he2 merge(@iya p1d<? extends zh2> sources) {
        return merge0(sources, Integer.MAX_VALUE, false);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public static he2 mergeDelayError(@iya p1d<? extends zh2> sources) {
        return merge0(sources, Integer.MAX_VALUE, true);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <T> vw5<T> andThen(@iya p1d<T> next) {
        Objects.requireNonNull(next, "next is null");
        return dxd.onAssembly(new qe2(this, next));
    }

    @o6e("none")
    public final void blockingSubscribe(@iya k8 onComplete, @iya tu2<? super Throwable> onError) {
        Objects.requireNonNull(onComplete, "onComplete is null");
        Objects.requireNonNull(onError, "onError is null");
        e61 e61Var = new e61();
        subscribe(e61Var);
        e61Var.blockingConsume(io6.emptyConsumer(), onError, onComplete);
    }

    @iya
    @zv1
    @o6e("custom")
    public final he2 delay(long time, @iya TimeUnit unit, @iya e6e scheduler, boolean delayError) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new jf2(this, time, unit, scheduler, delayError));
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 retry(long times) {
        return fromPublisher(toFlowable().retry(times));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <T> vw5<T> startWith(@iya n2f<T> other) {
        Objects.requireNonNull(other, "other is null");
        return vw5.concat(oxe.wrap(other).toFlowable(), toFlowable());
    }

    @Override // defpackage.zh2
    @o6e("none")
    public final void subscribe(@iya mh2 observer) {
        Objects.requireNonNull(observer, "observer is null");
        try {
            mh2 mh2VarOnSubscribe = dxd.onSubscribe(this, observer);
            Objects.requireNonNull(mh2VarOnSubscribe, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            subscribeActual(mh2VarOnSubscribe);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
            throw toNpe(th);
        }
    }

    @zv1
    @o6e("none")
    @iya
    public final b0g<Void> test(boolean dispose) {
        b0g<Void> b0gVar = new b0g<>();
        if (dispose) {
            b0gVar.dispose();
        }
        subscribe(b0gVar);
        return b0gVar;
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static he2 concat(@iya p1d<? extends zh2> sources, int prefetch) {
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new ue2(sources, prefetch));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static he2 merge(@iya p1d<? extends zh2> sources, int maxConcurrency) {
        return merge0(sources, maxConcurrency, false);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static he2 mergeDelayError(@iya p1d<? extends zh2> sources, int maxConcurrency) {
        return merge0(sources, maxConcurrency, true);
    }

    @zv1
    @o6e("none")
    public final boolean blockingAwait(long timeout, @iya TimeUnit unit) {
        Objects.requireNonNull(unit, "unit is null");
        e61 e61Var = new e61();
        subscribe(e61Var);
        return e61Var.blockingAwait(timeout, unit);
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 retry(long times, @iya tqc<? super Throwable> predicate) {
        return fromPublisher(toFlowable().retry(times, predicate));
    }

    @iya
    @zv1
    @o6e("custom")
    public final he2 timeout(long timeout, @iya TimeUnit unit, @iya e6e scheduler) {
        return timeout0(timeout, unit, scheduler, null);
    }

    @zv1
    @o6e("none")
    @iya
    public final <T> oxe<T> andThen(@iya n2f<T> next) {
        Objects.requireNonNull(next, "next is null");
        return dxd.onAssembly(new gye(next, this));
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 retry(@iya tqc<? super Throwable> predicate) {
        return fromPublisher(toFlowable().retry(predicate));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <T> vw5<T> startWith(@iya nw9<T> other) {
        Objects.requireNonNull(other, "other is null");
        return vw5.concat(fr9.wrap(other).toFlowable(), toFlowable());
    }

    @iya
    @zv1
    @o6e("custom")
    public final he2 timeout(long timeout, @iya TimeUnit unit, @iya e6e scheduler, @iya zh2 fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return timeout0(timeout, unit, scheduler, fallback);
    }

    @zv1
    @o6e("none")
    @iya
    public final <T> fr9<T> andThen(@iya nw9<T> next) {
        Objects.requireNonNull(next, "next is null");
        return dxd.onAssembly(new ls9(next, this));
    }

    @zv1
    @o6e("none")
    @iya
    public final <T> c4b<T> startWith(@iya deb<T> other) {
        Objects.requireNonNull(other, "other is null");
        return c4b.wrap(other).concatWith(toObservable());
    }

    @o6e("none")
    public final void blockingSubscribe(@iya mh2 observer) {
        Objects.requireNonNull(observer, "observer is null");
        h51 h51Var = new h51();
        observer.onSubscribe(h51Var);
        subscribe(h51Var);
        h51Var.blockingConsume(observer);
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 andThen(@iya zh2 next) {
        Objects.requireNonNull(next, "next is null");
        return dxd.onAssembly(new me2(this, next));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <T> vw5<T> startWith(@iya p1d<T> other) {
        Objects.requireNonNull(other, "other is null");
        return toFlowable().startWith(other);
    }

    @zv1
    @o6e("none")
    @iya
    public final o84 subscribe(@iya k8 onComplete, @iya tu2<? super Throwable> onError) {
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        om1 om1Var = new om1(onError, onComplete);
        subscribe(om1Var);
        return om1Var;
    }

    @iya
    @o6e("none")
    public final o84 subscribe(@iya k8 onComplete, @iya tu2<? super Throwable> onError, @iya v84 container) {
        Objects.requireNonNull(onComplete, "onComplete is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(container, "container is null");
        q84 q84Var = new q84(container, io6.emptyConsumer(), onError, onComplete);
        container.add(q84Var);
        subscribe(q84Var);
        return q84Var;
    }

    @iya
    @zv1
    @o6e("none")
    public final o84 subscribe(@iya k8 onComplete) {
        return subscribe(onComplete, io6.f);
    }
}
