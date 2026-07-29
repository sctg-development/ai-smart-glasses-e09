package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class pf2 extends he2 {
    public final zh2 a;
    public final k8 b;

    public static final class a extends AtomicInteger implements mh2, o84 {
        private static final long serialVersionUID = 4109457741734051389L;
        public final mh2 a;
        public final k8 b;
        public o84 c;

        public a(mh2 actual, k8 onFinally) {
            this.a = actual;
            this.b = onFinally;
        }

        public void a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.b.run();
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    dxd.onError(th);
                }
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
            a();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.mh2
        public void onComplete() {
            this.a.onComplete();
            a();
        }

        @Override // defpackage.mh2
        public void onError(Throwable t) {
            this.a.onError(t);
            a();
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public pf2(zh2 source, k8 onFinally) {
        this.a = source;
        this.b = onFinally;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
