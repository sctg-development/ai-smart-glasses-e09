package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class lh2 extends he2 {
    public final zh2 a;
    public final e6e b;

    public static final class a extends AtomicReference<o84> implements mh2, o84, Runnable {
        private static final long serialVersionUID = 8571289934935992137L;
        public final mh2 a;
        public final e6e b;
        public Throwable c;

        public a(mh2 actual, e6e scheduler) {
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

        @Override // defpackage.mh2
        public void onComplete() {
            c94.replace(this, this.b.scheduleDirect(this));
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            this.c = e;
            c94.replace(this, this.b.scheduleDirect(this));
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.c;
            if (th == null) {
                this.a.onComplete();
            } else {
                this.c = null;
                this.a.onError(th);
            }
        }
    }

    public lh2(zh2 source, e6e scheduler) {
        this.a = source;
        this.b = scheduler;
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
