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
public abstract class c4b<T> implements deb<T> {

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
    @iya
    public static <T> c4b<T> amb(@iya Iterable<? extends deb<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new i4b(null, sources));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static <T> c4b<T> ambArray(@iya deb<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        int length = sources.length;
        if (length == 0) {
            return empty();
        }
        return length == 1 ? wrap(sources[0]) : dxd.onAssembly(new i4b(sources, null));
    }

    @zv1
    public static int bufferSize() {
        return vw5.bufferSize();
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, R> c4b<R> combineLatest(@iya Iterable<? extends deb<? extends T>> sources, @iya im6<? super Object[], ? extends R> combiner) {
        return combineLatest(sources, combiner, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, R> c4b<R> combineLatestArray(@iya deb<? extends T>[] sources, @iya im6<? super Object[], ? extends R> combiner) {
        return combineLatestArray(sources, combiner, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, R> c4b<R> combineLatestArrayDelayError(@iya deb<? extends T>[] sources, @iya im6<? super Object[], ? extends R> combiner) {
        return combineLatestArrayDelayError(sources, combiner, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, R> c4b<R> combineLatestDelayError(@iya Iterable<? extends deb<? extends T>> sources, @iya im6<? super Object[], ? extends R> combiner) {
        return combineLatestDelayError(sources, combiner, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concat(@iya Iterable<? extends deb<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return fromIterable(sources).concatMapDelayError(io6.identity(), false, bufferSize());
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static <T> c4b<T> concatArray(@iya deb<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        return sources.length == 1 ? wrap(sources[0]) : dxd.onAssembly(new n5b(fromArray(sources), io6.identity(), bufferSize(), yw4.BOUNDARY));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static <T> c4b<T> concatArrayDelayError(@iya deb<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        return sources.length == 1 ? wrap(sources[0]) : concatDelayError(fromArray(sources));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static <T> c4b<T> concatArrayEager(@iya deb<? extends T>... sources) {
        return concatArrayEager(bufferSize(), bufferSize(), sources);
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static <T> c4b<T> concatArrayEagerDelayError(@iya deb<? extends T>... sources) {
        return concatArrayEagerDelayError(bufferSize(), bufferSize(), sources);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concatDelayError(@iya Iterable<? extends deb<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return concatDelayError(fromIterable(sources));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concatEager(@iya Iterable<? extends deb<? extends T>> sources) {
        return concatEager(sources, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concatEagerDelayError(@iya Iterable<? extends deb<? extends T>> sources) {
        return concatEagerDelayError(sources, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> create(@iya jbb<T> source) {
        Objects.requireNonNull(source, "source is null");
        return dxd.onAssembly(new l6b(source));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> defer(@iya sqf<? extends deb<? extends T>> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return dxd.onAssembly(new q6b(supplier));
    }

    @zv1
    @o6e("none")
    @iya
    private c4b<T> doOnEach(@iya tu2<? super T> onNext, @iya tu2<? super Throwable> onError, @iya k8 onComplete, @iya k8 onAfterTerminate) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        Objects.requireNonNull(onAfterTerminate, "onAfterTerminate is null");
        return dxd.onAssembly(new j7b(this, onNext, onError, onComplete, onAfterTerminate));
    }

    @iya
    @zv1
    @o6e("none")
    public static <T> c4b<T> empty() {
        return dxd.onAssembly(u7b.a);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> error(@iya sqf<? extends Throwable> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return dxd.onAssembly(new w7b(supplier));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> fromAction(@iya k8 action) {
        Objects.requireNonNull(action, "action is null");
        return dxd.onAssembly(new p8b(action));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static <T> c4b<T> fromArray(@iya T... items) {
        Objects.requireNonNull(items, "items is null");
        if (items.length == 0) {
            return empty();
        }
        return items.length == 1 ? just(items[0]) : dxd.onAssembly(new r8b(items));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> fromCallable(@iya Callable<? extends T> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return dxd.onAssembly(new s8b(callable));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> fromCompletable(@iya zh2 completableSource) {
        Objects.requireNonNull(completableSource, "completableSource is null");
        return dxd.onAssembly(new u8b(completableSource));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> fromCompletionStage(@iya CompletionStage<T> stage) {
        Objects.requireNonNull(stage, "stage is null");
        return dxd.onAssembly(new v8b(stage));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> fromFuture(@iya Future<? extends T> future) {
        Objects.requireNonNull(future, "future is null");
        return dxd.onAssembly(new w8b(future, 0L, null));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> fromIterable(@iya Iterable<? extends T> source) {
        Objects.requireNonNull(source, "source is null");
        return dxd.onAssembly(new z8b(source));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> fromMaybe(@iya nw9<T> maybe) {
        Objects.requireNonNull(maybe, "maybe is null");
        return dxd.onAssembly(new lx9(maybe));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> fromOptional(@iya Optional<T> optional) {
        Objects.requireNonNull(optional, "optional is null");
        return (c4b) optional.map(new Function() { // from class: y3b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return c4b.just(obj);
            }
        }).orElseGet(new Supplier() { // from class: z3b
            @Override // java.util.function.Supplier
            public final Object get() {
                return c4b.empty();
            }
        });
    }

    @zv1
    @o6e("none")
    @en0(ym0.UNBOUNDED_IN)
    @iya
    public static <T> c4b<T> fromPublisher(@iya p1d<? extends T> publisher) {
        Objects.requireNonNull(publisher, "publisher is null");
        return dxd.onAssembly(new b9b(publisher));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> fromRunnable(@iya Runnable run) {
        Objects.requireNonNull(run, "run is null");
        return dxd.onAssembly(new c9b(run));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> fromSingle(@iya n2f<T> source) {
        Objects.requireNonNull(source, "source is null");
        return dxd.onAssembly(new d3f(source));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> fromStream(@iya Stream<T> stream) {
        Objects.requireNonNull(stream, "stream is null");
        return dxd.onAssembly(new d9b(stream));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> fromSupplier(@iya sqf<? extends T> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return dxd.onAssembly(new e9b(supplier));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> generate(@iya tu2<jq4<T>> generator) {
        Objects.requireNonNull(generator, "generator is null");
        return generate(io6.nullSupplier(), u9b.simpleGenerator(generator), io6.emptyConsumer());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public static c4b<Long> interval(long initialDelay, long period, @iya TimeUnit unit) {
        return interval(initialDelay, period, unit, u6e.computation());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public static c4b<Long> intervalRange(long start, long count, long initialDelay, long period, @iya TimeUnit unit) {
        return intervalRange(start, count, initialDelay, period, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> just(@iya T item) {
        Objects.requireNonNull(item, "item is null");
        return dxd.onAssembly(new bab(item));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> merge(@iya Iterable<? extends deb<? extends T>> sources, int maxConcurrency, int bufferSize) {
        return fromIterable(sources).flatMap(io6.identity(), false, maxConcurrency, bufferSize);
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static <T> c4b<T> mergeArray(int maxConcurrency, int bufferSize, @iya deb<? extends T>... sources) {
        return fromArray(sources).flatMap(io6.identity(), false, maxConcurrency, bufferSize);
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static <T> c4b<T> mergeArrayDelayError(int maxConcurrency, int bufferSize, @iya deb<? extends T>... sources) {
        return fromArray(sources).flatMap(io6.identity(), true, maxConcurrency, bufferSize);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> mergeDelayError(@iya Iterable<? extends deb<? extends T>> sources) {
        return fromIterable(sources).flatMap(io6.identity(), true);
    }

    @iya
    @zv1
    @o6e("none")
    public static <T> c4b<T> never() {
        return dxd.onAssembly(abb.a);
    }

    @zv1
    @o6e("none")
    @iya
    public static c4b<Integer> range(int start, int count) {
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
            return dxd.onAssembly(new xbb(start, count));
        }
        throw new IllegalArgumentException("Integer overflow");
    }

    @zv1
    @o6e("none")
    @iya
    public static c4b<Long> rangeLong(long start, long count) {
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
            return dxd.onAssembly(new zbb(start, count));
        }
        throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<Boolean> sequenceEqual(@iya deb<? extends T> source1, @iya deb<? extends T> source2) {
        return sequenceEqual(source1, source2, e3b.equalsPredicate(), bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> switchOnNext(@iya deb<? extends deb<? extends T>> sources, int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new leb(sources, io6.identity(), bufferSize, false));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> switchOnNextDelayError(@iya deb<? extends deb<? extends T>> sources) {
        return switchOnNextDelayError(sources, bufferSize());
    }

    @iya
    private c4b<T> timeout0(long timeout, @iya TimeUnit unit, @h1b deb<? extends T> fallback, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new pfb(this, timeout, unit, scheduler, fallback));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public static c4b<Long> timer(long delay, @iya TimeUnit unit) {
        return timer(delay, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> unsafeCreate(@iya deb<T> onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        if (onSubscribe instanceof c4b) {
            throw new IllegalArgumentException("unsafeCreate(Observable) should be upgraded");
        }
        return dxd.onAssembly(new f9b(onSubscribe));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, D> c4b<T> using(@iya sqf<? extends D> resourceSupplier, @iya im6<? super D, ? extends deb<? extends T>> sourceSupplier, @iya tu2<? super D> resourceCleanup) {
        return using(resourceSupplier, sourceSupplier, resourceCleanup, true);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> wrap(@iya deb<T> source) {
        Objects.requireNonNull(source, "source is null");
        return source instanceof c4b ? dxd.onAssembly((c4b) source) : dxd.onAssembly(new f9b(source));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, R> c4b<R> zip(@iya Iterable<? extends deb<? extends T>> sources, @iya im6<? super Object[], ? extends R> zipper) {
        Objects.requireNonNull(zipper, "zipper is null");
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new sgb(null, sources, zipper, bufferSize(), false));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static <T, R> c4b<R> zipArray(@iya im6<? super Object[], ? extends R> zipper, boolean delayError, int bufferSize, @iya deb<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        Objects.requireNonNull(zipper, "zipper is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new sgb(sources, null, zipper, bufferSize, delayError));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<Boolean> all(@iya tqc<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new g4b(this, predicate));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> ambWith(@iya deb<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return ambArray(this, other);
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<Boolean> any(@iya tqc<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new m4b(this, predicate));
    }

    @iya
    @zv1
    @o6e("none")
    public final T blockingFirst() {
        k51 k51Var = new k51();
        subscribe(k51Var);
        T tBlockingGet = k51Var.blockingGet();
        if (tBlockingGet != null) {
            return tBlockingGet;
        }
        throw new NoSuchElementException();
    }

    @o6e("none")
    public final void blockingForEach(@iya tu2<? super T> onNext) {
        blockingForEach(onNext, bufferSize());
    }

    @iya
    @zv1
    @o6e("none")
    public final Iterable<T> blockingIterable() {
        return blockingIterable(bufferSize());
    }

    @iya
    @zv1
    @o6e("none")
    public final T blockingLast() {
        a61 a61Var = new a61();
        subscribe(a61Var);
        T tBlockingGet = a61Var.blockingGet();
        if (tBlockingGet != null) {
            return tBlockingGet;
        }
        throw new NoSuchElementException();
    }

    @iya
    @zv1
    @o6e("none")
    public final Iterable<T> blockingLatest() {
        return new j61(this);
    }

    @zv1
    @o6e("none")
    @iya
    public final Iterable<T> blockingMostRecent(@iya T initialItem) {
        Objects.requireNonNull(initialItem, "initialItem is null");
        return new l61(this, initialItem);
    }

    @iya
    @zv1
    @o6e("none")
    public final Iterable<T> blockingNext() {
        return new n61(this);
    }

    @iya
    @zv1
    @o6e("none")
    public final T blockingSingle() {
        T tBlockingGet = singleElement().blockingGet();
        if (tBlockingGet != null) {
            return tBlockingGet;
        }
        throw new NoSuchElementException();
    }

    @iya
    @zv1
    @o6e("none")
    public final Stream<T> blockingStream() {
        return blockingStream(bufferSize());
    }

    @o6e("none")
    public final void blockingSubscribe() {
        r4b.subscribe(this);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<List<T>> buffer(int count) {
        return buffer(count, count);
    }

    @iya
    @zv1
    @o6e("none")
    public final c4b<T> cache() {
        return cacheWithInitialCapacity(16);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> cacheWithInitialCapacity(int initialCapacity) {
        e3b.verifyPositive(initialCapacity, "initialCapacity");
        return dxd.onAssembly(new d5b(this, initialCapacity));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> c4b<U> cast(@iya Class<U> cls) {
        Objects.requireNonNull(cls, "clazz is null");
        return (c4b<U>) map(io6.castFunction(cls));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> oxe<U> collect(@iya sqf<? extends U> initialItemSupplier, @iya az0<? super U, ? super T> collector) {
        Objects.requireNonNull(initialItemSupplier, "initialItemSupplier is null");
        Objects.requireNonNull(collector, "collector is null");
        return dxd.onAssembly(new h5b(this, initialItemSupplier, collector));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> oxe<U> collectInto(@iya U initialItem, @iya az0<? super U, ? super T> collector) {
        Objects.requireNonNull(initialItem, "initialItem is null");
        return collect(io6.justSupplier(initialItem), collector);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> compose(@iya wfb<? super T, ? extends R> composer) {
        Objects.requireNonNull(composer, "composer is null");
        return wrap(composer.apply2(this));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMap(@iya im6<? super T, ? extends deb<? extends R>> mapper) {
        return concatMap(mapper, 2);
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 concatMapCompletable(@iya im6<? super T, ? extends zh2> mapper) {
        return concatMapCompletable(mapper, 2);
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 concatMapCompletableDelayError(@iya im6<? super T, ? extends zh2> mapper) {
        return concatMapCompletableDelayError(mapper, true, 2);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMapDelayError(@iya im6<? super T, ? extends deb<? extends R>> mapper) {
        return concatMapDelayError(mapper, true, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMapEager(@iya im6<? super T, ? extends deb<? extends R>> mapper) {
        return concatMapEager(mapper, Integer.MAX_VALUE, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMapEagerDelayError(@iya im6<? super T, ? extends deb<? extends R>> mapper, boolean tillTheEnd) {
        return concatMapEagerDelayError(mapper, tillTheEnd, Integer.MAX_VALUE, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> c4b<U> concatMapIterable(@iya im6<? super T, ? extends Iterable<? extends U>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new o8b(this, mapper));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMapMaybe(@iya im6<? super T, ? extends nw9<? extends R>> mapper) {
        return concatMapMaybe(mapper, 2);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMapMaybeDelayError(@iya im6<? super T, ? extends nw9<? extends R>> mapper) {
        return concatMapMaybeDelayError(mapper, true, 2);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMapSingle(@iya im6<? super T, ? extends n2f<? extends R>> mapper) {
        return concatMapSingle(mapper, 2);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMapSingleDelayError(@iya im6<? super T, ? extends n2f<? extends R>> mapper) {
        return concatMapSingleDelayError(mapper, true, 2);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMapStream(@iya im6<? super T, ? extends Stream<? extends R>> mapper) {
        return flatMapStream(mapper);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> concatWith(@iya deb<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return concat(this, other);
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<Boolean> contains(@iya Object item) {
        Objects.requireNonNull(item, "item is null");
        return any(io6.equalsWith(item));
    }

    @iya
    @zv1
    @o6e("none")
    public final oxe<Long> count() {
        return dxd.onAssembly(new j6b(this));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> c4b<T> debounce(@iya im6<? super T, ? extends deb<U>> debounceIndicator) {
        Objects.requireNonNull(debounceIndicator, "debounceIndicator is null");
        return dxd.onAssembly(new n6b(this, debounceIndicator));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> defaultIfEmpty(@iya T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return switchIfEmpty(just(defaultItem));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> c4b<T> delay(@iya im6<? super T, ? extends deb<U>> im6Var) {
        Objects.requireNonNull(im6Var, "itemDelayIndicator is null");
        return (c4b<T>) flatMap(u9b.itemDelay(im6Var));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> c4b<T> delaySubscription(@iya deb<U> subscriptionIndicator) {
        Objects.requireNonNull(subscriptionIndicator, "subscriptionIndicator is null");
        return dxd.onAssembly(new v6b(this, subscriptionIndicator));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> dematerialize(@iya im6<? super T, oza<R>> selector) {
        Objects.requireNonNull(selector, "selector is null");
        return dxd.onAssembly(new x6b(this, selector));
    }

    @iya
    @zv1
    @o6e("none")
    public final c4b<T> distinct() {
        return distinct(io6.identity(), io6.createHashSet());
    }

    @iya
    @zv1
    @o6e("none")
    public final c4b<T> distinctUntilChanged() {
        return distinctUntilChanged(io6.identity());
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> doAfterNext(@iya tu2<? super T> onAfterNext) {
        Objects.requireNonNull(onAfterNext, "onAfterNext is null");
        return dxd.onAssembly(new f7b(this, onAfterNext));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> doAfterTerminate(@iya k8 onAfterTerminate) {
        Objects.requireNonNull(onAfterTerminate, "onAfterTerminate is null");
        return doOnEach(io6.emptyConsumer(), io6.emptyConsumer(), io6.c, onAfterTerminate);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> doFinally(@iya k8 onFinally) {
        Objects.requireNonNull(onFinally, "onFinally is null");
        return dxd.onAssembly(new h7b(this, onFinally));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> doOnComplete(@iya k8 onComplete) {
        return doOnEach(io6.emptyConsumer(), io6.emptyConsumer(), onComplete, io6.c);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> doOnDispose(@iya k8 onDispose) {
        return doOnLifecycle(io6.emptyConsumer(), onDispose);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> doOnError(@iya tu2<? super Throwable> onError) {
        tu2<? super T> tu2VarEmptyConsumer = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return doOnEach(tu2VarEmptyConsumer, onError, k8Var, k8Var);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> doOnLifecycle(@iya tu2<? super o84> onSubscribe, @iya k8 onDispose) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        Objects.requireNonNull(onDispose, "onDispose is null");
        return dxd.onAssembly(new k7b(this, onSubscribe, onDispose));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> doOnNext(@iya tu2<? super T> onNext) {
        tu2<? super Throwable> tu2VarEmptyConsumer = io6.emptyConsumer();
        k8 k8Var = io6.c;
        return doOnEach(onNext, tu2VarEmptyConsumer, k8Var, k8Var);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> doOnSubscribe(@iya tu2<? super o84> onSubscribe) {
        return doOnLifecycle(onSubscribe, io6.c);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> doOnTerminate(@iya k8 onTerminate) {
        Objects.requireNonNull(onTerminate, "onTerminate is null");
        return doOnEach(io6.emptyConsumer(), io6.actionConsumer(onTerminate), onTerminate, io6.c);
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> elementAt(long index) {
        if (index >= 0) {
            return dxd.onAssembly(new p7b(this, index));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + index);
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> elementAtOrError(long index) {
        if (index >= 0) {
            return dxd.onAssembly(new r7b(this, index, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + index);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> filter(@iya tqc<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new a8b(this, predicate));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> first(@iya T defaultItem) {
        return elementAt(0L, defaultItem);
    }

    @iya
    @zv1
    @o6e("none")
    public final fr9<T> firstElement() {
        return elementAt(0L);
    }

    @iya
    @zv1
    @o6e("none")
    public final oxe<T> firstOrError() {
        return elementAtOrError(0L);
    }

    @iya
    @zv1
    @o6e("none")
    public final CompletionStage<T> firstOrErrorStage() {
        return (CompletionStage) subscribeWith(new b8b(false, null));
    }

    @zv1
    @o6e("none")
    @iya
    public final CompletionStage<T> firstStage(@h1b T defaultItem) {
        return (CompletionStage) subscribeWith(new b8b(true, defaultItem));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> flatMap(@iya im6<? super T, ? extends deb<? extends R>> mapper) {
        return flatMap((im6) mapper, false);
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 flatMapCompletable(@iya im6<? super T, ? extends zh2> mapper) {
        return flatMapCompletable(mapper, false);
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> c4b<U> flatMapIterable(@iya im6<? super T, ? extends Iterable<? extends U>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new o8b(this, mapper));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> flatMapMaybe(@iya im6<? super T, ? extends nw9<? extends R>> mapper) {
        return flatMapMaybe(mapper, false);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> flatMapSingle(@iya im6<? super T, ? extends n2f<? extends R>> mapper) {
        return flatMapSingle(mapper, false);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> flatMapStream(@iya im6<? super T, ? extends Stream<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new m8b(this, mapper));
    }

    @zv1
    @o6e("none")
    @iya
    public final o84 forEach(@iya tu2<? super T> onNext) {
        return subscribe(onNext);
    }

    @zv1
    @o6e("none")
    @iya
    public final o84 forEachWhile(@iya tqc<? super T> onNext) {
        return forEachWhile(onNext, io6.f, io6.c);
    }

    @zv1
    @o6e("none")
    @iya
    public final <K> c4b<hz6<K, T>> groupBy(@iya im6<? super T, ? extends K> im6Var) {
        return (c4b<hz6<K, T>>) groupBy(im6Var, io6.identity(), false, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final <TRight, TLeftEnd, TRightEnd, R> c4b<R> groupJoin(@iya deb<? extends TRight> other, @iya im6<? super T, ? extends deb<TLeftEnd>> leftEnd, @iya im6<? super TRight, ? extends deb<TRightEnd>> rightEnd, @iya ez0<? super T, ? super c4b<TRight>, ? extends R> resultSelector) {
        Objects.requireNonNull(other, "other is null");
        Objects.requireNonNull(leftEnd, "leftEnd is null");
        Objects.requireNonNull(rightEnd, "rightEnd is null");
        Objects.requireNonNull(resultSelector, "resultSelector is null");
        return dxd.onAssembly(new m9b(this, other, leftEnd, rightEnd, resultSelector));
    }

    @iya
    @zv1
    @o6e("none")
    public final c4b<T> hide() {
        return dxd.onAssembly(new o9b(this));
    }

    @iya
    @zv1
    @o6e("none")
    public final he2 ignoreElements() {
        return dxd.onAssembly(new s9b(this));
    }

    @iya
    @zv1
    @o6e("none")
    public final oxe<Boolean> isEmpty() {
        return all(io6.alwaysFalse());
    }

    @zv1
    @o6e("none")
    @iya
    public final <TRight, TLeftEnd, TRightEnd, R> c4b<R> join(@iya deb<? extends TRight> other, @iya im6<? super T, ? extends deb<TLeftEnd>> leftEnd, @iya im6<? super TRight, ? extends deb<TRightEnd>> rightEnd, @iya ez0<? super T, ? super TRight, ? extends R> resultSelector) {
        Objects.requireNonNull(other, "other is null");
        Objects.requireNonNull(leftEnd, "leftEnd is null");
        Objects.requireNonNull(rightEnd, "rightEnd is null");
        Objects.requireNonNull(resultSelector, "resultSelector is null");
        return dxd.onAssembly(new aab(this, other, leftEnd, rightEnd, resultSelector));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> last(@iya T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return dxd.onAssembly(new gab(this, defaultItem));
    }

    @iya
    @zv1
    @o6e("none")
    public final fr9<T> lastElement() {
        return dxd.onAssembly(new eab(this));
    }

    @iya
    @zv1
    @o6e("none")
    public final oxe<T> lastOrError() {
        return dxd.onAssembly(new gab(this, null));
    }

    @iya
    @zv1
    @o6e("none")
    public final CompletionStage<T> lastOrErrorStage() {
        return (CompletionStage) subscribeWith(new hab(false, null));
    }

    @zv1
    @o6e("none")
    @iya
    public final CompletionStage<T> lastStage(@h1b T defaultItem) {
        return (CompletionStage) subscribeWith(new hab(true, defaultItem));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> lift(@iya lbb<? extends R, ? super T> lifter) {
        Objects.requireNonNull(lifter, "lifter is null");
        return dxd.onAssembly(new iab(this, lifter));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> map(@iya im6<? super T, ? extends R> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new oab(this, mapper));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> mapOptional(@iya im6<? super T, Optional<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new rab(this, mapper));
    }

    @iya
    @zv1
    @o6e("none")
    public final c4b<oza<T>> materialize() {
        return dxd.onAssembly(new tab(this));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> mergeWith(@iya deb<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return merge(this, other);
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> observeOn(@iya e6e scheduler) {
        return observeOn(scheduler, false, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> c4b<U> ofType(@iya Class<U> clazz) {
        Objects.requireNonNull(clazz, "clazz is null");
        return filter(io6.isInstanceOf(clazz)).cast(clazz);
    }

    @iya
    @zv1
    @o6e("none")
    public final c4b<T> onErrorComplete() {
        return onErrorComplete(io6.alwaysTrue());
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> onErrorResumeNext(@iya im6<? super Throwable, ? extends deb<? extends T>> fallbackSupplier) {
        Objects.requireNonNull(fallbackSupplier, "fallbackSupplier is null");
        return dxd.onAssembly(new gbb(this, fallbackSupplier));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> onErrorResumeWith(@iya deb<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return onErrorResumeNext(io6.justFunction(fallback));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> onErrorReturn(@iya im6<? super Throwable, ? extends T> itemSupplier) {
        Objects.requireNonNull(itemSupplier, "itemSupplier is null");
        return dxd.onAssembly(new ibb(this, itemSupplier));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> onErrorReturnItem(@iya T item) {
        Objects.requireNonNull(item, "item is null");
        return onErrorReturn(io6.justFunction(item));
    }

    @iya
    @zv1
    @o6e("none")
    public final c4b<T> onTerminateDetach() {
        return dxd.onAssembly(new z6b(this));
    }

    @iya
    @zv1
    @o6e("none")
    public final qr2<T> publish() {
        return dxd.onAssembly((qr2) new pbb(this));
    }

    @zv1
    @o6e("none")
    @iya
    public final fr9<T> reduce(@iya ez0<T, T, T> reducer) {
        Objects.requireNonNull(reducer, "reducer is null");
        return dxd.onAssembly(new bcb(this, reducer));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> oxe<R> reduceWith(@iya sqf<R> seedSupplier, @iya ez0<R, ? super T, R> reducer) {
        Objects.requireNonNull(seedSupplier, "seedSupplier is null");
        Objects.requireNonNull(reducer, "reducer is null");
        return dxd.onAssembly(new ecb(this, seedSupplier, reducer));
    }

    @iya
    @zv1
    @o6e("none")
    public final c4b<T> repeat() {
        return repeat(Long.MAX_VALUE);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> repeatUntil(@iya j91 stop) {
        Objects.requireNonNull(stop, "stop is null");
        return dxd.onAssembly(new mcb(this, stop));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> repeatWhen(@iya im6<? super c4b<Object>, ? extends deb<?>> handler) {
        Objects.requireNonNull(handler, "handler is null");
        return dxd.onAssembly(new ocb(this, handler));
    }

    @iya
    @zv1
    @o6e("none")
    public final qr2<T> replay() {
        return qcb.createFrom(this);
    }

    @iya
    @zv1
    @o6e("none")
    public final c4b<T> retry() {
        return retry(Long.MAX_VALUE, io6.alwaysTrue());
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> retryUntil(@iya j91 stop) {
        Objects.requireNonNull(stop, "stop is null");
        return retry(Long.MAX_VALUE, io6.predicateReverseFor(stop));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> retryWhen(@iya im6<? super c4b<Throwable>, ? extends deb<?>> handler) {
        Objects.requireNonNull(handler, "handler is null");
        return dxd.onAssembly(new wcb(this, handler));
    }

    @o6e("none")
    public final void safeSubscribe(@iya wgb<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        if (observer instanceof k2e) {
            subscribe(observer);
        } else {
            subscribe(new k2e(observer));
        }
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<T> sample(long period, @iya TimeUnit unit) {
        return sample(period, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> scan(@iya ez0<T, T, T> accumulator) {
        Objects.requireNonNull(accumulator, "accumulator is null");
        return dxd.onAssembly(new edb(this, accumulator));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> scanWith(@iya sqf<R> seedSupplier, @iya ez0<R, ? super T, R> accumulator) {
        Objects.requireNonNull(seedSupplier, "seedSupplier is null");
        Objects.requireNonNull(accumulator, "accumulator is null");
        return dxd.onAssembly(new gdb(this, seedSupplier, accumulator));
    }

    @iya
    @zv1
    @o6e("none")
    public final c4b<T> serialize() {
        return dxd.onAssembly(new mdb(this));
    }

    @iya
    @zv1
    @o6e("none")
    public final c4b<T> share() {
        return publish().refCount();
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> single(@iya T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return dxd.onAssembly(new rdb(this, defaultItem));
    }

    @iya
    @zv1
    @o6e("none")
    public final fr9<T> singleElement() {
        return dxd.onAssembly(new pdb(this));
    }

    @iya
    @zv1
    @o6e("none")
    public final oxe<T> singleOrError() {
        return dxd.onAssembly(new rdb(this, null));
    }

    @iya
    @zv1
    @o6e("none")
    public final CompletionStage<T> singleOrErrorStage() {
        return (CompletionStage) subscribeWith(new sdb(false, null));
    }

    @zv1
    @o6e("none")
    @iya
    public final CompletionStage<T> singleStage(@h1b T defaultItem) {
        return (CompletionStage) subscribeWith(new sdb(true, defaultItem));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> skip(long count) {
        if (count >= 0) {
            return count == 0 ? dxd.onAssembly(this) : dxd.onAssembly(new udb(this, count));
        }
        throw new IllegalArgumentException("count >= 0 expected but it was " + count);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> skipLast(int count) {
        if (count >= 0) {
            return count == 0 ? dxd.onAssembly(this) : dxd.onAssembly(new wdb(this, count));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + count);
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> c4b<T> skipUntil(@iya deb<U> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new aeb(this, other));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> skipWhile(@iya tqc<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new ceb(this, predicate));
    }

    @iya
    @zv1
    @o6e("none")
    public final c4b<T> sorted() {
        return toList().toObservable().map(io6.listSorter(io6.naturalComparator())).flatMapIterable(io6.identity());
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> startWith(@iya zh2 other) {
        Objects.requireNonNull(other, "other is null");
        return concat(he2.wrap(other).toObservable(), this);
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public final c4b<T> startWithArray(@iya T... items) {
        c4b c4bVarFromArray = fromArray(items);
        return c4bVarFromArray == empty() ? dxd.onAssembly(this) : concatArray(c4bVarFromArray, this);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> startWithItem(@iya T item) {
        return concatArray(just(item), this);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> startWithIterable(@iya Iterable<? extends T> items) {
        return concatArray(fromIterable(items), this);
    }

    @iya
    @o6e("none")
    public final o84 subscribe() {
        return subscribe(io6.emptyConsumer(), io6.f, io6.c);
    }

    public abstract void subscribeActual(@iya wgb<? super T> observer);

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> subscribeOn(@iya e6e scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new heb(this, scheduler));
    }

    @zv1
    @o6e("none")
    @iya
    public final <E extends wgb<? super T>> E subscribeWith(E observer) {
        subscribe(observer);
        return observer;
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> switchIfEmpty(@iya deb<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new jeb(this, other));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> switchMap(@iya im6<? super T, ? extends deb<? extends R>> mapper) {
        return switchMap(mapper, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 switchMapCompletable(@iya im6<? super T, ? extends zh2> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new neb(this, mapper, false));
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 switchMapCompletableDelayError(@iya im6<? super T, ? extends zh2> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new neb(this, mapper, true));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> switchMapDelayError(@iya im6<? super T, ? extends deb<? extends R>> mapper) {
        return switchMapDelayError(mapper, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> switchMapMaybe(@iya im6<? super T, ? extends nw9<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new peb(this, mapper, false));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> switchMapMaybeDelayError(@iya im6<? super T, ? extends nw9<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new peb(this, mapper, true));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> switchMapSingle(@iya im6<? super T, ? extends n2f<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new reb(this, mapper, false));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> switchMapSingleDelayError(@iya im6<? super T, ? extends n2f<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new reb(this, mapper, true));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> take(long count) {
        if (count >= 0) {
            return dxd.onAssembly(new teb(this, count));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + count);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> takeLast(int count) {
        if (count >= 0) {
            if (count == 0) {
                return dxd.onAssembly(new q9b(this));
            }
            return count == 1 ? dxd.onAssembly(new xeb(this)) : dxd.onAssembly(new veb(this, count));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + count);
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> c4b<T> takeUntil(@iya deb<U> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new bfb(this, other));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> takeWhile(@iya tqc<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new ffb(this, predicate));
    }

    @iya
    @zv1
    @o6e("none")
    public final b0g<T> test() {
        b0g<T> b0gVar = new b0g<>();
        subscribe(b0gVar);
        return b0gVar;
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<T> throttleFirst(long windowDuration, @iya TimeUnit unit) {
        return throttleFirst(windowDuration, unit, u6e.computation());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<T> throttleLast(long intervalDuration, @iya TimeUnit unit) {
        return sample(intervalDuration, unit);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<T> throttleLatest(long timeout, @iya TimeUnit unit) {
        return throttleLatest(timeout, unit, u6e.computation(), false);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<T> throttleWithTimeout(long timeout, @iya TimeUnit unit) {
        return debounce(timeout, unit);
    }

    @iya
    @zv1
    @o6e("none")
    public final c4b<bcg<T>> timeInterval() {
        return timeInterval(TimeUnit.MILLISECONDS, u6e.computation());
    }

    @zv1
    @o6e("none")
    @iya
    public final <V> c4b<T> timeout(@iya im6<? super T, ? extends deb<V>> itemTimeoutIndicator) {
        return timeout0(null, itemTimeoutIndicator, null);
    }

    @iya
    @zv1
    @o6e("none")
    public final c4b<bcg<T>> timestamp() {
        return timestamp(TimeUnit.MILLISECONDS, u6e.computation());
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> R to(@iya e6b<T, ? extends R> converter) {
        Objects.requireNonNull(converter, "converter is null");
        return converter.apply(this);
    }

    @zv1
    @o6e("none")
    @en0(ym0.SPECIAL)
    @iya
    public final vw5<T> toFlowable(@iya cn0 strategy) {
        Objects.requireNonNull(strategy, "strategy is null");
        c26 c26Var = new c26(this);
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

    @iya
    @zv1
    @o6e("none")
    public final Future<T> toFuture() {
        return (Future) subscribeWith(new ep6());
    }

    @iya
    @zv1
    @o6e("none")
    public final oxe<List<T>> toList() {
        return toList(16);
    }

    @zv1
    @o6e("none")
    @iya
    public final <K> oxe<Map<K, T>> toMap(@iya im6<? super T, ? extends K> im6Var) {
        Objects.requireNonNull(im6Var, "keySelector is null");
        return (oxe<Map<K, T>>) collect(g57.asSupplier(), io6.toMapKeySelector(im6Var));
    }

    @zv1
    @o6e("none")
    @iya
    public final <K> oxe<Map<K, Collection<T>>> toMultimap(@iya im6<? super T, ? extends K> im6Var) {
        return (oxe<Map<K, Collection<T>>>) toMultimap(im6Var, io6.identity(), g57.asSupplier(), q60.asFunction());
    }

    @iya
    @zv1
    @o6e("none")
    public final oxe<List<T>> toSortedList() {
        return toSortedList(io6.naturalComparator());
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> unsubscribeOn(@iya e6e scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new zfb(this, scheduler));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<c4b<T>> window(long count) {
        return window(count, count, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final <U, R> c4b<R> withLatestFrom(@iya deb<? extends U> other, @iya ez0<? super T, ? super U, ? extends R> combiner) {
        Objects.requireNonNull(other, "other is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return dxd.onAssembly(new ogb(this, combiner, other));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U, R> c4b<R> zipWith(@iya Iterable<U> other, @iya ez0<? super T, ? super U, ? extends R> zipper) {
        Objects.requireNonNull(other, "other is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return dxd.onAssembly(new ugb(this, other, zipper));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, R> c4b<R> combineLatest(@iya Iterable<? extends deb<? extends T>> sources, @iya im6<? super Object[], ? extends R> combiner, int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        Objects.requireNonNull(combiner, "combiner is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new l5b(null, sources, combiner, bufferSize << 1, false));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, R> c4b<R> combineLatestArray(@iya deb<? extends T>[] sources, @iya im6<? super Object[], ? extends R> combiner, int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        Objects.requireNonNull(combiner, "combiner is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new l5b(sources, null, combiner, bufferSize << 1, false));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, R> c4b<R> combineLatestArrayDelayError(@iya deb<? extends T>[] sources, @iya im6<? super Object[], ? extends R> combiner, int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        Objects.requireNonNull(combiner, "combiner is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return sources.length == 0 ? empty() : dxd.onAssembly(new l5b(sources, null, combiner, bufferSize << 1, true));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, R> c4b<R> combineLatestDelayError(@iya Iterable<? extends deb<? extends T>> sources, @iya im6<? super Object[], ? extends R> combiner, int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        Objects.requireNonNull(combiner, "combiner is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new l5b(null, sources, combiner, bufferSize << 1, true));
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static <T> c4b<T> concatArrayEager(int maxConcurrency, int bufferSize, @iya deb<? extends T>... sources) {
        return fromArray(sources).concatMapEagerDelayError(io6.identity(), false, maxConcurrency, bufferSize);
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static <T> c4b<T> concatArrayEagerDelayError(int maxConcurrency, int bufferSize, @iya deb<? extends T>... sources) {
        return fromArray(sources).concatMapEagerDelayError(io6.identity(), true, maxConcurrency, bufferSize);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concatEager(@iya Iterable<? extends deb<? extends T>> sources, int maxConcurrency, int bufferSize) {
        return fromIterable(sources).concatMapEagerDelayError(io6.identity(), false, maxConcurrency, bufferSize);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concatEagerDelayError(@iya Iterable<? extends deb<? extends T>> sources, int maxConcurrency, int bufferSize) {
        return fromIterable(sources).concatMapEagerDelayError(io6.identity(), true, maxConcurrency, bufferSize);
    }

    @zv1
    @o6e("custom")
    @iya
    public static c4b<Long> interval(long initialDelay, long period, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new w9b(Math.max(0L, initialDelay), Math.max(0L, period), unit, scheduler));
    }

    @zv1
    @o6e("custom")
    @iya
    public static c4b<Long> intervalRange(long start, long count, long initialDelay, long period, @iya TimeUnit unit, @iya e6e scheduler) {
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
        return dxd.onAssembly(new y9b(start, j, Math.max(0L, initialDelay), Math.max(0L, period), unit, scheduler));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> merge(@iya Iterable<? extends deb<? extends T>> sources) {
        return fromIterable(sources).flatMap(io6.identity());
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static <T> c4b<T> mergeArray(@iya deb<? extends T>... sources) {
        return fromArray(sources).flatMap(io6.identity(), sources.length);
    }

    @zv1
    @o6e("none")
    @SafeVarargs
    @iya
    public static <T> c4b<T> mergeArrayDelayError(@iya deb<? extends T>... sources) {
        return fromArray(sources).flatMap(io6.identity(), true, sources.length);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> mergeDelayError(@iya Iterable<? extends deb<? extends T>> sources, int maxConcurrency, int bufferSize) {
        return fromIterable(sources).flatMap(io6.identity(), true, maxConcurrency, bufferSize);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<Boolean> sequenceEqual(@iya deb<? extends T> source1, @iya deb<? extends T> source2, @iya hz0<? super T, ? super T> isEqual) {
        return sequenceEqual(source1, source2, isEqual, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> switchOnNextDelayError(@iya deb<? extends deb<? extends T>> sources, int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new leb(sources, io6.identity(), bufferSize, true));
    }

    @zv1
    @o6e("custom")
    @iya
    public static c4b<Long> timer(long delay, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new rfb(Math.max(delay, 0L), unit, scheduler));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, D> c4b<T> using(@iya sqf<? extends D> resourceSupplier, @iya im6<? super D, ? extends deb<? extends T>> sourceSupplier, @iya tu2<? super D> resourceCleanup, boolean eager) {
        Objects.requireNonNull(resourceSupplier, "resourceSupplier is null");
        Objects.requireNonNull(sourceSupplier, "sourceSupplier is null");
        Objects.requireNonNull(resourceCleanup, "resourceCleanup is null");
        return dxd.onAssembly(new bgb(resourceSupplier, sourceSupplier, resourceCleanup, eager));
    }

    @o6e("none")
    public final void blockingForEach(@iya tu2<? super T> onNext, int capacityHint) {
        Objects.requireNonNull(onNext, "onNext is null");
        Iterator<T> it = blockingIterable(capacityHint).iterator();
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
    @iya
    public final Iterable<T> blockingIterable(int capacityHint) {
        e3b.verifyPositive(capacityHint, "capacityHint");
        return new h61(this, capacityHint);
    }

    @zv1
    @o6e("none")
    @iya
    public final Stream<T> blockingStream(int capacityHint) {
        Iterator<T> it = blockingIterable(capacityHint).iterator();
        Stream stream = StreamSupport.stream(Spliterators.spliteratorUnknownSize(it, 0), false);
        o84 o84Var = (o84) it;
        o84Var.getClass();
        return (Stream) stream.onClose(new sw5(o84Var));
    }

    @o6e("none")
    public final void blockingSubscribe(@iya tu2<? super T> onNext) {
        r4b.subscribe(this, onNext, io6.f, io6.c);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<List<T>> buffer(int i, int i2) {
        return (c4b<List<T>>) buffer(i, i2, q60.asSupplier());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMap(@iya im6<? super T, ? extends deb<? extends R>> mapper, int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        if (!(this instanceof w3e)) {
            return dxd.onAssembly(new n5b(this, mapper, bufferSize, yw4.IMMEDIATE));
        }
        Object obj = ((w3e) this).get();
        return obj == null ? empty() : cdb.scalarXMap(obj, mapper);
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 concatMapCompletable(@iya im6<? super T, ? extends zh2> mapper, int capacityHint) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(capacityHint, "capacityHint");
        return dxd.onAssembly(new p5b(this, mapper, yw4.IMMEDIATE, capacityHint));
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 concatMapCompletableDelayError(@iya im6<? super T, ? extends zh2> mapper, boolean tillTheEnd) {
        return concatMapCompletableDelayError(mapper, tillTheEnd, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMapDelayError(@iya im6<? super T, ? extends deb<? extends R>> mapper, boolean tillTheEnd, int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        if (!(this instanceof w3e)) {
            return dxd.onAssembly(new n5b(this, mapper, bufferSize, tillTheEnd ? yw4.END : yw4.BOUNDARY));
        }
        Object obj = ((w3e) this).get();
        return obj == null ? empty() : cdb.scalarXMap(obj, mapper);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMapEager(@iya im6<? super T, ? extends deb<? extends R>> mapper, int maxConcurrency, int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new r5b(this, mapper, yw4.IMMEDIATE, maxConcurrency, bufferSize));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMapEagerDelayError(@iya im6<? super T, ? extends deb<? extends R>> mapper, boolean tillTheEnd, int maxConcurrency, int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new r5b(this, mapper, tillTheEnd ? yw4.END : yw4.BOUNDARY, maxConcurrency, bufferSize));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMapMaybe(@iya im6<? super T, ? extends nw9<? extends R>> mapper, int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new t5b(this, mapper, yw4.IMMEDIATE, bufferSize));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMapMaybeDelayError(@iya im6<? super T, ? extends nw9<? extends R>> mapper, boolean tillTheEnd) {
        return concatMapMaybeDelayError(mapper, tillTheEnd, 2);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMapSingle(@iya im6<? super T, ? extends n2f<? extends R>> mapper, int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new w5b(this, mapper, yw4.IMMEDIATE, bufferSize));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMapSingleDelayError(@iya im6<? super T, ? extends n2f<? extends R>> mapper, boolean tillTheEnd) {
        return concatMapSingleDelayError(mapper, tillTheEnd, 2);
    }

    @zv1
    @o6e("none")
    @iya
    public final <K> c4b<T> distinct(@iya im6<? super T, K> keySelector) {
        return distinct(keySelector, io6.createHashSet());
    }

    @zv1
    @o6e("none")
    @iya
    public final <K> c4b<T> distinctUntilChanged(@iya im6<? super T, K> keySelector) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        return dxd.onAssembly(new d7b(this, keySelector, e3b.equalsPredicate()));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> flatMap(@iya im6<? super T, ? extends deb<? extends R>> mapper, boolean delayErrors) {
        return flatMap(mapper, delayErrors, Integer.MAX_VALUE);
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 flatMapCompletable(@iya im6<? super T, ? extends zh2> mapper, boolean delayErrors) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new h8b(this, mapper, delayErrors));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> flatMapMaybe(@iya im6<? super T, ? extends nw9<? extends R>> mapper, boolean delayErrors) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new j8b(this, mapper, delayErrors));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> flatMapSingle(@iya im6<? super T, ? extends n2f<? extends R>> mapper, boolean delayErrors) {
        Objects.requireNonNull(mapper, "mapper is null");
        return dxd.onAssembly(new l8b(this, mapper, delayErrors));
    }

    @zv1
    @o6e("none")
    @iya
    public final o84 forEachWhile(@iya tqc<? super T> onNext, @iya tu2<? super Throwable> onError) {
        return forEachWhile(onNext, onError, io6.c);
    }

    @zv1
    @o6e("none")
    @iya
    public final <K> c4b<hz6<K, T>> groupBy(@iya im6<? super T, ? extends K> im6Var, boolean z) {
        return (c4b<hz6<K, T>>) groupBy(im6Var, io6.identity(), z, bufferSize());
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> observeOn(@iya e6e scheduler, boolean delayError) {
        return observeOn(scheduler, delayError, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> onErrorComplete(@iya tqc<? super Throwable> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new ebb(this, predicate));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> publish(@iya im6<? super c4b<T>, ? extends deb<R>> selector) {
        Objects.requireNonNull(selector, "selector is null");
        return dxd.onAssembly(new tbb(this, selector));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> repeat(long times) {
        if (times >= 0) {
            return times == 0 ? empty() : dxd.onAssembly(new kcb(this, times));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + times);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> replay(@iya im6<? super c4b<T>, ? extends deb<R>> selector) {
        Objects.requireNonNull(selector, "selector is null");
        return qcb.multicastSelector(u9b.replaySupplier(this), selector);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> retry(@iya hz0<? super Integer, ? super Throwable> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return dxd.onAssembly(new scb(this, predicate));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<T> sample(long period, @iya TimeUnit unit, boolean emitLast) {
        return sample(period, unit, u6e.computation(), emitLast);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> sorted(@iya Comparator<? super T> comparator) {
        Objects.requireNonNull(comparator, "comparator is null");
        return toList().toObservable().map(io6.listSorter(comparator)).flatMapIterable(io6.identity());
    }

    @zv1
    @o6e("none")
    @iya
    public final o84 subscribe(@iya tu2<? super T> onNext) {
        return subscribe(onNext, io6.f, io6.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> switchMap(@iya im6<? super T, ? extends deb<? extends R>> mapper, int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        if (!(this instanceof w3e)) {
            return dxd.onAssembly(new leb(this, mapper, bufferSize, false));
        }
        Object obj = ((w3e) this).get();
        return obj == null ? empty() : cdb.scalarXMap(obj, mapper);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> switchMapDelayError(@iya im6<? super T, ? extends deb<? extends R>> mapper, int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        if (!(this instanceof w3e)) {
            return dxd.onAssembly(new leb(this, mapper, bufferSize, true));
        }
        Object obj = ((w3e) this).get();
        return obj == null ? empty() : cdb.scalarXMap(obj, mapper);
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> throttleFirst(long skipDuration, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new hfb(this, skipDuration, unit, scheduler));
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> throttleLast(long intervalDuration, @iya TimeUnit unit, @iya e6e scheduler) {
        return sample(intervalDuration, unit, scheduler);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<T> throttleLatest(long timeout, @iya TimeUnit unit, boolean emitLast) {
        return throttleLatest(timeout, unit, u6e.computation(), emitLast);
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> throttleWithTimeout(long timeout, @iya TimeUnit unit, @iya e6e scheduler) {
        return debounce(timeout, unit, scheduler);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<bcg<T>> timeInterval(@iya e6e scheduler) {
        return timeInterval(TimeUnit.MILLISECONDS, scheduler);
    }

    @zv1
    @o6e("none")
    @iya
    public final <V> c4b<T> timeout(@iya im6<? super T, ? extends deb<V>> itemTimeoutIndicator, @iya deb<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return timeout0(null, itemTimeoutIndicator, fallback);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<bcg<T>> timestamp(@iya e6e scheduler) {
        return timestamp(TimeUnit.MILLISECONDS, scheduler);
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<List<T>> toList(int capacityHint) {
        e3b.verifyPositive(capacityHint, "capacityHint");
        return dxd.onAssembly(new vfb(this, capacityHint));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<List<T>> toSortedList(@iya Comparator<? super T> comparator) {
        Objects.requireNonNull(comparator, "comparator is null");
        return (oxe<List<T>>) toList().map(io6.listSorter(comparator));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<c4b<T>> window(long count, long skip) {
        return window(count, skip, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concat(@iya deb<? extends deb<? extends T>> sources) {
        return concat(sources, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concatDelayError(@iya deb<? extends deb<? extends T>> sources) {
        return concatDelayError(sources, bufferSize(), true);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concatEager(@iya deb<? extends deb<? extends T>> sources) {
        return concatEager(sources, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concatEagerDelayError(@iya deb<? extends deb<? extends T>> sources) {
        return concatEagerDelayError(sources, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> error(@iya Throwable throwable) {
        Objects.requireNonNull(throwable, "throwable is null");
        return error((sqf<? extends Throwable>) io6.justSupplier(throwable));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> fromFuture(@iya Future<? extends T> future, long timeout, @iya TimeUnit unit) {
        Objects.requireNonNull(future, "future is null");
        Objects.requireNonNull(unit, "unit is null");
        return dxd.onAssembly(new w8b(future, timeout, unit));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> just(@iya T item1, @iya T item2) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        return fromArray(item1, item2);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> merge(@iya Iterable<? extends deb<? extends T>> sources, int maxConcurrency) {
        return fromIterable(sources).flatMap(io6.identity(), maxConcurrency);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> mergeDelayError(@iya Iterable<? extends deb<? extends T>> sources, int maxConcurrency) {
        return fromIterable(sources).flatMap(io6.identity(), true, maxConcurrency);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<Boolean> sequenceEqual(@iya deb<? extends T> source1, @iya deb<? extends T> source2, @iya hz0<? super T, ? super T> isEqual, int bufferSize) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(isEqual, "isEqual is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new ldb(source1, source2, isEqual, bufferSize));
    }

    @zv1
    @o6e("none")
    @iya
    public final T blockingSingle(@iya T defaultItem) {
        return single(defaultItem).blockingGet();
    }

    @o6e("none")
    public final void blockingSubscribe(@iya tu2<? super T> onNext, @iya tu2<? super Throwable> onError) {
        r4b.subscribe(this, onNext, onError, io6.c);
    }

    @zv1
    @o6e("none")
    @iya
    public final <U extends Collection<? super T>> c4b<U> buffer(int count, int skip, @iya sqf<U> bufferSupplier) {
        e3b.verifyPositive(count, "count");
        e3b.verifyPositive(skip, RadialViewGroup.D1);
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        return dxd.onAssembly(new u4b(this, count, skip, bufferSupplier));
    }

    @zv1
    @o6e("none")
    @iya
    public final he2 concatMapCompletableDelayError(@iya im6<? super T, ? extends zh2> mapper, boolean tillTheEnd, int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new p5b(this, mapper, tillTheEnd ? yw4.END : yw4.BOUNDARY, bufferSize));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMapMaybeDelayError(@iya im6<? super T, ? extends nw9<? extends R>> mapper, boolean tillTheEnd, int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new t5b(this, mapper, tillTheEnd ? yw4.END : yw4.BOUNDARY, bufferSize));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> concatMapSingleDelayError(@iya im6<? super T, ? extends n2f<? extends R>> mapper, boolean tillTheEnd, int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new w5b(this, mapper, tillTheEnd ? yw4.END : yw4.BOUNDARY, bufferSize));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> concatWith(@iya n2f<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new c6b(this, other));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<T> debounce(long timeout, @iya TimeUnit unit) {
        return debounce(timeout, unit, u6e.computation());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<T> delay(long time, @iya TimeUnit unit) {
        return delay(time, unit, u6e.computation(), false);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<T> delaySubscription(long time, @iya TimeUnit unit) {
        return delaySubscription(time, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @iya
    public final <K> c4b<T> distinct(@iya im6<? super T, K> keySelector, @iya sqf<? extends Collection<? super K>> collectionSupplier) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        Objects.requireNonNull(collectionSupplier, "collectionSupplier is null");
        return dxd.onAssembly(new b7b(this, keySelector, collectionSupplier));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<T> elementAt(long index, @iya T defaultItem) {
        if (index >= 0) {
            Objects.requireNonNull(defaultItem, "defaultItem is null");
            return dxd.onAssembly(new r7b(this, index, defaultItem));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + index);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> flatMap(@iya im6<? super T, ? extends deb<? extends R>> mapper, boolean delayErrors, int maxConcurrency) {
        return flatMap(mapper, delayErrors, maxConcurrency, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @iya
    public final <U, V> c4b<V> flatMapIterable(@iya im6<? super T, ? extends Iterable<? extends U>> im6Var, @iya ez0<? super T, ? super U, ? extends V> ez0Var) {
        Objects.requireNonNull(im6Var, "mapper is null");
        Objects.requireNonNull(ez0Var, "combiner is null");
        return (c4b<V>) flatMap(u9b.flatMapIntoIterable(im6Var), ez0Var, false, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final o84 forEachWhile(@iya tqc<? super T> onNext, @iya tu2<? super Throwable> onError, @iya k8 onComplete) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        yd6 yd6Var = new yd6(onNext, onError, onComplete);
        subscribe(yd6Var);
        return yd6Var;
    }

    @zv1
    @o6e("none")
    @iya
    public final <K, V> c4b<hz6<K, V>> groupBy(@iya im6<? super T, ? extends K> keySelector, im6<? super T, ? extends V> valueSelector) {
        return groupBy(keySelector, valueSelector, false, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> mergeWith(@iya n2f<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new zab(this, other));
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> observeOn(@iya e6e scheduler, boolean delayError, int bufferSize) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new dbb(this, scheduler, delayError, bufferSize));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> oxe<R> reduce(R seed, @iya ez0<R, ? super T, R> reducer) {
        Objects.requireNonNull(seed, "seed is null");
        Objects.requireNonNull(reducer, "reducer is null");
        return dxd.onAssembly(new dcb(this, seed, reducer));
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> sample(long period, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new ycb(this, period, unit, scheduler, false));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> scan(@iya R initialValue, @iya ez0<R, ? super T, R> accumulator) {
        Objects.requireNonNull(initialValue, "initialValue is null");
        return scanWith(io6.justSupplier(initialValue), accumulator);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> startWith(@iya n2f<T> other) {
        Objects.requireNonNull(other, "other is null");
        return concat(oxe.wrap(other).toObservable(), this);
    }

    @zv1
    @o6e("none")
    @iya
    public final o84 subscribe(@iya tu2<? super T> onNext, @iya tu2<? super Throwable> onError) {
        return subscribe(onNext, onError, io6.c);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> take(long time, @iya TimeUnit unit) {
        return takeUntil(timer(time, unit));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> takeUntil(@iya tqc<? super T> stopPredicate) {
        Objects.requireNonNull(stopPredicate, "stopPredicate is null");
        return dxd.onAssembly(new dfb(this, stopPredicate));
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
    @o6e("custom")
    @iya
    public final c4b<T> throttleLatest(long timeout, @iya TimeUnit unit, @iya e6e scheduler) {
        return throttleLatest(timeout, unit, scheduler, false);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<bcg<T>> timeInterval(@iya TimeUnit unit) {
        return timeInterval(unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<bcg<T>> timestamp(@iya TimeUnit unit) {
        return timestamp(unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @iya
    public final <K, V> oxe<Map<K, V>> toMap(@iya im6<? super T, ? extends K> im6Var, @iya im6<? super T, ? extends V> im6Var2) {
        Objects.requireNonNull(im6Var, "keySelector is null");
        Objects.requireNonNull(im6Var2, "valueSelector is null");
        return (oxe<Map<K, V>>) collect(g57.asSupplier(), io6.toMapKeyValueSelector(im6Var, im6Var2));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<c4b<T>> window(long count, long skip, int bufferSize) {
        e3b.verifyPositive(count, "count");
        e3b.verifyPositive(skip, RadialViewGroup.D1);
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new egb(this, count, skip, bufferSize));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concat(@iya deb<? extends deb<? extends T>> sources, int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new n5b(sources, io6.identity(), bufferSize, yw4.IMMEDIATE));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concatDelayError(@iya deb<? extends deb<? extends T>> sources, int bufferSize, boolean tillTheEnd) {
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(bufferSize, "bufferSize is null");
        return dxd.onAssembly(new n5b(sources, io6.identity(), bufferSize, tillTheEnd ? yw4.END : yw4.BOUNDARY));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concatEager(@iya deb<? extends deb<? extends T>> sources, int maxConcurrency, int bufferSize) {
        return wrap(sources).concatMapEager(io6.identity(), maxConcurrency, bufferSize);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concatEagerDelayError(@iya deb<? extends deb<? extends T>> sources, int maxConcurrency, int bufferSize) {
        return wrap(sources).concatMapEagerDelayError(io6.identity(), true, maxConcurrency, bufferSize);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> merge(@iya deb<? extends deb<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new d8b(sources, io6.identity(), false, Integer.MAX_VALUE, bufferSize()));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> mergeDelayError(@iya deb<? extends deb<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return dxd.onAssembly(new d8b(sources, io6.identity(), true, Integer.MAX_VALUE, bufferSize()));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> switchOnNext(@iya deb<? extends deb<? extends T>> sources) {
        return switchOnNext(sources, bufferSize());
    }

    @iya
    private <U, V> c4b<T> timeout0(@iya deb<U> firstTimeoutIndicator, @iya im6<? super T, ? extends deb<V>> itemTimeoutIndicator, @h1b deb<? extends T> fallback) {
        Objects.requireNonNull(itemTimeoutIndicator, "itemTimeoutIndicator is null");
        return dxd.onAssembly(new nfb(this, firstTimeoutIndicator, itemTimeoutIndicator, fallback));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, R> c4b<R> zip(@iya Iterable<? extends deb<? extends T>> sources, @iya im6<? super Object[], ? extends R> zipper, boolean delayError, int bufferSize) {
        Objects.requireNonNull(zipper, "zipper is null");
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new sgb(null, sources, zipper, bufferSize, delayError));
    }

    @o6e("none")
    public final void blockingSubscribe(@iya tu2<? super T> onNext, @iya tu2<? super Throwable> onError, @iya k8 onComplete) {
        r4b.subscribe(this, onNext, onError, onComplete);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R, A> oxe<R> collect(@iya Collector<? super T, A, R> collector) {
        Objects.requireNonNull(collector, "collector is null");
        return dxd.onAssembly(new j5b(this, collector));
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> debounce(long timeout, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new p6b(this, timeout, unit, scheduler));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<T> delay(long time, @iya TimeUnit unit, boolean delayError) {
        return delay(time, unit, u6e.computation(), delayError);
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> delaySubscription(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return delaySubscription(timer(time, unit, scheduler));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> distinctUntilChanged(@iya hz0<? super T, ? super T> comparer) {
        Objects.requireNonNull(comparer, "comparer is null");
        return dxd.onAssembly(new d7b(this, io6.identity(), comparer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> flatMap(@iya im6<? super T, ? extends deb<? extends R>> mapper, boolean delayErrors, int maxConcurrency, int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        e3b.verifyPositive(bufferSize, "bufferSize");
        if (this instanceof w3e) {
            Object obj = ((w3e) this).get();
            if (obj == null) {
                return empty();
            }
            return cdb.scalarXMap(obj, mapper);
        }
        return dxd.onAssembly(new d8b(this, mapper, delayErrors, maxConcurrency, bufferSize));
    }

    @zv1
    @o6e("none")
    @iya
    public final <K, V> c4b<hz6<K, V>> groupBy(@iya im6<? super T, ? extends K> keySelector, @iya im6<? super T, ? extends V> valueSelector, boolean delayError) {
        return groupBy(keySelector, valueSelector, delayError, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> replay(@iya im6<? super c4b<T>, ? extends deb<R>> selector, int bufferSize) {
        Objects.requireNonNull(selector, "selector is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return qcb.multicastSelector(u9b.replaySupplier(this, bufferSize, false), selector);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> retry(long times) {
        return retry(times, io6.alwaysTrue());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<T> skip(long time, @iya TimeUnit unit) {
        return skipUntil(timer(time, unit));
    }

    @zv1
    @o6e("io.reactivex:trampoline")
    @iya
    public final c4b<T> skipLast(long time, @iya TimeUnit unit) {
        return skipLast(time, unit, u6e.trampoline(), false, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final o84 subscribe(@iya tu2<? super T> onNext, @iya tu2<? super Throwable> onError, @iya k8 onComplete) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        dh8 dh8Var = new dh8(onNext, onError, onComplete, io6.emptyConsumer());
        subscribe(dh8Var);
        return dh8Var;
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> take(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return takeUntil(timer(time, unit, scheduler));
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> throttleLatest(long timeout, @iya TimeUnit unit, @iya e6e scheduler, boolean emitLast) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new jfb(this, timeout, unit, scheduler, emitLast));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<bcg<T>> timeInterval(@iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new lfb(this, unit, scheduler));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<T> timeout(long timeout, @iya TimeUnit unit) {
        return timeout0(timeout, unit, null, u6e.computation());
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<bcg<T>> timestamp(@iya TimeUnit timeUnit, @iya e6e e6eVar) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(e6eVar, "scheduler is null");
        return (c4b<bcg<T>>) map(io6.timestampWith(timeUnit, e6eVar));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U extends Collection<? super T>> oxe<U> toList(@iya sqf<U> collectionSupplier) {
        Objects.requireNonNull(collectionSupplier, "collectionSupplier is null");
        return dxd.onAssembly(new vfb(this, collectionSupplier));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<List<T>> toSortedList(@iya Comparator<? super T> comparator, int i) {
        Objects.requireNonNull(comparator, "comparator is null");
        return (oxe<List<T>>) toList(i).map(io6.listSorter(comparator));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @iya
    public final <T1, T2, R> c4b<R> withLatestFrom(@iya deb<T1> source1, @iya deb<T2> source2, @iya zm6<? super T, ? super T1, ? super T2, R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return withLatestFrom((deb<?>[]) new deb[]{source1, source2}, io6.toFunction(combiner));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U, R> c4b<R> zipWith(@iya deb<? extends U> other, @iya ez0<? super T, ? super U, ? extends R> zipper) {
        Objects.requireNonNull(other, "other is null");
        return zip(this, other, zipper);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, S> c4b<T> generate(@iya sqf<S> initialState, @iya az0<S, jq4<T>> generator) {
        Objects.requireNonNull(generator, "generator is null");
        return generate(initialState, u9b.simpleBiGenerator(generator), io6.emptyConsumer());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public static c4b<Long> interval(long period, @iya TimeUnit unit) {
        return interval(period, period, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @iya
    public final T blockingFirst(@iya T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        k51 k51Var = new k51();
        subscribe(k51Var);
        T tBlockingGet = k51Var.blockingGet();
        return tBlockingGet != null ? tBlockingGet : defaultItem;
    }

    @zv1
    @o6e("none")
    @iya
    public final T blockingLast(@iya T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        a61 a61Var = new a61();
        subscribe(a61Var);
        T tBlockingGet = a61Var.blockingGet();
        return tBlockingGet != null ? tBlockingGet : defaultItem;
    }

    @o6e("none")
    public final void blockingSubscribe(@iya wgb<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        r4b.subscribe(this, observer);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> concatWith(@iya nw9<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new a6b(this, other));
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> delay(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return delay(time, unit, scheduler, false);
    }

    @zv1
    @o6e("none")
    @iya
    public final <K, V> c4b<hz6<K, V>> groupBy(@iya im6<? super T, ? extends K> keySelector, @iya im6<? super T, ? extends V> valueSelector, boolean delayError, int bufferSize) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        Objects.requireNonNull(valueSelector, "valueSelector is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new k9b(this, keySelector, valueSelector, bufferSize, delayError));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> mergeWith(@iya nw9<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new xab(this, other));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> retry(long times, @iya tqc<? super Throwable> predicate) {
        if (times >= 0) {
            Objects.requireNonNull(predicate, "predicate is null");
            return dxd.onAssembly(new ucb(this, times, predicate));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + times);
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> skip(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return skipUntil(timer(time, unit, scheduler));
    }

    @zv1
    @o6e("io.reactivex:trampoline")
    @iya
    public final c4b<T> skipLast(long time, @iya TimeUnit unit, boolean delayError) {
        return skipLast(time, unit, u6e.trampoline(), delayError, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> startWith(@iya nw9<T> other) {
        Objects.requireNonNull(other, "other is null");
        return concat(fr9.wrap(other).toObservable(), this);
    }

    @zv1
    @o6e("io.reactivex:trampoline")
    @iya
    public final c4b<T> takeLast(long count, long time, @iya TimeUnit unit) {
        return takeLast(count, time, unit, u6e.trampoline(), false, bufferSize());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<T> timeout(long timeout, @iya TimeUnit unit, @iya deb<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return timeout0(timeout, unit, fallback, u6e.computation());
    }

    @zv1
    @o6e("none")
    @iya
    public final <K, V> oxe<Map<K, Collection<V>>> toMultimap(@iya im6<? super T, ? extends K> keySelector, im6<? super T, ? extends V> valueSelector) {
        return toMultimap(keySelector, valueSelector, g57.asSupplier(), q60.asFunction());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, R> c4b<R> combineLatest(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya ez0<? super T1, ? super T2, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray(new deb[]{source1, source2}, io6.toFunction(combiner), bufferSize());
    }

    @zv1
    @o6e("custom")
    @iya
    public static c4b<Long> interval(long period, @iya TimeUnit unit, @iya e6e scheduler) {
        return interval(period, period, unit, scheduler);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> just(@iya T item1, @iya T item2, @iya T item3) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        return fromArray(item1, item2, item3);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> merge(@iya deb<? extends deb<? extends T>> sources, int maxConcurrency) {
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        return dxd.onAssembly(new d8b(sources, io6.identity(), false, maxConcurrency, bufferSize()));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> mergeDelayError(@iya deb<? extends deb<? extends T>> sources, int maxConcurrency) {
        Objects.requireNonNull(sources, "sources is null");
        e3b.verifyPositive(maxConcurrency, "maxConcurrency");
        return dxd.onAssembly(new d8b(sources, io6.identity(), true, maxConcurrency, bufferSize()));
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> delay(long time, @iya TimeUnit unit, @iya e6e scheduler, boolean delayError) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new t6b(this, time, unit, scheduler, delayError));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> doOnEach(@iya tu2<? super oza<T>> onNotification) {
        Objects.requireNonNull(onNotification, "onNotification is null");
        return doOnEach(io6.notificationOnNext(onNotification), io6.notificationOnError(onNotification), io6.notificationOnComplete(onNotification), io6.c);
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> sample(long period, @iya TimeUnit unit, @iya e6e scheduler, boolean emitLast) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new ycb(this, period, unit, scheduler, emitLast));
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> skipLast(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return skipLast(time, unit, scheduler, false, bufferSize());
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> takeLast(long count, long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return takeLast(count, time, unit, scheduler, false, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @iya
    public final <K, V> oxe<Map<K, V>> toMap(@iya im6<? super T, ? extends K> im6Var, @iya im6<? super T, ? extends V> im6Var2, @iya sqf<? extends Map<K, V>> sqfVar) {
        Objects.requireNonNull(im6Var, "keySelector is null");
        Objects.requireNonNull(im6Var2, "valueSelector is null");
        Objects.requireNonNull(sqfVar, "mapSupplier is null");
        return (oxe<Map<K, V>>) collect(sqfVar, io6.toMapKeyValueSelector(im6Var, im6Var2));
    }

    @zv1
    @o6e("none")
    @iya
    public final oxe<List<T>> toSortedList(int capacityHint) {
        return toSortedList(io6.naturalComparator(), capacityHint);
    }

    @zv1
    @o6e("none")
    @iya
    public final <U, R> c4b<R> zipWith(@iya deb<? extends U> other, @iya ez0<? super T, ? super U, ? extends R> zipper, boolean delayError) {
        return zip(this, other, zipper, delayError);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concat(@iya deb<? extends T> source1, deb<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return concatArray(source1, source2);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, S> c4b<T> generate(@iya sqf<S> initialState, @iya az0<S, jq4<T>> generator, @iya tu2<? super S> disposeState) {
        Objects.requireNonNull(generator, "generator is null");
        return generate(initialState, u9b.simpleBiGenerator(generator), disposeState);
    }

    @zv1
    @o6e("none")
    @iya
    public final <U extends Collection<? super T>> c4b<U> buffer(int count, @iya sqf<U> bufferSupplier) {
        return buffer(count, count, bufferSupplier);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> concatWith(@iya zh2 other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new y5b(this, other));
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> mergeWith(@iya zh2 other) {
        Objects.requireNonNull(other, "other is null");
        return dxd.onAssembly(new vab(this, other));
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> replay(@iya im6<? super c4b<T>, ? extends deb<R>> selector, int bufferSize, boolean eagerTruncate) {
        Objects.requireNonNull(selector, "selector is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return qcb.multicastSelector(u9b.replaySupplier(this, bufferSize, eagerTruncate), selector);
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> skipLast(long time, @iya TimeUnit unit, @iya e6e scheduler, boolean delayError) {
        return skipLast(time, unit, scheduler, delayError, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> startWith(@iya deb<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return concatArray(other, this);
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> takeLast(long count, long time, @iya TimeUnit unit, @iya e6e scheduler, boolean delayError, int bufferSize) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        if (count >= 0) {
            return dxd.onAssembly(new zeb(this, count, time, unit, scheduler, bufferSize, delayError));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + count);
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> timeout(long timeout, @iya TimeUnit unit, @iya e6e scheduler, @iya deb<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return timeout0(timeout, unit, fallback, scheduler);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<c4b<T>> window(long timespan, long timeskip, @iya TimeUnit unit) {
        return window(timespan, timeskip, unit, u6e.computation(), bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final <U, R> c4b<R> zipWith(@iya deb<? extends U> other, @iya ez0<? super T, ? super U, ? extends R> zipper, boolean delayError, int bufferSize) {
        return zip(this, other, zipper, delayError, bufferSize);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> oxe<Boolean> sequenceEqual(@iya deb<? extends T> source1, @iya deb<? extends T> source2, int bufferSize) {
        return sequenceEqual(source1, source2, e3b.equalsPredicate(), bufferSize);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, R> c4b<R> zip(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya ez0<? super T1, ? super T2, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), false, bufferSize(), source1, source2);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<List<T>> buffer(long j, long j2, @iya TimeUnit timeUnit) {
        return (c4b<List<T>>) buffer(j, j2, timeUnit, u6e.computation(), q60.asSupplier());
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> retry(@iya tqc<? super Throwable> predicate) {
        return retry(Long.MAX_VALUE, predicate);
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> skipLast(long time, @iya TimeUnit unit, @iya e6e scheduler, boolean delayError, int bufferSize) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new ydb(this, time, unit, scheduler, bufferSize << 1, delayError));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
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
    @iya
    public final c4b<c4b<T>> window(long timespan, long timeskip, @iya TimeUnit unit, @iya e6e scheduler) {
        return window(timespan, timeskip, unit, scheduler, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, S> c4b<T> generate(@iya sqf<S> initialState, @iya ez0<S, jq4<T>, S> generator) {
        return generate(initialState, generator, io6.emptyConsumer());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> merge(@iya deb<? extends T> source1, @iya deb<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return fromArray(source1, source2).flatMap(io6.identity(), false, 2);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> mergeDelayError(@iya deb<? extends T> source1, @iya deb<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return fromArray(source1, source2).flatMap(io6.identity(), true, 2);
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<List<T>> buffer(long j, long j2, @iya TimeUnit timeUnit, @iya e6e e6eVar) {
        return (c4b<List<T>>) buffer(j, j2, timeUnit, e6eVar, q60.asSupplier());
    }

    @zv1
    @o6e("custom")
    @iya
    public final <R> c4b<R> concatMap(@iya im6<? super T, ? extends deb<? extends R>> mapper, int bufferSize, @iya e6e scheduler) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new u5b(this, mapper, bufferSize, yw4.IMMEDIATE, scheduler));
    }

    @zv1
    @o6e("custom")
    @iya
    public final <R> c4b<R> concatMapDelayError(@iya im6<? super T, ? extends deb<? extends R>> mapper, boolean tillTheEnd, int bufferSize, @iya e6e scheduler) {
        Objects.requireNonNull(mapper, "mapper is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new u5b(this, mapper, bufferSize, tillTheEnd ? yw4.END : yw4.BOUNDARY, scheduler));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @iya
    public final <U, V> c4b<T> delay(@iya deb<U> subscriptionIndicator, @iya im6<? super T, ? extends deb<V>> itemDelayIndicator) {
        return delaySubscription(subscriptionIndicator).delay(itemDelayIndicator);
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> c4b<T> sample(@iya deb<U> sampler) {
        Objects.requireNonNull(sampler, "sampler is null");
        return dxd.onAssembly(new adb(this, sampler, false));
    }

    @iya
    @o6e("none")
    public final o84 subscribe(@iya tu2<? super T> onNext, @iya tu2<? super Throwable> onError, @iya k8 onComplete, @iya v84 container) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        Objects.requireNonNull(container, "container is null");
        r84 r84Var = new r84(container, onNext, onError, onComplete);
        container.add(r84Var);
        subscribe(r84Var);
        return r84Var;
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> timeout(long timeout, @iya TimeUnit unit, @iya e6e scheduler) {
        return timeout0(timeout, unit, null, scheduler);
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<c4b<T>> window(long timespan, long timeskip, @iya TimeUnit unit, @iya e6e scheduler, int bufferSize) {
        e3b.verifyPositive(timespan, "timespan");
        e3b.verifyPositive(timeskip, "timeskip");
        e3b.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(unit, "unit is null");
        return dxd.onAssembly(new mgb(this, timespan, timeskip, unit, scheduler, Long.MAX_VALUE, bufferSize, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @iya
    public final <T1, T2, T3, R> c4b<R> withLatestFrom(@iya deb<T1> source1, @iya deb<T2> source2, @iya deb<T3> source3, @iya dn6<? super T, ? super T1, ? super T2, ? super T3, R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return withLatestFrom((deb<?>[]) new deb[]{source1, source2, source3}, io6.toFunction(combiner));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, R> c4b<R> combineLatest(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya deb<? extends T3> source3, @iya zm6<? super T1, ? super T2, ? super T3, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray(new deb[]{source1, source2, source3}, io6.toFunction(combiner), bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concat(@iya deb<? extends T> source1, @iya deb<? extends T> source2, @iya deb<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return concatArray(source1, source2, source3);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T, S> c4b<T> generate(@iya sqf<S> initialState, @iya ez0<S, jq4<T>, S> generator, @iya tu2<? super S> disposeState) {
        Objects.requireNonNull(initialState, "initialState is null");
        Objects.requireNonNull(generator, "generator is null");
        Objects.requireNonNull(disposeState, "disposeState is null");
        return dxd.onAssembly(new i9b(initialState, generator, disposeState));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> just(@iya T item1, @iya T item2, @iya T item3, @iya T item4) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        return fromArray(item1, item2, item3, item4);
    }

    @zv1
    @o6e("custom")
    @iya
    public final <U extends Collection<? super T>> c4b<U> buffer(long timespan, long timeskip, @iya TimeUnit unit, @iya e6e scheduler, @iya sqf<U> bufferSupplier) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        return dxd.onAssembly(new b5b(this, timespan, timeskip, unit, scheduler, bufferSupplier, Integer.MAX_VALUE, false));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final <R> c4b<R> replay(@iya im6<? super c4b<T>, ? extends deb<R>> selector, int bufferSize, long time, @iya TimeUnit unit) {
        return replay(selector, bufferSize, time, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @iya
    public final <U, V> c4b<T> timeout(@iya deb<U> firstTimeoutIndicator, @iya im6<? super T, ? extends deb<V>> itemTimeoutIndicator) {
        Objects.requireNonNull(firstTimeoutIndicator, "firstTimeoutIndicator is null");
        return timeout0(firstTimeoutIndicator, itemTimeoutIndicator, null);
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> doOnEach(@iya wgb<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        return doOnEach(u9b.observerOnNext(observer), u9b.observerOnError(observer), u9b.observerOnComplete(observer), io6.c);
    }

    @zv1
    @o6e("custom")
    @iya
    public final <R> c4b<R> replay(@iya im6<? super c4b<T>, ? extends deb<R>> selector, int bufferSize, long time, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(selector, "selector is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return qcb.multicastSelector(u9b.replaySupplier(this, bufferSize, time, unit, scheduler, false), selector);
    }

    @zv1
    @o6e("none")
    @iya
    public final <U> c4b<T> sample(@iya deb<U> sampler, boolean emitLast) {
        Objects.requireNonNull(sampler, "sampler is null");
        return dxd.onAssembly(new adb(this, sampler, emitLast));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> merge(@iya deb<? extends T> source1, @iya deb<? extends T> source2, @iya deb<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return fromArray(source1, source2, source3).flatMap(io6.identity(), false, 3);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> mergeDelayError(@iya deb<? extends T> source1, @iya deb<? extends T> source2, @iya deb<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return fromArray(source1, source2, source3).flatMap(io6.identity(), true, 3);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, R> c4b<R> zip(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya ez0<? super T1, ? super T2, ? extends R> zipper, boolean delayError) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), delayError, bufferSize(), source1, source2);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> flatMap(@iya im6<? super T, ? extends deb<? extends R>> onNextMapper, @iya im6<? super Throwable, ? extends deb<? extends R>> onErrorMapper, @iya sqf<? extends deb<? extends R>> onCompleteSupplier) {
        Objects.requireNonNull(onNextMapper, "onNextMapper is null");
        Objects.requireNonNull(onErrorMapper, "onErrorMapper is null");
        Objects.requireNonNull(onCompleteSupplier, "onCompleteSupplier is null");
        return merge(new qab(this, onNextMapper, onErrorMapper, onCompleteSupplier));
    }

    @zv1
    @o6e("io.reactivex:trampoline")
    @iya
    public final c4b<T> takeLast(long time, @iya TimeUnit unit) {
        return takeLast(time, unit, u6e.trampoline(), false, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final <U, V> c4b<T> timeout(@iya deb<U> firstTimeoutIndicator, @iya im6<? super T, ? extends deb<V>> itemTimeoutIndicator, @iya deb<? extends T> fallback) {
        Objects.requireNonNull(firstTimeoutIndicator, "firstTimeoutIndicator is null");
        Objects.requireNonNull(fallback, "fallback is null");
        return timeout0(firstTimeoutIndicator, itemTimeoutIndicator, fallback);
    }

    @zv1
    @o6e("io.reactivex:trampoline")
    @iya
    public final c4b<T> takeLast(long time, @iya TimeUnit unit, boolean delayError) {
        return takeLast(time, unit, u6e.trampoline(), delayError, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final <K, V> oxe<Map<K, Collection<V>>> toMultimap(@iya im6<? super T, ? extends K> keySelector, @iya im6<? super T, ? extends V> valueSelector, @iya sqf<Map<K, Collection<V>>> mapSupplier) {
        return toMultimap(keySelector, valueSelector, mapSupplier, q60.asFunction());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> concat(@iya deb<? extends T> source1, @iya deb<? extends T> source2, @iya deb<? extends T> source3, @iya deb<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return concatArray(source1, source2, source3, source4);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<List<T>> buffer(long timespan, @iya TimeUnit unit) {
        return buffer(timespan, unit, u6e.computation(), Integer.MAX_VALUE);
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> takeLast(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        return takeLast(time, unit, scheduler, false, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, T4, R> c4b<R> combineLatest(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya deb<? extends T3> source3, @iya deb<? extends T4> source4, @iya dn6<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray(new deb[]{source1, source2, source3, source4}, io6.toFunction(combiner), bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> just(@iya T item1, @iya T item2, @iya T item3, @iya T item4, @iya T item5) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        Objects.requireNonNull(item5, "item5 is null");
        return fromArray(item1, item2, item3, item4, item5);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<List<T>> buffer(long timespan, @iya TimeUnit unit, int count) {
        return buffer(timespan, unit, u6e.computation(), count);
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> takeLast(long time, @iya TimeUnit unit, @iya e6e scheduler, boolean delayError) {
        return takeLast(time, unit, scheduler, delayError, bufferSize());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<c4b<T>> window(long timespan, @iya TimeUnit unit) {
        return window(timespan, unit, u6e.computation(), Long.MAX_VALUE, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    @o6e("none")
    @iya
    public final <T1, T2, T3, T4, R> c4b<R> withLatestFrom(@iya deb<T1> source1, @iya deb<T2> source2, @iya deb<T3> source3, @iya deb<T4> source4, @iya gn6<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return withLatestFrom((deb<?>[]) new deb[]{source1, source2, source3, source4}, io6.toFunction(combiner));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> merge(@iya deb<? extends T> source1, @iya deb<? extends T> source2, @iya deb<? extends T> source3, @iya deb<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return fromArray(source1, source2, source3, source4).flatMap(io6.identity(), false, 4);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> mergeDelayError(@iya deb<? extends T> source1, @iya deb<? extends T> source2, @iya deb<? extends T> source3, @iya deb<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return fromArray(source1, source2, source3, source4).flatMap(io6.identity(), true, 4);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, R> c4b<R> zip(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya ez0<? super T1, ? super T2, ? extends R> zipper, boolean delayError, int bufferSize) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), delayError, bufferSize, source1, source2);
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<List<T>> buffer(long j, @iya TimeUnit timeUnit, @iya e6e e6eVar, int i) {
        return (c4b<List<T>>) buffer(j, timeUnit, e6eVar, i, q60.asSupplier(), false);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> flatMap(@iya im6<? super T, ? extends deb<? extends R>> onNextMapper, @iya im6<Throwable, ? extends deb<? extends R>> onErrorMapper, @iya sqf<? extends deb<? extends R>> onCompleteSupplier, int maxConcurrency) {
        Objects.requireNonNull(onNextMapper, "onNextMapper is null");
        Objects.requireNonNull(onErrorMapper, "onErrorMapper is null");
        Objects.requireNonNull(onCompleteSupplier, "onCompleteSupplier is null");
        return merge(new qab(this, onNextMapper, onErrorMapper, onCompleteSupplier), maxConcurrency);
    }

    @Override // defpackage.deb
    @o6e("none")
    public final void subscribe(@iya wgb<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        try {
            wgb<? super T> wgbVarOnSubscribe = dxd.onSubscribe(this, observer);
            Objects.requireNonNull(wgbVarOnSubscribe, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            subscribeActual(wgbVarOnSubscribe);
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
    @iya
    public final c4b<T> takeLast(long time, @iya TimeUnit unit, @iya e6e scheduler, boolean delayError, int bufferSize) {
        return takeLast(Long.MAX_VALUE, time, unit, scheduler, delayError, bufferSize);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<c4b<T>> window(long timespan, @iya TimeUnit unit, long count) {
        return window(timespan, unit, u6e.computation(), count, false);
    }

    @zv1
    @o6e("custom")
    @iya
    public final <U extends Collection<? super T>> c4b<U> buffer(long timespan, @iya TimeUnit unit, @iya e6e scheduler, int count, @iya sqf<U> bufferSupplier, boolean restartTimerOnMaxSize) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        e3b.verifyPositive(count, "count");
        return dxd.onAssembly(new b5b(this, timespan, timespan, unit, scheduler, bufferSupplier, count, restartTimerOnMaxSize));
    }

    @zv1
    @o6e("custom")
    @iya
    public final <R> c4b<R> replay(@iya im6<? super c4b<T>, ? extends deb<R>> selector, int bufferSize, long time, @iya TimeUnit unit, @iya e6e scheduler, boolean eagerTruncate) {
        Objects.requireNonNull(selector, "selector is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return qcb.multicastSelector(u9b.replaySupplier(this, bufferSize, time, unit, scheduler, eagerTruncate), selector);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<c4b<T>> window(long timespan, @iya TimeUnit unit, long count, boolean restart) {
        return window(timespan, unit, u6e.computation(), count, restart);
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<c4b<T>> window(long timespan, @iya TimeUnit unit, @iya e6e scheduler) {
        return window(timespan, unit, scheduler, Long.MAX_VALUE, false);
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<c4b<T>> window(long timespan, @iya TimeUnit unit, @iya e6e scheduler, long count) {
        return window(timespan, unit, scheduler, count, false);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, R> c4b<R> zip(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya deb<? extends T3> source3, @iya zm6<? super T1, ? super T2, ? super T3, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), false, bufferSize(), source1, source2, source3);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> flatMap(@iya im6<? super T, ? extends deb<? extends R>> mapper, int maxConcurrency) {
        return flatMap((im6) mapper, false, maxConcurrency, bufferSize());
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<c4b<T>> window(long timespan, @iya TimeUnit unit, @iya e6e scheduler, long count, boolean restart) {
        return window(timespan, unit, scheduler, count, restart, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, T4, T5, R> c4b<R> combineLatest(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya deb<? extends T3> source3, @iya deb<? extends T4> source4, @iya deb<? extends T5> source5, @iya gn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray(new deb[]{source1, source2, source3, source4, source5}, io6.toFunction(combiner), bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> just(@iya T item1, @iya T item2, @iya T item3, @iya T item4, @iya T item5, @iya T item6) {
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
    @iya
    public final <U, R> c4b<R> flatMap(@iya im6<? super T, ? extends deb<? extends U>> mapper, @iya ez0<? super T, ? super U, ? extends R> combiner) {
        return flatMap(mapper, combiner, false, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<c4b<T>> window(long timespan, @iya TimeUnit unit, @iya e6e scheduler, long count, boolean restart, int bufferSize) {
        e3b.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(unit, "unit is null");
        e3b.verifyPositive(count, "count");
        return dxd.onAssembly(new mgb(this, timespan, timespan, unit, scheduler, count, bufferSize, restart));
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<List<T>> buffer(long j, @iya TimeUnit timeUnit, @iya e6e e6eVar) {
        return (c4b<List<T>>) buffer(j, timeUnit, e6eVar, Integer.MAX_VALUE, q60.asSupplier(), false);
    }

    @zv1
    @o6e("none")
    @iya
    public final <U, R> c4b<R> flatMap(@iya im6<? super T, ? extends deb<? extends U>> mapper, @iya ez0<? super T, ? super U, ? extends R> combiner, boolean delayErrors) {
        return flatMap(mapper, combiner, delayErrors, bufferSize(), bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> withLatestFrom(@iya deb<?>[] others, @iya im6<? super Object[], R> combiner) {
        Objects.requireNonNull(others, "others is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return dxd.onAssembly(new qgb(this, others, combiner));
    }

    @zv1
    @o6e("none")
    @iya
    public final <TOpening, TClosing> c4b<List<T>> buffer(@iya deb<? extends TOpening> debVar, @iya im6<? super TOpening, ? extends deb<? extends TClosing>> im6Var) {
        return (c4b<List<T>>) buffer(debVar, im6Var, q60.asSupplier());
    }

    @zv1
    @o6e("none")
    @iya
    public final <U, R> c4b<R> flatMap(@iya im6<? super T, ? extends deb<? extends U>> mapper, @iya ez0<? super T, ? super U, ? extends R> combiner, boolean delayErrors, int maxConcurrency) {
        return flatMap(mapper, combiner, delayErrors, maxConcurrency, bufferSize());
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final <R> c4b<R> replay(@iya im6<? super c4b<T>, ? extends deb<R>> selector, long time, @iya TimeUnit unit) {
        return replay(selector, time, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @iya
    public final <TOpening, TClosing, U extends Collection<? super T>> c4b<U> buffer(@iya deb<? extends TOpening> openingIndicator, @iya im6<? super TOpening, ? extends deb<? extends TClosing>> closingIndicator, @iya sqf<U> bufferSupplier) {
        Objects.requireNonNull(openingIndicator, "openingIndicator is null");
        Objects.requireNonNull(closingIndicator, "closingIndicator is null");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        return dxd.onAssembly(new w4b(this, openingIndicator, closingIndicator, bufferSupplier));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U, R> c4b<R> flatMap(@iya im6<? super T, ? extends deb<? extends U>> mapper, @iya ez0<? super T, ? super U, ? extends R> combiner, boolean delayErrors, int maxConcurrency, int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return flatMap(u9b.flatMapWithCombiner(mapper, combiner), delayErrors, maxConcurrency, bufferSize);
    }

    @zv1
    @o6e("custom")
    @iya
    public final <R> c4b<R> replay(@iya im6<? super c4b<T>, ? extends deb<R>> selector, long time, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(selector, "selector is null");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return qcb.multicastSelector(u9b.replaySupplier(this, time, unit, scheduler, false), selector);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, T4, R> c4b<R> zip(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya deb<? extends T3> source3, @iya deb<? extends T4> source4, @iya dn6<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray(io6.toFunction(zipper), false, bufferSize(), source1, source2, source3, source4);
    }

    @zv1
    @o6e("none")
    @iya
    public final <R> c4b<R> withLatestFrom(@iya Iterable<? extends deb<?>> others, @iya im6<? super Object[], R> combiner) {
        Objects.requireNonNull(others, "others is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return dxd.onAssembly(new qgb(this, others, combiner));
    }

    @zv1
    @o6e("none")
    @iya
    public final <B> c4b<c4b<T>> window(@iya deb<B> boundaryIndicator) {
        return window(boundaryIndicator, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final <U, R> c4b<R> flatMap(@iya im6<? super T, ? extends deb<? extends U>> mapper, @iya ez0<? super T, ? super U, ? extends R> combiner, int maxConcurrency) {
        return flatMap(mapper, combiner, false, maxConcurrency, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public final <B> c4b<c4b<T>> window(@iya deb<B> boundaryIndicator, int bufferSize) {
        Objects.requireNonNull(boundaryIndicator, "boundaryIndicator is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new ggb(this, boundaryIndicator, bufferSize));
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, T4, T5, T6, R> c4b<R> combineLatest(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya deb<? extends T3> source3, @iya deb<? extends T4> source4, @iya deb<? extends T5> source5, @iya deb<? extends T6> source6, @iya jn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray(new deb[]{source1, source2, source3, source4, source5, source6}, io6.toFunction(combiner), bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> just(@iya T item1, @iya T item2, @iya T item3, @iya T item4, @iya T item5, @iya T item6, @iya T item7) {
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
    @iya
    public final <B> c4b<List<T>> buffer(@iya deb<B> debVar) {
        return (c4b<List<T>>) buffer(debVar, q60.asSupplier());
    }

    @zv1
    @o6e("custom")
    @iya
    public final <R> c4b<R> replay(@iya im6<? super c4b<T>, ? extends deb<R>> selector, long time, @iya TimeUnit unit, @iya e6e scheduler, boolean eagerTruncate) {
        Objects.requireNonNull(selector, "selector is null");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return qcb.multicastSelector(u9b.replaySupplier(this, time, unit, scheduler, eagerTruncate), selector);
    }

    @zv1
    @o6e("none")
    @iya
    public final <B> c4b<List<T>> buffer(@iya deb<B> debVar, int i) {
        e3b.verifyPositive(i, "initialCapacity");
        return (c4b<List<T>>) buffer(debVar, io6.createArrayList(i));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U, V> c4b<c4b<T>> window(@iya deb<U> openingIndicator, @iya im6<? super U, ? extends deb<V>> closingIndicator) {
        return window(openingIndicator, closingIndicator, bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, T4, T5, R> c4b<R> zip(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya deb<? extends T3> source3, @iya deb<? extends T4> source4, @iya deb<? extends T5> source5, @iya gn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> zipper) {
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
    @iya
    public final <B, U extends Collection<? super T>> c4b<U> buffer(@iya deb<B> boundaryIndicator, @iya sqf<U> bufferSupplier) {
        Objects.requireNonNull(boundaryIndicator, "boundaryIndicator is null");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        return dxd.onAssembly(new z4b(this, boundaryIndicator, bufferSupplier));
    }

    @zv1
    @o6e("none")
    @iya
    public final <U, V> c4b<c4b<T>> window(@iya deb<U> openingIndicator, @iya im6<? super U, ? extends deb<V>> closingIndicator, int bufferSize) {
        Objects.requireNonNull(openingIndicator, "openingIndicator is null");
        Objects.requireNonNull(closingIndicator, "closingIndicator is null");
        e3b.verifyPositive(bufferSize, "bufferSize");
        return dxd.onAssembly(new igb(this, openingIndicator, closingIndicator, bufferSize));
    }

    @zv1
    @o6e("none")
    @iya
    public final qr2<T> replay(int bufferSize) {
        e3b.verifyPositive(bufferSize, "bufferSize");
        return qcb.create(this, bufferSize, false);
    }

    @zv1
    @o6e("none")
    @iya
    public final qr2<T> replay(int bufferSize, boolean eagerTruncate) {
        e3b.verifyPositive(bufferSize, "bufferSize");
        return qcb.create(this, bufferSize, eagerTruncate);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, R> c4b<R> combineLatest(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya deb<? extends T3> source3, @iya deb<? extends T4> source4, @iya deb<? extends T5> source5, @iya deb<? extends T6> source6, @iya deb<? extends T7> source7, @iya mn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray(new deb[]{source1, source2, source3, source4, source5, source6, source7}, io6.toFunction(combiner), bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> just(@iya T item1, @iya T item2, @iya T item3, @iya T item4, @iya T item5, @iya T item6, @iya T item7, @iya T item8) {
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
    @iya
    public final qr2<T> replay(int bufferSize, long time, @iya TimeUnit unit) {
        return replay(bufferSize, time, unit, u6e.computation());
    }

    @zv1
    @o6e("custom")
    @iya
    public final qr2<T> replay(int bufferSize, long time, @iya TimeUnit unit, @iya e6e scheduler) {
        e3b.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return qcb.create(this, time, unit, scheduler, bufferSize, false);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, T4, T5, T6, R> c4b<R> zip(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya deb<? extends T3> source3, @iya deb<? extends T4> source4, @iya deb<? extends T5> source5, @iya deb<? extends T6> source6, @iya jn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> zipper) {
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
    @iya
    public final qr2<T> replay(int bufferSize, long time, @iya TimeUnit unit, @iya e6e scheduler, boolean eagerTruncate) {
        e3b.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return qcb.create(this, time, unit, scheduler, bufferSize, eagerTruncate);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> c4b<R> combineLatest(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya deb<? extends T3> source3, @iya deb<? extends T4> source4, @iya deb<? extends T5> source5, @iya deb<? extends T6> source6, @iya deb<? extends T7> source7, @iya deb<? extends T8> source8, @iya pn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(source8, "source8 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray(new deb[]{source1, source2, source3, source4, source5, source6, source7, source8}, io6.toFunction(combiner), bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> just(@iya T item1, @iya T item2, @iya T item3, @iya T item4, @iya T item5, @iya T item6, @iya T item7, @iya T item8, @iya T item9) {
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
    @iya
    public final qr2<T> replay(long time, @iya TimeUnit unit) {
        return replay(time, unit, u6e.computation());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, R> c4b<R> zip(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya deb<? extends T3> source3, @iya deb<? extends T4> source4, @iya deb<? extends T5> source5, @iya deb<? extends T6> source6, @iya deb<? extends T7> source7, @iya mn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> zipper) {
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
    @iya
    public final qr2<T> replay(long time, @iya TimeUnit unit, @iya e6e scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return qcb.create(this, time, unit, scheduler, false);
    }

    @zv1
    @o6e("custom")
    @iya
    public final qr2<T> replay(long time, @iya TimeUnit unit, @iya e6e scheduler, boolean eagerTruncate) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return qcb.create(this, time, unit, scheduler, eagerTruncate);
    }

    @zv1
    @o6e("none")
    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> c4b<R> combineLatest(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya deb<? extends T3> source3, @iya deb<? extends T4> source4, @iya deb<? extends T5> source5, @iya deb<? extends T6> source6, @iya deb<? extends T7> source7, @iya deb<? extends T8> source8, @iya deb<? extends T9> source9, @iya sn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> combiner) {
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
        return combineLatestArray(new deb[]{source1, source2, source3, source4, source5, source6, source7, source8, source9}, io6.toFunction(combiner), bufferSize());
    }

    @zv1
    @o6e("none")
    @iya
    public static <T> c4b<T> just(@iya T item1, @iya T item2, @iya T item3, @iya T item4, @iya T item5, @iya T item6, @iya T item7, @iya T item8, @iya T item9, @iya T item10) {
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
    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> c4b<R> zip(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya deb<? extends T3> source3, @iya deb<? extends T4> source4, @iya deb<? extends T5> source5, @iya deb<? extends T6> source6, @iya deb<? extends T7> source7, @iya deb<? extends T8> source8, @iya pn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> zipper) {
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
    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> c4b<R> zip(@iya deb<? extends T1> source1, @iya deb<? extends T2> source2, @iya deb<? extends T3> source3, @iya deb<? extends T4> source4, @iya deb<? extends T5> source5, @iya deb<? extends T6> source6, @iya deb<? extends T7> source7, @iya deb<? extends T8> source8, @iya deb<? extends T9> source9, @iya sn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> zipper) {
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
