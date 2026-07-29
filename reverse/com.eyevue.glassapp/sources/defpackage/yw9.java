package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class yw9<T, U> extends b3<T, T> {
    public final nw9<U> b;

    public static final class a<T, U> extends AtomicReference<o84> implements yv9<T>, o84 {
        private static final long serialVersionUID = -2187421758664251153L;
        public final yv9<? super T> a;
        public final C0806a<U> b = new C0806a<>(this);

        /* JADX INFO: renamed from: yw9$a$a, reason: collision with other inner class name */
        public static final class C0806a<U> extends AtomicReference<o84> implements yv9<U> {
            private static final long serialVersionUID = -1266041316834525931L;
            public final a<?, U> a;

            public C0806a(a<?, U> parent) {
                this.a = parent;
            }

            @Override // defpackage.yv9
            public void onComplete() {
                this.a.a();
            }

            @Override // defpackage.yv9, defpackage.l1f
            public void onError(Throwable e) {
                this.a.b(e);
            }

            @Override // defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.setOnce(this, d);
            }

            @Override // defpackage.yv9
            public void onSuccess(Object value) {
                this.a.a();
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
            c94.dispose(this.b);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.yv9
        public void onComplete() {
            c94.dispose(this.b);
            c94 c94Var = c94.DISPOSED;
            if (getAndSet(c94Var) != c94Var) {
                this.a.onComplete();
            }
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            c94.dispose(this.b);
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
            c94.dispose(this.b);
            c94 c94Var = c94.DISPOSED;
            if (getAndSet(c94Var) != c94Var) {
                this.a.onSuccess(value);
            }
        }
    }

    public yw9(nw9<T> source, nw9<U> other) {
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
