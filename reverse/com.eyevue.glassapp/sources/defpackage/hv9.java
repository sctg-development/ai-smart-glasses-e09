package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class hv9<T> extends oxe<Boolean> implements r47<T>, no6<Boolean> {
    public final nw9<T> a;

    public static final class a<T> implements yv9<T>, o84 {
        public final l1f<? super Boolean> a;
        public o84 b;

        public a(l1f<? super Boolean> downstream) {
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
            this.a.onSuccess(Boolean.TRUE);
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
            this.a.onSuccess(Boolean.FALSE);
        }
    }

    public hv9(nw9<T> source) {
        this.a = source;
    }

    @Override // defpackage.no6
    public fr9<Boolean> fuseToMaybe() {
        return dxd.onAssembly(new fv9(this.a));
    }

    @Override // defpackage.r47
    public nw9<T> source() {
        return this.a;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super Boolean> observer) {
        this.a.subscribe(new a(observer));
    }
}
