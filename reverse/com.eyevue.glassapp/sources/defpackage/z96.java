package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class z96<T, B, V> extends n1<T, ww5<T>> {
    public final p1d<B> c;
    public final fm6<? super B, ? extends p1d<V>> d;
    public final int e;

    public static final class a<T, V> extends p94<V> {
        public final c<T, ?, V> b;
        public final f1h<T> c;
        public boolean d;

        public a(c<T, ?, V> cVar, f1h<T> f1hVar) {
            this.b = cVar;
            this.c = f1hVar;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.b.c(this);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.d) {
                exd.onError(th);
            } else {
                this.d = true;
                this.b.e(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(V v) {
            a();
            onComplete();
        }
    }

    public static final class b<T, B> extends p94<B> {
        public final c<T, B, ?> b;

        public b(c<T, B, ?> cVar) {
            this.b = cVar;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.b.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.b.e(th);
        }

        @Override // defpackage.oof
        public void onNext(B b) {
            this.b.f(b);
        }
    }

    public static final class c<T, B, V> extends s4d<T, Object, ww5<T>> implements vof {
        public final p1d<B> P1;
        public final fm6<? super B, ? extends p1d<V>> Q1;
        public final int R1;
        public final xm2 S1;
        public vof T1;
        public final AtomicReference<p84> U1;
        public final List<f1h<T>> V1;
        public final AtomicLong W1;
        public final AtomicBoolean X1;

        public c(oof<? super ww5<T>> oofVar, p1d<B> p1dVar, fm6<? super B, ? extends p1d<V>> fm6Var, int i) {
            super(oofVar, new cla());
            this.U1 = new AtomicReference<>();
            AtomicLong atomicLong = new AtomicLong();
            this.W1 = atomicLong;
            this.X1 = new AtomicBoolean();
            this.P1 = p1dVar;
            this.Q1 = fm6Var;
            this.R1 = i;
            this.S1 = new xm2();
            this.V1 = new ArrayList();
            atomicLong.lazySet(1L);
        }

        @Override // defpackage.s4d, defpackage.m4d
        public boolean accept(oof<? super ww5<T>> oofVar, Object obj) {
            return false;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public void c(a<T, V> aVar) {
            this.S1.delete(aVar);
            this.L1.offer((U) new d(aVar.c, null));
            if (enter()) {
                d();
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.X1.compareAndSet(false, true)) {
                d94.dispose(this.U1);
                if (this.W1.decrementAndGet() == 0) {
                    this.T1.cancel();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void d() {
            fxe fxeVar = this.L1;
            oof<? super V> oofVar = this.K1;
            List<f1h<T>> list = this.V1;
            int iLeave = 1;
            while (true) {
                boolean z = this.N1;
                Object objPoll = fxeVar.poll();
                boolean z2 = objPoll == null;
                if (z && z2) {
                    dispose();
                    Throwable th = this.O1;
                    if (th != null) {
                        Iterator<f1h<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                    } else {
                        Iterator<f1h<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                    }
                    list.clear();
                    return;
                }
                if (z2) {
                    iLeave = leave(-iLeave);
                    if (iLeave == 0) {
                        return;
                    }
                } else if (objPoll instanceof d) {
                    d dVar = (d) objPoll;
                    f1h<T> f1hVar = dVar.a;
                    if (f1hVar != null) {
                        if (list.remove(f1hVar)) {
                            dVar.a.onComplete();
                            if (this.W1.decrementAndGet() == 0) {
                                dispose();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.X1.get()) {
                        f1h<T> f1hVarCreate = f1h.create(this.R1);
                        long jRequested = requested();
                        if (jRequested != 0) {
                            list.add(f1hVarCreate);
                            oofVar.onNext(f1hVarCreate);
                            if (jRequested != Long.MAX_VALUE) {
                                produced(1L);
                            }
                            try {
                                p1d p1dVar = (p1d) d3b.requireNonNull(this.Q1.apply(dVar.b), "The publisher supplied is null");
                                a aVar = new a(this, f1hVarCreate);
                                if (this.S1.add(aVar)) {
                                    this.W1.getAndIncrement();
                                    p1dVar.subscribe(aVar);
                                }
                            } catch (Throwable th2) {
                                cancel();
                                oofVar.onError(th2);
                            }
                        } else {
                            cancel();
                            oofVar.onError(new rfa("Could not deliver new window due to lack of requests"));
                        }
                    }
                } else {
                    Iterator<f1h<T>> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().onNext(j0b.getValue(objPoll));
                    }
                }
            }
        }

        public void dispose() {
            this.S1.dispose();
            d94.dispose(this.U1);
        }

        public void e(Throwable th) {
            this.T1.cancel();
            this.S1.dispose();
            d94.dispose(this.U1);
            this.K1.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public void f(B b) {
            this.L1.offer((U) new d(null, b));
            if (enter()) {
                d();
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.N1) {
                return;
            }
            this.N1 = true;
            if (enter()) {
                d();
            }
            if (this.W1.decrementAndGet() == 0) {
                this.S1.dispose();
            }
            this.K1.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.N1) {
                exd.onError(th);
                return;
            }
            this.O1 = th;
            this.N1 = true;
            if (enter()) {
                d();
            }
            if (this.W1.decrementAndGet() == 0) {
                this.S1.dispose();
            }
            this.K1.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.N1) {
                return;
            }
            if (fastEnter()) {
                Iterator<f1h<T>> it = this.V1.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t);
                }
                if (leave(-1) == 0) {
                    return;
                }
            } else {
                this.L1.offer((U) j0b.next(t));
                if (!enter()) {
                    return;
                }
            }
            d();
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.T1, vofVar)) {
                this.T1 = vofVar;
                this.K1.onSubscribe(this);
                if (this.X1.get()) {
                    return;
                }
                b bVar = new b(this);
                if (fra.a(this.U1, null, bVar)) {
                    vofVar.request(Long.MAX_VALUE);
                    this.P1.subscribe(bVar);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            requested(j);
        }
    }

    public static final class d<T, B> {
        public final f1h<T> a;
        public final B b;

        public d(f1h<T> f1hVar, B b) {
            this.a = f1hVar;
            this.b = b;
        }
    }

    public z96(ww5<T> ww5Var, p1d<B> p1dVar, fm6<? super B, ? extends p1d<V>> fm6Var, int i) {
        super(ww5Var);
        this.c = p1dVar;
        this.d = fm6Var;
        this.e = i;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super ww5<T>> oofVar) {
        this.b.subscribe((v76) new c(new vie(oofVar), this.c, this.d, this.e));
    }
}
