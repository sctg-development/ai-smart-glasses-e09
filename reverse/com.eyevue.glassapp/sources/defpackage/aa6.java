package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class aa6<T, B, V> extends m1<T, vw5<T>> {
    public final p1d<B> c;
    public final im6<? super B, ? extends p1d<V>> d;
    public final int e;

    public static final class a<T, B, V> extends AtomicInteger implements u76<T>, vof, Runnable {
        private static final long serialVersionUID = 8646217640096099753L;
        public long M;
        public volatile boolean N;
        public volatile boolean Q;
        public volatile boolean X;
        public vof Z;
        public final oof<? super vw5<T>> a;
        public final p1d<B> b;
        public final im6<? super B, ? extends p1d<V>> c;
        public final int d;
        public final ywe<Object> C = new dla();
        public final wm2 e = new wm2();
        public final List<g1h<T>> m = new ArrayList();
        public final AtomicLong F = new AtomicLong(1);
        public final AtomicBoolean H = new AtomicBoolean();
        public final mb0 Y = new mb0();
        public final c<B> f = new c<>(this);
        public final AtomicLong L = new AtomicLong();

        /* JADX INFO: renamed from: aa6$a$a, reason: collision with other inner class name */
        public static final class C0005a<T, V> extends vw5<T> implements u76<V>, o84 {
            public final a<T, ?, V> b;
            public final g1h<T> c;
            public final AtomicReference<vof> d = new AtomicReference<>();
            public final AtomicBoolean e = new AtomicBoolean();

            public C0005a(a<T, ?, V> parent, g1h<T> window) {
                this.b = parent;
                this.c = window;
            }

            public boolean b() {
                return !this.e.get() && this.e.compareAndSet(false, true);
            }

            @Override // defpackage.o84
            public void dispose() {
                bpf.cancel(this.d);
            }

            @Override // defpackage.o84
            public boolean isDisposed() {
                return this.d.get() == bpf.CANCELLED;
            }

            @Override // defpackage.oof
            public void onComplete() {
                this.b.a(this);
            }

            @Override // defpackage.oof
            public void onError(Throwable t) {
                if (isDisposed()) {
                    dxd.onError(t);
                } else {
                    this.b.b(t);
                }
            }

            @Override // defpackage.oof
            public void onNext(V t) {
                if (bpf.cancel(this.d)) {
                    this.b.a(this);
                }
            }

            @Override // defpackage.u76, defpackage.oof
            public void onSubscribe(vof s) {
                if (bpf.setOnce(this.d, s)) {
                    s.request(Long.MAX_VALUE);
                }
            }

            @Override // defpackage.vw5
            public void subscribeActual(oof<? super T> s) {
                this.c.subscribe(s);
                this.e.set(true);
            }
        }

        public static final class b<B> {
            public final B a;

            public b(B item) {
                this.a = item;
            }
        }

        public static final class c<B> extends AtomicReference<vof> implements u76<B> {
            private static final long serialVersionUID = -3326496781427702834L;
            public final a<?, B, ?> a;

            public c(a<?, B, ?> parent) {
                this.a = parent;
            }

            public void a() {
                bpf.cancel(this);
            }

            @Override // defpackage.oof
            public void onComplete() {
                this.a.e();
            }

            @Override // defpackage.oof
            public void onError(Throwable t) {
                this.a.f(t);
            }

            @Override // defpackage.oof
            public void onNext(B t) {
                this.a.d(t);
            }

            @Override // defpackage.u76, defpackage.oof
            public void onSubscribe(vof s) {
                if (bpf.setOnce(this, s)) {
                    s.request(Long.MAX_VALUE);
                }
            }
        }

        public a(oof<? super vw5<T>> actual, p1d<B> open, im6<? super B, ? extends p1d<V>> closingIndicator, int bufferSize) {
            this.a = actual;
            this.b = open;
            this.c = closingIndicator;
            this.d = bufferSize;
        }

        public void a(C0005a<T, V> what) {
            this.C.offer(what);
            c();
        }

        public void b(Throwable t) {
            this.Z.cancel();
            this.f.a();
            this.e.dispose();
            if (this.Y.tryAddThrowableOrReport(t)) {
                this.Q = true;
                c();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super vw5<T>> oofVar = this.a;
            ywe<Object> yweVar = this.C;
            List<g1h<T>> list = this.m;
            int iAddAndGet = 1;
            while (true) {
                if (this.N) {
                    yweVar.clear();
                    list.clear();
                } else {
                    boolean z = this.Q;
                    Object objPoll = yweVar.poll();
                    boolean z2 = objPoll == null;
                    if (z && (z2 || this.Y.get() != null)) {
                        g(oofVar);
                        this.N = true;
                    } else if (z2) {
                        if (this.X && list.size() == 0) {
                            this.Z.cancel();
                            this.f.a();
                            this.e.dispose();
                            g(oofVar);
                            this.N = true;
                        }
                    } else if (objPoll instanceof b) {
                        if (!this.H.get()) {
                            long j = this.M;
                            if (this.L.get() != j) {
                                this.M = j + 1;
                                try {
                                    p1d<V> p1dVarApply = this.c.apply(((b) objPoll).a);
                                    Objects.requireNonNull(p1dVarApply, "The closingIndicator returned a null Publisher");
                                    p1d<V> p1dVar = p1dVarApply;
                                    this.F.getAndIncrement();
                                    g1h<T> g1hVarCreate = g1h.create(this.d, this);
                                    C0005a c0005a = new C0005a(this, g1hVarCreate);
                                    oofVar.onNext(c0005a);
                                    if (c0005a.b()) {
                                        g1hVarCreate.onComplete();
                                    } else {
                                        list.add(g1hVarCreate);
                                        this.e.add(c0005a);
                                        p1dVar.subscribe(c0005a);
                                    }
                                } catch (Throwable th) {
                                    fz4.throwIfFatal(th);
                                    this.Z.cancel();
                                    this.f.a();
                                    this.e.dispose();
                                    fz4.throwIfFatal(th);
                                    this.Y.tryAddThrowableOrReport(th);
                                    this.Q = true;
                                }
                            } else {
                                this.Z.cancel();
                                this.f.a();
                                this.e.dispose();
                                this.Y.tryAddThrowableOrReport(new qfa(ea6.b(j)));
                                this.Q = true;
                            }
                        }
                    } else if (objPoll instanceof C0005a) {
                        g1h<T> g1hVar = ((C0005a) objPoll).c;
                        list.remove(g1hVar);
                        this.e.delete((o84) objPoll);
                        g1hVar.onComplete();
                    } else {
                        Iterator<g1h<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onNext(objPoll);
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.H.compareAndSet(false, true)) {
                if (this.F.decrementAndGet() != 0) {
                    this.f.a();
                    return;
                }
                this.Z.cancel();
                this.f.a();
                this.e.dispose();
                this.Y.tryTerminateAndReport();
                this.N = true;
                c();
            }
        }

        public void d(B startValue) {
            this.C.offer(new b(startValue));
            c();
        }

        public void e() {
            this.X = true;
            c();
        }

        public void f(Throwable t) {
            this.Z.cancel();
            this.e.dispose();
            if (this.Y.tryAddThrowableOrReport(t)) {
                this.Q = true;
                c();
            }
        }

        public void g(oof<?> downstream) {
            Throwable thTerminate = this.Y.terminate();
            if (thTerminate == null) {
                Iterator<g1h<T>> it = this.m.iterator();
                while (it.hasNext()) {
                    it.next().onComplete();
                }
                downstream.onComplete();
                return;
            }
            if (thTerminate != bz4.a) {
                Iterator<g1h<T>> it2 = this.m.iterator();
                while (it2.hasNext()) {
                    it2.next().onError(thTerminate);
                }
                downstream.onError(thTerminate);
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.f.a();
            this.e.dispose();
            this.Q = true;
            c();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.f.a();
            this.e.dispose();
            if (this.Y.tryAddThrowableOrReport(t)) {
                this.Q = true;
                c();
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.C.offer(t);
            c();
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.Z, s)) {
                this.Z = s;
                this.a.onSubscribe(this);
                this.b.subscribe(this.f);
                s.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.L, n);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.F.decrementAndGet() == 0) {
                this.Z.cancel();
                this.f.a();
                this.e.dispose();
                this.Y.tryTerminateAndReport();
                this.N = true;
                c();
            }
        }
    }

    public aa6(vw5<T> source, p1d<B> open, im6<? super B, ? extends p1d<V>> closingIndicator, int bufferSize) {
        super(source);
        this.c = open;
        this.d = closingIndicator;
        this.e = bufferSize;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super vw5<T>> s) {
        this.b.subscribe((u76) new a(s, this.c, this.d, this.e));
    }
}
