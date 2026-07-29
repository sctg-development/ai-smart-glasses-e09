package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class bh2 extends he2 {
    public final zh2[] a;

    public static final class a extends AtomicInteger implements mh2, o84 {
        private static final long serialVersionUID = -8360547806504310570L;
        public final mh2 a;
        public final AtomicBoolean b;
        public final wm2 c;

        public a(mh2 actual, AtomicBoolean once, wm2 set, int n) {
            this.a = actual;
            this.b = once;
            this.c = set;
            lazySet(n);
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
            this.b.set(true);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.mh2
        public void onComplete() {
            if (decrementAndGet() == 0) {
                this.a.onComplete();
            }
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            this.c.dispose();
            if (this.b.compareAndSet(false, true)) {
                this.a.onError(e);
            } else {
                dxd.onError(e);
            }
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            this.c.add(d);
        }
    }

    public bh2(zh2[] sources) {
        this.a = sources;
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 observer) {
        wm2 wm2Var = new wm2();
        a aVar = new a(observer, new AtomicBoolean(), wm2Var, this.a.length + 1);
        observer.onSubscribe(aVar);
        for (zh2 zh2Var : this.a) {
            if (wm2Var.isDisposed()) {
                return;
            }
            if (zh2Var == null) {
                wm2Var.dispose();
                aVar.onError(new NullPointerException("A completable source is null"));
                return;
            }
            zh2Var.subscribe(aVar);
        }
        aVar.onComplete();
    }
}
