package defpackage;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class u26 {

    public static final class a<T> implements Callable<pr2<T>> {
        public final ww5<T> a;
        public final int b;

        public a(ww5<T> ww5Var, int i) {
            this.a = ww5Var;
            this.b = i;
        }

        @Override // java.util.concurrent.Callable
        public pr2<T> call() {
            return this.a.replay(this.b);
        }
    }

    public static final class b<T> implements Callable<pr2<T>> {
        public final ww5<T> a;
        public final int b;
        public final long c;
        public final TimeUnit d;
        public final d6e e;

        public b(ww5<T> ww5Var, int i, long j, TimeUnit timeUnit, d6e d6eVar) {
            this.a = ww5Var;
            this.b = i;
            this.c = j;
            this.d = timeUnit;
            this.e = d6eVar;
        }

        @Override // java.util.concurrent.Callable
        public pr2<T> call() {
            return this.a.replay(this.b, this.c, this.d, this.e);
        }
    }

    public static final class c<T, U> implements fm6<T, p1d<U>> {
        public final fm6<? super T, ? extends Iterable<? extends U>> a;

        public c(fm6<? super T, ? extends Iterable<? extends U>> fm6Var) {
            this.a = fm6Var;
        }

        @Override // defpackage.fm6
        public p1d<U> apply(T t) throws Exception {
            return new z16((Iterable) d3b.requireNonNull(this.a.apply(t), "The mapper returned a null Iterable"));
        }
    }

    public static final class d<U, R, T> implements fm6<U, R> {
        public final fz0<? super T, ? super U, ? extends R> a;
        public final T b;

        public d(fz0<? super T, ? super U, ? extends R> fz0Var, T t) {
            this.a = fz0Var;
            this.b = t;
        }

        @Override // defpackage.fm6
        public R apply(U u) throws Exception {
            return this.a.apply(this.b, u);
        }
    }

    public static final class e<T, R, U> implements fm6<T, p1d<R>> {
        public final fz0<? super T, ? super U, ? extends R> a;
        public final fm6<? super T, ? extends p1d<? extends U>> b;

        public e(fz0<? super T, ? super U, ? extends R> fz0Var, fm6<? super T, ? extends p1d<? extends U>> fm6Var) {
            this.a = fz0Var;
            this.b = fm6Var;
        }

        @Override // defpackage.fm6
        public p1d<R> apply(T t) throws Exception {
            return new s36((p1d) d3b.requireNonNull(this.b.apply(t), "The mapper returned a null Publisher"), new d(this.a, t));
        }
    }

    public static final class f<T, U> implements fm6<T, p1d<T>> {
        public final fm6<? super T, ? extends p1d<U>> a;

        public f(fm6<? super T, ? extends p1d<U>> fm6Var) {
            this.a = fm6Var;
        }

        @Override // defpackage.fm6
        public p1d<T> apply(T t) throws Exception {
            return new s86((p1d) d3b.requireNonNull(this.a.apply(t), "The itemDelay returned a null Publisher"), 1L).map(ho6.justFunction(t)).defaultIfEmpty(t);
        }
    }

    public static final class g<T> implements Callable<pr2<T>> {
        public final ww5<T> a;

        public g(ww5<T> ww5Var) {
            this.a = ww5Var;
        }

        @Override // java.util.concurrent.Callable
        public pr2<T> call() {
            return this.a.replay();
        }
    }

    public static final class h<T, R> implements fm6<ww5<T>, p1d<R>> {
        public final fm6<? super ww5<T>, ? extends p1d<R>> a;
        public final d6e b;

        public h(fm6<? super ww5<T>, ? extends p1d<R>> fm6Var, d6e d6eVar) {
            this.a = fm6Var;
            this.b = d6eVar;
        }

        @Override // defpackage.fm6
        public p1d<R> apply(ww5<T> ww5Var) throws Exception {
            return ww5.fromPublisher((p1d) d3b.requireNonNull(this.a.apply(ww5Var), "The selector returned a null Publisher")).observeOn(this.b);
        }
    }

    public enum i implements su2<vof> {
        INSTANCE;

        @Override // defpackage.su2
        public void accept(vof vofVar) throws Exception {
            vofVar.request(Long.MAX_VALUE);
        }
    }

    public static final class j<T, S> implements fz0<S, kq4<T>, S> {
        public final bz0<S, kq4<T>> a;

        public j(bz0<S, kq4<T>> bz0Var) {
            this.a = bz0Var;
        }

        @Override // defpackage.fz0
        public S apply(S s, kq4<T> kq4Var) throws Exception {
            this.a.accept(s, kq4Var);
            return s;
        }
    }

    public static final class k<T, S> implements fz0<S, kq4<T>, S> {
        public final su2<kq4<T>> a;

        public k(su2<kq4<T>> su2Var) {
            this.a = su2Var;
        }

        @Override // defpackage.fz0
        public S apply(S s, kq4<T> kq4Var) throws Exception {
            this.a.accept(kq4Var);
            return s;
        }
    }

    public static final class l<T> implements j8 {
        public final oof<T> a;

        public l(oof<T> oofVar) {
            this.a = oofVar;
        }

        @Override // defpackage.j8
        public void run() throws Exception {
            this.a.onComplete();
        }
    }

    public static final class m<T> implements su2<Throwable> {
        public final oof<T> a;

        public m(oof<T> oofVar) {
            this.a = oofVar;
        }

        @Override // defpackage.su2
        public void accept(Throwable th) throws Exception {
            this.a.onError(th);
        }
    }

    public static final class n<T> implements su2<T> {
        public final oof<T> a;

        public n(oof<T> oofVar) {
            this.a = oofVar;
        }

        @Override // defpackage.su2
        public void accept(T t) throws Exception {
            this.a.onNext(t);
        }
    }

    public static final class o<T> implements Callable<pr2<T>> {
        public final ww5<T> a;
        public final long b;
        public final TimeUnit c;
        public final d6e d;

        public o(ww5<T> ww5Var, long j, TimeUnit timeUnit, d6e d6eVar) {
            this.a = ww5Var;
            this.b = j;
            this.c = timeUnit;
            this.d = d6eVar;
        }

        @Override // java.util.concurrent.Callable
        public pr2<T> call() {
            return this.a.replay(this.b, this.c, this.d);
        }
    }

    public static final class p<T, R> implements fm6<List<p1d<? extends T>>, p1d<? extends R>> {
        public final fm6<? super Object[], ? extends R> a;

        public p(fm6<? super Object[], ? extends R> fm6Var) {
            this.a = fm6Var;
        }

        @Override // defpackage.fm6
        public p1d<? extends R> apply(List<p1d<? extends T>> list) {
            return ww5.zipIterable(list, this.a, false, ww5.bufferSize());
        }
    }

    private u26() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> fm6<T, p1d<U>> flatMapIntoIterable(fm6<? super T, ? extends Iterable<? extends U>> fm6Var) {
        return new c(fm6Var);
    }

    public static <T, U, R> fm6<T, p1d<R>> flatMapWithCombiner(fm6<? super T, ? extends p1d<? extends U>> fm6Var, fz0<? super T, ? super U, ? extends R> fz0Var) {
        return new e(fz0Var, fm6Var);
    }

    public static <T, U> fm6<T, p1d<T>> itemDelay(fm6<? super T, ? extends p1d<U>> fm6Var) {
        return new f(fm6Var);
    }

    public static <T> Callable<pr2<T>> replayCallable(ww5<T> ww5Var) {
        return new g(ww5Var);
    }

    public static <T, R> fm6<ww5<T>, p1d<R>> replayFunction(fm6<? super ww5<T>, ? extends p1d<R>> fm6Var, d6e d6eVar) {
        return new h(fm6Var, d6eVar);
    }

    public static <T, S> fz0<S, kq4<T>, S> simpleBiGenerator(bz0<S, kq4<T>> bz0Var) {
        return new j(bz0Var);
    }

    public static <T, S> fz0<S, kq4<T>, S> simpleGenerator(su2<kq4<T>> su2Var) {
        return new k(su2Var);
    }

    public static <T> j8 subscriberOnComplete(oof<T> oofVar) {
        return new l(oofVar);
    }

    public static <T> su2<Throwable> subscriberOnError(oof<T> oofVar) {
        return new m(oofVar);
    }

    public static <T> su2<T> subscriberOnNext(oof<T> oofVar) {
        return new n(oofVar);
    }

    public static <T, R> fm6<List<p1d<? extends T>>, p1d<? extends R>> zipIterable(fm6<? super Object[], ? extends R> fm6Var) {
        return new p(fm6Var);
    }

    public static <T> Callable<pr2<T>> replayCallable(ww5<T> ww5Var, int i2) {
        return new a(ww5Var, i2);
    }

    public static <T> Callable<pr2<T>> replayCallable(ww5<T> ww5Var, int i2, long j2, TimeUnit timeUnit, d6e d6eVar) {
        return new b(ww5Var, i2, j2, timeUnit, d6eVar);
    }

    public static <T> Callable<pr2<T>> replayCallable(ww5<T> ww5Var, long j2, TimeUnit timeUnit, d6e d6eVar) {
        return new o(ww5Var, j2, timeUnit, d6eVar);
    }
}
