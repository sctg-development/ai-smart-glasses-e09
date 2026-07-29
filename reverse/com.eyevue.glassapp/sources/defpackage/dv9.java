package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class dv9<T> extends he2 implements no6<T> {
    public final nw9<T> a;

    public static final class a<T> implements yv9<T>, o84 {
        public final mh2 a;
        public o84 b;

        public a(mh2 downstream) {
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

        @Override // defpackage.yv9
        public void onComplete() {
            this.b = c94.DISPOSED;
            this.a.onComplete();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.b = c94.DISPOSED;
            this.a.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.b, d)) {
                this.b = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.b = c94.DISPOSED;
            this.a.onComplete();
        }
    }

    public dv9(nw9<T> source) {
        this.a = source;
    }

    @Override // defpackage.no6
    public fr9<T> fuseToMaybe() {
        return dxd.onAssembly(new bv9(this.a));
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        this.a.subscribe(new a(observer));
    }
}
