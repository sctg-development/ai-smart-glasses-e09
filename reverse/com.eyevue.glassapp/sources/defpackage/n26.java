package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class n26<TLeft, TRight, TLeftEnd, TRightEnd, R> extends m1<TLeft, R> {
    public final p1d<? extends TRight> c;
    public final im6<? super TLeft, ? extends p1d<TLeftEnd>> d;
    public final im6<? super TRight, ? extends p1d<TRightEnd>> e;
    public final ez0<? super TLeft, ? super vw5<TRight>, ? extends R> f;

    public static final class a<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements vof, b {
        public static final Integer X = 1;
        public static final Integer Y = 2;
        public static final Integer Z = 3;
        public static final Integer g1 = 4;
        private static final long serialVersionUID = -6071216598687999801L;
        public final im6<? super TLeft, ? extends p1d<TLeftEnd>> C;
        public final im6<? super TRight, ? extends p1d<TRightEnd>> F;
        public final ez0<? super TLeft, ? super vw5<TRight>, ? extends R> H;
        public int M;
        public int N;
        public volatile boolean Q;
        public final oof<? super R> a;
        public final AtomicLong b = new AtomicLong();
        public final wm2 d = new wm2();
        public final tcf<Object> c = new tcf<>(vw5.bufferSize());
        public final Map<Integer, g1h<TRight>> e = new LinkedHashMap();
        public final Map<Integer, TRight> f = new LinkedHashMap();
        public final AtomicReference<Throwable> m = new AtomicReference<>();
        public final AtomicInteger L = new AtomicInteger(2);

        public a(oof<? super R> actual, im6<? super TLeft, ? extends p1d<TLeftEnd>> leftEnd, im6<? super TRight, ? extends p1d<TRightEnd>> rightEnd, ez0<? super TLeft, ? super vw5<TRight>, ? extends R> resultSelector) {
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
            int iAddAndGet = 1;
            while (!this.Q) {
                if (this.m.get() != null) {
                    tcfVar.clear();
                    a();
                    c(oofVar);
                    return;
                }
                boolean z = this.L.get() == 0;
                Integer num = (Integer) tcfVar.poll();
                boolean z2 = num == null;
                if (z && z2) {
                    Iterator<g1h<TRight>> it = this.e.values().iterator();
                    while (it.hasNext()) {
                        it.next().onComplete();
                    }
                    this.e.clear();
                    this.f.clear();
                    this.d.dispose();
                    oofVar.onComplete();
                    return;
                }
                if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = tcfVar.poll();
                    if (num == X) {
                        g1h g1hVarCreate = g1h.create();
                        int i = this.M;
                        this.M = i + 1;
                        this.e.put(Integer.valueOf(i), (g1h<TRight>) g1hVarCreate);
                        try {
                            p1d p1dVarApply = this.C.apply(objPoll);
                            Objects.requireNonNull(p1dVarApply, "The leftEnd returned a null Publisher");
                            p1d p1dVar = p1dVarApply;
                            c cVar = new c(this, true, i);
                            this.d.add(cVar);
                            p1dVar.subscribe(cVar);
                            if (this.m.get() != null) {
                                tcfVar.clear();
                                a();
                                c(oofVar);
                                return;
                            }
                            try {
                                R rApply = this.H.apply(objPoll, g1hVarCreate);
                                Objects.requireNonNull(rApply, "The resultSelector returned a null value");
                                if (this.b.get() == 0) {
                                    d(new qfa("Could not emit value due to lack of requests"), oofVar, tcfVar);
                                    return;
                                }
                                oofVar.onNext(rApply);
                                wm0.produced(this.b, 1L);
                                Iterator<TRight> it2 = this.f.values().iterator();
                                while (it2.hasNext()) {
                                    g1hVarCreate.onNext(it2.next());
                                }
                            } catch (Throwable th) {
                                d(th, oofVar, tcfVar);
                                return;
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
                            c cVar2 = new c(this, false, i2);
                            this.d.add(cVar2);
                            p1dVar2.subscribe(cVar2);
                            if (this.m.get() != null) {
                                tcfVar.clear();
                                a();
                                c(oofVar);
                                return;
                            } else {
                                Iterator<g1h<TRight>> it3 = this.e.values().iterator();
                                while (it3.hasNext()) {
                                    it3.next().onNext(objPoll);
                                }
                            }
                        } catch (Throwable th3) {
                            d(th3, oofVar, tcfVar);
                            return;
                        }
                    } else if (num == Z) {
                        c cVar3 = (c) objPoll;
                        g1h<TRight> g1hVarRemove = this.e.remove(Integer.valueOf(cVar3.c));
                        this.d.remove(cVar3);
                        if (g1hVarRemove != null) {
                            g1hVarRemove.onComplete();
                        }
                    } else {
                        c cVar4 = (c) objPoll;
                        this.f.remove(Integer.valueOf(cVar4.c));
                        this.d.remove(cVar4);
                    }
                }
            }
            tcfVar.clear();
        }

        public void c(oof<?> a) {
            Throwable thTerminate = bz4.terminate(this.m);
            Iterator<g1h<TRight>> it = this.e.values().iterator();
            while (it.hasNext()) {
                it.next().onError(thTerminate);
            }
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
        public void innerClose(boolean isLeft, c index) {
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
        public void innerComplete(d sender) {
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

    public interface b {
        void innerClose(boolean isLeft, c index);

        void innerCloseError(Throwable ex);

        void innerComplete(d sender);

        void innerError(Throwable ex);

        void innerValue(boolean isLeft, Object o);
    }

    public static final class c extends AtomicReference<vof> implements u76<Object>, o84 {
        private static final long serialVersionUID = 1883890389173668373L;
        public final b a;
        public final boolean b;
        public final int c;

        public c(b parent, boolean isLeft, int index) {
            this.a = parent;
            this.b = isLeft;
            this.c = index;
        }

        @Override // defpackage.o84
        public void dispose() {
            bpf.cancel(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() == bpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.innerClose(this.b, this);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.innerCloseError(t);
        }

        @Override // defpackage.oof
        public void onNext(Object t) {
            if (bpf.cancel(this)) {
                this.a.innerClose(this.b, this);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.setOnce(this, s, Long.MAX_VALUE);
        }
    }

    public static final class d extends AtomicReference<vof> implements u76<Object>, o84 {
        private static final long serialVersionUID = 1883890389173668373L;
        public final b a;
        public final boolean b;

        public d(b parent, boolean isLeft) {
            this.a = parent;
            this.b = isLeft;
        }

        @Override // defpackage.o84
        public void dispose() {
            bpf.cancel(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() == bpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.innerComplete(this);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.innerError(t);
        }

        @Override // defpackage.oof
        public void onNext(Object t) {
            this.a.innerValue(this.b, t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.setOnce(this, s, Long.MAX_VALUE);
        }
    }

    public n26(vw5<TLeft> source, p1d<? extends TRight> other, im6<? super TLeft, ? extends p1d<TLeftEnd>> leftEnd, im6<? super TRight, ? extends p1d<TRightEnd>> rightEnd, ez0<? super TLeft, ? super vw5<TRight>, ? extends R> resultSelector) {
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
        d dVar = new d(aVar, true);
        aVar.d.add(dVar);
        d dVar2 = new d(aVar, false);
        aVar.d.add(dVar2);
        this.b.subscribe((u76) dVar);
        this.c.subscribe(dVar2);
    }
}
