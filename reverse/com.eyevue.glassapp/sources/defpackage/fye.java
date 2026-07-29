package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class fye<T> extends pxe<T> {
    public final o2f<T> a;
    public final ai2 b;

    public static final class a<T> extends AtomicReference<p84> implements nh2, p84 {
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

        @Override // defpackage.nh2
        public void onComplete() {
            this.b.subscribe(new wpd(this, this.a));
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this, p84Var)) {
                this.a.onSubscribe(this);
            }
        }
    }

    public fye(o2f<T> o2fVar, ai2 ai2Var) {
        this.a = o2fVar;
        this.b = ai2Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.b.subscribe(new a(m1fVar, this.a));
    }
}
