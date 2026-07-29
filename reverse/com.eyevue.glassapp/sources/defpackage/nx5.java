package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class nx5<T, U extends Collection<? super T>, Open, Close> extends n1<T, U> {
    public final Callable<U> c;
    public final p1d<? extends Open> d;
    public final fm6<? super Open, ? extends p1d<? extends Close>> e;

    public static final class a<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements v76<T>, vof {
        private static final long serialVersionUID = -8466418554264089604L;
        public volatile boolean F;
        public volatile boolean L;
        public long M;
        public long Q;
        public final oof<? super C> a;
        public final Callable<C> b;
        public final p1d<? extends Open> c;
        public final fm6<? super Open, ? extends p1d<? extends Close>> d;
        public final ucf<C> H = new ucf<>(ww5.bufferSize());
        public final xm2 e = new xm2();
        public final AtomicLong f = new AtomicLong();
        public final AtomicReference<vof> m = new AtomicReference<>();
        public Map<Long, C> N = new LinkedHashMap();
        public final nb0 C = new nb0();

        /* JADX INFO: renamed from: nx5$a$a, reason: collision with other inner class name */
        public static final class C0568a<Open> extends AtomicReference<vof> implements v76<Open>, p84 {
            private static final long serialVersionUID = -8498650778633225126L;
            public final a<?, ?, Open, ?> a;

            public C0568a(a<?, ?, Open, ?> aVar) {
                this.a = aVar;
            }

            @Override // defpackage.p84
            public void dispose() {
                cpf.cancel(this);
            }

            @Override // defpackage.p84
            public boolean isDisposed() {
                return get() == cpf.CANCELLED;
            }

            @Override // defpackage.oof
            public void onComplete() {
                lazySet(cpf.CANCELLED);
                this.a.e(this);
            }

            @Override // defpackage.oof
            public void onError(Throwable th) {
                lazySet(cpf.CANCELLED);
                this.a.a(this, th);
            }

            @Override // defpackage.oof
            public void onNext(Open open) {
                this.a.d(open);
            }

            @Override // defpackage.v76, defpackage.oof
            public void onSubscribe(vof vofVar) {
                cpf.setOnce(this, vofVar, Long.MAX_VALUE);
            }
        }

        public a(oof<? super C> oofVar, p1d<? extends Open> p1dVar, fm6<? super Open, ? extends p1d<? extends Close>> fm6Var, Callable<C> callable) {
            this.a = oofVar;
            this.b = callable;
            this.c = p1dVar;
            this.d = fm6Var;
        }

        public void a(p84 p84Var, Throwable th) {
            cpf.cancel(this.m);
            this.e.delete(p84Var);
            onError(th);
        }

        public void b(b<T, C> bVar, long j) {
            boolean z;
            this.e.delete(bVar);
            if (this.e.size() == 0) {
                cpf.cancel(this.m);
                z = true;
            } else {
                z = false;
            }
            synchronized (this) {
                try {
                    Map<Long, C> map = this.N;
                    if (map == null) {
                        return;
                    }
                    this.H.offer(map.remove(Long.valueOf(j)));
                    if (z) {
                        this.F = true;
                    }
                    c();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            long j = this.Q;
            oof<? super C> oofVar = this.a;
            ucf<C> ucfVar = this.H;
            int iAddAndGet = 1;
            do {
                long j2 = this.f.get();
                while (j != j2) {
                    if (this.L) {
                        ucfVar.clear();
                        return;
                    }
                    boolean z = this.F;
                    if (z && this.C.get() != null) {
                        ucfVar.clear();
                        oofVar.onError(this.C.terminate());
                        return;
                    }
                    C cPoll = ucfVar.poll();
                    boolean z2 = cPoll == null;
                    if (z && z2) {
                        oofVar.onComplete();
                        return;
                    } else {
                        if (z2) {
                            break;
                        }
                        oofVar.onNext(cPoll);
                        j++;
                    }
                }
                if (j == j2) {
                    if (this.L) {
                        ucfVar.clear();
                        return;
                    }
                    if (this.F) {
                        if (this.C.get() != null) {
                            ucfVar.clear();
                            oofVar.onError(this.C.terminate());
                            return;
                        } else if (ucfVar.isEmpty()) {
                            oofVar.onComplete();
                            return;
                        }
                    }
                }
                this.Q = j;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // defpackage.vof
        public void cancel() {
            if (cpf.cancel(this.m)) {
                this.L = true;
                this.e.dispose();
                synchronized (this) {
                    this.N = null;
                }
                if (getAndIncrement() != 0) {
                    this.H.clear();
                }
            }
        }

        public void d(Open open) {
            try {
                Collection collection = (Collection) d3b.requireNonNull(this.b.call(), "The bufferSupplier returned a null Collection");
                p1d p1dVar = (p1d) d3b.requireNonNull(this.d.apply(open), "The bufferClose returned a null Publisher");
                long j = this.M;
                this.M = 1 + j;
                synchronized (this) {
                    try {
                        Map<Long, C> map = this.N;
                        if (map == null) {
                            return;
                        }
                        map.put(Long.valueOf(j), (C) collection);
                        b bVar = new b(this, j);
                        this.e.add(bVar);
                        p1dVar.subscribe(bVar);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                cpf.cancel(this.m);
                onError(th2);
            }
        }

        public void e(C0568a<Open> c0568a) {
            this.e.delete(c0568a);
            if (this.e.size() == 0) {
                cpf.cancel(this.m);
                this.F = true;
                c();
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.e.dispose();
            synchronized (this) {
                try {
                    Map<Long, C> map = this.N;
                    if (map == null) {
                        return;
                    }
                    Iterator<C> it = map.values().iterator();
                    while (it.hasNext()) {
                        this.H.offer(it.next());
                    }
                    this.N = null;
                    this.F = true;
                    c();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (!this.C.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            this.e.dispose();
            synchronized (this) {
                this.N = null;
            }
            this.F = true;
            c();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            synchronized (this) {
                try {
                    Map<Long, C> map = this.N;
                    if (map == null) {
                        return;
                    }
                    Iterator<C> it = map.values().iterator();
                    while (it.hasNext()) {
                        it.next().add(t);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.setOnce(this.m, vofVar)) {
                C0568a c0568a = new C0568a(this);
                this.e.add(c0568a);
                this.c.subscribe(c0568a);
                vofVar.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            xm0.add(this.f, j);
            c();
        }
    }

    public static final class b<T, C extends Collection<? super T>> extends AtomicReference<vof> implements v76<Object>, p84 {
        private static final long serialVersionUID = -8498650778633225126L;
        public final a<T, C, ?, ?> a;
        public final long b;

        public b(a<T, C, ?, ?> aVar, long j) {
            this.a = aVar;
            this.b = j;
        }

        @Override // defpackage.p84
        public void dispose() {
            cpf.cancel(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get() == cpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            vof vofVar = get();
            cpf cpfVar = cpf.CANCELLED;
            if (vofVar != cpfVar) {
                lazySet(cpfVar);
                this.a.b(this, this.b);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            vof vofVar = get();
            cpf cpfVar = cpf.CANCELLED;
            if (vofVar == cpfVar) {
                exd.onError(th);
            } else {
                lazySet(cpfVar);
                this.a.a(this, th);
            }
        }

        @Override // defpackage.oof
        public void onNext(Object obj) {
            vof vofVar = get();
            cpf cpfVar = cpf.CANCELLED;
            if (vofVar != cpfVar) {
                lazySet(cpfVar);
                vofVar.cancel();
                this.a.b(this, this.b);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.setOnce(this, vofVar, Long.MAX_VALUE);
        }
    }

    public nx5(ww5<T> ww5Var, p1d<? extends Open> p1dVar, fm6<? super Open, ? extends p1d<? extends Close>> fm6Var, Callable<U> callable) {
        super(ww5Var);
        this.d = p1dVar;
        this.e = fm6Var;
        this.c = callable;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super U> oofVar) {
        a aVar = new a(oofVar, this.d, this.e, this.c);
        oofVar.onSubscribe(aVar);
        this.b.subscribe((v76) aVar);
    }
}
