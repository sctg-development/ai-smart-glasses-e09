package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class lye<T, U> extends pxe<T> {
    public final o2f<T> a;
    public final o2f<U> b;

    public static final class a<T, U> extends AtomicReference<p84> implements m1f<U>, p84 {
        private static final long serialVersionUID = -8565274649390031272L;
        public final m1f<? super T> a;
        public final o2f<T> b;

        public a(m1f<? super T> m1fVar, o2f<T> o2fVar) {
            this.a = m1fVar;
            this.b = o2fVar;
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
            this.a.onError(th);
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this, p84Var)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.m1f
        public void onSuccess(U u) {
            this.b.subscribe(new wpd(this, this.a));
        }
    }

    public lye(o2f<T> o2fVar, o2f<U> o2fVar2) {
        this.a = o2fVar;
        this.b = o2fVar2;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.b.subscribe(new a(m1fVar, this.a));
    }
}
