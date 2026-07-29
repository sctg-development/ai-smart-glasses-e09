package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ei2 extends he2 {
    public final zh2 a;
    public final e6e b;

    public static final class a extends AtomicReference<o84> implements mh2, o84, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        public final mh2 a;
        public final che b = new che();
        public final zh2 c;

        public a(mh2 actual, zh2 source) {
            this.a = actual;
            this.c = source;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
            this.b.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.mh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.subscribe(this);
        }
    }

    public ei2(zh2 source, e6e scheduler) {
        this.a = source;
        this.b = scheduler;
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 observer) {
        a aVar = new a(observer, this.a);
        observer.onSubscribe(aVar);
        aVar.b.replace(this.b.scheduleDirect(aVar));
    }
}
