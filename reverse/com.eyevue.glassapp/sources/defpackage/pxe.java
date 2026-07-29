package defpackage;

import io.reactivex.Observable;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class pxe<T> implements o2f<T> {
    @yv1
    @p6e("none")
    @hya
    public static <T> pxe<T> amb(Iterable<? extends o2f<? extends T>> iterable) {
        d3b.requireNonNull(iterable, "sources is null");
        return exd.onAssembly(new qxe(null, iterable));
    }

    @yv1
    @p6e("none")
    public static <T> pxe<T> ambArray(o2f<? extends T>... o2fVarArr) {
        if (o2fVarArr.length == 0) {
            return error(u0f.emptyThrower());
        }
        return o2fVarArr.length == 1 ? wrap(o2fVarArr[0]) : exd.onAssembly(new qxe(o2fVarArr, null));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concat(Iterable<? extends o2f<? extends T>> iterable) {
        return concat(ww5.fromIterable(iterable));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concatArray(o2f<? extends T>... o2fVarArr) {
        return exd.onAssembly(new gy5(ww5.fromArray(o2fVarArr), u0f.toFlowable(), 2, zw4.BOUNDARY));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concatArrayEager(o2f<? extends T>... o2fVarArr) {
        return ww5.fromArray(o2fVarArr).concatMapEager(u0f.toFlowable());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concatEager(p1d<? extends o2f<? extends T>> p1dVar) {
        return ww5.fromPublisher(p1dVar).concatMapEager(u0f.toFlowable());
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> pxe<T> create(r1f<T> r1fVar) {
        d3b.requireNonNull(r1fVar, "source is null");
        return exd.onAssembly(new zxe(r1fVar));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> pxe<T> defer(Callable<? extends o2f<? extends T>> callable) {
        d3b.requireNonNull(callable, "singleSupplier is null");
        return exd.onAssembly(new cye(callable));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> pxe<Boolean> equals(o2f<? extends T> o2fVar, o2f<? extends T> o2fVar2) {
        d3b.requireNonNull(o2fVar, "first is null");
        d3b.requireNonNull(o2fVar2, "second is null");
        return exd.onAssembly(new oze(o2fVar, o2fVar2));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> pxe<T> error(Callable<? extends Throwable> callable) {
        d3b.requireNonNull(callable, "errorSupplier is null");
        return exd.onAssembly(new rze(callable));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> pxe<T> fromCallable(Callable<? extends T> callable) {
        d3b.requireNonNull(callable, "callable is null");
        return exd.onAssembly(new l0f(callable));
    }

    @yv1
    @p6e("none")
    public static <T> pxe<T> fromFuture(Future<? extends T> future) {
        return toSingle(ww5.fromFuture(future));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> pxe<T> fromObservable(eeb<? extends T> eebVar) {
        d3b.requireNonNull(eebVar, "observableSource is null");
        return exd.onAssembly(new qdb(eebVar, null));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public static <T> pxe<T> fromPublisher(p1d<? extends T> p1dVar) {
        d3b.requireNonNull(p1dVar, "publisher is null");
        return exd.onAssembly(new n0f(p1dVar));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> pxe<T> just(T t) {
        d3b.requireNonNull(t, "item is null");
        return exd.onAssembly(new x0f(t));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> merge(Iterable<? extends o2f<? extends T>> iterable) {
        return merge(ww5.fromIterable(iterable));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> mergeDelayError(Iterable<? extends o2f<? extends T>> iterable) {
        return mergeDelayError(ww5.fromIterable(iterable));
    }

    @yv1
    @p6e("none")
    public static <T> pxe<T> never() {
        return exd.onAssembly(i1f.a);
    }

    private pxe<T> timeout0(long j, TimeUnit timeUnit, d6e d6eVar, o2f<? extends T> o2fVar) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new w2f(this, j, timeUnit, d6eVar, o2fVar));
    }

    @yv1
    @p6e("io.reactivex:computation")
    public static pxe<Long> timer(long j, TimeUnit timeUnit) {
        return timer(j, timeUnit, v6e.computation());
    }

    private static <T> pxe<T> toSingle(ww5<T> ww5Var) {
        return exd.onAssembly(new e76(ww5Var, null));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> pxe<T> unsafeCreate(o2f<T> o2fVar) {
        d3b.requireNonNull(o2fVar, "onSubscribe is null");
        if (o2fVar instanceof pxe) {
            throw new IllegalArgumentException("unsafeCreate(Single) should be upgraded");
        }
        return exd.onAssembly(new r0f(o2fVar));
    }

    @yv1
    @p6e("none")
    public static <T, U> pxe<T> using(Callable<U> callable, fm6<? super U, ? extends o2f<? extends T>> fm6Var, su2<? super U> su2Var) {
        return using(callable, fm6Var, su2Var, true);
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> pxe<T> wrap(o2f<T> o2fVar) {
        d3b.requireNonNull(o2fVar, "source is null");
        return o2fVar instanceof pxe ? exd.onAssembly((pxe) o2fVar) : exd.onAssembly(new r0f(o2fVar));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T, R> pxe<R> zip(Iterable<? extends o2f<? extends T>> iterable, fm6<? super Object[], ? extends R> fm6Var) {
        d3b.requireNonNull(fm6Var, "zipper is null");
        d3b.requireNonNull(iterable, "sources is null");
        return exd.onAssembly(new n3f(iterable, fm6Var));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T, R> pxe<R> zipArray(fm6<? super Object[], ? extends R> fm6Var, o2f<? extends T>... o2fVarArr) {
        d3b.requireNonNull(fm6Var, "zipper is null");
        d3b.requireNonNull(o2fVarArr, "sources is null");
        return o2fVarArr.length == 0 ? error(new NoSuchElementException()) : exd.onAssembly(new l3f(o2fVarArr, fm6Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<T> ambWith(o2f<? extends T> o2fVar) {
        d3b.requireNonNull(o2fVar, "other is null");
        return ambArray(this, o2fVar);
    }

    @yv1
    @p6e("none")
    public final <R> R as(@hya yxe<T, ? extends R> yxeVar) {
        return (R) ((yxe) d3b.requireNonNull(yxeVar, "converter is null")).apply(this);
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
    public final pxe<T> cache() {
        return exd.onAssembly(new sxe(this));
    }

    @yv1
    @p6e("none")
    @hya
    public final <U> pxe<U> cast(Class<? extends U> cls) {
        d3b.requireNonNull(cls, "clazz is null");
        return (pxe<U>) map(ho6.castFunction(cls));
    }

    @yv1
    @p6e("none")
    public final <R> pxe<R> compose(f3f<? super T, ? extends R> f3fVar) {
        return wrap(((f3f) d3b.requireNonNull(f3fVar, "transformer is null")).apply(this));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> concatWith(o2f<? extends T> o2fVar) {
        return concat(this, o2fVar);
    }

    @yv1
    @p6e("none")
    public final pxe<Boolean> contains(Object obj) {
        return contains(obj, d3b.equalsPredicate());
    }

    @yv1
    @p6e("io.reactivex:computation")
    public final pxe<T> delay(long j, TimeUnit timeUnit) {
        return delay(j, timeUnit, v6e.computation(), false);
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<T> delaySubscription(ai2 ai2Var) {
        d3b.requireNonNull(ai2Var, "other is null");
        return exd.onAssembly(new fye(this, ai2Var));
    }

    @b55
    @p6e("none")
    @yv1
    @hya
    public final <R> gr9<R> dematerialize(fm6<? super T, pza<R>> fm6Var) {
        d3b.requireNonNull(fm6Var, "selector is null");
        return exd.onAssembly(new nye(this, fm6Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<T> doAfterSuccess(su2<? super T> su2Var) {
        d3b.requireNonNull(su2Var, "onAfterSuccess is null");
        return exd.onAssembly(new rye(this, su2Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<T> doAfterTerminate(j8 j8Var) {
        d3b.requireNonNull(j8Var, "onAfterTerminate is null");
        return exd.onAssembly(new tye(this, j8Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<T> doFinally(j8 j8Var) {
        d3b.requireNonNull(j8Var, "onFinally is null");
        return exd.onAssembly(new vye(this, j8Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<T> doOnDispose(j8 j8Var) {
        d3b.requireNonNull(j8Var, "onDispose is null");
        return exd.onAssembly(new xye(this, j8Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<T> doOnError(su2<? super Throwable> su2Var) {
        d3b.requireNonNull(su2Var, "onError is null");
        return exd.onAssembly(new zye(this, su2Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<T> doOnEvent(bz0<? super T, ? super Throwable> bz0Var) {
        d3b.requireNonNull(bz0Var, "onEvent is null");
        return exd.onAssembly(new bze(this, bz0Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<T> doOnSubscribe(su2<? super p84> su2Var) {
        d3b.requireNonNull(su2Var, "onSubscribe is null");
        return exd.onAssembly(new eze(this, su2Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<T> doOnSuccess(su2<? super T> su2Var) {
        d3b.requireNonNull(su2Var, "onSuccess is null");
        return exd.onAssembly(new gze(this, su2Var));
    }

    @b55
    @p6e("none")
    @yv1
    @hya
    public final pxe<T> doOnTerminate(j8 j8Var) {
        d3b.requireNonNull(j8Var, "onTerminate is null");
        return exd.onAssembly(new ize(this, j8Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final gr9<T> filter(sqc<? super T> sqcVar) {
        d3b.requireNonNull(sqcVar, "predicate is null");
        return exd.onAssembly(new nt9(this, sqcVar));
    }

    @yv1
    @p6e("none")
    @hya
    public final <R> pxe<R> flatMap(fm6<? super T, ? extends o2f<? extends R>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new sze(this, fm6Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final ie2 flatMapCompletable(fm6<? super T, ? extends ai2> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new vze(this, fm6Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final <R> gr9<R> flatMapMaybe(fm6<? super T, ? extends ow9<? extends R>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new b0f(this, fm6Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final <R> Observable<R> flatMapObservable(fm6<? super T, ? extends eeb<? extends R>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new e0f(this, fm6Var));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> flatMapPublisher(fm6<? super T, ? extends p1d<? extends R>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new g0f(this, fm6Var));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <U> ww5<U> flattenAsFlowable(fm6<? super T, ? extends Iterable<? extends U>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new xze(this, fm6Var));
    }

    @yv1
    @p6e("none")
    @hya
    public final <U> Observable<U> flattenAsObservable(fm6<? super T, ? extends Iterable<? extends U>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new zze(this, fm6Var));
    }

    @yv1
    @p6e("none")
    public final pxe<T> hide() {
        return exd.onAssembly(new s0f(this));
    }

    @yv1
    @p6e("none")
    public final ie2 ignoreElement() {
        return exd.onAssembly(new lg2(this));
    }

    @yv1
    @p6e("none")
    @hya
    public final <R> pxe<R> lift(t1f<? extends R, ? super T> t1fVar) {
        d3b.requireNonNull(t1fVar, "lift is null");
        return exd.onAssembly(new z0f(this, t1fVar));
    }

    @yv1
    @p6e("none")
    @hya
    public final <R> pxe<R> map(fm6<? super T, ? extends R> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new c1f(this, fm6Var));
    }

    @yv1
    @b55
    @p6e("none")
    public final pxe<pza<T>> materialize() {
        return exd.onAssembly(new g1f(this));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> mergeWith(o2f<? extends T> o2fVar) {
        return merge(this, o2fVar);
    }

    @yv1
    @p6e("custom")
    @hya
    public final pxe<T> observeOn(d6e d6eVar) {
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new j1f(this, d6eVar));
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<T> onErrorResumeNext(pxe<? extends T> pxeVar) {
        d3b.requireNonNull(pxeVar, "resumeSingleInCaseOfError is null");
        return onErrorResumeNext(ho6.justFunction(pxeVar));
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<T> onErrorReturn(fm6<Throwable, ? extends T> fm6Var) {
        d3b.requireNonNull(fm6Var, "resumeFunction is null");
        return exd.onAssembly(new o1f(this, fm6Var, null));
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<T> onErrorReturnItem(T t) {
        d3b.requireNonNull(t, "value is null");
        return exd.onAssembly(new o1f(this, null, t));
    }

    @yv1
    @p6e("none")
    public final pxe<T> onTerminateDetach() {
        return exd.onAssembly(new pye(this));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> repeat() {
        return toFlowable().repeat();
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
    public final pxe<T> retry() {
        return toSingle(toFlowable().retry());
    }

    @yv1
    @p6e("none")
    public final pxe<T> retryWhen(fm6<? super ww5<Throwable>, ? extends p1d<?>> fm6Var) {
        return toSingle(toFlowable().retryWhen(fm6Var));
    }

    @p6e("none")
    public final p84 subscribe() {
        return subscribe(ho6.emptyConsumer(), ho6.f);
    }

    public abstract void subscribeActual(@hya m1f<? super T> m1fVar);

    @yv1
    @p6e("custom")
    @hya
    public final pxe<T> subscribeOn(d6e d6eVar) {
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new r2f(this, d6eVar));
    }

    @yv1
    @p6e("none")
    public final <E extends m1f<? super T>> E subscribeWith(E e) {
        subscribe(e);
        return e;
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<T> takeUntil(ai2 ai2Var) {
        d3b.requireNonNull(ai2Var, "other is null");
        return takeUntil(new mi2(ai2Var));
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
    public final pxe<T> timeout(long j, TimeUnit timeUnit) {
        return timeout0(j, timeUnit, v6e.computation(), null);
    }

    @yv1
    @p6e("none")
    public final <R> R to(fm6<? super pxe<T>, R> fm6Var) {
        try {
            return (R) ((fm6) d3b.requireNonNull(fm6Var, "convert is null")).apply(this);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            throw az4.wrapOrThrow(th);
        }
    }

    @yv1
    @p6e("none")
    @Deprecated
    public final ie2 toCompletable() {
        return exd.onAssembly(new lg2(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> toFlowable() {
        return this instanceof mo6 ? ((mo6) this).fuseToFlowable() : exd.onAssembly(new a3f(this));
    }

    @yv1
    @p6e("none")
    public final Future<T> toFuture() {
        return (Future) subscribeWith(new gp6());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @yv1
    @p6e("none")
    public final gr9<T> toMaybe() {
        return this instanceof oo6 ? ((oo6) this).fuseToMaybe() : exd.onAssembly(new vu9(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @yv1
    @p6e("none")
    public final Observable<T> toObservable() {
        return this instanceof qo6 ? ((qo6) this).fuseToObservable() : exd.onAssembly(new c3f(this));
    }

    @yv1
    @p6e("custom")
    @hya
    public final pxe<T> unsubscribeOn(d6e d6eVar) {
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new g3f(this, d6eVar));
    }

    @yv1
    @p6e("none")
    public final <U, R> pxe<R> zipWith(o2f<U> o2fVar, fz0<? super T, ? super U, ? extends R> fz0Var) {
        return zip(this, o2fVar, fz0Var);
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> Observable<T> concat(eeb<? extends o2f<? extends T>> eebVar) {
        d3b.requireNonNull(eebVar, "sources is null");
        return exd.onAssembly(new m5b(eebVar, u0f.toObservable(), 2, zw4.IMMEDIATE));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concatEager(Iterable<? extends o2f<? extends T>> iterable) {
        return ww5.fromIterable(iterable).concatMapEager(u0f.toFlowable());
    }

    @yv1
    @p6e("none")
    public static <T> pxe<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit) {
        return toSingle(ww5.fromFuture(future, j, timeUnit));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> merge(p1d<? extends o2f<? extends T>> p1dVar) {
        d3b.requireNonNull(p1dVar, "sources is null");
        return exd.onAssembly(new j16(p1dVar, u0f.toFlowable(), false, Integer.MAX_VALUE, ww5.bufferSize()));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> mergeDelayError(p1d<? extends o2f<? extends T>> p1dVar) {
        d3b.requireNonNull(p1dVar, "sources is null");
        return exd.onAssembly(new j16(p1dVar, u0f.toFlowable(), true, Integer.MAX_VALUE, ww5.bufferSize()));
    }

    @yv1
    @p6e("custom")
    @hya
    public static pxe<Long> timer(long j, TimeUnit timeUnit, d6e d6eVar) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new y2f(j, timeUnit, d6eVar));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T, U> pxe<T> using(Callable<U> callable, fm6<? super U, ? extends o2f<? extends T>> fm6Var, su2<? super U> su2Var, boolean z) {
        d3b.requireNonNull(callable, "resourceSupplier is null");
        d3b.requireNonNull(fm6Var, "singleFunction is null");
        d3b.requireNonNull(su2Var, "disposer is null");
        return exd.onAssembly(new i3f(callable, fm6Var, su2Var, z));
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<Boolean> contains(Object obj, iz0<Object, Object> iz0Var) {
        d3b.requireNonNull(obj, "value is null");
        d3b.requireNonNull(iz0Var, "comparer is null");
        return exd.onAssembly(new vxe(this, obj, iz0Var));
    }

    @yv1
    @p6e("io.reactivex:computation")
    public final pxe<T> delay(long j, TimeUnit timeUnit, boolean z) {
        return delay(j, timeUnit, v6e.computation(), z);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> repeat(long j) {
        return toFlowable().repeat(j);
    }

    @yv1
    @p6e("none")
    public final pxe<T> retry(long j) {
        return toSingle(toFlowable().retry(j));
    }

    @yv1
    @p6e("none")
    @hya
    public final p84 subscribe(bz0<? super T, ? super Throwable> bz0Var) {
        d3b.requireNonNull(bz0Var, "onCallback is null");
        dz0 dz0Var = new dz0(bz0Var);
        subscribe(dz0Var);
        return dz0Var;
    }

    @yv1
    @p6e("custom")
    public final pxe<T> timeout(long j, TimeUnit timeUnit, d6e d6eVar) {
        return timeout0(j, timeUnit, d6eVar, null);
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> pxe<T> error(Throwable th) {
        d3b.requireNonNull(th, "exception is null");
        return error((Callable<? extends Throwable>) ho6.justCallable(th));
    }

    @yv1
    @p6e("custom")
    public static <T> pxe<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit, d6e d6eVar) {
        return toSingle(ww5.fromFuture(future, j, timeUnit, d6eVar));
    }

    @yv1
    @p6e("custom")
    public final pxe<T> delay(long j, TimeUnit timeUnit, d6e d6eVar) {
        return delay(j, timeUnit, d6eVar, false);
    }

    @yv1
    @p6e("none")
    @hya
    public final <U> pxe<T> delaySubscription(o2f<U> o2fVar) {
        d3b.requireNonNull(o2fVar, "other is null");
        return exd.onAssembly(new lye(this, o2fVar));
    }

    @yv1
    @p6e("none")
    @hya
    public final pxe<T> onErrorResumeNext(fm6<? super Throwable, ? extends o2f<? extends T>> fm6Var) {
        d3b.requireNonNull(fm6Var, "resumeFunctionInCaseOfError is null");
        return exd.onAssembly(new b2f(this, fm6Var));
    }

    @yv1
    @p6e("none")
    public final pxe<T> retry(iz0<? super Integer, ? super Throwable> iz0Var) {
        return toSingle(toFlowable().retry(iz0Var));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <E> pxe<T> takeUntil(p1d<E> p1dVar) {
        d3b.requireNonNull(p1dVar, "other is null");
        return exd.onAssembly(new t2f(this, p1dVar));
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
    @p6e("custom")
    @hya
    public final pxe<T> timeout(long j, TimeUnit timeUnit, d6e d6eVar, o2f<? extends T> o2fVar) {
        d3b.requireNonNull(o2fVar, "other is null");
        return timeout0(j, timeUnit, d6eVar, o2fVar);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concat(p1d<? extends o2f<? extends T>> p1dVar) {
        return concat(p1dVar, 2);
    }

    @yv1
    @p6e("custom")
    public static <T> pxe<T> fromFuture(Future<? extends T> future, d6e d6eVar) {
        return toSingle(ww5.fromFuture(future, d6eVar));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T> pxe<T> merge(o2f<? extends o2f<? extends T>> o2fVar) {
        d3b.requireNonNull(o2fVar, "source is null");
        return exd.onAssembly(new sze(o2fVar, ho6.identity()));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> mergeDelayError(o2f<? extends T> o2fVar, o2f<? extends T> o2fVar2) {
        d3b.requireNonNull(o2fVar, "source1 is null");
        d3b.requireNonNull(o2fVar2, "source2 is null");
        return mergeDelayError(ww5.fromArray(o2fVar, o2fVar2));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T1, T2, R> pxe<R> zip(o2f<? extends T1> o2fVar, o2f<? extends T2> o2fVar2, fz0<? super T1, ? super T2, ? extends R> fz0Var) {
        d3b.requireNonNull(o2fVar, "source1 is null");
        d3b.requireNonNull(o2fVar2, "source2 is null");
        return zipArray(ho6.toFunction(fz0Var), o2fVar, o2fVar2);
    }

    @yv1
    @p6e("custom")
    @hya
    public final pxe<T> delay(long j, TimeUnit timeUnit, d6e d6eVar, boolean z) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new dye(this, j, timeUnit, d6eVar, z));
    }

    @yv1
    @p6e("none")
    public final pxe<T> retry(long j, sqc<? super Throwable> sqcVar) {
        return toSingle(toFlowable().retry(j, sqcVar));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concat(p1d<? extends o2f<? extends T>> p1dVar, int i) {
        d3b.requireNonNull(p1dVar, "sources is null");
        d3b.verifyPositive(i, "prefetch");
        return exd.onAssembly(new ry5(p1dVar, u0f.toFlowable(), i, zw4.IMMEDIATE));
    }

    @yv1
    @p6e("none")
    @hya
    public final <U> pxe<T> delaySubscription(eeb<U> eebVar) {
        d3b.requireNonNull(eebVar, "other is null");
        return exd.onAssembly(new hye(this, eebVar));
    }

    @yv1
    @p6e("none")
    public final pxe<T> retry(sqc<? super Throwable> sqcVar) {
        return toSingle(toFlowable().retry(sqcVar));
    }

    @yv1
    @p6e("none")
    public final p84 subscribe(su2<? super T> su2Var) {
        return subscribe(su2Var, ho6.f);
    }

    @yv1
    @p6e("none")
    @hya
    public final <E> pxe<T> takeUntil(o2f<? extends E> o2fVar) {
        d3b.requireNonNull(o2fVar, "other is null");
        return takeUntil(new a3f(o2fVar));
    }

    @yv1
    @p6e("io.reactivex:computation")
    @hya
    public final pxe<T> timeout(long j, TimeUnit timeUnit, o2f<? extends T> o2fVar) {
        d3b.requireNonNull(o2fVar, "other is null");
        return timeout0(j, timeUnit, v6e.computation(), o2fVar);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> merge(o2f<? extends T> o2fVar, o2f<? extends T> o2fVar2) {
        d3b.requireNonNull(o2fVar, "source1 is null");
        d3b.requireNonNull(o2fVar2, "source2 is null");
        return merge(ww5.fromArray(o2fVar, o2fVar2));
    }

    @yv1
    @p6e("none")
    @hya
    public final p84 subscribe(su2<? super T> su2Var, su2<? super Throwable> su2Var2) {
        d3b.requireNonNull(su2Var, "onSuccess is null");
        d3b.requireNonNull(su2Var2, "onError is null");
        yu2 yu2Var = new yu2(su2Var, su2Var2);
        subscribe(yu2Var);
        return yu2Var;
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> mergeDelayError(o2f<? extends T> o2fVar, o2f<? extends T> o2fVar2, o2f<? extends T> o2fVar3) {
        d3b.requireNonNull(o2fVar, "source1 is null");
        d3b.requireNonNull(o2fVar2, "source2 is null");
        d3b.requireNonNull(o2fVar3, "source3 is null");
        return mergeDelayError(ww5.fromArray(o2fVar, o2fVar2, o2fVar3));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T1, T2, T3, R> pxe<R> zip(o2f<? extends T1> o2fVar, o2f<? extends T2> o2fVar2, o2f<? extends T3> o2fVar3, ym6<? super T1, ? super T2, ? super T3, ? extends R> ym6Var) {
        d3b.requireNonNull(o2fVar, "source1 is null");
        d3b.requireNonNull(o2fVar2, "source2 is null");
        d3b.requireNonNull(o2fVar3, "source3 is null");
        return zipArray(ho6.toFunction(ym6Var), o2fVar, o2fVar2, o2fVar3);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <U> pxe<T> delaySubscription(p1d<U> p1dVar) {
        d3b.requireNonNull(p1dVar, "other is null");
        return exd.onAssembly(new jye(this, p1dVar));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concat(o2f<? extends T> o2fVar, o2f<? extends T> o2fVar2) {
        d3b.requireNonNull(o2fVar, "source1 is null");
        d3b.requireNonNull(o2fVar2, "source2 is null");
        return concat(ww5.fromArray(o2fVar, o2fVar2));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> merge(o2f<? extends T> o2fVar, o2f<? extends T> o2fVar2, o2f<? extends T> o2fVar3) {
        d3b.requireNonNull(o2fVar, "source1 is null");
        d3b.requireNonNull(o2fVar2, "source2 is null");
        d3b.requireNonNull(o2fVar3, "source3 is null");
        return merge(ww5.fromArray(o2fVar, o2fVar2, o2fVar3));
    }

    @yv1
    @p6e("io.reactivex:computation")
    public final pxe<T> delaySubscription(long j, TimeUnit timeUnit) {
        return delaySubscription(j, timeUnit, v6e.computation());
    }

    @yv1
    @p6e("custom")
    public final pxe<T> delaySubscription(long j, TimeUnit timeUnit, d6e d6eVar) {
        return delaySubscription(Observable.timer(j, timeUnit, d6eVar));
    }

    @Override // defpackage.o2f
    @p6e("none")
    public final void subscribe(m1f<? super T> m1fVar) {
        d3b.requireNonNull(m1fVar, "observer is null");
        m1f<? super T> m1fVarOnSubscribe = exd.onSubscribe(this, m1fVar);
        d3b.requireNonNull(m1fVarOnSubscribe, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            subscribeActual(m1fVarOnSubscribe);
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
    public static <T> ww5<T> concat(o2f<? extends T> o2fVar, o2f<? extends T> o2fVar2, o2f<? extends T> o2fVar3) {
        d3b.requireNonNull(o2fVar, "source1 is null");
        d3b.requireNonNull(o2fVar2, "source2 is null");
        d3b.requireNonNull(o2fVar3, "source3 is null");
        return concat(ww5.fromArray(o2fVar, o2fVar2, o2fVar3));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> mergeDelayError(o2f<? extends T> o2fVar, o2f<? extends T> o2fVar2, o2f<? extends T> o2fVar3, o2f<? extends T> o2fVar4) {
        d3b.requireNonNull(o2fVar, "source1 is null");
        d3b.requireNonNull(o2fVar2, "source2 is null");
        d3b.requireNonNull(o2fVar3, "source3 is null");
        d3b.requireNonNull(o2fVar4, "source4 is null");
        return mergeDelayError(ww5.fromArray(o2fVar, o2fVar2, o2fVar3, o2fVar4));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T1, T2, T3, T4, R> pxe<R> zip(o2f<? extends T1> o2fVar, o2f<? extends T2> o2fVar2, o2f<? extends T3> o2fVar3, o2f<? extends T4> o2fVar4, cn6<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> cn6Var) {
        d3b.requireNonNull(o2fVar, "source1 is null");
        d3b.requireNonNull(o2fVar2, "source2 is null");
        d3b.requireNonNull(o2fVar3, "source3 is null");
        d3b.requireNonNull(o2fVar4, "source4 is null");
        return zipArray(ho6.toFunction(cn6Var), o2fVar, o2fVar2, o2fVar3, o2fVar4);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> merge(o2f<? extends T> o2fVar, o2f<? extends T> o2fVar2, o2f<? extends T> o2fVar3, o2f<? extends T> o2fVar4) {
        d3b.requireNonNull(o2fVar, "source1 is null");
        d3b.requireNonNull(o2fVar2, "source2 is null");
        d3b.requireNonNull(o2fVar3, "source3 is null");
        d3b.requireNonNull(o2fVar4, "source4 is null");
        return merge(ww5.fromArray(o2fVar, o2fVar2, o2fVar3, o2fVar4));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concat(o2f<? extends T> o2fVar, o2f<? extends T> o2fVar2, o2f<? extends T> o2fVar3, o2f<? extends T> o2fVar4) {
        d3b.requireNonNull(o2fVar, "source1 is null");
        d3b.requireNonNull(o2fVar2, "source2 is null");
        d3b.requireNonNull(o2fVar3, "source3 is null");
        d3b.requireNonNull(o2fVar4, "source4 is null");
        return concat(ww5.fromArray(o2fVar, o2fVar2, o2fVar3, o2fVar4));
    }

    @yv1
    @p6e("none")
    @hya
    public static <T1, T2, T3, T4, T5, R> pxe<R> zip(o2f<? extends T1> o2fVar, o2f<? extends T2> o2fVar2, o2f<? extends T3> o2fVar3, o2f<? extends T4> o2fVar4, o2f<? extends T5> o2fVar5, in6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> in6Var) {
        d3b.requireNonNull(o2fVar, "source1 is null");
        d3b.requireNonNull(o2fVar2, "source2 is null");
        d3b.requireNonNull(o2fVar3, "source3 is null");
        d3b.requireNonNull(o2fVar4, "source4 is null");
        d3b.requireNonNull(o2fVar5, "source5 is null");
        return zipArray(ho6.toFunction(in6Var), o2fVar, o2fVar2, o2fVar3, o2fVar4, o2fVar5);
    }

    @yv1
    @p6e("none")
    @hya
    public static <T1, T2, T3, T4, T5, T6, R> pxe<R> zip(o2f<? extends T1> o2fVar, o2f<? extends T2> o2fVar2, o2f<? extends T3> o2fVar3, o2f<? extends T4> o2fVar4, o2f<? extends T5> o2fVar5, o2f<? extends T6> o2fVar6, ln6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> ln6Var) {
        d3b.requireNonNull(o2fVar, "source1 is null");
        d3b.requireNonNull(o2fVar2, "source2 is null");
        d3b.requireNonNull(o2fVar3, "source3 is null");
        d3b.requireNonNull(o2fVar4, "source4 is null");
        d3b.requireNonNull(o2fVar5, "source5 is null");
        d3b.requireNonNull(o2fVar6, "source6 is null");
        return zipArray(ho6.toFunction(ln6Var), o2fVar, o2fVar2, o2fVar3, o2fVar4, o2fVar5, o2fVar6);
    }

    @yv1
    @p6e("none")
    @hya
    public static <T1, T2, T3, T4, T5, T6, T7, R> pxe<R> zip(o2f<? extends T1> o2fVar, o2f<? extends T2> o2fVar2, o2f<? extends T3> o2fVar3, o2f<? extends T4> o2fVar4, o2f<? extends T5> o2fVar5, o2f<? extends T6> o2fVar6, o2f<? extends T7> o2fVar7, on6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> on6Var) {
        d3b.requireNonNull(o2fVar, "source1 is null");
        d3b.requireNonNull(o2fVar2, "source2 is null");
        d3b.requireNonNull(o2fVar3, "source3 is null");
        d3b.requireNonNull(o2fVar4, "source4 is null");
        d3b.requireNonNull(o2fVar5, "source5 is null");
        d3b.requireNonNull(o2fVar6, "source6 is null");
        d3b.requireNonNull(o2fVar7, "source7 is null");
        return zipArray(ho6.toFunction(on6Var), o2fVar, o2fVar2, o2fVar3, o2fVar4, o2fVar5, o2fVar6, o2fVar7);
    }

    @yv1
    @p6e("none")
    @hya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> pxe<R> zip(o2f<? extends T1> o2fVar, o2f<? extends T2> o2fVar2, o2f<? extends T3> o2fVar3, o2f<? extends T4> o2fVar4, o2f<? extends T5> o2fVar5, o2f<? extends T6> o2fVar6, o2f<? extends T7> o2fVar7, o2f<? extends T8> o2fVar8, rn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> rn6Var) {
        d3b.requireNonNull(o2fVar, "source1 is null");
        d3b.requireNonNull(o2fVar2, "source2 is null");
        d3b.requireNonNull(o2fVar3, "source3 is null");
        d3b.requireNonNull(o2fVar4, "source4 is null");
        d3b.requireNonNull(o2fVar5, "source5 is null");
        d3b.requireNonNull(o2fVar6, "source6 is null");
        d3b.requireNonNull(o2fVar7, "source7 is null");
        d3b.requireNonNull(o2fVar8, "source8 is null");
        return zipArray(ho6.toFunction(rn6Var), o2fVar, o2fVar2, o2fVar3, o2fVar4, o2fVar5, o2fVar6, o2fVar7, o2fVar8);
    }

    @yv1
    @p6e("none")
    @hya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> pxe<R> zip(o2f<? extends T1> o2fVar, o2f<? extends T2> o2fVar2, o2f<? extends T3> o2fVar3, o2f<? extends T4> o2fVar4, o2f<? extends T5> o2fVar5, o2f<? extends T6> o2fVar6, o2f<? extends T7> o2fVar7, o2f<? extends T8> o2fVar8, o2f<? extends T9> o2fVar9, un6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> un6Var) {
        d3b.requireNonNull(o2fVar, "source1 is null");
        d3b.requireNonNull(o2fVar2, "source2 is null");
        d3b.requireNonNull(o2fVar3, "source3 is null");
        d3b.requireNonNull(o2fVar4, "source4 is null");
        d3b.requireNonNull(o2fVar5, "source5 is null");
        d3b.requireNonNull(o2fVar6, "source6 is null");
        d3b.requireNonNull(o2fVar7, "source7 is null");
        d3b.requireNonNull(o2fVar8, "source8 is null");
        d3b.requireNonNull(o2fVar9, "source9 is null");
        return zipArray(ho6.toFunction(un6Var), o2fVar, o2fVar2, o2fVar3, o2fVar4, o2fVar5, o2fVar6, o2fVar7, o2fVar8, o2fVar9);
    }
}
