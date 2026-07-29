package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class bdb {

    public static final class a<T> extends AtomicInteger implements k4d<T>, Runnable {
        public static final int c = 0;
        public static final int d = 1;
        public static final int e = 2;
        public static final int f = 3;
        private static final long serialVersionUID = 3880992722410194083L;
        public final vgb<? super T> a;
        public final T b;

        public a(vgb<? super T> vgbVar, T t) {
            this.a = vgbVar;
            this.b = t;
        }

        @Override // defpackage.fxe
        public void clear() {
            lazySet(3);
        }

        @Override // defpackage.p84
        public void dispose() {
            set(3);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get() == 3;
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return get() != 1;
        }

        @Override // defpackage.fxe
        public boolean offer(T t) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.b;
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            lazySet(1);
            return 1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.a.onNext(this.b);
                if (get() == 2) {
                    lazySet(3);
                    this.a.onComplete();
                }
            }
        }

        @Override // defpackage.fxe
        public boolean offer(T t, T t2) {
            throw new UnsupportedOperationException("Should not be called!");
        }
    }

    public static final class b<T, R> extends Observable<R> {
        public final T a;
        public final fm6<? super T, ? extends eeb<? extends R>> b;

        public b(T t, fm6<? super T, ? extends eeb<? extends R>> fm6Var) {
            this.a = t;
            this.b = fm6Var;
        }

        @Override // io.reactivex.Observable
        public void subscribeActual(vgb<? super R> vgbVar) {
            try {
                eeb eebVar = (eeb) d3b.requireNonNull(this.b.apply(this.a), "The mapper returned a null ObservableSource");
                if (!(eebVar instanceof Callable)) {
                    eebVar.subscribe(vgbVar);
                    return;
                }
                try {
                    Object objCall = ((Callable) eebVar).call();
                    if (objCall == null) {
                        vr4.complete(vgbVar);
                        return;
                    }
                    a aVar = new a(vgbVar, objCall);
                    vgbVar.onSubscribe(aVar);
                    aVar.run();
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    vr4.error(th, vgbVar);
                }
            } catch (Throwable th2) {
                vr4.error(th2, vgbVar);
            }
        }
    }

    private bdb() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> Observable<U> scalarXMap(T t, fm6<? super T, ? extends eeb<? extends U>> fm6Var) {
        return exd.onAssembly(new b(t, fm6Var));
    }

    public static <T, R> boolean tryScalarXMapSubscribe(eeb<T> eebVar, vgb<? super R> vgbVar, fm6<? super T, ? extends eeb<? extends R>> fm6Var) {
        if (!(eebVar instanceof Callable)) {
            return false;
        }
        try {
            a05 a05Var = (Object) ((Callable) eebVar).call();
            if (a05Var == null) {
                vr4.complete(vgbVar);
                return true;
            }
            try {
                eeb eebVar2 = (eeb) d3b.requireNonNull(fm6Var.apply(a05Var), "The mapper returned a null ObservableSource");
                if (eebVar2 instanceof Callable) {
                    try {
                        Object objCall = ((Callable) eebVar2).call();
                        if (objCall == null) {
                            vr4.complete(vgbVar);
                            return true;
                        }
                        a aVar = new a(vgbVar, objCall);
                        vgbVar.onSubscribe(aVar);
                        aVar.run();
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        vr4.error(th, vgbVar);
                        return true;
                    }
                } else {
                    eebVar2.subscribe(vgbVar);
                }
                return true;
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                vr4.error(th2, vgbVar);
                return true;
            }
        } catch (Throwable th3) {
            ez4.throwIfFatal(th3);
            vr4.error(th3, vgbVar);
            return true;
        }
    }
}
