package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class hx9 extends fr9<Long> {
    public final long a;
    public final TimeUnit b;
    public final e6e c;

    public static final class a extends AtomicReference<o84> implements o84, Runnable {
        private static final long serialVersionUID = 2875964065294031672L;
        public final yv9<? super Long> a;

        public a(final yv9<? super Long> downstream) {
            this.a = downstream;
        }

        public void a(o84 d) {
            c94.replace(this, d);
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onSuccess(0L);
        }
    }

    public hx9(long delay, TimeUnit unit, e6e scheduler) {
        this.a = delay;
        this.b = unit;
        this.c = scheduler;
    }

    @Override // defpackage.fr9
    public void subscribeActual(final yv9<? super Long> observer) {
        a aVar = new a(observer);
        observer.onSubscribe(aVar);
        aVar.a(this.c.scheduleDirect(aVar, this.a, this.b));
    }
}
