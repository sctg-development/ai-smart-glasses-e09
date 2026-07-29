package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class k1f<T> extends oxe<T> {
    public final n2f<T> a;
    public final e6e b;

    public static final class a<T> extends AtomicReference<o84> implements l1f<T>, o84, Runnable {
        private static final long serialVersionUID = 3528003840217436037L;
        public final l1f<? super T> a;
        public final e6e b;
        public T c;
        public Throwable d;

        public a(l1f<? super T> actual, e6e scheduler) {
            this.a = actual;
            this.b = scheduler;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.d = e;
            c94.replace(this, this.b.scheduleDirect(this));
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            this.c = value;
            c94.replace(this, this.b.scheduleDirect(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.d;
            if (th != null) {
                this.a.onError(th);
            } else {
                this.a.onSuccess(this.c);
            }
        }
    }

    public k1f(n2f<T> source, e6e scheduler) {
        this.a = source;
        this.b = scheduler;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
