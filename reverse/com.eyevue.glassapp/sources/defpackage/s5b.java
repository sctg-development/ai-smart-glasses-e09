package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class s5b<T, R> extends Observable<R> {
    public final Observable<T> a;
    public final fm6<? super T, ? extends ow9<? extends R>> b;
    public final zw4 c;
    public final int d;

    public static final class a<T, R> extends AtomicInteger implements vgb<T>, p84 {
        public static final int M = 0;
        public static final int N = 1;
        public static final int Q = 2;
        private static final long serialVersionUID = -9140123220065488293L;
        public volatile boolean C;
        public volatile boolean F;
        public R H;
        public volatile int L;
        public final vgb<? super R> a;
        public final fm6<? super T, ? extends ow9<? extends R>> b;
        public final nb0 c = new nb0();
        public final C0638a<R> d = new C0638a<>(this);
        public final zwe<T> e;
        public final zw4 f;
        public p84 m;

        /* JADX INFO: renamed from: s5b$a$a, reason: collision with other inner class name */
        public static final class C0638a<R> extends AtomicReference<p84> implements zv9<R> {
            private static final long serialVersionUID = -3051469169682093892L;
            public final a<?, R> a;

            public C0638a(a<?, R> aVar) {
                this.a = aVar;
            }

            public void a() {
                d94.dispose(this);
            }

            @Override // defpackage.zv9, defpackage.nh2
            public void onComplete() {
                this.a.b();
            }

            @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                this.a.c(th);
            }

            @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.replace(this, p84Var);
            }

            @Override // defpackage.zv9, defpackage.m1f
            public void onSuccess(R r) {
                this.a.d(r);
            }
        }

        public a(vgb<? super R> vgbVar, fm6<? super T, ? extends ow9<? extends R>> fm6Var, int i, zw4 zw4Var) {
            this.a = vgbVar;
            this.b = fm6Var;
            this.f = zw4Var;
            this.e = new ucf(i);
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            vgb<? super R> vgbVar = this.a;
            zw4 zw4Var = this.f;
            zwe<T> zweVar = this.e;
            nb0 nb0Var = this.c;
            int iAddAndGet = 1;
            while (true) {
                if (!this.F) {
                    int i = this.L;
                    if (nb0Var.get() != null && (zw4Var == zw4.IMMEDIATE || (zw4Var == zw4.BOUNDARY && i == 0))) {
                        break;
                    }
                    if (i == 0) {
                        boolean z = this.C;
                        T tPoll = zweVar.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            Throwable thTerminate = nb0Var.terminate();
                            if (thTerminate == null) {
                                vgbVar.onComplete();
                                return;
                            } else {
                                vgbVar.onError(thTerminate);
                                return;
                            }
                        }
                        if (!z2) {
                            try {
                                ow9 ow9Var = (ow9) d3b.requireNonNull(this.b.apply(tPoll), "The mapper returned a null MaybeSource");
                                this.L = 1;
                                ow9Var.subscribe(this.d);
                            } catch (Throwable th) {
                                ez4.throwIfFatal(th);
                                this.m.dispose();
                                zweVar.clear();
                                nb0Var.addThrowable(th);
                                vgbVar.onError(nb0Var.terminate());
                                return;
                            }
                        }
                    } else if (i == 2) {
                        R r = this.H;
                        this.H = null;
                        vgbVar.onNext(r);
                        this.L = 0;
                    }
                } else {
                    zweVar.clear();
                    this.H = null;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            zweVar.clear();
            this.H = null;
            vgbVar.onError(nb0Var.terminate());
        }

        public void b() {
            this.L = 0;
            a();
        }

        public void c(Throwable th) {
            if (!this.c.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (this.f != zw4.END) {
                this.m.dispose();
            }
            this.L = 0;
            a();
        }

        public void d(R r) {
            this.H = r;
            this.L = 2;
            a();
        }

        @Override // defpackage.p84
        public void dispose() {
            this.F = true;
            this.m.dispose();
            this.d.a();
            if (getAndIncrement() == 0) {
                this.e.clear();
                this.H = null;
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.F;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.C = true;
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!this.c.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (this.f == zw4.IMMEDIATE) {
                this.d.a();
            }
            this.C = true;
            a();
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.e.offer(t);
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.m, p84Var)) {
                this.m = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public s5b(Observable<T> observable, fm6<? super T, ? extends ow9<? extends R>> fm6Var, zw4 zw4Var, int i) {
        this.a = observable;
        this.b = fm6Var;
        this.c = zw4Var;
        this.d = i;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super R> vgbVar) {
        if (y3e.b(this.a, this.b, vgbVar)) {
            return;
        }
        this.a.subscribe(new a(vgbVar, this.b, this.d, this.c));
    }
}
