package defpackage;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes6.dex */
public abstract class oxe<T> implements n2f<T> {
    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<T> amb(@iya Iterable<? extends n2f<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new rxe(null, sources));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static <T> oxe<T> ambArray(@iya n2f<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return error(v0f.emptyThrower());
        }
        return sources.length == 1 ? wrap(sources[0]) : dxd.onAssembly(new rxe(sources, null));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya Iterable<? extends n2f<? extends T>> sources) {
        return vw5.fromIterable(sources).concatMapSingleDelayError(io6.identity(), false);
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatArray(@iya n2f<? extends T>... sources) {
        return vw5.fromArray(sources).concatMapSingleDelayError(io6.identity(), false);
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatArrayDelayError(@iya n2f<? extends T>... sources) {
        return vw5.fromArray(sources).concatMapSingleDelayError(io6.identity(), true);
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatArrayEager(@iya n2f<? extends T>... sources) {
        return vw5.fromArray(sources).concatMapEager(v0f.toFlowable());
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatArrayEagerDelayError(@iya n2f<? extends T>... sources) {
        return vw5.fromArray(sources).concatMapEagerDelayError(v0f.toFlowable(), true);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatDelayError(@iya Iterable<? extends n2f<? extends T>> sources) {
        return vw5.fromIterable(sources).concatMapSingleDelayError(io6.identity());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEager(@iya Iterable<? extends n2f<? extends T>> sources) {
        return vw5.fromIterable(sources).concatMapEagerDelayError(v0f.toFlowable(), false);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEagerDelayError(@iya Iterable<? extends n2f<? extends T>> sources) {
        return vw5.fromIterable(sources).concatMapEagerDelayError(v0f.toFlowable(), true);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<T> create(@iya q1f<T> source) {
        Objects.requireNonNull(source, "source is null");
        return dxd.onAssembly(new aye(source));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<T> defer(@iya sqf<? extends n2f<? extends T>> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return dxd.onAssembly(new bye(supplier));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<T> error(@iya sqf<? extends Throwable> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return dxd.onAssembly(new qze(supplier));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<T> fromCallable(@iya Callable<? extends T> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return dxd.onAssembly(new k0f(callable));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<T> fromCompletionStage(@iya CompletionStage<T> stage) {
        Objects.requireNonNull(stage, "stage is null");
        return dxd.onAssembly(new m0f(stage));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<T> fromFuture(@iya Future<? extends T> future) {
        return toSingle(vw5.fromFuture(future));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<T> fromMaybe(@iya nw9<T> maybe) {
        Objects.requireNonNull(maybe, "maybe is null");
        return dxd.onAssembly(new px9(maybe, null));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<T> fromObservable(@iya deb<? extends T> observable) {
        Objects.requireNonNull(observable, "observable is null");
        return dxd.onAssembly(new rdb(observable, null));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public static <T> oxe<T> fromPublisher(@iya p1d<? extends T> publisher) {
        Objects.requireNonNull(publisher, "publisher is null");
        return dxd.onAssembly(new o0f(publisher));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<T> fromSupplier(@iya sqf<? extends T> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return dxd.onAssembly(new p0f(supplier));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<T> just(T item) {
        Objects.requireNonNull(item, "item is null");
        return dxd.onAssembly(new w0f(item));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya Iterable<? extends n2f<? extends T>> sources) {
        return vw5.fromIterable(sources).flatMapSingle(io6.identity());
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeArray(n2f<? extends T>... sources) {
        return vw5.fromArray(sources).flatMapSingle(io6.identity(), false, Math.max(1, sources.length));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeArrayDelayError(@iya n2f<? extends T>... sources) {
        return vw5.fromArray(sources).flatMapSingle(io6.identity(), true, Math.max(1, sources.length));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya Iterable<? extends n2f<? extends T>> sources) {
        return vw5.fromIterable(sources).flatMapSingle(io6.identity(), true, Integer.MAX_VALUE);
    }

    @iya
    @zv1
    @o6e("none")
    public static <T> oxe<T> never() {
        return dxd.onAssembly(h1f.a);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<Boolean> sequenceEqual(@iya n2f<? extends T> source1, @iya n2f<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return dxd.onAssembly(new pze(source1, source2));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> switchOnNext(@iya p1d<? extends n2f<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new i86(sources, io6.identity(), false));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> switchOnNextDelayError(@iya p1d<? extends n2f<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new i86(sources, io6.identity(), true));
    }

    private oxe<T> timeout0(final long timeout, final TimeUnit unit, final e6e scheduler, final n2f<? extends T> fallback) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new x2f(this, timeout, unit, scheduler, fallback));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public static oxe<Long> timer(long delay, @iya TimeUnit unit) {
        return timer(delay, unit, u6e.computation());
    }

    @iya
    private static <T> oxe<T> toSingle(@iya vw5<T> source) {
        return dxd.onAssembly(new f76(source, null));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<T> unsafeCreate(@iya n2f<T> onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        if (onSubscribe instanceof oxe) {
            throw new IllegalArgumentException("unsafeCreate(Single) should be upgraded");
        }
        return dxd.onAssembly(new q0f(onSubscribe));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, U> oxe<T> using(@iya sqf<U> resourceSupplier, @iya im6<? super U, ? extends n2f<? extends T>> sourceSupplier, @iya tu2<? super U> resourceCleanup) {
        return using(resourceSupplier, sourceSupplier, resourceCleanup, true);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<T> wrap(@iya n2f<T> source) {
        Objects.requireNonNull(source, "source is null");
        return source instanceof oxe ? dxd.onAssembly((oxe) source) : dxd.onAssembly(new q0f(source));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, R> oxe<R> zip(@iya Iterable<? extends n2f<? extends T>> sources, @iya im6<? super Object[], ? extends R> zipper) {
        Objects.requireNonNull(zipper, "zipper is null");
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new o3f(sources, zipper));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static <T, R> oxe<R> zipArray(@iya im6<? super Object[], ? extends R> zipper, @iya n2f<? extends T>... sources) {
        Objects.requireNonNull(zipper, "zipper is null");
        Objects.requireNonNull(sources, "sources is null");
        return sources.length == 0 ? error(new NoSuchElementException()) : dxd.onAssembly(new m3f(sources, zipper));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> ambWith(@iya n2f<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return ambArray(this, other);
    }

    @iya
    @zv1
    @o6e("none")
    public final T blockingGet() {
        e61 e61Var = new e61();
        subscribe(e61Var);
        return (T) e61Var.blockingGet();
    }

    @o6e("none")
    public final void blockingSubscribe() {
        blockingSubscribe(io6.emptyConsumer(), io6.e);
    }

    @iya
    @zv1
    @o6e("none")
    public final oxe<T> cache() {
        return dxd.onAssembly(new txe(this));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> oxe<U> cast(@iya Class<? extends U> cls) {
        Objects.requireNonNull(cls, "clazz is null");
        return (oxe<U>) map(io6.castFunction(cls));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> oxe<R> compose(@iya e3f<? super T, ? extends R> transformer) {
        Objects.requireNonNull(transformer, "transformer is null");
        return wrap(transformer.apply(this));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> oxe<R> concatMap(@iya im6<? super T, ? extends n2f<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new tze(this, mapper));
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
    public final <R> fr9<R> concatMapMaybe(@iya im6<? super T, ? extends nw9<? extends R>> mapper) {
        return flatMapMaybe(mapper);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> concatWith(@iya n2f<? extends T> other) {
        return concat(this, other);
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<Boolean> contains(@iya Object item) {
        return contains(item, e3b.equalsPredicate());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final oxe<T> delay(long time, @iya TimeUnit unit) {
        return delay(time, unit, u6e.computation(), false);
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> delaySubscription(@iya zh2 subscriptionIndicator) {
        Objects.requireNonNull(subscriptionIndicator, "subscriptionIndicator is null");
        return dxd.onAssembly(new gye(this, subscriptionIndicator));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> fr9<R> dematerialize(@iya im6<? super T, oza<R>> selector) {
        Objects.requireNonNull(selector, "selector is null");
        return dxd.onAssembly(new oye(this, selector));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> doAfterSuccess(@iya tu2<? super T> onAfterSuccess) {
        Objects.requireNonNull(onAfterSuccess, "onAfterSuccess is null");
        return dxd.onAssembly(new sye(this, onAfterSuccess));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> doAfterTerminate(@iya k8 onAfterTerminate) {
        Objects.requireNonNull(onAfterTerminate, "onAfterTerminate is null");
        return dxd.onAssembly(new uye(this, onAfterTerminate));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> doFinally(@iya k8 onFinally) {
        Objects.requireNonNull(onFinally, "onFinally is null");
        return dxd.onAssembly(new wye(this, onFinally));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> doOnDispose(@iya k8 onDispose) {
        Objects.requireNonNull(onDispose, "onDispose is null");
        return dxd.onAssembly(new yye(this, onDispose));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> doOnError(@iya tu2<? super Throwable> onError) {
        Objects.requireNonNull(onError, "onError is null");
        return dxd.onAssembly(new aze(this, onError));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> doOnEvent(@iya az0<? super T, ? super Throwable> onEvent) {
        Objects.requireNonNull(onEvent, "onEvent is null");
        return dxd.onAssembly(new cze(this, onEvent));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> doOnLifecycle(@iya tu2<? super o84> onSubscribe, @iya k8 onDispose) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        Objects.requireNonNull(onDispose, "onDispose is null");
        return dxd.onAssembly(new dze(this, onSubscribe, onDispose));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> doOnSubscribe(@iya tu2<? super o84> onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        return dxd.onAssembly(new fze(this, onSubscribe));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> doOnSuccess(@iya tu2<? super T> onSuccess) {
        Objects.requireNonNull(onSuccess, "onSuccess is null");
        return dxd.onAssembly(new hze(this, onSuccess));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> doOnTerminate(@iya k8 onTerminate) {
        Objects.requireNonNull(onTerminate, "onTerminate is null");
        return dxd.onAssembly(new jze(this, onTerminate));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> filter(@iya tqc<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new ot9(this, predicate));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> oxe<R> flatMap(@iya im6<? super T, ? extends n2f<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new tze(this, mapper));
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 flatMapCompletable(@iya im6<? super T, ? extends zh2> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new wze(this, mapper));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> fr9<R> flatMapMaybe(@iya im6<? super T, ? extends nw9<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new c0f(this, mapper));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> flatMapObservable(@iya im6<? super T, ? extends deb<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new f0f(this, mapper));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> flatMapPublisher(@iya im6<? super T, ? extends p1d<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new h0f(this, mapper));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U> vw5<U> flattenAsFlowable(@iya im6<? super T, ? extends Iterable<? extends U>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new yze(this, mapper));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> c4b<U> flattenAsObservable(@iya im6<? super T, ? extends Iterable<? extends U>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new a0f(this, mapper));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> flattenStreamAsFlowable(@iya im6<? super T, ? extends Stream<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new i0f(this, mapper));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> flattenStreamAsObservable(@iya im6<? super T, ? extends Stream<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new j0f(this, mapper));
    }

    @iya
    @zv1
    @o6e("none")
    public final oxe<T> hide() {
        return dxd.onAssembly(new t0f(this));
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 ignoreElement() {
        return dxd.onAssembly(new mg2(this));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> oxe<R> lift(@iya s1f<? extends R, ? super T> lift) {
        Objects.requireNonNull(lift, "lift is null");
        return dxd.onAssembly(new y0f(this, lift));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> oxe<R> map(@iya im6<? super T, ? extends R> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new d1f(this, mapper));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> fr9<R> mapOptional(@iya im6<? super T, Optional<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new e1f(this, mapper));
    }

    @iya
    @zv1
    @o6e("none")
    public final oxe<oza<T>> materialize() {
        return dxd.onAssembly(new f1f(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> mergeWith(@iya n2f<? extends T> other) {
        return merge(this, other);
    }

    @zv1
    @o6e("custom")
    @iya
    public final oxe<T> observeOn(@iya e6e scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new k1f(this, scheduler));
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
    public final oxe<T> onErrorResumeNext(@iya im6<? super Throwable, ? extends n2f<? extends T>> fallbackSupplier) {
        Objects.requireNonNull(fallbackSupplier, "fallbackSupplier is null");
        return dxd.onAssembly(new c2f(this, fallbackSupplier));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> onErrorResumeWith(@iya n2f<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return onErrorResumeNext(io6.justFunction(fallback));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> onErrorReturn(@iya im6<Throwable, ? extends T> itemSupplier) {
        Objects.requireNonNull(itemSupplier, "itemSupplier is null");
        return dxd.onAssembly(new p1f(this, itemSupplier, null));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> onErrorReturnItem(@iya T item) {
        Objects.requireNonNull(item, "item is null");
        return dxd.onAssembly(new p1f(this, null, item));
    }

    @iya
    @zv1
    @o6e("none")
    public final oxe<T> onTerminateDetach() {
        return dxd.onAssembly(new qye(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> repeat() {
        return toFlowable().repeat();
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
    public final oxe<T> retry() {
        return toSingle(toFlowable().retry());
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> retryUntil(@iya j91 stop) {
        Objects.requireNonNull(stop, "stop is null");
        return retry(Long.MAX_VALUE, io6.predicateReverseFor(stop));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> retryWhen(@iya im6<? super vw5<Throwable>, ? extends p1d<?>> handler) {
        return toSingle(toFlowable().retryWhen(handler));
    }

    @o6e("none")
    public final void safeSubscribe(@iya l1f<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        subscribe(new o2e(observer));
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
        return subscribe(io6.emptyConsumer(), io6.f);
    }

    public abstract void subscribeActual(@iya l1f<? super T> observer);

    @zv1
    @o6e("custom")
    @iya
    public final oxe<T> subscribeOn(@iya e6e scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new s2f(this, scheduler));
    }

    @zv1
    @o6e("none")
    @iya
    public final <E extends l1f<? super T>> E subscribeWith(E observer) {
        subscribe(observer);
        return observer;
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> takeUntil(@iya zh2 other) {
        Objects.requireNonNull(other, "other is null");
        return takeUntil(new li2(other));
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
    public final oxe<bcg<T>> timeInterval() {
        return timeInterval(TimeUnit.MILLISECONDS, u6e.computation());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final oxe<T> timeout(long timeout, @iya TimeUnit unit) {
        return timeout0(timeout, unit, u6e.computation(), null);
    }

    @iya
    @zv1
    @o6e("io.reactivex:computation")
    public final oxe<bcg<T>> timestamp() {
        return timestamp(TimeUnit.MILLISECONDS, u6e.computation());
    }

    @zv1
    @o6e("none")
    public final <R> R to(@iya xxe<T, ? extends R> converter) {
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
        return this instanceof lo6 ? ((lo6) this).fuseToFlowable() : dxd.onAssembly(new b3f(this));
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
    public final fr9<T> toMaybe() {
        return this instanceof no6 ? ((no6) this).fuseToMaybe() : dxd.onAssembly(new wu9(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @iya
    @zv1
    @o6e("none")
    public final c4b<T> toObservable() {
        return this instanceof po6 ? ((po6) this).fuseToObservable() : dxd.onAssembly(new d3f(this));
    }

    @zv1
    @o6e("custom")
    @iya
    public final oxe<T> unsubscribeOn(@iya e6e scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new h3f(this, scheduler));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U, R> oxe<R> zipWith(@iya n2f<U> other, @iya ez0<? super T, ? super U, ? extends R> zipper) {
        return zip(this, other, zipper);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concat(@iya deb<? extends n2f<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new w5b(sources, io6.identity(), yw4.IMMEDIATE, 2));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatDelayError(@iya p1d<? extends n2f<? extends T>> sources) {
        return vw5.fromPublisher(sources).concatMapSingleDelayError(io6.identity());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEager(@iya Iterable<? extends n2f<? extends T>> sources, int maxConcurrency) {
        return vw5.fromIterable(sources).concatMapEagerDelayError(v0f.toFlowable(), false, maxConcurrency, 1);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEagerDelayError(@iya Iterable<? extends n2f<? extends T>> sources, int maxConcurrency) {
        return vw5.fromIterable(sources).concatMapEagerDelayError(v0f.toFlowable(), true, maxConcurrency, 1);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<T> fromFuture(@iya Future<? extends T> future, long timeout, @iya TimeUnit unit) {
        return toSingle(vw5.fromFuture(future, timeout, unit));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya p1d<? extends n2f<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new m16(sources, io6.identity(), false, Integer.MAX_VALUE));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya p1d<? extends n2f<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new m16(sources, io6.identity(), true, Integer.MAX_VALUE));
    }

    @zv1
    @o6e("custom")
    @iya
    public static oxe<Long> timer(long delay, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new z2f(delay, unit, scheduler));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, U> oxe<T> using(@iya sqf<U> resourceSupplier, @iya im6<? super U, ? extends n2f<? extends T>> sourceSupplier, @iya tu2<? super U> resourceCleanup, boolean eager) {
        Objects.requireNonNull(resourceSupplier, "resourceSupplier is null");
        Objects.requireNonNull(sourceSupplier, "sourceSupplier is null");
        Objects.requireNonNull(resourceCleanup, "resourceCleanup is null");
        return dxd.onAssembly(new j3f(resourceSupplier, sourceSupplier, resourceCleanup, eager));
    }

    @o6e("none")
    public final void blockingSubscribe(@iya tu2<? super T> onSuccess) {
        blockingSubscribe(onSuccess, io6.e);
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<Boolean> contains(@iya Object item, @iya hz0<Object, Object> comparer) {
        Objects.requireNonNull(item, "item is null");
        Objects.requireNonNull(comparer, "comparer is null");
        return dxd.onAssembly(new wxe(this, item, comparer));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final oxe<T> delay(long time, @iya TimeUnit unit, boolean delayError) {
        return delay(time, unit, u6e.computation(), delayError);
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> onErrorComplete(@iya tqc<? super Throwable> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new n1f(this, predicate));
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
    public final oxe<T> retry(long times) {
        return toSingle(toFlowable().retry(times));
    }

    @zv1
    @o6e("none")
    @iya
    public final o84 subscribe(@iya az0<? super T, ? super Throwable> onCallback) {
        Objects.requireNonNull(onCallback, "onCallback is null");
        cz0 cz0Var = new cz0(onCallback);
        subscribe(cz0Var);
        return cz0Var;
    }

    @zv1
    @o6e("custom")
    @iya
    public final oxe<bcg<T>> timeInterval(@iya e6e scheduler) {
        return timeInterval(TimeUnit.MILLISECONDS, scheduler);
    }

    @zv1
    @o6e("custom")
    @iya
    public final oxe<T> timeout(long timeout, @iya TimeUnit unit, @iya e6e scheduler) {
        return timeout0(timeout, unit, scheduler, null);
    }

    @zv1
    @o6e("custom")
    @iya
    public final oxe<bcg<T>> timestamp(@iya e6e scheduler) {
        return timestamp(TimeUnit.MILLISECONDS, scheduler);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatDelayError(@iya p1d<? extends n2f<? extends T>> sources, int prefetch) {
        return vw5.fromPublisher(sources).concatMapSingleDelayError(io6.identity(), true, prefetch);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEager(@iya p1d<? extends n2f<? extends T>> sources) {
        return vw5.fromPublisher(sources).concatMapEager(v0f.toFlowable());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEagerDelayError(@iya p1d<? extends n2f<? extends T>> sources) {
        return vw5.fromPublisher(sources).concatMapEagerDelayError(v0f.toFlowable(), true);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<T> error(@iya Throwable throwable) {
        Objects.requireNonNull(throwable, "throwable is null");
        return error((sqf<? extends Throwable>) io6.justSupplier(throwable));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<T> fromMaybe(@iya nw9<T> maybe, @iya T defaultItem) {
        Objects.requireNonNull(maybe, "maybe is null");
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return dxd.onAssembly(new px9(maybe, defaultItem));
    }

    @o6e("none")
    public final void blockingSubscribe(@iya tu2<? super T> onSuccess, @iya tu2<? super Throwable> onError) {
        Objects.requireNonNull(onSuccess, "onSuccess is null");
        Objects.requireNonNull(onError, "onError is null");
        e61 e61Var = new e61();
        subscribe(e61Var);
        e61Var.blockingConsume(onSuccess, onError, io6.c);
    }

    @zv1
    @o6e("custom")
    @iya
    public final oxe<T> delay(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return delay(time, unit, scheduler, false);
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> oxe<T> delaySubscription(@iya n2f<U> subscriptionIndicator) {
        Objects.requireNonNull(subscriptionIndicator, "subscriptionIndicator is null");
        return dxd.onAssembly(new mye(this, subscriptionIndicator));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U, R> oxe<R> flatMap(@iya im6<? super T, ? extends n2f<? extends U>> mapper, @iya ez0<? super T, ? super U, ? extends R> combiner) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return dxd.onAssembly(new uze(this, mapper, combiner));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> retry(@iya hz0<? super Integer, ? super Throwable> predicate) {
        return toSingle(toFlowable().retry(predicate));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> startWith(@iya n2f<T> other) {
        Objects.requireNonNull(other, "other is null");
        return vw5.concat(wrap(other).toFlowable(), toFlowable());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <E> oxe<T> takeUntil(@iya p1d<E> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new u2f(this, other));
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
    public final oxe<bcg<T>> timeInterval(@iya TimeUnit unit) {
        return timeInterval(unit, u6e.computation());
    }

    @zv1
    @o6e("custom")
    @iya
    public final oxe<T> timeout(long timeout, @iya TimeUnit unit, @iya e6e scheduler, @iya n2f<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return timeout0(timeout, unit, scheduler, fallback);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final oxe<bcg<T>> timestamp(@iya TimeUnit unit) {
        return timestamp(unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya p1d<? extends n2f<? extends T>> sources) {
        return concat(sources, 2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEager(@iya p1d<? extends n2f<? extends T>> sources, int maxConcurrency) {
        return vw5.fromPublisher(sources).concatMapEager(v0f.toFlowable(), maxConcurrency, 1);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEagerDelayError(@iya p1d<? extends n2f<? extends T>> sources, int maxConcurrency) {
        return vw5.fromPublisher(sources).concatMapEagerDelayError(v0f.toFlowable(), true, maxConcurrency, 1);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<T> merge(@iya n2f<? extends n2f<? extends T>> source) {
        Objects.requireNonNull(source, "source is null");
        return dxd.onAssembly(new tze(source, io6.identity()));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya n2f<? extends T> source1, @iya n2f<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return vw5.fromArray(source1, source2).flatMapSingle(io6.identity(), true, Integer.MAX_VALUE);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, R> oxe<R> zip(@iya n2f<? extends T1> source1, @iya n2f<? extends T2> source2, @iya ez0<? super T1, ? super T2, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), source1, source2);
    }

    @zv1
    @o6e("custom")
    @iya
    public final oxe<T> delay(long time, @iya TimeUnit unit, @iya e6e scheduler, boolean delayError) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new eye(this, time, unit, scheduler, delayError));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> retry(long times, @iya tqc<? super Throwable> predicate) {
        return toSingle(toFlowable().retry(times, predicate));
    }

    @zv1
    @o6e("custom")
    @iya
    public final oxe<bcg<T>> timeInterval(@iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new v2f(this, unit, scheduler, true));
    }

    @zv1
    @o6e("custom")
    @iya
    public final oxe<bcg<T>> timestamp(@iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new v2f(this, unit, scheduler, false));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya p1d<? extends n2f<? extends T>> sources, int prefetch) {
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new vy5(sources, io6.identity(), yw4.IMMEDIATE, prefetch));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> oxe<T> delaySubscription(@iya deb<U> subscriptionIndicator) {
        Objects.requireNonNull(subscriptionIndicator, "subscriptionIndicator is null");
        return dxd.onAssembly(new iye(this, subscriptionIndicator));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> retry(@iya tqc<? super Throwable> predicate) {
        return toSingle(toFlowable().retry(predicate));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> startWith(@iya nw9<T> other) {
        Objects.requireNonNull(other, "other is null");
        return vw5.concat(fr9.wrap(other).toFlowable(), toFlowable());
    }

    @zv1
    @o6e("none")
    @iya
    public final o84 subscribe(@iya tu2<? super T> onSuccess) {
        return subscribe(onSuccess, io6.f);
    }

    @zv1
    @o6e("none")
    @iya
    public final <E> oxe<T> takeUntil(@iya n2f<? extends E> other) {
        Objects.requireNonNull(other, "other is null");
        return takeUntil(new b3f(other));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final oxe<T> timeout(long timeout, @iya TimeUnit unit, @iya n2f<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return timeout0(timeout, unit, u6e.computation(), fallback);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya n2f<? extends T> source1, @iya n2f<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return vw5.fromArray(source1, source2).flatMapSingle(io6.identity(), false, Integer.MAX_VALUE);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> oxe<R> flatMap(@iya im6<? super T, ? extends n2f<? extends R>> onSuccessMapper, @iya im6<? super Throwable, ? extends n2f<? extends R>> onErrorMapper) {
        Objects.requireNonNull(onSuccessMapper, "onSuccessMapper is null");
        Objects.requireNonNull(onErrorMapper, "onErrorMapper is null");
        return dxd.onAssembly(new d0f(this, onSuccessMapper, onErrorMapper));
    }

    @zv1
    @o6e("none")
    @iya
    public final o84 subscribe(@iya tu2<? super T> onSuccess, @iya tu2<? super Throwable> onError) {
        Objects.requireNonNull(onSuccess, "onSuccess is null");
        Objects.requireNonNull(onError, "onError is null");
        xu2 xu2Var = new xu2(onSuccess, onError);
        subscribe(xu2Var);
        return xu2Var;
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya n2f<? extends T> source1, @iya n2f<? extends T> source2, @iya n2f<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return vw5.fromArray(source1, source2, source3).flatMapSingle(io6.identity(), true, Integer.MAX_VALUE);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U> oxe<T> delaySubscription(@iya p1d<U> subscriptionIndicator) {
        Objects.requireNonNull(subscriptionIndicator, "subscriptionIndicator is null");
        return dxd.onAssembly(new kye(this, subscriptionIndicator));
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
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya n2f<? extends T> source1, @iya n2f<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return vw5.fromArray(source1, source2).concatMapSingleDelayError(io6.identity(), false);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, R> oxe<R> zip(@iya n2f<? extends T1> source1, @iya n2f<? extends T2> source2, @iya n2f<? extends T3> source3, @iya zm6<? super T1, ? super T2, ? super T3, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), source1, source2, source3);
    }

    @o6e("none")
    public final void blockingSubscribe(@iya l1f<? super T> observer) {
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
    public static <T> vw5<T> merge(@iya n2f<? extends T> source1, @iya n2f<? extends T> source2, @iya n2f<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return vw5.fromArray(source1, source2, source3).flatMapSingle(io6.identity(), false, Integer.MAX_VALUE);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final oxe<T> delaySubscription(long time, @iya TimeUnit unit) {
        return delaySubscription(time, unit, u6e.computation());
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
    @o6e("custom")
    @iya
    public final oxe<T> delaySubscription(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return delaySubscription(c4b.timer(time, unit, scheduler));
    }

    @iya
    @o6e("none")
    public final o84 subscribe(@iya tu2<? super T> onSuccess, @iya tu2<? super Throwable> onError, @iya v84 container) {
        Objects.requireNonNull(onSuccess, "onSuccess is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(container, "container is null");
        q84 q84Var = new q84(container, onSuccess, onError, io6.c);
        container.add(q84Var);
        subscribe(q84Var);
        return q84Var;
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya n2f<? extends T> source1, @iya n2f<? extends T> source2, @iya n2f<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return vw5.fromArray(source1, source2, source3).concatMapSingleDelayError(io6.identity(), false);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya n2f<? extends T> source1, @iya n2f<? extends T> source2, @iya n2f<? extends T> source3, @iya n2f<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return vw5.fromArray(source1, source2, source3, source4).flatMapSingle(io6.identity(), true, Integer.MAX_VALUE);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya n2f<? extends T> source1, @iya n2f<? extends T> source2, @iya n2f<? extends T> source3, @iya n2f<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return vw5.fromArray(source1, source2, source3, source4).flatMapSingle(io6.identity(), false, Integer.MAX_VALUE);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, T4, R> oxe<R> zip(@iya n2f<? extends T1> source1, @iya n2f<? extends T2> source2, @iya n2f<? extends T3> source3, @iya n2f<? extends T4> source4, @iya dn6<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), source1, source2, source3, source4);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya n2f<? extends T> source1, @iya n2f<? extends T> source2, @iya n2f<? extends T> source3, @iya n2f<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return vw5.fromArray(source1, source2, source3, source4).concatMapSingleDelayError(io6.identity(), false);
    }

    @Override // defpackage.n2f
    @o6e("none")
    public final void subscribe(@iya l1f<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        l1f<? super T> l1fVarOnSubscribe = dxd.onSubscribe(this, observer);
        Objects.requireNonNull(l1fVarOnSubscribe, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            subscribeActual(l1fVarOnSubscribe);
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
    @iya
    public static <T1, T2, T3, T4, T5, R> oxe<R> zip(@iya n2f<? extends T1> source1, @iya n2f<? extends T2> source2, @iya n2f<? extends T3> source3, @iya n2f<? extends T4> source4, @iya n2f<? extends T5> source5, @iya gn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> zipper) {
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
    public static <T1, T2, T3, T4, T5, T6, R> oxe<R> zip(@iya n2f<? extends T1> source1, @iya n2f<? extends T2> source2, @iya n2f<? extends T3> source3, @iya n2f<? extends T4> source4, @iya n2f<? extends T5> source5, @iya n2f<? extends T6> source6, @iya jn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> zipper) {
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
    public static <T1, T2, T3, T4, T5, T6, T7, R> oxe<R> zip(@iya n2f<? extends T1> source1, @iya n2f<? extends T2> source2, @iya n2f<? extends T3> source3, @iya n2f<? extends T4> source4, @iya n2f<? extends T5> source5, @iya n2f<? extends T6> source6, @iya n2f<? extends T7> source7, @iya mn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> zipper) {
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
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> oxe<R> zip(@iya n2f<? extends T1> source1, @iya n2f<? extends T2> source2, @iya n2f<? extends T3> source3, @iya n2f<? extends T4> source4, @iya n2f<? extends T5> source5, @iya n2f<? extends T6> source6, @iya n2f<? extends T7> source7, @iya n2f<? extends T8> source8, @iya pn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> zipper) {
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
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> oxe<R> zip(@iya n2f<? extends T1> source1, @iya n2f<? extends T2> source2, @iya n2f<? extends T3> source3, @iya n2f<? extends T4> source4, @iya n2f<? extends T5> source5, @iya n2f<? extends T6> source6, @iya n2f<? extends T7> source7, @iya n2f<? extends T8> source8, @iya n2f<? extends T9> source9, @iya sn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> zipper) {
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
