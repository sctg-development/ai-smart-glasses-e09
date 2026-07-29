package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class gye<T> extends oxe<T> {
    public final n2f<T> a;
    public final zh2 b;

    public static final class a<T> extends AtomicReference<o84> implements mh2, o84 {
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

        @Override // defpackage.mh2
        public void onComplete() {
            this.b.subscribe(new vpd(this, this.a));
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }
    }

    public gye(n2f<T> source, zh2 other) {
        this.a = source;
        this.b = other;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        this.b.subscribe(new a(observer, this.a));
    }
}
