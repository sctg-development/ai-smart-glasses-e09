package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class m26<TLeft, TRight, TLeftEnd, TRightEnd, R> extends n1<TLeft, R> {
    public final p1d<? extends TRight> c;
    public final fm6<? super TLeft, ? extends p1d<TLeftEnd>> d;
    public final fm6<? super TRight, ? extends p1d<TRightEnd>> e;
    public final fz0<? super TLeft, ? super ww5<TRight>, ? extends R> f;

    public static final class a<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements vof, b {
        public static final Integer X = 1;
        public static final Integer Y = 2;
        public static final Integer Z = 3;
        public static final Integer g1 = 4;
        private static final long serialVersionUID = -6071216598687999801L;
        public final fm6<? super TLeft, ? extends p1d<TLeftEnd>> C;
        public final fm6<? super TRight, ? extends p1d<TRightEnd>> F;
        public final fz0<? super TLeft, ? super ww5<TRight>, ? extends R> H;
        public int M;
        public int N;
        public volatile boolean Q;
        public final oof<? super R> a;
        public final AtomicLong b = new AtomicLong();
        public final xm2 d = new xm2();
        public final ucf<Object> c = new ucf<>(ww5.bufferSize());
        public final Map<Integer, f1h<TRight>> e = new LinkedHashMap();
        public final Map<Integer, TRight> f = new LinkedHashMap();
        public final AtomicReference<Throwable> m = new AtomicReference<>();
        public final AtomicInteger L = new AtomicInteger(2);

        public a(oof<? super R> oofVar, fm6<? super TLeft, ? extends p1d<TLeftEnd>> fm6Var, fm6<? super TRight, ? extends p1d<TRightEnd>> fm6Var2, fz0<? super TLeft, ? super ww5<TRight>, ? extends R> fz0Var) {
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
            int iAddAndGet = 1;
            while (!this.Q) {
                if (this.m.get() != null) {
                    ucfVar.clear();
                    a();
                    c(oofVar);
                    return;
                }
                boolean z = this.L.get() == 0;
                Integer num = (Integer) ucfVar.poll();
                boolean z2 = num == null;
                if (z && z2) {
                    Iterator<f1h<TRight>> it = this.e.values().iterator();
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
                    Object objPoll = ucfVar.poll();
                    if (num == X) {
                        f1h f1hVarCreate = f1h.create();
                        int i = this.M;
                        this.M = i + 1;
                        this.e.put(Integer.valueOf(i), (f1h<TRight>) f1hVarCreate);
                        try {
                            p1d p1dVar = (p1d) d3b.requireNonNull(this.C.apply(objPoll), "The leftEnd returned a null Publisher");
                            c cVar = new c(this, true, i);
                            this.d.add(cVar);
                            p1dVar.subscribe(cVar);
                            if (this.m.get() != null) {
                                ucfVar.clear();
                                a();
                                c(oofVar);
                                return;
                            }
                            try {
                                a06 a06Var = (Object) d3b.requireNonNull(this.H.apply(objPoll, f1hVarCreate), "The resultSelector returned a null value");
                                if (this.b.get() == 0) {
                                    d(new rfa("Could not emit value due to lack of requests"), oofVar, ucfVar);
                                    return;
                                }
                                oofVar.onNext(a06Var);
                                xm0.produced(this.b, 1L);
                                Iterator<TRight> it2 = this.f.values().iterator();
                                while (it2.hasNext()) {
                                    f1hVarCreate.onNext(it2.next());
                                }
                            } catch (Throwable th) {
                                d(th, oofVar, ucfVar);
                                return;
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
                            c cVar2 = new c(this, false, i2);
                            this.d.add(cVar2);
                            p1dVar2.subscribe(cVar2);
                            if (this.m.get() != null) {
                                ucfVar.clear();
                                a();
                                c(oofVar);
                                return;
                            } else {
                                Iterator<f1h<TRight>> it3 = this.e.values().iterator();
                                while (it3.hasNext()) {
                                    it3.next().onNext(objPoll);
                                }
                            }
                        } catch (Throwable th3) {
                            d(th3, oofVar, ucfVar);
                            return;
                        }
                    } else if (num == Z) {
                        c cVar3 = (c) objPoll;
                        f1h<TRight> f1hVarRemove = this.e.remove(Integer.valueOf(cVar3.c));
                        this.d.remove(cVar3);
                        if (f1hVarRemove != null) {
                            f1hVarRemove.onComplete();
                        }
                    } else if (num == g1) {
                        c cVar4 = (c) objPoll;
                        this.f.remove(Integer.valueOf(cVar4.c));
                        this.d.remove(cVar4);
                    }
                }
            }
            ucfVar.clear();
        }

        public void c(oof<?> oofVar) {
            Throwable thTerminate = az4.terminate(this.m);
            Iterator<f1h<TRight>> it = this.e.values().iterator();
            while (it.hasNext()) {
                it.next().onError(thTerminate);
            }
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
        public void innerClose(boolean z, c cVar) {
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
        public void innerComplete(d dVar) {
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

    public interface b {
        void innerClose(boolean z, c cVar);

        void innerCloseError(Throwable th);

        void innerComplete(d dVar);

        void innerError(Throwable th);

        void innerValue(boolean z, Object obj);
    }

    public static final class c extends AtomicReference<vof> implements v76<Object>, p84 {
        private static final long serialVersionUID = 1883890389173668373L;
        public final b a;
        public final boolean b;
        public final int c;

        public c(b bVar, boolean z, int i) {
            this.a = bVar;
            this.b = z;
            this.c = i;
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
            this.a.innerClose(this.b, this);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.innerCloseError(th);
        }

        @Override // defpackage.oof
        public void onNext(Object obj) {
            if (cpf.cancel(this)) {
                this.a.innerClose(this.b, this);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.setOnce(this, vofVar, Long.MAX_VALUE);
        }
    }

    public static final class d extends AtomicReference<vof> implements v76<Object>, p84 {
        private static final long serialVersionUID = 1883890389173668373L;
        public final b a;
        public final boolean b;

        public d(b bVar, boolean z) {
            this.a = bVar;
            this.b = z;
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
            this.a.innerComplete(this);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.innerError(th);
        }

        @Override // defpackage.oof
        public void onNext(Object obj) {
            this.a.innerValue(this.b, obj);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.setOnce(this, vofVar, Long.MAX_VALUE);
        }
    }

    public m26(ww5<TLeft> ww5Var, p1d<? extends TRight> p1dVar, fm6<? super TLeft, ? extends p1d<TLeftEnd>> fm6Var, fm6<? super TRight, ? extends p1d<TRightEnd>> fm6Var2, fz0<? super TLeft, ? super ww5<TRight>, ? extends R> fz0Var) {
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
        d dVar = new d(aVar, true);
        aVar.d.add(dVar);
        d dVar2 = new d(aVar, false);
        aVar.d.add(dVar2);
        this.b.subscribe((v76) dVar);
        this.c.subscribe(dVar2);
    }
}
