package defpackage;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class mxb<T> {
    @yv1
    public static <T> mxb<T> from(@hya p1d<? extends T> p1dVar) {
        return from(p1dVar, Runtime.getRuntime().availableProcessors(), ww5.bufferSize());
    }

    @yv1
    @hya
    public static <T> mxb<T> fromArray(@hya p1d<T>... p1dVarArr) {
        if (p1dVarArr.length != 0) {
            return exd.onAssembly(new qxb(p1dVarArr));
        }
        throw new IllegalArgumentException("Zero publishers not supported");
    }

    public final boolean a(@hya oof<?>[] oofVarArr) {
        int iParallelism = parallelism();
        if (oofVarArr.length == iParallelism) {
            return true;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("parallelism = " + iParallelism + ", subscribers = " + oofVarArr.length);
        int length = oofVarArr.length;
        for (int i = 0; i < length; i++) {
            ps4.error(illegalArgumentException, oofVarArr[i]);
        }
        return false;
    }

    @yv1
    @hya
    public final <R> R as(@hya oxb<T, R> oxbVar) {
        return (R) ((oxb) d3b.requireNonNull(oxbVar, "converter is null")).apply(this);
    }

    @yv1
    @hya
    public final <C> mxb<C> collect(@hya Callable<? extends C> callable, @hya bz0<? super C, ? super T> bz0Var) {
        d3b.requireNonNull(callable, "collectionSupplier is null");
        d3b.requireNonNull(bz0Var, "collector is null");
        return exd.onAssembly(new twb(this, callable, bz0Var));
    }

    @yv1
    @hya
    public final <U> mxb<U> compose(@hya pyb<T, U> pybVar) {
        return exd.onAssembly(((pyb) d3b.requireNonNull(pybVar, "composer is null")).apply(this));
    }

    @yv1
    @hya
    public final <R> mxb<R> concatMap(@hya fm6<? super T, ? extends p1d<? extends R>> fm6Var) {
        return concatMap(fm6Var, 2);
    }

    @yv1
    @hya
    public final <R> mxb<R> concatMapDelayError(@hya fm6<? super T, ? extends p1d<? extends R>> fm6Var, boolean z) {
        return concatMapDelayError(fm6Var, 2, z);
    }

    @yv1
    @hya
    public final mxb<T> doAfterNext(@hya su2<? super T> su2Var) {
        d3b.requireNonNull(su2Var, "onAfterNext is null");
        su2 su2VarEmptyConsumer = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer2 = ho6.emptyConsumer();
        j8 j8Var = ho6.c;
        return exd.onAssembly(new byb(this, su2VarEmptyConsumer, su2Var, su2VarEmptyConsumer2, j8Var, j8Var, ho6.emptyConsumer(), ho6.g, j8Var));
    }

    @yv1
    @hya
    public final mxb<T> doAfterTerminated(@hya j8 j8Var) {
        d3b.requireNonNull(j8Var, "onAfterTerminate is null");
        su2 su2VarEmptyConsumer = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer2 = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer3 = ho6.emptyConsumer();
        j8 j8Var2 = ho6.c;
        return exd.onAssembly(new byb(this, su2VarEmptyConsumer, su2VarEmptyConsumer2, su2VarEmptyConsumer3, j8Var2, j8Var, ho6.emptyConsumer(), ho6.g, j8Var2));
    }

    @yv1
    @hya
    public final mxb<T> doOnCancel(@hya j8 j8Var) {
        d3b.requireNonNull(j8Var, "onCancel is null");
        su2 su2VarEmptyConsumer = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer2 = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer3 = ho6.emptyConsumer();
        j8 j8Var2 = ho6.c;
        return exd.onAssembly(new byb(this, su2VarEmptyConsumer, su2VarEmptyConsumer2, su2VarEmptyConsumer3, j8Var2, j8Var2, ho6.emptyConsumer(), ho6.g, j8Var));
    }

    @yv1
    @hya
    public final mxb<T> doOnComplete(@hya j8 j8Var) {
        d3b.requireNonNull(j8Var, "onComplete is null");
        su2 su2VarEmptyConsumer = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer2 = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer3 = ho6.emptyConsumer();
        j8 j8Var2 = ho6.c;
        return exd.onAssembly(new byb(this, su2VarEmptyConsumer, su2VarEmptyConsumer2, su2VarEmptyConsumer3, j8Var, j8Var2, ho6.emptyConsumer(), ho6.g, j8Var2));
    }

    @yv1
    @hya
    public final mxb<T> doOnError(@hya su2<Throwable> su2Var) {
        d3b.requireNonNull(su2Var, "onError is null");
        su2 su2VarEmptyConsumer = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer2 = ho6.emptyConsumer();
        j8 j8Var = ho6.c;
        return exd.onAssembly(new byb(this, su2VarEmptyConsumer, su2VarEmptyConsumer2, su2Var, j8Var, j8Var, ho6.emptyConsumer(), ho6.g, j8Var));
    }

    @yv1
    @hya
    public final mxb<T> doOnNext(@hya su2<? super T> su2Var) {
        d3b.requireNonNull(su2Var, "onNext is null");
        su2 su2VarEmptyConsumer = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer2 = ho6.emptyConsumer();
        j8 j8Var = ho6.c;
        return exd.onAssembly(new byb(this, su2Var, su2VarEmptyConsumer, su2VarEmptyConsumer2, j8Var, j8Var, ho6.emptyConsumer(), ho6.g, j8Var));
    }

    @yv1
    @hya
    public final mxb<T> doOnRequest(@hya p79 p79Var) {
        d3b.requireNonNull(p79Var, "onRequest is null");
        su2 su2VarEmptyConsumer = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer2 = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer3 = ho6.emptyConsumer();
        j8 j8Var = ho6.c;
        return exd.onAssembly(new byb(this, su2VarEmptyConsumer, su2VarEmptyConsumer2, su2VarEmptyConsumer3, j8Var, j8Var, ho6.emptyConsumer(), p79Var, j8Var));
    }

    @yv1
    @hya
    public final mxb<T> doOnSubscribe(@hya su2<? super vof> su2Var) {
        d3b.requireNonNull(su2Var, "onSubscribe is null");
        su2 su2VarEmptyConsumer = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer2 = ho6.emptyConsumer();
        su2 su2VarEmptyConsumer3 = ho6.emptyConsumer();
        j8 j8Var = ho6.c;
        return exd.onAssembly(new byb(this, su2VarEmptyConsumer, su2VarEmptyConsumer2, su2VarEmptyConsumer3, j8Var, j8Var, su2Var, ho6.g, j8Var));
    }

    @yv1
    public final mxb<T> filter(@hya sqc<? super T> sqcVar) {
        d3b.requireNonNull(sqcVar, "predicate");
        return exd.onAssembly(new dxb(this, sqcVar));
    }

    @yv1
    @hya
    public final <R> mxb<R> flatMap(@hya fm6<? super T, ? extends p1d<? extends R>> fm6Var) {
        return flatMap(fm6Var, false, Integer.MAX_VALUE, ww5.bufferSize());
    }

    @yv1
    @hya
    public final <R> mxb<R> map(@hya fm6<? super T, ? extends R> fm6Var) {
        d3b.requireNonNull(fm6Var, "mapper");
        return exd.onAssembly(new vxb(this, fm6Var));
    }

    public abstract int parallelism();

    @yv1
    @hya
    public final ww5<T> reduce(@hya fz0<T, T, T> fz0Var) {
        d3b.requireNonNull(fz0Var, "reducer");
        return exd.onAssembly(new fyb(this, fz0Var));
    }

    @yv1
    @hya
    public final mxb<T> runOn(@hya d6e d6eVar) {
        return runOn(d6eVar, ww5.bufferSize());
    }

    @yv1
    @fn0(zm0.FULL)
    @p6e("none")
    public final ww5<T> sequential() {
        return sequential(ww5.bufferSize());
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> sequentialDelayError() {
        return sequentialDelayError(ww5.bufferSize());
    }

    @yv1
    @hya
    public final ww5<T> sorted(@hya Comparator<? super T> comparator) {
        return sorted(comparator, 16);
    }

    public abstract void subscribe(@hya oof<? super T>[] oofVarArr);

    @yv1
    @hya
    public final <U> U to(@hya fm6<? super mxb<T>, U> fm6Var) {
        try {
            return (U) ((fm6) d3b.requireNonNull(fm6Var, "converter is null")).apply(this);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            throw az4.wrapOrThrow(th);
        }
    }

    @yv1
    @hya
    public final ww5<List<T>> toSortedList(@hya Comparator<? super T> comparator) {
        return toSortedList(comparator, 16);
    }

    @yv1
    public static <T> mxb<T> from(@hya p1d<? extends T> p1dVar, int i) {
        return from(p1dVar, i, ww5.bufferSize());
    }

    @yv1
    @hya
    public final <R> mxb<R> concatMap(@hya fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "prefetch");
        return exd.onAssembly(new ywb(this, fm6Var, i, zw4.IMMEDIATE));
    }

    @yv1
    @hya
    public final <R> mxb<R> concatMapDelayError(@hya fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i, boolean z) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "prefetch");
        return exd.onAssembly(new ywb(this, fm6Var, i, z ? zw4.END : zw4.BOUNDARY));
    }

    @yv1
    @hya
    public final <R> mxb<R> flatMap(@hya fm6<? super T, ? extends p1d<? extends R>> fm6Var, boolean z) {
        return flatMap(fm6Var, z, Integer.MAX_VALUE, ww5.bufferSize());
    }

    @yv1
    @hya
    public final mxb<T> runOn(@hya d6e d6eVar, int i) {
        d3b.requireNonNull(d6eVar, "scheduler");
        d3b.verifyPositive(i, "prefetch");
        return exd.onAssembly(new hyb(this, d6eVar, i));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> sequential(int i) {
        d3b.verifyPositive(i, "prefetch");
        return exd.onAssembly(new txb(this, i, false));
    }

    @fn0(zm0.FULL)
    @p6e("none")
    @yv1
    @hya
    public final ww5<T> sequentialDelayError(int i) {
        d3b.verifyPositive(i, "prefetch");
        return exd.onAssembly(new txb(this, i, true));
    }

    @yv1
    @hya
    public final ww5<T> sorted(@hya Comparator<? super T> comparator, int i) {
        d3b.requireNonNull(comparator, "comparator is null");
        d3b.verifyPositive(i, "capacityHint");
        return exd.onAssembly(new myb(reduce(ho6.createArrayList((i / parallelism()) + 1), hv8.instance()).map(new g9f(comparator)), comparator));
    }

    @yv1
    @hya
    public final ww5<List<T>> toSortedList(@hya Comparator<? super T> comparator, int i) {
        d3b.requireNonNull(comparator, "comparator is null");
        d3b.verifyPositive(i, "capacityHint");
        return exd.onAssembly(reduce(ho6.createArrayList((i / parallelism()) + 1), hv8.instance()).map(new g9f(comparator)).reduce(new qba(comparator)));
    }

    @yv1
    @hya
    public static <T> mxb<T> from(@hya p1d<? extends T> p1dVar, int i, int i2) {
        d3b.requireNonNull(p1dVar, "source");
        d3b.verifyPositive(i, "parallelism");
        d3b.verifyPositive(i2, "prefetch");
        return exd.onAssembly(new rxb(p1dVar, i, i2));
    }

    @yv1
    public final mxb<T> filter(@hya sqc<? super T> sqcVar, @hya cxb cxbVar) {
        d3b.requireNonNull(sqcVar, "predicate");
        d3b.requireNonNull(cxbVar, "errorHandler is null");
        return exd.onAssembly(new fxb(this, sqcVar, cxbVar));
    }

    @yv1
    @hya
    public final <R> mxb<R> flatMap(@hya fm6<? super T, ? extends p1d<? extends R>> fm6Var, boolean z, int i) {
        return flatMap(fm6Var, z, i, ww5.bufferSize());
    }

    @yv1
    @hya
    public final <R> mxb<R> map(@hya fm6<? super T, ? extends R> fm6Var, @hya cxb cxbVar) {
        d3b.requireNonNull(fm6Var, "mapper");
        d3b.requireNonNull(cxbVar, "errorHandler is null");
        return exd.onAssembly(new yxb(this, fm6Var, cxbVar));
    }

    @yv1
    @hya
    public final <R> mxb<R> reduce(@hya Callable<R> callable, @hya fz0<R, ? super T, R> fz0Var) {
        d3b.requireNonNull(callable, "initialSupplier");
        d3b.requireNonNull(fz0Var, "reducer");
        return exd.onAssembly(new dyb(this, callable, fz0Var));
    }

    @yv1
    @hya
    public final <R> mxb<R> flatMap(@hya fm6<? super T, ? extends p1d<? extends R>> fm6Var, boolean z, int i, int i2) {
        d3b.requireNonNull(fm6Var, "mapper is null");
        d3b.verifyPositive(i, "maxConcurrency");
        d3b.verifyPositive(i2, "prefetch");
        return exd.onAssembly(new ixb(this, fm6Var, z, i, i2));
    }

    @yv1
    public final mxb<T> filter(@hya sqc<? super T> sqcVar, @hya fz0<? super Long, ? super Throwable, cxb> fz0Var) {
        d3b.requireNonNull(sqcVar, "predicate");
        d3b.requireNonNull(fz0Var, "errorHandler is null");
        return exd.onAssembly(new fxb(this, sqcVar, fz0Var));
    }

    @yv1
    @hya
    public final <R> mxb<R> map(@hya fm6<? super T, ? extends R> fm6Var, @hya fz0<? super Long, ? super Throwable, cxb> fz0Var) {
        d3b.requireNonNull(fm6Var, "mapper");
        d3b.requireNonNull(fz0Var, "errorHandler is null");
        return exd.onAssembly(new yxb(this, fm6Var, fz0Var));
    }

    @yv1
    @hya
    public final mxb<T> doOnNext(@hya su2<? super T> su2Var, @hya cxb cxbVar) {
        d3b.requireNonNull(su2Var, "onNext is null");
        d3b.requireNonNull(cxbVar, "errorHandler is null");
        return exd.onAssembly(new zwb(this, su2Var, cxbVar));
    }

    @yv1
    @hya
    public final mxb<T> doOnNext(@hya su2<? super T> su2Var, @hya fz0<? super Long, ? super Throwable, cxb> fz0Var) {
        d3b.requireNonNull(su2Var, "onNext is null");
        d3b.requireNonNull(fz0Var, "errorHandler is null");
        return exd.onAssembly(new zwb(this, su2Var, fz0Var));
    }
}
