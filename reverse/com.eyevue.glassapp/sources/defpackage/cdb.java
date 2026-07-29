package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class cdb {

    public static final class a<T> extends AtomicInteger implements j4d<T>, Runnable {
        public static final int c = 0;
        public static final int d = 1;
        public static final int e = 2;
        public static final int f = 3;
        private static final long serialVersionUID = 3880992722410194083L;
        public final wgb<? super T> a;
        public final T b;

        public a(wgb<? super T> observer, T value) {
            this.a = observer;
            this.b = value;
        }

        @Override // defpackage.exe
        public void clear() {
            lazySet(3);
        }

        @Override // defpackage.o84
        public void dispose() {
            set(3);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() == 3;
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return get() != 1;
        }

        @Override // defpackage.exe
        public boolean offer(T value) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // defpackage.exe
        @h1b
        public T poll() {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.b;
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            if ((mode & 1) == 0) {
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

        @Override // defpackage.exe
        public boolean offer(T v1, T v2) {
            throw new UnsupportedOperationException("Should not be called!");
        }
    }

    public static final class b<T, R> extends c4b<R> {
        public final T a;
        public final im6<? super T, ? extends deb<? extends R>> b;

        public b(T value, im6<? super T, ? extends deb<? extends R>> mapper) {
            this.a = value;
            this.b = mapper;
        }

        @Override // defpackage.c4b
        public void subscribeActual(wgb<? super R> wgbVar) {
            try {
                deb<? extends R> debVarApply = this.b.apply(this.a);
                Objects.requireNonNull(debVarApply, "The mapper returned a null ObservableSource");
                deb<? extends R> debVar = debVarApply;
                if (!(debVar instanceof sqf)) {
                    debVar.subscribe(wgbVar);
                    return;
                }
                try {
                    Object obj = ((sqf) debVar).get();
                    if (obj == null) {
                        ur4.complete(wgbVar);
                        return;
                    }
                    a aVar = new a(wgbVar, obj);
                    wgbVar.onSubscribe(aVar);
                    aVar.run();
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    ur4.error(th, wgbVar);
                }
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                ur4.error(th2, wgbVar);
            }
        }
    }

    private cdb() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> c4b<U> scalarXMap(T value, im6<? super T, ? extends deb<? extends U>> mapper) {
        return dxd.onAssembly(new b(value, mapper));
    }

    public static <T, R> boolean tryScalarXMapSubscribe(deb<T> debVar, wgb<? super R> wgbVar, im6<? super T, ? extends deb<? extends R>> im6Var) {
        if (!(debVar instanceof sqf)) {
            return false;
        }
        try {
            a05 a05Var = (Object) ((sqf) debVar).get();
            if (a05Var == null) {
                ur4.complete(wgbVar);
                return true;
            }
            try {
                deb<? extends R> debVarApply = im6Var.apply(a05Var);
                Objects.requireNonNull(debVarApply, "The mapper returned a null ObservableSource");
                deb<? extends R> debVar2 = debVarApply;
                if (debVar2 instanceof sqf) {
                    try {
                        Object obj = ((sqf) debVar2).get();
                        if (obj == null) {
                            ur4.complete(wgbVar);
                            return true;
                        }
                        a aVar = new a(wgbVar, obj);
                        wgbVar.onSubscribe(aVar);
                        aVar.run();
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        ur4.error(th, wgbVar);
                        return true;
                    }
                } else {
                    debVar2.subscribe(wgbVar);
                }
                return true;
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                ur4.error(th2, wgbVar);
                return true;
            }
        } catch (Throwable th3) {
            fz4.throwIfFatal(th3);
            ur4.error(th3, wgbVar);
            return true;
        }
    }
}
