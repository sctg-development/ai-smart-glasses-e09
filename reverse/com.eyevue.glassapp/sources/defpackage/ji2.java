package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ji2 extends ie2 {
    public final long a;
    public final TimeUnit b;
    public final d6e c;

    public static final class a extends AtomicReference<p84> implements p84, Runnable {
        private static final long serialVersionUID = 3167244060586201109L;
        public final nh2 a;

        public a(nh2 nh2Var) {
            this.a = nh2Var;
        }

        public void a(p84 p84Var) {
            d94.replace(this, p84Var);
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onComplete();
        }
    }

    public ji2(long j, TimeUnit timeUnit, d6e d6eVar) {
        this.a = j;
        this.b = timeUnit;
        this.c = d6eVar;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        a aVar = new a(nh2Var);
        nh2Var.onSubscribe(aVar);
        aVar.a(this.c.scheduleDirect(aVar, this.a, this.b));
    }
}
