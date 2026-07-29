package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ggb<T, B> extends w3<T, c4b<T>> {
    public final deb<B> b;
    public final int c;

    public static final class a<T, B> extends i94<B> {
        public final b<T, B> b;
        public boolean c;

        public a(b<T, B> parent) {
            this.b = parent;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.b();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.c) {
                dxd.onError(t);
            } else {
                this.c = true;
                this.b.c(t);
            }
        }

        @Override // defpackage.wgb
        public void onNext(B t) {
            if (this.c) {
                return;
            }
            this.b.d();
        }
    }

    public static final class b<T, B> extends AtomicInteger implements wgb<T>, o84, Runnable {
        public static final Object L = new Object();
        private static final long serialVersionUID = 2233020065421370272L;
        public volatile boolean F;
        public h1h<T> H;
        public final wgb<? super c4b<T>> a;
        public final int b;
        public final a<T, B> c = new a<>(this);
        public final AtomicReference<o84> d = new AtomicReference<>();
        public final AtomicInteger e = new AtomicInteger(1);
        public final dla<Object> f = new dla<>();
        public final mb0 m = new mb0();
        public final AtomicBoolean C = new AtomicBoolean();

        public b(wgb<? super c4b<T>> downstream, int capacityHint) {
            this.a = downstream;
            this.b = capacityHint;
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            wgb<? super c4b<T>> wgbVar = this.a;
            dla<Object> dlaVar = this.f;
            mb0 mb0Var = this.m;
            int iAddAndGet = 1;
            while (this.e.get() != 0) {
                h1h<T> h1hVar = this.H;
                boolean z = this.F;
                if (z && mb0Var.get() != null) {
                    dlaVar.clear();
                    Throwable thTerminate = mb0Var.terminate();
                    if (h1hVar != null) {
                        this.H = null;
                        h1hVar.onError(thTerminate);
                    }
                    wgbVar.onError(thTerminate);
                    return;
                }
                Object objPoll = dlaVar.poll();
                boolean z2 = objPoll == null;
                if (z && z2) {
                    Throwable thTerminate2 = mb0Var.terminate();
                    if (thTerminate2 == null) {
                        if (h1hVar != null) {
                            this.H = null;
                            h1hVar.onComplete();
                        }
                        wgbVar.onComplete();
                        return;
                    }
                    if (h1hVar != null) {
                        this.H = null;
                        h1hVar.onError(thTerminate2);
                    }
                    wgbVar.onError(thTerminate2);
                    return;
                }
                if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll != L) {
                    h1hVar.onNext((T) objPoll);
                } else {
                    if (h1hVar != null) {
                        this.H = null;
                        h1hVar.onComplete();
                    }
                    if (!this.C.get()) {
                        h1h<T> h1hVarCreate = h1h.create(this.b, this);
                        this.H = h1hVarCreate;
                        this.e.getAndIncrement();
                        kgb kgbVar = new kgb(h1hVarCreate);
                        wgbVar.onNext(kgbVar);
                        if (kgbVar.a()) {
                            h1hVarCreate.onComplete();
                        }
                    }
                }
            }
            dlaVar.clear();
            this.H = null;
        }

        public void b() {
            c94.dispose(this.d);
            this.F = true;
            a();
        }

        public void c(Throwable e) {
            c94.dispose(this.d);
            if (this.m.tryAddThrowableOrReport(e)) {
                this.F = true;
                a();
            }
        }

        public void d() {
            this.f.offer(L);
            a();
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.C.compareAndSet(false, true)) {
                this.c.dispose();
                if (this.e.decrementAndGet() == 0) {
                    c94.dispose(this.d);
                }
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.C.get();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.c.dispose();
            this.F = true;
            a();
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            this.c.dispose();
            if (this.m.tryAddThrowableOrReport(e)) {
                this.F = true;
                a();
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.f.offer(t);
            a();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this.d, d)) {
                d();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.e.decrementAndGet() == 0) {
                c94.dispose(this.d);
            }
        }
    }

    public ggb(deb<T> source, deb<B> other, int capacityHint) {
        super(source);
        this.b = other;
        this.c = capacityHint;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super c4b<T>> observer) {
        b bVar = new b(observer, this.c);
        observer.onSubscribe(bVar);
        this.b.subscribe(bVar.c);
        this.a.subscribe(bVar);
    }
}
