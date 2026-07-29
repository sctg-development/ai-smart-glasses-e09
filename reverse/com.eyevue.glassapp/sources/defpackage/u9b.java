package defpackage;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class u9b {

    public static final class a<T> implements sqf<qr2<T>> {
        public final c4b<T> a;
        public final int b;
        public final boolean c;

        public a(c4b<T> parent, int bufferSize, boolean eagerTruncate) {
            this.a = parent;
            this.b = bufferSize;
            this.c = eagerTruncate;
        }

        @Override // defpackage.sqf
        public qr2<T> get() {
            return this.a.replay(this.b, this.c);
        }
    }

    public static final class b<T> implements sqf<qr2<T>> {
        public final c4b<T> a;
        public final int b;
        public final long c;
        public final TimeUnit d;
        public final e6e e;
        public final boolean f;

        public b(c4b<T> parent, int bufferSize, long time, TimeUnit unit, e6e scheduler, boolean eagerTruncate) {
            this.a = parent;
            this.b = bufferSize;
            this.c = time;
            this.d = unit;
            this.e = scheduler;
            this.f = eagerTruncate;
        }

        @Override // defpackage.sqf
        public qr2<T> get() {
            return this.a.replay(this.b, this.c, this.d, this.e, this.f);
        }
    }

    public static final class c<T, U> implements im6<T, deb<U>> {
        public final im6<? super T, ? extends Iterable<? extends U>> a;

        public c(im6<? super T, ? extends Iterable<? extends U>> mapper) {
            this.a = mapper;
        }

        @Override // defpackage.im6
        public deb<U> apply(T t) throws Throwable {
            Iterable<? extends U> iterableApply = this.a.apply(t);
            Objects.requireNonNull(iterableApply, "The mapper returned a null Iterable");
            return new z8b(iterableApply);
        }
    }

    public static final class d<U, R, T> implements im6<U, R> {
        public final ez0<? super T, ? super U, ? extends R> a;
        public final T b;

        public d(ez0<? super T, ? super U, ? extends R> combiner, T t) {
            this.a = combiner;
            this.b = t;
        }

        @Override // defpackage.im6
        public R apply(U u) throws Throwable {
            return this.a.apply(this.b, u);
        }
    }

    public static final class e<T, R, U> implements im6<T, deb<R>> {
        public final ez0<? super T, ? super U, ? extends R> a;
        public final im6<? super T, ? extends deb<? extends U>> b;

        public e(ez0<? super T, ? super U, ? extends R> combiner, im6<? super T, ? extends deb<? extends U>> mapper) {
            this.a = combiner;
            this.b = mapper;
        }

        @Override // defpackage.im6
        public deb<R> apply(final T t) throws Throwable {
            deb<? extends U> debVarApply = this.b.apply(t);
            Objects.requireNonNull(debVarApply, "The mapper returned a null ObservableSource");
            return new oab(debVarApply, new d(this.a, t));
        }
    }

    public static final class f<T, U> implements im6<T, deb<T>> {
        public final im6<? super T, ? extends deb<U>> a;

        public f(im6<? super T, ? extends deb<U>> itemDelay) {
            this.a = itemDelay;
        }

        @Override // defpackage.im6
        public deb<T> apply(final T v) throws Throwable {
            deb<U> debVarApply = this.a.apply(v);
            Objects.requireNonNull(debVarApply, "The itemDelay returned a null ObservableSource");
            return new teb(debVarApply, 1L).map(io6.justFunction(v)).defaultIfEmpty(v);
        }
    }

    public enum g implements im6<Object, Object> {
        INSTANCE;

        @Override // defpackage.im6
        public Object apply(Object t) {
            return 0;
        }
    }

    public static final class h<T> implements k8 {
        public final wgb<T> a;

        public h(wgb<T> observer) {
            this.a = observer;
        }

        @Override // defpackage.k8
        public void run() {
            this.a.onComplete();
        }
    }

    public static final class i<T> implements tu2<Throwable> {
        public final wgb<T> a;

        public i(wgb<T> observer) {
            this.a = observer;
        }

        @Override // defpackage.tu2
        public void accept(Throwable v) {
            this.a.onError(v);
        }
    }

    public static final class j<T> implements tu2<T> {
        public final wgb<T> a;

        public j(wgb<T> observer) {
            this.a = observer;
        }

        @Override // defpackage.tu2
        public void accept(T v) {
            this.a.onNext(v);
        }
    }

    public static final class k<T> implements sqf<qr2<T>> {
        public final c4b<T> a;

        public k(c4b<T> parent) {
            this.a = parent;
        }

        @Override // defpackage.sqf
        public qr2<T> get() {
            return this.a.replay();
        }
    }

    public static final class l<T, S> implements ez0<S, jq4<T>, S> {
        public final az0<S, jq4<T>> a;

        public l(az0<S, jq4<T>> consumer) {
            this.a = consumer;
        }

        @Override // defpackage.ez0
        public S apply(S t1, jq4<T> t2) throws Throwable {
            this.a.accept(t1, t2);
            return t1;
        }
    }

    public static final class m<T, S> implements ez0<S, jq4<T>, S> {
        public final tu2<jq4<T>> a;

        public m(tu2<jq4<T>> consumer) {
            this.a = consumer;
        }

        @Override // defpackage.ez0
        public S apply(S t1, jq4<T> t2) throws Throwable {
            this.a.accept(t2);
            return t1;
        }
    }

    public static final class n<T> implements sqf<qr2<T>> {
        public final c4b<T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e d;
        public final boolean e;

        public n(c4b<T> parent, long time, TimeUnit unit, e6e scheduler, boolean eagerTruncate) {
            this.a = parent;
            this.b = time;
            this.c = unit;
            this.d = scheduler;
            this.e = eagerTruncate;
        }

        @Override // defpackage.sqf
        public qr2<T> get() {
            return this.a.replay(this.b, this.c, this.d, this.e);
        }
    }

    private u9b() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> im6<T, deb<U>> flatMapIntoIterable(final im6<? super T, ? extends Iterable<? extends U>> mapper) {
        return new c(mapper);
    }

    public static <T, U, R> im6<T, deb<R>> flatMapWithCombiner(final im6<? super T, ? extends deb<? extends U>> mapper, final ez0<? super T, ? super U, ? extends R> combiner) {
        return new e(combiner, mapper);
    }

    public static <T, U> im6<T, deb<T>> itemDelay(final im6<? super T, ? extends deb<U>> itemDelay) {
        return new f(itemDelay);
    }

    public static <T> k8 observerOnComplete(wgb<T> observer) {
        return new h(observer);
    }

    public static <T> tu2<Throwable> observerOnError(wgb<T> observer) {
        return new i(observer);
    }

    public static <T> tu2<T> observerOnNext(wgb<T> observer) {
        return new j(observer);
    }

    public static <T> sqf<qr2<T>> replaySupplier(final c4b<T> parent) {
        return new k(parent);
    }

    public static <T, S> ez0<S, jq4<T>, S> simpleBiGenerator(az0<S, jq4<T>> consumer) {
        return new l(consumer);
    }

    public static <T, S> ez0<S, jq4<T>, S> simpleGenerator(tu2<jq4<T>> consumer) {
        return new m(consumer);
    }

    public static <T> sqf<qr2<T>> replaySupplier(final c4b<T> parent, final int bufferSize, boolean eagerTruncate) {
        return new a(parent, bufferSize, eagerTruncate);
    }

    public static <T> sqf<qr2<T>> replaySupplier(final c4b<T> parent, final int bufferSize, final long time, final TimeUnit unit, final e6e scheduler, boolean eagerTruncate) {
        return new b(parent, bufferSize, time, unit, scheduler, eagerTruncate);
    }

    public static <T> sqf<qr2<T>> replaySupplier(final c4b<T> parent, final long time, final TimeUnit unit, final e6e scheduler, boolean eagerTruncate) {
        return new n(parent, time, unit, scheduler, eagerTruncate);
    }
}
