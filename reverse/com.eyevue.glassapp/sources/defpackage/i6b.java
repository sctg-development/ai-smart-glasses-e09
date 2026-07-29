package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public final class i6b<T> extends pxe<Long> implements qo6<Long> {
    public final eeb<T> a;

    public static final class a implements vgb<Object>, p84 {
        public final m1f<? super Long> a;
        public p84 b;
        public long c;

        public a(m1f<? super Long> m1fVar) {
            this.a = m1fVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.b.dispose();
            this.b = d94.DISPOSED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.b = d94.DISPOSED;
            this.a.onSuccess(Long.valueOf(this.c));
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.b = d94.DISPOSED;
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(Object obj) {
            this.c++;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.b, p84Var)) {
                this.b = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public i6b(eeb<T> eebVar) {
        this.a = eebVar;
    }

    @Override // defpackage.qo6
    public Observable<Long> fuseToObservable() {
        return exd.onAssembly(new g6b(this.a));
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super Long> m1fVar) {
        this.a.subscribe(new a(m1fVar));
    }
}
