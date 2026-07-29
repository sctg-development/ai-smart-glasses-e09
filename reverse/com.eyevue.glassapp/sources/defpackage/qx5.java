package defpackage;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class qx5<T, U extends Collection<? super T>, B> extends n1<T, U> {
    public final p1d<B> c;
    public final Callable<U> d;

    public static final class a<T, U extends Collection<? super T>, B> extends p94<B> {
        public final b<T, U, B> b;

        public a(b<T, U, B> bVar) {
            this.b = bVar;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.b.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.b.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(B b) {
            this.b.c();
        }
    }

    public static final class b<T, U extends Collection<? super T>, B> extends s4d<T, U, U> implements v76<T>, vof, p84 {
        public final Callable<U> P1;
        public final p1d<B> Q1;
        public vof R1;
        public p84 S1;
        public U T1;

        public b(oof<? super U> oofVar, Callable<U> callable, p1d<B> p1dVar) {
            super(oofVar, new cla());
            this.P1 = callable;
            this.Q1 = p1dVar;
        }

        @Override // defpackage.s4d, defpackage.m4d
        public /* bridge */ /* synthetic */ boolean accept(oof oofVar, Object obj) {
            return accept((oof<? super Collection>) oofVar, (Collection) obj);
        }

        public void c() {
            try {
                U u = (U) d3b.requireNonNull(this.P1.call(), "The buffer supplied is null");
                synchronized (this) {
                    try {
                        U u2 = this.T1;
                        if (u2 == null) {
                            return;
                        }
                        this.T1 = u;
                        a(u2, false, this);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                cancel();
                this.K1.onError(th2);
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.M1) {
                return;
            }
            this.M1 = true;
            this.S1.dispose();
            this.R1.cancel();
            if (enter()) {
                this.L1.clear();
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            cancel();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.M1;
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
                try {
                    this.T1 = (U) d3b.requireNonNull(this.P1.call(), "The buffer supplied is null");
                    a aVar = new a(this);
                    this.S1 = aVar;
                    this.K1.onSubscribe(this);
                    if (this.M1) {
                        return;
                    }
                    vofVar.request(Long.MAX_VALUE);
                    this.Q1.subscribe(aVar);
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    this.M1 = true;
                    vofVar.cancel();
                    ps4.error(th, this.K1);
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

    public qx5(ww5<T> ww5Var, p1d<B> p1dVar, Callable<U> callable) {
        super(ww5Var);
        this.c = p1dVar;
        this.d = callable;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super U> oofVar) {
        this.b.subscribe((v76) new b(new vie(oofVar), this.d, this.c));
    }
}
