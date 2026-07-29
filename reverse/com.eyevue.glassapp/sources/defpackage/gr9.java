package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class gr9<T> implements ow9<T> {
    @yv1
    @p6e("none")
    @hya
    public static <T> gr9<T> amb(Iterable<? extends ow9<? extends T>> iterable) {
        d3b.requireNonNull(iterable, "sources is null");
        return exd.onAssembly(new ir9(null, iterable));
    }

    @yv1
    @p6e("none")
    public static <T> gr9<T> ambArray(ow9<? extends T>... ow9VarArr) {
        if (ow9VarArr.length == 0) {
            return empty();
        }
        return ow9VarArr.length == 1 ? wrap(ow9VarArr[0]) : exd.onAssembly(new ir9(ow9VarArr, null));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concat(Iterable<? extends ow9<? extends T>> iterable) {
        d3b.requireNonNull(iterable, "sources is null");
        return exd.onAssembly(new sr9(iterable));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concatArray(ow9<? extends T>... ow9VarArr) {
        d3b.requireNonNull(ow9VarArr, "sources is null");
        if (ow9VarArr.length == 0) {
            return ww5.empty();
        }
        return ow9VarArr.length == 1 ? exd.onAssembly(new ix9(ow9VarArr[0])) : exd.onAssembly(new or9(ow9VarArr));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> concatArrayDelayError(ow9<? extends T>... ow9VarArr) {
        if (ow9VarArr.length == 0) {
            return ww5.empty();
        }
        return ow9VarArr.length == 1 ? exd.onAssembly(new ix9(ow9VarArr[0])) : exd.onAssembly(new qr9(ow9VarArr));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> concatArrayEager(ow9<? extends T>... ow9VarArr) {
        return ww5.fromArray(ow9VarArr).concatMapEager(nx9.instance());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concatDelayError(Iterable<? extends ow9<? extends T>> iterable) {
        d3b.requireNonNull(iterable, "sources is null");
        return ww5.fromIterable(iterable).concatMapDelayError(nx9.instance());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> concatEager(Iterable<? extends ow9<? extends T>> iterable) {
        return ww5.fromIterable(iterable).concatMapEager(nx9.instance());
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> gr9<T> create(hw9<T> hw9Var) {
        d3b.requireNonNull(hw9Var, "onSubscribe is null");
        return exd.onAssembly(new as9(hw9Var));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> gr9<T> defer(Callable<? extends ow9<? extends T>> callable) {
        d3b.requireNonNull(callable, "maybeSupplier is null");
        return exd.onAssembly(new ds9(callable));
    }

    @yv1
    @p6e("none")
    public static <T> gr9<T> empty() {
        return exd.onAssembly(et9.a);
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> gr9<T> error(Throwable th) {
        d3b.requireNonNull(th, "exception is null");
        return exd.onAssembly(new it9(th));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> gr9<T> fromAction(j8 j8Var) {
        d3b.requireNonNull(j8Var, "run is null");
        return exd.onAssembly(new lu9(j8Var));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> gr9<T> fromCallable(@hya Callable<? extends T> callable) {
        d3b.requireNonNull(callable, "callable is null");
        return exd.onAssembly(new nu9(callable));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> gr9<T> fromCompletable(ai2 ai2Var) {
        d3b.requireNonNull(ai2Var, "completableSource is null");
        return exd.onAssembly(new ou9(ai2Var));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> gr9<T> fromFuture(Future<? extends T> future) {
        d3b.requireNonNull(future, "future is null");
        return exd.onAssembly(new su9(future, 0L, null));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> gr9<T> fromRunnable(Runnable runnable) {
        d3b.requireNonNull(runnable, "run is null");
        return exd.onAssembly(new uu9(runnable));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> gr9<T> fromSingle(o2f<T> o2fVar) {
        d3b.requireNonNull(o2fVar, "singleSource is null");
        return exd.onAssembly(new vu9(o2fVar));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> gr9<T> just(T t) {
        d3b.requireNonNull(t, "item is null");
        return exd.onAssembly(new jv9(t));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> merge(Iterable<? extends ow9<? extends T>> iterable) {
        return merge(ww5.fromIterable(iterable));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> mergeArray(ow9<? extends T>... ow9VarArr) {
        d3b.requireNonNull(ow9VarArr, "sources is null");
        if (ow9VarArr.length == 0) {
            return ww5.empty();
        }
        return ow9VarArr.length == 1 ? exd.onAssembly(new ix9(ow9VarArr[0])) : exd.onAssembly(new sv9(ow9VarArr));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> mergeArrayDelayError(ow9<? extends T>... ow9VarArr) {
        return ow9VarArr.length == 0 ? ww5.empty() : ww5.fromArray(ow9VarArr).flatMap(nx9.instance(), true, ow9VarArr.length);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> mergeDelayError(Iterable<? extends ow9<? extends T>> iterable) {
        return ww5.fromIterable(iterable).flatMap(nx9.instance(), true);
    }

    @yv1
    @p6e("none")
    public static <T> gr9<T> never() {
        return exd.onAssembly(vv9.a);
    }

    @yv1
    @p6e("none")
    public static <T> pxe<Boolean> sequenceEqual(ow9<? extends T> ow9Var, ow9<? extends T> ow9Var2) {
        return sequenceEqual(ow9Var, ow9Var2, d3b.equalsPredicate());
    }

    @yv1
    @p6e("io.reactivex:computation")
    public static gr9<Long> timer(long j, TimeUnit timeUnit) {
        return timer(j, timeUnit, v6e.computation());
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> gr9<T> unsafeCreate(ow9<T> ow9Var) {
        if (ow9Var instanceof gr9) {
            throw new IllegalArgumentException("unsafeCreate(Maybe) should be upgraded");
        }
        d3b.requireNonNull(ow9Var, "onSubscribe is null");
        return exd.onAssembly(new tx9(ow9Var));
    }

    @yv1
    @p6e("none")
    public static <T, D> gr9<T> using(Callable<? extends D> callable, fm6<? super D, ? extends ow9<? extends T>> fm6Var, su2<? super D> su2Var) {
        return using(callable, fm6Var, su2Var, true);
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> gr9<T> wrap(ow9<T> ow9Var) {
        if (ow9Var instanceof gr9) {
            return exd.onAssembly((gr9) ow9Var);
        }
        d3b.requireNonNull(ow9Var, "onSubscribe is null");
        return exd.onAssembly(new tx9(ow9Var));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T, R> gr9<R> zip(Iterable<? extends ow9<? extends T>> iterable, fm6<? super Object[], ? extends R> fm6Var) {
        d3b.requireNonNull(fm6Var, "zipper is null");
        d3b.requireNonNull(iterable, "sources is null");
        return exd.onAssembly(new ay9(iterable, fm6Var));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T, R> gr9<R> zipArray(fm6<? super Object[], ? extends R> fm6Var, ow9<? extends T>... ow9VarArr) {
        d3b.requireNonNull(ow9VarArr, "sources is null");
        if (ow9VarArr.length == 0) {
            return empty();
        }
        d3b.requireNonNull(fm6Var, "zipper is null");
        return exd.onAssembly(new yx9(ow9VarArr, fm6Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> ambWith(ow9<? extends T> ow9Var) {
        d3b.requireNonNull(ow9Var, "other is null");
        return ambArray(this, ow9Var);
    }

    @yv1
    @p6e("none")
    public final <R> R as(@hya xr9<T, ? extends R> xr9Var) {
        return (R) ((xr9) d3b.requireNonNull(xr9Var, "converter is null")).apply(this);
    }

    @yv1
    @p6e("none")
    public final T blockingGet() {
        f61 f61Var = new f61();
        subscribe(f61Var);
        return (T) f61Var.blockingGet();
    }

    @yv1
    @p6e("none")
    public final gr9<T> cache() {
        return exd.onAssembly(new kr9(this));
    }

    @yv1
    @p6e("none")
    @hya
    public final <U> gr9<U> cast(Class<? extends U> cls) {
        d3b.requireNonNull(cls, "clazz is null");
        return (gr9<U>) map(ho6.castFunction(cls));
    }

    @yv1
    @p6e("none")
    public final <R> gr9<R> compose(rx9<? super T, ? extends R> rx9Var) {
        return wrap(((rx9) d3b.requireNonNull(rx9Var, "transformer is null")).apply(this));
    }

    @yv1
    @p6e("none")
    @hya
    public final <R> gr9<R> concatMap(fm6<? super T, ? extends ow9<? extends R>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new gu9(this, fm6Var));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> concatWith(ow9<? extends T> ow9Var) {
        d3b.requireNonNull(ow9Var, "other is null");
        return concat(this, ow9Var);
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<Boolean> contains(Object obj) {
        d3b.requireNonNull(obj, "item is null");
        return exd.onAssembly(new ur9(this, obj));
    }

    @yv1
    @p6e("none")
    public final pxe<Long> count() {
        return exd.onAssembly(new yr9(this));
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> defaultIfEmpty(T t) {
        d3b.requireNonNull(t, "defaultItem is null");
        return switchIfEmpty(just(t));
    }

    @yv1
    @p6e("io.reactivex:computation")
    public final gr9<T> delay(long j, TimeUnit timeUnit) {
        return delay(j, timeUnit, v6e.computation());
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <U> gr9<T> delaySubscription(p1d<U> p1dVar) {
        d3b.requireNonNull(p1dVar, "subscriptionIndicator is null");
        return exd.onAssembly(new is9(this, p1dVar));
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> doAfterSuccess(su2<? super T> su2Var) {
        d3b.requireNonNull(su2Var, "onAfterSuccess is null");
        return exd.onAssembly(new ps9(this, su2Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> doAfterTerminate(j8 j8Var) {
        su2 su2VarEmptyConsumer = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer2 = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer3 = ho6.emptyConsumer();
        j8 j8Var2 = ho6.c;
        return exd.onAssembly(new kw9(this, su2VarEmptyConsumer, su2VarEmptyConsumer2, su2VarEmptyConsumer3, j8Var2, (j8) d3b.requireNonNull(j8Var, "onAfterTerminate is null"), j8Var2));
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> doFinally(j8 j8Var) {
        d3b.requireNonNull(j8Var, "onFinally is null");
        return exd.onAssembly(new rs9(this, j8Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> doOnComplete(j8 j8Var) {
        su2 su2VarEmptyConsumer = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer2 = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer3 = ho6.emptyConsumer();
        j8 j8Var2 = (j8) d3b.requireNonNull(j8Var, "onComplete is null");
        j8 j8Var3 = ho6.c;
        return exd.onAssembly(new kw9(this, su2VarEmptyConsumer, su2VarEmptyConsumer2, su2VarEmptyConsumer3, j8Var2, j8Var3, j8Var3));
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> doOnDispose(j8 j8Var) {
        su2 su2VarEmptyConsumer = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer2 = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer3 = ho6.emptyConsumer();
        j8 j8Var2 = ho6.c;
        return exd.onAssembly(new kw9(this, su2VarEmptyConsumer, su2VarEmptyConsumer2, su2VarEmptyConsumer3, j8Var2, j8Var2, (j8) d3b.requireNonNull(j8Var, "onDispose is null")));
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> doOnError(su2<? super Throwable> su2Var) {
        su2 su2VarEmptyConsumer = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer2 = ho6.emptyConsumer();
        su2 su2Var2 = (su2) d3b.requireNonNull(su2Var, "onError is null");
        j8 j8Var = ho6.c;
        return exd.onAssembly(new kw9(this, su2VarEmptyConsumer, su2VarEmptyConsumer2, su2Var2, j8Var, j8Var, j8Var));
    }

    @yv1
    @p6e("none")
    public final gr9<T> doOnEvent(bz0<? super T, ? super Throwable> bz0Var) {
        d3b.requireNonNull(bz0Var, "onEvent is null");
        return exd.onAssembly(new ts9(this, bz0Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> doOnSubscribe(su2<? super p84> su2Var) {
        su2 su2Var2 = (su2) d3b.requireNonNull(su2Var, "onSubscribe is null");
        su2 su2VarEmptyConsumer = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer2 = ho6.emptyConsumer();
        j8 j8Var = ho6.c;
        return exd.onAssembly(new kw9(this, su2Var2, su2VarEmptyConsumer, su2VarEmptyConsumer2, j8Var, j8Var, j8Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> doOnSuccess(su2<? super T> su2Var) {
        su2 su2VarEmptyConsumer = ho6.emptyConsumer();
        su2 su2Var2 = (su2) d3b.requireNonNull(su2Var, "onSuccess is null");
        su2 su2VarEmptyConsumer2 = ho6.emptyConsumer();
        j8 j8Var = ho6.c;
        return exd.onAssembly(new kw9(this, su2VarEmptyConsumer, su2Var2, su2VarEmptyConsumer2, j8Var, j8Var, j8Var));
    }

    @b55
    @p6e("none")
    @yv1
    @hya
    public final gr9<T> doOnTerminate(j8 j8Var) {
        d3b.requireNonNull(j8Var, "onTerminate is null");
        return exd.onAssembly(new ws9(this, j8Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> filter(sqc<? super T> sqcVar) {
        d3b.requireNonNull(sqcVar, "predicate is null");
        return exd.onAssembly(new lt9(this, sqcVar));
    }

    @yv1
    @p6e("none")
    @hya
    public final <R> gr9<R> flatMap(fm6<? super T, ? extends ow9<? extends R>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new gu9(this, fm6Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final ie2 flatMapCompletable(fm6<? super T, ? extends ai2> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new rt9(this, fm6Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final <R> Observable<R> flatMapObservable(fm6<? super T, ? extends eeb<? extends R>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new zt9(this, fm6Var));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> flatMapPublisher(fm6<? super T, ? extends p1d<? extends R>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new bu9(this, fm6Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final <R> pxe<R> flatMapSingle(fm6<? super T, ? extends o2f<? extends R>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new du9(this, fm6Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final <R> gr9<R> flatMapSingleElement(fm6<? super T, ? extends o2f<? extends R>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new fu9(this, fm6Var));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <U> ww5<U> flattenAsFlowable(fm6<? super T, ? extends Iterable<? extends U>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new tt9(this, fm6Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final <U> Observable<U> flattenAsObservable(fm6<? super T, ? extends Iterable<? extends U>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new vt9(this, fm6Var));
    }

    @yv1
    @p6e("none")
    public final gr9<T> hide() {
        return exd.onAssembly(new yu9(this));
    }

    @yv1
    @p6e("none")
    public final ie2 ignoreElement() {
        return exd.onAssembly(new cv9(this));
    }

    @yv1
    @p6e("none")
    public final pxe<Boolean> isEmpty() {
        return exd.onAssembly(new gv9(this));
    }

    @yv1
    @p6e("none")
    @hya
    public final <R> gr9<R> lift(jw9<? extends R, ? super T> jw9Var) {
        d3b.requireNonNull(jw9Var, "lift is null");
        return exd.onAssembly(new mv9(this, jw9Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final <R> gr9<R> map(fm6<? super T, ? extends R> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new nv9(this, fm6Var));
    }

    @yv1
    @b55
    @p6e("none")
    public final pxe<pza<T>> materialize() {
        return exd.onAssembly(new rv9(this));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> mergeWith(ow9<? extends T> ow9Var) {
        d3b.requireNonNull(ow9Var, "other is null");
        return merge(this, ow9Var);
    }

    @yv1
    @p6e("custom")
    @hya
    public final gr9<T> observeOn(d6e d6eVar) {
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new wv9(this, d6eVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @yv1
    @p6e("none")
    @hya
    public final <U> gr9<U> ofType(Class<U> cls) {
        d3b.requireNonNull(cls, "clazz is null");
        return filter(ho6.isInstanceOf(cls)).cast(cls);
    }

    @yv1
    @p6e("none")
    public final gr9<T> onErrorComplete() {
        return onErrorComplete(ho6.alwaysTrue());
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> onErrorResumeNext(ow9<? extends T> ow9Var) {
        d3b.requireNonNull(ow9Var, "next is null");
        return onErrorResumeNext(ho6.justFunction(ow9Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> onErrorReturn(fm6<? super Throwable, ? extends T> fm6Var) {
        d3b.requireNonNull(fm6Var, "valueSupplier is null");
        return exd.onAssembly(new ew9(this, fm6Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> onErrorReturnItem(T t) {
        d3b.requireNonNull(t, "item is null");
        return onErrorReturn(ho6.justFunction(t));
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> onExceptionResumeNext(ow9<? extends T> ow9Var) {
        d3b.requireNonNull(ow9Var, "next is null");
        return exd.onAssembly(new cw9(this, ho6.justFunction(ow9Var), false));
    }

    @yv1
    @p6e("none")
    public final gr9<T> onTerminateDetach() {
        return exd.onAssembly(new ns9(this));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> repeat() {
        return repeat(Long.MAX_VALUE);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> repeatUntil(l91 l91Var) {
        return toFlowable().repeatUntil(l91Var);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> repeatWhen(fm6<? super ww5<Object>, ? extends p1d<?>> fm6Var) {
        return toFlowable().repeatWhen(fm6Var);
    }

    @yv1
    @p6e("none")
    public final gr9<T> retry() {
        return retry(Long.MAX_VALUE, ho6.alwaysTrue());
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> retryUntil(l91 l91Var) {
        d3b.requireNonNull(l91Var, "stop is null");
        return retry(Long.MAX_VALUE, ho6.predicateReverseFor(l91Var));
    }

    @yv1
    @p6e("none")
    public final gr9<T> retryWhen(fm6<? super ww5<Throwable>, ? extends p1d<?>> fm6Var) {
        return toFlowable().retryWhen(fm6Var).singleElement();
    }

    @p6e("none")
    public final p84 subscribe() {
        return subscribe(ho6.emptyConsumer(), ho6.f, ho6.c);
    }

    public abstract void subscribeActual(zv9<? super T> zv9Var);

    @yv1
    @p6e("custom")
    @hya
    public final gr9<T> subscribeOn(d6e d6eVar) {
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new rw9(this, d6eVar));
    }

    @yv1
    @p6e("none")
    public final <E extends zv9<? super T>> E subscribeWith(E e) {
        subscribe(e);
        return e;
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> switchIfEmpty(ow9<? extends T> ow9Var) {
        d3b.requireNonNull(ow9Var, "other is null");
        return exd.onAssembly(new tw9(this, ow9Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final <U> gr9<T> takeUntil(ow9<U> ow9Var) {
        d3b.requireNonNull(ow9Var, "other is null");
        return exd.onAssembly(new xw9(this, ow9Var));
    }

    @yv1
    @p6e("none")
    public final a0g<T> test() {
        a0g<T> a0gVar = new a0g<>();
        subscribe(a0gVar);
        return a0gVar;
    }

    @yv1
    @p6e("io.reactivex:computation")
    public final gr9<T> timeout(long j, TimeUnit timeUnit) {
        return timeout(j, timeUnit, v6e.computation());
    }

    @yv1
    @p6e("none")
    @hya
    public final <R> R to(fm6<? super gr9<T>, R> fm6Var) {
        try {
            return (R) ((fm6) d3b.requireNonNull(fm6Var, "convert is null")).apply(this);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            throw az4.wrapOrThrow(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> toFlowable() {
        return this instanceof mo6 ? ((mo6) this).fuseToFlowable() : exd.onAssembly(new ix9(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @yv1
    @p6e("none")
    public final Observable<T> toObservable() {
        return this instanceof qo6 ? ((qo6) this).fuseToObservable() : exd.onAssembly(new kx9(this));
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<T> toSingle(T t) {
        d3b.requireNonNull(t, "defaultValue is null");
        return exd.onAssembly(new ox9(this, t));
    }

    @yv1
    @p6e("custom")
    @hya
    public final gr9<T> unsubscribeOn(d6e d6eVar) {
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new ux9(this, d6eVar));
    }

    @yv1
    @p6e("none")
    @hya
    public final <U, R> gr9<R> zipWith(ow9<? extends U> ow9Var, fz0<? super T, ? super U, ? extends R> fz0Var) {
        d3b.requireNonNull(ow9Var, "other is null");
        return zip(this, ow9Var, fz0Var);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> concatEager(p1d<? extends ow9<? extends T>> p1dVar) {
        return ww5.fromPublisher(p1dVar).concatMapEager(nx9.instance());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> merge(p1d<? extends ow9<? extends T>> p1dVar) {
        return merge(p1dVar, Integer.MAX_VALUE);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> mergeDelayError(p1d<? extends ow9<? extends T>> p1dVar) {
        return mergeDelayError(p1dVar, Integer.MAX_VALUE);
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> pxe<Boolean> sequenceEqual(ow9<? extends T> ow9Var, ow9<? extends T> ow9Var2, iz0<? super T, ? super T> iz0Var) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        d3b.requireNonNull(iz0Var, "isEqual is null");
        return exd.onAssembly(new ft9(ow9Var, ow9Var2, iz0Var));
    }

    @yv1
    @p6e("custom")
    @hya
    public static gr9<Long> timer(long j, TimeUnit timeUnit, d6e d6eVar) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new gx9(Math.max(0L, j), timeUnit, d6eVar));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T, D> gr9<T> using(Callable<? extends D> callable, fm6<? super D, ? extends ow9<? extends T>> fm6Var, su2<? super D> su2Var, boolean z) {
        d3b.requireNonNull(callable, "resourceSupplier is null");
        d3b.requireNonNull(fm6Var, "sourceSupplier is null");
        d3b.requireNonNull(su2Var, "disposer is null");
        return exd.onAssembly(new wx9(callable, fm6Var, su2Var, z));
    }

    @yv1
    @p6e("custom")
    @hya
    public final gr9<T> delay(long j, TimeUnit timeUnit, d6e d6eVar) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new es9(this, Math.max(0L, j), timeUnit, d6eVar));
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> onErrorComplete(sqc<? super Throwable> sqcVar) {
        d3b.requireNonNull(sqcVar, "predicate is null");
        return exd.onAssembly(new aw9(this, sqcVar));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> repeat(long j) {
        return toFlowable().repeat(j);
    }

    @yv1
    @p6e("none")
    public final gr9<T> retry(iz0<? super Integer, ? super Throwable> iz0Var) {
        return toFlowable().retry(iz0Var).singleElement();
    }

    @yv1
    @p6e("none")
    public final p84 subscribe(su2<? super T> su2Var) {
        return subscribe(su2Var, ho6.f, ho6.c);
    }

    @yv1
    @p6e("io.reactivex:computation")
    @hya
    public final gr9<T> timeout(long j, TimeUnit timeUnit, ow9<? extends T> ow9Var) {
        d3b.requireNonNull(ow9Var, "fallback is null");
        return timeout(j, timeUnit, v6e.computation(), ow9Var);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concat(ow9<? extends T> ow9Var, ow9<? extends T> ow9Var2) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        return concatArray(ow9Var, ow9Var2);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> concatDelayError(p1d<? extends ow9<? extends T>> p1dVar) {
        return ww5.fromPublisher(p1dVar).concatMapDelayError(nx9.instance());
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> gr9<T> error(Callable<? extends Throwable> callable) {
        d3b.requireNonNull(callable, "errorSupplier is null");
        return exd.onAssembly(new kt9(callable));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> gr9<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit) {
        d3b.requireNonNull(future, "future is null");
        d3b.requireNonNull(timeUnit, "unit is null");
        return exd.onAssembly(new su9(future, j, timeUnit));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> merge(p1d<? extends ow9<? extends T>> p1dVar, int i) {
        d3b.requireNonNull(p1dVar, "source is null");
        d3b.verifyPositive(i, "maxConcurrency");
        return exd.onAssembly(new j16(p1dVar, nx9.instance(), false, i, 1));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> mergeDelayError(p1d<? extends ow9<? extends T>> p1dVar, int i) {
        d3b.requireNonNull(p1dVar, "source is null");
        d3b.verifyPositive(i, "maxConcurrency");
        return exd.onAssembly(new j16(p1dVar, nx9.instance(), true, i, 1));
    }

    @yv1
    @p6e("io.reactivex:computation")
    public final gr9<T> delaySubscription(long j, TimeUnit timeUnit) {
        return delaySubscription(j, timeUnit, v6e.computation());
    }

    @yv1
    @p6e("none")
    @hya
    public final <R> gr9<R> flatMap(fm6<? super T, ? extends ow9<? extends R>> fm6Var, fm6<? super Throwable, ? extends ow9<? extends R>> fm6Var2, Callable<? extends ow9<? extends R>> callable) {
        d3b.requireNonNull(fm6Var, "onSuccessMapper is null");
        d3b.requireNonNull(fm6Var2, "onErrorMapper is null");
        d3b.requireNonNull(callable, "onCompleteSupplier is null");
        return exd.onAssembly(new xt9(this, fm6Var, fm6Var2, callable));
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> onErrorResumeNext(fm6<? super Throwable, ? extends ow9<? extends T>> fm6Var) {
        d3b.requireNonNull(fm6Var, "resumeFunction is null");
        return exd.onAssembly(new cw9(this, fm6Var, true));
    }

    @yv1
    @p6e("none")
    public final gr9<T> retry(long j) {
        return retry(j, ho6.alwaysTrue());
    }

    @yv1
    @p6e("none")
    public final p84 subscribe(su2<? super T> su2Var, su2<? super Throwable> su2Var2) {
        return subscribe(su2Var, su2Var2, ho6.c);
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<T> switchIfEmpty(o2f<? extends T> o2fVar) {
        d3b.requireNonNull(o2fVar, "other is null");
        return exd.onAssembly(new vw9(this, o2fVar));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <U> gr9<T> takeUntil(p1d<U> p1dVar) {
        d3b.requireNonNull(p1dVar, "other is null");
        return exd.onAssembly(new zw9(this, p1dVar));
    }

    @yv1
    @p6e("none")
    public final a0g<T> test(boolean z) {
        a0g<T> a0gVar = new a0g<>();
        if (z) {
            a0gVar.cancel();
        }
        subscribe(a0gVar);
        return a0gVar;
    }

    @yv1
    @p6e("none")
    public final pxe<T> toSingle() {
        return exd.onAssembly(new ox9(this, null));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T1, T2, R> gr9<R> zip(ow9<? extends T1> ow9Var, ow9<? extends T2> ow9Var2, fz0<? super T1, ? super T2, ? extends R> fz0Var) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        return zipArray(ho6.toFunction(fz0Var), ow9Var, ow9Var2);
    }

    @yv1
    @p6e("none")
    public final T blockingGet(T t) {
        d3b.requireNonNull(t, "defaultValue is null");
        f61 f61Var = new f61();
        subscribe(f61Var);
        return (T) f61Var.blockingGet(t);
    }

    @yv1
    @p6e("custom")
    public final gr9<T> delaySubscription(long j, TimeUnit timeUnit, d6e d6eVar) {
        return delaySubscription(ww5.timer(j, timeUnit, d6eVar));
    }

    @yv1
    @p6e("none")
    public final gr9<T> retry(long j, sqc<? super Throwable> sqcVar) {
        return toFlowable().retry(j, sqcVar).singleElement();
    }

    @yv1
    @p6e("none")
    @hya
    public final p84 subscribe(su2<? super T> su2Var, su2<? super Throwable> su2Var2, j8 j8Var) {
        d3b.requireNonNull(su2Var, "onSuccess is null");
        d3b.requireNonNull(su2Var2, "onError is null");
        d3b.requireNonNull(j8Var, "onComplete is null");
        return (p84) subscribeWith(new nr9(su2Var, su2Var2, j8Var));
    }

    @yv1
    @p6e("custom")
    @hya
    public final gr9<T> timeout(long j, TimeUnit timeUnit, d6e d6eVar, ow9<? extends T> ow9Var) {
        d3b.requireNonNull(ow9Var, "fallback is null");
        return timeout(timer(j, timeUnit, d6eVar), ow9Var);
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <U, V> gr9<T> delay(p1d<U> p1dVar) {
        d3b.requireNonNull(p1dVar, "delayIndicator is null");
        return exd.onAssembly(new gs9(this, p1dVar));
    }

    @yv1
    @p6e("none")
    public final gr9<T> retry(sqc<? super Throwable> sqcVar) {
        return retry(Long.MAX_VALUE, sqcVar);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concat(ow9<? extends T> ow9Var, ow9<? extends T> ow9Var2, ow9<? extends T> ow9Var3) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        d3b.requireNonNull(ow9Var3, "source3 is null");
        return concatArray(ow9Var, ow9Var2, ow9Var3);
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> gr9<T> merge(ow9<? extends ow9<? extends T>> ow9Var) {
        d3b.requireNonNull(ow9Var, "source is null");
        return exd.onAssembly(new gu9(ow9Var, ho6.identity()));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> mergeDelayError(ow9<? extends T> ow9Var, ow9<? extends T> ow9Var2) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        return mergeArrayDelayError(ow9Var, ow9Var2);
    }

    @yv1
    @p6e("custom")
    public final gr9<T> timeout(long j, TimeUnit timeUnit, d6e d6eVar) {
        return timeout(timer(j, timeUnit, d6eVar));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T1, T2, T3, R> gr9<R> zip(ow9<? extends T1> ow9Var, ow9<? extends T2> ow9Var2, ow9<? extends T3> ow9Var3, ym6<? super T1, ? super T2, ? super T3, ? extends R> ym6Var) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        d3b.requireNonNull(ow9Var3, "source3 is null");
        return zipArray(ho6.toFunction(ym6Var), ow9Var, ow9Var2, ow9Var3);
    }

    @yv1
    @p6e("none")
    @hya
    public final <U, R> gr9<R> flatMap(fm6<? super T, ? extends ow9<? extends U>> fm6Var, fz0<? super T, ? super U, ? extends R> fz0Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.requireNonNull(fz0Var, "resultSelector is null");
        return exd.onAssembly(new pt9(this, fm6Var, fz0Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final <U> gr9<T> timeout(ow9<U> ow9Var) {
        d3b.requireNonNull(ow9Var, "timeoutIndicator is null");
        return exd.onAssembly(new cx9(this, ow9Var, null));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> merge(ow9<? extends T> ow9Var, ow9<? extends T> ow9Var2) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        return mergeArray(ow9Var, ow9Var2);
    }

    @Override // defpackage.ow9
    @p6e("none")
    public final void subscribe(zv9<? super T> zv9Var) {
        d3b.requireNonNull(zv9Var, "observer is null");
        zv9<? super T> zv9VarOnSubscribe = exd.onSubscribe(this, zv9Var);
        d3b.requireNonNull(zv9VarOnSubscribe, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            subscribeActual(zv9VarOnSubscribe);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> mergeDelayError(ow9<? extends T> ow9Var, ow9<? extends T> ow9Var2, ow9<? extends T> ow9Var3) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        d3b.requireNonNull(ow9Var3, "source3 is null");
        return mergeArrayDelayError(ow9Var, ow9Var2, ow9Var3);
    }

    @yv1
    @p6e("none")
    @hya
    public final <U> gr9<T> timeout(ow9<U> ow9Var, ow9<? extends T> ow9Var2) {
        d3b.requireNonNull(ow9Var, "timeoutIndicator is null");
        d3b.requireNonNull(ow9Var2, "fallback is null");
        return exd.onAssembly(new cx9(this, ow9Var, ow9Var2));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concat(ow9<? extends T> ow9Var, ow9<? extends T> ow9Var2, ow9<? extends T> ow9Var3, ow9<? extends T> ow9Var4) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        d3b.requireNonNull(ow9Var3, "source3 is null");
        d3b.requireNonNull(ow9Var4, "source4 is null");
        return concatArray(ow9Var, ow9Var2, ow9Var3, ow9Var4);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> merge(ow9<? extends T> ow9Var, ow9<? extends T> ow9Var2, ow9<? extends T> ow9Var3) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        d3b.requireNonNull(ow9Var3, "source3 is null");
        return mergeArray(ow9Var, ow9Var2, ow9Var3);
    }

    @yv1
    @p6e("none")
    @hya
    public static <T1, T2, T3, T4, R> gr9<R> zip(ow9<? extends T1> ow9Var, ow9<? extends T2> ow9Var2, ow9<? extends T3> ow9Var3, ow9<? extends T4> ow9Var4, cn6<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> cn6Var) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        d3b.requireNonNull(ow9Var3, "source3 is null");
        d3b.requireNonNull(ow9Var4, "source4 is null");
        return zipArray(ho6.toFunction(cn6Var), ow9Var, ow9Var2, ow9Var3, ow9Var4);
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <U> gr9<T> timeout(p1d<U> p1dVar) {
        d3b.requireNonNull(p1dVar, "timeoutIndicator is null");
        return exd.onAssembly(new ex9(this, p1dVar, null));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> mergeDelayError(ow9<? extends T> ow9Var, ow9<? extends T> ow9Var2, ow9<? extends T> ow9Var3, ow9<? extends T> ow9Var4) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        d3b.requireNonNull(ow9Var3, "source3 is null");
        d3b.requireNonNull(ow9Var4, "source4 is null");
        return mergeArrayDelayError(ow9Var, ow9Var2, ow9Var3, ow9Var4);
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <U> gr9<T> timeout(p1d<U> p1dVar, ow9<? extends T> ow9Var) {
        d3b.requireNonNull(p1dVar, "timeoutIndicator is null");
        d3b.requireNonNull(ow9Var, "fallback is null");
        return exd.onAssembly(new ex9(this, p1dVar, ow9Var));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> concat(p1d<? extends ow9<? extends T>> p1dVar) {
        return concat(p1dVar, 2);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> merge(ow9<? extends T> ow9Var, ow9<? extends T> ow9Var2, ow9<? extends T> ow9Var3, ow9<? extends T> ow9Var4) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        d3b.requireNonNull(ow9Var3, "source3 is null");
        d3b.requireNonNull(ow9Var4, "source4 is null");
        return mergeArray(ow9Var, ow9Var2, ow9Var3, ow9Var4);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concat(p1d<? extends ow9<? extends T>> p1dVar, int i) {
        d3b.requireNonNull(p1dVar, "sources is null");
        d3b.verifyPositive(i, "prefetch");
        return exd.onAssembly(new ry5(p1dVar, nx9.instance(), i, zw4.IMMEDIATE));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T1, T2, T3, T4, T5, R> gr9<R> zip(ow9<? extends T1> ow9Var, ow9<? extends T2> ow9Var2, ow9<? extends T3> ow9Var3, ow9<? extends T4> ow9Var4, ow9<? extends T5> ow9Var5, in6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> in6Var) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        d3b.requireNonNull(ow9Var3, "source3 is null");
        d3b.requireNonNull(ow9Var4, "source4 is null");
        d3b.requireNonNull(ow9Var5, "source5 is null");
        return zipArray(ho6.toFunction(in6Var), ow9Var, ow9Var2, ow9Var3, ow9Var4, ow9Var5);
    }

    @yv1
    @p6e("none")
    @hya
    public static <T1, T2, T3, T4, T5, T6, R> gr9<R> zip(ow9<? extends T1> ow9Var, ow9<? extends T2> ow9Var2, ow9<? extends T3> ow9Var3, ow9<? extends T4> ow9Var4, ow9<? extends T5> ow9Var5, ow9<? extends T6> ow9Var6, ln6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> ln6Var) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        d3b.requireNonNull(ow9Var3, "source3 is null");
        d3b.requireNonNull(ow9Var4, "source4 is null");
        d3b.requireNonNull(ow9Var5, "source5 is null");
        d3b.requireNonNull(ow9Var6, "source6 is null");
        return zipArray(ho6.toFunction(ln6Var), ow9Var, ow9Var2, ow9Var3, ow9Var4, ow9Var5, ow9Var6);
    }

    @yv1
    @p6e("none")
    @hya
    public static <T1, T2, T3, T4, T5, T6, T7, R> gr9<R> zip(ow9<? extends T1> ow9Var, ow9<? extends T2> ow9Var2, ow9<? extends T3> ow9Var3, ow9<? extends T4> ow9Var4, ow9<? extends T5> ow9Var5, ow9<? extends T6> ow9Var6, ow9<? extends T7> ow9Var7, on6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> on6Var) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        d3b.requireNonNull(ow9Var3, "source3 is null");
        d3b.requireNonNull(ow9Var4, "source4 is null");
        d3b.requireNonNull(ow9Var5, "source5 is null");
        d3b.requireNonNull(ow9Var6, "source6 is null");
        d3b.requireNonNull(ow9Var7, "source7 is null");
        return zipArray(ho6.toFunction(on6Var), ow9Var, ow9Var2, ow9Var3, ow9Var4, ow9Var5, ow9Var6, ow9Var7);
    }

    @yv1
    @p6e("none")
    @hya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> gr9<R> zip(ow9<? extends T1> ow9Var, ow9<? extends T2> ow9Var2, ow9<? extends T3> ow9Var3, ow9<? extends T4> ow9Var4, ow9<? extends T5> ow9Var5, ow9<? extends T6> ow9Var6, ow9<? extends T7> ow9Var7, ow9<? extends T8> ow9Var8, rn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> rn6Var) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        d3b.requireNonNull(ow9Var3, "source3 is null");
        d3b.requireNonNull(ow9Var4, "source4 is null");
        d3b.requireNonNull(ow9Var5, "source5 is null");
        d3b.requireNonNull(ow9Var6, "source6 is null");
        d3b.requireNonNull(ow9Var7, "source7 is null");
        d3b.requireNonNull(ow9Var8, "source8 is null");
        return zipArray(ho6.toFunction(rn6Var), ow9Var, ow9Var2, ow9Var3, ow9Var4, ow9Var5, ow9Var6, ow9Var7, ow9Var8);
    }

    @yv1
    @p6e("none")
    @hya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> gr9<R> zip(ow9<? extends T1> ow9Var, ow9<? extends T2> ow9Var2, ow9<? extends T3> ow9Var3, ow9<? extends T4> ow9Var4, ow9<? extends T5> ow9Var5, ow9<? extends T6> ow9Var6, ow9<? extends T7> ow9Var7, ow9<? extends T8> ow9Var8, ow9<? extends T9> ow9Var9, un6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> un6Var) {
        d3b.requireNonNull(ow9Var, "source1 is null");
        d3b.requireNonNull(ow9Var2, "source2 is null");
        d3b.requireNonNull(ow9Var3, "source3 is null");
        d3b.requireNonNull(ow9Var4, "source4 is null");
        d3b.requireNonNull(ow9Var5, "source5 is null");
        d3b.requireNonNull(ow9Var6, "source6 is null");
        d3b.requireNonNull(ow9Var7, "source7 is null");
        d3b.requireNonNull(ow9Var8, "source8 is null");
        d3b.requireNonNull(ow9Var9, "source9 is null");
        return zipArray(ho6.toFunction(un6Var), ow9Var, ow9Var2, ow9Var3, ow9Var4, ow9Var5, ow9Var6, ow9Var7, ow9Var8, ow9Var9);
    }
}
