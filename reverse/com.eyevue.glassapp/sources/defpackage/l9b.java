package defpackage;

import io.reactivex.Observable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class l9b<TLeft, TRight, TLeftEnd, TRightEnd, R> extends x3<TLeft, R> {
    public final eeb<? extends TRight> b;
    public final fm6<? super TLeft, ? extends eeb<TLeftEnd>> c;
    public final fm6<? super TRight, ? extends eeb<TRightEnd>> d;
    public final fz0<? super TLeft, ? super Observable<TRight>, ? extends R> e;

    public static final class a<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements p84, b {
        public static final Integer Q = 1;
        public static final Integer X = 2;
        public static final Integer Y = 3;
        public static final Integer Z = 4;
        private static final long serialVersionUID = -6071216598687999801L;
        public final fm6<? super TRight, ? extends eeb<TRightEnd>> C;
        public final fz0<? super TLeft, ? super Observable<TRight>, ? extends R> F;
        public int L;
        public int M;
        public volatile boolean N;
        public final vgb<? super R> a;
        public final fm6<? super TLeft, ? extends eeb<TLeftEnd>> m;
        public final xm2 c = new xm2();
        public final ucf<Object> b = new ucf<>(Observable.bufferSize());
        public final Map<Integer, i1h<TRight>> d = new LinkedHashMap();
        public final Map<Integer, TRight> e = new LinkedHashMap();
        public final AtomicReference<Throwable> f = new AtomicReference<>();
        public final AtomicInteger H = new AtomicInteger(2);

        public a(vgb<? super R> vgbVar, fm6<? super TLeft, ? extends eeb<TLeftEnd>> fm6Var, fm6<? super TRight, ? extends eeb<TRightEnd>> fm6Var2, fz0<? super TLeft, ? super Observable<TRight>, ? extends R> fz0Var) {
            this.a = vgbVar;
            this.m = fm6Var;
            this.C = fm6Var2;
            this.F = fz0Var;
        }

        public void a() {
            this.c.dispose();
        }

        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            ucf<?> ucfVar = this.b;
            vgb<? super R> vgbVar = this.a;
            int iAddAndGet = 1;
            while (!this.N) {
                if (this.f.get() != null) {
                    ucfVar.clear();
                    a();
                    c(vgbVar);
                    return;
                }
                boolean z = this.H.get() == 0;
                Integer num = (Integer) ucfVar.poll();
                boolean z2 = num == null;
                if (z && z2) {
                    Iterator<i1h<TRight>> it = this.d.values().iterator();
                    while (it.hasNext()) {
                        it.next().onComplete();
                    }
                    this.d.clear();
                    this.e.clear();
                    this.c.dispose();
                    vgbVar.onComplete();
                    return;
                }
                if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = ucfVar.poll();
                    if (num == Q) {
                        i1h i1hVarCreate = i1h.create();
                        int i = this.L;
                        this.L = i + 1;
                        this.d.put(Integer.valueOf(i), (i1h<TRight>) i1hVarCreate);
                        try {
                            eeb eebVar = (eeb) d3b.requireNonNull(this.m.apply(objPoll), "The leftEnd returned a null ObservableSource");
                            c cVar = new c(this, true, i);
                            this.c.add(cVar);
                            eebVar.subscribe(cVar);
                            if (this.f.get() != null) {
                                ucfVar.clear();
                                a();
                                c(vgbVar);
                                return;
                            } else {
                                try {
                                    vgbVar.onNext((Object) d3b.requireNonNull(this.F.apply(objPoll, i1hVarCreate), "The resultSelector returned a null value"));
                                    Iterator<TRight> it2 = this.e.values().iterator();
                                    while (it2.hasNext()) {
                                        i1hVarCreate.onNext(it2.next());
                                    }
                                } catch (Throwable th) {
                                    d(th, vgbVar, ucfVar);
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            d(th2, vgbVar, ucfVar);
                            return;
                        }
                    } else if (num == X) {
                        int i2 = this.M;
                        this.M = i2 + 1;
                        this.e.put(Integer.valueOf(i2), (TRight) objPoll);
                        try {
                            eeb eebVar2 = (eeb) d3b.requireNonNull(this.C.apply(objPoll), "The rightEnd returned a null ObservableSource");
                            c cVar2 = new c(this, false, i2);
                            this.c.add(cVar2);
                            eebVar2.subscribe(cVar2);
                            if (this.f.get() != null) {
                                ucfVar.clear();
                                a();
                                c(vgbVar);
                                return;
                            } else {
                                Iterator<i1h<TRight>> it3 = this.d.values().iterator();
                                while (it3.hasNext()) {
                                    it3.next().onNext(objPoll);
                                }
                            }
                        } catch (Throwable th3) {
                            d(th3, vgbVar, ucfVar);
                            return;
                        }
                    } else if (num == Y) {
                        c cVar3 = (c) objPoll;
                        i1h<TRight> i1hVarRemove = this.d.remove(Integer.valueOf(cVar3.c));
                        this.c.remove(cVar3);
                        if (i1hVarRemove != null) {
                            i1hVarRemove.onComplete();
                        }
                    } else if (num == Z) {
                        c cVar4 = (c) objPoll;
                        this.e.remove(Integer.valueOf(cVar4.c));
                        this.c.remove(cVar4);
                    }
                }
            }
            ucfVar.clear();
        }

        public void c(vgb<?> vgbVar) {
            Throwable thTerminate = az4.terminate(this.f);
            Iterator<i1h<TRight>> it = this.d.values().iterator();
            while (it.hasNext()) {
                it.next().onError(thTerminate);
            }
            this.d.clear();
            this.e.clear();
            vgbVar.onError(thTerminate);
        }

        public void d(Throwable th, vgb<?> vgbVar, ucf<?> ucfVar) {
            ez4.throwIfFatal(th);
            az4.addThrowable(this.f, th);
            ucfVar.clear();
            a();
            c(vgbVar);
        }

        @Override // defpackage.p84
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

        @Override // l9b.b
        public void innerClose(boolean z, c cVar) {
            synchronized (this) {
                try {
                    this.b.offer(z ? Y : Z, cVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            b();
        }

        @Override // l9b.b
        public void innerCloseError(Throwable th) {
            if (az4.addThrowable(this.f, th)) {
                b();
            } else {
                exd.onError(th);
            }
        }

        @Override // l9b.b
        public void innerComplete(d dVar) {
            this.c.delete(dVar);
            this.H.decrementAndGet();
            b();
        }

        @Override // l9b.b
        public void innerError(Throwable th) {
            if (!az4.addThrowable(this.f, th)) {
                exd.onError(th);
            } else {
                this.H.decrementAndGet();
                b();
            }
        }

        @Override // l9b.b
        public void innerValue(boolean z, Object obj) {
            synchronized (this) {
                try {
                    this.b.offer(z ? Q : X, obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
            b();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.N;
        }
    }

    public interface b {
        void innerClose(boolean z, c cVar);

        void innerCloseError(Throwable th);

        void innerComplete(d dVar);

        void innerError(Throwable th);

        void innerValue(boolean z, Object obj);
    }

    public static final class c extends AtomicReference<p84> implements vgb<Object>, p84 {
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
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.innerClose(this.b, this);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.innerCloseError(th);
        }

        @Override // defpackage.vgb
        public void onNext(Object obj) {
            if (d94.dispose(this)) {
                this.a.innerClose(this.b, this);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }
    }

    public static final class d extends AtomicReference<p84> implements vgb<Object>, p84 {
        private static final long serialVersionUID = 1883890389173668373L;
        public final b a;
        public final boolean b;

        public d(b bVar, boolean z) {
            this.a = bVar;
            this.b = z;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.innerComplete(this);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.innerError(th);
        }

        @Override // defpackage.vgb
        public void onNext(Object obj) {
            this.a.innerValue(this.b, obj);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }
    }

    public l9b(eeb<TLeft> eebVar, eeb<? extends TRight> eebVar2, fm6<? super TLeft, ? extends eeb<TLeftEnd>> fm6Var, fm6<? super TRight, ? extends eeb<TRightEnd>> fm6Var2, fz0<? super TLeft, ? super Observable<TRight>, ? extends R> fz0Var) {
        super(eebVar);
        this.b = eebVar2;
        this.c = fm6Var;
        this.d = fm6Var2;
        this.e = fz0Var;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super R> vgbVar) {
        a aVar = new a(vgbVar, this.c, this.d, this.e);
        vgbVar.onSubscribe(aVar);
        d dVar = new d(aVar, true);
        aVar.c.add(dVar);
        d dVar2 = new d(aVar, false);
        aVar.c.add(dVar2);
        this.a.subscribe(dVar);
        this.b.subscribe(dVar2);
    }
}
