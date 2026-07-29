package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class h3f<T> extends oxe<T> {
    public final n2f<T> a;
    public final e6e b;

    public static final class a<T> extends AtomicReference<o84> implements l1f<T>, o84, Runnable {
        private static final long serialVersionUID = 3256698449646456986L;
        public final l1f<? super T> a;
        public final e6e b;
        public o84 c;

        public a(l1f<? super T> actual, e6e scheduler) {
            this.a = actual;
            this.b = scheduler;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94 c94Var = c94.DISPOSED;
            o84 andSet = getAndSet(c94Var);
            if (andSet != c94Var) {
                this.c = andSet;
                this.b.scheduleDirect(this);
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            this.a.onSuccess(value);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.dispose();
        }
    }

    public h3f(n2f<T> source, e6e scheduler) {
        this.a = source;
        this.b = scheduler;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
