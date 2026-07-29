package defpackage;

import io.reactivex.Observable;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class t9b {

    public static final class a<T> implements Callable<rr2<T>> {
        public final Observable<T> a;
        public final int b;

        public a(Observable<T> observable, int i) {
            this.a = observable;
            this.b = i;
        }

        @Override // java.util.concurrent.Callable
        public rr2<T> call() {
            return this.a.replay(this.b);
        }
    }

    public static final class b<T> implements Callable<rr2<T>> {
        public final Observable<T> a;
        public final int b;
        public final long c;
        public final TimeUnit d;
        public final d6e e;

        public b(Observable<T> observable, int i, long j, TimeUnit timeUnit, d6e d6eVar) {
            this.a = observable;
            this.b = i;
            this.c = j;
            this.d = timeUnit;
            this.e = d6eVar;
        }

        @Override // java.util.concurrent.Callable
        public rr2<T> call() {
            return this.a.replay(this.b, this.c, this.d, this.e);
        }
    }

    public static final class c<T, U> implements fm6<T, eeb<U>> {
        public final fm6<? super T, ? extends Iterable<? extends U>> a;

        public c(fm6<? super T, ? extends Iterable<? extends U>> fm6Var) {
            this.a = fm6Var;
        }

        @Override // defpackage.fm6
        public eeb<U> apply(T t) throws Exception {
            return new y8b((Iterable) d3b.requireNonNull(this.a.apply(t), "The mapper returned a null Iterable"));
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

    public static final class e<T, R, U> implements fm6<T, eeb<R>> {
        public final fz0<? super T, ? super U, ? extends R> a;
        public final fm6<? super T, ? extends eeb<? extends U>> b;

        public e(fz0<? super T, ? super U, ? extends R> fz0Var, fm6<? super T, ? extends eeb<? extends U>> fm6Var) {
            this.a = fz0Var;
            this.b = fm6Var;
        }

        @Override // defpackage.fm6
        public eeb<R> apply(T t) throws Exception {
            return new nab((eeb) d3b.requireNonNull(this.b.apply(t), "The mapper returned a null ObservableSource"), new d(this.a, t));
        }
    }

    public static final class f<T, U> implements fm6<T, eeb<T>> {
        public final fm6<? super T, ? extends eeb<U>> a;

        public f(fm6<? super T, ? extends eeb<U>> fm6Var) {
            this.a = fm6Var;
        }

        @Override // defpackage.fm6
        public eeb<T> apply(T t) throws Exception {
            return new seb((eeb) d3b.requireNonNull(this.a.apply(t), "The itemDelay returned a null ObservableSource"), 1L).map(ho6.justFunction(t)).defaultIfEmpty(t);
        }
    }

    public enum g implements fm6<Object, Object> {
        INSTANCE;

        @Override // defpackage.fm6
        public Object apply(Object obj) throws Exception {
            return 0;
        }
    }

    public static final class h<T> implements j8 {
        public final vgb<T> a;

        public h(vgb<T> vgbVar) {
            this.a = vgbVar;
        }

        @Override // defpackage.j8
        public void run() throws Exception {
            this.a.onComplete();
        }
    }

    public static final class i<T> implements su2<Throwable> {
        public final vgb<T> a;

        public i(vgb<T> vgbVar) {
            this.a = vgbVar;
        }

        @Override // defpackage.su2
        public void accept(Throwable th) throws Exception {
            this.a.onError(th);
        }
    }

    public static final class j<T> implements su2<T> {
        public final vgb<T> a;

        public j(vgb<T> vgbVar) {
            this.a = vgbVar;
        }

        @Override // defpackage.su2
        public void accept(T t) throws Exception {
            this.a.onNext(t);
        }
    }

    public static final class k<T> implements Callable<rr2<T>> {
        public final Observable<T> a;

        public k(Observable<T> observable) {
            this.a = observable;
        }

        @Override // java.util.concurrent.Callable
        public rr2<T> call() {
            return this.a.replay();
        }
    }

    public static final class l<T, R> implements fm6<Observable<T>, eeb<R>> {
        public final fm6<? super Observable<T>, ? extends eeb<R>> a;
        public final d6e b;

        public l(fm6<? super Observable<T>, ? extends eeb<R>> fm6Var, d6e d6eVar) {
            this.a = fm6Var;
            this.b = d6eVar;
        }

        @Override // defpackage.fm6
        public eeb<R> apply(Observable<T> observable) throws Exception {
            return Observable.wrap((eeb) d3b.requireNonNull(this.a.apply(observable), "The selector returned a null ObservableSource")).observeOn(this.b);
        }
    }

    public static final class m<T, S> implements fz0<S, kq4<T>, S> {
        public final bz0<S, kq4<T>> a;

        public m(bz0<S, kq4<T>> bz0Var) {
            this.a = bz0Var;
        }

        @Override // defpackage.fz0
        public S apply(S s, kq4<T> kq4Var) throws Exception {
            this.a.accept(s, kq4Var);
            return s;
        }
    }

    public static final class n<T, S> implements fz0<S, kq4<T>, S> {
        public final su2<kq4<T>> a;

        public n(su2<kq4<T>> su2Var) {
            this.a = su2Var;
        }

        @Override // defpackage.fz0
        public S apply(S s, kq4<T> kq4Var) throws Exception {
            this.a.accept(kq4Var);
            return s;
        }
    }

    public static final class o<T> implements Callable<rr2<T>> {
        public final Observable<T> a;
        public final long b;
        public final TimeUnit c;
        public final d6e d;

        public o(Observable<T> observable, long j, TimeUnit timeUnit, d6e d6eVar) {
            this.a = observable;
            this.b = j;
            this.c = timeUnit;
            this.d = d6eVar;
        }

        @Override // java.util.concurrent.Callable
        public rr2<T> call() {
            return this.a.replay(this.b, this.c, this.d);
        }
    }

    public static final class p<T, R> implements fm6<List<eeb<? extends T>>, eeb<? extends R>> {
        public final fm6<? super Object[], ? extends R> a;

        public p(fm6<? super Object[], ? extends R> fm6Var) {
            this.a = fm6Var;
        }

        @Override // defpackage.fm6
        public eeb<? extends R> apply(List<eeb<? extends T>> list) {
            return Observable.zipIterable(list, this.a, false, Observable.bufferSize());
        }
    }

    private t9b() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> fm6<T, eeb<U>> flatMapIntoIterable(fm6<? super T, ? extends Iterable<? extends U>> fm6Var) {
        return new c(fm6Var);
    }

    public static <T, U, R> fm6<T, eeb<R>> flatMapWithCombiner(fm6<? super T, ? extends eeb<? extends U>> fm6Var, fz0<? super T, ? super U, ? extends R> fz0Var) {
        return new e(fz0Var, fm6Var);
    }

    public static <T, U> fm6<T, eeb<T>> itemDelay(fm6<? super T, ? extends eeb<U>> fm6Var) {
        return new f(fm6Var);
    }

    public static <T> j8 observerOnComplete(vgb<T> vgbVar) {
        return new h(vgbVar);
    }

    public static <T> su2<Throwable> observerOnError(vgb<T> vgbVar) {
        return new i(vgbVar);
    }

    public static <T> su2<T> observerOnNext(vgb<T> vgbVar) {
        return new j(vgbVar);
    }

    public static <T> Callable<rr2<T>> replayCallable(Observable<T> observable) {
        return new k(observable);
    }

    public static <T, R> fm6<Observable<T>, eeb<R>> replayFunction(fm6<? super Observable<T>, ? extends eeb<R>> fm6Var, d6e d6eVar) {
        return new l(fm6Var, d6eVar);
    }

    public static <T, S> fz0<S, kq4<T>, S> simpleBiGenerator(bz0<S, kq4<T>> bz0Var) {
        return new m(bz0Var);
    }

    public static <T, S> fz0<S, kq4<T>, S> simpleGenerator(su2<kq4<T>> su2Var) {
        return new n(su2Var);
    }

    public static <T, R> fm6<List<eeb<? extends T>>, eeb<? extends R>> zipIterable(fm6<? super Object[], ? extends R> fm6Var) {
        return new p(fm6Var);
    }

    public static <T> Callable<rr2<T>> replayCallable(Observable<T> observable, int i2) {
        return new a(observable, i2);
    }

    public static <T> Callable<rr2<T>> replayCallable(Observable<T> observable, int i2, long j2, TimeUnit timeUnit, d6e d6eVar) {
        return new b(observable, i2, j2, timeUnit, d6eVar);
    }

    public static <T> Callable<rr2<T>> replayCallable(Observable<T> observable, long j2, TimeUnit timeUnit, d6e d6eVar) {
        return new o(observable, j2, timeUnit, d6eVar);
    }
}
