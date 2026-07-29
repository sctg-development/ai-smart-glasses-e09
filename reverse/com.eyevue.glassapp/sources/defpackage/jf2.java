package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class jf2 extends he2 {
    public final zh2 a;
    public final long b;
    public final TimeUnit c;
    public final e6e d;
    public final boolean e;

    public static final class a extends AtomicReference<o84> implements mh2, Runnable, o84 {
        private static final long serialVersionUID = 465972761105851022L;
        public final mh2 a;
        public final long b;
        public final TimeUnit c;
        public final e6e d;
        public final boolean e;
        public Throwable f;

        public a(mh2 downstream, long delay, TimeUnit unit, e6e scheduler, boolean delayError) {
            this.a = downstream;
            this.b = delay;
            this.c = unit;
            this.d = scheduler;
            this.e = delayError;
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
            c94.replace(this, this.d.scheduleDirect(this, this.b, this.c));
        }

        @Override // defpackage.mh2
        public void onError(final Throwable e) {
            this.f = e;
            c94.replace(this, this.d.scheduleDirect(this, this.e ? this.b : 0L, this.c));
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f;
            this.f = null;
            if (th != null) {
                this.a.onError(th);
            } else {
                this.a.onComplete();
            }
        }
    }

    public jf2(zh2 source, long delay, TimeUnit unit, e6e scheduler, boolean delayError) {
        this.a = source;
        this.b = delay;
        this.c = unit;
        this.d = scheduler;
        this.e = delayError;
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 observer) {
        this.a.subscribe(new a(observer, this.b, this.c, this.d, this.e));
    }
}
