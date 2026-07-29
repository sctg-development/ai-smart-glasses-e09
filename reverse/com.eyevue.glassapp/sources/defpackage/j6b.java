package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class j6b<T> extends oxe<Long> implements po6<Long> {
    public final deb<T> a;

    public static final class a implements wgb<Object>, o84 {
        public final l1f<? super Long> a;
        public o84 b;
        public long c;

        public a(l1f<? super Long> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.b.dispose();
            this.b = c94.DISPOSED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.b = c94.DISPOSED;
            this.a.onSuccess(Long.valueOf(this.c));
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.b = c94.DISPOSED;
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(Object t) {
            this.c++;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.b, d)) {
                this.b = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public j6b(deb<T> source) {
        this.a = source;
    }

    @Override // defpackage.po6
    public c4b<Long> fuseToObservable() {
        return dxd.onAssembly(new h6b(this.a));
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super Long> t) {
        this.a.subscribe(new a(t));
    }
}
