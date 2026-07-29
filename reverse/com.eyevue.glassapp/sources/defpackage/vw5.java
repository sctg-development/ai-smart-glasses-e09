package defpackage;

import com.google.android.material.timepicker.RadialViewGroup;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.Spliterators;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/* JADX INFO: loaded from: classes6.dex */
public abstract class vw5<T> implements p1d<T> {
    public static final int a = Math.max(1, Integer.getInteger("rx3.buffer-size", 128).intValue());

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[cn0.values().length];
            a = iArr;
            try {
                iArr[cn0.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[cn0.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[cn0.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[cn0.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public static <T> vw5<T> amb(@iya Iterable<? extends p1d<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new cx5(null, sources));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.PASS_THROUGH)
    @iya
    public static <T> vw5<T> ambArray(@iya p1d<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        int length = sources.length;
        if (length == 0) {
            return empty();
        }
        return length == 1 ? fromPublisher(sources[0]) : dxd.onAssembly(new cx5(sources, null));
    }

    @zv1
    public static int bufferSize() {
        return a;
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T, R> vw5<R> combineLatest(@iya Iterable<? extends p1d<? extends T>> sources, @iya im6<? super Object[], ? extends R> combiner) {
        return combineLatest(sources, combiner, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T, R> vw5<R> combineLatestArray(@iya p1d<? extends T>[] sources, @iya im6<? super Object[], ? extends R> combiner) {
        return combineLatestArray(sources, combiner, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T, R> vw5<R> combineLatestArrayDelayError(@iya p1d<? extends T>[] sources, @iya im6<? super Object[], ? extends R> combiner) {
        return combineLatestArrayDelayError(sources, combiner, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T, R> vw5<R> combineLatestDelayError(@iya Iterable<? extends p1d<? extends T>> sources, @iya im6<? super Object[], ? extends R> combiner) {
        return combineLatestDelayError(sources, combiner, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya Iterable<? extends p1d<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return fromIterable(sources).concatMapDelayError(io6.identity(), false, 2);
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatArray(@iya p1d<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        return sources.length == 1 ? fromPublisher(sources[0]) : dxd.onAssembly(new fy5(sources, false));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatArrayDelayError(@iya p1d<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        return sources.length == 1 ? fromPublisher(sources[0]) : dxd.onAssembly(new fy5(sources, true));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatArrayEager(@iya p1d<? extends T>... sources) {
        return concatArrayEager(bufferSize(), bufferSize(), sources);
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatArrayEagerDelayError(@iya p1d<? extends T>... sources) {
        return concatArrayEagerDelayError(bufferSize(), bufferSize(), sources);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatDelayError(@iya Iterable<? extends p1d<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return fromIterable(sources).concatMapDelayError(io6.identity());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEager(@iya Iterable<? extends p1d<? extends T>> sources) {
        return concatEager(sources, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEagerDelayError(@iya Iterable<? extends p1d<? extends T>> sources) {
        return concatEagerDelayError(sources, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.SPECIAL)
    @iya
    public static <T> vw5<T> create(@iya w46<T> source, @iya cn0 mode) {
        Objects.requireNonNull(source, "source is null");
        Objects.requireNonNull(mode, "mode is null");
        return dxd.onAssembly(new jz5(source, mode));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public static <T> vw5<T> defer(@iya sqf<? extends p1d<? extends T>> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return dxd.onAssembly(new oz5(supplier));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    private vw5<T> doOnEach(@iya tu2<? super T> onNext, @iya tu2<? super Throwable> onError, k8 onComplete, k8 onAfterTerminate) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        Objects.requireNonNull(onAfterTerminate, "onAfterTerminate is null");
        return dxd.onAssembly(new h06(this, onNext, onError, onComplete, onAfterTerminate));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public static <T> vw5<T> empty() {
        return dxd.onAssembly(t06.b);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public static <T> vw5<T> error(@iya sqf<? extends Throwable> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return dxd.onAssembly(new v06(supplier));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public static <T> vw5<T> fromAction(@iya k8 action) {
        Objects.requireNonNull(action, "action is null");
        return dxd.onAssembly(new q16(action));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> fromArray(@iya T... items) {
        Objects.requireNonNull(items, "items is null");
        if (items.length == 0) {
            return empty();
        }
        return items.length == 1 ? just(items[0]) : dxd.onAssembly(new s16(items));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> fromCallable(@iya Callable<? extends T> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return dxd.onAssembly(new t16(callable));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public static <T> vw5<T> fromCompletable(@iya zh2 completableSource) {
        Objects.requireNonNull(completableSource, "completableSource is null");
        return dxd.onAssembly(new v16(completableSource));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> fromCompletionStage(@iya CompletionStage<T> stage) {
        Objects.requireNonNull(stage, "stage is null");
        return dxd.onAssembly(new w16(stage));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> fromFuture(@iya Future<? extends T> future) {
        Objects.requireNonNull(future, "future is null");
        return dxd.onAssembly(new x16(future, 0L, null));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> fromIterable(@iya Iterable<? extends T> source) {
        Objects.requireNonNull(source, "source is null");
        return dxd.onAssembly(new a26(source));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> fromMaybe(@iya nw9<T> maybe) {
        Objects.requireNonNull(maybe, "maybe is null");
        return dxd.onAssembly(new jx9(maybe));
    }

    @zv1
    @o6e("none")
    @en0(ym0.SPECIAL)
    @iya
    public static <T> vw5<T> fromObservable(@iya deb<T> source, @iya cn0 strategy) {
        Objects.requireNonNull(source, "source is null");
        Objects.requireNonNull(strategy, "strategy is null");
        c26 c26Var = new c26(source);
        int i = a.a[strategy.ordinal()];
        if (i == 1) {
            return c26Var.onBackpressureDrop();
        }
        if (i == 2) {
            return c26Var.onBackpressureLatest();
        }
        if (i != 3) {
            return i != 4 ? c26Var.onBackpressureBuffer() : dxd.onAssembly(new m46(c26Var));
        }
        return c26Var;
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> fromOptional(@iya Optional<T> optional) {
        Objects.requireNonNull(optional, "optional is null");
        return (vw5) optional.map(new Function() { // from class: tw5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return vw5.just(obj);
            }
        }).orElseGet(new Supplier() { // from class: uw5
            @Override // java.util.function.Supplier
            public final Object get() {
                return vw5.empty();
            }
        });
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public static <T> vw5<T> fromPublisher(@iya p1d<? extends T> publisher) {
        if (publisher instanceof vw5) {
            return dxd.onAssembly((vw5) publisher);
        }
        Objects.requireNonNull(publisher, "publisher is null");
        return dxd.onAssembly(new d26(publisher));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public static <T> vw5<T> fromRunnable(@iya Runnable run) {
        Objects.requireNonNull(run, "run is null");
        return dxd.onAssembly(new f26(run));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> fromSingle(@iya n2f<T> source) {
        Objects.requireNonNull(source, "source is null");
        return dxd.onAssembly(new b3f(source));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> fromStream(@iya Stream<T> stream) {
        Objects.requireNonNull(stream, "stream is null");
        return dxd.onAssembly(new g26(stream));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> fromSupplier(@iya sqf<? extends T> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return dxd.onAssembly(new h26(supplier));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> generate(@iya tu2<jq4<T>> generator) {
        Objects.requireNonNull(generator, "generator is null");
        return generate(io6.nullSupplier(), v26.simpleGenerator(generator), io6.emptyConsumer());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public static vw5<Long> interval(long initialDelay, long period, @iya TimeUnit unit) {
        return interval(initialDelay, period, unit, u6e.computation());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public static vw5<Long> intervalRange(long start, long count, long initialDelay, long period, @iya TimeUnit unit) {
        return intervalRange(start, count, initialDelay, period, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> just(T item) {
        Objects.requireNonNull(item, "item is null");
        return dxd.onAssembly(new c36(item));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya Iterable<? extends p1d<? extends T>> sources, int maxConcurrency, int bufferSize) {
        return fromIterable(sources).flatMap(io6.identity(), false, maxConcurrency, bufferSize);
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeArray(int maxConcurrency, int bufferSize, @iya p1d<? extends T>... sources) {
        return fromArray(sources).flatMap(io6.identity(), false, maxConcurrency, bufferSize);
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeArrayDelayError(int maxConcurrency, int bufferSize, @iya p1d<? extends T>... sources) {
        return fromArray(sources).flatMap(io6.identity(), true, maxConcurrency, bufferSize);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya Iterable<? extends p1d<? extends T>> sources) {
        return fromIterable(sources).flatMap(io6.identity(), true);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public static <T> vw5<T> never() {
        return dxd.onAssembly(b46.b);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static vw5<Integer> range(int start, int count) {
        if (count < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + count);
        }
        if (count == 0) {
            return empty();
        }
        if (count == 1) {
            return just(Integer.valueOf(start));
        }
        if (((long) start) + ((long) (count - 1)) <= 2147483647L) {
            return dxd.onAssembly(new j56(start, count));
        }
        throw new IllegalArgumentException("Integer overflow");
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static vw5<Long> rangeLong(long start, long count) {
        if (count < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + count);
        }
        if (count == 0) {
            return empty();
        }
        if (count == 1) {
            return just(Long.valueOf(start));
        }
        long j = (count - 1) + start;
        if (start <= 0 || j >= 0) {
            return dxd.onAssembly(new l56(start, count));
        }
        throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> oxe<Boolean> sequenceEqual(@iya p1d<? extends T> source1, @iya p1d<? extends T> source2) {
        return sequenceEqual(source1, source2, e3b.equalsPredicate(), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> switchOnNext(@iya p1d<? extends p1d<? extends T>> sources, int bufferSize) {
        return fromPublisher(sources).switchMap(io6.identity(), bufferSize);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> switchOnNextDelayError(@iya p1d<? extends p1d<? extends T>> sources) {
        return switchOnNextDelayError(sources, bufferSize());
    }

    private vw5<T> timeout0(long timeout, TimeUnit unit, p1d<? extends T> fallback, e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new i96(this, timeout, unit, scheduler, fallback));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public static vw5<Long> timer(long delay, @iya TimeUnit unit) {
        return timer(delay, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @en0(ym0.NONE)
    @iya
    public static <T> vw5<T> unsafeCreate(@iya p1d<T> onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        if (onSubscribe instanceof vw5) {
            throw new IllegalArgumentException("unsafeCreate(Flowable) should be upgraded");
        }
        return dxd.onAssembly(new d26(onSubscribe));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public static <T, D> vw5<T> using(@iya sqf<? extends D> resourceSupplier, @iya im6<? super D, ? extends p1d<? extends T>> sourceSupplier, @iya tu2<? super D> resourceCleanup) {
        return using(resourceSupplier, sourceSupplier, resourceCleanup, true);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T, R> vw5<R> zip(@iya Iterable<? extends p1d<? extends T>> sources, @iya im6<? super Object[], ? extends R> zipper) {
        Objects.requireNonNull(zipper, "zipper is null");
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new ka6(null, sources, zipper, bufferSize(), false));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T, R> vw5<R> zipArray(@iya im6<? super Object[], ? extends R> zipper, boolean delayError, int bufferSize, @iya p1d<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        Objects.requireNonNull(zipper, "zipper is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new ka6(sources, null, zipper, bufferSize, delayError));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <R> vw5<R> a(im6<? super T, ? extends p1d<? extends R>> mapper, int bufferSize, boolean delayError) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        if (!(this instanceof w3e)) {
            return dxd.onAssembly(new z76(this, mapper, bufferSize, delayError));
        }
        Object obj = ((w3e) this).get();
        return obj == null ? empty() : p66.scalarXMap(obj, mapper);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final oxe<Boolean> all(@iya tqc<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new ax5(this, predicate));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> ambWith(@iya p1d<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return ambArray(this, other);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final oxe<Boolean> any(@iya tqc<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new gx5(this, predicate));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final T blockingFirst() {
        m51 m51Var = new m51();
        subscribe((u76) m51Var);
        T tBlockingGet = m51Var.blockingGet();
        if (tBlockingGet != null) {
            return tBlockingGet;
        }
        throw new NoSuchElementException();
    }

    @en0(ym0.FULL)
    @o6e("none")
    public final void blockingForEach(@iya tu2<? super T> onNext) {
        blockingForEach(onNext, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final Iterable<T> blockingIterable() {
        return blockingIterable(bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final T blockingLast() {
        c61 c61Var = new c61();
        subscribe((u76) c61Var);
        T tBlockingGet = c61Var.blockingGet();
        if (tBlockingGet != null) {
            return tBlockingGet;
        }
        throw new NoSuchElementException();
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final Iterable<T> blockingLatest() {
        return new r51(this);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final Iterable<T> blockingMostRecent(@iya T initialItem) {
        Objects.requireNonNull(initialItem, "initialItem is null");
        return new t51(this, initialItem);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final Iterable<T> blockingNext() {
        return new v51(this);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final T blockingSingle() {
        return singleOrError().blockingGet();
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final Stream<T> blockingStream() {
        return blockingStream(bufferSize());
    }

    @en0(ym0.UNBOUNDED_IN)
    @o6e("none")
    public final void blockingSubscribe() {
        jx5.subscribe(this);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<List<T>> buffer(int count) {
        return buffer(count, count);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> cache() {
        return cacheWithInitialCapacity(16);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> cacheWithInitialCapacity(int initialCapacity) {
        e3b.verifyPositive(initialCapacity, "initialCapacity");
        return dxd.onAssembly(new vx5(this, initialCapacity));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <U> vw5<U> cast(@iya Class<U> cls) {
        Objects.requireNonNull(cls, "clazz is null");
        return (vw5<U>) map(io6.castFunction(cls));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <U> oxe<U> collect(@iya sqf<? extends U> initialItemSupplier, @iya az0<? super U, ? super T> collector) {
        Objects.requireNonNull(initialItemSupplier, "initialItemSupplier is null");
        Objects.requireNonNull(collector, "collector is null");
        return dxd.onAssembly(new zx5(this, initialItemSupplier, collector));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <U> oxe<U> collectInto(U initialItem, @iya az0<? super U, ? super T> collector) {
        Objects.requireNonNull(initialItem, "initialItem is null");
        return collect(io6.justSupplier(initialItem), collector);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <R> vw5<R> compose(@iya p96<? super T, ? extends R> composer) {
        Objects.requireNonNull(composer, "composer is null");
        return fromPublisher(composer.apply(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMap(@iya im6<? super T, ? extends p1d<? extends R>> mapper) {
        return concatMap(mapper, 2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final he2 concatMapCompletable(@iya im6<? super T, ? extends zh2> mapper) {
        return concatMapCompletable(mapper, 2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final he2 concatMapCompletableDelayError(@iya im6<? super T, ? extends zh2> mapper) {
        return concatMapCompletableDelayError(mapper, true, 2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapDelayError(@iya im6<? super T, ? extends p1d<? extends R>> mapper) {
        return concatMapDelayError(mapper, true, 2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapEager(@iya im6<? super T, ? extends p1d<? extends R>> mapper) {
        return concatMapEager(mapper, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapEagerDelayError(@iya im6<? super T, ? extends p1d<? extends R>> mapper, boolean tillTheEnd) {
        return concatMapEagerDelayError(mapper, tillTheEnd, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U> vw5<U> concatMapIterable(@iya im6<? super T, ? extends Iterable<? extends U>> mapper) {
        return concatMapIterable(mapper, 2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapMaybe(@iya im6<? super T, ? extends nw9<? extends R>> mapper) {
        return concatMapMaybe(mapper, 2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapMaybeDelayError(@iya im6<? super T, ? extends nw9<? extends R>> mapper) {
        return concatMapMaybeDelayError(mapper, true, 2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapSingle(@iya im6<? super T, ? extends n2f<? extends R>> mapper) {
        return concatMapSingle(mapper, 2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapSingleDelayError(@iya im6<? super T, ? extends n2f<? extends R>> mapper) {
        return concatMapSingleDelayError(mapper, true, 2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapStream(@iya im6<? super T, ? extends Stream<? extends R>> mapper) {
        return flatMapStream(mapper, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> concatWith(@iya p1d<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return concat(this, other);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final oxe<Boolean> contains(@iya Object item) {
        Objects.requireNonNull(item, "item is null");
        return any(io6.equalsWith(item));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final oxe<Long> count() {
        return dxd.onAssembly(new hz5(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <U> vw5<T> debounce(@iya im6<? super T, ? extends p1d<U>> debounceIndicator) {
        Objects.requireNonNull(debounceIndicator, "debounceIndicator is null");
        return dxd.onAssembly(new lz5(this, debounceIndicator));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> defaultIfEmpty(@iya T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return switchIfEmpty(just(defaultItem));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U> vw5<T> delay(@iya im6<? super T, ? extends p1d<U>> im6Var) {
        Objects.requireNonNull(im6Var, "itemDelayIndicator is null");
        return (vw5<T>) flatMap(v26.itemDelay(im6Var));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U> vw5<T> delaySubscription(@iya p1d<U> subscriptionIndicator) {
        Objects.requireNonNull(subscriptionIndicator, "subscriptionIndicator is null");
        return dxd.onAssembly(new tz5(this, subscriptionIndicator));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <R> vw5<R> dematerialize(@iya im6<? super T, oza<R>> selector) {
        Objects.requireNonNull(selector, "selector is null");
        return dxd.onAssembly(new vz5(this, selector));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> distinct() {
        return distinct(io6.identity(), io6.createHashSet());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> distinctUntilChanged() {
        return distinctUntilChanged(io6.identity());
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> doAfterNext(@iya tu2<? super T> onAfterNext) {
        Objects.requireNonNull(onAfterNext, "onAfterNext is null");
        return dxd.onAssembly(new d06(this, onAfterNext));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> doAfterTerminate(@iya k8 onAfterTerminate) {
        return doOnEach(io6.emptyConsumer(), io6.emptyConsumer(), io6.c, onAfterTerminate);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> doFinally(@iya k8 onFinally) {
        Objects.requireNonNull(onFinally, "onFinally is null");
        return dxd.onAssembly(new f06(this, onFinally));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> doOnCancel(@iya k8 onCancel) {
        return doOnLifecycle(io6.emptyConsumer(), io6.g, onCancel);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> doOnComplete(@iya k8 onComplete) {
        return doOnEach(io6.emptyConsumer(), io6.emptyConsumer(), onComplete, io6.c);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> doOnError(@iya tu2<? super Throwable> onError) {
        tu2<? super T> tu2VarEmptyConsumer = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return doOnEach(tu2VarEmptyConsumer, onError, k8Var, k8Var);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> doOnLifecycle(@iya tu2<? super vof> onSubscribe, @iya o79 onRequest, @iya k8 onCancel) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        Objects.requireNonNull(onRequest, "onRequest is null");
        Objects.requireNonNull(onCancel, "onCancel is null");
        return dxd.onAssembly(new j06(this, onSubscribe, onRequest, onCancel));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> doOnNext(@iya tu2<? super T> onNext) {
        tu2<? super Throwable> tu2VarEmptyConsumer = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return doOnEach(onNext, tu2VarEmptyConsumer, k8Var, k8Var);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> doOnRequest(@iya o79 onRequest) {
        return doOnLifecycle(io6.emptyConsumer(), onRequest, io6.c);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> doOnSubscribe(@iya tu2<? super vof> onSubscribe) {
        return doOnLifecycle(onSubscribe, io6.g, io6.c);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> doOnTerminate(@iya k8 onTerminate) {
        return doOnEach(io6.emptyConsumer(), io6.actionConsumer(onTerminate), onTerminate, io6.c);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final fr9<T> elementAt(long index) {
        if (index >= 0) {
            return dxd.onAssembly(new n06(this, index));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + index);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final oxe<T> elementAtOrError(long index) {
        if (index >= 0) {
            return dxd.onAssembly(new q06(this, index, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + index);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> filter(@iya tqc<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new y06(this, predicate));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final oxe<T> first(@iya T defaultItem) {
        return elementAt(0L, defaultItem);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final fr9<T> firstElement() {
        return elementAt(0L);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final oxe<T> firstOrError() {
        return elementAtOrError(0L);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final CompletionStage<T> firstOrErrorStage() {
        return (CompletionStage) subscribeWith(new z06(false, null));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final CompletionStage<T> firstStage(@h1b T defaultItem) {
        return (CompletionStage) subscribeWith(new z06(true, defaultItem));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> flatMap(@iya im6<? super T, ? extends p1d<? extends R>> mapper) {
        return flatMap((im6) mapper, false, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final he2 flatMapCompletable(@iya im6<? super T, ? extends zh2> mapper) {
        return flatMapCompletable(mapper, false, Integer.MAX_VALUE);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U> vw5<U> flatMapIterable(@iya im6<? super T, ? extends Iterable<? extends U>> mapper) {
        return flatMapIterable(mapper, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <R> vw5<R> flatMapMaybe(@iya im6<? super T, ? extends nw9<? extends R>> mapper) {
        return flatMapMaybe(mapper, false, Integer.MAX_VALUE);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <R> vw5<R> flatMapSingle(@iya im6<? super T, ? extends n2f<? extends R>> mapper) {
        return flatMapSingle(mapper, false, Integer.MAX_VALUE);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> flatMapStream(@iya im6<? super T, ? extends Stream<? extends R>> mapper) {
        return flatMapStream(mapper, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.NONE)
    @iya
    public final o84 forEach(@iya tu2<? super T> onNext) {
        return subscribe(onNext);
    }

    @zv1
    @o6e("none")
    @en0(ym0.NONE)
    @iya
    public final o84 forEachWhile(@iya tqc<? super T> onNext) {
        return forEachWhile(onNext, io6.f, io6.c);
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <K> vw5<ez6<K, T>> groupBy(@iya im6<? super T, ? extends K> im6Var) {
        return (vw5<ez6<K, T>>) groupBy(im6Var, io6.identity(), false, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <TRight, TLeftEnd, TRightEnd, R> vw5<R> groupJoin(@iya p1d<? extends TRight> other, @iya im6<? super T, ? extends p1d<TLeftEnd>> leftEnd, @iya im6<? super TRight, ? extends p1d<TRightEnd>> rightEnd, @iya ez0<? super T, ? super vw5<TRight>, ? extends R> resultSelector) {
        Objects.requireNonNull(other, "other is null");
        Objects.requireNonNull(leftEnd, "leftEnd is null");
        Objects.requireNonNull(rightEnd, "rightEnd is null");
        Objects.requireNonNull(resultSelector, "resultSelector is null");
        return dxd.onAssembly(new n26(this, other, leftEnd, rightEnd, resultSelector));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> hide() {
        return dxd.onAssembly(new p26(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final he2 ignoreElements() {
        return dxd.onAssembly(new t26(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final oxe<Boolean> isEmpty() {
        return all(io6.alwaysFalse());
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <TRight, TLeftEnd, TRightEnd, R> vw5<R> join(@iya p1d<? extends TRight> other, @iya im6<? super T, ? extends p1d<TLeftEnd>> leftEnd, @iya im6<? super TRight, ? extends p1d<TRightEnd>> rightEnd, @iya ez0<? super T, ? super TRight, ? extends R> resultSelector) {
        Objects.requireNonNull(other, "other is null");
        Objects.requireNonNull(leftEnd, "leftEnd is null");
        Objects.requireNonNull(rightEnd, "rightEnd is null");
        Objects.requireNonNull(resultSelector, "resultSelector is null");
        return dxd.onAssembly(new b36(this, other, leftEnd, rightEnd, resultSelector));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final oxe<T> last(@iya T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return dxd.onAssembly(new h36(this, defaultItem));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final fr9<T> lastElement() {
        return dxd.onAssembly(new f36(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final oxe<T> lastOrError() {
        return dxd.onAssembly(new h36(this, null));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final CompletionStage<T> lastOrErrorStage() {
        return (CompletionStage) subscribeWith(new i36(false, null));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final CompletionStage<T> lastStage(@h1b T defaultItem) {
        return (CompletionStage) subscribeWith(new i36(true, defaultItem));
    }

    @zv1
    @o6e("none")
    @en0(ym0.SPECIAL)
    @iya
    public final <R> vw5<R> lift(@iya y46<? extends R, ? super T> lifter) {
        Objects.requireNonNull(lifter, "lifter is null");
        return dxd.onAssembly(new j36(this, lifter));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <R> vw5<R> map(@iya im6<? super T, ? extends R> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new n36(this, mapper));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> mapOptional(@iya im6<? super T, Optional<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new q36(this, mapper));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<oza<T>> materialize() {
        return dxd.onAssembly(new u36(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> mergeWith(@iya p1d<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return merge(this, other);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> observeOn(@iya e6e scheduler) {
        return observeOn(scheduler, false, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <U> vw5<U> ofType(@iya Class<U> clazz) {
        Objects.requireNonNull(clazz, "clazz is null");
        return filter(io6.isInstanceOf(clazz)).cast(clazz);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final vw5<T> onBackpressureBuffer() {
        return onBackpressureBuffer(bufferSize(), false, true);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final vw5<T> onBackpressureDrop() {
        return dxd.onAssembly(new k46(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final vw5<T> onBackpressureLatest() {
        return dxd.onAssembly(new o46(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final vw5<T> onBackpressureReduce(@iya ez0<T, T, T> reducer) {
        Objects.requireNonNull(reducer, "reducer is null");
        return dxd.onAssembly(new p46(this, reducer));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> onErrorComplete() {
        return onErrorComplete(io6.alwaysTrue());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> onErrorResumeNext(@iya im6<? super Throwable, ? extends p1d<? extends T>> fallbackSupplier) {
        Objects.requireNonNull(fallbackSupplier, "fallbackSupplier is null");
        return dxd.onAssembly(new t46(this, fallbackSupplier));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> onErrorResumeWith(@iya p1d<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return onErrorResumeNext(io6.justFunction(fallback));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> onErrorReturn(@iya im6<? super Throwable, ? extends T> itemSupplier) {
        Objects.requireNonNull(itemSupplier, "itemSupplier is null");
        return dxd.onAssembly(new v46(this, itemSupplier));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> onErrorReturnItem(@iya T item) {
        Objects.requireNonNull(item, "item is null");
        return onErrorReturn(io6.justFunction(item));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> onTerminateDetach() {
        return dxd.onAssembly(new xz5(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final lxb<T> parallel() {
        return lxb.from(this);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final or2<T> publish() {
        return publish(bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> rebatchRequests(int n) {
        return observeOn(yj7.c, true, n);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final fr9<T> reduce(@iya ez0<T, T, T> reducer) {
        Objects.requireNonNull(reducer, "reducer is null");
        return dxd.onAssembly(new p56(this, reducer));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <R> oxe<R> reduceWith(@iya sqf<R> seedSupplier, @iya ez0<R, ? super T, R> reducer) {
        Objects.requireNonNull(seedSupplier, "seedSupplier is null");
        Objects.requireNonNull(reducer, "reducer is null");
        return dxd.onAssembly(new s56(this, seedSupplier, reducer));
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
        Objects.requireNonNull(stop, "stop is null");
        return dxd.onAssembly(new z56(this, stop));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> repeatWhen(@iya im6<? super vw5<Object>, ? extends p1d<?>> handler) {
        Objects.requireNonNull(handler, "handler is null");
        return dxd.onAssembly(new b66(this, handler));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final or2<T> replay() {
        return d66.createFrom(this);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> retry() {
        return retry(Long.MAX_VALUE, io6.alwaysTrue());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> retryUntil(@iya j91 stop) {
        Objects.requireNonNull(stop, "stop is null");
        return retry(Long.MAX_VALUE, io6.predicateReverseFor(stop));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> retryWhen(@iya im6<? super vw5<Throwable>, ? extends p1d<?>> handler) {
        Objects.requireNonNull(handler, "handler is null");
        return dxd.onAssembly(new j66(this, handler));
    }

    @en0(ym0.PASS_THROUGH)
    @o6e("none")
    public final void safeSubscribe(@iya oof<? super T> subscriber) {
        Objects.requireNonNull(subscriber, "subscriber is null");
        if (subscriber instanceof q2e) {
            subscribe((u76) subscriber);
        } else {
            subscribe((u76) new q2e(subscriber));
        }
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> sample(long period, @iya TimeUnit unit) {
        return sample(period, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> scan(@iya ez0<T, T, T> accumulator) {
        Objects.requireNonNull(accumulator, "accumulator is null");
        return dxd.onAssembly(new r66(this, accumulator));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> scanWith(@iya sqf<R> seedSupplier, @iya ez0<R, ? super T, R> accumulator) {
        Objects.requireNonNull(seedSupplier, "seedSupplier is null");
        Objects.requireNonNull(accumulator, "accumulator is null");
        return dxd.onAssembly(new t66(this, seedSupplier, accumulator));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> serialize() {
        return dxd.onAssembly(new y66(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> share() {
        return publish().refCount();
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final oxe<T> single(@iya T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return dxd.onAssembly(new f76(this, defaultItem));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final fr9<T> singleElement() {
        return dxd.onAssembly(new d76(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final oxe<T> singleOrError() {
        return dxd.onAssembly(new f76(this, null));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final CompletionStage<T> singleOrErrorStage() {
        return (CompletionStage) subscribeWith(new g76(false, null));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final CompletionStage<T> singleStage(@h1b T defaultItem) {
        return (CompletionStage) subscribeWith(new g76(true, defaultItem));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> skip(long count) {
        if (count >= 0) {
            return count == 0 ? dxd.onAssembly(this) : dxd.onAssembly(new i76(this, count));
        }
        throw new IllegalArgumentException("count >= 0 expected but it was " + count);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> skipLast(int count) {
        if (count >= 0) {
            return count == 0 ? dxd.onAssembly(this) : dxd.onAssembly(new k76(this, count));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + count);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U> vw5<T> skipUntil(@iya p1d<U> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new o76(this, other));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> skipWhile(@iya tqc<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new q76(this, predicate));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> sorted() {
        return toList().toFlowable().map(io6.listSorter(io6.naturalComparator())).flatMapIterable(io6.identity());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> startWith(@iya zh2 other) {
        Objects.requireNonNull(other, "other is null");
        return concat(he2.wrap(other).toFlowable(), this);
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public final vw5<T> startWithArray(@iya T... items) {
        vw5 vw5VarFromArray = fromArray(items);
        return vw5VarFromArray == empty() ? dxd.onAssembly(this) : concatArray(vw5VarFromArray, this);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> startWithItem(@iya T item) {
        Objects.requireNonNull(item, "item is null");
        return concatArray(just(item), this);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> startWithIterable(@iya Iterable<? extends T> items) {
        return concatArray(fromIterable(items), this);
    }

    @en0(ym0.UNBOUNDED_IN)
    @iya
    @o6e("none")
    public final o84 subscribe() {
        return subscribe(io6.emptyConsumer(), io6.f, io6.c);
    }

    public abstract void subscribeActual(@iya oof<? super T> subscriber);

    @zv1
    @o6e("custom")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> subscribeOn(@iya e6e scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return subscribeOn(scheduler, !(this instanceof jz5));
    }

    @zv1
    @o6e("none")
    @en0(ym0.SPECIAL)
    @iya
    public final <E extends oof<? super T>> E subscribeWith(E subscriber) {
        subscribe(subscriber);
        return subscriber;
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> switchIfEmpty(@iya p1d<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new x76(this, other));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> switchMap(@iya im6<? super T, ? extends p1d<? extends R>> mapper) {
        return switchMap(mapper, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final he2 switchMapCompletable(@iya im6<? super T, ? extends zh2> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new b86(this, mapper, false));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final he2 switchMapCompletableDelayError(@iya im6<? super T, ? extends zh2> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new b86(this, mapper, true));
    }

    @zv1
    @o6e("none")
    @en0(ym0.SPECIAL)
    @iya
    public final <R> vw5<R> switchMapDelayError(@iya im6<? super T, ? extends p1d<? extends R>> mapper) {
        return switchMapDelayError(mapper, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <R> vw5<R> switchMapMaybe(@iya im6<? super T, ? extends nw9<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new e86(this, mapper, false));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <R> vw5<R> switchMapMaybeDelayError(@iya im6<? super T, ? extends nw9<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new e86(this, mapper, true));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <R> vw5<R> switchMapSingle(@iya im6<? super T, ? extends n2f<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new h86(this, mapper, false));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <R> vw5<R> switchMapSingleDelayError(@iya im6<? super T, ? extends n2f<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new h86(this, mapper, true));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> take(long count) {
        if (count >= 0) {
            return dxd.onAssembly(new k86(this, count));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + count);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> takeLast(int count) {
        if (count >= 0) {
            if (count == 0) {
                return dxd.onAssembly(new r26(this));
            }
            return count == 1 ? dxd.onAssembly(new o86(this)) : dxd.onAssembly(new m86(this, count));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + count);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> takeUntil(@iya tqc<? super T> stopPredicate) {
        Objects.requireNonNull(stopPredicate, "stopPredicate is null");
        return dxd.onAssembly(new w86(this, stopPredicate));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> takeWhile(@iya tqc<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new y86(this, predicate));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final k0g<T> test() {
        k0g<T> k0gVar = new k0g<>();
        subscribe((u76) k0gVar);
        return k0gVar;
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> throttleFirst(long windowDuration, @iya TimeUnit unit) {
        return throttleFirst(windowDuration, unit, u6e.computation());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> throttleLast(long intervalDuration, @iya TimeUnit unit) {
        return sample(intervalDuration, unit);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> throttleLatest(long timeout, @iya TimeUnit unit) {
        return throttleLatest(timeout, unit, u6e.computation(), false);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> throttleWithTimeout(long timeout, @iya TimeUnit unit) {
        return debounce(timeout, unit);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<bcg<T>> timeInterval() {
        return timeInterval(TimeUnit.MILLISECONDS, u6e.computation());
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <V> vw5<T> timeout(@iya im6<? super T, ? extends p1d<V>> itemTimeoutIndicator) {
        return timeout0(null, itemTimeoutIndicator, null);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<bcg<T>> timestamp() {
        return timestamp(TimeUnit.MILLISECONDS, u6e.computation());
    }

    @zv1
    @o6e("none")
    @en0(ym0.SPECIAL)
    public final <R> R to(@iya cz5<T, ? extends R> converter) {
        Objects.requireNonNull(converter, "converter is null");
        return converter.apply(this);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final Future<T> toFuture() {
        return (Future) subscribeWith(new hp6());
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final oxe<List<T>> toList() {
        return dxd.onAssembly(new o96(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <K> oxe<Map<K, T>> toMap(@iya im6<? super T, ? extends K> im6Var) {
        Objects.requireNonNull(im6Var, "keySelector is null");
        return (oxe<Map<K, T>>) collect(g57.asSupplier(), io6.toMapKeySelector(im6Var));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <K> oxe<Map<K, Collection<T>>> toMultimap(@iya im6<? super T, ? extends K> im6Var) {
        return (oxe<Map<K, Collection<T>>>) toMultimap(im6Var, io6.identity(), g57.asSupplier(), q60.asFunction());
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final c4b<T> toObservable() {
        return dxd.onAssembly(new b9b(this));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final oxe<List<T>> toSortedList() {
        return toSortedList(io6.naturalComparator());
    }

    @zv1
    @o6e("custom")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> unsubscribeOn(@iya e6e scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new s96(this, scheduler));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<vw5<T>> window(long count) {
        return window(count, count, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <U, R> vw5<R> withLatestFrom(@iya p1d<? extends U> other, @iya ez0<? super T, ? super U, ? extends R> combiner) {
        Objects.requireNonNull(other, "other is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return dxd.onAssembly(new ga6(this, combiner, other));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U, R> vw5<R> zipWith(@iya Iterable<U> other, @iya ez0<? super T, ? super U, ? extends R> zipper) {
        Objects.requireNonNull(other, "other is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return dxd.onAssembly(new ma6(this, other, zipper));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T, R> vw5<R> combineLatest(@iya Iterable<? extends p1d<? extends T>> sources, @iya im6<? super Object[], ? extends R> combiner, int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        Objects.requireNonNull(combiner, "combiner is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new dy5((Iterable) sources, (im6) combiner, bufferSize, false));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T, R> vw5<R> combineLatestArray(@iya p1d<? extends T>[] sources, @iya im6<? super Object[], ? extends R> combiner, int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        Objects.requireNonNull(combiner, "combiner is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new dy5((p1d[]) sources, (im6) combiner, bufferSize, false));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T, R> vw5<R> combineLatestArrayDelayError(@iya p1d<? extends T>[] sources, @iya im6<? super Object[], ? extends R> combiner, int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        Objects.requireNonNull(combiner, "combiner is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return sources.length == 0 ? empty() : dxd.onAssembly(new dy5((p1d[]) sources, (im6) combiner, bufferSize, true));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T, R> vw5<R> combineLatestDelayError(@iya Iterable<? extends p1d<? extends T>> sources, @iya im6<? super Object[], ? extends R> combiner, int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        Objects.requireNonNull(combiner, "combiner is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new dy5((Iterable) sources, (im6) combiner, bufferSize, true));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatArrayEager(int maxConcurrency, int prefetch, @iya p1d<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new ly5(new s16(sources), io6.identity(), maxConcurrency, prefetch, yw4.IMMEDIATE));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatArrayEagerDelayError(int maxConcurrency, int prefetch, @iya p1d<? extends T>... sources) {
        return fromArray(sources).concatMapEagerDelayError(io6.identity(), true, maxConcurrency, prefetch);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEager(@iya Iterable<? extends p1d<? extends T>> sources, int maxConcurrency, int prefetch) {
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new ly5(new a26(sources), io6.identity(), maxConcurrency, prefetch, yw4.BOUNDARY));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEagerDelayError(@iya Iterable<? extends p1d<? extends T>> sources, int maxConcurrency, int prefetch) {
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new ly5(new a26(sources), io6.identity(), maxConcurrency, prefetch, yw4.END));
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public static vw5<Long> interval(long initialDelay, long period, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new x26(Math.max(0L, initialDelay), Math.max(0L, period), unit, scheduler));
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public static vw5<Long> intervalRange(long start, long count, long initialDelay, long period, @iya TimeUnit unit, @iya e6e scheduler) {
        if (count < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + count);
        }
        if (count == 0) {
            return empty().delay(initialDelay, unit, scheduler);
        }
        long j = start + (count - 1);
        if (start > 0 && j < 0) {
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new z26(start, j, Math.max(0L, initialDelay), Math.max(0L, period), unit, scheduler));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya Iterable<? extends p1d<? extends T>> sources) {
        return fromIterable(sources).flatMap(io6.identity());
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeArray(@iya p1d<? extends T>... sources) {
        return fromArray(sources).flatMap(io6.identity(), sources.length);
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeArrayDelayError(@iya p1d<? extends T>... sources) {
        return fromArray(sources).flatMap(io6.identity(), true, sources.length);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya Iterable<? extends p1d<? extends T>> sources, int maxConcurrency, int bufferSize) {
        return fromIterable(sources).flatMap(io6.identity(), true, maxConcurrency, bufferSize);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> oxe<Boolean> sequenceEqual(@iya p1d<? extends T> source1, @iya p1d<? extends T> source2, @iya hz0<? super T, ? super T> isEqual) {
        return sequenceEqual(source1, source2, isEqual, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> switchOnNext(@iya p1d<? extends p1d<? extends T>> sources) {
        return fromPublisher(sources).switchMap(io6.identity());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> switchOnNextDelayError(@iya p1d<? extends p1d<? extends T>> sources, int prefetch) {
        return fromPublisher(sources).switchMapDelayError(io6.identity(), prefetch);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public static vw5<Long> timer(long delay, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new k96(Math.max(0L, delay), unit, scheduler));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public static <T, D> vw5<T> using(@iya sqf<? extends D> resourceSupplier, @iya im6<? super D, ? extends p1d<? extends T>> sourceSupplier, @iya tu2<? super D> resourceCleanup, boolean eager) {
        Objects.requireNonNull(resourceSupplier, "resourceSupplier is null");
        Objects.requireNonNull(sourceSupplier, "sourceSupplier is null");
        Objects.requireNonNull(resourceCleanup, "resourceCleanup is null");
        return dxd.onAssembly(new u96(resourceSupplier, sourceSupplier, resourceCleanup, eager));
    }

    @en0(ym0.FULL)
    @o6e("none")
    public final void blockingForEach(@iya tu2<? super T> onNext, int bufferSize) {
        Objects.requireNonNull(onNext, "onNext is null");
        Iterator<T> it = blockingIterable(bufferSize).iterator();
        while (it.hasNext()) {
            try {
                onNext.accept(it.next());
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                ((o84) it).dispose();
                throw bz4.wrapOrThrow(th);
            }
        }
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final Iterable<T> blockingIterable(int bufferSize) {
        e3b.verifyPositive(bufferSize, "bufferSize");
        return new p51(this, bufferSize);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final T blockingSingle(@iya T defaultItem) {
        return single(defaultItem).blockingGet();
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final Stream<T> blockingStream(int prefetch) {
        Iterator<T> it = blockingIterable(prefetch).iterator();
        Stream stream = StreamSupport.stream(Spliterators.spliteratorUnknownSize(it, 0), false);
        o84 o84Var = (o84) it;
        o84Var.getClass();
        return (Stream) stream.onClose(new sw5(o84Var));
    }

    @en0(ym0.UNBOUNDED_IN)
    @o6e("none")
    public final void blockingSubscribe(@iya tu2<? super T> onNext) {
        jx5.subscribe(this, onNext, io6.f, io6.c);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<List<T>> buffer(int i, int i2) {
        return (vw5<List<T>>) buffer(i, i2, q60.asSupplier());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMap(@iya im6<? super T, ? extends p1d<? extends R>> mapper, int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(prefetch, "prefetch");
        if (!(this instanceof w3e)) {
            return dxd.onAssembly(new hy5(this, mapper, prefetch, yw4.IMMEDIATE));
        }
        Object obj = ((w3e) this).get();
        return obj == null ? empty() : p66.scalarXMap(obj, mapper);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final he2 concatMapCompletable(@iya im6<? super T, ? extends zh2> mapper, int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new jy5(this, mapper, yw4.IMMEDIATE, prefetch));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final he2 concatMapCompletableDelayError(@iya im6<? super T, ? extends zh2> mapper, boolean tillTheEnd) {
        return concatMapCompletableDelayError(mapper, tillTheEnd, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapDelayError(@iya im6<? super T, ? extends p1d<? extends R>> mapper, boolean tillTheEnd, int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(prefetch, "prefetch");
        if (!(this instanceof w3e)) {
            return dxd.onAssembly(new hy5(this, mapper, prefetch, tillTheEnd ? yw4.END : yw4.BOUNDARY));
        }
        Object obj = ((w3e) this).get();
        return obj == null ? empty() : p66.scalarXMap(obj, mapper);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapEager(@iya im6<? super T, ? extends p1d<? extends R>> mapper, int maxConcurrency, int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new ly5(this, mapper, maxConcurrency, prefetch, yw4.IMMEDIATE));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapEagerDelayError(@iya im6<? super T, ? extends p1d<? extends R>> mapper, boolean tillTheEnd, int maxConcurrency, int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new ly5(this, mapper, maxConcurrency, prefetch, tillTheEnd ? yw4.END : yw4.BOUNDARY));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U> vw5<U> concatMapIterable(@iya im6<? super T, ? extends Iterable<? extends U>> mapper, int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new p16(this, mapper, prefetch));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapMaybe(@iya im6<? super T, ? extends nw9<? extends R>> mapper, int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new py5(this, mapper, yw4.IMMEDIATE, prefetch));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapMaybeDelayError(@iya im6<? super T, ? extends nw9<? extends R>> mapper, boolean tillTheEnd) {
        return concatMapMaybeDelayError(mapper, tillTheEnd, 2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapSingle(@iya im6<? super T, ? extends n2f<? extends R>> mapper, int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new uy5(this, mapper, yw4.IMMEDIATE, prefetch));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapSingleDelayError(@iya im6<? super T, ? extends n2f<? extends R>> mapper, boolean tillTheEnd) {
        return concatMapSingleDelayError(mapper, tillTheEnd, 2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapStream(@iya im6<? super T, ? extends Stream<? extends R>> mapper, int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new n16(this, mapper, prefetch));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <K> vw5<T> distinct(@iya im6<? super T, K> keySelector) {
        return distinct(keySelector, io6.createHashSet());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <K> vw5<T> distinctUntilChanged(@iya im6<? super T, K> keySelector) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        return dxd.onAssembly(new b06(this, keySelector, e3b.equalsPredicate()));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> flatMap(@iya im6<? super T, ? extends p1d<? extends R>> mapper, boolean delayErrors) {
        return flatMap(mapper, delayErrors, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final he2 flatMapCompletable(@iya im6<? super T, ? extends zh2> mapper, boolean delayErrors, int maxConcurrency) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        return dxd.onAssembly(new f16(this, mapper, delayErrors, maxConcurrency));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U> vw5<U> flatMapIterable(@iya im6<? super T, ? extends Iterable<? extends U>> mapper, int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new p16(this, mapper, bufferSize));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <R> vw5<R> flatMapMaybe(@iya im6<? super T, ? extends nw9<? extends R>> mapper, boolean delayErrors, int maxConcurrency) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        return dxd.onAssembly(new h16(this, mapper, delayErrors, maxConcurrency));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <R> vw5<R> flatMapSingle(@iya im6<? super T, ? extends n2f<? extends R>> mapper, boolean delayErrors, int maxConcurrency) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        return dxd.onAssembly(new l16(this, mapper, delayErrors, maxConcurrency));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> flatMapStream(@iya im6<? super T, ? extends Stream<? extends R>> mapper, int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new n16(this, mapper, prefetch));
    }

    @zv1
    @o6e("none")
    @en0(ym0.NONE)
    @iya
    public final o84 forEachWhile(@iya tqc<? super T> onNext, @iya tu2<? super Throwable> onError) {
        return forEachWhile(onNext, onError, io6.c);
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <K> vw5<ez6<K, T>> groupBy(@iya im6<? super T, ? extends K> im6Var, boolean z) {
        return (vw5<ez6<K, T>>) groupBy(im6Var, io6.identity(), z, bufferSize());
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> observeOn(@iya e6e scheduler, boolean delayError) {
        return observeOn(scheduler, delayError, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final vw5<T> onBackpressureBuffer(boolean delayError) {
        return onBackpressureBuffer(bufferSize(), delayError, true);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final vw5<T> onBackpressureDrop(@iya tu2<? super T> onDrop) {
        Objects.requireNonNull(onDrop, "onDrop is null");
        return dxd.onAssembly(new k46(this, onDrop));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> onErrorComplete(@iya tqc<? super Throwable> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new r46(this, predicate));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final lxb<T> parallel(int parallelism) {
        return lxb.from(this, parallelism);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> publish(@iya im6<? super vw5<T>, ? extends p1d<R>> selector) {
        return publish(selector, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> repeat(long times) {
        if (times >= 0) {
            return times == 0 ? empty() : dxd.onAssembly(new x56(this, times));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + times);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> replay(@iya im6<? super vw5<T>, ? extends p1d<R>> selector) {
        Objects.requireNonNull(selector, "selector is null");
        return d66.multicastSelector(v26.replaySupplier(this), selector);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> retry(@iya hz0<? super Integer, ? super Throwable> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new f66(this, predicate));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> sample(long period, @iya TimeUnit unit, boolean emitLast) {
        return sample(period, unit, u6e.computation(), emitLast);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> sorted(@iya Comparator<? super T> comparator) {
        Objects.requireNonNull(comparator, "comparator is null");
        return toList().toFlowable().map(io6.listSorter(comparator)).flatMapIterable(io6.identity());
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final o84 subscribe(@iya tu2<? super T> onNext) {
        return subscribe(onNext, io6.f, io6.c);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> switchMap(@iya im6<? super T, ? extends p1d<? extends R>> mapper, int bufferSize) {
        return a(mapper, bufferSize, false);
    }

    @zv1
    @o6e("none")
    @en0(ym0.SPECIAL)
    @iya
    public final <R> vw5<R> switchMapDelayError(@iya im6<? super T, ? extends p1d<? extends R>> mapper, int bufferSize) {
        return a(mapper, bufferSize, true);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> throttleFirst(long skipDuration, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new a96(this, skipDuration, unit, scheduler));
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> throttleLast(long intervalDuration, @iya TimeUnit unit, @iya e6e scheduler) {
        return sample(intervalDuration, unit, scheduler);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> throttleLatest(long timeout, @iya TimeUnit unit, boolean emitLast) {
        return throttleLatest(timeout, unit, u6e.computation(), emitLast);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> throttleWithTimeout(long timeout, @iya TimeUnit unit, @iya e6e scheduler) {
        return debounce(timeout, unit, scheduler);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<bcg<T>> timeInterval(@iya e6e scheduler) {
        return timeInterval(TimeUnit.MILLISECONDS, scheduler);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <V> vw5<T> timeout(@iya im6<? super T, ? extends p1d<V>> itemTimeoutIndicator, @iya p1d<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return timeout0(null, itemTimeoutIndicator, fallback);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<bcg<T>> timestamp(@iya e6e scheduler) {
        return timestamp(TimeUnit.MILLISECONDS, scheduler);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final oxe<List<T>> toList(int capacityHint) {
        e3b.verifyPositive(capacityHint, "capacityHint");
        return dxd.onAssembly(new o96(this, io6.createArrayList(capacityHint)));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final oxe<List<T>> toSortedList(@iya Comparator<? super T> comparator) {
        Objects.requireNonNull(comparator, "comparator is null");
        return (oxe<List<T>>) toList().map(io6.listSorter(comparator));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<vw5<T>> window(long count, long skip) {
        return window(count, skip, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya p1d<? extends p1d<? extends T>> sources) {
        return concat(sources, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatDelayError(@iya p1d<? extends p1d<? extends T>> sources) {
        return concatDelayError(sources, bufferSize(), true);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public static <T> vw5<T> error(@iya Throwable throwable) {
        Objects.requireNonNull(throwable, "throwable is null");
        return error((sqf<? extends Throwable>) io6.justSupplier(throwable));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> fromFuture(@iya Future<? extends T> future, long timeout, @iya TimeUnit unit) {
        Objects.requireNonNull(future, "future is null");
        Objects.requireNonNull(unit, "unit is null");
        return dxd.onAssembly(new x16(future, timeout, unit));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> just(T item1, T item2) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        return fromArray(item1, item2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya Iterable<? extends p1d<? extends T>> sources, int maxConcurrency) {
        return fromIterable(sources).flatMap(io6.identity(), maxConcurrency);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya Iterable<? extends p1d<? extends T>> sources, int maxConcurrency) {
        return fromIterable(sources).flatMap(io6.identity(), true, maxConcurrency);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> oxe<Boolean> sequenceEqual(@iya p1d<? extends T> source1, @iya p1d<? extends T> source2, @iya hz0<? super T, ? super T> isEqual, int bufferSize) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(isEqual, "isEqual is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new x66(source1, source2, isEqual, bufferSize));
    }

    @en0(ym0.FULL)
    @o6e("none")
    public final void blockingSubscribe(@iya tu2<? super T> onNext, int bufferSize) {
        jx5.subscribe(this, onNext, io6.f, io6.c, bufferSize);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U extends Collection<? super T>> vw5<U> buffer(int count, int skip, @iya sqf<U> bufferSupplier) {
        e3b.verifyPositive(count, "count");
        e3b.verifyPositive(skip, RadialViewGroup.D1);
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        return dxd.onAssembly(new mx5(this, count, skip, bufferSupplier));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final he2 concatMapCompletableDelayError(@iya im6<? super T, ? extends zh2> mapper, boolean tillTheEnd, int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new jy5(this, mapper, tillTheEnd ? yw4.END : yw4.BOUNDARY, prefetch));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapMaybeDelayError(@iya im6<? super T, ? extends nw9<? extends R>> mapper, boolean tillTheEnd, int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new py5(this, mapper, tillTheEnd ? yw4.END : yw4.BOUNDARY, prefetch));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapSingleDelayError(@iya im6<? super T, ? extends n2f<? extends R>> mapper, boolean tillTheEnd, int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new uy5(this, mapper, tillTheEnd ? yw4.END : yw4.BOUNDARY, prefetch));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> concatWith(@iya n2f<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new bz5(this, other));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> debounce(long timeout, @iya TimeUnit unit) {
        return debounce(timeout, unit, u6e.computation());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> delay(long time, @iya TimeUnit unit) {
        return delay(time, unit, u6e.computation(), false);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> delaySubscription(long time, @iya TimeUnit unit) {
        return delaySubscription(time, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <K> vw5<T> distinct(@iya im6<? super T, K> keySelector, @iya sqf<? extends Collection<? super K>> collectionSupplier) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        Objects.requireNonNull(collectionSupplier, "collectionSupplier is null");
        return dxd.onAssembly(new zz5(this, keySelector, collectionSupplier));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final oxe<T> elementAt(long index, @iya T defaultItem) {
        if (index >= 0) {
            Objects.requireNonNull(defaultItem, "defaultItem is null");
            return dxd.onAssembly(new q06(this, index, defaultItem));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + index);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> flatMap(@iya im6<? super T, ? extends p1d<? extends R>> mapper, int maxConcurrency) {
        return flatMap((im6) mapper, false, maxConcurrency, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.NONE)
    @iya
    public final o84 forEachWhile(@iya tqc<? super T> onNext, @iya tu2<? super Throwable> onError, @iya k8 onComplete) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        ae6 ae6Var = new ae6(onNext, onError, onComplete);
        subscribe((u76) ae6Var);
        return ae6Var;
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <K, V> vw5<ez6<K, V>> groupBy(@iya im6<? super T, ? extends K> keySelector, @iya im6<? super T, ? extends V> valueSelector) {
        return groupBy(keySelector, valueSelector, false, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> mergeWith(@iya n2f<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new a46(this, other));
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> observeOn(@iya e6e scheduler, boolean delayError, int bufferSize) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new e46(this, scheduler, delayError, bufferSize));
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> onBackpressureBuffer(int capacity) {
        return onBackpressureBuffer(capacity, false, false);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <R> vw5<R> onBackpressureReduce(@iya sqf<R> supplier, @iya ez0<R, ? super T, R> reducer) {
        Objects.requireNonNull(supplier, "supplier is null");
        Objects.requireNonNull(reducer, "reducer is null");
        return dxd.onAssembly(new q46(this, supplier, reducer));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final lxb<T> parallel(int parallelism, int prefetch) {
        return lxb.from(this, parallelism, prefetch);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> publish(@iya im6<? super vw5<T>, ? extends p1d<? extends R>> selector, int prefetch) {
        Objects.requireNonNull(selector, "selector is null");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new h56(this, selector, prefetch, false));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <R> oxe<R> reduce(R seed, @iya ez0<R, ? super T, R> reducer) {
        Objects.requireNonNull(seed, "seed is null");
        Objects.requireNonNull(reducer, "reducer is null");
        return dxd.onAssembly(new r56(this, seed, reducer));
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> sample(long period, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new n66(this, period, unit, scheduler, false));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> scan(R initialValue, @iya ez0<R, ? super T, R> accumulator) {
        Objects.requireNonNull(initialValue, "initialValue is null");
        return scanWith(io6.justSupplier(initialValue), accumulator);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> startWith(@iya n2f<T> other) {
        Objects.requireNonNull(other, "other is null");
        return concat(oxe.wrap(other).toFlowable(), this);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final o84 subscribe(@iya tu2<? super T> onNext, @iya tu2<? super Throwable> onError) {
        return subscribe(onNext, onError, io6.c);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> subscribeOn(@iya e6e scheduler, boolean requestOn) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new t76(this, scheduler, requestOn));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> take(long time, @iya TimeUnit unit) {
        return takeUntil(timer(time, unit));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <U> vw5<T> takeUntil(@iya p1d<U> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new u86(this, other));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final k0g<T> test(long initialRequest) {
        k0g<T> k0gVar = new k0g<>(initialRequest);
        subscribe((u76) k0gVar);
        return k0gVar;
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> throttleLatest(long timeout, @iya TimeUnit unit, @iya e6e scheduler) {
        return throttleLatest(timeout, unit, scheduler, false);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<bcg<T>> timeInterval(@iya TimeUnit unit) {
        return timeInterval(unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<bcg<T>> timestamp(@iya TimeUnit unit) {
        return timestamp(unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <K, V> oxe<Map<K, V>> toMap(@iya im6<? super T, ? extends K> im6Var, @iya im6<? super T, ? extends V> im6Var2) {
        Objects.requireNonNull(im6Var, "keySelector is null");
        Objects.requireNonNull(im6Var2, "valueSelector is null");
        return (oxe<Map<K, V>>) collect(g57.asSupplier(), io6.toMapKeyValueSelector(im6Var, im6Var2));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<vw5<T>> window(long count, long skip, int bufferSize) {
        e3b.verifyPositive(skip, RadialViewGroup.D1);
        e3b.verifyPositive(count, "count");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new w96(this, count, skip, bufferSize));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya p1d<? extends p1d<? extends T>> sources, int prefetch) {
        return fromPublisher(sources).concatMap(io6.identity(), prefetch);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatDelayError(@iya p1d<? extends p1d<? extends T>> sources, int prefetch, boolean tillTheEnd) {
        return fromPublisher(sources).concatMapDelayError(io6.identity(), tillTheEnd, prefetch);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya p1d<? extends p1d<? extends T>> sources) {
        return merge(sources, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya p1d<? extends p1d<? extends T>> sources) {
        return mergeDelayError(sources, bufferSize());
    }

    private <U, V> vw5<T> timeout0(p1d<U> firstTimeoutIndicator, im6<? super T, ? extends p1d<V>> itemTimeoutIndicator, p1d<? extends T> fallback) {
        Objects.requireNonNull(itemTimeoutIndicator, "itemTimeoutIndicator is null");
        return dxd.onAssembly(new g96(this, firstTimeoutIndicator, itemTimeoutIndicator, fallback));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T, R> vw5<R> zip(@iya Iterable<? extends p1d<? extends T>> sources, @iya im6<? super Object[], ? extends R> zipper, boolean delayError, int bufferSize) {
        Objects.requireNonNull(zipper, "zipper is null");
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new ka6(null, sources, zipper, bufferSize, delayError));
    }

    @en0(ym0.UNBOUNDED_IN)
    @o6e("none")
    public final void blockingSubscribe(@iya tu2<? super T> onNext, @iya tu2<? super Throwable> onError) {
        jx5.subscribe(this, onNext, onError, io6.c);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <R, A> oxe<R> collect(@iya Collector<? super T, A, R> collector) {
        Objects.requireNonNull(collector, "collector is null");
        return dxd.onAssembly(new by5(this, collector));
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> debounce(long timeout, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new nz5(this, timeout, unit, scheduler));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> delay(long time, @iya TimeUnit unit, boolean delayError) {
        return delay(time, unit, u6e.computation(), delayError);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> delaySubscription(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return delaySubscription(timer(time, unit, scheduler));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> distinctUntilChanged(@iya hz0<? super T, ? super T> comparer) {
        Objects.requireNonNull(comparer, "comparer is null");
        return dxd.onAssembly(new b06(this, io6.identity(), comparer));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> flatMap(@iya im6<? super T, ? extends p1d<? extends R>> mapper, boolean delayErrors, int maxConcurrency) {
        return flatMap(mapper, delayErrors, maxConcurrency, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <K, V> vw5<ez6<K, V>> groupBy(@iya im6<? super T, ? extends K> keySelector, @iya im6<? super T, ? extends V> valueSelector, boolean delayError) {
        return groupBy(keySelector, valueSelector, delayError, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> onBackpressureBuffer(int capacity, boolean delayError) {
        return onBackpressureBuffer(capacity, delayError, false);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> replay(@iya im6<? super vw5<T>, ? extends p1d<R>> selector, int bufferSize) {
        Objects.requireNonNull(selector, "selector is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return d66.multicastSelector(v26.replaySupplier(this, bufferSize, false), selector);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> retry(long times) {
        return retry(times, io6.alwaysTrue());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> skip(long time, @iya TimeUnit unit) {
        return skipUntil(timer(time, unit));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final vw5<T> skipLast(long time, @iya TimeUnit unit) {
        return skipLast(time, unit, u6e.computation(), false, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final o84 subscribe(@iya tu2<? super T> onNext, @iya tu2<? super Throwable> onError, @iya k8 onComplete) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        fh8 fh8Var = new fh8(onNext, onError, onComplete, v26.h.INSTANCE);
        subscribe((u76) fh8Var);
        return fh8Var;
    }

    @zv1
    @o6e("custom")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> take(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return takeUntil(timer(time, unit, scheduler));
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> throttleLatest(long timeout, @iya TimeUnit unit, @iya e6e scheduler, boolean emitLast) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new c96(this, timeout, unit, scheduler, emitLast));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<bcg<T>> timeInterval(@iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new e96(this, unit, scheduler));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> timeout(long timeout, @iya TimeUnit unit) {
        return timeout0(timeout, unit, null, u6e.computation());
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<bcg<T>> timestamp(@iya TimeUnit timeUnit, @iya e6e e6eVar) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(e6eVar, "scheduler is null");
        return (vw5<bcg<T>>) map(io6.timestampWith(timeUnit, e6eVar));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <U extends Collection<? super T>> oxe<U> toList(@iya sqf<U> collectionSupplier) {
        Objects.requireNonNull(collectionSupplier, "collectionSupplier is null");
        return dxd.onAssembly(new o96(this, collectionSupplier));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final oxe<List<T>> toSortedList(@iya Comparator<? super T> comparator, int i) {
        Objects.requireNonNull(comparator, "comparator is null");
        return (oxe<List<T>>) toList(i).map(io6.listSorter(comparator));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <T1, T2, R> vw5<R> withLatestFrom(@iya p1d<T1> source1, @iya p1d<T2> source2, @iya zm6<? super T, ? super T1, ? super T2, R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return withLatestFrom((p1d<?>[]) new p1d[]{source1, source2}, io6.toFunction(combiner));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U, R> vw5<R> zipWith(@iya p1d<? extends U> other, @iya ez0<? super T, ? super U, ? extends R> zipper) {
        Objects.requireNonNull(other, "other is null");
        return zip(this, other, zipper);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya p1d<? extends T> source1, @iya p1d<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return concatArray(source1, source2);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public static vw5<Long> interval(long period, @iya TimeUnit unit) {
        return interval(period, period, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya p1d<? extends p1d<? extends T>> sources, int maxConcurrency) {
        return fromPublisher(sources).flatMap(io6.identity(), maxConcurrency);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya p1d<? extends p1d<? extends T>> sources, int maxConcurrency) {
        return fromPublisher(sources).flatMap(io6.identity(), true, maxConcurrency);
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final T blockingFirst(@iya T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        m51 m51Var = new m51();
        subscribe((u76) m51Var);
        T tBlockingGet = m51Var.blockingGet();
        return tBlockingGet != null ? tBlockingGet : defaultItem;
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final T blockingLast(@iya T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        c61 c61Var = new c61();
        subscribe((u76) c61Var);
        T tBlockingGet = c61Var.blockingGet();
        return tBlockingGet != null ? tBlockingGet : defaultItem;
    }

    @en0(ym0.FULL)
    @o6e("none")
    public final void blockingSubscribe(@iya tu2<? super T> onNext, @iya tu2<? super Throwable> onError, int bufferSize) {
        jx5.subscribe(this, onNext, onError, io6.c, bufferSize);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> concatWith(@iya nw9<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new zy5(this, other));
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> delay(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return delay(time, unit, scheduler, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> flatMap(@iya im6<? super T, ? extends p1d<? extends R>> mapper, boolean delayErrors, int maxConcurrency, int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        e3b.verifyPositive(bufferSize, "bufferSize");
        if (this instanceof w3e) {
            Object obj = ((w3e) this).get();
            if (obj == null) {
                return empty();
            }
            return p66.scalarXMap(obj, mapper);
        }
        return dxd.onAssembly(new b16(this, mapper, delayErrors, maxConcurrency, bufferSize));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U, V> vw5<V> flatMapIterable(@iya im6<? super T, ? extends Iterable<? extends U>> im6Var, @iya ez0<? super T, ? super U, ? extends V> ez0Var) {
        Objects.requireNonNull(im6Var, "mapper is null");
        Objects.requireNonNull(ez0Var, "combiner is null");
        return (vw5<V>) flatMap(v26.flatMapIntoIterable(im6Var), ez0Var, false, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.SPECIAL)
    @iya
    public final <K, V> vw5<ez6<K, V>> groupBy(@iya im6<? super T, ? extends K> keySelector, @iya im6<? super T, ? extends V> valueSelector, boolean delayError, int bufferSize) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        Objects.requireNonNull(valueSelector, "valueSelector is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new l26(this, keySelector, valueSelector, bufferSize, delayError, null));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> mergeWith(@iya nw9<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new y36(this, other));
    }

    @zv1
    @o6e("none")
    @en0(ym0.SPECIAL)
    @iya
    public final vw5<T> onBackpressureBuffer(int capacity, boolean delayError, boolean unbounded) {
        e3b.verifyPositive(capacity, "capacity");
        return dxd.onAssembly(new g46(this, capacity, unbounded, delayError, io6.c));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> retry(long times, @iya tqc<? super Throwable> predicate) {
        if (times >= 0) {
            Objects.requireNonNull(predicate, "predicate is null");
            return dxd.onAssembly(new h66(this, times, predicate));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + times);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> skip(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return skipUntil(timer(time, unit, scheduler));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final vw5<T> skipLast(long time, @iya TimeUnit unit, boolean delayError) {
        return skipLast(time, unit, u6e.computation(), delayError, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> startWith(@iya nw9<T> other) {
        Objects.requireNonNull(other, "other is null");
        return concat(fr9.wrap(other).toFlowable(), this);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> takeLast(long count, long time, @iya TimeUnit unit) {
        return takeLast(count, time, unit, u6e.computation(), false, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final k0g<T> test(long initialRequest, boolean cancel) {
        k0g<T> k0gVar = new k0g<>(initialRequest);
        if (cancel) {
            k0gVar.cancel();
        }
        subscribe((u76) k0gVar);
        return k0gVar;
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> timeout(long timeout, @iya TimeUnit unit, @iya p1d<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return timeout0(timeout, unit, fallback, u6e.computation());
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <K, V> oxe<Map<K, Collection<V>>> toMultimap(@iya im6<? super T, ? extends K> keySelector, @iya im6<? super T, ? extends V> valueSelector) {
        return toMultimap(keySelector, valueSelector, g57.asSupplier(), q60.asFunction());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, R> vw5<R> combineLatest(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya ez0<? super T1, ? super T2, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray(new p1d[]{source1, source2}, io6.toFunction(combiner), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEager(@iya p1d<? extends p1d<? extends T>> sources) {
        return concatEager(sources, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEagerDelayError(@iya p1d<? extends p1d<? extends T>> sources) {
        return concatEagerDelayError(sources, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T, S> vw5<T> generate(@iya sqf<S> initialState, @iya az0<S, jq4<T>> generator) {
        Objects.requireNonNull(generator, "generator is null");
        return generate(initialState, v26.simpleBiGenerator(generator), io6.emptyConsumer());
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public static vw5<Long> interval(long period, @iya TimeUnit unit, @iya e6e scheduler) {
        return interval(period, period, unit, scheduler);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> just(T item1, T item2, T item3) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        return fromArray(item1, item2, item3);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya p1d<? extends T> source1, @iya p1d<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return fromArray(source1, source2).flatMap(io6.identity(), false, 2);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya p1d<? extends T> source1, @iya p1d<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return fromArray(source1, source2).flatMap(io6.identity(), true, 2);
    }

    @en0(ym0.UNBOUNDED_IN)
    @o6e("none")
    public final void blockingSubscribe(@iya tu2<? super T> onNext, @iya tu2<? super Throwable> onError, @iya k8 onComplete) {
        jx5.subscribe(this, onNext, onError, onComplete);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> delay(long time, @iya TimeUnit unit, @iya e6e scheduler, boolean delayError) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new rz5(this, Math.max(0L, time), unit, scheduler, delayError));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> doOnEach(@iya tu2<? super oza<T>> onNotification) {
        Objects.requireNonNull(onNotification, "onNotification is null");
        return doOnEach(io6.notificationOnNext(onNotification), io6.notificationOnError(onNotification), io6.notificationOnComplete(onNotification), io6.c);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final or2<T> publish(int bufferSize) {
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly((or2) new d56(this, bufferSize));
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> sample(long period, @iya TimeUnit unit, @iya e6e scheduler, boolean emitLast) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new n66(this, period, unit, scheduler, emitLast));
    }

    @zv1
    @o6e("custom")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final vw5<T> skipLast(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return skipLast(time, unit, scheduler, false, bufferSize());
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> takeLast(long count, long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return takeLast(count, time, unit, scheduler, false, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <K, V> oxe<Map<K, V>> toMap(@iya im6<? super T, ? extends K> im6Var, @iya im6<? super T, ? extends V> im6Var2, @iya sqf<? extends Map<K, V>> sqfVar) {
        Objects.requireNonNull(im6Var, "keySelector is null");
        Objects.requireNonNull(im6Var2, "valueSelector is null");
        return (oxe<Map<K, V>>) collect(sqfVar, io6.toMapKeyValueSelector(im6Var, im6Var2));
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final oxe<List<T>> toSortedList(int capacityHint) {
        return toSortedList(io6.naturalComparator(), capacityHint);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U, R> vw5<R> zipWith(@iya p1d<? extends U> other, @iya ez0<? super T, ? super U, ? extends R> zipper, boolean delayError) {
        return zip(this, other, zipper, delayError);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEager(@iya p1d<? extends p1d<? extends T>> sources, int maxConcurrency, int prefetch) {
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new my5(sources, io6.identity(), maxConcurrency, prefetch, yw4.IMMEDIATE));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concatEagerDelayError(@iya p1d<? extends p1d<? extends T>> sources, int maxConcurrency, int prefetch) {
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        e3b.verifyPositive(prefetch, "prefetch");
        return dxd.onAssembly(new my5(sources, io6.identity(), maxConcurrency, prefetch, yw4.END));
    }

    @en0(ym0.FULL)
    @o6e("none")
    public final void blockingSubscribe(@iya tu2<? super T> onNext, @iya tu2<? super Throwable> onError, @iya k8 onComplete, int bufferSize) {
        jx5.subscribe(this, onNext, onError, onComplete, bufferSize);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U extends Collection<? super T>> vw5<U> buffer(int count, @iya sqf<U> bufferSupplier) {
        return buffer(count, count, bufferSupplier);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> concatWith(@iya zh2 other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new xy5(this, other));
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> mergeWith(@iya zh2 other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new w36(this, other));
    }

    @zv1
    @o6e("none")
    @en0(ym0.SPECIAL)
    @iya
    public final vw5<T> onBackpressureBuffer(int capacity, boolean delayError, boolean unbounded, @iya k8 onOverflow) {
        Objects.requireNonNull(onOverflow, "onOverflow is null");
        e3b.verifyPositive(capacity, "capacity");
        return dxd.onAssembly(new g46(this, capacity, unbounded, delayError, onOverflow));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> replay(@iya im6<? super vw5<T>, ? extends p1d<R>> selector, int bufferSize, boolean eagerTruncate) {
        Objects.requireNonNull(selector, "selector is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return d66.multicastSelector(v26.replaySupplier(this, bufferSize, eagerTruncate), selector);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final vw5<T> skipLast(long time, @iya TimeUnit unit, @iya e6e scheduler, boolean delayError) {
        return skipLast(time, unit, scheduler, delayError, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> startWith(@iya p1d<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return concatArray(other, this);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> takeLast(long count, long time, @iya TimeUnit unit, @iya e6e scheduler, boolean delayError, int bufferSize) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        if (count >= 0) {
            return dxd.onAssembly(new q86(this, count, time, unit, scheduler, bufferSize, delayError));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + count);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> timeout(long timeout, @iya TimeUnit unit, @iya e6e scheduler, @iya p1d<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return timeout0(timeout, unit, fallback, scheduler);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public final vw5<vw5<T>> window(long timespan, long timeskip, @iya TimeUnit unit) {
        return window(timespan, timeskip, unit, u6e.computation(), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U, R> vw5<R> zipWith(@iya p1d<? extends U> other, @iya ez0<? super T, ? super U, ? extends R> zipper, boolean delayError, int bufferSize) {
        return zip(this, other, zipper, delayError, bufferSize);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya p1d<? extends T> source1, @iya p1d<? extends T> source2, @iya p1d<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return concatArray(source1, source2, source3);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> oxe<Boolean> sequenceEqual(@iya p1d<? extends T> source1, @iya p1d<? extends T> source2, int bufferSize) {
        return sequenceEqual(source1, source2, e3b.equalsPredicate(), bufferSize);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, R> vw5<R> zip(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya ez0<? super T1, ? super T2, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), false, bufferSize(), source1, source2);
    }

    @en0(ym0.SPECIAL)
    @o6e("none")
    public final void blockingSubscribe(@iya oof<? super T> subscriber) {
        Objects.requireNonNull(subscriber, "subscriber is null");
        jx5.subscribe(this, subscriber);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public final vw5<List<T>> buffer(long j, long j2, @iya TimeUnit timeUnit) {
        return (vw5<List<T>>) buffer(j, j2, timeUnit, u6e.computation(), q60.asSupplier());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U, V> vw5<V> flatMapIterable(@iya im6<? super T, ? extends Iterable<? extends U>> im6Var, @iya ez0<? super T, ? super U, ? extends V> ez0Var, int i) {
        Objects.requireNonNull(im6Var, "mapper is null");
        Objects.requireNonNull(ez0Var, "combiner is null");
        return (vw5<V>) flatMap(v26.flatMapIntoIterable(im6Var), ez0Var, false, bufferSize(), i);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> retry(@iya tqc<? super Throwable> predicate) {
        return retry(Long.MAX_VALUE, predicate);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final vw5<T> skipLast(long time, @iya TimeUnit unit, @iya e6e scheduler, boolean delayError, int bufferSize) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new m76(this, time, unit, scheduler, bufferSize << 1, delayError));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <K, V> oxe<Map<K, Collection<V>>> toMultimap(@iya im6<? super T, ? extends K> im6Var, @iya im6<? super T, ? extends V> im6Var2, @iya sqf<? extends Map<K, Collection<V>>> sqfVar, @iya im6<? super K, ? extends Collection<? super V>> im6Var3) {
        Objects.requireNonNull(im6Var, "keySelector is null");
        Objects.requireNonNull(im6Var2, "valueSelector is null");
        Objects.requireNonNull(sqfVar, "mapSupplier is null");
        Objects.requireNonNull(im6Var3, "collectionFactory is null");
        return (oxe<Map<K, Collection<V>>>) collect(sqfVar, io6.toMultimapKeyValueSelector(im6Var, im6Var2, im6Var3));
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final vw5<vw5<T>> window(long timespan, long timeskip, @iya TimeUnit unit, @iya e6e scheduler) {
        return window(timespan, timeskip, unit, scheduler, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya p1d<? extends T> source1, @iya p1d<? extends T> source2, @iya p1d<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return fromArray(source1, source2, source3).flatMap(io6.identity(), false, 3);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya p1d<? extends T> source1, @iya p1d<? extends T> source2, @iya p1d<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return fromArray(source1, source2, source3).flatMap(io6.identity(), true, 3);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final vw5<List<T>> buffer(long j, long j2, @iya TimeUnit timeUnit, @iya e6e e6eVar) {
        return (vw5<List<T>>) buffer(j, j2, timeUnit, e6eVar, q60.asSupplier());
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMap(@iya im6<? super T, ? extends p1d<? extends R>> mapper, int prefetch, @iya e6e scheduler) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(prefetch, "prefetch");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new sy5(this, mapper, prefetch, yw4.IMMEDIATE, scheduler));
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> concatMapDelayError(@iya im6<? super T, ? extends p1d<? extends R>> mapper, boolean tillTheEnd, int prefetch, @iya e6e scheduler) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(prefetch, "prefetch");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new sy5(this, mapper, prefetch, tillTheEnd ? yw4.END : yw4.BOUNDARY, scheduler));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U, V> vw5<T> delay(@iya p1d<U> subscriptionIndicator, @iya im6<? super T, ? extends p1d<V>> itemDelayIndicator) {
        return delaySubscription(subscriptionIndicator).delay(itemDelayIndicator);
    }

    @zv1
    @o6e("none")
    @en0(ym0.SPECIAL)
    @iya
    public final <K, V> vw5<ez6<K, V>> groupBy(@iya im6<? super T, ? extends K> keySelector, @iya im6<? super T, ? extends V> valueSelector, boolean delayError, int bufferSize, @iya im6<? super tu2<Object>, ? extends Map<K, Object>> evictingMapFactory) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        Objects.requireNonNull(valueSelector, "valueSelector is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(evictingMapFactory, "evictingMapFactory is null");
        return dxd.onAssembly(new l26(this, keySelector, valueSelector, bufferSize, delayError, evictingMapFactory));
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <U> vw5<T> sample(@iya p1d<U> sampler) {
        Objects.requireNonNull(sampler, "sampler is null");
        return dxd.onAssembly(new l66(this, sampler, false));
    }

    @o6e("none")
    @en0(ym0.SPECIAL)
    @iya
    public final o84 subscribe(@iya tu2<? super T> onNext, @iya tu2<? super Throwable> onError, @iya k8 onComplete, @iya v84 container) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        Objects.requireNonNull(container, "container is null");
        s84 s84Var = new s84(container, onNext, onError, onComplete);
        container.add(s84Var);
        subscribe((u76) s84Var);
        return s84Var;
    }

    @zv1
    @o6e("custom")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> timeout(long timeout, @iya TimeUnit unit, @iya e6e scheduler) {
        return timeout0(timeout, unit, null, scheduler);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final vw5<vw5<T>> window(long timespan, long timeskip, @iya TimeUnit unit, @iya e6e scheduler, int bufferSize) {
        e3b.verifyPositive(bufferSize, "bufferSize");
        e3b.verifyPositive(timespan, "timespan");
        e3b.verifyPositive(timeskip, "timeskip");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(unit, "unit is null");
        return dxd.onAssembly(new ea6(this, timespan, timeskip, unit, scheduler, Long.MAX_VALUE, bufferSize, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <T1, T2, T3, R> vw5<R> withLatestFrom(@iya p1d<T1> source1, @iya p1d<T2> source2, @iya p1d<T3> source3, @iya dn6<? super T, ? super T1, ? super T2, ? super T3, R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return withLatestFrom((p1d<?>[]) new p1d[]{source1, source2, source3}, io6.toFunction(combiner));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, T3, R> vw5<R> combineLatest(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya p1d<? extends T3> source3, @iya zm6<? super T1, ? super T2, ? super T3, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray(new p1d[]{source1, source2, source3}, io6.toFunction(combiner), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T, S> vw5<T> generate(@iya sqf<S> initialState, @iya az0<S, jq4<T>> generator, @iya tu2<? super S> disposeState) {
        Objects.requireNonNull(generator, "generator is null");
        return generate(initialState, v26.simpleBiGenerator(generator), disposeState);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> just(T item1, T item2, T item3, T item4) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        return fromArray(item1, item2, item3, item4);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final <U extends Collection<? super T>> vw5<U> buffer(long timespan, long timeskip, @iya TimeUnit unit, @iya e6e scheduler, @iya sqf<U> bufferSupplier) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        return dxd.onAssembly(new tx5(this, timespan, timeskip, unit, scheduler, bufferSupplier, Integer.MAX_VALUE, false));
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final vw5<T> onBackpressureBuffer(int capacity, @iya k8 onOverflow) {
        return onBackpressureBuffer(capacity, false, false, onOverflow);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> replay(@iya im6<? super vw5<T>, ? extends p1d<R>> selector, int bufferSize, long time, @iya TimeUnit unit) {
        return replay(selector, bufferSize, time, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <U, V> vw5<T> timeout(@iya p1d<U> firstTimeoutIndicator, @iya im6<? super T, ? extends p1d<V>> itemTimeoutIndicator) {
        Objects.requireNonNull(firstTimeoutIndicator, "firstTimeoutIndicator is null");
        return timeout0(firstTimeoutIndicator, itemTimeoutIndicator, null);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> doOnEach(@iya oof<? super T> subscriber) {
        Objects.requireNonNull(subscriber, "subscriber is null");
        return doOnEach(v26.subscriberOnNext(subscriber), v26.subscriberOnError(subscriber), v26.subscriberOnComplete(subscriber), io6.c);
    }

    @zv1
    @o6e("none")
    @en0(ym0.SPECIAL)
    @iya
    public final vw5<T> onBackpressureBuffer(long capacity, @h1b k8 onOverflow, @iya an0 overflowStrategy) {
        Objects.requireNonNull(overflowStrategy, "overflowStrategy is null");
        e3b.verifyPositive(capacity, "capacity");
        return dxd.onAssembly(new i46(this, capacity, onOverflow, overflowStrategy));
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> replay(@iya im6<? super vw5<T>, ? extends p1d<R>> selector, int bufferSize, long time, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(selector, "selector is null");
        Objects.requireNonNull(unit, "unit is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return d66.multicastSelector(v26.replaySupplier(this, bufferSize, time, unit, scheduler, false), selector);
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <U> vw5<T> sample(@iya p1d<U> sampler, boolean emitLast) {
        Objects.requireNonNull(sampler, "sampler is null");
        return dxd.onAssembly(new l66(this, sampler, emitLast));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> concat(@iya p1d<? extends T> source1, @iya p1d<? extends T> source2, @iya p1d<? extends T> source3, @iya p1d<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return concatArray(source1, source2, source3, source4);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T, S> vw5<T> generate(@iya sqf<S> initialState, @iya ez0<S, jq4<T>, S> generator) {
        return generate(initialState, generator, io6.emptyConsumer());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, R> vw5<R> zip(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya ez0<? super T1, ? super T2, ? extends R> zipper, boolean delayError) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), delayError, bufferSize(), source1, source2);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> takeLast(long time, @iya TimeUnit unit) {
        return takeLast(time, unit, u6e.computation(), false, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U, V> vw5<T> timeout(@iya p1d<U> firstTimeoutIndicator, @iya im6<? super T, ? extends p1d<V>> itemTimeoutIndicator, @iya p1d<? extends T> fallback) {
        Objects.requireNonNull(firstTimeoutIndicator, "firstTimeoutIndicator is null");
        Objects.requireNonNull(fallback, "fallback is null");
        return timeout0(firstTimeoutIndicator, itemTimeoutIndicator, fallback);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T, S> vw5<T> generate(@iya sqf<S> initialState, @iya ez0<S, jq4<T>, S> generator, @iya tu2<? super S> disposeState) {
        Objects.requireNonNull(initialState, "initialState is null");
        Objects.requireNonNull(generator, "generator is null");
        Objects.requireNonNull(disposeState, "disposeState is null");
        return dxd.onAssembly(new j26(initialState, generator, disposeState));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> merge(@iya p1d<? extends T> source1, @iya p1d<? extends T> source2, @iya p1d<? extends T> source3, @iya p1d<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return fromArray(source1, source2, source3, source4).flatMap(io6.identity(), false, 4);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> mergeDelayError(@iya p1d<? extends T> source1, @iya p1d<? extends T> source2, @iya p1d<? extends T> source3, @iya p1d<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return fromArray(source1, source2, source3, source4).flatMap(io6.identity(), true, 4);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> flatMap(@iya im6<? super T, ? extends p1d<? extends R>> onNextMapper, @iya im6<? super Throwable, ? extends p1d<? extends R>> onErrorMapper, @iya sqf<? extends p1d<? extends R>> onCompleteSupplier) {
        Objects.requireNonNull(onNextMapper, "onNextMapper is null");
        Objects.requireNonNull(onErrorMapper, "onErrorMapper is null");
        Objects.requireNonNull(onCompleteSupplier, "onCompleteSupplier is null");
        return merge(new p36(this, onNextMapper, onErrorMapper, onCompleteSupplier));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> takeLast(long time, @iya TimeUnit unit, boolean delayError) {
        return takeLast(time, unit, u6e.computation(), delayError, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public final <K, V> oxe<Map<K, Collection<V>>> toMultimap(@iya im6<? super T, ? extends K> keySelector, @iya im6<? super T, ? extends V> valueSelector, @iya sqf<Map<K, Collection<V>>> mapSupplier) {
        return toMultimap(keySelector, valueSelector, mapSupplier, q60.asFunction());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public final vw5<List<T>> buffer(long timespan, @iya TimeUnit unit) {
        return buffer(timespan, unit, u6e.computation(), Integer.MAX_VALUE);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> takeLast(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return takeLast(time, unit, scheduler, false, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, T3, T4, R> vw5<R> combineLatest(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya p1d<? extends T3> source3, @iya p1d<? extends T4> source4, @iya dn6<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray(new p1d[]{source1, source2, source3, source4}, io6.toFunction(combiner), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> just(T item1, T item2, T item3, T item4, T item5) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        Objects.requireNonNull(item5, "item5 is null");
        return fromArray(item1, item2, item3, item4, item5);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public final vw5<List<T>> buffer(long timespan, @iya TimeUnit unit, int count) {
        return buffer(timespan, unit, u6e.computation(), count);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> takeLast(long time, @iya TimeUnit unit, @iya e6e scheduler, boolean delayError) {
        return takeLast(time, unit, scheduler, delayError, bufferSize());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public final vw5<vw5<T>> window(long timespan, @iya TimeUnit unit) {
        return window(timespan, unit, u6e.computation(), Long.MAX_VALUE, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <T1, T2, T3, T4, R> vw5<R> withLatestFrom(@iya p1d<T1> source1, @iya p1d<T2> source2, @iya p1d<T3> source3, @iya p1d<T4> source4, @iya gn6<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return withLatestFrom((p1d<?>[]) new p1d[]{source1, source2, source3, source4}, io6.toFunction(combiner));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, R> vw5<R> zip(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya ez0<? super T1, ? super T2, ? extends R> zipper, boolean delayError, int bufferSize) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), delayError, bufferSize, source1, source2);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final vw5<List<T>> buffer(long j, @iya TimeUnit timeUnit, @iya e6e e6eVar, int i) {
        return (vw5<List<T>>) buffer(j, timeUnit, e6eVar, i, q60.asSupplier(), false);
    }

    @Override // defpackage.p1d
    @en0(ym0.SPECIAL)
    @o6e("none")
    public final void subscribe(@iya oof<? super T> subscriber) {
        if (subscriber instanceof u76) {
            subscribe((u76) subscriber);
        } else {
            Objects.requireNonNull(subscriber, "subscriber is null");
            subscribe((u76) new sjf(subscriber));
        }
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final vw5<T> takeLast(long time, @iya TimeUnit unit, @iya e6e scheduler, boolean delayError, int bufferSize) {
        return takeLast(Long.MAX_VALUE, time, unit, scheduler, delayError, bufferSize);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public final vw5<vw5<T>> window(long timespan, @iya TimeUnit unit, long count) {
        return window(timespan, unit, u6e.computation(), count, false);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final <U extends Collection<? super T>> vw5<U> buffer(long timespan, @iya TimeUnit unit, @iya e6e scheduler, int count, @iya sqf<U> bufferSupplier, boolean restartTimerOnMaxSize) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        e3b.verifyPositive(count, "count");
        return dxd.onAssembly(new tx5(this, timespan, timespan, unit, scheduler, bufferSupplier, count, restartTimerOnMaxSize));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> flatMap(@iya im6<? super T, ? extends p1d<? extends R>> onNextMapper, @iya im6<Throwable, ? extends p1d<? extends R>> onErrorMapper, @iya sqf<? extends p1d<? extends R>> onCompleteSupplier, int maxConcurrency) {
        Objects.requireNonNull(onNextMapper, "onNextMapper is null");
        Objects.requireNonNull(onErrorMapper, "onErrorMapper is null");
        Objects.requireNonNull(onCompleteSupplier, "onCompleteSupplier is null");
        return merge(new p36(this, onNextMapper, onErrorMapper, onCompleteSupplier), maxConcurrency);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> replay(@iya im6<? super vw5<T>, ? extends p1d<R>> selector, int bufferSize, long time, @iya TimeUnit unit, @iya e6e scheduler, boolean eagerTruncate) {
        Objects.requireNonNull(selector, "selector is null");
        Objects.requireNonNull(unit, "unit is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return d66.multicastSelector(v26.replaySupplier(this, bufferSize, time, unit, scheduler, eagerTruncate), selector);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.ERROR)
    @iya
    public final vw5<vw5<T>> window(long timespan, @iya TimeUnit unit, long count, boolean restart) {
        return window(timespan, unit, u6e.computation(), count, restart);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final vw5<vw5<T>> window(long timespan, @iya TimeUnit unit, @iya e6e scheduler) {
        return window(timespan, unit, scheduler, Long.MAX_VALUE, false);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final vw5<vw5<T>> window(long timespan, @iya TimeUnit unit, @iya e6e scheduler, long count) {
        return window(timespan, unit, scheduler, count, false);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, T3, R> vw5<R> zip(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya p1d<? extends T3> source3, @iya zm6<? super T1, ? super T2, ? super T3, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), false, bufferSize(), source1, source2, source3);
    }

    @en0(ym0.SPECIAL)
    @o6e("none")
    public final void subscribe(@iya u76<? super T> subscriber) {
        Objects.requireNonNull(subscriber, "subscriber is null");
        try {
            oof<? super T> oofVarOnSubscribe = dxd.onSubscribe(this, subscriber);
            Objects.requireNonNull(oofVarOnSubscribe, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            subscribeActual(oofVarOnSubscribe);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final vw5<vw5<T>> window(long timespan, @iya TimeUnit unit, @iya e6e scheduler, long count, boolean restart) {
        return window(timespan, unit, scheduler, count, restart, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, T3, T4, T5, R> vw5<R> combineLatest(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya p1d<? extends T3> source3, @iya p1d<? extends T4> source4, @iya p1d<? extends T5> source5, @iya gn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray(new p1d[]{source1, source2, source3, source4, source5}, io6.toFunction(combiner), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> just(T item1, T item2, T item3, T item4, T item5, T item6) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        Objects.requireNonNull(item5, "item5 is null");
        Objects.requireNonNull(item6, "item6 is null");
        return fromArray(item1, item2, item3, item4, item5, item6);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U, R> vw5<R> flatMap(@iya im6<? super T, ? extends p1d<? extends U>> mapper, @iya ez0<? super T, ? super U, ? extends R> combiner) {
        return flatMap(mapper, combiner, false, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final vw5<vw5<T>> window(long timespan, @iya TimeUnit unit, @iya e6e scheduler, long count, boolean restart, int bufferSize) {
        e3b.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(unit, "unit is null");
        e3b.verifyPositive(count, "count");
        return dxd.onAssembly(new ea6(this, timespan, timespan, unit, scheduler, count, bufferSize, restart));
    }

    @zv1
    @o6e("custom")
    @en0(ym0.ERROR)
    @iya
    public final vw5<List<T>> buffer(long j, @iya TimeUnit timeUnit, @iya e6e e6eVar) {
        return (vw5<List<T>>) buffer(j, timeUnit, e6eVar, Integer.MAX_VALUE, q60.asSupplier(), false);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U, R> vw5<R> flatMap(@iya im6<? super T, ? extends p1d<? extends U>> mapper, @iya ez0<? super T, ? super U, ? extends R> combiner, boolean delayErrors) {
        return flatMap(mapper, combiner, delayErrors, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <R> vw5<R> withLatestFrom(@iya p1d<?>[] others, @iya im6<? super Object[], R> combiner) {
        Objects.requireNonNull(others, "others is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return dxd.onAssembly(new ia6(this, others, combiner));
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <TOpening, TClosing> vw5<List<T>> buffer(@iya p1d<? extends TOpening> p1dVar, @iya im6<? super TOpening, ? extends p1d<? extends TClosing>> im6Var) {
        return (vw5<List<T>>) buffer(p1dVar, im6Var, q60.asSupplier());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U, R> vw5<R> flatMap(@iya im6<? super T, ? extends p1d<? extends U>> mapper, @iya ez0<? super T, ? super U, ? extends R> combiner, boolean delayErrors, int maxConcurrency) {
        return flatMap(mapper, combiner, delayErrors, maxConcurrency, bufferSize());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> replay(@iya im6<? super vw5<T>, ? extends p1d<R>> selector, long time, @iya TimeUnit unit) {
        return replay(selector, time, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <TOpening, TClosing, U extends Collection<? super T>> vw5<U> buffer(@iya p1d<? extends TOpening> openingIndicator, @iya im6<? super TOpening, ? extends p1d<? extends TClosing>> closingIndicator, @iya sqf<U> bufferSupplier) {
        Objects.requireNonNull(openingIndicator, "openingIndicator is null");
        Objects.requireNonNull(closingIndicator, "closingIndicator is null");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        return dxd.onAssembly(new ox5(this, openingIndicator, closingIndicator, bufferSupplier));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U, R> vw5<R> flatMap(@iya im6<? super T, ? extends p1d<? extends U>> mapper, @iya ez0<? super T, ? super U, ? extends R> combiner, boolean delayErrors, int maxConcurrency, int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(combiner, "combiner is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return flatMap(v26.flatMapWithCombiner(mapper, combiner), delayErrors, maxConcurrency, bufferSize);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> replay(@iya im6<? super vw5<T>, ? extends p1d<R>> selector, long time, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(selector, "selector is null");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return d66.multicastSelector(v26.replaySupplier(this, time, unit, scheduler, false), selector);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, T3, T4, R> vw5<R> zip(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya p1d<? extends T3> source3, @iya p1d<? extends T4> source4, @iya dn6<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), false, bufferSize(), source1, source2, source3, source4);
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final <R> vw5<R> withLatestFrom(@iya Iterable<? extends p1d<?>> others, @iya im6<? super Object[], R> combiner) {
        Objects.requireNonNull(others, "others is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return dxd.onAssembly(new ia6(this, others, combiner));
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <B> vw5<vw5<T>> window(@iya p1d<B> boundaryIndicator) {
        return window(boundaryIndicator, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <B> vw5<vw5<T>> window(@iya p1d<B> boundaryIndicator, int bufferSize) {
        Objects.requireNonNull(boundaryIndicator, "boundaryIndicator is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new y96(this, boundaryIndicator, bufferSize));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, T3, T4, T5, T6, R> vw5<R> combineLatest(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya p1d<? extends T3> source3, @iya p1d<? extends T4> source4, @iya p1d<? extends T5> source5, @iya p1d<? extends T6> source6, @iya jn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray(new p1d[]{source1, source2, source3, source4, source5, source6}, io6.toFunction(combiner), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> just(T item1, T item2, T item3, T item4, T item5, T item6, T item7) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        Objects.requireNonNull(item5, "item5 is null");
        Objects.requireNonNull(item6, "item6 is null");
        Objects.requireNonNull(item7, "item7 is null");
        return fromArray(item1, item2, item3, item4, item5, item6, item7);
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <B> vw5<List<T>> buffer(@iya p1d<B> p1dVar) {
        return (vw5<List<T>>) buffer(p1dVar, q60.asSupplier());
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final <R> vw5<R> replay(@iya im6<? super vw5<T>, ? extends p1d<R>> selector, long time, @iya TimeUnit unit, @iya e6e scheduler, boolean eagerTruncate) {
        Objects.requireNonNull(selector, "selector is null");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return d66.multicastSelector(v26.replaySupplier(this, time, unit, scheduler, eagerTruncate), selector);
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <B> vw5<List<T>> buffer(@iya p1d<B> p1dVar, int i) {
        e3b.verifyPositive(i, "initialCapacity");
        return (vw5<List<T>>) buffer(p1dVar, io6.createArrayList(i));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final <U, R> vw5<R> flatMap(@iya im6<? super T, ? extends p1d<? extends U>> mapper, @iya ez0<? super T, ? super U, ? extends R> combiner, int maxConcurrency) {
        return flatMap(mapper, combiner, false, maxConcurrency, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <U, V> vw5<vw5<T>> window(@iya p1d<U> openingIndicator, @iya im6<? super U, ? extends p1d<V>> closingIndicator) {
        return window(openingIndicator, closingIndicator, bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, T3, T4, T5, R> vw5<R> zip(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya p1d<? extends T3> source3, @iya p1d<? extends T4> source4, @iya p1d<? extends T5> source5, @iya gn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), false, bufferSize(), source1, source2, source3, source4, source5);
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <B, U extends Collection<? super T>> vw5<U> buffer(@iya p1d<B> boundaryIndicator, @iya sqf<U> bufferSupplier) {
        Objects.requireNonNull(boundaryIndicator, "boundaryIndicator is null");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        return dxd.onAssembly(new rx5(this, boundaryIndicator, bufferSupplier));
    }

    @zv1
    @o6e("none")
    @en0(ym0.ERROR)
    @iya
    public final <U, V> vw5<vw5<T>> window(@iya p1d<U> openingIndicator, @iya im6<? super U, ? extends p1d<V>> closingIndicator, int bufferSize) {
        Objects.requireNonNull(openingIndicator, "openingIndicator is null");
        Objects.requireNonNull(closingIndicator, "closingIndicator is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new aa6(this, openingIndicator, closingIndicator, bufferSize));
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final or2<T> replay(int bufferSize) {
        e3b.verifyPositive(bufferSize, "bufferSize");
        return d66.create(this, bufferSize, false);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public final or2<T> replay(int bufferSize, boolean eagerTruncate) {
        e3b.verifyPositive(bufferSize, "bufferSize");
        return d66.create(this, bufferSize, eagerTruncate);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, R> vw5<R> combineLatest(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya p1d<? extends T3> source3, @iya p1d<? extends T4> source4, @iya p1d<? extends T5> source5, @iya p1d<? extends T6> source6, @iya p1d<? extends T7> source7, @iya mn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray(new p1d[]{source1, source2, source3, source4, source5, source6, source7}, io6.toFunction(combiner), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> just(T item1, T item2, T item3, T item4, T item5, T item6, T item7, T item8) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        Objects.requireNonNull(item5, "item5 is null");
        Objects.requireNonNull(item6, "item6 is null");
        Objects.requireNonNull(item7, "item7 is null");
        Objects.requireNonNull(item8, "item8 is null");
        return fromArray(item1, item2, item3, item4, item5, item6, item7, item8);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.FULL)
    @iya
    public final or2<T> replay(int bufferSize, long time, @iya TimeUnit unit) {
        return replay(bufferSize, time, unit, u6e.computation());
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final or2<T> replay(int bufferSize, long time, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return d66.create(this, time, unit, scheduler, bufferSize, false);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, T3, T4, T5, T6, R> vw5<R> zip(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya p1d<? extends T3> source3, @iya p1d<? extends T4> source4, @iya p1d<? extends T5> source5, @iya p1d<? extends T6> source6, @iya jn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), false, bufferSize(), source1, source2, source3, source4, source5, source6);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final or2<T> replay(int bufferSize, long time, @iya TimeUnit unit, @iya e6e scheduler, boolean eagerTruncate) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return d66.create(this, time, unit, scheduler, bufferSize, eagerTruncate);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> vw5<R> combineLatest(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya p1d<? extends T3> source3, @iya p1d<? extends T4> source4, @iya p1d<? extends T5> source5, @iya p1d<? extends T6> source6, @iya p1d<? extends T7> source7, @iya p1d<? extends T8> source8, @iya pn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(source8, "source8 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray(new p1d[]{source1, source2, source3, source4, source5, source6, source7, source8}, io6.toFunction(combiner), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> just(T item1, T item2, T item3, T item4, T item5, T item6, T item7, T item8, T item9) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        Objects.requireNonNull(item5, "item5 is null");
        Objects.requireNonNull(item6, "item6 is null");
        Objects.requireNonNull(item7, "item7 is null");
        Objects.requireNonNull(item8, "item8 is null");
        Objects.requireNonNull(item9, "item9 is null");
        return fromArray(item1, item2, item3, item4, item5, item6, item7, item8, item9);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.FULL)
    @iya
    public final or2<T> replay(long time, @iya TimeUnit unit) {
        return replay(time, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, R> vw5<R> zip(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya p1d<? extends T3> source3, @iya p1d<? extends T4> source4, @iya p1d<? extends T5> source5, @iya p1d<? extends T6> source6, @iya p1d<? extends T7> source7, @iya mn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), false, bufferSize(), source1, source2, source3, source4, source5, source6, source7);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final or2<T> replay(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return d66.create(this, time, unit, scheduler, false);
    }

    @zv1
    @o6e("custom")
    @en0(ym0.FULL)
    @iya
    public final or2<T> replay(long time, @iya TimeUnit unit, @iya e6e scheduler, boolean eagerTruncate) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return d66.create(this, time, unit, scheduler, eagerTruncate);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> vw5<R> combineLatest(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya p1d<? extends T3> source3, @iya p1d<? extends T4> source4, @iya p1d<? extends T5> source5, @iya p1d<? extends T6> source6, @iya p1d<? extends T7> source7, @iya p1d<? extends T8> source8, @iya p1d<? extends T9> source9, @iya sn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(source8, "source8 is null");
        Objects.requireNonNull(source9, "source9 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray(new p1d[]{source1, source2, source3, source4, source5, source6, source7, source8, source9}, io6.toFunction(combiner), bufferSize());
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T> vw5<T> just(T item1, T item2, T item3, T item4, T item5, T item6, T item7, T item8, T item9, T item10) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        Objects.requireNonNull(item5, "item5 is null");
        Objects.requireNonNull(item6, "item6 is null");
        Objects.requireNonNull(item7, "item7 is null");
        Objects.requireNonNull(item8, "item8 is null");
        Objects.requireNonNull(item9, "item9 is null");
        Objects.requireNonNull(item10, "item10 is null");
        return fromArray(item1, item2, item3, item4, item5, item6, item7, item8, item9, item10);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> vw5<R> zip(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya p1d<? extends T3> source3, @iya p1d<? extends T4> source4, @iya p1d<? extends T5> source5, @iya p1d<? extends T6> source6, @iya p1d<? extends T7> source7, @iya p1d<? extends T8> source8, @iya pn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(source8, "source8 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), false, bufferSize(), source1, source2, source3, source4, source5, source6, source7, source8);
    }

    @zv1
    @o6e("none")
    @en0(ym0.FULL)
    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> vw5<R> zip(@iya p1d<? extends T1> source1, @iya p1d<? extends T2> source2, @iya p1d<? extends T3> source3, @iya p1d<? extends T4> source4, @iya p1d<? extends T5> source5, @iya p1d<? extends T6> source6, @iya p1d<? extends T7> source7, @iya p1d<? extends T8> source8, @iya p1d<? extends T9> source9, @iya sn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> zipper) {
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
        return zipArray(io6.toFunction(zipper), false, bufferSize(), source1, source2, source3, source4, source5, source6, source7, source8, source9);
    }
}
