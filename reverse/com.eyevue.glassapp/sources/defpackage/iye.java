package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class iye<T, U> extends oxe<T> {
    public final n2f<T> a;
    public final deb<U> b;

    public static final class a<T, U> extends AtomicReference<o84> implements wgb<U>, o84 {
        private static final long serialVersionUID = -8565274649390031272L;
        public final l1f<? super T> a;
        public final n2f<T> b;
        public boolean c;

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

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.subscribe(new vpd(this, this.a));
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            if (this.c) {
                dxd.onError(e);
            } else {
                this.c = true;
                this.a.onError(e);
            }
        }

        @Override // defpackage.wgb
        public void onNext(U value) {
            get().dispose();
            onComplete();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }
    }

    public iye(n2f<T> source, deb<U> other) {
        this.a = source;
        this.b = other;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        this.b.subscribe(new a(observer, this.a));
    }
}
