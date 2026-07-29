package defpackage;

import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes6.dex */
public abstract class fr9<T> implements nw9<T> {
    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> amb(@iya Iterable<? extends nw9<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new jr9(null, sources));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static <T> fr9<T> ambArray(@iya nw9<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        return sources.length == 1 ? wrap(sources[0]) : dxd.onAssembly(new jr9(sources, null));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya Iterable<? extends nw9<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new tr9(sources));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatArray(@iya nw9<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return vw5.empty();
        }
        return sources.length == 1 ? dxd.onAssembly(new jx9(sources[0])) : dxd.onAssembly(new pr9(sources));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatArrayDelayError(@iya nw9<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return vw5.empty();
        }
        return sources.length == 1 ? dxd.onAssembly(new jx9(sources[0])) : dxd.onAssembly(new rr9(sources));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatArrayEager(@iya nw9<? extends T>... sources) {
        return vw5.fromArray(sources).concatMapEager(mx9.instance());
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatArrayEagerDelayError(@iya nw9<? extends T>... sources) {
        return vw5.fromArray(sources).concatMapEagerDelayError(mx9.instance(), true);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatDelayError(@iya Iterable<? extends nw9<? extends T>> sources) {
        return vw5.fromIterable(sources).concatMapMaybeDelayError(io6.identity());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEager(@iya Iterable<? extends nw9<? extends T>> sources) {
        return vw5.fromIterable(sources).concatMapEagerDelayError(mx9.instance(), false);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEagerDelayError(@iya Iterable<? extends nw9<? extends T>> sources) {
        return vw5.fromIterable(sources).concatMapEagerDelayError(mx9.instance(), true);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> create(@iya gw9<T> onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        return dxd.onAssembly(new bs9(onSubscribe));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> defer(@iya sqf<? extends nw9<? extends T>> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return dxd.onAssembly(new cs9(supplier));
    }

    @iya
    @zv1
    @o6e("none")
    public static <T> fr9<T> empty() {
        return dxd.onAssembly(dt9.a);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> error(@iya Throwable throwable) {
        Objects.requireNonNull(throwable, "throwable is null");
        return dxd.onAssembly(new ht9(throwable));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> fromAction(@iya k8 action) {
        Objects.requireNonNull(action, "action is null");
        return dxd.onAssembly(new ku9(action));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> fromCallable(@iya Callable<? extends T> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return dxd.onAssembly(new mu9(callable));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> fromCompletable(@iya zh2 completableSource) {
        Objects.requireNonNull(completableSource, "completableSource is null");
        return dxd.onAssembly(new pu9(completableSource));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> fromCompletionStage(@iya CompletionStage<T> stage) {
        Objects.requireNonNull(stage, "stage is null");
        return dxd.onAssembly(new qu9(stage));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> fromFuture(@iya Future<? extends T> future) {
        Objects.requireNonNull(future, "future is null");
        return dxd.onAssembly(new ru9(future, 0L, null));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> fromObservable(@iya deb<T> source) {
        Objects.requireNonNull(source, "source is null");
        return dxd.onAssembly(new p7b(source, 0L));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> fromOptional(@iya Optional<T> optional) {
        Objects.requireNonNull(optional, "optional is null");
        return (fr9) optional.map(new Function() { // from class: dr9
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return fr9.just(obj);
            }
        }).orElseGet(new Supplier() { // from class: er9
            @Override // java.util.function.Supplier
            public final Object get() {
                return fr9.empty();
            }
        });
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public static <T> fr9<T> fromPublisher(@iya p1d<T> source) {
        Objects.requireNonNull(source, "source is null");
        return dxd.onAssembly(new o06(source, 0L));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> fromRunnable(@iya Runnable run) {
        Objects.requireNonNull(run, "run is null");
        return dxd.onAssembly(new tu9(run));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> fromSingle(@iya n2f<T> single) {
        Objects.requireNonNull(single, "single is null");
        return dxd.onAssembly(new wu9(single));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> fromSupplier(@iya sqf<? extends T> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return dxd.onAssembly(new xu9(supplier));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> just(T item) {
        Objects.requireNonNull(item, "item is null");
        return dxd.onAssembly(new iv9(item));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya Iterable<? extends nw9<? extends T>> sources) {
        return vw5.fromIterable(sources).flatMapMaybe(io6.identity(), false, Integer.MAX_VALUE);
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeArray(nw9<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return vw5.empty();
        }
        return sources.length == 1 ? dxd.onAssembly(new jx9(sources[0])) : dxd.onAssembly(new tv9(sources));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeArrayDelayError(@iya nw9<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        return vw5.fromArray(sources).flatMapMaybe(io6.identity(), true, Math.max(1, sources.length));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya Iterable<? extends nw9<? extends T>> sources) {
        return vw5.fromIterable(sources).flatMapMaybe(io6.identity(), true, Integer.MAX_VALUE);
    }

    @iya
    @zv1
    @o6e("none")
    public static <T> fr9<T> never() {
        return dxd.onAssembly(uv9.a);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<Boolean> sequenceEqual(@iya nw9<? extends T> source1, @iya nw9<? extends T> source2) {
        return sequenceEqual(source1, source2, e3b.equalsPredicate());
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public static <T> vw5<T> switchOnNext(@iya p1d<? extends nw9<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new f86(sources, io6.identity(), false));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> switchOnNextDelayError(@iya p1d<? extends nw9<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new f86(sources, io6.identity(), true));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public static fr9<Long> timer(long delay, @iya TimeUnit unit) {
        return timer(delay, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> unsafeCreate(@iya nw9<T> onSubscribe) {
        if (onSubscribe instanceof fr9) {
            throw new IllegalArgumentException("unsafeCreate(Maybe) should be upgraded");
        }
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        return dxd.onAssembly(new sx9(onSubscribe));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, D> fr9<T> using(@iya sqf<? extends D> resourceSupplier, @iya im6<? super D, ? extends nw9<? extends T>> sourceSupplier, @iya tu2<? super D> resourceCleanup) {
        return using(resourceSupplier, sourceSupplier, resourceCleanup, true);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> wrap(@iya nw9<T> source) {
        if (source instanceof fr9) {
            return dxd.onAssembly((fr9) source);
        }
        Objects.requireNonNull(source, "source is null");
        return dxd.onAssembly(new sx9(source));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, R> fr9<R> zip(@iya Iterable<? extends nw9<? extends T>> sources, @iya im6<? super Object[], ? extends R> zipper) {
        Objects.requireNonNull(zipper, "zipper is null");
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new by9(sources, zipper));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static <T, R> fr9<R> zipArray(@iya im6<? super Object[], ? extends R> zipper, @iya nw9<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        Objects.requireNonNull(zipper, "zipper is null");
        return dxd.onAssembly(new zx9(sources, zipper));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> ambWith(@iya nw9<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return ambArray(this, other);
    }

    @h1b
    @zv1
    @o6e("none")
    public final T blockingGet() {
        e61 e61Var = new e61();
        subscribe(e61Var);
        return (T) e61Var.blockingGet();
    }

    @o6e("none")
    public final void blockingSubscribe() {
        blockingSubscribe(io6.emptyConsumer(), io6.e, io6.c);
    }

    @iya
    @zv1
    @o6e("none")
    public final fr9<T> cache() {
        return dxd.onAssembly(new lr9(this));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> fr9<U> cast(@iya Class<? extends U> cls) {
        Objects.requireNonNull(cls, "clazz is null");
        return (fr9<U>) map(io6.castFunction(cls));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> fr9<R> compose(@iya qx9<? super T, ? extends R> transformer) {
        Objects.requireNonNull(transformer, "transformer is null");
        return wrap(transformer.apply(this));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> fr9<R> concatMap(@iya im6<? super T, ? extends nw9<? extends R>> mapper) {
        return flatMap(mapper);
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 concatMapCompletable(@iya im6<? super T, ? extends zh2> mapper) {
        return flatMapCompletable(mapper);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> fr9<R> concatMapSingle(@iya im6<? super T, ? extends n2f<? extends R>> mapper) {
        return flatMapSingle(mapper);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> concatWith(@iya nw9<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return concat(this, other);
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<Boolean> contains(@iya Object item) {
        Objects.requireNonNull(item, "item is null");
        return dxd.onAssembly(new vr9(this, item));
    }

    @iya
    @zv1
    @o6e("none")
    public final oxe<Long> count() {
        return dxd.onAssembly(new zr9(this));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> defaultIfEmpty(@iya T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return dxd.onAssembly(new px9(this, defaultItem));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final fr9<T> delay(long time, @iya TimeUnit unit) {
        return delay(time, unit, u6e.computation(), false);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <U> fr9<T> delaySubscription(@iya p1d<U> subscriptionIndicator) {
        Objects.requireNonNull(subscriptionIndicator, "subscriptionIndicator is null");
        return dxd.onAssembly(new js9(this, subscriptionIndicator));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> fr9<R> dematerialize(@iya im6<? super T, oza<R>> selector) {
        Objects.requireNonNull(selector, "selector is null");
        return dxd.onAssembly(new ms9(this, selector));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> doAfterSuccess(@iya tu2<? super T> onAfterSuccess) {
        Objects.requireNonNull(onAfterSuccess, "onAfterSuccess is null");
        return dxd.onAssembly(new qs9(this, onAfterSuccess));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> doAfterTerminate(@iya k8 onAfterTerminate) {
        tu2 tu2VarEmptyConsumer = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer2 = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer3 = io6.emptyConsumer();
        k8 k8Var = io6.c;
        Objects.requireNonNull(onAfterTerminate, "onAfterTerminate is null");
        return dxd.onAssembly(new lw9(this, tu2VarEmptyConsumer, tu2VarEmptyConsumer2, tu2VarEmptyConsumer3, k8Var, onAfterTerminate, k8Var));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> doFinally(@iya k8 onFinally) {
        Objects.requireNonNull(onFinally, "onFinally is null");
        return dxd.onAssembly(new ss9(this, onFinally));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> doOnComplete(@iya k8 onComplete) {
        tu2 tu2VarEmptyConsumer = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer2 = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer3 = io6.emptyConsumer();
        Objects.requireNonNull(onComplete, "onComplete is null");
        k8 k8Var = io6.c;
        return dxd.onAssembly(new lw9(this, tu2VarEmptyConsumer, tu2VarEmptyConsumer2, tu2VarEmptyConsumer3, onComplete, k8Var, k8Var));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> doOnDispose(@iya k8 onDispose) {
        tu2 tu2VarEmptyConsumer = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer2 = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer3 = io6.emptyConsumer();
        k8 k8Var = io6.c;
        Objects.requireNonNull(onDispose, "onDispose is null");
        return dxd.onAssembly(new lw9(this, tu2VarEmptyConsumer, tu2VarEmptyConsumer2, tu2VarEmptyConsumer3, k8Var, k8Var, onDispose));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> doOnError(@iya tu2<? super Throwable> onError) {
        tu2 tu2VarEmptyConsumer = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer2 = io6.emptyConsumer();
        Objects.requireNonNull(onError, "onError is null");
        k8 k8Var = io6.c;
        return dxd.onAssembly(new lw9(this, tu2VarEmptyConsumer, tu2VarEmptyConsumer2, onError, k8Var, k8Var, k8Var));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> doOnEvent(@iya az0<? super T, ? super Throwable> onEvent) {
        Objects.requireNonNull(onEvent, "onEvent is null");
        return dxd.onAssembly(new us9(this, onEvent));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> doOnLifecycle(@iya tu2<? super o84> onSubscribe, @iya k8 onDispose) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        Objects.requireNonNull(onDispose, "onDispose is null");
        return dxd.onAssembly(new vs9(this, onSubscribe, onDispose));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> doOnSubscribe(@iya tu2<? super o84> onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        tu2 tu2VarEmptyConsumer = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer2 = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return dxd.onAssembly(new lw9(this, onSubscribe, tu2VarEmptyConsumer, tu2VarEmptyConsumer2, k8Var, k8Var, k8Var));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> doOnSuccess(@iya tu2<? super T> onSuccess) {
        tu2 tu2VarEmptyConsumer = io6.emptyConsumer();
        Objects.requireNonNull(onSuccess, "onSuccess is null");
        tu2 tu2VarEmptyConsumer2 = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return dxd.onAssembly(new lw9(this, tu2VarEmptyConsumer, onSuccess, tu2VarEmptyConsumer2, k8Var, k8Var, k8Var));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> doOnTerminate(@iya k8 onTerminate) {
        Objects.requireNonNull(onTerminate, "onTerminate is null");
        return dxd.onAssembly(new xs9(this, onTerminate));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> filter(@iya tqc<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new mt9(this, predicate));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> fr9<R> flatMap(@iya im6<? super T, ? extends nw9<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new hu9(this, mapper));
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 flatMapCompletable(@iya im6<? super T, ? extends zh2> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new st9(this, mapper));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> flatMapObservable(@iya im6<? super T, ? extends deb<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new au9(this, mapper));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> flatMapPublisher(@iya im6<? super T, ? extends p1d<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new cu9(this, mapper));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> fr9<R> flatMapSingle(@iya im6<? super T, ? extends n2f<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new eu9(this, mapper));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U> vw5<U> flattenAsFlowable(@iya im6<? super T, ? extends Iterable<? extends U>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new ut9(this, mapper));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> c4b<U> flattenAsObservable(@iya im6<? super T, ? extends Iterable<? extends U>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new wt9(this, mapper));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> flattenStreamAsFlowable(@iya im6<? super T, ? extends Stream<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new iu9(this, mapper));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> flattenStreamAsObservable(@iya im6<? super T, ? extends Stream<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new ju9(this, mapper));
    }

    @iya
    @zv1
    @o6e("none")
    public final fr9<T> hide() {
        return dxd.onAssembly(new zu9(this));
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 ignoreElement() {
        return dxd.onAssembly(new dv9(this));
    }

    @iya
    @zv1
    @o6e("none")
    public final oxe<Boolean> isEmpty() {
        return dxd.onAssembly(new hv9(this));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> fr9<R> lift(@iya iw9<? extends R, ? super T> lift) {
        Objects.requireNonNull(lift, "lift is null");
        return dxd.onAssembly(new lv9(this, lift));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> fr9<R> map(@iya im6<? super T, ? extends R> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new ov9(this, mapper));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> fr9<R> mapOptional(@iya im6<? super T, Optional<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new pv9(this, mapper));
    }

    @iya
    @zv1
    @o6e("none")
    public final oxe<oza<T>> materialize() {
        return dxd.onAssembly(new qv9(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> mergeWith(@iya nw9<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return merge(this, other);
    }

    @zv1
    @o6e("custom")
    @iya
    public final fr9<T> observeOn(@iya e6e scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new xv9(this, scheduler));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @iya
    public final <U> fr9<U> ofType(@iya Class<U> clazz) {
        Objects.requireNonNull(clazz, "clazz is null");
        return filter(io6.isInstanceOf(clazz)).cast(clazz);
    }

    @iya
    @zv1
    @o6e("none")
    public final fr9<T> onErrorComplete() {
        return onErrorComplete(io6.alwaysTrue());
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> onErrorResumeNext(@iya im6<? super Throwable, ? extends nw9<? extends T>> fallbackSupplier) {
        Objects.requireNonNull(fallbackSupplier, "fallbackSupplier is null");
        return dxd.onAssembly(new dw9(this, fallbackSupplier));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> onErrorResumeWith(@iya nw9<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return onErrorResumeNext(io6.justFunction(fallback));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> onErrorReturn(@iya im6<? super Throwable, ? extends T> itemSupplier) {
        Objects.requireNonNull(itemSupplier, "itemSupplier is null");
        return dxd.onAssembly(new fw9(this, itemSupplier));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> onErrorReturnItem(@iya T item) {
        Objects.requireNonNull(item, "item is null");
        return onErrorReturn(io6.justFunction(item));
    }

    @iya
    @zv1
    @o6e("none")
    public final fr9<T> onTerminateDetach() {
        return dxd.onAssembly(new os9(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> repeat() {
        return repeat(Long.MAX_VALUE);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> repeatUntil(@iya j91 stop) {
        return toFlowable().repeatUntil(stop);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> repeatWhen(@iya im6<? super vw5<Object>, ? extends p1d<?>> handler) {
        return toFlowable().repeatWhen(handler);
    }

    @iya
    @zv1
    @o6e("none")
    public final fr9<T> retry() {
        return retry(Long.MAX_VALUE, io6.alwaysTrue());
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> retryUntil(@iya j91 stop) {
        Objects.requireNonNull(stop, "stop is null");
        return retry(Long.MAX_VALUE, io6.predicateReverseFor(stop));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> retryWhen(@iya im6<? super vw5<Throwable>, ? extends p1d<?>> handler) {
        return toFlowable().retryWhen(handler).singleElement();
    }

    @o6e("none")
    public final void safeSubscribe(@iya yv9<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        subscribe(new j2e(observer));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> startWith(@iya zh2 other) {
        Objects.requireNonNull(other, "other is null");
        return vw5.concat(he2.wrap(other).toFlowable(), toFlowable());
    }

    @iya
    @o6e("none")
    public final o84 subscribe() {
        return subscribe(io6.emptyConsumer(), io6.f, io6.c);
    }

    public abstract void subscribeActual(@iya yv9<? super T> observer);

    @zv1
    @o6e("custom")
    @iya
    public final fr9<T> subscribeOn(@iya e6e scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new sw9(this, scheduler));
    }

    @zv1
    @o6e("none")
    @iya
    public final <E extends yv9<? super T>> E subscribeWith(E observer) {
        subscribe(observer);
        return observer;
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> switchIfEmpty(@iya nw9<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new uw9(this, other));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> fr9<T> takeUntil(@iya nw9<U> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new yw9(this, other));
    }

    @iya
    @zv1
    @o6e("none")
    public final b0g<T> test() {
        b0g<T> b0gVar = new b0g<>();
        subscribe(b0gVar);
        return b0gVar;
    }

    @iya
    @zv1
    @o6e("io.reactivex:computation")
    public final fr9<bcg<T>> timeInterval() {
        return timeInterval(TimeUnit.MILLISECONDS, u6e.computation());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final fr9<T> timeout(long timeout, @iya TimeUnit unit) {
        return timeout(timeout, unit, u6e.computation());
    }

    @iya
    @zv1
    @o6e("io.reactivex:computation")
    public final fr9<bcg<T>> timestamp() {
        return timestamp(TimeUnit.MILLISECONDS, u6e.computation());
    }

    @zv1
    @o6e("none")
    public final <R> R to(@iya wr9<T, ? extends R> converter) {
        Objects.requireNonNull(converter, "converter is null");
        return converter.apply(this);
    }

    @iya
    @zv1
    @o6e("none")
    public final CompletionStage<T> toCompletionStage() {
        return (CompletionStage) subscribeWith(new aj2(false, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> toFlowable() {
        return this instanceof lo6 ? ((lo6) this).fuseToFlowable() : dxd.onAssembly(new jx9(this));
    }

    @iya
    @zv1
    @o6e("none")
    public final Future<T> toFuture() {
        return (Future) subscribeWith(new dp6());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @iya
    @zv1
    @o6e("none")
    public final c4b<T> toObservable() {
        return this instanceof po6 ? ((po6) this).fuseToObservable() : dxd.onAssembly(new lx9(this));
    }

    @iya
    @zv1
    @o6e("none")
    public final oxe<T> toSingle() {
        return dxd.onAssembly(new px9(this, null));
    }

    @zv1
    @o6e("custom")
    @iya
    public final fr9<T> unsubscribeOn(@iya e6e scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new vx9(this, scheduler));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U, R> fr9<R> zipWith(@iya nw9<? extends U> other, @iya ez0<? super T, ? super U, ? extends R> zipper) {
        Objects.requireNonNull(other, "other is null");
        return zip(this, other, zipper);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatDelayError(@iya p1d<? extends nw9<? extends T>> sources) {
        return vw5.fromPublisher(sources).concatMapMaybeDelayError(io6.identity());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEager(@iya Iterable<? extends nw9<? extends T>> sources, int maxConcurrency) {
        return vw5.fromIterable(sources).concatMapEagerDelayError(mx9.instance(), false, maxConcurrency, 1);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEagerDelayError(@iya Iterable<? extends nw9<? extends T>> sources, int maxConcurrency) {
        return vw5.fromIterable(sources).concatMapEagerDelayError(mx9.instance(), true, maxConcurrency, 1);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya p1d<? extends nw9<? extends T>> sources) {
        return merge(sources, Integer.MAX_VALUE);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya p1d<? extends nw9<? extends T>> sources) {
        return mergeDelayError(sources, Integer.MAX_VALUE);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<Boolean> sequenceEqual(@iya nw9<? extends T> source1, @iya nw9<? extends T> source2, @iya hz0<? super T, ? super T> isEqual) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(isEqual, "isEqual is null");
        return dxd.onAssembly(new gt9(source1, source2, isEqual));
    }

    @zv1
    @o6e("custom")
    @iya
    public static fr9<Long> timer(long delay, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new hx9(Math.max(0L, delay), unit, scheduler));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, D> fr9<T> using(@iya sqf<? extends D> resourceSupplier, @iya im6<? super D, ? extends nw9<? extends T>> sourceSupplier, @iya tu2<? super D> resourceCleanup, boolean eager) {
        Objects.requireNonNull(resourceSupplier, "resourceSupplier is null");
        Objects.requireNonNull(sourceSupplier, "sourceSupplier is null");
        Objects.requireNonNull(resourceCleanup, "resourceCleanup is null");
        return dxd.onAssembly(new xx9(resourceSupplier, sourceSupplier, resourceCleanup, eager));
    }

    @o6e("none")
    public final void blockingSubscribe(@iya tu2<? super T> onSuccess) {
        blockingSubscribe(onSuccess, io6.e, io6.c);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final fr9<T> delay(long time, @iya TimeUnit unit, boolean delayError) {
        return delay(time, unit, u6e.computation(), delayError);
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> onErrorComplete(@iya tqc<? super Throwable> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new bw9(this, predicate));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> repeat(long times) {
        return toFlowable().repeat(times);
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> retry(@iya hz0<? super Integer, ? super Throwable> predicate) {
        return toFlowable().retry(predicate).singleElement();
    }

    @zv1
    @o6e("none")
    @iya
    public final o84 subscribe(@iya tu2<? super T> onSuccess) {
        return subscribe(onSuccess, io6.f, io6.c);
    }

    @zv1
    @o6e("custom")
    @iya
    public final fr9<bcg<T>> timeInterval(@iya e6e scheduler) {
        return timeInterval(TimeUnit.MILLISECONDS, scheduler);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final fr9<T> timeout(long timeout, @iya TimeUnit unit, @iya nw9<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return timeout(timeout, unit, u6e.computation(), fallback);
    }

    @zv1
    @o6e("custom")
    @iya
    public final fr9<bcg<T>> timestamp(@iya e6e scheduler) {
        return timestamp(TimeUnit.MILLISECONDS, scheduler);
    }

    @zv1
    @o6e("none")
    @iya
    public final CompletionStage<T> toCompletionStage(@h1b T defaultItem) {
        return (CompletionStage) subscribeWith(new aj2(true, defaultItem));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya nw9<? extends T> source1, @iya nw9<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return concatArray(source1, source2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatDelayError(@iya p1d<? extends nw9<? extends T>> sources, int prefetch) {
        return vw5.fromPublisher(sources).concatMapMaybeDelayError(io6.identity(), true, prefetch);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEager(@iya p1d<? extends nw9<? extends T>> sources) {
        return vw5.fromPublisher(sources).concatMapEager(mx9.instance());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEagerDelayError(@iya p1d<? extends nw9<? extends T>> sources) {
        return vw5.fromPublisher(sources).concatMapEagerDelayError(mx9.instance(), true);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> error(@iya sqf<? extends Throwable> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return dxd.onAssembly(new jt9(supplier));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> fromFuture(@iya Future<? extends T> future, long timeout, @iya TimeUnit unit) {
        Objects.requireNonNull(future, "future is null");
        Objects.requireNonNull(unit, "unit is null");
        return dxd.onAssembly(new ru9(future, timeout, unit));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya p1d<? extends nw9<? extends T>> sources, int maxConcurrency) {
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        return dxd.onAssembly(new i16(sources, io6.identity(), false, maxConcurrency));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya p1d<? extends nw9<? extends T>> sources, int maxConcurrency) {
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        return dxd.onAssembly(new i16(sources, io6.identity(), true, maxConcurrency));
    }

    @o6e("none")
    public final void blockingSubscribe(@iya tu2<? super T> onSuccess, @iya tu2<? super Throwable> onError) {
        blockingSubscribe(onSuccess, onError, io6.c);
    }

    @zv1
    @o6e("custom")
    @iya
    public final fr9<T> delay(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return delay(time, unit, scheduler, false);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final fr9<T> delaySubscription(long time, @iya TimeUnit unit) {
        return delaySubscription(time, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> fr9<R> flatMap(@iya im6<? super T, ? extends nw9<? extends R>> onSuccessMapper, @iya im6<? super Throwable, ? extends nw9<? extends R>> onErrorMapper, @iya sqf<? extends nw9<? extends R>> onCompleteSupplier) {
        Objects.requireNonNull(onSuccessMapper, "onSuccessMapper is null");
        Objects.requireNonNull(onErrorMapper, "onErrorMapper is null");
        Objects.requireNonNull(onCompleteSupplier, "onCompleteSupplier is null");
        return dxd.onAssembly(new yt9(this, onSuccessMapper, onErrorMapper, onCompleteSupplier));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> retry(long times) {
        return retry(times, io6.alwaysTrue());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> startWith(@iya n2f<T> other) {
        Objects.requireNonNull(other, "other is null");
        return vw5.concat(oxe.wrap(other).toFlowable(), toFlowable());
    }

    @zv1
    @o6e("none")
    @iya
    public final o84 subscribe(@iya tu2<? super T> onSuccess, @iya tu2<? super Throwable> onError) {
        return subscribe(onSuccess, onError, io6.c);
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> switchIfEmpty(@iya n2f<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new ww9(this, other));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <U> fr9<T> takeUntil(@iya p1d<U> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new ax9(this, other));
    }

    @zv1
    @o6e("none")
    @iya
    public final b0g<T> test(boolean dispose) {
        b0g<T> b0gVar = new b0g<>();
        if (dispose) {
            b0gVar.dispose();
        }
        subscribe(b0gVar);
        return b0gVar;
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final fr9<bcg<T>> timeInterval(@iya TimeUnit unit) {
        return timeInterval(unit, u6e.computation());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final fr9<bcg<T>> timestamp(@iya TimeUnit unit) {
        return timestamp(unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEager(@iya p1d<? extends nw9<? extends T>> sources, int maxConcurrency) {
        return vw5.fromPublisher(sources).concatMapEager(mx9.instance(), maxConcurrency, 1);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEagerDelayError(@iya p1d<? extends nw9<? extends T>> sources, int maxConcurrency) {
        return vw5.fromPublisher(sources).concatMapEagerDelayError(mx9.instance(), true, maxConcurrency, 1);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, R> fr9<R> zip(@iya nw9<? extends T1> source1, @iya nw9<? extends T2> source2, @iya ez0<? super T1, ? super T2, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), source1, source2);
    }

    @zv1
    @o6e("none")
    @iya
    public final T blockingGet(@iya T t) {
        Objects.requireNonNull(t, "defaultValue is null");
        e61 e61Var = new e61();
        subscribe(e61Var);
        return (T) e61Var.blockingGet(t);
    }

    @o6e("none")
    public final void blockingSubscribe(@iya tu2<? super T> onSuccess, @iya tu2<? super Throwable> onError, @iya k8 onComplete) {
        Objects.requireNonNull(onSuccess, "onSuccess is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        e61 e61Var = new e61();
        subscribe(e61Var);
        e61Var.blockingConsume(onSuccess, onError, onComplete);
    }

    @zv1
    @o6e("custom")
    @iya
    public final fr9<T> delay(long time, @iya TimeUnit unit, @iya e6e scheduler, boolean delayError) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new fs9(this, Math.max(0L, time), unit, scheduler, delayError));
    }

    @zv1
    @o6e("custom")
    @iya
    public final fr9<T> delaySubscription(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return delaySubscription(vw5.timer(time, unit, scheduler));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> retry(long times, @iya tqc<? super Throwable> predicate) {
        return toFlowable().retry(times, predicate).singleElement();
    }

    @zv1
    @o6e("none")
    @iya
    public final o84 subscribe(@iya tu2<? super T> onSuccess, @iya tu2<? super Throwable> onError, @iya k8 onComplete) {
        Objects.requireNonNull(onSuccess, "onSuccess is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        return (o84) subscribeWith(new mr9(onSuccess, onError, onComplete));
    }

    @zv1
    @o6e("custom")
    @iya
    public final fr9<bcg<T>> timeInterval(@iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new bx9(this, unit, scheduler, true));
    }

    @zv1
    @o6e("custom")
    @iya
    public final fr9<T> timeout(long timeout, @iya TimeUnit unit, @iya e6e scheduler, @iya nw9<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return timeout(timer(timeout, unit, scheduler), fallback);
    }

    @zv1
    @o6e("custom")
    @iya
    public final fr9<bcg<T>> timestamp(@iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new bx9(this, unit, scheduler, false));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> retry(@iya tqc<? super Throwable> predicate) {
        return retry(Long.MAX_VALUE, predicate);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> startWith(@iya nw9<T> other) {
        Objects.requireNonNull(other, "other is null");
        return vw5.concat(wrap(other).toFlowable(), toFlowable());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya nw9<? extends T> source1, @iya nw9<? extends T> source2, @iya nw9<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return concatArray(source1, source2, source3);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> fr9<T> merge(@iya nw9<? extends nw9<? extends T>> source) {
        Objects.requireNonNull(source, "source is null");
        return dxd.onAssembly(new hu9(source, io6.identity()));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya nw9<? extends T> source1, @iya nw9<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return mergeArrayDelayError(source1, source2);
    }

    @zv1
    @o6e("custom")
    @iya
    public final fr9<T> timeout(long timeout, @iya TimeUnit unit, @iya e6e scheduler) {
        return timeout(timer(timeout, unit, scheduler));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <U> fr9<T> delay(@iya p1d<U> delayIndicator) {
        Objects.requireNonNull(delayIndicator, "delayIndicator is null");
        return dxd.onAssembly(new hs9(this, delayIndicator));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U, R> fr9<R> flatMap(@iya im6<? super T, ? extends nw9<? extends U>> mapper, @iya ez0<? super T, ? super U, ? extends R> combiner) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return dxd.onAssembly(new qt9(this, mapper, combiner));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> startWith(@iya deb<T> other) {
        Objects.requireNonNull(other, "other is null");
        return c4b.wrap(other).concatWith(toObservable());
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> fr9<T> timeout(@iya nw9<U> timeoutIndicator) {
        Objects.requireNonNull(timeoutIndicator, "timeoutIndicator is null");
        return dxd.onAssembly(new dx9(this, timeoutIndicator, null));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya nw9<? extends T> source1, @iya nw9<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return mergeArray(source1, source2);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, R> fr9<R> zip(@iya nw9<? extends T1> source1, @iya nw9<? extends T2> source2, @iya nw9<? extends T3> source3, @iya zm6<? super T1, ? super T2, ? super T3, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), source1, source2, source3);
    }

    @iya
    @o6e("none")
    public final o84 subscribe(@iya tu2<? super T> onSuccess, @iya tu2<? super Throwable> onError, @iya k8 onComplete, @iya v84 container) {
        Objects.requireNonNull(onSuccess, "onSuccess is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        Objects.requireNonNull(container, "container is null");
        q84 q84Var = new q84(container, onSuccess, onError, onComplete);
        container.add(q84Var);
        subscribe(q84Var);
        return q84Var;
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya nw9<? extends T> source1, @iya nw9<? extends T> source2, @iya nw9<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return mergeArrayDelayError(source1, source2, source3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> startWith(@iya p1d<T> other) {
        Objects.requireNonNull(other, "other is null");
        return toFlowable().startWith(other);
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> fr9<T> timeout(@iya nw9<U> timeoutIndicator, @iya nw9<? extends T> fallback) {
        Objects.requireNonNull(timeoutIndicator, "timeoutIndicator is null");
        Objects.requireNonNull(fallback, "fallback is null");
        return dxd.onAssembly(new dx9(this, timeoutIndicator, fallback));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya nw9<? extends T> source1, @iya nw9<? extends T> source2, @iya nw9<? extends T> source3, @iya nw9<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return concatArray(source1, source2, source3, source4);
    }

    @o6e("none")
    public final void blockingSubscribe(@iya yv9<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        h51 h51Var = new h51();
        observer.onSubscribe(h51Var);
        subscribe(h51Var);
        h51Var.blockingConsume(observer);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya nw9<? extends T> source1, @iya nw9<? extends T> source2, @iya nw9<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return mergeArray(source1, source2, source3);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <U> fr9<T> timeout(@iya p1d<U> timeoutIndicator) {
        Objects.requireNonNull(timeoutIndicator, "timeoutIndicator is null");
        return dxd.onAssembly(new fx9(this, timeoutIndicator, null));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya nw9<? extends T> source1, @iya nw9<? extends T> source2, @iya nw9<? extends T> source3, @iya nw9<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return mergeArrayDelayError(source1, source2, source3, source4);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, T4, R> fr9<R> zip(@iya nw9<? extends T1> source1, @iya nw9<? extends T2> source2, @iya nw9<? extends T3> source3, @iya nw9<? extends T4> source4, @iya dn6<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), source1, source2, source3, source4);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <U> fr9<T> timeout(@iya p1d<U> timeoutIndicator, @iya nw9<? extends T> fallback) {
        Objects.requireNonNull(timeoutIndicator, "timeoutIndicator is null");
        Objects.requireNonNull(fallback, "fallback is null");
        return dxd.onAssembly(new fx9(this, timeoutIndicator, fallback));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya p1d<? extends nw9<? extends T>> sources) {
        return concat(sources, 2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya nw9<? extends T> source1, @iya nw9<? extends T> source2, @iya nw9<? extends T> source3, @iya nw9<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return mergeArray(source1, source2, source3, source4);
    }

    @Override // defpackage.nw9
    @o6e("none")
    public final void subscribe(@iya yv9<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        yv9<? super T> yv9VarOnSubscribe = dxd.onSubscribe(this, observer);
        Objects.requireNonNull(yv9VarOnSubscribe, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            subscribeActual(yv9VarOnSubscribe);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya p1d<? extends nw9<? extends T>> sources, int prefetch) {
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new qy5(sources, io6.identity(), yw4.IMMEDIATE, prefetch));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, T4, T5, R> fr9<R> zip(@iya nw9<? extends T1> source1, @iya nw9<? extends T2> source2, @iya nw9<? extends T3> source3, @iya nw9<? extends T4> source4, @iya nw9<? extends T5> source5, @iya gn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), source1, source2, source3, source4, source5);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, T4, T5, T6, R> fr9<R> zip(@iya nw9<? extends T1> source1, @iya nw9<? extends T2> source2, @iya nw9<? extends T3> source3, @iya nw9<? extends T4> source4, @iya nw9<? extends T5> source5, @iya nw9<? extends T6> source6, @iya jn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), source1, source2, source3, source4, source5, source6);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, R> fr9<R> zip(@iya nw9<? extends T1> source1, @iya nw9<? extends T2> source2, @iya nw9<? extends T3> source3, @iya nw9<? extends T4> source4, @iya nw9<? extends T5> source5, @iya nw9<? extends T6> source6, @iya nw9<? extends T7> source7, @iya mn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), source1, source2, source3, source4, source5, source6, source7);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> fr9<R> zip(@iya nw9<? extends T1> source1, @iya nw9<? extends T2> source2, @iya nw9<? extends T3> source3, @iya nw9<? extends T4> source4, @iya nw9<? extends T5> source5, @iya nw9<? extends T6> source6, @iya nw9<? extends T7> source7, @iya nw9<? extends T8> source8, @iya pn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(source8, "source8 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), source1, source2, source3, source4, source5, source6, source7, source8);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> fr9<R> zip(@iya nw9<? extends T1> source1, @iya nw9<? extends T2> source2, @iya nw9<? extends T3> source3, @iya nw9<? extends T4> source4, @iya nw9<? extends T5> source5, @iya nw9<? extends T6> source6, @iya nw9<? extends T7> source7, @iya nw9<? extends T8> source8, @iya nw9<? extends T9> source9, @iya sn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(source8, "source8 is null");
        Objects.requireNonNull(source9, "source9 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), source1, source2, source3, source4, source5, source6, source7, source8, source9);
    }
}
