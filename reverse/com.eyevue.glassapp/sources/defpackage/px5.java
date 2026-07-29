package defpackage;

import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class px5<T, U extends Collection<? super T>, B> extends n1<T, U> {
    public final Callable<? extends p1d<B>> c;
    public final Callable<U> d;

    public static final class a<T, U extends Collection<? super T>, B> extends p94<B> {
        public final b<T, U, B> b;
        public boolean c;

        public a(b<T, U, B> bVar) {
            this.b = bVar;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.d();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.c) {
                exd.onError(th);
            } else {
                this.c = true;
                this.b.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(B b) {
            if (this.c) {
                return;
            }
            this.c = true;
            a();
            this.b.d();
        }
    }

    public static final class b<T, U extends Collection<? super T>, B> extends s4d<T, U, U> implements v76<T>, vof, p84 {
        public final Callable<U> P1;
        public final Callable<? extends p1d<B>> Q1;
        public vof R1;
        public final AtomicReference<p84> S1;
        public U T1;

        public b(oof<? super U> oofVar, Callable<U> callable, Callable<? extends p1d<B>> callable2) {
            super(oofVar, new cla());
            this.S1 = new AtomicReference<>();
            this.P1 = callable;
            this.Q1 = callable2;
        }

        @Override // defpackage.s4d, defpackage.m4d
        public /* bridge */ /* synthetic */ boolean accept(oof oofVar, Object obj) {
            return accept((oof<? super Collection>) oofVar, (Collection) obj);
        }

        public void c() {
            d94.dispose(this.S1);
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.M1) {
                return;
            }
            this.M1 = true;
            this.R1.cancel();
            c();
            if (enter()) {
                this.L1.clear();
            }
        }

        public void d() {
            try {
                U u = (U) d3b.requireNonNull(this.P1.call(), "The buffer supplied is null");
                try {
                    p1d p1dVar = (p1d) d3b.requireNonNull(this.Q1.call(), "The boundary publisher supplied is null");
                    a aVar = new a(this);
                    if (d94.replace(this.S1, aVar)) {
                        synchronized (this) {
                            try {
                                U u2 = this.T1;
                                if (u2 == null) {
                                    return;
                                }
                                this.T1 = u;
                                p1dVar.subscribe(aVar);
                                a(u2, false, this);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    this.M1 = true;
                    this.R1.cancel();
                    this.K1.onError(th2);
                }
            } catch (Throwable th3) {
                ez4.throwIfFatal(th3);
                cancel();
                this.K1.onError(th3);
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            this.R1.cancel();
            c();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.S1.get() == d94.DISPOSED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            synchronized (this) {
                try {
                    U u = this.T1;
                    if (u == null) {
                        return;
                    }
                    this.T1 = null;
                    this.L1.offer(u);
                    this.N1 = true;
                    if (enter()) {
                        o4d.drainMaxLoop(this.L1, this.K1, false, this, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            cancel();
            this.K1.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            synchronized (this) {
                try {
                    U u = this.T1;
                    if (u == null) {
                        return;
                    }
                    u.add(t);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.R1, vofVar)) {
                this.R1 = vofVar;
                oof<? super V> oofVar = this.K1;
                try {
                    this.T1 = (U) d3b.requireNonNull(this.P1.call(), "The buffer supplied is null");
                    try {
                        p1d p1dVar = (p1d) d3b.requireNonNull(this.Q1.call(), "The boundary publisher supplied is null");
                        a aVar = new a(this);
                        this.S1.set(aVar);
                        oofVar.onSubscribe(this);
                        if (this.M1) {
                            return;
                        }
                        vofVar.request(Long.MAX_VALUE);
                        p1dVar.subscribe(aVar);
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        this.M1 = true;
                        vofVar.cancel();
                        ps4.error(th, oofVar);
                    }
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    this.M1 = true;
                    vofVar.cancel();
                    ps4.error(th2, oofVar);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            requested(j);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public boolean accept(oof<? super U> oofVar, U u) {
            this.K1.onNext((Object) u);
            return true;
        }
    }

    public px5(ww5<T> ww5Var, Callable<? extends p1d<B>> callable, Callable<U> callable2) {
        super(ww5Var);
        this.c = callable;
        this.d = callable2;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super U> oofVar) {
        this.b.subscribe((v76) new b(new vie(oofVar), this.d, this.c));
    }
}
