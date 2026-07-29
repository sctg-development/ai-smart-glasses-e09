package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class w4b<T, U extends Collection<? super T>, Open, Close> extends w3<T, U> {
    public final sqf<U> b;
    public final deb<? extends Open> c;
    public final im6<? super Open, ? extends deb<? extends Close>> d;

    public static final class a<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements wgb<T>, o84 {
        private static final long serialVersionUID = -8466418554264089604L;
        public volatile boolean C;
        public volatile boolean H;
        public long L;
        public final wgb<? super C> a;
        public final sqf<C> b;
        public final deb<? extends Open> c;
        public final im6<? super Open, ? extends deb<? extends Close>> d;
        public final tcf<C> F = new tcf<>(c4b.bufferSize());
        public final wm2 e = new wm2();
        public final AtomicReference<o84> f = new AtomicReference<>();
        public Map<Long, C> M = new LinkedHashMap();
        public final mb0 m = new mb0();

        /* JADX INFO: renamed from: w4b$a$a, reason: collision with other inner class name */
        public static final class C0756a<Open> extends AtomicReference<o84> implements wgb<Open>, o84 {
            private static final long serialVersionUID = -8498650778633225126L;
            public final a<?, ?, Open, ?> a;

            public C0756a(a<?, ?, Open, ?> parent) {
                this.a = parent;
            }

            @Override // defpackage.o84
            public void dispose() {
                c94.dispose(this);
            }

            @Override // defpackage.o84
            public boolean isDisposed() {
                return get() == c94.DISPOSED;
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onComplete() {
                lazySet(c94.DISPOSED);
                this.a.e(this);
            }

            @Override // defpackage.wgb
            public void onError(Throwable t) {
                lazySet(c94.DISPOSED);
                this.a.a(this, t);
            }

            @Override // defpackage.wgb
            public void onNext(Open t) {
                this.a.d(t);
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.setOnce(this, d);
            }
        }

        public a(wgb<? super C> actual, deb<? extends Open> bufferOpen, im6<? super Open, ? extends deb<? extends Close>> bufferClose, sqf<C> bufferSupplier) {
            this.a = actual;
            this.b = bufferSupplier;
            this.c = bufferOpen;
            this.d = bufferClose;
        }

        public void a(o84 observer, Throwable ex) {
            c94.dispose(this.f);
            this.e.delete(observer);
            onError(ex);
        }

        public void b(b<T, C> closer, long idx) {
            boolean z;
            this.e.delete(closer);
            if (this.e.size() == 0) {
                c94.dispose(this.f);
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
                    this.F.offer(map.remove(Long.valueOf(idx)));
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
            wgb<? super C> wgbVar = this.a;
            tcf<C> tcfVar = this.F;
            int iAddAndGet = 1;
            while (!this.H) {
                boolean z = this.C;
                if (z && this.m.get() != null) {
                    tcfVar.clear();
                    this.m.tryTerminateConsumer(wgbVar);
                    return;
                }
                C cPoll = tcfVar.poll();
                boolean z2 = cPoll == null;
                if (z && z2) {
                    wgbVar.onComplete();
                    return;
                } else if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    wgbVar.onNext(cPoll);
                }
            }
            tcfVar.clear();
        }

        public void d(Open open) {
            try {
                C c = this.b.get();
                Objects.requireNonNull(c, "The bufferSupplier returned a null Collection");
                C c2 = c;
                deb<? extends Close> debVarApply = this.d.apply(open);
                Objects.requireNonNull(debVarApply, "The bufferClose returned a null ObservableSource");
                deb<? extends Close> debVar = debVarApply;
                long j = this.L;
                this.L = 1 + j;
                synchronized (this) {
                    try {
                        Map<Long, C> map = this.M;
                        if (map == null) {
                            return;
                        }
                        map.put(Long.valueOf(j), c2);
                        b bVar = new b(this, j);
                        this.e.add(bVar);
                        debVar.subscribe(bVar);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                c94.dispose(this.f);
                onError(th2);
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            if (c94.dispose(this.f)) {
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

        public void e(C0756a<Open> os) {
            this.e.delete(os);
            if (this.e.size() == 0) {
                c94.dispose(this.f);
                this.C = true;
                c();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(this.f.get());
        }

        @Override // defpackage.wgb, defpackage.yv9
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

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.m.tryAddThrowableOrReport(t)) {
                this.e.dispose();
                synchronized (this) {
                    this.M = null;
                }
                this.C = true;
                c();
            }
        }

        @Override // defpackage.wgb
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

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this.f, d)) {
                C0756a c0756a = new C0756a(this);
                this.e.add(c0756a);
                this.c.subscribe(c0756a);
            }
        }
    }

    public static final class b<T, C extends Collection<? super T>> extends AtomicReference<o84> implements wgb<Object>, o84 {
        private static final long serialVersionUID = -8498650778633225126L;
        public final a<T, C, ?, ?> a;
        public final long b;

        public b(a<T, C, ?, ?> parent, long index) {
            this.a = parent;
            this.b = index;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() == c94.DISPOSED;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            o84 o84Var = get();
            c94 c94Var = c94.DISPOSED;
            if (o84Var != c94Var) {
                lazySet(c94Var);
                this.a.b(this, this.b);
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            o84 o84Var = get();
            c94 c94Var = c94.DISPOSED;
            if (o84Var == c94Var) {
                dxd.onError(t);
            } else {
                lazySet(c94Var);
                this.a.a(this, t);
            }
        }

        @Override // defpackage.wgb
        public void onNext(Object t) {
            o84 o84Var = get();
            c94 c94Var = c94.DISPOSED;
            if (o84Var != c94Var) {
                lazySet(c94Var);
                o84Var.dispose();
                this.a.b(this, this.b);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }
    }

    public w4b(deb<T> source, deb<? extends Open> bufferOpen, im6<? super Open, ? extends deb<? extends Close>> bufferClose, sqf<U> bufferSupplier) {
        super(source);
        this.c = bufferOpen;
        this.d = bufferClose;
        this.b = bufferSupplier;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super U> t) {
        a aVar = new a(t, this.c, this.d, this.b);
        t.onSubscribe(aVar);
        this.a.subscribe(aVar);
    }
}
