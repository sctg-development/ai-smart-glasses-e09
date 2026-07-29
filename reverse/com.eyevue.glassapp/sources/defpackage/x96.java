package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class x96<T, B> extends n1<T, ww5<T>> {
    public final p1d<B> c;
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
            this.b.b();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.c) {
                exd.onError(th);
            } else {
                this.c = true;
                this.b.c(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(B b) {
            if (this.c) {
                return;
            }
            this.b.d();
        }
    }

    public static final class b<T, B> extends AtomicInteger implements v76<T>, vof, Runnable {
        public static final Object N = new Object();
        private static final long serialVersionUID = 2233020065421370272L;
        public volatile boolean H;
        public f1h<T> L;
        public long M;
        public final oof<? super ww5<T>> a;
        public final int b;
        public final a<T, B> c = new a<>(this);
        public final AtomicReference<vof> d = new AtomicReference<>();
        public final AtomicInteger e = new AtomicInteger(1);
        public final cla<Object> f = new cla<>();
        public final nb0 m = new nb0();
        public final AtomicBoolean C = new AtomicBoolean();
        public final AtomicLong F = new AtomicLong();

        public b(oof<? super ww5<T>> oofVar, int i) {
            this.a = oofVar;
            this.b = i;
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super ww5<T>> oofVar = this.a;
            cla<Object> claVar = this.f;
            nb0 nb0Var = this.m;
            long j = this.M;
            int iAddAndGet = 1;
            while (this.e.get() != 0) {
                f1h<T> f1hVar = this.L;
                boolean z = this.H;
                if (z && nb0Var.get() != null) {
                    claVar.clear();
                    Throwable thTerminate = nb0Var.terminate();
                    if (f1hVar != null) {
                        this.L = null;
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
                            this.L = null;
                            f1hVar.onComplete();
                        }
                        oofVar.onComplete();
                        return;
                    }
                    if (f1hVar != null) {
                        this.L = null;
                        f1hVar.onError(thTerminate2);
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
                    f1hVar.onNext((T) objPoll);
                } else {
                    if (f1hVar != null) {
                        this.L = null;
                        f1hVar.onComplete();
                    }
                    if (!this.C.get()) {
                        f1h<T> f1hVarCreate = f1h.create(this.b, this);
                        this.L = f1hVarCreate;
                        this.e.getAndIncrement();
                        if (j != this.F.get()) {
                            j++;
                            oofVar.onNext(f1hVarCreate);
                        } else {
                            cpf.cancel(this.d);
                            this.c.dispose();
                            nb0Var.addThrowable(new rfa("Could not deliver a window due to lack of requests"));
                            this.H = true;
                        }
                    }
                }
            }
            claVar.clear();
            this.L = null;
        }

        public void b() {
            cpf.cancel(this.d);
            this.H = true;
            a();
        }

        public void c(Throwable th) {
            cpf.cancel(this.d);
            if (!this.m.addThrowable(th)) {
                exd.onError(th);
            } else {
                this.H = true;
                a();
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.C.compareAndSet(false, true)) {
                this.c.dispose();
                if (this.e.decrementAndGet() == 0) {
                    cpf.cancel(this.d);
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
        public void onError(Throwable th) {
            this.c.dispose();
            if (!this.m.addThrowable(th)) {
                exd.onError(th);
            } else {
                this.H = true;
                a();
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.f.offer(t);
            a();
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.setOnce(this.d, vofVar, Long.MAX_VALUE);
        }

        @Override // defpackage.vof
        public void request(long j) {
            xm0.add(this.F, j);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.e.decrementAndGet() == 0) {
                cpf.cancel(this.d);
            }
        }
    }

    public x96(ww5<T> ww5Var, p1d<B> p1dVar, int i) {
        super(ww5Var);
        this.c = p1dVar;
        this.d = i;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super ww5<T>> oofVar) {
        b bVar = new b(oofVar, this.d);
        oofVar.onSubscribe(bVar);
        bVar.d();
        this.c.subscribe(bVar.c);
        this.b.subscribe((v76) bVar);
    }
}
