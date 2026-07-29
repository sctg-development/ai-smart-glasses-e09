package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class b86<T> extends he2 {
    public final vw5<T> a;
    public final im6<? super T, ? extends zh2> b;
    public final boolean c;

    public static final class a<T> implements u76<T>, o84 {
        public static final C0197a C = new C0197a(null);
        public final mh2 a;
        public final im6<? super T, ? extends zh2> b;
        public final boolean c;
        public final mb0 d = new mb0();
        public final AtomicReference<C0197a> e = new AtomicReference<>();
        public volatile boolean f;
        public vof m;

        /* JADX INFO: renamed from: b86$a$a, reason: collision with other inner class name */
        public static final class C0197a extends AtomicReference<o84> implements mh2 {
            private static final long serialVersionUID = -8003404460084760287L;
            public final a<?> a;

            public C0197a(a<?> parent) {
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
            AtomicReference<C0197a> atomicReference = this.e;
            C0197a c0197a = C;
            C0197a andSet = atomicReference.getAndSet(c0197a);
            if (andSet == null || andSet == c0197a) {
                return;
            }
            andSet.a();
        }

        public void b(C0197a sender) {
            if (fra.a(this.e, sender, null) && this.f) {
                this.d.tryTerminateConsumer(this.a);
            }
        }

        public void c(C0197a sender, Throwable error) {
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
                    this.m.cancel();
                    a();
                    this.d.tryTerminateConsumer(this.a);
                }
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            this.m.cancel();
            a();
            this.d.tryTerminateAndReport();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.e.get() == C;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.f = true;
            if (this.e.get() == null) {
                this.d.tryTerminateConsumer(this.a);
            }
        }

        @Override // defpackage.oof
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

        @Override // defpackage.oof
        public void onNext(T t) {
            C0197a c0197a;
            try {
                zh2 zh2VarApply = this.b.apply(t);
                Objects.requireNonNull(zh2VarApply, "The mapper returned a null CompletableSource");
                zh2 zh2Var = zh2VarApply;
                C0197a c0197a2 = new C0197a(this);
                do {
                    c0197a = this.e.get();
                    if (c0197a == C) {
                        return;
                    }
                } while (!fra.a(this.e, c0197a, c0197a2));
                if (c0197a != null) {
                    c0197a.a();
                }
                zh2Var.subscribe(c0197a2);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.m.cancel();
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
    }

    public b86(vw5<T> source, im6<? super T, ? extends zh2> mapper, boolean delayErrors) {
        this.a = source;
        this.b = mapper;
        this.c = delayErrors;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        this.a.subscribe((u76) new a(observer, this.b, this.c));
    }
}
