package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class k96 extends vw5<Long> {
    public final e6e b;
    public final long c;
    public final TimeUnit d;

    public static final class a extends AtomicReference<o84> implements vof, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        public final oof<? super Long> a;
        public volatile boolean b;

        public a(oof<? super Long> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.vof
        public void cancel() {
            c94.dispose(this);
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                this.b = true;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() != c94.DISPOSED) {
                if (!this.b) {
                    lazySet(ur4.INSTANCE);
                    this.a.onError(new qfa("Can't deliver value due to lack of requests"));
                } else {
                    this.a.onNext(0L);
                    lazySet(ur4.INSTANCE);
                    this.a.onComplete();
                }
            }
        }

        public void setResource(o84 d) {
            c94.trySet(this, d);
        }
    }

    public k96(long delay, TimeUnit unit, e6e scheduler) {
        this.c = delay;
        this.d = unit;
        this.b = scheduler;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super Long> s) {
        a aVar = new a(s);
        s.onSubscribe(aVar);
        aVar.setResource(this.b.scheduleDirect(aVar, this.c, this.d));
    }
}
