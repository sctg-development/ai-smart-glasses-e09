package defpackage;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes6.dex */
public abstract class lxb<T> {
    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> lxb<T> from(@iya p1d<? extends T> source) {
        return from(source, Runtime.getRuntime().availableProcessors(), vw5.bufferSize());
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.PASS_THROUGH)
    @iya
    public static <T> lxb<T> fromArray(@iya p1d<T>... publishers) {
        Objects.requireNonNull(publishers, "publishers is null");
        if (publishers.length != 0) {
            return dxd.onAssembly(new pxb(publishers));
        }
        throw new IllegalArgumentException("Zero publishers not supported");
    }

    public final boolean a(@iya oof<?>[] subscribers) {
        Objects.requireNonNull(subscribers, "subscribers is null");
        int iParallelism = parallelism();
        if (subscribers.length == iParallelism) {
            return true;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("parallelism = " + iParallelism + ", subscribers = " + subscribers.length);
        int length = subscribers.length;
        for (int i = 0; i < length; i++) {
            os4.error(illegalArgumentException, subscribers[i]);
        }
        return false;
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <C> lxb<C> collect(@iya sqf<? extends C> collectionSupplier, @iya az0<? super C, ? super T> collector) {
        Objects.requireNonNull(collectionSupplier, "collectionSupplier is null");
        Objects.requireNonNull(collector, "collector is null");
        return dxd.onAssembly(new uwb(this, collectionSupplier, collector));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <U> lxb<U> compose(@iya oyb<T, U> composer) {
        Objects.requireNonNull(composer, "composer is null");
        return dxd.onAssembly(composer.apply(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> lxb<R> concatMap(@iya im6<? super T, ? extends p1d<? extends R>> mapper) {
        return concatMap(mapper, 2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> lxb<R> concatMapDelayError(@iya im6<? super T, ? extends p1d<? extends R>> mapper, boolean tillTheEnd) {
        return concatMapDelayError(mapper, 2, tillTheEnd);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final lxb<T> doAfterNext(@iya tu2<? super T> onAfterNext) {
        Objects.requireNonNull(onAfterNext, "onAfterNext is null");
        tu2 tu2VarEmptyConsumer = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer2 = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return dxd.onAssembly(new cyb(this, tu2VarEmptyConsumer, onAfterNext, tu2VarEmptyConsumer2, k8Var, k8Var, io6.emptyConsumer(), io6.g, k8Var));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final lxb<T> doAfterTerminated(@iya k8 onAfterTerminate) {
        Objects.requireNonNull(onAfterTerminate, "onAfterTerminate is null");
        tu2 tu2VarEmptyConsumer = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer2 = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer3 = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return dxd.onAssembly(new cyb(this, tu2VarEmptyConsumer, tu2VarEmptyConsumer2, tu2VarEmptyConsumer3, k8Var, onAfterTerminate, io6.emptyConsumer(), io6.g, k8Var));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final lxb<T> doOnCancel(@iya k8 onCancel) {
        Objects.requireNonNull(onCancel, "onCancel is null");
        tu2 tu2VarEmptyConsumer = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer2 = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer3 = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return dxd.onAssembly(new cyb(this, tu2VarEmptyConsumer, tu2VarEmptyConsumer2, tu2VarEmptyConsumer3, k8Var, k8Var, io6.emptyConsumer(), io6.g, onCancel));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final lxb<T> doOnComplete(@iya k8 onComplete) {
        Objects.requireNonNull(onComplete, "onComplete is null");
        tu2 tu2VarEmptyConsumer = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer2 = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer3 = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return dxd.onAssembly(new cyb(this, tu2VarEmptyConsumer, tu2VarEmptyConsumer2, tu2VarEmptyConsumer3, onComplete, k8Var, io6.emptyConsumer(), io6.g, k8Var));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final lxb<T> doOnError(@iya tu2<? super Throwable> onError) {
        Objects.requireNonNull(onError, "onError is null");
        tu2 tu2VarEmptyConsumer = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer2 = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return dxd.onAssembly(new cyb(this, tu2VarEmptyConsumer, tu2VarEmptyConsumer2, onError, k8Var, k8Var, io6.emptyConsumer(), io6.g, k8Var));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final lxb<T> doOnNext(@iya tu2<? super T> onNext) {
        Objects.requireNonNull(onNext, "onNext is null");
        tu2 tu2VarEmptyConsumer = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer2 = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return dxd.onAssembly(new cyb(this, onNext, tu2VarEmptyConsumer, tu2VarEmptyConsumer2, k8Var, k8Var, io6.emptyConsumer(), io6.g, k8Var));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final lxb<T> doOnRequest(@iya o79 onRequest) {
        Objects.requireNonNull(onRequest, "onRequest is null");
        tu2 tu2VarEmptyConsumer = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer2 = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer3 = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return dxd.onAssembly(new cyb(this, tu2VarEmptyConsumer, tu2VarEmptyConsumer2, tu2VarEmptyConsumer3, k8Var, k8Var, io6.emptyConsumer(), onRequest, k8Var));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final lxb<T> doOnSubscribe(@iya tu2<? super vof> onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        tu2 tu2VarEmptyConsumer = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer2 = io6.emptyConsumer();
        tu2 tu2VarEmptyConsumer3 = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return dxd.onAssembly(new cyb(this, tu2VarEmptyConsumer, tu2VarEmptyConsumer2, tu2VarEmptyConsumer3, k8Var, k8Var, onSubscribe, io6.g, k8Var));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final lxb<T> filter(@iya tqc<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new exb(this, predicate));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> lxb<R> flatMap(@iya im6<? super T, ? extends p1d<? extends R>> mapper) {
        return flatMap(mapper, false, vw5.bufferSize(), vw5.bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U> lxb<U> flatMapIterable(@iya im6<? super T, ? extends Iterable<? extends U>> mapper) {
        return flatMapIterable(mapper, vw5.bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> lxb<R> flatMapStream(@iya im6<? super T, ? extends Stream<? extends R>> mapper) {
        return flatMapStream(mapper, vw5.bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <R> lxb<R> map(@iya im6<? super T, ? extends R> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new wxb(this, mapper));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <R> lxb<R> mapOptional(@iya im6<? super T, Optional<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new xxb(this, mapper));
    }

    @zv1
    public abstract int parallelism();

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final vw5<T> reduce(@iya ez0<T, T, T> reducer) {
        Objects.requireNonNull(reducer, "reducer is null");
        return dxd.onAssembly(new gyb(this, reducer));
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final lxb<T> runOn(@iya e6e scheduler) {
        return runOn(scheduler, vw5.bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> sequential() {
        return sequential(vw5.bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> sequentialDelayError() {
        return sequentialDelayError(vw5.bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final vw5<T> sorted(@iya Comparator<? super T> comparator) {
        return sorted(comparator, 16);
    }

    @en0(ym0.SPECIAL)
    @o6e("none")
    public abstract void subscribe(@iya oof<? super T>[] subscribers);

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <R> R to(@iya nxb<T, R> converter) {
        Objects.requireNonNull(converter, "converter is null");
        return converter.apply(this);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final vw5<List<T>> toSortedList(@iya Comparator<? super T> comparator) {
        return toSortedList(comparator, 16);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> lxb<T> from(@iya p1d<? extends T> source, int parallelism) {
        return from(source, parallelism, vw5.bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> lxb<R> concatMap(@iya im6<? super T, ? extends p1d<? extends R>> mapper, int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new xwb(this, mapper, prefetch, yw4.IMMEDIATE));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> lxb<R> concatMapDelayError(@iya im6<? super T, ? extends p1d<? extends R>> mapper, int prefetch, boolean tillTheEnd) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new xwb(this, mapper, prefetch, tillTheEnd ? yw4.END : yw4.BOUNDARY));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> lxb<R> flatMap(@iya im6<? super T, ? extends p1d<? extends R>> mapper, boolean delayError) {
        return flatMap(mapper, delayError, vw5.bufferSize(), vw5.bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U> lxb<U> flatMapIterable(@iya im6<? super T, ? extends Iterable<? extends U>> mapper, int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new jxb(this, mapper, bufferSize));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> lxb<R> flatMapStream(@iya im6<? super T, ? extends Stream<? extends R>> mapper, int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new kxb(this, mapper, prefetch));
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final lxb<T> runOn(@iya e6e scheduler, int prefetch) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new iyb(this, scheduler, prefetch));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> sequential(int prefetch) {
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new uxb(this, prefetch, false));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> sequentialDelayError(int prefetch) {
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new uxb(this, prefetch, true));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final vw5<T> sorted(@iya Comparator<? super T> comparator, int capacityHint) {
        Objects.requireNonNull(comparator, "comparator is null");
        e3b.verifyPositive(capacityHint, "capacityHint");
        return dxd.onAssembly(new nyb(reduce(io6.createArrayList((capacityHint / parallelism()) + 1), gv8.instance()).map(new f9f(comparator)), comparator));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final vw5<List<T>> toSortedList(@iya Comparator<? super T> comparator, int capacityHint) {
        Objects.requireNonNull(comparator, "comparator is null");
        e3b.verifyPositive(capacityHint, "capacityHint");
        return dxd.onAssembly(reduce(io6.createArrayList((capacityHint / parallelism()) + 1), gv8.instance()).map(new f9f(comparator)).reduce(new pba(comparator)));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> lxb<T> from(@iya p1d<? extends T> source, int parallelism, int prefetch) {
        Objects.requireNonNull(source, "source is null");
        e3b.verifyPositive(parallelism, "parallelism");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new sxb(source, parallelism, prefetch));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final lxb<T> filter(@iya tqc<? super T> predicate, @iya bxb errorHandler) {
        Objects.requireNonNull(predicate, "predicate is null");
        Objects.requireNonNull(errorHandler, "errorHandler is null");
        return dxd.onAssembly(new gxb(this, predicate, errorHandler));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> lxb<R> flatMap(@iya im6<? super T, ? extends p1d<? extends R>> mapper, boolean delayError, int maxConcurrency) {
        return flatMap(mapper, delayError, maxConcurrency, vw5.bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <R> lxb<R> map(@iya im6<? super T, ? extends R> mapper, @iya bxb errorHandler) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(errorHandler, "errorHandler is null");
        return dxd.onAssembly(new zxb(this, mapper, errorHandler));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <R> lxb<R> mapOptional(@iya im6<? super T, Optional<? extends R>> mapper, @iya bxb errorHandler) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(errorHandler, "errorHandler is null");
        return dxd.onAssembly(new ayb(this, mapper, errorHandler));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <R> lxb<R> reduce(@iya sqf<R> initialSupplier, @iya ez0<R, ? super T, R> reducer) {
        Objects.requireNonNull(initialSupplier, "initialSupplier is null");
        Objects.requireNonNull(reducer, "reducer is null");
        return dxd.onAssembly(new eyb(this, initialSupplier, reducer));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <A, R> vw5<R> collect(@iya Collector<T, A, R> collector) {
        Objects.requireNonNull(collector, "collector is null");
        return dxd.onAssembly(new vwb(this, collector));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> lxb<R> flatMap(@iya im6<? super T, ? extends p1d<? extends R>> mapper, boolean delayError, int maxConcurrency, int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new hxb(this, mapper, delayError, maxConcurrency, prefetch));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final lxb<T> filter(@iya tqc<? super T> predicate, @iya ez0<? super Long, ? super Throwable, bxb> errorHandler) {
        Objects.requireNonNull(predicate, "predicate is null");
        Objects.requireNonNull(errorHandler, "errorHandler is null");
        return dxd.onAssembly(new gxb(this, predicate, errorHandler));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <R> lxb<R> map(@iya im6<? super T, ? extends R> mapper, @iya ez0<? super Long, ? super Throwable, bxb> errorHandler) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(errorHandler, "errorHandler is null");
        return dxd.onAssembly(new zxb(this, mapper, errorHandler));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <R> lxb<R> mapOptional(@iya im6<? super T, Optional<? extends R>> mapper, @iya ez0<? super Long, ? super Throwable, bxb> errorHandler) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(errorHandler, "errorHandler is null");
        return dxd.onAssembly(new ayb(this, mapper, errorHandler));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final lxb<T> doOnNext(@iya tu2<? super T> onNext, @iya bxb errorHandler) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(errorHandler, "errorHandler is null");
        return dxd.onAssembly(new axb(this, onNext, errorHandler));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final lxb<T> doOnNext(@iya tu2<? super T> onNext, @iya ez0<? super Long, ? super Throwable, bxb> errorHandler) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(errorHandler, "errorHandler is null");
        return dxd.onAssembly(new axb(this, onNext, errorHandler));
    }
}
