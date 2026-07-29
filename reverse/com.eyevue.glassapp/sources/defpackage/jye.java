package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class jye<T, U> extends pxe<T> {
    public final o2f<T> a;
    public final p1d<U> b;

    public static final class a<T, U> extends AtomicReference<p84> implements v76<U>, p84 {
        private static final long serialVersionUID = -8565274649390031272L;
        public final m1f<? super T> a;
        public final o2f<T> b;
        public boolean c;
        public vof d;

        public a(m1f<? super T> m1fVar, o2f<T> o2fVar) {
            this.a = m1fVar;
            this.b = o2fVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.d.cancel();
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.subscribe(new wpd(this, this.a));
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.c) {
                exd.onError(th);
            } else {
                this.c = true;
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(U u) {
            this.d.cancel();
            onComplete();
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.d, vofVar)) {
                this.d = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public jye(o2f<T> o2fVar, p1d<U> p1dVar) {
        this.a = o2fVar;
        this.b = p1dVar;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.b.subscribe(new a(m1fVar, this.a));
    }
}
