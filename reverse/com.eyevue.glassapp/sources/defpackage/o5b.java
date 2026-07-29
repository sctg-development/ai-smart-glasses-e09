package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class o5b<T> extends ie2 {
    public final Observable<T> a;
    public final fm6<? super T, ? extends ai2> b;
    public final zw4 c;
    public final int d;

    public static final class a<T> extends AtomicInteger implements vgb<T>, p84 {
        private static final long serialVersionUID = 3610901111000061034L;
        public p84 C;
        public volatile boolean F;
        public volatile boolean H;
        public volatile boolean L;
        public final nh2 a;
        public final fm6<? super T, ? extends ai2> b;
        public final zw4 c;
        public final nb0 d = new nb0();
        public final C0570a e = new C0570a(this);
        public final int f;
        public fxe<T> m;

        /* JADX INFO: renamed from: o5b$a$a, reason: collision with other inner class name */
        public static final class C0570a extends AtomicReference<p84> implements nh2 {
            private static final long serialVersionUID = 5638352172918776687L;
            public final a<?> a;

            public C0570a(a<?> aVar) {
                this.a = aVar;
            }

            public void a() {
                d94.dispose(this);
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

        public a(nh2 nh2Var, fm6<? super T, ? extends ai2> fm6Var, zw4 zw4Var, int i) {
            this.a = nh2Var;
            this.b = fm6Var;
            this.c = zw4Var;
            this.f = i;
        }

        public void a() {
            ai2 ai2Var;
            boolean z;
            if (getAndIncrement() != 0) {
                return;
            }
            nb0 nb0Var = this.d;
            zw4 zw4Var = this.c;
            while (!this.L) {
                if (!this.F) {
                    if (zw4Var == zw4.BOUNDARY && nb0Var.get() != null) {
                        this.L = true;
                        this.m.clear();
                        this.a.onError(nb0Var.terminate());
                        return;
                    }
                    boolean z2 = this.H;
                    try {
                        T tPoll = this.m.poll();
                        if (tPoll != null) {
                            ai2Var = (ai2) d3b.requireNonNull(this.b.apply(tPoll), "The mapper returned a null CompletableSource");
                            z = false;
                        } else {
                            ai2Var = null;
                            z = true;
                        }
                        if (z2 && z) {
                            this.L = true;
                            Throwable thTerminate = nb0Var.terminate();
                            if (thTerminate != null) {
                                this.a.onError(thTerminate);
                                return;
                            } else {
                                this.a.onComplete();
                                return;
                            }
                        }
                        if (!z) {
                            this.F = true;
                            ai2Var.subscribe(this.e);
                        }
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        this.L = true;
                        this.m.clear();
                        this.C.dispose();
                        nb0Var.addThrowable(th);
                        this.a.onError(nb0Var.terminate());
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.m.clear();
        }

        public void b() {
            this.F = false;
            a();
        }

        public void c(Throwable th) {
            if (!this.d.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (this.c != zw4.IMMEDIATE) {
                this.F = false;
                a();
                return;
            }
            this.L = true;
            this.C.dispose();
            Throwable thTerminate = this.d.terminate();
            if (thTerminate != az4.a) {
                this.a.onError(thTerminate);
            }
            if (getAndIncrement() == 0) {
                this.m.clear();
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            this.L = true;
            this.C.dispose();
            this.e.a();
            if (getAndIncrement() == 0) {
                this.m.clear();
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.L;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.H = true;
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!this.d.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (this.c != zw4.IMMEDIATE) {
                this.H = true;
                a();
                return;
            }
            this.L = true;
            this.e.a();
            Throwable thTerminate = this.d.terminate();
            if (thTerminate != az4.a) {
                this.a.onError(thTerminate);
            }
            if (getAndIncrement() == 0) {
                this.m.clear();
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (t != null) {
                this.m.offer(t);
            }
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.C, p84Var)) {
                this.C = p84Var;
                if (p84Var instanceof k4d) {
                    k4d k4dVar = (k4d) p84Var;
                    int iRequestFusion = k4dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.m = k4dVar;
                        this.H = true;
                        this.a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.m = k4dVar;
                        this.a.onSubscribe(this);
                        return;
                    }
                }
                this.m = new ucf(this.f);
                this.a.onSubscribe(this);
            }
        }
    }

    public o5b(Observable<T> observable, fm6<? super T, ? extends ai2> fm6Var, zw4 zw4Var, int i) {
        this.a = observable;
        this.b = fm6Var;
        this.c = zw4Var;
        this.d = i;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        if (y3e.a(this.a, this.b, nh2Var)) {
            return;
        }
        this.a.subscribe(new a(nh2Var, this.b, this.c, this.d));
    }
}
