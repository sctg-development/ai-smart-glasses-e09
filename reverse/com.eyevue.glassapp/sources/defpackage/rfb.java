package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class rfb extends c4b<Long> {
    public final e6e a;
    public final long b;
    public final TimeUnit c;

    public static final class a extends AtomicReference<o84> implements o84, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        public final wgb<? super Long> a;

        public a(wgb<? super Long> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() == c94.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (isDisposed()) {
                return;
            }
            this.a.onNext(0L);
            lazySet(ur4.INSTANCE);
            this.a.onComplete();
        }

        public void setResource(o84 d) {
            c94.trySet(this, d);
        }
    }

    public rfb(long delay, TimeUnit unit, e6e scheduler) {
        this.b = delay;
        this.c = unit;
        this.a = scheduler;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super Long> observer) {
        a aVar = new a(observer);
        observer.onSubscribe(aVar);
        aVar.setResource(this.a.scheduleDirect(aVar, this.b, this.c));
    }
}
