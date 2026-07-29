package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class kye<T, U> extends oxe<T> {
    public final n2f<T> a;
    public final p1d<U> b;

    public static final class a<T, U> extends AtomicReference<o84> implements u76<U>, o84 {
        private static final long serialVersionUID = -8565274649390031272L;
        public final l1f<? super T> a;
        public final n2f<T> b;
        public boolean c;
        public vof d;

        public a(l1f<? super T> actual, n2f<T> source) {
            this.a = actual;
            this.b = source;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.d.cancel();
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.subscribe(new vpd(this, this.a));
        }

        @Override // defpackage.oof
        public void onError(Throwable e) {
            if (this.c) {
                dxd.onError(e);
            } else {
                this.c = true;
                this.a.onError(e);
            }
        }

        @Override // defpackage.oof
        public void onNext(U value) {
            this.d.cancel();
            onComplete();
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.d, s)) {
                this.d = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public kye(n2f<T> source, p1d<U> other) {
        this.a = source;
        this.b = other;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        this.b.subscribe(new a(observer, this.a));
    }
}
