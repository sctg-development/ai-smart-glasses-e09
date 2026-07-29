package defpackage;

import com.google.android.material.timepicker.RadialViewGroup;
import io.reactivex.Observable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ww5<T> implements p1d<T> {
    public static final int a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> amb(Iterable<? extends p1d<? extends T>> iterable) {
        d3b.requireNonNull(iterable, "sources is null");
        return exd.onAssembly(new bx5(null, iterable));
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> ambArray(p1d<? extends T>... p1dVarArr) {
        d3b.requireNonNull(p1dVarArr, "sources is null");
        int length = p1dVarArr.length;
        if (length == 0) {
            return empty();
        }
        return length == 1 ? fromPublisher(p1dVarArr[0]) : exd.onAssembly(new bx5(p1dVarArr, null));
    }

    public static int bufferSize() {
        return a;
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T, R> ww5<R> combineLatest(p1d<? extends T>[] p1dVarArr, fm6<? super Object[], ? extends R> fm6Var) {
        return combineLatest(p1dVarArr, fm6Var, bufferSize());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T, R> ww5<R> combineLatestDelayError(p1d<? extends T>[] p1dVarArr, fm6<? super Object[], ? extends R> fm6Var) {
        return combineLatestDelayError(p1dVarArr, fm6Var, bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concat(Iterable<? extends p1d<? extends T>> iterable) {
        d3b.requireNonNull(iterable, "sources is null");
        return fromIterable(iterable).concatMapDelayError(ho6.identity(), 2, false);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> concatArray(p1d<? extends T>... p1dVarArr) {
        if (p1dVarArr.length == 0) {
            return empty();
        }
        return p1dVarArr.length == 1 ? fromPublisher(p1dVarArr[0]) : exd.onAssembly(new ey5(p1dVarArr, false));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> concatArrayDelayError(p1d<? extends T>... p1dVarArr) {
        if (p1dVarArr.length == 0) {
            return empty();
        }
        return p1dVarArr.length == 1 ? fromPublisher(p1dVarArr[0]) : exd.onAssembly(new ey5(p1dVarArr, true));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> concatArrayEager(p1d<? extends T>... p1dVarArr) {
        return concatArrayEager(bufferSize(), bufferSize(), p1dVarArr);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> concatArrayEagerDelayError(p1d<? extends T>... p1dVarArr) {
        return concatArrayEagerDelayError(bufferSize(), bufferSize(), p1dVarArr);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concatDelayError(Iterable<? extends p1d<? extends T>> iterable) {
        d3b.requireNonNull(iterable, "sources is null");
        return fromIterable(iterable).concatMapDelayError(ho6.identity());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> concatEager(p1d<? extends p1d<? extends T>> p1dVar) {
        return concatEager(p1dVar, bufferSize(), bufferSize());
    }

    @fn0(zm0.SPECIAL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> create(x46<T> x46Var, dn0 dn0Var) {
        d3b.requireNonNull(x46Var, "source is null");
        d3b.requireNonNull(dn0Var, "mode is null");
        return exd.onAssembly(new iz5(x46Var, dn0Var));
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> defer(Callable<? extends p1d<? extends T>> callable) {
        d3b.requireNonNull(callable, "supplier is null");
        return exd.onAssembly(new pz5(callable));
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    private ww5<T> doOnEach(su2<? super T> su2Var, su2<? super Throwable> su2Var2, j8 j8Var, j8 j8Var2) {
        d3b.requireNonNull(su2Var, "onNext is null");
        d3b.requireNonNull(su2Var2, "onError is null");
        d3b.requireNonNull(j8Var, "onComplete is null");
        d3b.requireNonNull(j8Var2, "onAfterTerminate is null");
        return exd.onAssembly(new g06(this, su2Var, su2Var2, j8Var, j8Var2));
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public static <T> ww5<T> empty() {
        return exd.onAssembly(u06.b);
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> error(Callable<? extends Throwable> callable) {
        d3b.requireNonNull(callable, "supplier is null");
        return exd.onAssembly(new w06(callable));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> fromArray(T... tArr) {
        d3b.requireNonNull(tArr, "items is null");
        if (tArr.length == 0) {
            return empty();
        }
        return tArr.length == 1 ? just(tArr[0]) : exd.onAssembly(new r16(tArr));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> fromCallable(Callable<? extends T> callable) {
        d3b.requireNonNull(callable, "supplier is null");
        return exd.onAssembly(new u16(callable));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> fromFuture(Future<? extends T> future) {
        d3b.requireNonNull(future, "future is null");
        return exd.onAssembly(new y16(future, 0L, null));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> fromIterable(Iterable<? extends T> iterable) {
        d3b.requireNonNull(iterable, "source is null");
        return exd.onAssembly(new z16(iterable));
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> fromPublisher(p1d<? extends T> p1dVar) {
        if (p1dVar instanceof ww5) {
            return exd.onAssembly((ww5) p1dVar);
        }
        d3b.requireNonNull(p1dVar, "source is null");
        return exd.onAssembly(new e26(p1dVar));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> generate(su2<kq4<T>> su2Var) {
        d3b.requireNonNull(su2Var, "generator is null");
        return generate(ho6.nullSupplier(), u26.simpleGenerator(su2Var), ho6.emptyConsumer());
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public static ww5<Long> interval(long j, long j2, TimeUnit timeUnit) {
        return interval(j, j2, timeUnit, v6e.computation());
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public static ww5<Long> intervalRange(long j, long j2, long j3, long j4, TimeUnit timeUnit) {
        return intervalRange(j, j2, j3, j4, timeUnit, v6e.computation());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> just(T t) {
        d3b.requireNonNull(t, "item is null");
        return exd.onAssembly(new d36(t));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> merge(Iterable<? extends p1d<? extends T>> iterable, int i, int i2) {
        return fromIterable(iterable).flatMap(ho6.identity(), false, i, i2);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> mergeArray(int i, int i2, p1d<? extends T>... p1dVarArr) {
        return fromArray(p1dVarArr).flatMap(ho6.identity(), false, i, i2);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> mergeArrayDelayError(int i, int i2, p1d<? extends T>... p1dVarArr) {
        return fromArray(p1dVarArr).flatMap(ho6.identity(), true, i, i2);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> mergeDelayError(Iterable<? extends p1d<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(ho6.identity(), true);
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public static <T> ww5<T> never() {
        return exd.onAssembly(c46.b);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static ww5<Integer> range(int i, int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + i2);
        }
        if (i2 == 0) {
            return empty();
        }
        if (i2 == 1) {
            return just(Integer.valueOf(i));
        }
        if (((long) i) + ((long) (i2 - 1)) <= 2147483647L) {
            return exd.onAssembly(new i56(i, i2));
        }
        throw new IllegalArgumentException("Integer overflow");
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static ww5<Long> rangeLong(long j, long j2) {
        if (j2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j2);
        }
        if (j2 == 0) {
            return empty();
        }
        if (j2 == 1) {
            return just(Long.valueOf(j));
        }
        long j3 = (j2 - 1) + j;
        if (j <= 0 || j3 >= 0) {
            return exd.onAssembly(new k56(j, j2));
        }
        throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> pxe<Boolean> sequenceEqual(p1d<? extends T> p1dVar, p1d<? extends T> p1dVar2) {
        return sequenceEqual(p1dVar, p1dVar2, d3b.equalsPredicate(), bufferSize());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> switchOnNext(p1d<? extends p1d<? extends T>> p1dVar, int i) {
        return fromPublisher(p1dVar).switchMap(ho6.identity(), i);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> switchOnNextDelayError(p1d<? extends p1d<? extends T>> p1dVar) {
        return switchOnNextDelayError(p1dVar, bufferSize());
    }

    private ww5<T> timeout0(long j, TimeUnit timeUnit, p1d<? extends T> p1dVar, d6e d6eVar) {
        d3b.requireNonNull(timeUnit, "timeUnit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new h96(this, j, timeUnit, d6eVar, p1dVar));
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public static ww5<Long> timer(long j, TimeUnit timeUnit) {
        return timer(j, timeUnit, v6e.computation());
    }

    @fn0(zm0.NONE)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> unsafeCreate(p1d<T> p1dVar) {
        d3b.requireNonNull(p1dVar, "onSubscribe is null");
        if (p1dVar instanceof ww5) {
            throw new IllegalArgumentException("unsafeCreate(Flowable) should be upgraded");
        }
        return exd.onAssembly(new e26(p1dVar));
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public static <T, D> ww5<T> using(Callable<? extends D> callable, fm6<? super D, ? extends p1d<? extends T>> fm6Var, su2<? super D> su2Var) {
        return using(callable, fm6Var, su2Var, true);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T, R> ww5<R> zip(Iterable<? extends p1d<? extends T>> iterable, fm6<? super Object[], ? extends R> fm6Var) {
        d3b.requireNonNull(fm6Var, "zipper is null");
        d3b.requireNonNull(iterable, "sources is null");
        return exd.onAssembly(new ja6(null, iterable, fm6Var, bufferSize(), false));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T, R> ww5<R> zipArray(fm6<? super Object[], ? extends R> fm6Var, boolean z, int i, p1d<? extends T>... p1dVarArr) {
        if (p1dVarArr.length == 0) {
            return empty();
        }
        d3b.requireNonNull(fm6Var, "zipper is null");
        d3b.verifyPositive(i, "bufferSize");
        return exd.onAssembly(new ja6(p1dVarArr, null, fm6Var, i, z));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T, R> ww5<R> zipIterable(Iterable<? extends p1d<? extends T>> iterable, fm6<? super Object[], ? extends R> fm6Var, boolean z, int i) {
        d3b.requireNonNull(fm6Var, "zipper is null");
        d3b.requireNonNull(iterable, "sources is null");
        d3b.verifyPositive(i, "bufferSize");
        return exd.onAssembly(new ja6(null, iterable, fm6Var, i, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <R> ww5<R> a(fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i, boolean z) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "bufferSize");
        if (!(this instanceof t3e)) {
            return exd.onAssembly(new y76(this, fm6Var, i, z));
        }
        Object objCall = ((t3e) this).call();
        return objCall == null ? empty() : o66.scalarXMap(objCall, fm6Var);
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final pxe<Boolean> all(sqc<? super T> sqcVar) {
        d3b.requireNonNull(sqcVar, "predicate is null");
        return exd.onAssembly(new zw5(this, sqcVar));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> ambWith(p1d<? extends T> p1dVar) {
        d3b.requireNonNull(p1dVar, "other is null");
        return ambArray(this, p1dVar);
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final pxe<Boolean> any(sqc<? super T> sqcVar) {
        d3b.requireNonNull(sqcVar, "predicate is null");
        return exd.onAssembly(new fx5(this, sqcVar));
    }

    @yv1
    @fn0(zm0.SPECIAL)
    @p6e("none")
    public final <R> R as(@hya dz5<T, ? extends R> dz5Var) {
        return (R) ((dz5) d3b.requireNonNull(dz5Var, "converter is null")).apply(this);
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final T blockingFirst() {
        n51 n51Var = new n51();
        subscribe((v76) n51Var);
        T tBlockingGet = n51Var.blockingGet();
        if (tBlockingGet != null) {
            return tBlockingGet;
        }
        throw new NoSuchElementException();
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final void blockingForEach(su2<? super T> su2Var) {
        Iterator<T> it = blockingIterable().iterator();
        while (it.hasNext()) {
            try {
                su2Var.accept(it.next());
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                ((p84) it).dispose();
                throw az4.wrapOrThrow(th);
            }
        }
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final Iterable<T> blockingIterable() {
        return blockingIterable(bufferSize());
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final T blockingLast() {
        d61 d61Var = new d61();
        subscribe((v76) d61Var);
        T tBlockingGet = d61Var.blockingGet();
        if (tBlockingGet != null) {
            return tBlockingGet;
        }
        throw new NoSuchElementException();
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final Iterable<T> blockingLatest() {
        return new q51(this);
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final Iterable<T> blockingMostRecent(T t) {
        return new s51(this, t);
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final Iterable<T> blockingNext() {
        return new u51(this);
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final T blockingSingle() {
        return singleOrError().blockingGet();
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final void blockingSubscribe() {
        kx5.subscribe(this);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<List<T>> buffer(int i) {
        return buffer(i, i);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> cache() {
        return cacheWithInitialCapacity(16);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> cacheWithInitialCapacity(int i) {
        d3b.verifyPositive(i, "initialCapacity");
        return exd.onAssembly(new ux5(this, i));
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final <U> ww5<U> cast(Class<U> cls) {
        d3b.requireNonNull(cls, "clazz is null");
        return (ww5<U>) map(ho6.castFunction(cls));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <U> pxe<U> collect(Callable<? extends U> callable, bz0<? super U, ? super T> bz0Var) {
        d3b.requireNonNull(callable, "initialItemSupplier is null");
        d3b.requireNonNull(bz0Var, "collector is null");
        return exd.onAssembly(new yx5(this, callable, bz0Var));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <U> pxe<U> collectInto(U u, bz0<? super U, ? super T> bz0Var) {
        d3b.requireNonNull(u, "initialItem is null");
        return collect(ho6.justCallable(u), bz0Var);
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final <R> ww5<R> compose(q96<? super T, ? extends R> q96Var) {
        return fromPublisher(((q96) d3b.requireNonNull(q96Var, "composer is null")).apply(this));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <R> ww5<R> concatMap(fm6<? super T, ? extends p1d<? extends R>> fm6Var) {
        return concatMap(fm6Var, 2);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ie2 concatMapCompletable(fm6<? super T, ? extends ai2> fm6Var) {
        return concatMapCompletable(fm6Var, 2);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ie2 concatMapCompletableDelayError(fm6<? super T, ? extends ai2> fm6Var) {
        return concatMapCompletableDelayError(fm6Var, true, 2);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <R> ww5<R> concatMapDelayError(fm6<? super T, ? extends p1d<? extends R>> fm6Var) {
        return concatMapDelayError(fm6Var, 2, true);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <R> ww5<R> concatMapEager(fm6<? super T, ? extends p1d<? extends R>> fm6Var) {
        return concatMapEager(fm6Var, bufferSize(), bufferSize());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <R> ww5<R> concatMapEagerDelayError(fm6<? super T, ? extends p1d<? extends R>> fm6Var, boolean z) {
        return concatMapEagerDelayError(fm6Var, bufferSize(), bufferSize(), z);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <U> ww5<U> concatMapIterable(fm6<? super T, ? extends Iterable<? extends U>> fm6Var) {
        return concatMapIterable(fm6Var, 2);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <R> ww5<R> concatMapMaybe(fm6<? super T, ? extends ow9<? extends R>> fm6Var) {
        return concatMapMaybe(fm6Var, 2);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <R> ww5<R> concatMapMaybeDelayError(fm6<? super T, ? extends ow9<? extends R>> fm6Var) {
        return concatMapMaybeDelayError(fm6Var, true, 2);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <R> ww5<R> concatMapSingle(fm6<? super T, ? extends o2f<? extends R>> fm6Var) {
        return concatMapSingle(fm6Var, 2);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <R> ww5<R> concatMapSingleDelayError(fm6<? super T, ? extends o2f<? extends R>> fm6Var) {
        return concatMapSingleDelayError(fm6Var, true, 2);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> concatWith(p1d<? extends T> p1dVar) {
        d3b.requireNonNull(p1dVar, "other is null");
        return concat(this, p1dVar);
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final pxe<Boolean> contains(Object obj) {
        d3b.requireNonNull(obj, "item is null");
        return any(ho6.equalsWith(obj));
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final pxe<Long> count() {
        return exd.onAssembly(new gz5(this));
    }

    @fn0(zm0.ERROR)
    @p6e("none")
    @yv1
    @hya
    public final <U> ww5<T> debounce(fm6<? super T, ? extends p1d<U>> fm6Var) {
        d3b.requireNonNull(fm6Var, "debounceIndicator is null");
        return exd.onAssembly(new kz5(this, fm6Var));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> defaultIfEmpty(T t) {
        d3b.requireNonNull(t, "defaultItem is null");
        return switchIfEmpty(just(t));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <U> ww5<T> delay(fm6<? super T, ? extends p1d<U>> fm6Var) {
        d3b.requireNonNull(fm6Var, "itemDelayIndicator is null");
        return (ww5<T>) flatMap(u26.itemDelay(fm6Var));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <U> ww5<T> delaySubscription(p1d<U> p1dVar) {
        d3b.requireNonNull(p1dVar, "subscriptionIndicator is null");
        return exd.onAssembly(new sz5(this, p1dVar));
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @Deprecated
    @yv1
    public final <T2> ww5<T2> dematerialize() {
        return exd.onAssembly(new uz5(this, ho6.identity()));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> distinct() {
        return distinct(ho6.identity(), ho6.createHashSet());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> distinctUntilChanged() {
        return distinctUntilChanged(ho6.identity());
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<T> doAfterNext(su2<? super T> su2Var) {
        d3b.requireNonNull(su2Var, "onAfterNext is null");
        return exd.onAssembly(new c06(this, su2Var));
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<T> doAfterTerminate(j8 j8Var) {
        return doOnEach(ho6.emptyConsumer(), ho6.emptyConsumer(), ho6.c, j8Var);
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<T> doFinally(j8 j8Var) {
        d3b.requireNonNull(j8Var, "onFinally is null");
        return exd.onAssembly(new e06(this, j8Var));
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<T> doOnCancel(j8 j8Var) {
        return doOnLifecycle(ho6.emptyConsumer(), ho6.g, j8Var);
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<T> doOnComplete(j8 j8Var) {
        return doOnEach(ho6.emptyConsumer(), ho6.emptyConsumer(), j8Var, ho6.c);
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<T> doOnError(su2<? super Throwable> su2Var) {
        su2<? super T> su2VarEmptyConsumer = ho6.emptyConsumer();
        j8 j8Var = ho6.c;
        return doOnEach(su2VarEmptyConsumer, su2Var, j8Var, j8Var);
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> doOnLifecycle(su2<? super vof> su2Var, p79 p79Var, j8 j8Var) {
        d3b.requireNonNull(su2Var, "onSubscribe is null");
        d3b.requireNonNull(p79Var, "onRequest is null");
        d3b.requireNonNull(j8Var, "onCancel is null");
        return exd.onAssembly(new i06(this, su2Var, p79Var, j8Var));
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<T> doOnNext(su2<? super T> su2Var) {
        su2<? super Throwable> su2VarEmptyConsumer = ho6.emptyConsumer();
        j8 j8Var = ho6.c;
        return doOnEach(su2Var, su2VarEmptyConsumer, j8Var, j8Var);
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<T> doOnRequest(p79 p79Var) {
        return doOnLifecycle(ho6.emptyConsumer(), p79Var, ho6.c);
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<T> doOnSubscribe(su2<? super vof> su2Var) {
        return doOnLifecycle(su2Var, ho6.g, ho6.c);
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<T> doOnTerminate(j8 j8Var) {
        return doOnEach(ho6.emptyConsumer(), ho6.actionConsumer(j8Var), j8Var, ho6.c);
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final gr9<T> elementAt(long j) {
        if (j >= 0) {
            return exd.onAssembly(new m06(this, j));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final pxe<T> elementAtOrError(long j) {
        if (j >= 0) {
            return exd.onAssembly(new p06(this, j, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> filter(sqc<? super T> sqcVar) {
        d3b.requireNonNull(sqcVar, "predicate is null");
        return exd.onAssembly(new x06(this, sqcVar));
    }

    @yv1
    @fn0(zm0.SPECIAL)
    @p6e("none")
    public final pxe<T> first(T t) {
        return elementAt(0L, t);
    }

    @yv1
    @fn0(zm0.SPECIAL)
    @p6e("none")
    public final gr9<T> firstElement() {
        return elementAt(0L);
    }

    @yv1
    @fn0(zm0.SPECIAL)
    @p6e("none")
    public final pxe<T> firstOrError() {
        return elementAtOrError(0L);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <R> ww5<R> flatMap(fm6<? super T, ? extends p1d<? extends R>> fm6Var) {
        return flatMap((fm6) fm6Var, false, bufferSize(), bufferSize());
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final ie2 flatMapCompletable(fm6<? super T, ? extends ai2> fm6Var) {
        return flatMapCompletable(fm6Var, false, Integer.MAX_VALUE);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <U> ww5<U> flatMapIterable(fm6<? super T, ? extends Iterable<? extends U>> fm6Var) {
        return flatMapIterable(fm6Var, bufferSize());
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final <R> ww5<R> flatMapMaybe(fm6<? super T, ? extends ow9<? extends R>> fm6Var) {
        return flatMapMaybe(fm6Var, false, Integer.MAX_VALUE);
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final <R> ww5<R> flatMapSingle(fm6<? super T, ? extends o2f<? extends R>> fm6Var) {
        return flatMapSingle(fm6Var, false, Integer.MAX_VALUE);
    }

    @yv1
    @fn0(zm0.NONE)
    @p6e("none")
    public final p84 forEach(su2<? super T> su2Var) {
        return subscribe(su2Var);
    }

    @yv1
    @fn0(zm0.NONE)
    @p6e("none")
    public final p84 forEachWhile(sqc<? super T> sqcVar) {
        return forEachWhile(sqcVar, ho6.f, ho6.c);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <K> ww5<fz6<K, T>> groupBy(fm6<? super T, ? extends K> fm6Var) {
        return (ww5<fz6<K, T>>) groupBy(fm6Var, ho6.identity(), false, bufferSize());
    }

    @fn0(zm0.ERROR)
    @p6e("none")
    @yv1
    @hya
    public final <TRight, TLeftEnd, TRightEnd, R> ww5<R> groupJoin(p1d<? extends TRight> p1dVar, fm6<? super T, ? extends p1d<TLeftEnd>> fm6Var, fm6<? super TRight, ? extends p1d<TRightEnd>> fm6Var2, fz0<? super T, ? super ww5<TRight>, ? extends R> fz0Var) {
        d3b.requireNonNull(p1dVar, "other is null");
        d3b.requireNonNull(fm6Var, "leftEnd is null");
        d3b.requireNonNull(fm6Var2, "rightEnd is null");
        d3b.requireNonNull(fz0Var, "resultSelector is null");
        return exd.onAssembly(new m26(this, p1dVar, fm6Var, fm6Var2, fz0Var));
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<T> hide() {
        return exd.onAssembly(new o26(this));
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final ie2 ignoreElements() {
        return exd.onAssembly(new s26(this));
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final pxe<Boolean> isEmpty() {
        return all(ho6.alwaysFalse());
    }

    @fn0(zm0.ERROR)
    @p6e("none")
    @yv1
    @hya
    public final <TRight, TLeftEnd, TRightEnd, R> ww5<R> join(p1d<? extends TRight> p1dVar, fm6<? super T, ? extends p1d<TLeftEnd>> fm6Var, fm6<? super TRight, ? extends p1d<TRightEnd>> fm6Var2, fz0<? super T, ? super TRight, ? extends R> fz0Var) {
        d3b.requireNonNull(p1dVar, "other is null");
        d3b.requireNonNull(fm6Var, "leftEnd is null");
        d3b.requireNonNull(fm6Var2, "rightEnd is null");
        d3b.requireNonNull(fz0Var, "resultSelector is null");
        return exd.onAssembly(new a36(this, p1dVar, fm6Var, fm6Var2, fz0Var));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final pxe<T> last(T t) {
        d3b.requireNonNull(t, "defaultItem");
        return exd.onAssembly(new g36(this, t));
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final gr9<T> lastElement() {
        return exd.onAssembly(new e36(this));
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final pxe<T> lastOrError() {
        return exd.onAssembly(new g36(this, null));
    }

    @fn0(zm0.SPECIAL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> lift(z46<? extends R, ? super T> z46Var) {
        d3b.requireNonNull(z46Var, "lifter is null");
        return exd.onAssembly(new k36(this, z46Var));
    }

    @yv1
    @fn0(zm0.SPECIAL)
    @p6e("none")
    public final ww5<T> limit(long j) {
        if (j >= 0) {
            return exd.onAssembly(new l36(this, j));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j);
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> map(fm6<? super T, ? extends R> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new m36(this, fm6Var));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<pza<T>> materialize() {
        return exd.onAssembly(new t36(this));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> mergeWith(p1d<? extends T> p1dVar) {
        d3b.requireNonNull(p1dVar, "other is null");
        return merge(this, p1dVar);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("custom")
    public final ww5<T> observeOn(d6e d6eVar) {
        return observeOn(d6eVar, false, bufferSize());
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final <U> ww5<U> ofType(Class<U> cls) {
        d3b.requireNonNull(cls, "clazz is null");
        return filter(ho6.isInstanceOf(cls)).cast(cls);
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final ww5<T> onBackpressureBuffer() {
        return onBackpressureBuffer(bufferSize(), false, true);
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final ww5<T> onBackpressureDrop() {
        return exd.onAssembly(new j46(this));
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final ww5<T> onBackpressureLatest() {
        return exd.onAssembly(new n46(this));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> onErrorResumeNext(fm6<? super Throwable, ? extends p1d<? extends T>> fm6Var) {
        d3b.requireNonNull(fm6Var, "resumeFunction is null");
        return exd.onAssembly(new s46(this, fm6Var, false));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> onErrorReturn(fm6<? super Throwable, ? extends T> fm6Var) {
        d3b.requireNonNull(fm6Var, "valueSupplier is null");
        return exd.onAssembly(new u46(this, fm6Var));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> onErrorReturnItem(T t) {
        d3b.requireNonNull(t, "item is null");
        return onErrorReturn(ho6.justFunction(t));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> onExceptionResumeNext(p1d<? extends T> p1dVar) {
        d3b.requireNonNull(p1dVar, "next is null");
        return exd.onAssembly(new s46(this, ho6.justFunction(p1dVar), true));
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<T> onTerminateDetach() {
        return exd.onAssembly(new wz5(this));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final mxb<T> parallel() {
        return mxb.from(this);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final pr2<T> publish() {
        return publish(bufferSize());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> rebatchRequests(int i) {
        return observeOn(xj7.c, true, i);
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final gr9<T> reduce(fz0<T, T, T> fz0Var) {
        d3b.requireNonNull(fz0Var, "reducer is null");
        return exd.onAssembly(new o56(this, fz0Var));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <R> pxe<R> reduceWith(Callable<R> callable, fz0<R, ? super T, R> fz0Var) {
        d3b.requireNonNull(callable, "seedSupplier is null");
        d3b.requireNonNull(fz0Var, "reducer is null");
        return exd.onAssembly(new t56(this, callable, fz0Var));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> repeat() {
        return repeat(Long.MAX_VALUE);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> repeatUntil(l91 l91Var) {
        d3b.requireNonNull(l91Var, "stop is null");
        return exd.onAssembly(new y56(this, l91Var));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> repeatWhen(fm6<? super ww5<Object>, ? extends p1d<?>> fm6Var) {
        d3b.requireNonNull(fm6Var, "handler is null");
        return exd.onAssembly(new a66(this, fm6Var));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final pr2<T> replay() {
        return c66.createFrom(this);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> retry() {
        return retry(Long.MAX_VALUE, ho6.alwaysTrue());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> retryUntil(l91 l91Var) {
        d3b.requireNonNull(l91Var, "stop is null");
        return retry(Long.MAX_VALUE, ho6.predicateReverseFor(l91Var));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> retryWhen(fm6<? super ww5<Throwable>, ? extends p1d<?>> fm6Var) {
        d3b.requireNonNull(fm6Var, "handler is null");
        return exd.onAssembly(new i66(this, fm6Var));
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final void safeSubscribe(oof<? super T> oofVar) {
        d3b.requireNonNull(oofVar, "s is null");
        if (oofVar instanceof p2e) {
            subscribe((v76) oofVar);
        } else {
            subscribe((v76) new p2e(oofVar));
        }
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public final ww5<T> sample(long j, TimeUnit timeUnit) {
        return sample(j, timeUnit, v6e.computation());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> scan(fz0<T, T, T> fz0Var) {
        d3b.requireNonNull(fz0Var, "accumulator is null");
        return exd.onAssembly(new q66(this, fz0Var));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> scanWith(Callable<R> callable, fz0<R, ? super T, R> fz0Var) {
        d3b.requireNonNull(callable, "seedSupplier is null");
        d3b.requireNonNull(fz0Var, "accumulator is null");
        return exd.onAssembly(new s66(this, callable, fz0Var));
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<T> serialize() {
        return exd.onAssembly(new z66(this));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> share() {
        return publish().refCount();
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final pxe<T> single(T t) {
        d3b.requireNonNull(t, "defaultItem is null");
        return exd.onAssembly(new e76(this, t));
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final gr9<T> singleElement() {
        return exd.onAssembly(new c76(this));
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final pxe<T> singleOrError() {
        return exd.onAssembly(new e76(this, null));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> skip(long j) {
        return j <= 0 ? exd.onAssembly(this) : exd.onAssembly(new h76(this, j));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> skipLast(int i) {
        if (i >= 0) {
            return i == 0 ? exd.onAssembly(this) : exd.onAssembly(new j76(this, i));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + i);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <U> ww5<T> skipUntil(p1d<U> p1dVar) {
        d3b.requireNonNull(p1dVar, "other is null");
        return exd.onAssembly(new n76(this, p1dVar));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> skipWhile(sqc<? super T> sqcVar) {
        d3b.requireNonNull(sqcVar, "predicate is null");
        return exd.onAssembly(new p76(this, sqcVar));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> sorted() {
        return toList().toFlowable().map(ho6.listSorter(ho6.naturalComparator())).flatMapIterable(ho6.identity());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> startWith(Iterable<? extends T> iterable) {
        return concatArray(fromIterable(iterable), this);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> startWithArray(T... tArr) {
        ww5 ww5VarFromArray = fromArray(tArr);
        return ww5VarFromArray == empty() ? exd.onAssembly(this) : concatArray(ww5VarFromArray, this);
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final p84 subscribe() {
        return subscribe(ho6.emptyConsumer(), ho6.f, ho6.c, u26.i.INSTANCE);
    }

    public abstract void subscribeActual(oof<? super T> oofVar);

    @fn0(zm0.PASS_THROUGH)
    @p6e("custom")
    @yv1
    @hya
    public final ww5<T> subscribeOn(@hya d6e d6eVar) {
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return subscribeOn(d6eVar, !(this instanceof iz5));
    }

    @yv1
    @fn0(zm0.SPECIAL)
    @p6e("none")
    public final <E extends oof<? super T>> E subscribeWith(E e) {
        subscribe(e);
        return e;
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> switchIfEmpty(p1d<? extends T> p1dVar) {
        d3b.requireNonNull(p1dVar, "other is null");
        return exd.onAssembly(new w76(this, p1dVar));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <R> ww5<R> switchMap(fm6<? super T, ? extends p1d<? extends R>> fm6Var) {
        return switchMap(fm6Var, bufferSize());
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final ie2 switchMapCompletable(@hya fm6<? super T, ? extends ai2> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new a86(this, fm6Var, false));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final ie2 switchMapCompletableDelayError(@hya fm6<? super T, ? extends ai2> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new a86(this, fm6Var, true));
    }

    @yv1
    @fn0(zm0.SPECIAL)
    @p6e("none")
    public final <R> ww5<R> switchMapDelayError(fm6<? super T, ? extends p1d<? extends R>> fm6Var) {
        return switchMapDelayError(fm6Var, bufferSize());
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> switchMapMaybe(@hya fm6<? super T, ? extends ow9<? extends R>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new d86(this, fm6Var, false));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> switchMapMaybeDelayError(@hya fm6<? super T, ? extends ow9<? extends R>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new d86(this, fm6Var, true));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> switchMapSingle(@hya fm6<? super T, ? extends o2f<? extends R>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new g86(this, fm6Var, false));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> switchMapSingleDelayError(@hya fm6<? super T, ? extends o2f<? extends R>> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        return exd.onAssembly(new g86(this, fm6Var, true));
    }

    @yv1
    @fn0(zm0.SPECIAL)
    @p6e("none")
    public final ww5<T> take(long j) {
        if (j >= 0) {
            return exd.onAssembly(new j86(this, j));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> takeLast(int i) {
        if (i >= 0) {
            if (i == 0) {
                return exd.onAssembly(new q26(this));
            }
            return i == 1 ? exd.onAssembly(new n86(this)) : exd.onAssembly(new l86(this, i));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + i);
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> takeUntil(sqc<? super T> sqcVar) {
        d3b.requireNonNull(sqcVar, "stopPredicate is null");
        return exd.onAssembly(new v86(this, sqcVar));
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> takeWhile(sqc<? super T> sqcVar) {
        d3b.requireNonNull(sqcVar, "predicate is null");
        return exd.onAssembly(new x86(this, sqcVar));
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final l0g<T> test() {
        l0g<T> l0gVar = new l0g<>();
        subscribe((v76) l0gVar);
        return l0gVar;
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public final ww5<T> throttleFirst(long j, TimeUnit timeUnit) {
        return throttleFirst(j, timeUnit, v6e.computation());
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public final ww5<T> throttleLast(long j, TimeUnit timeUnit) {
        return sample(j, timeUnit);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public final ww5<T> throttleLatest(long j, TimeUnit timeUnit) {
        return throttleLatest(j, timeUnit, v6e.computation(), false);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public final ww5<T> throttleWithTimeout(long j, TimeUnit timeUnit) {
        return debounce(j, timeUnit);
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<acg<T>> timeInterval() {
        return timeInterval(TimeUnit.MILLISECONDS, v6e.computation());
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final <V> ww5<T> timeout(fm6<? super T, ? extends p1d<V>> fm6Var) {
        return timeout0(null, fm6Var, null);
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<acg<T>> timestamp() {
        return timestamp(TimeUnit.MILLISECONDS, v6e.computation());
    }

    @yv1
    @fn0(zm0.SPECIAL)
    @p6e("none")
    public final <R> R to(fm6<? super ww5<T>, R> fm6Var) {
        try {
            return (R) ((fm6) d3b.requireNonNull(fm6Var, "converter is null")).apply(this);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            throw az4.wrapOrThrow(th);
        }
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final Future<T> toFuture() {
        return (Future) subscribeWith(new ip6());
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final pxe<List<T>> toList() {
        return exd.onAssembly(new n96(this));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <K> pxe<Map<K, T>> toMap(fm6<? super T, ? extends K> fm6Var) {
        d3b.requireNonNull(fm6Var, "keySelector is null");
        return (pxe<Map<K, T>>) collect(h57.asCallable(), ho6.toMapKeySelector(fm6Var));
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final <K> pxe<Map<K, Collection<T>>> toMultimap(fm6<? super T, ? extends K> fm6Var) {
        return (pxe<Map<K, Collection<T>>>) toMultimap(fm6Var, ho6.identity(), h57.asCallable(), r60.asFunction());
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final Observable<T> toObservable() {
        return exd.onAssembly(new a9b(this));
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final pxe<List<T>> toSortedList() {
        return toSortedList(ho6.naturalComparator());
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("custom")
    @yv1
    @hya
    public final ww5<T> unsubscribeOn(d6e d6eVar) {
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new r96(this, d6eVar));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<ww5<T>> window(long j) {
        return window(j, j, bufferSize());
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final <U, R> ww5<R> withLatestFrom(p1d<? extends U> p1dVar, fz0<? super T, ? super U, ? extends R> fz0Var) {
        d3b.requireNonNull(p1dVar, "other is null");
        d3b.requireNonNull(fz0Var, "combiner is null");
        return exd.onAssembly(new fa6(this, fz0Var, p1dVar));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <U, R> ww5<R> zipWith(Iterable<U> iterable, fz0<? super T, ? super U, ? extends R> fz0Var) {
        d3b.requireNonNull(iterable, "other is null");
        d3b.requireNonNull(fz0Var, "zipper is null");
        return exd.onAssembly(new la6(this, iterable, fz0Var));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T, R> ww5<R> combineLatest(fm6<? super Object[], ? extends R> fm6Var, p1d<? extends T>... p1dVarArr) {
        return combineLatest(p1dVarArr, fm6Var, bufferSize());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T, R> ww5<R> combineLatestDelayError(fm6<? super Object[], ? extends R> fm6Var, p1d<? extends T>... p1dVarArr) {
        return combineLatestDelayError(p1dVarArr, fm6Var, bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concatArrayEager(int i, int i2, p1d<? extends T>... p1dVarArr) {
        d3b.requireNonNull(p1dVarArr, "sources is null");
        d3b.verifyPositive(i, "maxConcurrency");
        d3b.verifyPositive(i2, "prefetch");
        return exd.onAssembly(new ky5(new r16(p1dVarArr), ho6.identity(), i, i2, zw4.IMMEDIATE));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> concatArrayEagerDelayError(int i, int i2, p1d<? extends T>... p1dVarArr) {
        return fromArray(p1dVarArr).concatMapEagerDelayError(ho6.identity(), i, i2, true);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concatEager(p1d<? extends p1d<? extends T>> p1dVar, int i, int i2) {
        d3b.requireNonNull(p1dVar, "sources is null");
        d3b.verifyPositive(i, "maxConcurrency");
        d3b.verifyPositive(i2, "prefetch");
        return exd.onAssembly(new ny5(p1dVar, ho6.identity(), i, i2, zw4.IMMEDIATE));
    }

    @fn0(zm0.ERROR)
    @p6e("custom")
    @yv1
    @hya
    public static ww5<Long> interval(long j, long j2, TimeUnit timeUnit, d6e d6eVar) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new w26(Math.max(0L, j), Math.max(0L, j2), timeUnit, d6eVar));
    }

    @fn0(zm0.ERROR)
    @p6e("custom")
    @yv1
    @hya
    public static ww5<Long> intervalRange(long j, long j2, long j3, long j4, TimeUnit timeUnit, d6e d6eVar) {
        if (j2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j2);
        }
        if (j2 == 0) {
            return empty().delay(j3, timeUnit, d6eVar);
        }
        long j5 = j + (j2 - 1);
        if (j > 0 && j5 < 0) {
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new y26(j, j5, Math.max(0L, j3), Math.max(0L, j4), timeUnit, d6eVar));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> merge(Iterable<? extends p1d<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(ho6.identity());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> mergeArray(p1d<? extends T>... p1dVarArr) {
        return fromArray(p1dVarArr).flatMap(ho6.identity(), p1dVarArr.length);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> mergeArrayDelayError(p1d<? extends T>... p1dVarArr) {
        return fromArray(p1dVarArr).flatMap(ho6.identity(), true, p1dVarArr.length);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> mergeDelayError(Iterable<? extends p1d<? extends T>> iterable, int i, int i2) {
        return fromIterable(iterable).flatMap(ho6.identity(), true, i, i2);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> pxe<Boolean> sequenceEqual(p1d<? extends T> p1dVar, p1d<? extends T> p1dVar2, iz0<? super T, ? super T> iz0Var) {
        return sequenceEqual(p1dVar, p1dVar2, iz0Var, bufferSize());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> switchOnNext(p1d<? extends p1d<? extends T>> p1dVar) {
        return fromPublisher(p1dVar).switchMap(ho6.identity());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> switchOnNextDelayError(p1d<? extends p1d<? extends T>> p1dVar, int i) {
        return fromPublisher(p1dVar).switchMapDelayError(ho6.identity(), i);
    }

    @fn0(zm0.ERROR)
    @p6e("custom")
    @yv1
    @hya
    public static ww5<Long> timer(long j, TimeUnit timeUnit, d6e d6eVar) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new j96(Math.max(0L, j), timeUnit, d6eVar));
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public static <T, D> ww5<T> using(Callable<? extends D> callable, fm6<? super D, ? extends p1d<? extends T>> fm6Var, su2<? super D> su2Var, boolean z) {
        d3b.requireNonNull(callable, "resourceSupplier is null");
        d3b.requireNonNull(fm6Var, "sourceSupplier is null");
        d3b.requireNonNull(su2Var, "resourceDisposer is null");
        return exd.onAssembly(new t96(callable, fm6Var, su2Var, z));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final Iterable<T> blockingIterable(int i) {
        d3b.verifyPositive(i, "bufferSize");
        return new o51(this, i);
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final T blockingSingle(T t) {
        return single(t).blockingGet();
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final void blockingSubscribe(su2<? super T> su2Var) {
        kx5.subscribe(this, su2Var, ho6.f, ho6.c);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<List<T>> buffer(int i, int i2) {
        return (ww5<List<T>>) buffer(i, i2, r60.asCallable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> concatMap(fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "prefetch");
        if (!(this instanceof t3e)) {
            return exd.onAssembly(new gy5(this, fm6Var, i, zw4.IMMEDIATE));
        }
        Object objCall = ((t3e) this).call();
        return objCall == null ? empty() : o66.scalarXMap(objCall, fm6Var);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ie2 concatMapCompletable(fm6<? super T, ? extends ai2> fm6Var, int i) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "prefetch");
        return exd.onAssembly(new iy5(this, fm6Var, zw4.IMMEDIATE, i));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ie2 concatMapCompletableDelayError(fm6<? super T, ? extends ai2> fm6Var, boolean z) {
        return concatMapCompletableDelayError(fm6Var, z, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> concatMapDelayError(fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i, boolean z) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "prefetch");
        if (!(this instanceof t3e)) {
            return exd.onAssembly(new gy5(this, fm6Var, i, z ? zw4.END : zw4.BOUNDARY));
        }
        Object objCall = ((t3e) this).call();
        return objCall == null ? empty() : o66.scalarXMap(objCall, fm6Var);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> concatMapEager(fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i, int i2) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "maxConcurrency");
        d3b.verifyPositive(i2, "prefetch");
        return exd.onAssembly(new ky5(this, fm6Var, i, i2, zw4.IMMEDIATE));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> concatMapEagerDelayError(fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i, int i2, boolean z) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "maxConcurrency");
        d3b.verifyPositive(i2, "prefetch");
        return exd.onAssembly(new ky5(this, fm6Var, i, i2, z ? zw4.END : zw4.BOUNDARY));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <U> ww5<U> concatMapIterable(fm6<? super T, ? extends Iterable<? extends U>> fm6Var, int i) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "prefetch");
        return exd.onAssembly(new o16(this, fm6Var, i));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> concatMapMaybe(fm6<? super T, ? extends ow9<? extends R>> fm6Var, int i) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "prefetch");
        return exd.onAssembly(new oy5(this, fm6Var, zw4.IMMEDIATE, i));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <R> ww5<R> concatMapMaybeDelayError(fm6<? super T, ? extends ow9<? extends R>> fm6Var, boolean z) {
        return concatMapMaybeDelayError(fm6Var, z, 2);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> concatMapSingle(fm6<? super T, ? extends o2f<? extends R>> fm6Var, int i) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "prefetch");
        return exd.onAssembly(new ty5(this, fm6Var, zw4.IMMEDIATE, i));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <R> ww5<R> concatMapSingleDelayError(fm6<? super T, ? extends o2f<? extends R>> fm6Var, boolean z) {
        return concatMapSingleDelayError(fm6Var, z, 2);
    }

    @b55
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> dematerialize(fm6<? super T, pza<R>> fm6Var) {
        d3b.requireNonNull(fm6Var, "selector is null");
        return exd.onAssembly(new uz5(this, fm6Var));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <K> ww5<T> distinct(fm6<? super T, K> fm6Var) {
        return distinct(fm6Var, ho6.createHashSet());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <K> ww5<T> distinctUntilChanged(fm6<? super T, K> fm6Var) {
        d3b.requireNonNull(fm6Var, "keySelector is null");
        return exd.onAssembly(new a06(this, fm6Var, d3b.equalsPredicate()));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <R> ww5<R> flatMap(fm6<? super T, ? extends p1d<? extends R>> fm6Var, boolean z) {
        return flatMap(fm6Var, z, bufferSize(), bufferSize());
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final ie2 flatMapCompletable(fm6<? super T, ? extends ai2> fm6Var, boolean z, int i) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "maxConcurrency");
        return exd.onAssembly(new e16(this, fm6Var, z, i));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <U> ww5<U> flatMapIterable(fm6<? super T, ? extends Iterable<? extends U>> fm6Var, int i) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "bufferSize");
        return exd.onAssembly(new o16(this, fm6Var, i));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> flatMapMaybe(fm6<? super T, ? extends ow9<? extends R>> fm6Var, boolean z, int i) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "maxConcurrency");
        return exd.onAssembly(new g16(this, fm6Var, z, i));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> flatMapSingle(fm6<? super T, ? extends o2f<? extends R>> fm6Var, boolean z, int i) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "maxConcurrency");
        return exd.onAssembly(new k16(this, fm6Var, z, i));
    }

    @yv1
    @fn0(zm0.NONE)
    @p6e("none")
    public final p84 forEachWhile(sqc<? super T> sqcVar, su2<? super Throwable> su2Var) {
        return forEachWhile(sqcVar, su2Var, ho6.c);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <K> ww5<fz6<K, T>> groupBy(fm6<? super T, ? extends K> fm6Var, boolean z) {
        return (ww5<fz6<K, T>>) groupBy(fm6Var, ho6.identity(), z, bufferSize());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("custom")
    public final ww5<T> observeOn(d6e d6eVar, boolean z) {
        return observeOn(d6eVar, z, bufferSize());
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final ww5<T> onBackpressureBuffer(boolean z) {
        return onBackpressureBuffer(bufferSize(), z, true);
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> onBackpressureDrop(su2<? super T> su2Var) {
        d3b.requireNonNull(su2Var, "onDrop is null");
        return exd.onAssembly(new j46(this, su2Var));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final mxb<T> parallel(int i) {
        d3b.verifyPositive(i, "parallelism");
        return mxb.from(this, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <R> ww5<R> publish(fm6<? super ww5<T>, ? extends p1d<R>> fm6Var) {
        return publish(fm6Var, bufferSize());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> repeat(long j) {
        if (j >= 0) {
            return j == 0 ? empty() : exd.onAssembly(new w56(this, j));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> replay(fm6<? super ww5<T>, ? extends p1d<R>> fm6Var) {
        d3b.requireNonNull(fm6Var, "selector is null");
        return c66.multicastSelector(u26.replayCallable(this), fm6Var);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> retry(iz0<? super Integer, ? super Throwable> iz0Var) {
        d3b.requireNonNull(iz0Var, "predicate is null");
        return exd.onAssembly(new e66(this, iz0Var));
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public final ww5<T> sample(long j, TimeUnit timeUnit, boolean z) {
        return sample(j, timeUnit, v6e.computation(), z);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> sorted(Comparator<? super T> comparator) {
        d3b.requireNonNull(comparator, "sortFunction");
        return toList().toFlowable().map(ho6.listSorter(comparator)).flatMapIterable(ho6.identity());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> startWith(p1d<? extends T> p1dVar) {
        d3b.requireNonNull(p1dVar, "other is null");
        return concatArray(p1dVar, this);
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final p84 subscribe(su2<? super T> su2Var) {
        return subscribe(su2Var, ho6.f, ho6.c, u26.i.INSTANCE);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <R> ww5<R> switchMap(fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i) {
        return a(fm6Var, i, false);
    }

    @yv1
    @fn0(zm0.SPECIAL)
    @p6e("none")
    public final <R> ww5<R> switchMapDelayError(fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i) {
        return a(fm6Var, i, true);
    }

    @fn0(zm0.ERROR)
    @p6e("custom")
    @yv1
    @hya
    public final ww5<T> throttleFirst(long j, TimeUnit timeUnit, d6e d6eVar) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new z86(this, j, timeUnit, d6eVar));
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("custom")
    public final ww5<T> throttleLast(long j, TimeUnit timeUnit, d6e d6eVar) {
        return sample(j, timeUnit, d6eVar);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public final ww5<T> throttleLatest(long j, TimeUnit timeUnit, boolean z) {
        return throttleLatest(j, timeUnit, v6e.computation(), z);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("custom")
    public final ww5<T> throttleWithTimeout(long j, TimeUnit timeUnit, d6e d6eVar) {
        return debounce(j, timeUnit, d6eVar);
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<acg<T>> timeInterval(d6e d6eVar) {
        return timeInterval(TimeUnit.MILLISECONDS, d6eVar);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <V> ww5<T> timeout(fm6<? super T, ? extends p1d<V>> fm6Var, ww5<? extends T> ww5Var) {
        d3b.requireNonNull(ww5Var, "other is null");
        return timeout0(null, fm6Var, ww5Var);
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<acg<T>> timestamp(d6e d6eVar) {
        return timestamp(TimeUnit.MILLISECONDS, d6eVar);
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final pxe<List<T>> toList(int i) {
        d3b.verifyPositive(i, "capacityHint");
        return exd.onAssembly(new n96(this, ho6.createArrayList(i)));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final pxe<List<T>> toSortedList(Comparator<? super T> comparator) {
        d3b.requireNonNull(comparator, "comparator is null");
        return (pxe<List<T>>) toList().map(ho6.listSorter(comparator));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<ww5<T>> window(long j, long j2) {
        return window(j, j2, bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T, R> ww5<R> combineLatest(p1d<? extends T>[] p1dVarArr, fm6<? super Object[], ? extends R> fm6Var, int i) {
        d3b.requireNonNull(p1dVarArr, "sources is null");
        if (p1dVarArr.length == 0) {
            return empty();
        }
        d3b.requireNonNull(fm6Var, "combiner is null");
        d3b.verifyPositive(i, "bufferSize");
        return exd.onAssembly(new cy5((p1d[]) p1dVarArr, (fm6) fm6Var, i, false));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T, R> ww5<R> combineLatestDelayError(fm6<? super Object[], ? extends R> fm6Var, int i, p1d<? extends T>... p1dVarArr) {
        return combineLatestDelayError(p1dVarArr, fm6Var, i);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> concat(p1d<? extends p1d<? extends T>> p1dVar) {
        return concat(p1dVar, bufferSize());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> concatDelayError(p1d<? extends p1d<? extends T>> p1dVar) {
        return concatDelayError(p1dVar, bufferSize(), true);
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> error(Throwable th) {
        d3b.requireNonNull(th, "throwable is null");
        return error((Callable<? extends Throwable>) ho6.justCallable(th));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit) {
        d3b.requireNonNull(future, "future is null");
        d3b.requireNonNull(timeUnit, "unit is null");
        return exd.onAssembly(new y16(future, j, timeUnit));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> just(T t, T t2) {
        d3b.requireNonNull(t, "item1 is null");
        d3b.requireNonNull(t2, "item2 is null");
        return fromArray(t, t2);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> merge(Iterable<? extends p1d<? extends T>> iterable, int i) {
        return fromIterable(iterable).flatMap(ho6.identity(), i);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> mergeDelayError(Iterable<? extends p1d<? extends T>> iterable, int i) {
        return fromIterable(iterable).flatMap(ho6.identity(), true, i);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> pxe<Boolean> sequenceEqual(p1d<? extends T> p1dVar, p1d<? extends T> p1dVar2, iz0<? super T, ? super T> iz0Var, int i) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(iz0Var, "isEqual is null");
        d3b.verifyPositive(i, "bufferSize");
        return exd.onAssembly(new w66(p1dVar, p1dVar2, iz0Var, i));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    public final void blockingSubscribe(su2<? super T> su2Var, int i) {
        kx5.subscribe(this, su2Var, ho6.f, ho6.c, i);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <U extends Collection<? super T>> ww5<U> buffer(int i, int i2, Callable<U> callable) {
        d3b.verifyPositive(i, "count");
        d3b.verifyPositive(i2, RadialViewGroup.D1);
        d3b.requireNonNull(callable, "bufferSupplier is null");
        return exd.onAssembly(new lx5(this, i, i2, callable));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ie2 concatMapCompletableDelayError(fm6<? super T, ? extends ai2> fm6Var, boolean z, int i) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "prefetch");
        return exd.onAssembly(new iy5(this, fm6Var, z ? zw4.END : zw4.BOUNDARY, i));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> concatMapMaybeDelayError(fm6<? super T, ? extends ow9<? extends R>> fm6Var, boolean z, int i) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "prefetch");
        return exd.onAssembly(new oy5(this, fm6Var, z ? zw4.END : zw4.BOUNDARY, i));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> concatMapSingleDelayError(fm6<? super T, ? extends o2f<? extends R>> fm6Var, boolean z, int i) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "prefetch");
        return exd.onAssembly(new ty5(this, fm6Var, z ? zw4.END : zw4.BOUNDARY, i));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> concatWith(@hya o2f<? extends T> o2fVar) {
        d3b.requireNonNull(o2fVar, "other is null");
        return exd.onAssembly(new az5(this, o2fVar));
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public final ww5<T> debounce(long j, TimeUnit timeUnit) {
        return debounce(j, timeUnit, v6e.computation());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("io.reactivex:computation")
    public final ww5<T> delay(long j, TimeUnit timeUnit) {
        return delay(j, timeUnit, v6e.computation(), false);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("io.reactivex:computation")
    public final ww5<T> delaySubscription(long j, TimeUnit timeUnit) {
        return delaySubscription(j, timeUnit, v6e.computation());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <K> ww5<T> distinct(fm6<? super T, K> fm6Var, Callable<? extends Collection<? super K>> callable) {
        d3b.requireNonNull(fm6Var, "keySelector is null");
        d3b.requireNonNull(callable, "collectionSupplier is null");
        return exd.onAssembly(new yz5(this, fm6Var, callable));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final pxe<T> elementAt(long j, T t) {
        if (j >= 0) {
            d3b.requireNonNull(t, "defaultItem is null");
            return exd.onAssembly(new p06(this, j, t));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <R> ww5<R> flatMap(fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i) {
        return flatMap((fm6) fm6Var, false, i, bufferSize());
    }

    @fn0(zm0.NONE)
    @p6e("none")
    @yv1
    @hya
    public final p84 forEachWhile(sqc<? super T> sqcVar, su2<? super Throwable> su2Var, j8 j8Var) {
        d3b.requireNonNull(sqcVar, "onNext is null");
        d3b.requireNonNull(su2Var, "onError is null");
        d3b.requireNonNull(j8Var, "onComplete is null");
        be6 be6Var = new be6(sqcVar, su2Var, j8Var);
        subscribe((v76) be6Var);
        return be6Var;
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <K, V> ww5<fz6<K, V>> groupBy(fm6<? super T, ? extends K> fm6Var, fm6<? super T, ? extends V> fm6Var2) {
        return groupBy(fm6Var, fm6Var2, false, bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> mergeWith(@hya o2f<? extends T> o2fVar) {
        d3b.requireNonNull(o2fVar, "other is null");
        return exd.onAssembly(new z36(this, o2fVar));
    }

    @fn0(zm0.FULL)
    @p6e("custom")
    @yv1
    @hya
    public final ww5<T> observeOn(d6e d6eVar, boolean z, int i) {
        d3b.requireNonNull(d6eVar, "scheduler is null");
        d3b.verifyPositive(i, "bufferSize");
        return exd.onAssembly(new d46(this, d6eVar, z, i));
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("none")
    public final ww5<T> onBackpressureBuffer(int i) {
        return onBackpressureBuffer(i, false, false);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> onErrorResumeNext(p1d<? extends T> p1dVar) {
        d3b.requireNonNull(p1dVar, "next is null");
        return onErrorResumeNext(ho6.justFunction(p1dVar));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> publish(fm6<? super ww5<T>, ? extends p1d<? extends R>> fm6Var, int i) {
        d3b.requireNonNull(fm6Var, "selector is null");
        d3b.verifyPositive(i, "prefetch");
        return exd.onAssembly(new g56(this, fm6Var, i, false));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <R> pxe<R> reduce(R r, fz0<R, ? super T, R> fz0Var) {
        d3b.requireNonNull(r, "seed is null");
        d3b.requireNonNull(fz0Var, "reducer is null");
        return exd.onAssembly(new q56(this, r, fz0Var));
    }

    @fn0(zm0.ERROR)
    @p6e("custom")
    @yv1
    @hya
    public final ww5<T> sample(long j, TimeUnit timeUnit, d6e d6eVar) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new m66(this, j, timeUnit, d6eVar, false));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> scan(R r, fz0<R, ? super T, R> fz0Var) {
        d3b.requireNonNull(r, "initialValue is null");
        return scanWith(ho6.justCallable(r), fz0Var);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> skip(long j, TimeUnit timeUnit) {
        return skipUntil(timer(j, timeUnit));
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final p84 subscribe(su2<? super T> su2Var, su2<? super Throwable> su2Var2) {
        return subscribe(su2Var, su2Var2, ho6.c, u26.i.INSTANCE);
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("custom")
    @yv1
    @hya
    public final ww5<T> subscribeOn(@hya d6e d6eVar, boolean z) {
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new s76(this, d6eVar, z));
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("io.reactivex:computation")
    public final ww5<T> take(long j, TimeUnit timeUnit) {
        return takeUntil(timer(j, timeUnit));
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final <U> ww5<T> takeUntil(p1d<U> p1dVar) {
        d3b.requireNonNull(p1dVar, "other is null");
        return exd.onAssembly(new t86(this, p1dVar));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final l0g<T> test(long j) {
        l0g<T> l0gVar = new l0g<>(j);
        subscribe((v76) l0gVar);
        return l0gVar;
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("custom")
    public final ww5<T> throttleLatest(long j, TimeUnit timeUnit, d6e d6eVar) {
        return throttleLatest(j, timeUnit, d6eVar, false);
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<acg<T>> timeInterval(TimeUnit timeUnit) {
        return timeInterval(timeUnit, v6e.computation());
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<acg<T>> timestamp(TimeUnit timeUnit) {
        return timestamp(timeUnit, v6e.computation());
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <K, V> pxe<Map<K, V>> toMap(fm6<? super T, ? extends K> fm6Var, fm6<? super T, ? extends V> fm6Var2) {
        d3b.requireNonNull(fm6Var, "keySelector is null");
        d3b.requireNonNull(fm6Var2, "valueSelector is null");
        return (pxe<Map<K, V>>) collect(h57.asCallable(), ho6.toMapKeyValueSelector(fm6Var, fm6Var2));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<ww5<T>> window(long j, long j2, int i) {
        d3b.verifyPositive(j2, RadialViewGroup.D1);
        d3b.verifyPositive(j, "count");
        d3b.verifyPositive(i, "bufferSize");
        return exd.onAssembly(new v96(this, j, j2, i));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T, R> ww5<R> combineLatestDelayError(p1d<? extends T>[] p1dVarArr, fm6<? super Object[], ? extends R> fm6Var, int i) {
        d3b.requireNonNull(p1dVarArr, "sources is null");
        d3b.requireNonNull(fm6Var, "combiner is null");
        d3b.verifyPositive(i, "bufferSize");
        if (p1dVarArr.length == 0) {
            return empty();
        }
        return exd.onAssembly(new cy5((p1d[]) p1dVarArr, (fm6) fm6Var, i, true));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> concat(p1d<? extends p1d<? extends T>> p1dVar, int i) {
        return fromPublisher(p1dVar).concatMap(ho6.identity(), i);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> concatDelayError(p1d<? extends p1d<? extends T>> p1dVar, int i, boolean z) {
        return fromPublisher(p1dVar).concatMapDelayError(ho6.identity(), i, z);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> merge(p1d<? extends p1d<? extends T>> p1dVar) {
        return merge(p1dVar, bufferSize());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> mergeDelayError(p1d<? extends p1d<? extends T>> p1dVar) {
        return mergeDelayError(p1dVar, bufferSize());
    }

    private <U, V> ww5<T> timeout0(p1d<U> p1dVar, fm6<? super T, ? extends p1d<V>> fm6Var, p1d<? extends T> p1dVar2) {
        d3b.requireNonNull(fm6Var, "itemTimeoutIndicator is null");
        return exd.onAssembly(new f96(this, p1dVar, fm6Var, p1dVar2));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T, R> ww5<R> zip(p1d<? extends p1d<? extends T>> p1dVar, fm6<? super Object[], ? extends R> fm6Var) {
        d3b.requireNonNull(fm6Var, "zipper is null");
        return fromPublisher(p1dVar).toList().flatMapPublisher(u26.zipIterable(fm6Var));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final void blockingSubscribe(su2<? super T> su2Var, su2<? super Throwable> su2Var2) {
        kx5.subscribe(this, su2Var, su2Var2, ho6.c);
    }

    @fn0(zm0.ERROR)
    @p6e("custom")
    @yv1
    @hya
    public final ww5<T> debounce(long j, TimeUnit timeUnit, d6e d6eVar) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new mz5(this, j, timeUnit, d6eVar));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("io.reactivex:computation")
    public final ww5<T> delay(long j, TimeUnit timeUnit, boolean z) {
        return delay(j, timeUnit, v6e.computation(), z);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("custom")
    public final ww5<T> delaySubscription(long j, TimeUnit timeUnit, d6e d6eVar) {
        return delaySubscription(timer(j, timeUnit, d6eVar));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> distinctUntilChanged(iz0<? super T, ? super T> iz0Var) {
        d3b.requireNonNull(iz0Var, "comparer is null");
        return exd.onAssembly(new a06(this, ho6.identity(), iz0Var));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <R> ww5<R> flatMap(fm6<? super T, ? extends p1d<? extends R>> fm6Var, boolean z, int i) {
        return flatMap(fm6Var, z, i, bufferSize());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <K, V> ww5<fz6<K, V>> groupBy(fm6<? super T, ? extends K> fm6Var, fm6<? super T, ? extends V> fm6Var2, boolean z) {
        return groupBy(fm6Var, fm6Var2, z, bufferSize());
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("none")
    public final ww5<T> onBackpressureBuffer(int i, boolean z) {
        return onBackpressureBuffer(i, z, false);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final mxb<T> parallel(int i, int i2) {
        d3b.verifyPositive(i, "parallelism");
        d3b.verifyPositive(i2, "prefetch");
        return mxb.from(this, i, i2);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> replay(fm6<? super ww5<T>, ? extends p1d<R>> fm6Var, int i) {
        d3b.requireNonNull(fm6Var, "selector is null");
        d3b.verifyPositive(i, "bufferSize");
        return c66.multicastSelector(u26.replayCallable(this, i), fm6Var);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> retry(long j) {
        return retry(j, ho6.alwaysTrue());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("custom")
    public final ww5<T> skip(long j, TimeUnit timeUnit, d6e d6eVar) {
        return skipUntil(timer(j, timeUnit, d6eVar));
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final ww5<T> skipLast(long j, TimeUnit timeUnit) {
        return skipLast(j, timeUnit, v6e.computation(), false, bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> startWith(T t) {
        d3b.requireNonNull(t, "value is null");
        return concatArray(just(t), this);
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final p84 subscribe(su2<? super T> su2Var, su2<? super Throwable> su2Var2, j8 j8Var) {
        return subscribe(su2Var, su2Var2, j8Var, u26.i.INSTANCE);
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("custom")
    public final ww5<T> take(long j, TimeUnit timeUnit, d6e d6eVar) {
        return takeUntil(timer(j, timeUnit, d6eVar));
    }

    @fn0(zm0.ERROR)
    @p6e("custom")
    @yv1
    @hya
    public final ww5<T> throttleLatest(long j, TimeUnit timeUnit, d6e d6eVar, boolean z) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new b96(this, j, timeUnit, d6eVar, z));
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<acg<T>> timeInterval(TimeUnit timeUnit, d6e d6eVar) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new d96(this, timeUnit, d6eVar));
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("io.reactivex:computation")
    public final ww5<T> timeout(long j, TimeUnit timeUnit) {
        return timeout0(j, timeUnit, null, v6e.computation());
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final ww5<acg<T>> timestamp(TimeUnit timeUnit, d6e d6eVar) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return (ww5<acg<T>>) map(ho6.timestampWith(timeUnit, d6eVar));
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final <U extends Collection<? super T>> pxe<U> toList(Callable<U> callable) {
        d3b.requireNonNull(callable, "collectionSupplier is null");
        return exd.onAssembly(new n96(this, callable));
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final pxe<List<T>> toSortedList(Comparator<? super T> comparator, int i) {
        d3b.requireNonNull(comparator, "comparator is null");
        return (pxe<List<T>>) toList(i).map(ho6.listSorter(comparator));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final <T1, T2, R> ww5<R> withLatestFrom(p1d<T1> p1dVar, p1d<T2> p1dVar2, ym6<? super T, ? super T1, ? super T2, R> ym6Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        return withLatestFrom((p1d<?>[]) new p1d[]{p1dVar, p1dVar2}, ho6.toFunction(ym6Var));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <U, R> ww5<R> zipWith(p1d<? extends U> p1dVar, fz0<? super T, ? super U, ? extends R> fz0Var) {
        d3b.requireNonNull(p1dVar, "other is null");
        return zip(this, p1dVar, fz0Var);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concat(p1d<? extends T> p1dVar, p1d<? extends T> p1dVar2) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        return concatArray(p1dVar, p1dVar2);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public static ww5<Long> interval(long j, TimeUnit timeUnit) {
        return interval(j, j, timeUnit, v6e.computation());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> merge(p1d<? extends p1d<? extends T>> p1dVar, int i) {
        return fromPublisher(p1dVar).flatMap(ho6.identity(), i);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> mergeDelayError(p1d<? extends p1d<? extends T>> p1dVar, int i) {
        return fromPublisher(p1dVar).flatMap(ho6.identity(), true, i);
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final T blockingFirst(T t) {
        n51 n51Var = new n51();
        subscribe((v76) n51Var);
        T tBlockingGet = n51Var.blockingGet();
        return tBlockingGet != null ? tBlockingGet : t;
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final T blockingLast(T t) {
        d61 d61Var = new d61();
        subscribe((v76) d61Var);
        T tBlockingGet = d61Var.blockingGet();
        return tBlockingGet != null ? tBlockingGet : t;
    }

    @fn0(zm0.FULL)
    @p6e("none")
    public final void blockingSubscribe(su2<? super T> su2Var, su2<? super Throwable> su2Var2, int i) {
        kx5.subscribe(this, su2Var, su2Var2, ho6.c, i);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> concatWith(@hya ow9<? extends T> ow9Var) {
        d3b.requireNonNull(ow9Var, "other is null");
        return exd.onAssembly(new yy5(this, ow9Var));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("custom")
    public final ww5<T> delay(long j, TimeUnit timeUnit, d6e d6eVar) {
        return delay(j, timeUnit, d6eVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> flatMap(fm6<? super T, ? extends p1d<? extends R>> fm6Var, boolean z, int i, int i2) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "maxConcurrency");
        d3b.verifyPositive(i2, "bufferSize");
        if (this instanceof t3e) {
            Object objCall = ((t3e) this).call();
            if (objCall == null) {
                return empty();
            }
            return o66.scalarXMap(objCall, fm6Var);
        }
        return exd.onAssembly(new a16(this, fm6Var, z, i, i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <U, V> ww5<V> flatMapIterable(fm6<? super T, ? extends Iterable<? extends U>> fm6Var, fz0<? super T, ? super U, ? extends V> fz0Var) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.requireNonNull(fz0Var, "resultSelector is null");
        return (ww5<V>) flatMap(u26.flatMapIntoIterable(fm6Var), fz0Var, false, bufferSize(), bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <K, V> ww5<fz6<K, V>> groupBy(fm6<? super T, ? extends K> fm6Var, fm6<? super T, ? extends V> fm6Var2, boolean z, int i) {
        d3b.requireNonNull(fm6Var, "keySelector is null");
        d3b.requireNonNull(fm6Var2, "valueSelector is null");
        d3b.verifyPositive(i, "bufferSize");
        return exd.onAssembly(new k26(this, fm6Var, fm6Var2, i, z, null));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> mergeWith(@hya ow9<? extends T> ow9Var) {
        d3b.requireNonNull(ow9Var, "other is null");
        return exd.onAssembly(new x36(this, ow9Var));
    }

    @yv1
    @fn0(zm0.SPECIAL)
    @p6e("none")
    public final ww5<T> onBackpressureBuffer(int i, boolean z, boolean z2) {
        d3b.verifyPositive(i, "capacity");
        return exd.onAssembly(new f46(this, i, z2, z, ho6.c));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> retry(long j, sqc<? super Throwable> sqcVar) {
        if (j >= 0) {
            d3b.requireNonNull(sqcVar, "predicate is null");
            return exd.onAssembly(new g66(this, j, sqcVar));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j);
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final ww5<T> skipLast(long j, TimeUnit timeUnit, boolean z) {
        return skipLast(j, timeUnit, v6e.computation(), z, bufferSize());
    }

    @fn0(zm0.SPECIAL)
    @p6e("none")
    @yv1
    @hya
    public final p84 subscribe(su2<? super T> su2Var, su2<? super Throwable> su2Var2, j8 j8Var, su2<? super vof> su2Var3) {
        d3b.requireNonNull(su2Var, "onNext is null");
        d3b.requireNonNull(su2Var2, "onError is null");
        d3b.requireNonNull(j8Var, "onComplete is null");
        d3b.requireNonNull(su2Var3, "onSubscribe is null");
        gh8 gh8Var = new gh8(su2Var, su2Var2, j8Var, su2Var3);
        subscribe((v76) gh8Var);
        return gh8Var;
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> takeLast(long j, long j2, TimeUnit timeUnit) {
        return takeLast(j, j2, timeUnit, v6e.computation(), false, bufferSize());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final l0g<T> test(long j, boolean z) {
        l0g<T> l0gVar = new l0g<>(j);
        if (z) {
            l0gVar.cancel();
        }
        subscribe((v76) l0gVar);
        return l0gVar;
    }

    @fn0(zm0.FULL)
    @p6e("io.reactivex:computation")
    @yv1
    @hya
    public final ww5<T> timeout(long j, TimeUnit timeUnit, p1d<? extends T> p1dVar) {
        d3b.requireNonNull(p1dVar, "other is null");
        return timeout0(j, timeUnit, p1dVar, v6e.computation());
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final <K, V> pxe<Map<K, Collection<V>>> toMultimap(fm6<? super T, ? extends K> fm6Var, fm6<? super T, ? extends V> fm6Var2) {
        return toMultimap(fm6Var, fm6Var2, h57.asCallable(), r60.asFunction());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> ww5<T> concatEager(Iterable<? extends p1d<? extends T>> iterable) {
        return concatEager(iterable, bufferSize(), bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("custom")
    @yv1
    @hya
    public static <T> ww5<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit, d6e d6eVar) {
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return fromFuture(future, j, timeUnit).subscribeOn(d6eVar);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T, S> ww5<T> generate(Callable<S> callable, bz0<S, kq4<T>> bz0Var) {
        d3b.requireNonNull(bz0Var, "generator is null");
        return generate(callable, u26.simpleBiGenerator(bz0Var), ho6.emptyConsumer());
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("custom")
    public static ww5<Long> interval(long j, TimeUnit timeUnit, d6e d6eVar) {
        return interval(j, j, timeUnit, d6eVar);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> just(T t, T t2, T t3) {
        d3b.requireNonNull(t, "item1 is null");
        d3b.requireNonNull(t2, "item2 is null");
        d3b.requireNonNull(t3, "item3 is null");
        return fromArray(t, t2, t3);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> merge(p1d<? extends T> p1dVar, p1d<? extends T> p1dVar2) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        return fromArray(p1dVar, p1dVar2).flatMap(ho6.identity(), false, 2);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> mergeDelayError(p1d<? extends T> p1dVar, p1d<? extends T> p1dVar2) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        return fromArray(p1dVar, p1dVar2).flatMap(ho6.identity(), true, 2);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T1, T2, R> ww5<R> zip(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, fz0<? super T1, ? super T2, ? extends R> fz0Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        return zipArray(ho6.toFunction(fz0Var), false, bufferSize(), p1dVar, p1dVar2);
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final void blockingSubscribe(su2<? super T> su2Var, su2<? super Throwable> su2Var2, j8 j8Var) {
        kx5.subscribe(this, su2Var, su2Var2, j8Var);
    }

    @fn0(zm0.FULL)
    @p6e("custom")
    @yv1
    @hya
    public final ww5<T> delay(long j, TimeUnit timeUnit, d6e d6eVar, boolean z) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new qz5(this, Math.max(0L, j), timeUnit, d6eVar, z));
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> doOnEach(su2<? super pza<T>> su2Var) {
        d3b.requireNonNull(su2Var, "onNotification is null");
        return doOnEach(ho6.notificationOnNext(su2Var), ho6.notificationOnError(su2Var), ho6.notificationOnComplete(su2Var), ho6.c);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final pr2<T> publish(int i) {
        d3b.verifyPositive(i, "bufferSize");
        return c56.create(this, i);
    }

    @fn0(zm0.ERROR)
    @p6e("custom")
    @yv1
    @hya
    public final ww5<T> sample(long j, TimeUnit timeUnit, d6e d6eVar, boolean z) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new m66(this, j, timeUnit, d6eVar, z));
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("custom")
    public final ww5<T> skipLast(long j, TimeUnit timeUnit, d6e d6eVar) {
        return skipLast(j, timeUnit, d6eVar, false, bufferSize());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("custom")
    public final ww5<T> takeLast(long j, long j2, TimeUnit timeUnit, d6e d6eVar) {
        return takeLast(j, j2, timeUnit, d6eVar, false, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <K, V> pxe<Map<K, V>> toMap(fm6<? super T, ? extends K> fm6Var, fm6<? super T, ? extends V> fm6Var2, Callable<? extends Map<K, V>> callable) {
        d3b.requireNonNull(fm6Var, "keySelector is null");
        d3b.requireNonNull(fm6Var2, "valueSelector is null");
        return (pxe<Map<K, V>>) collect(callable, ho6.toMapKeyValueSelector(fm6Var, fm6Var2));
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final pxe<List<T>> toSortedList(int i) {
        return toSortedList(ho6.naturalComparator(), i);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <U, R> ww5<R> zipWith(p1d<? extends U> p1dVar, fz0<? super T, ? super U, ? extends R> fz0Var, boolean z) {
        return zip(this, p1dVar, fz0Var, z);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concatEager(Iterable<? extends p1d<? extends T>> iterable, int i, int i2) {
        d3b.requireNonNull(iterable, "sources is null");
        d3b.verifyPositive(i, "maxConcurrency");
        d3b.verifyPositive(i2, "prefetch");
        return exd.onAssembly(new ky5(new z16(iterable), ho6.identity(), i, i2, zw4.IMMEDIATE));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    public final void blockingSubscribe(su2<? super T> su2Var, su2<? super Throwable> su2Var2, j8 j8Var, int i) {
        kx5.subscribe(this, su2Var, su2Var2, j8Var, i);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <U extends Collection<? super T>> ww5<U> buffer(int i, Callable<U> callable) {
        return buffer(i, i, callable);
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<T> concatWith(@hya ai2 ai2Var) {
        d3b.requireNonNull(ai2Var, "other is null");
        return exd.onAssembly(new wy5(this, ai2Var));
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> mergeWith(@hya ai2 ai2Var) {
        d3b.requireNonNull(ai2Var, "other is null");
        return exd.onAssembly(new v36(this, ai2Var));
    }

    @fn0(zm0.SPECIAL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> onBackpressureBuffer(int i, boolean z, boolean z2, j8 j8Var) {
        d3b.requireNonNull(j8Var, "onOverflow is null");
        d3b.verifyPositive(i, "capacity");
        return exd.onAssembly(new f46(this, i, z2, z, j8Var));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("io.reactivex:computation")
    public final <R> ww5<R> replay(fm6<? super ww5<T>, ? extends p1d<R>> fm6Var, int i, long j, TimeUnit timeUnit) {
        return replay(fm6Var, i, j, timeUnit, v6e.computation());
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("custom")
    public final ww5<T> skipLast(long j, TimeUnit timeUnit, d6e d6eVar, boolean z) {
        return skipLast(j, timeUnit, d6eVar, z, bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("custom")
    @yv1
    @hya
    public final ww5<T> takeLast(long j, long j2, TimeUnit timeUnit, d6e d6eVar, boolean z, int i) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        d3b.verifyPositive(i, "bufferSize");
        if (j >= 0) {
            return exd.onAssembly(new p86(this, j, j2, timeUnit, d6eVar, i, z));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + j);
    }

    @fn0(zm0.FULL)
    @p6e("custom")
    @yv1
    @hya
    public final ww5<T> timeout(long j, TimeUnit timeUnit, d6e d6eVar, p1d<? extends T> p1dVar) {
        d3b.requireNonNull(p1dVar, "other is null");
        return timeout0(j, timeUnit, p1dVar, d6eVar);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public final ww5<ww5<T>> window(long j, long j2, TimeUnit timeUnit) {
        return window(j, j2, timeUnit, v6e.computation(), bufferSize());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <U, R> ww5<R> zipWith(p1d<? extends U> p1dVar, fz0<? super T, ? super U, ? extends R> fz0Var, boolean z, int i) {
        return zip(this, p1dVar, fz0Var, z, i);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concat(p1d<? extends T> p1dVar, p1d<? extends T> p1dVar2, p1d<? extends T> p1dVar3) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        return concatArray(p1dVar, p1dVar2, p1dVar3);
    }

    @fn0(zm0.FULL)
    @p6e("custom")
    @yv1
    @hya
    public static <T> ww5<T> fromFuture(Future<? extends T> future, d6e d6eVar) {
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return fromFuture(future).subscribeOn(d6eVar);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T> pxe<Boolean> sequenceEqual(p1d<? extends T> p1dVar, p1d<? extends T> p1dVar2, int i) {
        return sequenceEqual(p1dVar, p1dVar2, d3b.equalsPredicate(), i);
    }

    @fn0(zm0.SPECIAL)
    @p6e("none")
    public final void blockingSubscribe(oof<? super T> oofVar) {
        kx5.subscribe(this, oofVar);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public final ww5<List<T>> buffer(long j, long j2, TimeUnit timeUnit) {
        return (ww5<List<T>>) buffer(j, j2, timeUnit, v6e.computation(), r60.asCallable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <U, V> ww5<V> flatMapIterable(fm6<? super T, ? extends Iterable<? extends U>> fm6Var, fz0<? super T, ? super U, ? extends V> fz0Var, int i) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.requireNonNull(fz0Var, "resultSelector is null");
        return (ww5<V>) flatMap(u26.flatMapIntoIterable(fm6Var), fz0Var, false, bufferSize(), i);
    }

    @fn0(zm0.FULL)
    @p6e("custom")
    @yv1
    @hya
    public final <R> ww5<R> replay(fm6<? super ww5<T>, ? extends p1d<R>> fm6Var, int i, long j, TimeUnit timeUnit, d6e d6eVar) {
        d3b.requireNonNull(fm6Var, "selector is null");
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.verifyPositive(i, "bufferSize");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return c66.multicastSelector(u26.replayCallable(this, i, j, timeUnit, d6eVar), fm6Var);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> retry(sqc<? super Throwable> sqcVar) {
        return retry(Long.MAX_VALUE, sqcVar);
    }

    @fn0(zm0.UNBOUNDED_IN)
    @p6e("custom")
    @yv1
    @hya
    public final ww5<T> skipLast(long j, TimeUnit timeUnit, d6e d6eVar, boolean z, int i) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        d3b.verifyPositive(i, "bufferSize");
        return exd.onAssembly(new l76(this, j, timeUnit, d6eVar, i << 1, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    @yv1
    @hya
    public final <K, V> pxe<Map<K, Collection<V>>> toMultimap(fm6<? super T, ? extends K> fm6Var, fm6<? super T, ? extends V> fm6Var2, Callable<? extends Map<K, Collection<V>>> callable, fm6<? super K, ? extends Collection<? super V>> fm6Var3) {
        d3b.requireNonNull(fm6Var, "keySelector is null");
        d3b.requireNonNull(fm6Var2, "valueSelector is null");
        d3b.requireNonNull(callable, "mapSupplier is null");
        d3b.requireNonNull(fm6Var3, "collectionFactory is null");
        return (pxe<Map<K, Collection<V>>>) collect(callable, ho6.toMultimapKeyValueSelector(fm6Var, fm6Var2, fm6Var3));
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("custom")
    public final ww5<ww5<T>> window(long j, long j2, TimeUnit timeUnit, d6e d6eVar) {
        return window(j, j2, timeUnit, d6eVar, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final <T1, T2, T3, R> ww5<R> withLatestFrom(p1d<T1> p1dVar, p1d<T2> p1dVar2, p1d<T3> p1dVar3, cn6<? super T, ? super T1, ? super T2, ? super T3, R> cn6Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        return withLatestFrom((p1d<?>[]) new p1d[]{p1dVar, p1dVar2, p1dVar3}, ho6.toFunction(cn6Var));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T, R> ww5<R> combineLatest(Iterable<? extends p1d<? extends T>> iterable, fm6<? super Object[], ? extends R> fm6Var) {
        return combineLatest(iterable, fm6Var, bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> merge(p1d<? extends T> p1dVar, p1d<? extends T> p1dVar2, p1d<? extends T> p1dVar3) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        return fromArray(p1dVar, p1dVar2, p1dVar3).flatMap(ho6.identity(), false, 3);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> mergeDelayError(p1d<? extends T> p1dVar, p1d<? extends T> p1dVar2, p1d<? extends T> p1dVar3) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        return fromArray(p1dVar, p1dVar2, p1dVar3).flatMap(ho6.identity(), true, 3);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T1, T2, R> ww5<R> zip(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, fz0<? super T1, ? super T2, ? extends R> fz0Var, boolean z) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        return zipArray(ho6.toFunction(fz0Var), z, bufferSize(), p1dVar, p1dVar2);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("custom")
    public final ww5<List<T>> buffer(long j, long j2, TimeUnit timeUnit, d6e d6eVar) {
        return (ww5<List<T>>) buffer(j, j2, timeUnit, d6eVar, r60.asCallable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <U, V> ww5<T> delay(p1d<U> p1dVar, fm6<? super T, ? extends p1d<V>> fm6Var) {
        return delaySubscription(p1dVar).delay(fm6Var);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <K, V> ww5<fz6<K, V>> groupBy(fm6<? super T, ? extends K> fm6Var, fm6<? super T, ? extends V> fm6Var2, boolean z, int i, fm6<? super su2<Object>, ? extends Map<K, Object>> fm6Var3) {
        d3b.requireNonNull(fm6Var, "keySelector is null");
        d3b.requireNonNull(fm6Var2, "valueSelector is null");
        d3b.verifyPositive(i, "bufferSize");
        d3b.requireNonNull(fm6Var3, "evictingMapFactory is null");
        return exd.onAssembly(new k26(this, fm6Var, fm6Var2, i, z, fm6Var3));
    }

    @fn0(zm0.ERROR)
    @p6e("none")
    @yv1
    @hya
    public final <U> ww5<T> sample(p1d<U> p1dVar) {
        d3b.requireNonNull(p1dVar, "sampler is null");
        return exd.onAssembly(new k66(this, p1dVar, false));
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("custom")
    public final ww5<T> timeout(long j, TimeUnit timeUnit, d6e d6eVar) {
        return timeout0(j, timeUnit, null, d6eVar);
    }

    @fn0(zm0.ERROR)
    @p6e("custom")
    @yv1
    @hya
    public final ww5<ww5<T>> window(long j, long j2, TimeUnit timeUnit, d6e d6eVar, int i) {
        d3b.verifyPositive(i, "bufferSize");
        d3b.verifyPositive(j, "timespan");
        d3b.verifyPositive(j2, "timeskip");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        d3b.requireNonNull(timeUnit, "unit is null");
        return exd.onAssembly(new da6(this, j, j2, timeUnit, d6eVar, Long.MAX_VALUE, i, false));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T, R> ww5<R> combineLatest(Iterable<? extends p1d<? extends T>> iterable, fm6<? super Object[], ? extends R> fm6Var, int i) {
        d3b.requireNonNull(iterable, "sources is null");
        d3b.requireNonNull(fm6Var, "combiner is null");
        d3b.verifyPositive(i, "bufferSize");
        return exd.onAssembly(new cy5((Iterable) iterable, (fm6) fm6Var, i, false));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T, R> ww5<R> combineLatestDelayError(Iterable<? extends p1d<? extends T>> iterable, fm6<? super Object[], ? extends R> fm6Var) {
        return combineLatestDelayError(iterable, fm6Var, bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T, S> ww5<T> generate(Callable<S> callable, bz0<S, kq4<T>> bz0Var, su2<? super S> su2Var) {
        d3b.requireNonNull(bz0Var, "generator is null");
        return generate(callable, u26.simpleBiGenerator(bz0Var), su2Var);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> just(T t, T t2, T t3, T t4) {
        d3b.requireNonNull(t, "item1 is null");
        d3b.requireNonNull(t2, "item2 is null");
        d3b.requireNonNull(t3, "item3 is null");
        d3b.requireNonNull(t4, "item4 is null");
        return fromArray(t, t2, t3, t4);
    }

    @fn0(zm0.ERROR)
    @p6e("custom")
    @yv1
    @hya
    public final <U extends Collection<? super T>> ww5<U> buffer(long j, long j2, TimeUnit timeUnit, d6e d6eVar, Callable<U> callable) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        d3b.requireNonNull(callable, "bufferSupplier is null");
        return exd.onAssembly(new sx5(this, j, j2, timeUnit, d6eVar, callable, Integer.MAX_VALUE, false));
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("none")
    public final ww5<T> onBackpressureBuffer(int i, j8 j8Var) {
        return onBackpressureBuffer(i, false, false, j8Var);
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final <U, V> ww5<T> timeout(p1d<U> p1dVar, fm6<? super T, ? extends p1d<V>> fm6Var) {
        d3b.requireNonNull(p1dVar, "firstTimeoutIndicator is null");
        return timeout0(p1dVar, fm6Var, null);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T, R> ww5<R> combineLatestDelayError(Iterable<? extends p1d<? extends T>> iterable, fm6<? super Object[], ? extends R> fm6Var, int i) {
        d3b.requireNonNull(iterable, "sources is null");
        d3b.requireNonNull(fm6Var, "combiner is null");
        d3b.verifyPositive(i, "bufferSize");
        return exd.onAssembly(new cy5((Iterable) iterable, (fm6) fm6Var, i, true));
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> doOnEach(oof<? super T> oofVar) {
        d3b.requireNonNull(oofVar, "subscriber is null");
        return doOnEach(u26.subscriberOnNext(oofVar), u26.subscriberOnError(oofVar), u26.subscriberOnComplete(oofVar), ho6.c);
    }

    @fn0(zm0.SPECIAL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> onBackpressureBuffer(long j, j8 j8Var, bn0 bn0Var) {
        d3b.requireNonNull(bn0Var, "overflowStrategy is null");
        d3b.verifyPositive(j, "capacity");
        return exd.onAssembly(new h46(this, j, j8Var, bn0Var));
    }

    @fn0(zm0.ERROR)
    @p6e("none")
    @yv1
    @hya
    public final <U> ww5<T> sample(p1d<U> p1dVar, boolean z) {
        d3b.requireNonNull(p1dVar, "sampler is null");
        return exd.onAssembly(new k66(this, p1dVar, z));
    }

    @Override // defpackage.p1d
    @fn0(zm0.SPECIAL)
    @p6e("none")
    public final void subscribe(oof<? super T> oofVar) {
        if (oofVar instanceof v76) {
            subscribe((v76) oofVar);
        } else {
            d3b.requireNonNull(oofVar, "s is null");
            subscribe((v76) new tjf(oofVar));
        }
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> concat(p1d<? extends T> p1dVar, p1d<? extends T> p1dVar2, p1d<? extends T> p1dVar3, p1d<? extends T> p1dVar4) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        d3b.requireNonNull(p1dVar4, "source4 is null");
        return concatArray(p1dVar, p1dVar2, p1dVar3, p1dVar4);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T, S> ww5<T> generate(Callable<S> callable, fz0<S, kq4<T>, S> fz0Var) {
        return generate(callable, fz0Var, ho6.emptyConsumer());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T1, T2, R> ww5<R> zip(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, fz0<? super T1, ? super T2, ? extends R> fz0Var, boolean z, int i) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        return zipArray(ho6.toFunction(fz0Var), z, i, p1dVar, p1dVar2);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("io.reactivex:computation")
    public final ww5<T> takeLast(long j, TimeUnit timeUnit) {
        return takeLast(j, timeUnit, v6e.computation(), false, bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <U, V> ww5<T> timeout(p1d<U> p1dVar, fm6<? super T, ? extends p1d<V>> fm6Var, p1d<? extends T> p1dVar2) {
        d3b.requireNonNull(p1dVar, "firstTimeoutSelector is null");
        d3b.requireNonNull(p1dVar2, "other is null");
        return timeout0(p1dVar, fm6Var, p1dVar2);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T, S> ww5<T> generate(Callable<S> callable, fz0<S, kq4<T>, S> fz0Var, su2<? super S> su2Var) {
        d3b.requireNonNull(callable, "initialState is null");
        d3b.requireNonNull(fz0Var, "generator is null");
        d3b.requireNonNull(su2Var, "disposeState is null");
        return exd.onAssembly(new i26(callable, fz0Var, su2Var));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> merge(p1d<? extends T> p1dVar, p1d<? extends T> p1dVar2, p1d<? extends T> p1dVar3, p1d<? extends T> p1dVar4) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        d3b.requireNonNull(p1dVar4, "source4 is null");
        return fromArray(p1dVar, p1dVar2, p1dVar3, p1dVar4).flatMap(ho6.identity(), false, 4);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> mergeDelayError(p1d<? extends T> p1dVar, p1d<? extends T> p1dVar2, p1d<? extends T> p1dVar3, p1d<? extends T> p1dVar4) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        d3b.requireNonNull(p1dVar4, "source4 is null");
        return fromArray(p1dVar, p1dVar2, p1dVar3, p1dVar4).flatMap(ho6.identity(), true, 4);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> flatMap(fm6<? super T, ? extends p1d<? extends R>> fm6Var, fm6<? super Throwable, ? extends p1d<? extends R>> fm6Var2, Callable<? extends p1d<? extends R>> callable) {
        d3b.requireNonNull(fm6Var, "onNextMapper is null");
        d3b.requireNonNull(fm6Var2, "onErrorMapper is null");
        d3b.requireNonNull(callable, "onCompleteSupplier is null");
        return merge(new o36(this, fm6Var, fm6Var2, callable));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("io.reactivex:computation")
    public final ww5<T> takeLast(long j, TimeUnit timeUnit, boolean z) {
        return takeLast(j, timeUnit, v6e.computation(), z, bufferSize());
    }

    @yv1
    @fn0(zm0.UNBOUNDED_IN)
    @p6e("none")
    public final <K, V> pxe<Map<K, Collection<V>>> toMultimap(fm6<? super T, ? extends K> fm6Var, fm6<? super T, ? extends V> fm6Var2, Callable<Map<K, Collection<V>>> callable) {
        return toMultimap(fm6Var, fm6Var2, callable, r60.asFunction());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final <T1, T2, T3, T4, R> ww5<R> withLatestFrom(p1d<T1> p1dVar, p1d<T2> p1dVar2, p1d<T3> p1dVar3, p1d<T4> p1dVar4, in6<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> in6Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        d3b.requireNonNull(p1dVar4, "source4 is null");
        return withLatestFrom((p1d<?>[]) new p1d[]{p1dVar, p1dVar2, p1dVar3, p1dVar4}, ho6.toFunction(in6Var));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public static <T1, T2, R> ww5<R> combineLatest(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, fz0<? super T1, ? super T2, ? extends R> fz0Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        return combineLatest(ho6.toFunction(fz0Var), p1dVar, p1dVar2);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public final ww5<List<T>> buffer(long j, TimeUnit timeUnit) {
        return buffer(j, timeUnit, v6e.computation(), Integer.MAX_VALUE);
    }

    @fn0(zm0.FULL)
    @p6e("custom")
    @yv1
    @hya
    public final <R> ww5<R> replay(fm6<? super ww5<T>, ? extends p1d<R>> fm6Var, int i, d6e d6eVar) {
        d3b.requireNonNull(fm6Var, "selector is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        d3b.verifyPositive(i, "bufferSize");
        return c66.multicastSelector(u26.replayCallable(this, i), u26.replayFunction(fm6Var, d6eVar));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("custom")
    public final ww5<T> takeLast(long j, TimeUnit timeUnit, d6e d6eVar) {
        return takeLast(j, timeUnit, d6eVar, false, bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> just(T t, T t2, T t3, T t4, T t5) {
        d3b.requireNonNull(t, "item1 is null");
        d3b.requireNonNull(t2, "item2 is null");
        d3b.requireNonNull(t3, "item3 is null");
        d3b.requireNonNull(t4, "item4 is null");
        d3b.requireNonNull(t5, "item5 is null");
        return fromArray(t, t2, t3, t4, t5);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T1, T2, T3, R> ww5<R> zip(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, p1d<? extends T3> p1dVar3, ym6<? super T1, ? super T2, ? super T3, ? extends R> ym6Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        return zipArray(ho6.toFunction(ym6Var), false, bufferSize(), p1dVar, p1dVar2, p1dVar3);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public final ww5<List<T>> buffer(long j, TimeUnit timeUnit, int i) {
        return buffer(j, timeUnit, v6e.computation(), i);
    }

    @fn0(zm0.SPECIAL)
    @p6e("none")
    public final void subscribe(v76<? super T> v76Var) {
        d3b.requireNonNull(v76Var, "s is null");
        try {
            oof<? super T> oofVarOnSubscribe = exd.onSubscribe(this, v76Var);
            d3b.requireNonNull(oofVarOnSubscribe, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            subscribeActual(oofVarOnSubscribe);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            exd.onError(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("custom")
    public final ww5<T> takeLast(long j, TimeUnit timeUnit, d6e d6eVar, boolean z) {
        return takeLast(j, timeUnit, d6eVar, z, bufferSize());
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public final ww5<ww5<T>> window(long j, TimeUnit timeUnit) {
        return window(j, timeUnit, v6e.computation(), Long.MAX_VALUE, false);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("custom")
    public final ww5<List<T>> buffer(long j, TimeUnit timeUnit, d6e d6eVar, int i) {
        return (ww5<List<T>>) buffer(j, timeUnit, d6eVar, i, r60.asCallable(), false);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("custom")
    public final ww5<T> takeLast(long j, TimeUnit timeUnit, d6e d6eVar, boolean z, int i) {
        return takeLast(Long.MAX_VALUE, j, timeUnit, d6eVar, z, i);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public final ww5<ww5<T>> window(long j, TimeUnit timeUnit, long j2) {
        return window(j, timeUnit, v6e.computation(), j2, false);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("custom")
    public final <U extends Collection<? super T>> ww5<U> buffer(long j, TimeUnit timeUnit, d6e d6eVar, int i, Callable<U> callable, boolean z) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        d3b.requireNonNull(callable, "bufferSupplier is null");
        d3b.verifyPositive(i, "count");
        return exd.onAssembly(new sx5(this, j, j, timeUnit, d6eVar, callable, i, z));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> flatMap(fm6<? super T, ? extends p1d<? extends R>> fm6Var, fm6<Throwable, ? extends p1d<? extends R>> fm6Var2, Callable<? extends p1d<? extends R>> callable, int i) {
        d3b.requireNonNull(fm6Var, "onNextMapper is null");
        d3b.requireNonNull(fm6Var2, "onErrorMapper is null");
        d3b.requireNonNull(callable, "onCompleteSupplier is null");
        return merge(new o36(this, fm6Var, fm6Var2, callable), i);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("io.reactivex:computation")
    public final ww5<ww5<T>> window(long j, TimeUnit timeUnit, long j2, boolean z) {
        return window(j, timeUnit, v6e.computation(), j2, z);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T1, T2, T3, R> ww5<R> combineLatest(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, p1d<? extends T3> p1dVar3, ym6<? super T1, ? super T2, ? super T3, ? extends R> ym6Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        return combineLatest(ho6.toFunction(ym6Var), p1dVar, p1dVar2, p1dVar3);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("custom")
    public final ww5<ww5<T>> window(long j, TimeUnit timeUnit, d6e d6eVar) {
        return window(j, timeUnit, d6eVar, Long.MAX_VALUE, false);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T1, T2, T3, T4, R> ww5<R> zip(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, p1d<? extends T3> p1dVar3, p1d<? extends T4> p1dVar4, cn6<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> cn6Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        d3b.requireNonNull(p1dVar4, "source4 is null");
        return zipArray(ho6.toFunction(cn6Var), false, bufferSize(), p1dVar, p1dVar2, p1dVar3, p1dVar4);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("custom")
    public final ww5<ww5<T>> window(long j, TimeUnit timeUnit, d6e d6eVar, long j2) {
        return window(j, timeUnit, d6eVar, j2, false);
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> withLatestFrom(p1d<?>[] p1dVarArr, fm6<? super Object[], R> fm6Var) {
        d3b.requireNonNull(p1dVarArr, "others is null");
        d3b.requireNonNull(fm6Var, "combiner is null");
        return exd.onAssembly(new ha6(this, p1dVarArr, fm6Var));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("io.reactivex:computation")
    public final <R> ww5<R> replay(fm6<? super ww5<T>, ? extends p1d<R>> fm6Var, long j, TimeUnit timeUnit) {
        return replay(fm6Var, j, timeUnit, v6e.computation());
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("custom")
    public final ww5<ww5<T>> window(long j, TimeUnit timeUnit, d6e d6eVar, long j2, boolean z) {
        return window(j, timeUnit, d6eVar, j2, z, bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> just(T t, T t2, T t3, T t4, T t5, T t6) {
        d3b.requireNonNull(t, "item1 is null");
        d3b.requireNonNull(t2, "item2 is null");
        d3b.requireNonNull(t3, "item3 is null");
        d3b.requireNonNull(t4, "item4 is null");
        d3b.requireNonNull(t5, "item5 is null");
        d3b.requireNonNull(t6, "item6 is null");
        return fromArray(t, t2, t3, t4, t5, t6);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <U, R> ww5<R> flatMap(fm6<? super T, ? extends p1d<? extends U>> fm6Var, fz0<? super T, ? super U, ? extends R> fz0Var) {
        return flatMap(fm6Var, fz0Var, false, bufferSize(), bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("custom")
    @yv1
    @hya
    public final <R> ww5<R> replay(fm6<? super ww5<T>, ? extends p1d<R>> fm6Var, long j, TimeUnit timeUnit, d6e d6eVar) {
        d3b.requireNonNull(fm6Var, "selector is null");
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return c66.multicastSelector(u26.replayCallable(this, j, timeUnit, d6eVar), fm6Var);
    }

    @fn0(zm0.ERROR)
    @p6e("custom")
    @yv1
    @hya
    public final ww5<ww5<T>> window(long j, TimeUnit timeUnit, d6e d6eVar, long j2, boolean z, int i) {
        d3b.verifyPositive(i, "bufferSize");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.verifyPositive(j2, "count");
        return exd.onAssembly(new da6(this, j, j, timeUnit, d6eVar, j2, i, z));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T1, T2, T3, T4, R> ww5<R> combineLatest(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, p1d<? extends T3> p1dVar3, p1d<? extends T4> p1dVar4, cn6<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> cn6Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        d3b.requireNonNull(p1dVar4, "source4 is null");
        return combineLatest(ho6.toFunction(cn6Var), p1dVar, p1dVar2, p1dVar3, p1dVar4);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("custom")
    public final ww5<List<T>> buffer(long j, TimeUnit timeUnit, d6e d6eVar) {
        return (ww5<List<T>>) buffer(j, timeUnit, d6eVar, Integer.MAX_VALUE, r60.asCallable(), false);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <U, R> ww5<R> flatMap(fm6<? super T, ? extends p1d<? extends U>> fm6Var, fz0<? super T, ? super U, ? extends R> fz0Var, boolean z) {
        return flatMap(fm6Var, fz0Var, z, bufferSize(), bufferSize());
    }

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public final <R> ww5<R> withLatestFrom(Iterable<? extends p1d<?>> iterable, fm6<? super Object[], R> fm6Var) {
        d3b.requireNonNull(iterable, "others is null");
        d3b.requireNonNull(fm6Var, "combiner is null");
        return exd.onAssembly(new ha6(this, iterable, fm6Var));
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("none")
    public final <TOpening, TClosing> ww5<List<T>> buffer(ww5<? extends TOpening> ww5Var, fm6<? super TOpening, ? extends p1d<? extends TClosing>> fm6Var) {
        return (ww5<List<T>>) buffer(ww5Var, fm6Var, r60.asCallable());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <U, R> ww5<R> flatMap(fm6<? super T, ? extends p1d<? extends U>> fm6Var, fz0<? super T, ? super U, ? extends R> fz0Var, boolean z, int i) {
        return flatMap(fm6Var, fz0Var, z, i, bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T1, T2, T3, T4, T5, R> ww5<R> zip(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, p1d<? extends T3> p1dVar3, p1d<? extends T4> p1dVar4, p1d<? extends T5> p1dVar5, in6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> in6Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        d3b.requireNonNull(p1dVar4, "source4 is null");
        d3b.requireNonNull(p1dVar5, "source5 is null");
        return zipArray(ho6.toFunction(in6Var), false, bufferSize(), p1dVar, p1dVar2, p1dVar3, p1dVar4, p1dVar5);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("none")
    public final <TOpening, TClosing, U extends Collection<? super T>> ww5<U> buffer(ww5<? extends TOpening> ww5Var, fm6<? super TOpening, ? extends p1d<? extends TClosing>> fm6Var, Callable<U> callable) {
        d3b.requireNonNull(ww5Var, "openingIndicator is null");
        d3b.requireNonNull(fm6Var, "closingIndicator is null");
        d3b.requireNonNull(callable, "bufferSupplier is null");
        return exd.onAssembly(new nx5(this, ww5Var, fm6Var, callable));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final <U, R> ww5<R> flatMap(fm6<? super T, ? extends p1d<? extends U>> fm6Var, fz0<? super T, ? super U, ? extends R> fz0Var, boolean z, int i, int i2) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.requireNonNull(fz0Var, "combiner is null");
        d3b.verifyPositive(i, "maxConcurrency");
        d3b.verifyPositive(i2, "bufferSize");
        return flatMap(u26.flatMapWithCombiner(fm6Var, fz0Var), z, i, i2);
    }

    @fn0(zm0.FULL)
    @p6e("custom")
    @yv1
    @hya
    public final <R> ww5<R> replay(fm6<? super ww5<T>, ? extends p1d<R>> fm6Var, d6e d6eVar) {
        d3b.requireNonNull(fm6Var, "selector is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return c66.multicastSelector(u26.replayCallable(this), u26.replayFunction(fm6Var, d6eVar));
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("none")
    public final <B> ww5<ww5<T>> window(p1d<B> p1dVar) {
        return window(p1dVar, bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T1, T2, T3, T4, T5, R> ww5<R> combineLatest(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, p1d<? extends T3> p1dVar3, p1d<? extends T4> p1dVar4, p1d<? extends T5> p1dVar5, in6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> in6Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        d3b.requireNonNull(p1dVar4, "source4 is null");
        d3b.requireNonNull(p1dVar5, "source5 is null");
        return combineLatest(ho6.toFunction(in6Var), p1dVar, p1dVar2, p1dVar3, p1dVar4, p1dVar5);
    }

    @fn0(zm0.ERROR)
    @p6e("none")
    @yv1
    @hya
    public final <B> ww5<ww5<T>> window(p1d<B> p1dVar, int i) {
        d3b.requireNonNull(p1dVar, "boundaryIndicator is null");
        d3b.verifyPositive(i, "bufferSize");
        return exd.onAssembly(new x96(this, p1dVar, i));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> just(T t, T t2, T t3, T t4, T t5, T t6, T t7) {
        d3b.requireNonNull(t, "item1 is null");
        d3b.requireNonNull(t2, "item2 is null");
        d3b.requireNonNull(t3, "item3 is null");
        d3b.requireNonNull(t4, "item4 is null");
        d3b.requireNonNull(t5, "item5 is null");
        d3b.requireNonNull(t6, "item6 is null");
        d3b.requireNonNull(t7, "item7 is null");
        return fromArray(t, t2, t3, t4, t5, t6, t7);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("none")
    public final <B> ww5<List<T>> buffer(p1d<B> p1dVar) {
        return (ww5<List<T>>) buffer(p1dVar, r60.asCallable());
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("none")
    public final <B> ww5<List<T>> buffer(p1d<B> p1dVar, int i) {
        d3b.verifyPositive(i, "initialCapacity");
        return (ww5<List<T>>) buffer(p1dVar, ho6.createArrayList(i));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final <U, R> ww5<R> flatMap(fm6<? super T, ? extends p1d<? extends U>> fm6Var, fz0<? super T, ? super U, ? extends R> fz0Var, int i) {
        return flatMap(fm6Var, fz0Var, false, i, bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T1, T2, T3, T4, T5, T6, R> ww5<R> zip(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, p1d<? extends T3> p1dVar3, p1d<? extends T4> p1dVar4, p1d<? extends T5> p1dVar5, p1d<? extends T6> p1dVar6, ln6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> ln6Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        d3b.requireNonNull(p1dVar4, "source4 is null");
        d3b.requireNonNull(p1dVar5, "source5 is null");
        d3b.requireNonNull(p1dVar6, "source6 is null");
        return zipArray(ho6.toFunction(ln6Var), false, bufferSize(), p1dVar, p1dVar2, p1dVar3, p1dVar4, p1dVar5, p1dVar6);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final pr2<T> replay(int i) {
        d3b.verifyPositive(i, "bufferSize");
        return c66.create(this, i);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("none")
    public final <U, V> ww5<ww5<T>> window(p1d<U> p1dVar, fm6<? super U, ? extends p1d<V>> fm6Var) {
        return window(p1dVar, fm6Var, bufferSize());
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("none")
    public final <B, U extends Collection<? super T>> ww5<U> buffer(p1d<B> p1dVar, Callable<U> callable) {
        d3b.requireNonNull(p1dVar, "boundaryIndicator is null");
        d3b.requireNonNull(callable, "bufferSupplier is null");
        return exd.onAssembly(new qx5(this, p1dVar, callable));
    }

    @fn0(zm0.ERROR)
    @p6e("none")
    @yv1
    @hya
    public final <U, V> ww5<ww5<T>> window(p1d<U> p1dVar, fm6<? super U, ? extends p1d<V>> fm6Var, int i) {
        d3b.requireNonNull(p1dVar, "openingIndicator is null");
        d3b.requireNonNull(fm6Var, "closingIndicator is null");
        d3b.verifyPositive(i, "bufferSize");
        return exd.onAssembly(new z96(this, p1dVar, fm6Var, i));
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("io.reactivex:computation")
    public final pr2<T> replay(int i, long j, TimeUnit timeUnit) {
        return replay(i, j, timeUnit, v6e.computation());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T1, T2, T3, T4, T5, T6, R> ww5<R> combineLatest(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, p1d<? extends T3> p1dVar3, p1d<? extends T4> p1dVar4, p1d<? extends T5> p1dVar5, p1d<? extends T6> p1dVar6, ln6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> ln6Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        d3b.requireNonNull(p1dVar4, "source4 is null");
        d3b.requireNonNull(p1dVar5, "source5 is null");
        d3b.requireNonNull(p1dVar6, "source6 is null");
        return combineLatest(ho6.toFunction(ln6Var), p1dVar, p1dVar2, p1dVar3, p1dVar4, p1dVar5, p1dVar6);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("custom")
    public final pr2<T> replay(int i, long j, TimeUnit timeUnit, d6e d6eVar) {
        d3b.verifyPositive(i, "bufferSize");
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        d3b.verifyPositive(i, "bufferSize");
        return c66.create(this, j, timeUnit, d6eVar, i);
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("none")
    public final <B> ww5<List<T>> buffer(Callable<? extends p1d<B>> callable) {
        return (ww5<List<T>>) buffer(callable, r60.asCallable());
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("none")
    public final <B, U extends Collection<? super T>> ww5<U> buffer(Callable<? extends p1d<B>> callable, Callable<U> callable2) {
        d3b.requireNonNull(callable, "boundaryIndicatorSupplier is null");
        d3b.requireNonNull(callable2, "bufferSupplier is null");
        return exd.onAssembly(new px5(this, callable, callable2));
    }

    @yv1
    @fn0(zm0.ERROR)
    @p6e("none")
    public final <B> ww5<ww5<T>> window(Callable<? extends p1d<B>> callable) {
        return window(callable, bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> just(T t, T t2, T t3, T t4, T t5, T t6, T t7, T t8) {
        d3b.requireNonNull(t, "item1 is null");
        d3b.requireNonNull(t2, "item2 is null");
        d3b.requireNonNull(t3, "item3 is null");
        d3b.requireNonNull(t4, "item4 is null");
        d3b.requireNonNull(t5, "item5 is null");
        d3b.requireNonNull(t6, "item6 is null");
        d3b.requireNonNull(t7, "item7 is null");
        d3b.requireNonNull(t8, "item8 is null");
        return fromArray(t, t2, t3, t4, t5, t6, t7, t8);
    }

    @fn0(zm0.ERROR)
    @p6e("none")
    @yv1
    @hya
    public final <B> ww5<ww5<T>> window(Callable<? extends p1d<B>> callable, int i) {
        d3b.requireNonNull(callable, "boundaryIndicatorSupplier is null");
        d3b.verifyPositive(i, "bufferSize");
        return exd.onAssembly(new ba6(this, callable, i));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T1, T2, T3, T4, T5, T6, T7, R> ww5<R> zip(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, p1d<? extends T3> p1dVar3, p1d<? extends T4> p1dVar4, p1d<? extends T5> p1dVar5, p1d<? extends T6> p1dVar6, p1d<? extends T7> p1dVar7, on6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> on6Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        d3b.requireNonNull(p1dVar4, "source4 is null");
        d3b.requireNonNull(p1dVar5, "source5 is null");
        d3b.requireNonNull(p1dVar6, "source6 is null");
        d3b.requireNonNull(p1dVar7, "source7 is null");
        return zipArray(ho6.toFunction(on6Var), false, bufferSize(), p1dVar, p1dVar2, p1dVar3, p1dVar4, p1dVar5, p1dVar6, p1dVar7);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("custom")
    public final pr2<T> replay(int i, d6e d6eVar) {
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return c66.observeOn(replay(i), d6eVar);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T1, T2, T3, T4, T5, T6, T7, R> ww5<R> combineLatest(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, p1d<? extends T3> p1dVar3, p1d<? extends T4> p1dVar4, p1d<? extends T5> p1dVar5, p1d<? extends T6> p1dVar6, p1d<? extends T7> p1dVar7, on6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> on6Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        d3b.requireNonNull(p1dVar4, "source4 is null");
        d3b.requireNonNull(p1dVar5, "source5 is null");
        d3b.requireNonNull(p1dVar6, "source6 is null");
        d3b.requireNonNull(p1dVar7, "source7 is null");
        return combineLatest(ho6.toFunction(on6Var), p1dVar, p1dVar2, p1dVar3, p1dVar4, p1dVar5, p1dVar6, p1dVar7);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("io.reactivex:computation")
    public final pr2<T> replay(long j, TimeUnit timeUnit) {
        return replay(j, timeUnit, v6e.computation());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("custom")
    public final pr2<T> replay(long j, TimeUnit timeUnit, d6e d6eVar) {
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return c66.create(this, j, timeUnit, d6eVar);
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("custom")
    public final pr2<T> replay(d6e d6eVar) {
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return c66.observeOn(replay(), d6eVar);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> just(T t, T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9) {
        d3b.requireNonNull(t, "item1 is null");
        d3b.requireNonNull(t2, "item2 is null");
        d3b.requireNonNull(t3, "item3 is null");
        d3b.requireNonNull(t4, "item4 is null");
        d3b.requireNonNull(t5, "item5 is null");
        d3b.requireNonNull(t6, "item6 is null");
        d3b.requireNonNull(t7, "item7 is null");
        d3b.requireNonNull(t8, "item8 is null");
        d3b.requireNonNull(t9, "item9 is null");
        return fromArray(t, t2, t3, t4, t5, t6, t7, t8, t9);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> ww5<R> zip(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, p1d<? extends T3> p1dVar3, p1d<? extends T4> p1dVar4, p1d<? extends T5> p1dVar5, p1d<? extends T6> p1dVar6, p1d<? extends T7> p1dVar7, p1d<? extends T8> p1dVar8, rn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> rn6Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        d3b.requireNonNull(p1dVar4, "source4 is null");
        d3b.requireNonNull(p1dVar5, "source5 is null");
        d3b.requireNonNull(p1dVar6, "source6 is null");
        d3b.requireNonNull(p1dVar7, "source7 is null");
        d3b.requireNonNull(p1dVar8, "source8 is null");
        return zipArray(ho6.toFunction(rn6Var), false, bufferSize(), p1dVar, p1dVar2, p1dVar3, p1dVar4, p1dVar5, p1dVar6, p1dVar7, p1dVar8);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> ww5<R> combineLatest(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, p1d<? extends T3> p1dVar3, p1d<? extends T4> p1dVar4, p1d<? extends T5> p1dVar5, p1d<? extends T6> p1dVar6, p1d<? extends T7> p1dVar7, p1d<? extends T8> p1dVar8, rn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> rn6Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        d3b.requireNonNull(p1dVar4, "source4 is null");
        d3b.requireNonNull(p1dVar5, "source5 is null");
        d3b.requireNonNull(p1dVar6, "source6 is null");
        d3b.requireNonNull(p1dVar7, "source7 is null");
        d3b.requireNonNull(p1dVar8, "source8 is null");
        return combineLatest(ho6.toFunction(rn6Var), p1dVar, p1dVar2, p1dVar3, p1dVar4, p1dVar5, p1dVar6, p1dVar7, p1dVar8);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> ww5<R> zip(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, p1d<? extends T3> p1dVar3, p1d<? extends T4> p1dVar4, p1d<? extends T5> p1dVar5, p1d<? extends T6> p1dVar6, p1d<? extends T7> p1dVar7, p1d<? extends T8> p1dVar8, p1d<? extends T9> p1dVar9, un6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> un6Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        d3b.requireNonNull(p1dVar4, "source4 is null");
        d3b.requireNonNull(p1dVar5, "source5 is null");
        d3b.requireNonNull(p1dVar6, "source6 is null");
        d3b.requireNonNull(p1dVar7, "source7 is null");
        d3b.requireNonNull(p1dVar8, "source8 is null");
        d3b.requireNonNull(p1dVar9, "source9 is null");
        return zipArray(ho6.toFunction(un6Var), false, bufferSize(), p1dVar, p1dVar2, p1dVar3, p1dVar4, p1dVar5, p1dVar6, p1dVar7, p1dVar8, p1dVar9);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T> ww5<T> just(T t, T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9, T t10) {
        d3b.requireNonNull(t, "item1 is null");
        d3b.requireNonNull(t2, "item2 is null");
        d3b.requireNonNull(t3, "item3 is null");
        d3b.requireNonNull(t4, "item4 is null");
        d3b.requireNonNull(t5, "item5 is null");
        d3b.requireNonNull(t6, "item6 is null");
        d3b.requireNonNull(t7, "item7 is null");
        d3b.requireNonNull(t8, "item8 is null");
        d3b.requireNonNull(t9, "item9 is null");
        d3b.requireNonNull(t10, "item10 is null");
        return fromArray(t, t2, t3, t4, t5, t6, t7, t8, t9, t10);
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> ww5<R> combineLatest(p1d<? extends T1> p1dVar, p1d<? extends T2> p1dVar2, p1d<? extends T3> p1dVar3, p1d<? extends T4> p1dVar4, p1d<? extends T5> p1dVar5, p1d<? extends T6> p1dVar6, p1d<? extends T7> p1dVar7, p1d<? extends T8> p1dVar8, p1d<? extends T9> p1dVar9, un6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> un6Var) {
        d3b.requireNonNull(p1dVar, "source1 is null");
        d3b.requireNonNull(p1dVar2, "source2 is null");
        d3b.requireNonNull(p1dVar3, "source3 is null");
        d3b.requireNonNull(p1dVar4, "source4 is null");
        d3b.requireNonNull(p1dVar5, "source5 is null");
        d3b.requireNonNull(p1dVar6, "source6 is null");
        d3b.requireNonNull(p1dVar7, "source7 is null");
        d3b.requireNonNull(p1dVar8, "source8 is null");
        d3b.requireNonNull(p1dVar9, "source9 is null");
        return combineLatest(ho6.toFunction(un6Var), p1dVar, p1dVar2, p1dVar3, p1dVar4, p1dVar5, p1dVar6, p1dVar7, p1dVar8, p1dVar9);
    }
}
