package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ww9<T> extends oxe<T> implements r47<T> {
    public final nw9<T> a;
    public final n2f<? extends T> b;

    public static final class a<T> extends AtomicReference<o84> implements yv9<T>, o84 {
        private static final long serialVersionUID = 4603919676453758899L;
        public final l1f<? super T> a;
        public final n2f<? extends T> b;

        /* JADX INFO: renamed from: ww9$a$a, reason: collision with other inner class name */
        public static final class C0765a<T> implements l1f<T> {
            public final l1f<? super T> a;
            public final AtomicReference<o84> b;

            public C0765a(l1f<? super T> actual, AtomicReference<o84> parent) {
                this.a = actual;
                this.b = parent;
            }

            @Override // defpackage.l1f
            public void onError(Throwable e) {
                this.a.onError(e);
            }

            @Override // defpackage.l1f
            public void onSubscribe(o84 d) {
                c94.setOnce(this.b, d);
            }

            @Override // defpackage.l1f
            public void onSuccess(T value) {
                this.a.onSuccess(value);
            }
        }

        public a(l1f<? super T> actual, n2f<? extends T> other) {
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
            this.b.subscribe(new C0765a(this.a, this));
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

    public ww9(nw9<T> source, n2f<? extends T> other) {
        this.a = source;
        this.b = other;
    }

    @Override // defpackage.r47
    public nw9<T> source() {
        return this.a;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
