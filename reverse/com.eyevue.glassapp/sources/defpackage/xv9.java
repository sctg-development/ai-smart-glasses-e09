package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class xv9<T> extends b3<T, T> {
    public final e6e b;

    public static final class a<T> extends AtomicReference<o84> implements yv9<T>, o84, Runnable {
        private static final long serialVersionUID = 8571289934935992137L;
        public final yv9<? super T> a;
        public final e6e b;
        public T c;
        public Throwable d;

        public a(yv9<? super T> actual, e6e scheduler) {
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

        @Override // defpackage.yv9
        public void onComplete() {
            c94.replace(this, this.b.scheduleDirect(this));
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.d = e;
            c94.replace(this, this.b.scheduleDirect(this));
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.c = value;
            c94.replace(this, this.b.scheduleDirect(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.d;
            if (th != null) {
                this.d = null;
                this.a.onError(th);
                return;
            }
            T t = this.c;
            if (t == null) {
                this.a.onComplete();
            } else {
                this.c = null;
                this.a.onSuccess(t);
            }
        }
    }

    public xv9(nw9<T> source, e6e scheduler) {
        super(source);
        this.b = scheduler;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
