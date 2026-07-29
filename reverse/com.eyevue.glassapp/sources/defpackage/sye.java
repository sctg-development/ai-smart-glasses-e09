package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class sye<T> extends oxe<T> {
    public final n2f<T> a;
    public final tu2<? super T> b;

    public static final class a<T> implements l1f<T>, o84 {
        public final l1f<? super T> a;
        public final tu2<? super T> b;
        public o84 c;

        public a(l1f<? super T> actual, tu2<? super T> onAfterSuccess) {
            this.a = actual;
            this.b = onAfterSuccess;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(T t) {
            this.a.onSuccess(t);
            try {
                this.b.accept(t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(th);
            }
        }
    }

    public sye(n2f<T> source, tu2<? super T> onAfterSuccess) {
        this.a = source;
        this.b = onAfterSuccess;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
