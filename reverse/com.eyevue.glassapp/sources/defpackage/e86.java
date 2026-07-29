package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class e86<T, R> extends vw5<R> {
    public final vw5<T> b;
    public final im6<? super T, ? extends nw9<? extends R>> c;
    public final boolean d;

    public static final class a<T, R> extends AtomicInteger implements u76<T>, vof {
        public static final C0331a<Object> L = new C0331a<>(null);
        private static final long serialVersionUID = -5402190102429853762L;
        public volatile boolean C;
        public volatile boolean F;
        public long H;
        public final oof<? super R> a;
        public final im6<? super T, ? extends nw9<? extends R>> b;
        public final boolean c;
        public final mb0 d = new mb0();
        public final AtomicLong e = new AtomicLong();
        public final AtomicReference<C0331a<R>> f = new AtomicReference<>();
        public vof m;

        /* JADX INFO: renamed from: e86$a$a, reason: collision with other inner class name */
        public static final class C0331a<R> extends AtomicReference<o84> implements yv9<R> {
            private static final long serialVersionUID = 8042919737683345351L;
            public final a<?, R> a;
            public volatile R b;

            public C0331a(a<?, R> parent) {
                this.a = parent;
            }

            public void a() {
                c94.dispose(this);
            }

            @Override // defpackage.yv9
            public void onComplete() {
                this.a.c(this);
            }

            @Override // defpackage.yv9, defpackage.l1f
            public void onError(Throwable e) {
                this.a.d(this, e);
            }

            @Override // defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.setOnce(this, d);
            }

            @Override // defpackage.yv9
            public void onSuccess(R t) {
                this.b = t;
                this.a.b();
            }
        }

        public a(oof<? super R> downstream, im6<? super T, ? extends nw9<? extends R>> mapper, boolean delayErrors) {
            this.a = downstream;
            this.b = mapper;
            this.c = delayErrors;
        }

        public void a() {
            AtomicReference<C0331a<R>> atomicReference = this.f;
            C0331a<Object> c0331a = L;
            C0331a<R> andSet = atomicReference.getAndSet((C0331a<R>) c0331a);
            if (andSet == null || andSet == c0331a) {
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
            AtomicReference<C0331a<R>> atomicReference = this.f;
            AtomicLong atomicLong = this.e;
            long j = this.H;
            int iAddAndGet = 1;
            while (!this.F) {
                if (mb0Var.get() != null && !this.c) {
                    mb0Var.tryTerminateConsumer(oofVar);
                    return;
                }
                boolean z = this.C;
                C0331a<R> c0331a = atomicReference.get();
                boolean z2 = c0331a == null;
                if (z && z2) {
                    mb0Var.tryTerminateConsumer(oofVar);
                    return;
                }
                if (z2 || c0331a.b == null || j == atomicLong.get()) {
                    this.H = j;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    fra.a(atomicReference, c0331a, null);
                    oofVar.onNext(c0331a.b);
                    j++;
                }
            }
        }

        public void c(C0331a<R> sender) {
            if (fra.a(this.f, sender, null)) {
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

        public void d(C0331a<R> sender, Throwable ex) {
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
            C0331a<R> c0331a;
            C0331a<R> c0331a2 = this.f.get();
            if (c0331a2 != null) {
                c0331a2.a();
            }
            try {
                nw9<? extends R> nw9VarApply = this.b.apply(t);
                Objects.requireNonNull(nw9VarApply, "The mapper returned a null MaybeSource");
                nw9<? extends R> nw9Var = nw9VarApply;
                C0331a c0331a3 = new C0331a(this);
                do {
                    c0331a = this.f.get();
                    if (c0331a == L) {
                        return;
                    }
                } while (!fra.a(this.f, c0331a, c0331a3));
                nw9Var.subscribe(c0331a3);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.m.cancel();
                this.f.getAndSet((C0331a<R>) L);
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

    public e86(vw5<T> source, im6<? super T, ? extends nw9<? extends R>> mapper, boolean delayErrors) {
        this.b = source;
        this.c = mapper;
        this.d = delayErrors;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        this.b.subscribe((u76) new a(s, this.c, this.d));
    }
}
