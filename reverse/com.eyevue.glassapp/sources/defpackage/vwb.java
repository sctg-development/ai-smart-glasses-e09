package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
public final class vwb<T, A, R> extends vw5<R> {
    public final lxb<? extends T> b;
    public final Collector<T, A, R> c;

    public static final class a<T, A, R> extends AtomicReference<vof> implements u76<T> {
        private static final long serialVersionUID = -7954444275102466525L;
        public final b<T, A, R> a;
        public final BiConsumer<A, T> b;
        public final BinaryOperator<A> c;
        public A d;
        public boolean e;

        public a(b<T, A, R> parent, A container, BiConsumer<A, T> accumulator, BinaryOperator<A> combiner) {
            this.a = parent;
            this.b = accumulator;
            this.c = combiner;
            this.d = container;
        }

        public void a() {
            bpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.e) {
                return;
            }
            A a = this.d;
            this.d = null;
            this.e = true;
            this.a.b(a, this.c);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.e) {
                dxd.onError(t);
                return;
            }
            this.d = null;
            this.e = true;
            this.a.innerError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            try {
                this.b.accept(this.d, t);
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

    public static final class b<T, A, R> extends kw3<R> {
        private static final long serialVersionUID = -5370107872170712765L;
        public final a<T, A, R>[] L;
        public final AtomicReference<c<A>> M;
        public final AtomicInteger N;
        public final mb0 Q;
        public final Function<A, R> X;

        public b(oof<? super R> subscriber, int n, Collector<T, A, R> collector) {
            super(subscriber);
            this.M = new AtomicReference<>();
            this.N = new AtomicInteger();
            this.Q = new mb0();
            this.X = collector.finisher();
            a<T, A, R>[] aVarArr = new a[n];
            for (int i = 0; i < n; i++) {
                aVarArr[i] = new a<>(this, collector.supplier().get(), collector.accumulator(), collector.combiner());
            }
            this.L = aVarArr;
            this.N.lazySet(n);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c<A> a(A value) {
            c<A> cVar;
            int iB;
            while (true) {
                cVar = this.M.get();
                if (cVar == null) {
                    cVar = new c<>();
                    if (!fra.a(this.M, null, cVar)) {
                        continue;
                    }
                }
                iB = cVar.b();
                if (iB >= 0) {
                    break;
                }
                fra.a(this.M, cVar, null);
            }
            if (iB == 0) {
                cVar.a = value;
            } else {
                cVar.b = value;
            }
            if (!cVar.a()) {
                return null;
            }
            fra.a(this.M, cVar, null);
            return cVar;
        }

        public void b(A a, BinaryOperator<A> binaryOperator) {
            while (true) {
                c<A> cVarA = a(a);
                if (cVarA == null) {
                    break;
                }
                try {
                    a = (A) binaryOperator.apply(cVarA.a, cVarA.b);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    innerError(th);
                    return;
                }
            }
            if (this.N.decrementAndGet() == 0) {
                c<A> cVar = this.M.get();
                this.M.lazySet(null);
                try {
                    R rApply = this.X.apply(cVar.a);
                    Objects.requireNonNull(rApply, "The finisher returned a null value");
                    complete(rApply);
                } catch (Throwable th2) {
                    fz4.throwIfFatal(th2);
                    innerError(th2);
                }
            }
        }

        @Override // defpackage.kw3, defpackage.vof
        public void cancel() {
            for (a<T, A, R> aVar : this.L) {
                aVar.a();
            }
        }

        public void innerError(Throwable ex) {
            if (this.Q.compareAndSet(null, ex)) {
                cancel();
                this.a.onError(ex);
            } else if (ex != this.Q.get()) {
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

    public vwb(lxb<? extends T> source, Collector<T, A, R> collector) {
        this.b = source;
        this.c = collector;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        try {
            b bVar = new b(s, this.b.parallelism(), this.c);
            s.onSubscribe(bVar);
            this.b.subscribe(bVar.L);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            os4.error(th, s);
        }
    }
}
