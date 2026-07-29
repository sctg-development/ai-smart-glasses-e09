package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class b36<TLeft, TRight, TLeftEnd, TRightEnd, R> extends m1<TLeft, R> {
    public final p1d<? extends TRight> c;
    public final im6<? super TLeft, ? extends p1d<TLeftEnd>> d;
    public final im6<? super TRight, ? extends p1d<TRightEnd>> e;
    public final ez0<? super TLeft, ? super TRight, ? extends R> f;

    public static final class a<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements vof, n26.b {
        public static final Integer X = 1;
        public static final Integer Y = 2;
        public static final Integer Z = 3;
        public static final Integer g1 = 4;
        private static final long serialVersionUID = -6071216598687999801L;
        public final im6<? super TLeft, ? extends p1d<TLeftEnd>> C;
        public final im6<? super TRight, ? extends p1d<TRightEnd>> F;
        public final ez0<? super TLeft, ? super TRight, ? extends R> H;
        public int M;
        public int N;
        public volatile boolean Q;
        public final oof<? super R> a;
        public final AtomicLong b = new AtomicLong();
        public final wm2 d = new wm2();
        public final tcf<Object> c = new tcf<>(vw5.bufferSize());
        public final Map<Integer, TLeft> e = new LinkedHashMap();
        public final Map<Integer, TRight> f = new LinkedHashMap();
        public final AtomicReference<Throwable> m = new AtomicReference<>();
        public final AtomicInteger L = new AtomicInteger(2);

        public a(oof<? super R> actual, im6<? super TLeft, ? extends p1d<TLeftEnd>> leftEnd, im6<? super TRight, ? extends p1d<TRightEnd>> rightEnd, ez0<? super TLeft, ? super TRight, ? extends R> resultSelector) {
            this.a = actual;
            this.C = leftEnd;
            this.F = rightEnd;
            this.H = resultSelector;
        }

        public void a() {
            this.d.dispose();
        }

        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            tcf<Object> tcfVar = this.c;
            oof<? super R> oofVar = this.a;
            boolean z = true;
            int iAddAndGet = 1;
            while (!this.Q) {
                if (this.m.get() != null) {
                    tcfVar.clear();
                    a();
                    c(oofVar);
                    return;
                }
                boolean z2 = this.L.get() == 0 ? z : false;
                Integer num = (Integer) tcfVar.poll();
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
                    Object objPoll = tcfVar.poll();
                    if (num == X) {
                        int i = this.M;
                        this.M = i + 1;
                        this.e.put(Integer.valueOf(i), (TLeft) objPoll);
                        try {
                            p1d p1dVarApply = this.C.apply(objPoll);
                            Objects.requireNonNull(p1dVarApply, "The leftEnd returned a null Publisher");
                            p1d p1dVar = p1dVarApply;
                            n26.c cVar = new n26.c(this, z, i);
                            this.d.add(cVar);
                            p1dVar.subscribe(cVar);
                            if (this.m.get() != null) {
                                tcfVar.clear();
                                a();
                                c(oofVar);
                                return;
                            }
                            long j = this.b.get();
                            Iterator<TRight> it = this.f.values().iterator();
                            long j2 = 0;
                            while (it.hasNext()) {
                                try {
                                    R rApply = this.H.apply(objPoll, it.next());
                                    Objects.requireNonNull(rApply, "The resultSelector returned a null value");
                                    if (j2 == j) {
                                        bz4.addThrowable(this.m, new qfa("Could not emit value due to lack of requests"));
                                        tcfVar.clear();
                                        a();
                                        c(oofVar);
                                        return;
                                    }
                                    oofVar.onNext(rApply);
                                    j2++;
                                } catch (Throwable th) {
                                    d(th, oofVar, tcfVar);
                                    return;
                                }
                            }
                            if (j2 != 0) {
                                wm0.produced(this.b, j2);
                            }
                        } catch (Throwable th2) {
                            d(th2, oofVar, tcfVar);
                            return;
                        }
                    } else if (num == Y) {
                        int i2 = this.N;
                        this.N = i2 + 1;
                        this.f.put(Integer.valueOf(i2), (TRight) objPoll);
                        try {
                            p1d p1dVarApply2 = this.F.apply(objPoll);
                            Objects.requireNonNull(p1dVarApply2, "The rightEnd returned a null Publisher");
                            p1d p1dVar2 = p1dVarApply2;
                            n26.c cVar2 = new n26.c(this, false, i2);
                            this.d.add(cVar2);
                            p1dVar2.subscribe(cVar2);
                            if (this.m.get() != null) {
                                tcfVar.clear();
                                a();
                                c(oofVar);
                                return;
                            }
                            long j3 = this.b.get();
                            Iterator<TLeft> it2 = this.e.values().iterator();
                            long j4 = 0;
                            while (it2.hasNext()) {
                                try {
                                    R rApply2 = this.H.apply(it2.next(), objPoll);
                                    Objects.requireNonNull(rApply2, "The resultSelector returned a null value");
                                    if (j4 == j3) {
                                        bz4.addThrowable(this.m, new qfa("Could not emit value due to lack of requests"));
                                        tcfVar.clear();
                                        a();
                                        c(oofVar);
                                        return;
                                    }
                                    oofVar.onNext(rApply2);
                                    j4++;
                                } catch (Throwable th3) {
                                    d(th3, oofVar, tcfVar);
                                    return;
                                }
                            }
                            if (j4 != 0) {
                                wm0.produced(this.b, j4);
                            }
                        } catch (Throwable th4) {
                            d(th4, oofVar, tcfVar);
                            return;
                        }
                    } else if (num == Z) {
                        n26.c cVar3 = (n26.c) objPoll;
                        this.e.remove(Integer.valueOf(cVar3.c));
                        this.d.remove(cVar3);
                    } else {
                        n26.c cVar4 = (n26.c) objPoll;
                        this.f.remove(Integer.valueOf(cVar4.c));
                        this.d.remove(cVar4);
                    }
                    z = true;
                }
            }
            tcfVar.clear();
        }

        public void c(oof<?> a) {
            Throwable thTerminate = bz4.terminate(this.m);
            this.e.clear();
            this.f.clear();
            a.onError(thTerminate);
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

        public void d(Throwable exc, oof<?> a, exe<?> q) {
            fz4.throwIfFatal(exc);
            bz4.addThrowable(this.m, exc);
            q.clear();
            a();
            c(a);
        }

        @Override // n26.b
        public void innerClose(boolean isLeft, n26.c index) {
            synchronized (this) {
                try {
                    this.c.offer(isLeft ? Z : g1, index);
                } catch (Throwable th) {
                    throw th;
                }
            }
            b();
        }

        @Override // n26.b
        public void innerCloseError(Throwable ex) {
            if (bz4.addThrowable(this.m, ex)) {
                b();
            } else {
                dxd.onError(ex);
            }
        }

        @Override // n26.b
        public void innerComplete(n26.d sender) {
            this.d.delete(sender);
            this.L.decrementAndGet();
            b();
        }

        @Override // n26.b
        public void innerError(Throwable ex) {
            if (!bz4.addThrowable(this.m, ex)) {
                dxd.onError(ex);
            } else {
                this.L.decrementAndGet();
                b();
            }
        }

        @Override // n26.b
        public void innerValue(boolean isLeft, Object o) {
            synchronized (this) {
                try {
                    this.c.offer(isLeft ? X : Y, o);
                } catch (Throwable th) {
                    throw th;
                }
            }
            b();
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.b, n);
            }
        }
    }

    public b36(vw5<TLeft> source, p1d<? extends TRight> other, im6<? super TLeft, ? extends p1d<TLeftEnd>> leftEnd, im6<? super TRight, ? extends p1d<TRightEnd>> rightEnd, ez0<? super TLeft, ? super TRight, ? extends R> resultSelector) {
        super(source);
        this.c = other;
        this.d = leftEnd;
        this.e = rightEnd;
        this.f = resultSelector;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> oofVar) {
        a aVar = new a(oofVar, this.d, this.e, this.f);
        oofVar.onSubscribe(aVar);
        n26.d dVar = new n26.d(aVar, true);
        aVar.d.add(dVar);
        n26.d dVar2 = new n26.d(aVar, false);
        aVar.d.add(dVar2);
        this.b.subscribe((u76) dVar);
        this.c.subscribe(dVar2);
    }
}
