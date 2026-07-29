package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ba6<T, B> extends n1<T, ww5<T>> {
    public final Callable<? extends p1d<B>> c;
    public final int d;

    public static final class a<T, B> extends p94<B> {
        public final b<T, B> b;
        public boolean c;

        public a(b<T, B> bVar) {
            this.b = bVar;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.c();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.c) {
                exd.onError(th);
            } else {
                this.c = true;
                this.b.d(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(B b) {
            if (this.c) {
                return;
            }
            this.c = true;
            dispose();
            this.b.e(this);
        }
    }

    public static final class b<T, B> extends AtomicInteger implements v76<T>, vof, Runnable {
        public static final a<Object, Object> Q = new a<>(null);
        public static final Object X = new Object();
        private static final long serialVersionUID = 2233020065421370272L;
        public final Callable<? extends p1d<B>> C;
        public vof H;
        public volatile boolean L;
        public f1h<T> M;
        public long N;
        public final oof<? super ww5<T>> a;
        public final int b;
        public final AtomicReference<a<T, B>> c = new AtomicReference<>();
        public final AtomicInteger d = new AtomicInteger(1);
        public final cla<Object> e = new cla<>();
        public final nb0 f = new nb0();
        public final AtomicBoolean m = new AtomicBoolean();
        public final AtomicLong F = new AtomicLong();

        public b(oof<? super ww5<T>> oofVar, int i, Callable<? extends p1d<B>> callable) {
            this.a = oofVar;
            this.b = i;
            this.C = callable;
        }

        public void a() {
            AtomicReference<a<T, B>> atomicReference = this.c;
            a<Object, Object> aVar = Q;
            a<T, B> andSet = atomicReference.getAndSet((a<T, B>) aVar);
            if (andSet == null || andSet == aVar) {
                return;
            }
            andSet.dispose();
        }

        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super ww5<T>> oofVar = this.a;
            cla<Object> claVar = this.e;
            nb0 nb0Var = this.f;
            long j = this.N;
            int iAddAndGet = 1;
            while (this.d.get() != 0) {
                f1h<T> f1hVar = this.M;
                boolean z = this.L;
                if (z && nb0Var.get() != null) {
                    claVar.clear();
                    Throwable thTerminate = nb0Var.terminate();
                    if (f1hVar != null) {
                        this.M = null;
                        f1hVar.onError(thTerminate);
                    }
                    oofVar.onError(thTerminate);
                    return;
                }
                Object objPoll = claVar.poll();
                boolean z2 = objPoll == null;
                if (z && z2) {
                    Throwable thTerminate2 = nb0Var.terminate();
                    if (thTerminate2 == null) {
                        if (f1hVar != null) {
                            this.M = null;
                            f1hVar.onComplete();
                        }
                        oofVar.onComplete();
                        return;
                    }
                    if (f1hVar != null) {
                        this.M = null;
                        f1hVar.onError(thTerminate2);
                    }
                    oofVar.onError(thTerminate2);
                    return;
                }
                if (z2) {
                    this.N = j;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll != X) {
                    f1hVar.onNext((T) objPoll);
                } else {
                    if (f1hVar != null) {
                        this.M = null;
                        f1hVar.onComplete();
                    }
                    if (!this.m.get()) {
                        if (j != this.F.get()) {
                            f1h<T> f1hVarCreate = f1h.create(this.b, this);
                            this.M = f1hVarCreate;
                            this.d.getAndIncrement();
                            try {
                                p1d p1dVar = (p1d) d3b.requireNonNull(this.C.call(), "The other Callable returned a null Publisher");
                                a aVar = new a(this);
                                if (fra.a(this.c, null, aVar)) {
                                    p1dVar.subscribe(aVar);
                                    j++;
                                    oofVar.onNext(f1hVarCreate);
                                }
                            } catch (Throwable th) {
                                ez4.throwIfFatal(th);
                                nb0Var.addThrowable(th);
                                this.L = true;
                            }
                        } else {
                            this.H.cancel();
                            a();
                            nb0Var.addThrowable(new rfa("Could not deliver a window due to lack of requests"));
                            this.L = true;
                        }
                    }
                }
            }
            claVar.clear();
            this.M = null;
        }

        public void c() {
            this.H.cancel();
            this.L = true;
            b();
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.m.compareAndSet(false, true)) {
                a();
                if (this.d.decrementAndGet() == 0) {
                    this.H.cancel();
                }
            }
        }

        public void d(Throwable th) {
            this.H.cancel();
            if (!this.f.addThrowable(th)) {
                exd.onError(th);
            } else {
                this.L = true;
                b();
            }
        }

        public void e(a<T, B> aVar) {
            fra.a(this.c, aVar, null);
            this.e.offer(X);
            b();
        }

        @Override // defpackage.oof
        public void onComplete() {
            a();
            this.L = true;
            b();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            a();
            if (!this.f.addThrowable(th)) {
                exd.onError(th);
            } else {
                this.L = true;
                b();
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.e.offer(t);
            b();
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.H, vofVar)) {
                this.H = vofVar;
                this.a.onSubscribe(this);
                this.e.offer(X);
                b();
                vofVar.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            xm0.add(this.F, j);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.d.decrementAndGet() == 0) {
                this.H.cancel();
            }
        }
    }

    public ba6(ww5<T> ww5Var, Callable<? extends p1d<B>> callable, int i) {
        super(ww5Var);
        this.c = callable;
        this.d = i;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super ww5<T>> oofVar) {
        this.b.subscribe((v76) new b(oofVar, this.d, this.c));
    }
}
