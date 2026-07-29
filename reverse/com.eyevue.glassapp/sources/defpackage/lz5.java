package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class lz5<T, U> extends m1<T, T> {
    public final im6<? super T, ? extends p1d<U>> c;

    public static final class a<T, U> extends AtomicLong implements u76<T>, vof {
        private static final long serialVersionUID = 6725975399620862591L;
        public final oof<? super T> a;
        public final im6<? super T, ? extends p1d<U>> b;
        public vof c;
        public final AtomicReference<o84> d = new AtomicReference<>();
        public volatile long e;
        public boolean f;

        /* JADX INFO: renamed from: lz5$a$a, reason: collision with other inner class name */
        public static final class C0515a<T, U> extends q94<U> {
            public final a<T, U> b;
            public final long c;
            public final T d;
            public boolean e;
            public final AtomicBoolean f = new AtomicBoolean();

            public C0515a(a<T, U> parent, long index, T value) {
                this.b = parent;
                this.c = index;
                this.d = value;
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
            public void onError(Throwable t) {
                if (this.e) {
                    dxd.onError(t);
                } else {
                    this.e = true;
                    this.b.onError(t);
                }
            }

            @Override // defpackage.oof
            public void onNext(U t) {
                if (this.e) {
                    return;
                }
                this.e = true;
                a();
                d();
            }
        }

        public a(oof<? super T> actual, im6<? super T, ? extends p1d<U>> debounceSelector) {
            this.a = actual;
            this.b = debounceSelector;
        }

        public void a(long idx, T value) {
            if (idx == this.e) {
                if (get() != 0) {
                    this.a.onNext(value);
                    wm0.produced(this, 1L);
                } else {
                    cancel();
                    this.a.onError(new qfa("Could not deliver value due to lack of requests"));
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
            c94.dispose(this.d);
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            o84 o84Var = this.d.get();
            if (c94.isDisposed(o84Var)) {
                return;
            }
            C0515a c0515a = (C0515a) o84Var;
            if (c0515a != null) {
                c0515a.d();
            }
            c94.dispose(this.d);
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            c94.dispose(this.d);
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.f) {
                return;
            }
            long j = this.e + 1;
            this.e = j;
            o84 o84Var = this.d.get();
            if (o84Var != null) {
                o84Var.dispose();
            }
            try {
                p1d<U> p1dVarApply = this.b.apply(t);
                Objects.requireNonNull(p1dVarApply, "The publisher supplied is null");
                p1d<U> p1dVar = p1dVarApply;
                C0515a c0515a = new C0515a(this, j, t);
                if (fra.a(this.d, o84Var, c0515a)) {
                    p1dVar.subscribe(c0515a);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                cancel();
                this.a.onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this, n);
            }
        }
    }

    public lz5(vw5<T> source, im6<? super T, ? extends p1d<U>> debounceSelector) {
        super(source);
        this.c = debounceSelector;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(new wie(s), this.c));
    }
}
