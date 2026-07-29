package defpackage;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class y4b<T, U extends Collection<? super T>, B> extends x3<T, U> {
    public final eeb<B> b;
    public final Callable<U> c;

    public static final class a<T, U extends Collection<? super T>, B> extends j94<B> {
        public final b<T, U, B> b;

        public a(b<T, U, B> bVar) {
            this.b = bVar;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.b.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.b.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(B b) {
            this.b.c();
        }
    }

    public static final class b<T, U extends Collection<? super T>, B> extends q4d<T, U, U> implements vgb<T>, p84 {
        public final eeb<B> A1;
        public p84 B1;
        public p84 C1;
        public U D1;
        public final Callable<U> z1;

        public b(vgb<? super U> vgbVar, Callable<U> callable, eeb<B> eebVar) {
            super(vgbVar, new cla());
            this.z1 = callable;
            this.A1 = eebVar;
        }

        @Override // defpackage.q4d, defpackage.vbb
        public /* bridge */ /* synthetic */ void accept(vgb vgbVar, Object obj) {
            accept((vgb<? super Collection>) vgbVar, (Collection) obj);
        }

        public void c() {
            try {
                U u = (U) d3b.requireNonNull(this.z1.call(), "The buffer supplied is null");
                synchronized (this) {
                    try {
                        U u2 = this.D1;
                        if (u2 == null) {
                            return;
                        }
                        this.D1 = u;
                        a(u2, false, this);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                dispose();
                this.u1.onError(th2);
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.w1) {
                return;
            }
            this.w1 = true;
            this.C1.dispose();
            this.B1.dispose();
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
                try {
                    this.D1 = (U) d3b.requireNonNull(this.z1.call(), "The buffer supplied is null");
                    a aVar = new a(this);
                    this.C1 = aVar;
                    this.u1.onSubscribe(this);
                    if (this.w1) {
                        return;
                    }
                    this.A1.subscribe(aVar);
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    this.w1 = true;
                    p84Var.dispose();
                    vr4.error(th, this.u1);
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public void accept(vgb<? super U> vgbVar, U u) {
            this.u1.onNext((Object) u);
        }
    }

    public y4b(eeb<T> eebVar, eeb<B> eebVar2, Callable<U> callable) {
        super(eebVar);
        this.b = eebVar2;
        this.c = callable;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super U> vgbVar) {
        this.a.subscribe(new b(new pie(vgbVar), this.c, this.b));
    }
}
