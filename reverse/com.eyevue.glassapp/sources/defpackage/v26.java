package defpackage;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class v26 {

    public static final class a<T> implements sqf<or2<T>> {
        public final vw5<T> a;
        public final int b;
        public final boolean c;

        public a(vw5<T> parent, int bufferSize, boolean eagerTruncate) {
            this.a = parent;
            this.b = bufferSize;
            this.c = eagerTruncate;
        }

        @Override // defpackage.sqf
        public or2<T> get() {
            return this.a.replay(this.b, this.c);
        }
    }

    public static final class b<T> implements sqf<or2<T>> {
        public final vw5<T> a;
        public final int b;
        public final long c;
        public final TimeUnit d;
        public final e6e e;
        public final boolean f;

        public b(vw5<T> parent, int bufferSize, long time, TimeUnit unit, e6e scheduler, boolean eagerTruncate) {
            this.a = parent;
            this.b = bufferSize;
            this.c = time;
            this.d = unit;
            this.e = scheduler;
            this.f = eagerTruncate;
        }

        @Override // defpackage.sqf
        public or2<T> get() {
            return this.a.replay(this.b, this.c, this.d, this.e, this.f);
        }
    }

    public static final class c<T, U> implements im6<T, p1d<U>> {
        public final im6<? super T, ? extends Iterable<? extends U>> a;

        public c(im6<? super T, ? extends Iterable<? extends U>> mapper) {
            this.a = mapper;
        }

        @Override // defpackage.im6
        public p1d<U> apply(T t) throws Throwable {
            Iterable<? extends U> iterableApply = this.a.apply(t);
            Objects.requireNonNull(iterableApply, "The mapper returned a null Iterable");
            return new a26(iterableApply);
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

    public static final class e<T, R, U> implements im6<T, p1d<R>> {
        public final ez0<? super T, ? super U, ? extends R> a;
        public final im6<? super T, ? extends p1d<? extends U>> b;

        public e(ez0<? super T, ? super U, ? extends R> combiner, im6<? super T, ? extends p1d<? extends U>> mapper) {
            this.a = combiner;
            this.b = mapper;
        }

        @Override // defpackage.im6
        public p1d<R> apply(final T t) throws Throwable {
            p1d<? extends U> p1dVarApply = this.b.apply(t);
            Objects.requireNonNull(p1dVarApply, "The mapper returned a null Publisher");
            return new r36(p1dVarApply, new d(this.a, t));
        }
    }

    public static final class f<T, U> implements im6<T, p1d<T>> {
        public final im6<? super T, ? extends p1d<U>> a;

        public f(im6<? super T, ? extends p1d<U>> itemDelay) {
            this.a = itemDelay;
        }

        @Override // defpackage.im6
        public p1d<T> apply(final T v) throws Throwable {
            p1d<U> p1dVarApply = this.a.apply(v);
            Objects.requireNonNull(p1dVarApply, "The itemDelay returned a null Publisher");
            return new r86(p1dVarApply, 1L).map(io6.justFunction(v)).defaultIfEmpty(v);
        }
    }

    public static final class g<T> implements sqf<or2<T>> {
        public final vw5<T> a;

        public g(vw5<T> parent) {
            this.a = parent;
        }

        @Override // defpackage.sqf
        public or2<T> get() {
            return this.a.replay();
        }
    }

    public enum h implements tu2<vof> {
        INSTANCE;

        @Override // defpackage.tu2
        public void accept(vof t) {
            t.request(Long.MAX_VALUE);
        }
    }

    public static final class i<T, S> implements ez0<S, jq4<T>, S> {
        public final az0<S, jq4<T>> a;

        public i(az0<S, jq4<T>> consumer) {
            this.a = consumer;
        }

        @Override // defpackage.ez0
        public S apply(S t1, jq4<T> t2) throws Throwable {
            this.a.accept(t1, t2);
            return t1;
        }
    }

    public static final class j<T, S> implements ez0<S, jq4<T>, S> {
        public final tu2<jq4<T>> a;

        public j(tu2<jq4<T>> consumer) {
            this.a = consumer;
        }

        @Override // defpackage.ez0
        public S apply(S t1, jq4<T> t2) throws Throwable {
            this.a.accept(t2);
            return t1;
        }
    }

    public static final class k<T> implements k8 {
        public final oof<T> a;

        public k(oof<T> subscriber) {
            this.a = subscriber;
        }

        @Override // defpackage.k8
        public void run() {
            this.a.onComplete();
        }
    }

    public static final class l<T> implements tu2<Throwable> {
        public final oof<T> a;

        public l(oof<T> subscriber) {
            this.a = subscriber;
        }

        @Override // defpackage.tu2
        public void accept(Throwable v) {
            this.a.onError(v);
        }
    }

    public static final class m<T> implements tu2<T> {
        public final oof<T> a;

        public m(oof<T> subscriber) {
            this.a = subscriber;
        }

        @Override // defpackage.tu2
        public void accept(T v) {
            this.a.onNext(v);
        }
    }

    public static final class n<T> implements sqf<or2<T>> {
        public final vw5<T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e d;
        public final boolean e;

        public n(vw5<T> parent, long time, TimeUnit unit, e6e scheduler, boolean eagerTruncate) {
            this.a = parent;
            this.b = time;
            this.c = unit;
            this.d = scheduler;
            this.e = eagerTruncate;
        }

        @Override // defpackage.sqf
        public or2<T> get() {
            return this.a.replay(this.b, this.c, this.d, this.e);
        }
    }

    private v26() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> im6<T, p1d<U>> flatMapIntoIterable(final im6<? super T, ? extends Iterable<? extends U>> mapper) {
        return new c(mapper);
    }

    public static <T, U, R> im6<T, p1d<R>> flatMapWithCombiner(final im6<? super T, ? extends p1d<? extends U>> mapper, final ez0<? super T, ? super U, ? extends R> combiner) {
        return new e(combiner, mapper);
    }

    public static <T, U> im6<T, p1d<T>> itemDelay(final im6<? super T, ? extends p1d<U>> itemDelay) {
        return new f(itemDelay);
    }

    public static <T> sqf<or2<T>> replaySupplier(final vw5<T> parent) {
        return new g(parent);
    }

    public static <T, S> ez0<S, jq4<T>, S> simpleBiGenerator(az0<S, jq4<T>> consumer) {
        return new i(consumer);
    }

    public static <T, S> ez0<S, jq4<T>, S> simpleGenerator(tu2<jq4<T>> consumer) {
        return new j(consumer);
    }

    public static <T> k8 subscriberOnComplete(oof<T> subscriber) {
        return new k(subscriber);
    }

    public static <T> tu2<Throwable> subscriberOnError(oof<T> subscriber) {
        return new l(subscriber);
    }

    public static <T> tu2<T> subscriberOnNext(oof<T> subscriber) {
        return new m(subscriber);
    }

    public static <T> sqf<or2<T>> replaySupplier(final vw5<T> parent, final int bufferSize, boolean eagerTruncate) {
        return new a(parent, bufferSize, eagerTruncate);
    }

    public static <T> sqf<or2<T>> replaySupplier(final vw5<T> parent, final int bufferSize, final long time, final TimeUnit unit, final e6e scheduler, boolean eagerTruncate) {
        return new b(parent, bufferSize, time, unit, scheduler, eagerTruncate);
    }

    public static <T> sqf<or2<T>> replaySupplier(final vw5<T> parent, final long time, final TimeUnit unit, final e6e scheduler, boolean eagerTruncate) {
        return new n(parent, time, unit, scheduler, eagerTruncate);
    }
}
