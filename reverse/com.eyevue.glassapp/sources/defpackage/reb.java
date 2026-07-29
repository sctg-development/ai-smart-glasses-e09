package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class reb<T, R> extends c4b<R> {
    public final c4b<T> a;
    public final im6<? super T, ? extends n2f<? extends R>> b;
    public final boolean c;

    public static final class a<T, R> extends AtomicInteger implements wgb<T>, o84 {
        public static final C0628a<Object> F = new C0628a<>(null);
        private static final long serialVersionUID = -5402190102429853762L;
        public volatile boolean C;
        public final wgb<? super R> a;
        public final im6<? super T, ? extends n2f<? extends R>> b;
        public final boolean c;
        public final mb0 d = new mb0();
        public final AtomicReference<C0628a<R>> e = new AtomicReference<>();
        public o84 f;
        public volatile boolean m;

        /* JADX INFO: renamed from: reb$a$a, reason: collision with other inner class name */
        public static final class C0628a<R> extends AtomicReference<o84> implements l1f<R> {
            private static final long serialVersionUID = 8042919737683345351L;
            public final a<?, R> a;
            public volatile R b;

            public C0628a(a<?, R> parent) {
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

        public a(wgb<? super R> downstream, im6<? super T, ? extends n2f<? extends R>> mapper, boolean delayErrors) {
            this.a = downstream;
            this.b = mapper;
            this.c = delayErrors;
        }

        public void a() {
            AtomicReference<C0628a<R>> atomicReference = this.e;
            C0628a<Object> c0628a = F;
            C0628a<R> andSet = atomicReference.getAndSet((C0628a<R>) c0628a);
            if (andSet == null || andSet == c0628a) {
                return;
            }
            andSet.a();
        }

        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            wgb<? super R> wgbVar = this.a;
            mb0 mb0Var = this.d;
            AtomicReference<C0628a<R>> atomicReference = this.e;
            int iAddAndGet = 1;
            while (!this.C) {
                if (mb0Var.get() != null && !this.c) {
                    mb0Var.tryTerminateConsumer(wgbVar);
                    return;
                }
                boolean z = this.m;
                C0628a<R> c0628a = atomicReference.get();
                boolean z2 = c0628a == null;
                if (z && z2) {
                    mb0Var.tryTerminateConsumer(wgbVar);
                    return;
                } else if (z2 || c0628a.b == null) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    fra.a(atomicReference, c0628a, null);
                    wgbVar.onNext(c0628a.b);
                }
            }
        }

        public void c(C0628a<R> sender, Throwable ex) {
            if (!fra.a(this.e, sender, null)) {
                dxd.onError(ex);
            } else if (this.d.tryAddThrowableOrReport(ex)) {
                if (!this.c) {
                    this.f.dispose();
                    a();
                }
                b();
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            this.C = true;
            this.f.dispose();
            a();
            this.d.tryTerminateAndReport();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.C;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.m = true;
            b();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.d.tryAddThrowableOrReport(t)) {
                if (!this.c) {
                    a();
                }
                this.m = true;
                b();
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            C0628a<R> c0628a;
            C0628a<R> c0628a2 = this.e.get();
            if (c0628a2 != null) {
                c0628a2.a();
            }
            try {
                n2f<? extends R> n2fVarApply = this.b.apply(t);
                Objects.requireNonNull(n2fVarApply, "The mapper returned a null SingleSource");
                n2f<? extends R> n2fVar = n2fVarApply;
                C0628a c0628a3 = new C0628a(this);
                do {
                    c0628a = this.e.get();
                    if (c0628a == F) {
                        return;
                    }
                } while (!fra.a(this.e, c0628a, c0628a3));
                n2fVar.subscribe(c0628a3);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.f.dispose();
                this.e.getAndSet((C0628a<R>) F);
                onError(th);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.f, d)) {
                this.f = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public reb(c4b<T> source, im6<? super T, ? extends n2f<? extends R>> mapper, boolean delayErrors) {
        this.a = source;
        this.b = mapper;
        this.c = delayErrors;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> observer) {
        if (x3e.c(this.a, this.b, observer)) {
            return;
        }
        this.a.subscribe(new a(observer, this.b, this.c));
    }
}
