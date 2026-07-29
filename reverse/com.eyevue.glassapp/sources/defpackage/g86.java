package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class g86<T, R> extends ww5<R> {
    public final ww5<T> b;
    public final fm6<? super T, ? extends o2f<? extends R>> c;
    public final boolean d;

    public static final class a<T, R> extends AtomicInteger implements v76<T>, vof {
        public static final C0372a<Object> L = new C0372a<>(null);
        private static final long serialVersionUID = -5402190102429853762L;
        public volatile boolean C;
        public volatile boolean F;
        public long H;
        public final oof<? super R> a;
        public final fm6<? super T, ? extends o2f<? extends R>> b;
        public final boolean c;
        public final nb0 d = new nb0();
        public final AtomicLong e = new AtomicLong();
        public final AtomicReference<C0372a<R>> f = new AtomicReference<>();
        public vof m;

        /* JADX INFO: renamed from: g86$a$a, reason: collision with other inner class name */
        public static final class C0372a<R> extends AtomicReference<p84> implements m1f<R> {
            private static final long serialVersionUID = 8042919737683345351L;
            public final a<?, R> a;
            public volatile R b;

            public C0372a(a<?, R> aVar) {
                this.a = aVar;
            }

            public void a() {
                d94.dispose(this);
            }

            @Override // defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                this.a.c(this, th);
            }

            @Override // defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this, p84Var);
            }

            @Override // defpackage.m1f
            public void onSuccess(R r) {
                this.b = r;
                this.a.b();
            }
        }

        public a(oof<? super R> oofVar, fm6<? super T, ? extends o2f<? extends R>> fm6Var, boolean z) {
            this.a = oofVar;
            this.b = fm6Var;
            this.c = z;
        }

        public void a() {
            AtomicReference<C0372a<R>> atomicReference = this.f;
            C0372a<Object> c0372a = L;
            C0372a<R> andSet = atomicReference.getAndSet((C0372a<R>) c0372a);
            if (andSet == null || andSet == c0372a) {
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
            AtomicReference<C0372a<R>> atomicReference = this.f;
            AtomicLong atomicLong = this.e;
            long j = this.H;
            int iAddAndGet = 1;
            while (!this.F) {
                if (nb0Var.get() != null && !this.c) {
                    oofVar.onError(nb0Var.terminate());
                    return;
                }
                boolean z = this.C;
                C0372a<R> c0372a = atomicReference.get();
                boolean z2 = c0372a == null;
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
                if (z2 || c0372a.b == null || j == atomicLong.get()) {
                    this.H = j;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    fra.a(atomicReference, c0372a, null);
                    oofVar.onNext(c0372a.b);
                    j++;
                }
            }
        }

        public void c(C0372a<R> c0372a, Throwable th) {
            if (!fra.a(this.f, c0372a, null) || !this.d.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (!this.c) {
                this.m.cancel();
                a();
            }
            b();
        }

        @Override // defpackage.vof
        public void cancel() {
            this.F = true;
            this.m.cancel();
            a();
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
            C0372a<R> c0372a;
            C0372a<R> c0372a2 = this.f.get();
            if (c0372a2 != null) {
                c0372a2.a();
            }
            try {
                o2f o2fVar = (o2f) d3b.requireNonNull(this.b.apply(t), "The mapper returned a null SingleSource");
                C0372a c0372a3 = new C0372a(this);
                do {
                    c0372a = this.f.get();
                    if (c0372a == L) {
                        return;
                    }
                } while (!fra.a(this.f, c0372a, c0372a3));
                o2fVar.subscribe(c0372a3);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.m.cancel();
                this.f.getAndSet((C0372a<R>) L);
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

    public g86(ww5<T> ww5Var, fm6<? super T, ? extends o2f<? extends R>> fm6Var, boolean z) {
        this.b = ww5Var;
        this.c = fm6Var;
        this.d = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c, this.d));
    }
}
