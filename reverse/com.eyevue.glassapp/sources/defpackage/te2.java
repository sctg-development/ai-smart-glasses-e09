package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class te2 extends ie2 {
    public final p1d<? extends ai2> a;
    public final int b;

    public static final class a extends AtomicInteger implements v76<ai2>, p84 {
        private static final long serialVersionUID = 9032184911934499404L;
        public fxe<ai2> C;
        public vof F;
        public volatile boolean H;
        public volatile boolean L;
        public final nh2 a;
        public final int b;
        public final int c;
        public final C0691a d = new C0691a(this);
        public final AtomicBoolean e = new AtomicBoolean();
        public int f;
        public int m;

        /* JADX INFO: renamed from: te2$a$a, reason: collision with other inner class name */
        public static final class C0691a extends AtomicReference<p84> implements nh2 {
            private static final long serialVersionUID = -5454794857847146511L;
            public final a a;

            public C0691a(a aVar) {
                this.a = aVar;
            }

            @Override // defpackage.nh2
            public void onComplete() {
                this.a.b();
            }

            @Override // defpackage.nh2
            public void onError(Throwable th) {
                this.a.c(th);
            }

            @Override // defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.replace(this, p84Var);
            }
        }

        public a(nh2 nh2Var, int i) {
            this.a = nh2Var;
            this.b = i;
            this.c = i - (i >> 2);
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!isDisposed()) {
                if (!this.L) {
                    boolean z = this.H;
                    try {
                        ai2 ai2VarPoll = this.C.poll();
                        boolean z2 = ai2VarPoll == null;
                        if (z && z2) {
                            if (this.e.compareAndSet(false, true)) {
                                this.a.onComplete();
                                return;
                            }
                            return;
                        } else if (!z2) {
                            this.L = true;
                            ai2VarPoll.subscribe(this.d);
                            d();
                        }
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        c(th);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        public void b() {
            this.L = false;
            a();
        }

        public void c(Throwable th) {
            if (!this.e.compareAndSet(false, true)) {
                exd.onError(th);
            } else {
                this.F.cancel();
                this.a.onError(th);
            }
        }

        public void d() {
            if (this.f != 1) {
                int i = this.m + 1;
                if (i != this.c) {
                    this.m = i;
                } else {
                    this.m = 0;
                    this.F.request(i);
                }
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            this.F.cancel();
            d94.dispose(this.d);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(this.d.get());
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.H = true;
            a();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (!this.e.compareAndSet(false, true)) {
                exd.onError(th);
            } else {
                d94.dispose(this.d);
                this.a.onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.F, vofVar)) {
                this.F = vofVar;
                int i = this.b;
                long j = i == Integer.MAX_VALUE ? Long.MAX_VALUE : i;
                if (vofVar instanceof s5d) {
                    s5d s5dVar = (s5d) vofVar;
                    int iRequestFusion = s5dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.f = iRequestFusion;
                        this.C = s5dVar;
                        this.H = true;
                        this.a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.f = iRequestFusion;
                        this.C = s5dVar;
                        this.a.onSubscribe(this);
                        vofVar.request(j);
                        return;
                    }
                }
                if (this.b == Integer.MAX_VALUE) {
                    this.C = new ucf(ww5.bufferSize());
                } else {
                    this.C = new scf(this.b);
                }
                this.a.onSubscribe(this);
                vofVar.request(j);
            }
        }

        @Override // defpackage.oof
        public void onNext(ai2 ai2Var) {
            if (this.f != 0 || this.C.offer(ai2Var)) {
                a();
            } else {
                onError(new rfa());
            }
        }
    }

    public te2(p1d<? extends ai2> p1dVar, int i) {
        this.a = p1dVar;
        this.b = i;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe(new a(nh2Var, this.b));
    }
}
