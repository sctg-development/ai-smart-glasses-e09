package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class iy5<T> extends ie2 {
    public final ww5<T> a;
    public final fm6<? super T, ? extends ai2> b;
    public final zw4 c;
    public final int d;

    public static final class a<T> extends AtomicInteger implements v76<T>, p84 {
        private static final long serialVersionUID = 3610901111000061034L;
        public vof C;
        public volatile boolean F;
        public volatile boolean H;
        public volatile boolean L;
        public int M;
        public final nh2 a;
        public final fm6<? super T, ? extends ai2> b;
        public final zw4 c;
        public final nb0 d = new nb0();
        public final C0434a e = new C0434a(this);
        public final int f;
        public final zwe<T> m;

        /* JADX INFO: renamed from: iy5$a$a, reason: collision with other inner class name */
        public static final class C0434a extends AtomicReference<p84> implements nh2 {
            private static final long serialVersionUID = 5638352172918776687L;
            public final a<?> a;

            public C0434a(a<?> aVar) {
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
            this.m = new scf(i);
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.L) {
                if (!this.F) {
                    if (this.c == zw4.BOUNDARY && this.d.get() != null) {
                        this.m.clear();
                        this.a.onError(this.d.terminate());
                        return;
                    }
                    boolean z = this.H;
                    T tPoll = this.m.poll();
                    boolean z2 = tPoll == null;
                    if (z && z2) {
                        Throwable thTerminate = this.d.terminate();
                        if (thTerminate != null) {
                            this.a.onError(thTerminate);
                            return;
                        } else {
                            this.a.onComplete();
                            return;
                        }
                    }
                    if (!z2) {
                        int i = this.f;
                        int i2 = i - (i >> 1);
                        int i3 = this.M + 1;
                        if (i3 == i2) {
                            this.M = 0;
                            this.C.request(i2);
                        } else {
                            this.M = i3;
                        }
                        try {
                            ai2 ai2Var = (ai2) d3b.requireNonNull(this.b.apply(tPoll), "The mapper returned a null CompletableSource");
                            this.F = true;
                            ai2Var.subscribe(this.e);
                        } catch (Throwable th) {
                            ez4.throwIfFatal(th);
                            this.m.clear();
                            this.C.cancel();
                            this.d.addThrowable(th);
                            this.a.onError(this.d.terminate());
                            return;
                        }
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
            this.C.cancel();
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
            this.C.cancel();
            this.e.a();
            if (getAndIncrement() == 0) {
                this.m.clear();
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.L;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.H = true;
            a();
        }

        @Override // defpackage.oof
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
            this.e.a();
            Throwable thTerminate = this.d.terminate();
            if (thTerminate != az4.a) {
                this.a.onError(thTerminate);
            }
            if (getAndIncrement() == 0) {
                this.m.clear();
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.m.offer(t)) {
                a();
            } else {
                this.C.cancel();
                onError(new rfa("Queue full?!"));
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.C, vofVar)) {
                this.C = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(this.f);
            }
        }
    }

    public iy5(ww5<T> ww5Var, fm6<? super T, ? extends ai2> fm6Var, zw4 zw4Var, int i) {
        this.a = ww5Var;
        this.b = fm6Var;
        this.c = zw4Var;
        this.d = i;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe((v76) new a(nh2Var, this.b, this.c, this.d));
    }
}
