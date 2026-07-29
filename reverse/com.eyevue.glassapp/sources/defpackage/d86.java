package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class d86<T, R> extends ww5<R> {
    public final ww5<T> b;
    public final fm6<? super T, ? extends ow9<? extends R>> c;
    public final boolean d;

    public static final class a<T, R> extends AtomicInteger implements v76<T>, vof {
        public static final C0316a<Object> L = new C0316a<>(null);
        private static final long serialVersionUID = -5402190102429853762L;
        public volatile boolean C;
        public volatile boolean F;
        public long H;
        public final oof<? super R> a;
        public final fm6<? super T, ? extends ow9<? extends R>> b;
        public final boolean c;
        public final nb0 d = new nb0();
        public final AtomicLong e = new AtomicLong();
        public final AtomicReference<C0316a<R>> f = new AtomicReference<>();
        public vof m;

        /* JADX INFO: renamed from: d86$a$a, reason: collision with other inner class name */
        public static final class C0316a<R> extends AtomicReference<p84> implements zv9<R> {
            private static final long serialVersionUID = 8042919737683345351L;
            public final a<?, R> a;
            public volatile R b;

            public C0316a(a<?, R> aVar) {
                this.a = aVar;
            }

            public void a() {
                d94.dispose(this);
            }

            @Override // defpackage.zv9, defpackage.nh2
            public void onComplete() {
                this.a.c(this);
            }

            @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                this.a.d(this, th);
            }

            @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this, p84Var);
            }

            @Override // defpackage.zv9, defpackage.m1f
            public void onSuccess(R r) {
                this.b = r;
                this.a.b();
            }
        }

        public a(oof<? super R> oofVar, fm6<? super T, ? extends ow9<? extends R>> fm6Var, boolean z) {
            this.a = oofVar;
            this.b = fm6Var;
            this.c = z;
        }

        public void a() {
            AtomicReference<C0316a<R>> atomicReference = this.f;
            C0316a<Object> c0316a = L;
            C0316a<R> andSet = atomicReference.getAndSet((C0316a<R>) c0316a);
            if (andSet == null || andSet == c0316a) {
                return;
            }
            andSet.a();
        }

        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super R> oofVar = this.a;
            nb0 nb0Var = this.d;
            AtomicReference<C0316a<R>> atomicReference = this.f;
            AtomicLong atomicLong = this.e;
            long j = this.H;
            int iAddAndGet = 1;
            while (!this.F) {
                if (nb0Var.get() != null && !this.c) {
                    oofVar.onError(nb0Var.terminate());
                    return;
                }
                boolean z = this.C;
                C0316a<R> c0316a = atomicReference.get();
                boolean z2 = c0316a == null;
                if (z && z2) {
                    Throwable thTerminate = nb0Var.terminate();
                    if (thTerminate != null) {
                        oofVar.onError(thTerminate);
                        return;
                    } else {
                        oofVar.onComplete();
                        return;
                    }
                }
                if (z2 || c0316a.b == null || j == atomicLong.get()) {
                    this.H = j;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    fra.a(atomicReference, c0316a, null);
                    oofVar.onNext(c0316a.b);
                    j++;
                }
            }
        }

        public void c(C0316a<R> c0316a) {
            if (fra.a(this.f, c0316a, null)) {
                b();
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.F = true;
            this.m.cancel();
            a();
        }

        public void d(C0316a<R> c0316a, Throwable th) {
            if (!fra.a(this.f, c0316a, null) || !this.d.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (!this.c) {
                this.m.cancel();
                a();
            }
            b();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.C = true;
            b();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (!this.d.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (!this.c) {
                a();
            }
            this.C = true;
            b();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            C0316a<R> c0316a;
            C0316a<R> c0316a2 = this.f.get();
            if (c0316a2 != null) {
                c0316a2.a();
            }
            try {
                ow9 ow9Var = (ow9) d3b.requireNonNull(this.b.apply(t), "The mapper returned a null MaybeSource");
                C0316a c0316a3 = new C0316a(this);
                do {
                    c0316a = this.f.get();
                    if (c0316a == L) {
                        return;
                    }
                } while (!fra.a(this.f, c0316a, c0316a3));
                ow9Var.subscribe(c0316a3);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.m.cancel();
                this.f.getAndSet((C0316a<R>) L);
                onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.m, vofVar)) {
                this.m = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            xm0.add(this.e, j);
            b();
        }
    }

    public d86(ww5<T> ww5Var, fm6<? super T, ? extends ow9<? extends R>> fm6Var, boolean z) {
        this.b = ww5Var;
        this.c = fm6Var;
        this.d = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c, this.d));
    }
}
