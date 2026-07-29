package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class y2f extends pxe<Long> {
    public final long a;
    public final TimeUnit b;
    public final d6e c;

    public static final class a extends AtomicReference<p84> implements p84, Runnable {
        private static final long serialVersionUID = 8465401857522493082L;
        public final m1f<? super Long> a;

        public a(m1f<? super Long> m1fVar) {
            this.a = m1fVar;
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
            this.a.onSuccess(0L);
        }
    }

    public y2f(long j, TimeUnit timeUnit, d6e d6eVar) {
        this.a = j;
        this.b = timeUnit;
        this.c = d6eVar;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super Long> m1fVar) {
        a aVar = new a(m1fVar);
        m1fVar.onSubscribe(aVar);
        aVar.a(this.c.scheduleDirect(aVar, this.a, this.b));
    }
}
