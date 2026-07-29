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
public final class igb<T, B, V> extends w3<T, c4b<T>> {
    public final deb<B> b;
    public final im6<? super B, ? extends deb<V>> c;
    public final int d;

    public static final class a<T, B, V> extends AtomicInteger implements wgb<T>, o84, Runnable {
        private static final long serialVersionUID = 8646217640096099753L;
        public long M;
        public volatile boolean N;
        public volatile boolean Q;
        public volatile boolean X;
        public o84 Z;
        public final wgb<? super c4b<T>> a;
        public final deb<B> b;
        public final im6<? super B, ? extends deb<V>> c;
        public final int d;
        public final ywe<Object> C = new dla();
        public final wm2 e = new wm2();
        public final List<h1h<T>> m = new ArrayList();
        public final AtomicLong F = new AtomicLong(1);
        public final AtomicBoolean H = new AtomicBoolean();
        public final mb0 Y = new mb0();
        public final c<B> f = new c<>(this);
        public final AtomicLong L = new AtomicLong();

        /* JADX INFO: renamed from: igb$a$a, reason: collision with other inner class name */
        public static final class C0420a<T, V> extends c4b<T> implements wgb<V>, o84 {
            public final a<T, ?, V> a;
            public final h1h<T> b;
            public final AtomicReference<o84> c = new AtomicReference<>();
            public final AtomicBoolean d = new AtomicBoolean();

            public C0420a(a<T, ?, V> parent, h1h<T> window) {
                this.a = parent;
                this.b = window;
            }

            public boolean a() {
                return !this.d.get() && this.d.compareAndSet(false, true);
            }

            @Override // defpackage.o84
            public void dispose() {
                c94.dispose(this.c);
            }

            @Override // defpackage.o84
            public boolean isDisposed() {
                return this.c.get() == c94.DISPOSED;
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onComplete() {
                this.a.a(this);
            }

            @Override // defpackage.wgb
            public void onError(Throwable t) {
                if (isDisposed()) {
                    dxd.onError(t);
                } else {
                    this.a.b(t);
                }
            }

            @Override // defpackage.wgb
            public void onNext(V t) {
                if (c94.dispose(this.c)) {
                    this.a.a(this);
                }
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.setOnce(this.c, d);
            }

            @Override // defpackage.c4b
            public void subscribeActual(wgb<? super T> o) {
                this.b.subscribe(o);
                this.d.set(true);
            }
        }

        public static final class b<B> {
            public final B a;

            public b(B item) {
                this.a = item;
            }
        }

        public static final class c<B> extends AtomicReference<o84> implements wgb<B> {
            private static final long serialVersionUID = -3326496781427702834L;
            public final a<?, B, ?> a;

            public c(a<?, B, ?> parent) {
                this.a = parent;
            }

            public void a() {
                c94.dispose(this);
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onComplete() {
                this.a.e();
            }

            @Override // defpackage.wgb
            public void onError(Throwable t) {
                this.a.f(t);
            }

            @Override // defpackage.wgb
            public void onNext(B t) {
                this.a.d(t);
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.setOnce(this, d);
            }
        }

        public a(wgb<? super c4b<T>> downstream, deb<B> open, im6<? super B, ? extends deb<V>> closingIndicator, int bufferSize) {
            this.a = downstream;
            this.b = open;
            this.c = closingIndicator;
            this.d = bufferSize;
        }

        public void a(C0420a<T, V> what) {
            this.C.offer(what);
            c();
        }

        public void b(Throwable t) {
            this.Z.dispose();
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
            wgb<? super c4b<T>> wgbVar = this.a;
            ywe<Object> yweVar = this.C;
            List<h1h<T>> list = this.m;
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
                        g(wgbVar);
                        this.N = true;
                    } else if (z2) {
                        if (this.X && list.size() == 0) {
                            this.Z.dispose();
                            this.f.a();
                            this.e.dispose();
                            g(wgbVar);
                            this.N = true;
                        }
                    } else if (objPoll instanceof b) {
                        if (!this.H.get()) {
                            try {
                                deb<V> debVarApply = this.c.apply(((b) objPoll).a);
                                Objects.requireNonNull(debVarApply, "The closingIndicator returned a null ObservableSource");
                                deb<V> debVar = debVarApply;
                                this.F.getAndIncrement();
                                h1h<T> h1hVarCreate = h1h.create(this.d, this);
                                C0420a c0420a = new C0420a(this, h1hVarCreate);
                                wgbVar.onNext(c0420a);
                                if (c0420a.a()) {
                                    h1hVarCreate.onComplete();
                                } else {
                                    list.add(h1hVarCreate);
                                    this.e.add(c0420a);
                                    debVar.subscribe(c0420a);
                                }
                            } catch (Throwable th) {
                                fz4.throwIfFatal(th);
                                this.Z.dispose();
                                this.f.a();
                                this.e.dispose();
                                fz4.throwIfFatal(th);
                                this.Y.tryAddThrowableOrReport(th);
                                this.Q = true;
                            }
                        }
                    } else if (objPoll instanceof C0420a) {
                        h1h<T> h1hVar = ((C0420a) objPoll).b;
                        list.remove(h1hVar);
                        this.e.delete((o84) objPoll);
                        h1hVar.onComplete();
                    } else {
                        Iterator<h1h<T>> it = list.iterator();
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

        public void d(B startValue) {
            this.C.offer(new b(startValue));
            c();
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.H.compareAndSet(false, true)) {
                if (this.F.decrementAndGet() != 0) {
                    this.f.a();
                    return;
                }
                this.Z.dispose();
                this.f.a();
                this.e.dispose();
                this.Y.tryTerminateAndReport();
                this.N = true;
                c();
            }
        }

        public void e() {
            this.X = true;
            c();
        }

        public void f(Throwable t) {
            this.Z.dispose();
            this.e.dispose();
            if (this.Y.tryAddThrowableOrReport(t)) {
                this.Q = true;
                c();
            }
        }

        public void g(wgb<?> downstream) {
            Throwable thTerminate = this.Y.terminate();
            if (thTerminate == null) {
                Iterator<h1h<T>> it = this.m.iterator();
                while (it.hasNext()) {
                    it.next().onComplete();
                }
                downstream.onComplete();
                return;
            }
            if (thTerminate != bz4.a) {
                Iterator<h1h<T>> it2 = this.m.iterator();
                while (it2.hasNext()) {
                    it2.next().onError(thTerminate);
                }
                downstream.onError(thTerminate);
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.H.get();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.f.a();
            this.e.dispose();
            this.Q = true;
            c();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.f.a();
            this.e.dispose();
            if (this.Y.tryAddThrowableOrReport(t)) {
                this.Q = true;
                c();
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.C.offer(t);
            c();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.Z, d)) {
                this.Z = d;
                this.a.onSubscribe(this);
                this.b.subscribe(this.f);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.F.decrementAndGet() == 0) {
                this.Z.dispose();
                this.f.a();
                this.e.dispose();
                this.Y.tryTerminateAndReport();
                this.N = true;
                c();
            }
        }
    }

    public igb(deb<T> source, deb<B> open, im6<? super B, ? extends deb<V>> closingIndicator, int bufferSize) {
        super(source);
        this.b = open;
        this.c = closingIndicator;
        this.d = bufferSize;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super c4b<T>> t) {
        this.a.subscribe(new a(t, this.b, this.c, this.d));
    }
}
