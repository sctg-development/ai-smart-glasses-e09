package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class vx9<T> extends b3<T, T> {
    public final e6e b;

    public static final class a<T> extends AtomicReference<o84> implements yv9<T>, o84, Runnable {
        private static final long serialVersionUID = 3256698449646456986L;
        public final yv9<? super T> a;
        public final e6e b;
        public o84 c;

        public a(yv9<? super T> actual, e6e scheduler) {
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
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.a.onSuccess(value);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.dispose();
        }
    }

    public vx9(nw9<T> source, e6e scheduler) {
        super(source);
        this.b = scheduler;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
