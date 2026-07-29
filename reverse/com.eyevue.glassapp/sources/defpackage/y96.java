package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class y96<T, B> extends m1<T, vw5<T>> {
    public final p1d<B> c;
    public final int d;

    public static final class a<T, B> extends q94<B> {
        public final b<T, B> b;
        public boolean c;

        public a(b<T, B> parent) {
            this.b = parent;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.b();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.c) {
                dxd.onError(t);
            } else {
                this.c = true;
                this.b.c(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(B t) {
            if (this.c) {
                return;
            }
            this.b.d();
        }
    }

    public static final class b<T, B> extends AtomicInteger implements u76<T>, vof, Runnable {
        public static final Object N = new Object();
        private static final long serialVersionUID = 2233020065421370272L;
        public volatile boolean H;
        public g1h<T> L;
        public long M;
        public final oof<? super vw5<T>> a;
        public final int b;
        public final a<T, B> c = new a<>(this);
        public final AtomicReference<vof> d = new AtomicReference<>();
        public final AtomicInteger e = new AtomicInteger(1);
        public final dla<Object> f = new dla<>();
        public final mb0 m = new mb0();
        public final AtomicBoolean C = new AtomicBoolean();
        public final AtomicLong F = new AtomicLong();

        public b(oof<? super vw5<T>> downstream, int capacityHint) {
            this.a = downstream;
            this.b = capacityHint;
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super vw5<T>> oofVar = this.a;
            dla<Object> dlaVar = this.f;
            mb0 mb0Var = this.m;
            long j = this.M;
            int iAddAndGet = 1;
            while (this.e.get() != 0) {
                g1h<T> g1hVar = this.L;
                boolean z = this.H;
                if (z && mb0Var.get() != null) {
                    dlaVar.clear();
                    Throwable thTerminate = mb0Var.terminate();
                    if (g1hVar != null) {
                        this.L = null;
                        g1hVar.onError(thTerminate);
                    }
                    oofVar.onError(thTerminate);
                    return;
                }
                Object objPoll = dlaVar.poll();
                boolean z2 = objPoll == null;
                if (z && z2) {
                    Throwable thTerminate2 = mb0Var.terminate();
                    if (thTerminate2 == null) {
                        if (g1hVar != null) {
                            this.L = null;
                            g1hVar.onComplete();
                        }
                        oofVar.onComplete();
                        return;
                    }
                    if (g1hVar != null) {
                        this.L = null;
                        g1hVar.onError(thTerminate2);
                    }
                    oofVar.onError(thTerminate2);
                    return;
                }
                if (z2) {
                    this.M = j;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll != N) {
                    g1hVar.onNext((T) objPoll);
                } else {
                    if (g1hVar != null) {
                        this.L = null;
                        g1hVar.onComplete();
                    }
                    if (!this.C.get()) {
                        g1h<T> g1hVarCreate = g1h.create(this.b, this);
                        this.L = g1hVarCreate;
                        this.e.getAndIncrement();
                        if (j != this.F.get()) {
                            j++;
                            ca6 ca6Var = new ca6(g1hVarCreate);
                            oofVar.onNext(ca6Var);
                            if (ca6Var.b()) {
                                g1hVarCreate.onComplete();
                            }
                        } else {
                            bpf.cancel(this.d);
                            this.c.dispose();
                            mb0Var.tryAddThrowableOrReport(new qfa("Could not deliver a window due to lack of requests"));
                            this.H = true;
                        }
                    }
                }
            }
            dlaVar.clear();
            this.L = null;
        }

        public void b() {
            bpf.cancel(this.d);
            this.H = true;
            a();
        }

        public void c(Throwable e) {
            bpf.cancel(this.d);
            if (this.m.tryAddThrowableOrReport(e)) {
                this.H = true;
                a();
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.C.compareAndSet(false, true)) {
                this.c.dispose();
                if (this.e.decrementAndGet() == 0) {
                    bpf.cancel(this.d);
                }
            }
        }

        public void d() {
            this.f.offer(N);
            a();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.c.dispose();
            this.H = true;
            a();
        }

        @Override // defpackage.oof
        public void onError(Throwable e) {
            this.c.dispose();
            if (this.m.tryAddThrowableOrReport(e)) {
                this.H = true;
                a();
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.f.offer(t);
            a();
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.setOnce(this.d, s, Long.MAX_VALUE);
        }

        @Override // defpackage.vof
        public void request(long n) {
            wm0.add(this.F, n);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.e.decrementAndGet() == 0) {
                bpf.cancel(this.d);
            }
        }
    }

    public y96(vw5<T> source, p1d<B> other, int capacityHint) {
        super(source);
        this.c = other;
        this.d = capacityHint;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super vw5<T>> subscriber) {
        b bVar = new b(subscriber, this.d);
        subscriber.onSubscribe(bVar);
        bVar.d();
        this.c.subscribe(bVar.c);
        this.b.subscribe((u76) bVar);
    }
}
