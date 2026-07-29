package defpackage;

import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class x4b<T, U extends Collection<? super T>, B> extends x3<T, U> {
    public final Callable<? extends eeb<B>> b;
    public final Callable<U> c;

    public static final class a<T, U extends Collection<? super T>, B> extends j94<B> {
        public final b<T, U, B> b;
        public boolean c;

        public a(b<T, U, B> bVar) {
            this.b = bVar;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.d();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.c) {
                exd.onError(th);
            } else {
                this.c = true;
                this.b.onError(th);
            }
        }

        @Override // defpackage.vgb
        public void onNext(B b) {
            if (this.c) {
                return;
            }
            this.c = true;
            dispose();
            this.b.d();
        }
    }

    public static final class b<T, U extends Collection<? super T>, B> extends q4d<T, U, U> implements vgb<T>, p84 {
        public final Callable<? extends eeb<B>> A1;
        public p84 B1;
        public final AtomicReference<p84> C1;
        public U D1;
        public final Callable<U> z1;

        public b(vgb<? super U> vgbVar, Callable<U> callable, Callable<? extends eeb<B>> callable2) {
            super(vgbVar, new cla());
            this.C1 = new AtomicReference<>();
            this.z1 = callable;
            this.A1 = callable2;
        }

        @Override // defpackage.q4d, defpackage.vbb
        public /* bridge */ /* synthetic */ void accept(vgb vgbVar, Object obj) {
            accept((vgb<? super Collection>) vgbVar, (Collection) obj);
        }

        public void c() {
            d94.dispose(this.C1);
        }

        public void d() {
            try {
                U u = (U) d3b.requireNonNull(this.z1.call(), "The buffer supplied is null");
                try {
                    eeb eebVar = (eeb) d3b.requireNonNull(this.A1.call(), "The boundary ObservableSource supplied is null");
                    a aVar = new a(this);
                    if (d94.replace(this.C1, aVar)) {
                        synchronized (this) {
                            try {
                                U u2 = this.D1;
                                if (u2 == null) {
                                    return;
                                }
                                this.D1 = u;
                                eebVar.subscribe(aVar);
                                a(u2, false, this);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    this.w1 = true;
                    this.B1.dispose();
                    this.u1.onError(th2);
                }
            } catch (Throwable th3) {
                ez4.throwIfFatal(th3);
                dispose();
                this.u1.onError(th3);
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.w1) {
                return;
            }
            this.w1 = true;
            this.B1.dispose();
            c();
            if (enter()) {
                this.v1.clear();
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.w1;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            synchronized (this) {
                try {
                    U u = this.D1;
                    if (u == null) {
                        return;
                    }
                    this.D1 = null;
                    this.v1.offer(u);
                    this.x1 = true;
                    if (enter()) {
                        o4d.drainLoop(this.v1, this.u1, false, this, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            dispose();
            this.u1.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            synchronized (this) {
                try {
                    U u = this.D1;
                    if (u == null) {
                        return;
                    }
                    u.add(t);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.B1, p84Var)) {
                this.B1 = p84Var;
                vgb<? super V> vgbVar = this.u1;
                try {
                    this.D1 = (U) d3b.requireNonNull(this.z1.call(), "The buffer supplied is null");
                    try {
                        eeb eebVar = (eeb) d3b.requireNonNull(this.A1.call(), "The boundary ObservableSource supplied is null");
                        a aVar = new a(this);
                        this.C1.set(aVar);
                        vgbVar.onSubscribe(this);
                        if (this.w1) {
                            return;
                        }
                        eebVar.subscribe(aVar);
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        this.w1 = true;
                        p84Var.dispose();
                        vr4.error(th, vgbVar);
                    }
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    this.w1 = true;
                    p84Var.dispose();
                    vr4.error(th2, vgbVar);
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public void accept(vgb<? super U> vgbVar, U u) {
            this.u1.onNext((Object) u);
        }
    }

    public x4b(eeb<T> eebVar, Callable<? extends eeb<B>> callable, Callable<U> callable2) {
        super(eebVar);
        this.b = callable;
        this.c = callable2;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super U> vgbVar) {
        this.a.subscribe(new b(new pie(vgbVar), this.c, this.b));
    }
}
