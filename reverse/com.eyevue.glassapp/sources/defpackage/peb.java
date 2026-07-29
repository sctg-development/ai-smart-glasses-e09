package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class peb<T, R> extends c4b<R> {
    public final c4b<T> a;
    public final im6<? super T, ? extends nw9<? extends R>> b;
    public final boolean c;

    public static final class a<T, R> extends AtomicInteger implements wgb<T>, o84 {
        public static final C0595a<Object> F = new C0595a<>(null);
        private static final long serialVersionUID = -5402190102429853762L;
        public volatile boolean C;
        public final wgb<? super R> a;
        public final im6<? super T, ? extends nw9<? extends R>> b;
        public final boolean c;
        public final mb0 d = new mb0();
        public final AtomicReference<C0595a<R>> e = new AtomicReference<>();
        public o84 f;
        public volatile boolean m;

        /* JADX INFO: renamed from: peb$a$a, reason: collision with other inner class name */
        public static final class C0595a<R> extends AtomicReference<o84> implements yv9<R> {
            private static final long serialVersionUID = 8042919737683345351L;
            public final a<?, R> a;
            public volatile R b;

            public C0595a(a<?, R> parent) {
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

        public a(wgb<? super R> downstream, im6<? super T, ? extends nw9<? extends R>> mapper, boolean delayErrors) {
            this.a = downstream;
            this.b = mapper;
            this.c = delayErrors;
        }

        public void a() {
            AtomicReference<C0595a<R>> atomicReference = this.e;
            C0595a<Object> c0595a = F;
            C0595a<R> andSet = atomicReference.getAndSet((C0595a<R>) c0595a);
            if (andSet == null || andSet == c0595a) {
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
            AtomicReference<C0595a<R>> atomicReference = this.e;
            int iAddAndGet = 1;
            while (!this.C) {
                if (mb0Var.get() != null && !this.c) {
                    mb0Var.tryTerminateConsumer(wgbVar);
                    return;
                }
                boolean z = this.m;
                C0595a<R> c0595a = atomicReference.get();
                boolean z2 = c0595a == null;
                if (z && z2) {
                    mb0Var.tryTerminateConsumer(wgbVar);
                    return;
                } else if (z2 || c0595a.b == null) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    fra.a(atomicReference, c0595a, null);
                    wgbVar.onNext(c0595a.b);
                }
            }
        }

        public void c(C0595a<R> sender) {
            if (fra.a(this.e, sender, null)) {
                b();
            }
        }

        public void d(C0595a<R> sender, Throwable ex) {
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
            C0595a<R> c0595a;
            C0595a<R> c0595a2 = this.e.get();
            if (c0595a2 != null) {
                c0595a2.a();
            }
            try {
                nw9<? extends R> nw9VarApply = this.b.apply(t);
                Objects.requireNonNull(nw9VarApply, "The mapper returned a null MaybeSource");
                nw9<? extends R> nw9Var = nw9VarApply;
                C0595a c0595a3 = new C0595a(this);
                do {
                    c0595a = this.e.get();
                    if (c0595a == F) {
                        return;
                    }
                } while (!fra.a(this.e, c0595a, c0595a3));
                nw9Var.subscribe(c0595a3);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.f.dispose();
                this.e.getAndSet((C0595a<R>) F);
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

    public peb(c4b<T> source, im6<? super T, ? extends nw9<? extends R>> mapper, boolean delayErrors) {
        this.a = source;
        this.b = mapper;
        this.c = delayErrors;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> observer) {
        if (x3e.b(this.a, this.b, observer)) {
            return;
        }
        this.a.subscribe(new a(observer, this.b, this.c));
    }
}
