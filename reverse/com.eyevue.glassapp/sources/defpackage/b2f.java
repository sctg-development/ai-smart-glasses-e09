package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class b2f<T> extends pxe<T> {
    public final o2f<? extends T> a;
    public final fm6<? super Throwable, ? extends o2f<? extends T>> b;

    public static final class a<T> extends AtomicReference<p84> implements m1f<T>, p84 {
        private static final long serialVersionUID = -5314538511045349925L;
        public final m1f<? super T> a;
        public final fm6<? super Throwable, ? extends o2f<? extends T>> b;

        public a(m1f<? super T> m1fVar, fm6<? super Throwable, ? extends o2f<? extends T>> fm6Var) {
            this.a = m1fVar;
            this.b = fm6Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            try {
                ((o2f) d3b.requireNonNull(this.b.apply(th), "The nextFunction returned a null SingleSource.")).subscribe(new wpd(this, this.a));
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.a.onError(new zm2(th, th2));
            }
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this, p84Var)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            this.a.onSuccess(t);
        }
    }

    public b2f(o2f<? extends T> o2fVar, fm6<? super Throwable, ? extends o2f<? extends T>> fm6Var) {
        this.a = o2fVar;
        this.b = fm6Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.b));
    }
}
