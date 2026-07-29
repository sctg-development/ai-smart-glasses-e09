package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class if2 extends ie2 {
    public final ai2 a;
    public final long b;
    public final TimeUnit c;
    public final d6e d;
    public final boolean e;

    public static final class a extends AtomicReference<p84> implements nh2, Runnable, p84 {
        private static final long serialVersionUID = 465972761105851022L;
        public final nh2 a;
        public final long b;
        public final TimeUnit c;
        public final d6e d;
        public final boolean e;
        public Throwable f;

        public a(nh2 nh2Var, long j, TimeUnit timeUnit, d6e d6eVar, boolean z) {
            this.a = nh2Var;
            this.b = j;
            this.c = timeUnit;
            this.d = d6eVar;
            this.e = z;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.nh2
        public void onComplete() {
            d94.replace(this, this.d.scheduleDirect(this, this.b, this.c));
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            this.f = th;
            d94.replace(this, this.d.scheduleDirect(this, this.e ? this.b : 0L, this.c));
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this, p84Var)) {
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

    public if2(ai2 ai2Var, long j, TimeUnit timeUnit, d6e d6eVar, boolean z) {
        this.a = ai2Var;
        this.b = j;
        this.c = timeUnit;
        this.d = d6eVar;
        this.e = z;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe(new a(nh2Var, this.b, this.c, this.d, this.e));
    }
}
