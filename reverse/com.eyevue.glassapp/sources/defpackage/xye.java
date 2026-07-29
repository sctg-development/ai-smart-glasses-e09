package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class xye<T> extends pxe<T> {
    public final o2f<T> a;
    public final j8 b;

    public static final class a<T> extends AtomicReference<j8> implements m1f<T>, p84 {
        private static final long serialVersionUID = -8583764624474935784L;
        public final m1f<? super T> a;
        public p84 b;

        public a(m1f<? super T> m1fVar, j8 j8Var) {
            this.a = m1fVar;
            lazySet(j8Var);
        }

        @Override // defpackage.p84
        public void dispose() {
            j8 andSet = getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.run();
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    exd.onError(th);
                }
                this.b.dispose();
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.b, p84Var)) {
                this.b = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            this.a.onSuccess(t);
        }
    }

    public xye(o2f<T> o2fVar, j8 j8Var) {
        this.a = o2fVar;
        this.b = j8Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.b));
    }
}
