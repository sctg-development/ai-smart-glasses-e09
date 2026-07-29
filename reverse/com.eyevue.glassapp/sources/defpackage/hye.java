package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class hye<T, U> extends pxe<T> {
    public final o2f<T> a;
    public final eeb<U> b;

    public static final class a<T, U> extends AtomicReference<p84> implements vgb<U>, p84 {
        private static final long serialVersionUID = -8565274649390031272L;
        public final m1f<? super T> a;
        public final o2f<T> b;
        public boolean c;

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

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.subscribe(new wpd(this, this.a));
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.c) {
                exd.onError(th);
            } else {
                this.c = true;
                this.a.onError(th);
            }
        }

        @Override // defpackage.vgb
        public void onNext(U u) {
            get().dispose();
            onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.set(this, p84Var)) {
                this.a.onSubscribe(this);
            }
        }
    }

    public hye(o2f<T> o2fVar, eeb<U> eebVar) {
        this.a = o2fVar;
        this.b = eebVar;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.b.subscribe(new a(m1fVar, this.a));
    }
}
