package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class a36<TLeft, TRight, TLeftEnd, TRightEnd, R> extends n1<TLeft, R> {
    public final p1d<? extends TRight> c;
    public final fm6<? super TLeft, ? extends p1d<TLeftEnd>> d;
    public final fm6<? super TRight, ? extends p1d<TRightEnd>> e;
    public final fz0<? super TLeft, ? super TRight, ? extends R> f;

    public static final class a<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements vof, m26.b {
        public static final Integer X = 1;
        public static final Integer Y = 2;
        public static final Integer Z = 3;
        public static final Integer g1 = 4;
        private static final long serialVersionUID = -6071216598687999801L;
        public final fm6<? super TLeft, ? extends p1d<TLeftEnd>> C;
        public final fm6<? super TRight, ? extends p1d<TRightEnd>> F;
        public final fz0<? super TLeft, ? super TRight, ? extends R> H;
        public int M;
        public int N;
        public volatile boolean Q;
        public final oof<? super R> a;
        public final AtomicLong b = new AtomicLong();
        public final xm2 d = new xm2();
        public final ucf<Object> c = new ucf<>(ww5.bufferSize());
        public final Map<Integer, TLeft> e = new LinkedHashMap();
        public final Map<Integer, TRight> f = new LinkedHashMap();
        public final AtomicReference<Throwable> m = new AtomicReference<>();
        public final AtomicInteger L = new AtomicInteger(2);

        public a(oof<? super R> oofVar, fm6<? super TLeft, ? extends p1d<TLeftEnd>> fm6Var, fm6<? super TRight, ? extends p1d<TRightEnd>> fm6Var2, fz0<? super TLeft, ? super TRight, ? extends R> fz0Var) {
            this.a = oofVar;
            this.C = fm6Var;
            this.F = fm6Var2;
            this.H = fz0Var;
        }

        public void a() {
            this.d.dispose();
        }

        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            ucf<Object> ucfVar = this.c;
            oof<?> oofVar = this.a;
            boolean z = true;
            int iAddAndGet = 1;
            while (!this.Q) {
                if (this.m.get() != null) {
                    ucfVar.clear();
                    a();
                    c(oofVar);
                    return;
                }
                boolean z2 = this.L.get() == 0 ? z : false;
                Integer num = (Integer) ucfVar.poll();
                boolean z3 = num == null ? z : false;
                if (z2 && z3) {
                    this.e.clear();
                    this.f.clear();
                    this.d.dispose();
                    oofVar.onComplete();
                    return;
                }
                if (z3) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = ucfVar.poll();
                    if (num == X) {
                        int i = this.M;
                        this.M = i + 1;
                        this.e.put(Integer.valueOf(i), (TLeft) objPoll);
                        try {
                            p1d p1dVar = (p1d) d3b.requireNonNull(this.C.apply(objPoll), "The leftEnd returned a null Publisher");
                            m26.c cVar = new m26.c(this, z, i);
                            this.d.add(cVar);
                            p1dVar.subscribe(cVar);
                            if (this.m.get() != null) {
                                ucfVar.clear();
                                a();
                                c(oofVar);
                                return;
                            }
                            long j = this.b.get();
                            Iterator<TRight> it = this.f.values().iterator();
                            long j2 = 0;
                            while (it.hasNext()) {
                                try {
                                    a06 a06Var = (Object) d3b.requireNonNull(this.H.apply(objPoll, it.next()), "The resultSelector returned a null value");
                                    if (j2 == j) {
                                        az4.addThrowable(this.m, new rfa("Could not emit value due to lack of requests"));
                                        ucfVar.clear();
                                        a();
                                        c(oofVar);
                                        return;
                                    }
                                    oofVar.onNext(a06Var);
                                    j2++;
                                } catch (Throwable th) {
                                    d(th, oofVar, ucfVar);
                                    return;
                                }
                            }
                            if (j2 != 0) {
                                xm0.produced(this.b, j2);
                            }
                        } catch (Throwable th2) {
                            d(th2, oofVar, ucfVar);
                            return;
                        }
                    } else if (num == Y) {
                        int i2 = this.N;
                        this.N = i2 + 1;
                        this.f.put(Integer.valueOf(i2), (TRight) objPoll);
                        try {
                            p1d p1dVar2 = (p1d) d3b.requireNonNull(this.F.apply(objPoll), "The rightEnd returned a null Publisher");
                            m26.c cVar2 = new m26.c(this, false, i2);
                            this.d.add(cVar2);
                            p1dVar2.subscribe(cVar2);
                            if (this.m.get() != null) {
                                ucfVar.clear();
                                a();
                                c(oofVar);
                                return;
                            }
                            long j3 = this.b.get();
                            Iterator<TLeft> it2 = this.e.values().iterator();
                            long j4 = 0;
                            while (it2.hasNext()) {
                                try {
                                    a06 a06Var2 = (Object) d3b.requireNonNull(this.H.apply(it2.next(), objPoll), "The resultSelector returned a null value");
                                    if (j4 == j3) {
                                        az4.addThrowable(this.m, new rfa("Could not emit value due to lack of requests"));
                                        ucfVar.clear();
                                        a();
                                        c(oofVar);
                                        return;
                                    }
                                    oofVar.onNext(a06Var2);
                                    j4++;
                                } catch (Throwable th3) {
                                    d(th3, oofVar, ucfVar);
                                    return;
                                }
                            }
                            if (j4 != 0) {
                                xm0.produced(this.b, j4);
                            }
                        } catch (Throwable th4) {
                            d(th4, oofVar, ucfVar);
                            return;
                        }
                    } else if (num == Z) {
                        m26.c cVar3 = (m26.c) objPoll;
                        this.e.remove(Integer.valueOf(cVar3.c));
                        this.d.remove(cVar3);
                    } else if (num == g1) {
                        m26.c cVar4 = (m26.c) objPoll;
                        this.f.remove(Integer.valueOf(cVar4.c));
                        this.d.remove(cVar4);
                    }
                    z = true;
                }
            }
            ucfVar.clear();
        }

        public void c(oof<?> oofVar) {
            Throwable thTerminate = az4.terminate(this.m);
            this.e.clear();
            this.f.clear();
            oofVar.onError(thTerminate);
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.Q) {
                return;
            }
            this.Q = true;
            a();
            if (getAndIncrement() == 0) {
                this.c.clear();
            }
        }

        public void d(Throwable th, oof<?> oofVar, fxe<?> fxeVar) {
            ez4.throwIfFatal(th);
            az4.addThrowable(this.m, th);
            fxeVar.clear();
            a();
            c(oofVar);
        }

        @Override // m26.b
        public void innerClose(boolean z, m26.c cVar) {
            synchronized (this) {
                try {
                    this.c.offer(z ? Z : g1, cVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            b();
        }

        @Override // m26.b
        public void innerCloseError(Throwable th) {
            if (az4.addThrowable(this.m, th)) {
                b();
            } else {
                exd.onError(th);
            }
        }

        @Override // m26.b
        public void innerComplete(m26.d dVar) {
            this.d.delete(dVar);
            this.L.decrementAndGet();
            b();
        }

        @Override // m26.b
        public void innerError(Throwable th) {
            if (!az4.addThrowable(this.m, th)) {
                exd.onError(th);
            } else {
                this.L.decrementAndGet();
                b();
            }
        }

        @Override // m26.b
        public void innerValue(boolean z, Object obj) {
            synchronized (this) {
                try {
                    this.c.offer(z ? X : Y, obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
            b();
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.b, j);
            }
        }
    }

    public a36(ww5<TLeft> ww5Var, p1d<? extends TRight> p1dVar, fm6<? super TLeft, ? extends p1d<TLeftEnd>> fm6Var, fm6<? super TRight, ? extends p1d<TRightEnd>> fm6Var2, fz0<? super TLeft, ? super TRight, ? extends R> fz0Var) {
        super(ww5Var);
        this.c = p1dVar;
        this.d = fm6Var;
        this.e = fm6Var2;
        this.f = fz0Var;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        a aVar = new a(oofVar, this.d, this.e, this.f);
        oofVar.onSubscribe(aVar);
        m26.d dVar = new m26.d(aVar, true);
        aVar.d.add(dVar);
        m26.d dVar2 = new m26.d(aVar, false);
        aVar.d.add(dVar2);
        this.b.subscribe((v76) dVar);
        this.c.subscribe(dVar2);
    }
}
