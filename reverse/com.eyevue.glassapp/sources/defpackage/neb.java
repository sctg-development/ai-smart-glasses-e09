package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class neb<T> extends he2 {
    public final c4b<T> a;
    public final im6<? super T, ? extends zh2> b;
    public final boolean c;

    public static final class a<T> implements wgb<T>, o84 {
        public static final C0560a C = new C0560a(null);
        public final mh2 a;
        public final im6<? super T, ? extends zh2> b;
        public final boolean c;
        public final mb0 d = new mb0();
        public final AtomicReference<C0560a> e = new AtomicReference<>();
        public volatile boolean f;
        public o84 m;

        /* JADX INFO: renamed from: neb$a$a, reason: collision with other inner class name */
        public static final class C0560a extends AtomicReference<o84> implements mh2 {
            private static final long serialVersionUID = -8003404460084760287L;
            public final a<?> a;

            public C0560a(a<?> parent) {
                this.a = parent;
            }

            public void a() {
                c94.dispose(this);
            }

            @Override // defpackage.mh2
            public void onComplete() {
                this.a.b(this);
            }

            @Override // defpackage.mh2
            public void onError(Throwable e) {
                this.a.c(this, e);
            }

            @Override // defpackage.mh2
            public void onSubscribe(o84 d) {
                c94.setOnce(this, d);
            }
        }

        public a(mh2 downstream, im6<? super T, ? extends zh2> mapper, boolean delayErrors) {
            this.a = downstream;
            this.b = mapper;
            this.c = delayErrors;
        }

        public void a() {
            AtomicReference<C0560a> atomicReference = this.e;
            C0560a c0560a = C;
            C0560a andSet = atomicReference.getAndSet(c0560a);
            if (andSet == null || andSet == c0560a) {
                return;
            }
            andSet.a();
        }

        public void b(C0560a sender) {
            if (fra.a(this.e, sender, null) && this.f) {
                this.d.tryTerminateConsumer(this.a);
            }
        }

        public void c(C0560a sender, Throwable error) {
            if (!fra.a(this.e, sender, null)) {
                dxd.onError(error);
                return;
            }
            if (this.d.tryAddThrowableOrReport(error)) {
                if (this.c) {
                    if (this.f) {
                        this.d.tryTerminateConsumer(this.a);
                    }
                } else {
                    this.m.dispose();
                    a();
                    this.d.tryTerminateConsumer(this.a);
                }
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            this.m.dispose();
            a();
            this.d.tryTerminateAndReport();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.e.get() == C;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.f = true;
            if (this.e.get() == null) {
                this.d.tryTerminateConsumer(this.a);
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.d.tryAddThrowableOrReport(t)) {
                if (this.c) {
                    onComplete();
                } else {
                    a();
                    this.d.tryTerminateConsumer(this.a);
                }
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            C0560a c0560a;
            try {
                zh2 zh2VarApply = this.b.apply(t);
                Objects.requireNonNull(zh2VarApply, "The mapper returned a null CompletableSource");
                zh2 zh2Var = zh2VarApply;
                C0560a c0560a2 = new C0560a(this);
                do {
                    c0560a = this.e.get();
                    if (c0560a == C) {
                        return;
                    }
                } while (!fra.a(this.e, c0560a, c0560a2));
                if (c0560a != null) {
                    c0560a.a();
                }
                zh2Var.subscribe(c0560a2);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.m.dispose();
                onError(th);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.m, d)) {
                this.m = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public neb(c4b<T> source, im6<? super T, ? extends zh2> mapper, boolean delayErrors) {
        this.a = source;
        this.b = mapper;
        this.c = delayErrors;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        if (x3e.a(this.a, this.b, observer)) {
            return;
        }
        this.a.subscribe(new a(observer, this.b, this.c));
    }
}
