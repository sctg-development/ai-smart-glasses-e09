package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class gyb<T> extends vw5<T> {
    public final lxb<? extends T> b;
    public final ez0<T, T, T> c;

    public static final class a<T> extends AtomicReference<vof> implements u76<T> {
        private static final long serialVersionUID = -7954444275102466525L;
        public final b<T> a;
        public final ez0<T, T, T> b;
        public T c;
        public boolean d;

        public a(b<T> parent, ez0<T, T, T> reducer) {
            this.a = parent;
            this.b = reducer;
        }

        public void a() {
            bpf.cancel(this);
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
        public void onError(Throwable t) {
            if (this.d) {
                dxd.onError(t);
            } else {
                this.d = true;
                this.a.innerError(t);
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
                T tApply = this.b.apply(t2, t);
                Objects.requireNonNull(tApply, "The reducer returned a null value");
                this.c = tApply;
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                get().cancel();
                onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.setOnce(this, s, Long.MAX_VALUE);
        }
    }

    public static final class b<T> extends kw3<T> {
        private static final long serialVersionUID = -5370107872170712765L;
        public final a<T>[] L;
        public final ez0<T, T, T> M;
        public final AtomicReference<c<T>> N;
        public final AtomicInteger Q;
        public final mb0 X;

        public b(oof<? super T> subscriber, int n, ez0<T, T, T> reducer) {
            super(subscriber);
            this.N = new AtomicReference<>();
            this.Q = new AtomicInteger();
            this.X = new mb0();
            a<T>[] aVarArr = new a[n];
            for (int i = 0; i < n; i++) {
                aVarArr[i] = new a<>(this, reducer);
            }
            this.L = aVarArr;
            this.M = reducer;
            this.Q.lazySet(n);
        }

        public c<T> a(T value) {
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
                cVar.a = value;
            } else {
                cVar.b = value;
            }
            if (!cVar.a()) {
                return null;
            }
            fra.a(this.N, cVar, null);
            return cVar;
        }

        public void b(T value) {
            if (value != null) {
                while (true) {
                    c<T> cVarA = a(value);
                    if (cVarA == null) {
                        break;
                    }
                    try {
                        value = this.M.apply(cVarA.a, cVarA.b);
                        Objects.requireNonNull(value, "The reducer returned a null value");
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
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

        @Override // defpackage.kw3, defpackage.vof
        public void cancel() {
            for (a<T> aVar : this.L) {
                aVar.a();
            }
        }

        public void innerError(Throwable ex) {
            if (this.X.compareAndSet(null, ex)) {
                cancel();
                this.a.onError(ex);
            } else if (ex != this.X.get()) {
                dxd.onError(ex);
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

    public gyb(lxb<? extends T> source, ez0<T, T, T> reducer) {
        this.b = source;
        this.c = reducer;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        b bVar = new b(s, this.b.parallelism(), this.c);
        s.onSubscribe(bVar);
        this.b.subscribe(bVar.L);
    }
}
