package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class qfb extends Observable<Long> {
    public final d6e a;
    public final long b;
    public final TimeUnit c;

    public static final class a extends AtomicReference<p84> implements p84, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        public final vgb<? super Long> a;

        public a(vgb<? super Long> vgbVar) {
            this.a = vgbVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get() == d94.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (isDisposed()) {
                return;
            }
            this.a.onNext(0L);
            lazySet(vr4.INSTANCE);
            this.a.onComplete();
        }

        public void setResource(p84 p84Var) {
            d94.trySet(this, p84Var);
        }
    }

    public qfb(long j, TimeUnit timeUnit, d6e d6eVar) {
        this.b = j;
        this.c = timeUnit;
        this.a = d6eVar;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super Long> vgbVar) {
        a aVar = new a(vgbVar);
        vgbVar.onSubscribe(aVar);
        aVar.setResource(this.a.scheduleDirect(aVar, this.b, this.c));
    }
}
