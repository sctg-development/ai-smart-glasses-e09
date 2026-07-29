package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class wye<T> extends oxe<T> {
    public final n2f<T> a;
    public final k8 b;

    public static final class a<T> extends AtomicInteger implements l1f<T>, o84 {
        private static final long serialVersionUID = 4109457741734051389L;
        public final l1f<? super T> a;
        public final k8 b;
        public o84 c;

        public a(l1f<? super T> actual, k8 onFinally) {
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

        @Override // defpackage.l1f
        public void onError(Throwable t) {
            this.a.onError(t);
            a();
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(T t) {
            this.a.onSuccess(t);
            a();
        }
    }

    public wye(n2f<T> source, k8 onFinally) {
        this.a = source;
        this.b = onFinally;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
