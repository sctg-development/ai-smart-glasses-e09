package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class gx9 extends gr9<Long> {
    public final long a;
    public final TimeUnit b;
    public final d6e c;

    public static final class a extends AtomicReference<p84> implements p84, Runnable {
        private static final long serialVersionUID = 2875964065294031672L;
        public final zv9<? super Long> a;

        public a(zv9<? super Long> zv9Var) {
            this.a = zv9Var;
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

    public gx9(long j, TimeUnit timeUnit, d6e d6eVar) {
        this.a = j;
        this.b = timeUnit;
        this.c = d6eVar;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super Long> zv9Var) {
        a aVar = new a(zv9Var);
        zv9Var.onSubscribe(aVar);
        aVar.a(this.c.scheduleDirect(aVar, this.a, this.b));
    }
}
