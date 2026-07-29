package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class yye<T> extends oxe<T> {
    public final n2f<T> a;
    public final k8 b;

    public static final class a<T> extends AtomicReference<k8> implements l1f<T>, o84 {
        private static final long serialVersionUID = -8583764624474935784L;
        public final l1f<? super T> a;
        public o84 b;

        public a(l1f<? super T> actual, k8 onDispose) {
            this.a = actual;
            lazySet(onDispose);
        }

        @Override // defpackage.o84
        public void dispose() {
            k8 andSet = getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.run();
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    dxd.onError(th);
                }
                this.b.dispose();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.validate(this.b, d)) {
                this.b = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            this.a.onSuccess(value);
        }
    }

    public yye(n2f<T> source, k8 onDispose) {
        this.a = source;
        this.b = onDispose;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
