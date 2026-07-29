package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class fyb<T> extends ww5<T> {
    public final mxb<? extends T> b;
    public final fz0<T, T, T> c;

    public static final class a<T> extends AtomicReference<vof> implements v76<T> {
        private static final long serialVersionUID = -7954444275102466525L;
        public final b<T> a;
        public final fz0<T, T, T> b;
        public T c;
        public boolean d;

        public a(b<T> bVar, fz0<T, T, T> fz0Var) {
            this.a = bVar;
            this.b = fz0Var;
        }

        public void a() {
            cpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.b(this.c);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.d) {
                exd.onError(th);
            } else {
                this.d = true;
                this.a.innerError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            T t2 = this.c;
            if (t2 == null) {
                this.c = t;
                return;
            }
            try {
                this.c = (T) d3b.requireNonNull(this.b.apply(t2, t), "The reducer returned a null value");
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                get().cancel();
                onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.setOnce(this, vofVar, Long.MAX_VALUE);
        }
    }

    public static final class b<T> extends lw3<T> {
        private static final long serialVersionUID = -5370107872170712765L;
        public final a<T>[] L;
        public final fz0<T, T, T> M;
        public final AtomicReference<c<T>> N;
        public final AtomicInteger Q;
        public final AtomicReference<Throwable> X;

        public b(oof<? super T> oofVar, int i, fz0<T, T, T> fz0Var) {
            super(oofVar);
            this.N = new AtomicReference<>();
            this.Q = new AtomicInteger();
            this.X = new AtomicReference<>();
            a<T>[] aVarArr = new a[i];
            for (int i2 = 0; i2 < i; i2++) {
                aVarArr[i2] = new a<>(this, fz0Var);
            }
            this.L = aVarArr;
            this.M = fz0Var;
            this.Q.lazySet(i);
        }

        public c<T> a(T t) {
            c<T> cVar;
            int iB;
            while (true) {
                cVar = this.N.get();
                if (cVar == null) {
                    cVar = new c<>();
                    if (!fra.a(this.N, null, cVar)) {
                        continue;
                    }
                }
                iB = cVar.b();
                if (iB >= 0) {
                    break;
                }
                fra.a(this.N, cVar, null);
            }
            if (iB == 0) {
                cVar.a = t;
            } else {
                cVar.b = t;
            }
            if (!cVar.a()) {
                return null;
            }
            fra.a(this.N, cVar, null);
            return cVar;
        }

        public void b(T t) {
            if (t != null) {
                while (true) {
                    c<T> cVarA = a(t);
                    if (cVarA == null) {
                        break;
                    }
                    try {
                        t = (T) d3b.requireNonNull(this.M.apply(cVarA.a, cVarA.b), "The reducer returned a null value");
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        innerError(th);
                        return;
                    }
                }
            }
            if (this.Q.decrementAndGet() == 0) {
                c<T> cVar = this.N.get();
                this.N.lazySet(null);
                if (cVar != null) {
                    complete(cVar.a);
                } else {
                    this.a.onComplete();
                }
            }
        }

        @Override // defpackage.lw3, defpackage.vof
        public void cancel() {
            for (a<T> aVar : this.L) {
                aVar.a();
            }
        }

        public void innerError(Throwable th) {
            if (fra.a(this.X, null, th)) {
                cancel();
                this.a.onError(th);
            } else if (th != this.X.get()) {
                exd.onError(th);
            }
        }
    }

    public static final class c<T> extends AtomicInteger {
        private static final long serialVersionUID = 473971317683868662L;
        public T a;
        public T b;
        public final AtomicInteger c = new AtomicInteger();

        public boolean a() {
            return this.c.incrementAndGet() == 2;
        }

        public int b() {
            int i;
            do {
                i = get();
                if (i >= 2) {
                    return -1;
                }
            } while (!compareAndSet(i, i + 1));
            return i;
        }
    }

    public fyb(mxb<? extends T> mxbVar, fz0<T, T, T> fz0Var) {
        this.b = mxbVar;
        this.c = fz0Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        b bVar = new b(oofVar, this.b.parallelism(), this.c);
        oofVar.onSubscribe(bVar);
        this.b.subscribe(bVar.L);
    }
}
