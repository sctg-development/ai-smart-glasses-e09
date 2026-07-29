package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ax9<T, U> extends b3<T, T> {
    public final p1d<U> b;

    public static final class a<T, U> extends AtomicReference<o84> implements yv9<T>, o84 {
        private static final long serialVersionUID = -2187421758664251153L;
        public final yv9<? super T> a;
        public final C0195a<U> b = new C0195a<>(this);

        /* JADX INFO: renamed from: ax9$a$a, reason: collision with other inner class name */
        public static final class C0195a<U> extends AtomicReference<vof> implements u76<U> {
            private static final long serialVersionUID = -1266041316834525931L;
            public final a<?, U> a;

            public C0195a(a<?, U> parent) {
                this.a = parent;
            }

            @Override // defpackage.oof
            public void onComplete() {
                this.a.a();
            }

            @Override // defpackage.oof
            public void onError(Throwable e) {
                this.a.b(e);
            }

            @Override // defpackage.oof
            public void onNext(Object value) {
                bpf.cancel(this);
                this.a.a();
            }

            @Override // defpackage.u76, defpackage.oof
            public void onSubscribe(vof s) {
                bpf.setOnce(this, s, Long.MAX_VALUE);
            }
        }

        public a(yv9<? super T> downstream) {
            this.a = downstream;
        }

        public void a() {
            if (c94.dispose(this)) {
                this.a.onComplete();
            }
        }

        public void b(Throwable e) {
            if (c94.dispose(this)) {
                this.a.onError(e);
            } else {
                dxd.onError(e);
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
            bpf.cancel(this.b);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.yv9
        public void onComplete() {
            bpf.cancel(this.b);
            c94 c94Var = c94.DISPOSED;
            if (getAndSet(c94Var) != c94Var) {
                this.a.onComplete();
            }
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            bpf.cancel(this.b);
            c94 c94Var = c94.DISPOSED;
            if (getAndSet(c94Var) != c94Var) {
                this.a.onError(e);
            } else {
                dxd.onError(e);
            }
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            bpf.cancel(this.b);
            c94 c94Var = c94.DISPOSED;
            if (getAndSet(c94Var) != c94Var) {
                this.a.onSuccess(value);
            }
        }
    }

    public ax9(nw9<T> source, p1d<U> other) {
        super(source);
        this.b = other;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        a aVar = new a(observer);
        observer.onSubscribe(aVar);
        this.b.subscribe(aVar.b);
        this.a.subscribe(aVar);
    }
}
