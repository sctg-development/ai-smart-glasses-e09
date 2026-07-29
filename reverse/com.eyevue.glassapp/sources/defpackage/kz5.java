package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class kz5<T, U> extends n1<T, T> {
    public final fm6<? super T, ? extends p1d<U>> c;

    public static final class a<T, U> extends AtomicLong implements v76<T>, vof {
        private static final long serialVersionUID = 6725975399620862591L;
        public final oof<? super T> a;
        public final fm6<? super T, ? extends p1d<U>> b;
        public vof c;
        public final AtomicReference<p84> d = new AtomicReference<>();
        public volatile long e;
        public boolean f;

        /* JADX INFO: renamed from: kz5$a$a, reason: collision with other inner class name */
        public static final class C0481a<T, U> extends p94<U> {
            public final a<T, U> b;
            public final long c;
            public final T d;
            public boolean e;
            public final AtomicBoolean f = new AtomicBoolean();

            public C0481a(a<T, U> aVar, long j, T t) {
                this.b = aVar;
                this.c = j;
                this.d = t;
            }

            public void d() {
                if (this.f.compareAndSet(false, true)) {
                    this.b.a(this.c, this.d);
                }
            }

            @Override // defpackage.oof
            public void onComplete() {
                if (this.e) {
                    return;
                }
                this.e = true;
                d();
            }

            @Override // defpackage.oof
            public void onError(Throwable th) {
                if (this.e) {
                    exd.onError(th);
                } else {
                    this.e = true;
                    this.b.onError(th);
                }
            }

            @Override // defpackage.oof
            public void onNext(U u) {
                if (this.e) {
                    return;
                }
                this.e = true;
                a();
                d();
            }
        }

        public a(oof<? super T> oofVar, fm6<? super T, ? extends p1d<U>> fm6Var) {
            this.a = oofVar;
            this.b = fm6Var;
        }

        public void a(long j, T t) {
            if (j == this.e) {
                if (get() != 0) {
                    this.a.onNext(t);
                    xm0.produced(this, 1L);
                } else {
                    cancel();
                    this.a.onError(new rfa("Could not deliver value due to lack of requests"));
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
            d94.dispose(this.d);
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            p84 p84Var = this.d.get();
            if (d94.isDisposed(p84Var)) {
                return;
            }
            C0481a c0481a = (C0481a) p84Var;
            if (c0481a != null) {
                c0481a.d();
            }
            d94.dispose(this.d);
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            d94.dispose(this.d);
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.f) {
                return;
            }
            long j = this.e + 1;
            this.e = j;
            p84 p84Var = this.d.get();
            if (p84Var != null) {
                p84Var.dispose();
            }
            try {
                p1d p1dVar = (p1d) d3b.requireNonNull(this.b.apply(t), "The publisher supplied is null");
                C0481a c0481a = new C0481a(this, j, t);
                if (fra.a(this.d, p84Var, c0481a)) {
                    p1dVar.subscribe(c0481a);
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                cancel();
                this.a.onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this, j);
            }
        }
    }

    public kz5(ww5<T> ww5Var, fm6<? super T, ? extends p1d<U>> fm6Var) {
        super(ww5Var);
        this.c = fm6Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(new vie(oofVar), this.c));
    }
}
