package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class uw9<T> extends b3<T, T> {
    public final nw9<? extends T> b;

    public static final class a<T> extends AtomicReference<o84> implements yv9<T>, o84 {
        private static final long serialVersionUID = -2223459372976438024L;
        public final yv9<? super T> a;
        public final nw9<? extends T> b;

        /* JADX INFO: renamed from: uw9$a$a, reason: collision with other inner class name */
        public static final class C0727a<T> implements yv9<T> {
            public final yv9<? super T> a;
            public final AtomicReference<o84> b;

            public C0727a(yv9<? super T> actual, AtomicReference<o84> parent) {
                this.a = actual;
                this.b = parent;
            }

            @Override // defpackage.yv9
            public void onComplete() {
                this.a.onComplete();
            }

            @Override // defpackage.yv9, defpackage.l1f
            public void onError(Throwable e) {
                this.a.onError(e);
            }

            @Override // defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.setOnce(this.b, d);
            }

            @Override // defpackage.yv9
            public void onSuccess(T value) {
                this.a.onSuccess(value);
            }
        }

        public a(yv9<? super T> actual, nw9<? extends T> other) {
            this.a = actual;
            this.b = other;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.yv9
        public void onComplete() {
            o84 o84Var = get();
            if (o84Var == c94.DISPOSED || !compareAndSet(o84Var, null)) {
                return;
            }
            this.b.subscribe(new C0727a(this.a, this));
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.a.onSuccess(value);
        }
    }

    public uw9(nw9<T> source, nw9<? extends T> other) {
        super(source);
        this.b = other;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
