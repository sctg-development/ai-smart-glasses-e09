package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class j96 extends ww5<Long> {
    public final d6e b;
    public final long c;
    public final TimeUnit d;

    public static final class a extends AtomicReference<p84> implements vof, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        public final oof<? super Long> a;
        public volatile boolean b;

        public a(oof<? super Long> oofVar) {
            this.a = oofVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            d94.dispose(this);
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                this.b = true;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() != d94.DISPOSED) {
                if (!this.b) {
                    lazySet(vr4.INSTANCE);
                    this.a.onError(new rfa("Can't deliver value due to lack of requests"));
                } else {
                    this.a.onNext(0L);
                    lazySet(vr4.INSTANCE);
                    this.a.onComplete();
                }
            }
        }

        public void setResource(p84 p84Var) {
            d94.trySet(this, p84Var);
        }
    }

    public j96(long j, TimeUnit timeUnit, d6e d6eVar) {
        this.c = j;
        this.d = timeUnit;
        this.b = d6eVar;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super Long> oofVar) {
        a aVar = new a(oofVar);
        oofVar.onSubscribe(aVar);
        aVar.setResource(this.b.scheduleDirect(aVar, this.c, this.d));
    }
}
