package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class h86<T, R> extends vw5<R> {
    public final vw5<T> b;
    public final im6<? super T, ? extends n2f<? extends R>> c;
    public final boolean d;

    public static final class a<T, R> extends AtomicInteger implements u76<T>, vof {
        public static final C0392a<Object> L = new C0392a<>(null);
        private static final long serialVersionUID = -5402190102429853762L;
        public volatile boolean C;
        public volatile boolean F;
        public long H;
        public final oof<? super R> a;
        public final im6<? super T, ? extends n2f<? extends R>> b;
        public final boolean c;
        public final mb0 d = new mb0();
        public final AtomicLong e = new AtomicLong();
        public final AtomicReference<C0392a<R>> f = new AtomicReference<>();
        public vof m;

        /* JADX INFO: renamed from: h86$a$a, reason: collision with other inner class name */
        public static final class C0392a<R> extends AtomicReference<o84> implements l1f<R> {
            private static final long serialVersionUID = 8042919737683345351L;
            public final a<?, R> a;
            public volatile R b;

            public C0392a(a<?, R> parent) {
                this.a = parent;
            }

            public void a() {
                c94.dispose(this);
            }

            @Override // defpackage.l1f
            public void onError(Throwable e) {
                this.a.c(this, e);
            }

            @Override // defpackage.l1f
            public void onSubscribe(o84 d) {
                c94.setOnce(this, d);
            }

            @Override // defpackage.l1f
            public void onSuccess(R t) {
                this.b = t;
                this.a.b();
            }
        }

        public a(oof<? super R> downstream, im6<? super T, ? extends n2f<? extends R>> mapper, boolean delayErrors) {
            this.a = downstream;
            this.b = mapper;
            this.c = delayErrors;
        }

        public void a() {
            AtomicReference<C0392a<R>> atomicReference = this.f;
            C0392a<Object> c0392a = L;
            C0392a<R> andSet = atomicReference.getAndSet((C0392a<R>) c0392a);
            if (andSet == null || andSet == c0392a) {
                return;
            }
            andSet.a();
        }

        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super R> oofVar = this.a;
            mb0 mb0Var = this.d;
            AtomicReference<C0392a<R>> atomicReference = this.f;
            AtomicLong atomicLong = this.e;
            long j = this.H;
            int iAddAndGet = 1;
            while (!this.F) {
                if (mb0Var.get() != null && !this.c) {
                    mb0Var.tryTerminateConsumer(oofVar);
                    return;
                }
                boolean z = this.C;
                C0392a<R> c0392a = atomicReference.get();
                boolean z2 = c0392a == null;
                if (z && z2) {
                    mb0Var.tryTerminateConsumer(oofVar);
                    return;
                }
                if (z2 || c0392a.b == null || j == atomicLong.get()) {
                    this.H = j;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    fra.a(atomicReference, c0392a, null);
                    oofVar.onNext(c0392a.b);
                    j++;
                }
            }
        }

        public void c(C0392a<R> sender, Throwable ex) {
            if (!fra.a(this.f, sender, null)) {
                dxd.onError(ex);
            } else if (this.d.tryAddThrowableOrReport(ex)) {
                if (!this.c) {
                    this.m.cancel();
                    a();
                }
                b();
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.F = true;
            this.m.cancel();
            a();
            this.d.tryTerminateAndReport();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.C = true;
            b();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.d.tryAddThrowableOrReport(t)) {
                if (!this.c) {
                    a();
                }
                this.C = true;
                b();
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            C0392a<R> c0392a;
            C0392a<R> c0392a2 = this.f.get();
            if (c0392a2 != null) {
                c0392a2.a();
            }
            try {
                n2f<? extends R> n2fVarApply = this.b.apply(t);
                Objects.requireNonNull(n2fVarApply, "The mapper returned a null SingleSource");
                n2f<? extends R> n2fVar = n2fVarApply;
                C0392a c0392a3 = new C0392a(this);
                do {
                    c0392a = this.f.get();
                    if (c0392a == L) {
                        return;
                    }
                } while (!fra.a(this.f, c0392a, c0392a3));
                n2fVar.subscribe(c0392a3);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.m.cancel();
                this.f.getAndSet((C0392a<R>) L);
                onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.m, s)) {
                this.m = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            wm0.add(this.e, n);
            b();
        }
    }

    public h86(vw5<T> source, im6<? super T, ? extends n2f<? extends R>> mapper, boolean delayErrors) {
        this.b = source;
        this.c = mapper;
        this.d = delayErrors;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        this.b.subscribe((u76) new a(s, this.c, this.d));
    }
}
