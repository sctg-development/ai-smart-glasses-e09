package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class mye<T, U> extends oxe<T> {
    public final n2f<T> a;
    public final n2f<U> b;

    public static final class a<T, U> extends AtomicReference<o84> implements l1f<U>, o84 {
        private static final long serialVersionUID = -8565274649390031272L;
        public final l1f<? super T> a;
        public final n2f<T> b;

        public a(l1f<? super T> actual, n2f<T> source) {
            this.a = actual;
            this.b = source;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(U value) {
            this.b.subscribe(new vpd(this, this.a));
        }
    }

    public mye(n2f<T> source, n2f<U> other) {
        this.a = source;
        this.b = other;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        this.b.subscribe(new a(observer, this.a));
    }
}
