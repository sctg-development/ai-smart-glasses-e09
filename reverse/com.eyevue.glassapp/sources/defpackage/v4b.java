package defpackage;

import io.reactivex.Observable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class v4b<T, U extends Collection<? super T>, Open, Close> extends x3<T, U> {
    public final Callable<U> b;
    public final eeb<? extends Open> c;
    public final fm6<? super Open, ? extends eeb<? extends Close>> d;

    public static final class a<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements vgb<T>, p84 {
        private static final long serialVersionUID = -8466418554264089604L;
        public volatile boolean C;
        public volatile boolean H;
        public long L;
        public final vgb<? super C> a;
        public final Callable<C> b;
        public final eeb<? extends Open> c;
        public final fm6<? super Open, ? extends eeb<? extends Close>> d;
        public final ucf<C> F = new ucf<>(Observable.bufferSize());
        public final xm2 e = new xm2();
        public final AtomicReference<p84> f = new AtomicReference<>();
        public Map<Long, C> M = new LinkedHashMap();
        public final nb0 m = new nb0();

        /* JADX INFO: renamed from: v4b$a$a, reason: collision with other inner class name */
        public static final class C0731a<Open> extends AtomicReference<p84> implements vgb<Open>, p84 {
            private static final long serialVersionUID = -8498650778633225126L;
            public final a<?, ?, Open, ?> a;

            public C0731a(a<?, ?, Open, ?> aVar) {
                this.a = aVar;
            }

            @Override // defpackage.p84
            public void dispose() {
                d94.dispose(this);
            }

            @Override // defpackage.p84
            public boolean isDisposed() {
                return get() == d94.DISPOSED;
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
            public void onComplete() {
                lazySet(d94.DISPOSED);
                this.a.e(this);
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                lazySet(d94.DISPOSED);
                this.a.a(this, th);
            }

            @Override // defpackage.vgb
            public void onNext(Open open) {
                this.a.d(open);
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this, p84Var);
            }
        }

        public a(vgb<? super C> vgbVar, eeb<? extends Open> eebVar, fm6<? super Open, ? extends eeb<? extends Close>> fm6Var, Callable<C> callable) {
            this.a = vgbVar;
            this.b = callable;
            this.c = eebVar;
            this.d = fm6Var;
        }

        public void a(p84 p84Var, Throwable th) {
            d94.dispose(this.f);
            this.e.delete(p84Var);
            onError(th);
        }

        public void b(b<T, C> bVar, long j) {
            boolean z;
            this.e.delete(bVar);
            if (this.e.size() == 0) {
                d94.dispose(this.f);
                z = true;
            } else {
                z = false;
            }
            synchronized (this) {
                try {
                    Map<Long, C> map = this.M;
                    if (map == null) {
                        return;
                    }
                    this.F.offer(map.remove(Long.valueOf(j)));
                    if (z) {
                        this.C = true;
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
            vgb<? super C> vgbVar = this.a;
            ucf<C> ucfVar = this.F;
            int iAddAndGet = 1;
            while (!this.H) {
                boolean z = this.C;
                if (z && this.m.get() != null) {
                    ucfVar.clear();
                    vgbVar.onError(this.m.terminate());
                    return;
                }
                C cPoll = ucfVar.poll();
                boolean z2 = cPoll == null;
                if (z && z2) {
                    vgbVar.onComplete();
                    return;
                } else if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    vgbVar.onNext(cPoll);
                }
            }
            ucfVar.clear();
        }

        public void d(Open open) {
            try {
                Collection collection = (Collection) d3b.requireNonNull(this.b.call(), "The bufferSupplier returned a null Collection");
                eeb eebVar = (eeb) d3b.requireNonNull(this.d.apply(open), "The bufferClose returned a null ObservableSource");
                long j = this.L;
                this.L = 1 + j;
                synchronized (this) {
                    try {
                        Map<Long, C> map = this.M;
                        if (map == null) {
                            return;
                        }
                        map.put(Long.valueOf(j), (C) collection);
                        b bVar = new b(this, j);
                        this.e.add(bVar);
                        eebVar.subscribe(bVar);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                d94.dispose(this.f);
                onError(th2);
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            if (d94.dispose(this.f)) {
                this.H = true;
                this.e.dispose();
                synchronized (this) {
                    this.M = null;
                }
                if (getAndIncrement() != 0) {
                    this.F.clear();
                }
            }
        }

        public void e(C0731a<Open> c0731a) {
            this.e.delete(c0731a);
            if (this.e.size() == 0) {
                d94.dispose(this.f);
                this.C = true;
                c();
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(this.f.get());
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.e.dispose();
            synchronized (this) {
                try {
                    Map<Long, C> map = this.M;
                    if (map == null) {
                        return;
                    }
                    Iterator<C> it = map.values().iterator();
                    while (it.hasNext()) {
                        this.F.offer(it.next());
                    }
                    this.M = null;
                    this.C = true;
                    c();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!this.m.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            this.e.dispose();
            synchronized (this) {
                this.M = null;
            }
            this.C = true;
            c();
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            synchronized (this) {
                try {
                    Map<Long, C> map = this.M;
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

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this.f, p84Var)) {
                C0731a c0731a = new C0731a(this);
                this.e.add(c0731a);
                this.c.subscribe(c0731a);
            }
        }
    }

    public static final class b<T, C extends Collection<? super T>> extends AtomicReference<p84> implements vgb<Object>, p84 {
        private static final long serialVersionUID = -8498650778633225126L;
        public final a<T, C, ?, ?> a;
        public final long b;

        public b(a<T, C, ?, ?> aVar, long j) {
            this.a = aVar;
            this.b = j;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get() == d94.DISPOSED;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            p84 p84Var = get();
            d94 d94Var = d94.DISPOSED;
            if (p84Var != d94Var) {
                lazySet(d94Var);
                this.a.b(this, this.b);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            p84 p84Var = get();
            d94 d94Var = d94.DISPOSED;
            if (p84Var == d94Var) {
                exd.onError(th);
            } else {
                lazySet(d94Var);
                this.a.a(this, th);
            }
        }

        @Override // defpackage.vgb
        public void onNext(Object obj) {
            p84 p84Var = get();
            d94 d94Var = d94.DISPOSED;
            if (p84Var != d94Var) {
                lazySet(d94Var);
                p84Var.dispose();
                this.a.b(this, this.b);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }
    }

    public v4b(eeb<T> eebVar, eeb<? extends Open> eebVar2, fm6<? super Open, ? extends eeb<? extends Close>> fm6Var, Callable<U> callable) {
        super(eebVar);
        this.c = eebVar2;
        this.d = fm6Var;
        this.b = callable;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super U> vgbVar) {
        a aVar = new a(vgbVar, this.c, this.d, this.b);
        vgbVar.onSubscribe(aVar);
        this.a.subscribe(aVar);
    }
}
