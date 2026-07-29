package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class aab<TLeft, TRight, TLeftEnd, TRightEnd, R> extends w3<TLeft, R> {
    public final deb<? extends TRight> b;
    public final im6<? super TLeft, ? extends deb<TLeftEnd>> c;
    public final im6<? super TRight, ? extends deb<TRightEnd>> d;
    public final ez0<? super TLeft, ? super TRight, ? extends R> e;

    public static final class a<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements o84, m9b.b {
        public static final Integer Q = 1;
        public static final Integer X = 2;
        public static final Integer Y = 3;
        public static final Integer Z = 4;
        private static final long serialVersionUID = -6071216598687999801L;
        public final im6<? super TRight, ? extends deb<TRightEnd>> C;
        public final ez0<? super TLeft, ? super TRight, ? extends R> F;
        public int L;
        public int M;
        public volatile boolean N;
        public final wgb<? super R> a;
        public final im6<? super TLeft, ? extends deb<TLeftEnd>> m;
        public final wm2 c = new wm2();
        public final tcf<Object> b = new tcf<>(c4b.bufferSize());
        public final Map<Integer, TLeft> d = new LinkedHashMap();
        public final Map<Integer, TRight> e = new LinkedHashMap();
        public final AtomicReference<Throwable> f = new AtomicReference<>();
        public final AtomicInteger H = new AtomicInteger(2);

        public a(wgb<? super R> actual, im6<? super TLeft, ? extends deb<TLeftEnd>> leftEnd, im6<? super TRight, ? extends deb<TRightEnd>> rightEnd, ez0<? super TLeft, ? super TRight, ? extends R> resultSelector) {
            this.a = actual;
            this.m = leftEnd;
            this.C = rightEnd;
            this.F = resultSelector;
        }

        public void a() {
            this.c.dispose();
        }

        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            tcf<?> tcfVar = this.b;
            wgb<? super R> wgbVar = this.a;
            int iAddAndGet = 1;
            while (!this.N) {
                if (this.f.get() != null) {
                    tcfVar.clear();
                    a();
                    c(wgbVar);
                    return;
                }
                boolean z = this.H.get() == 0;
                Integer num = (Integer) tcfVar.poll();
                boolean z2 = num == null;
                if (z && z2) {
                    this.d.clear();
                    this.e.clear();
                    this.c.dispose();
                    wgbVar.onComplete();
                    return;
                }
                if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = tcfVar.poll();
                    if (num == Q) {
                        int i = this.L;
                        this.L = i + 1;
                        this.d.put(Integer.valueOf(i), (TLeft) objPoll);
                        try {
                            deb debVarApply = this.m.apply(objPoll);
                            Objects.requireNonNull(debVarApply, "The leftEnd returned a null ObservableSource");
                            deb debVar = debVarApply;
                            m9b.c cVar = new m9b.c(this, true, i);
                            this.c.add(cVar);
                            debVar.subscribe(cVar);
                            if (this.f.get() != null) {
                                tcfVar.clear();
                                a();
                                c(wgbVar);
                                return;
                            }
                            Iterator<TRight> it = this.e.values().iterator();
                            while (it.hasNext()) {
                                try {
                                    R rApply = this.F.apply(objPoll, it.next());
                                    Objects.requireNonNull(rApply, "The resultSelector returned a null value");
                                    wgbVar.onNext(rApply);
                                } catch (Throwable th) {
                                    d(th, wgbVar, tcfVar);
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            d(th2, wgbVar, tcfVar);
                            return;
                        }
                    } else if (num == X) {
                        int i2 = this.M;
                        this.M = i2 + 1;
                        this.e.put(Integer.valueOf(i2), (TRight) objPoll);
                        try {
                            deb debVarApply2 = this.C.apply(objPoll);
                            Objects.requireNonNull(debVarApply2, "The rightEnd returned a null ObservableSource");
                            deb debVar2 = debVarApply2;
                            m9b.c cVar2 = new m9b.c(this, false, i2);
                            this.c.add(cVar2);
                            debVar2.subscribe(cVar2);
                            if (this.f.get() != null) {
                                tcfVar.clear();
                                a();
                                c(wgbVar);
                                return;
                            }
                            Iterator<TLeft> it2 = this.d.values().iterator();
                            while (it2.hasNext()) {
                                try {
                                    R rApply2 = this.F.apply(it2.next(), objPoll);
                                    Objects.requireNonNull(rApply2, "The resultSelector returned a null value");
                                    wgbVar.onNext(rApply2);
                                } catch (Throwable th3) {
                                    d(th3, wgbVar, tcfVar);
                                    return;
                                }
                            }
                        } catch (Throwable th4) {
                            d(th4, wgbVar, tcfVar);
                            return;
                        }
                    } else if (num == Y) {
                        m9b.c cVar3 = (m9b.c) objPoll;
                        this.d.remove(Integer.valueOf(cVar3.c));
                        this.c.remove(cVar3);
                    } else {
                        m9b.c cVar4 = (m9b.c) objPoll;
                        this.e.remove(Integer.valueOf(cVar4.c));
                        this.c.remove(cVar4);
                    }
                }
            }
            tcfVar.clear();
        }

        public void c(wgb<?> a) {
            Throwable thTerminate = bz4.terminate(this.f);
            this.d.clear();
            this.e.clear();
            a.onError(thTerminate);
        }

        public void d(Throwable exc, wgb<?> a, tcf<?> q) {
            fz4.throwIfFatal(exc);
            bz4.addThrowable(this.f, exc);
            q.clear();
            a();
            c(a);
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.N) {
                return;
            }
            this.N = true;
            a();
            if (getAndIncrement() == 0) {
                this.b.clear();
            }
        }

        @Override // m9b.b
        public void innerClose(boolean isLeft, m9b.c index) {
            synchronized (this) {
                try {
                    this.b.offer(isLeft ? Y : Z, index);
                } catch (Throwable th) {
                    throw th;
                }
            }
            b();
        }

        @Override // m9b.b
        public void innerCloseError(Throwable ex) {
            if (bz4.addThrowable(this.f, ex)) {
                b();
            } else {
                dxd.onError(ex);
            }
        }

        @Override // m9b.b
        public void innerComplete(m9b.d sender) {
            this.c.delete(sender);
            this.H.decrementAndGet();
            b();
        }

        @Override // m9b.b
        public void innerError(Throwable ex) {
            if (!bz4.addThrowable(this.f, ex)) {
                dxd.onError(ex);
            } else {
                this.H.decrementAndGet();
                b();
            }
        }

        @Override // m9b.b
        public void innerValue(boolean isLeft, Object o) {
            synchronized (this) {
                try {
                    this.b.offer(isLeft ? Q : X, o);
                } catch (Throwable th) {
                    throw th;
                }
            }
            b();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.N;
        }
    }

    public aab(deb<TLeft> source, deb<? extends TRight> other, im6<? super TLeft, ? extends deb<TLeftEnd>> leftEnd, im6<? super TRight, ? extends deb<TRightEnd>> rightEnd, ez0<? super TLeft, ? super TRight, ? extends R> resultSelector) {
        super(source);
        this.b = other;
        this.c = leftEnd;
        this.d = rightEnd;
        this.e = resultSelector;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> wgbVar) {
        a aVar = new a(wgbVar, this.c, this.d, this.e);
        wgbVar.onSubscribe(aVar);
        m9b.d dVar = new m9b.d(aVar, true);
        aVar.c.add(dVar);
        m9b.d dVar2 = new m9b.d(aVar, false);
        aVar.c.add(dVar2);
        this.a.subscribe(dVar);
        this.b.subscribe(dVar2);
    }
}
