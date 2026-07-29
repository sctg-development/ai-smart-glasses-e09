package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class qye<T> extends oxe<T> {
    public final n2f<T> a;

    public static final class a<T> implements l1f<T>, o84 {
        public l1f<? super T> a;
        public o84 b;

        public a(l1f<? super T> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.a = null;
            this.b.dispose();
            this.b = c94.DISPOSED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.b = c94.DISPOSED;
            l1f<? super T> l1fVar = this.a;
            if (l1fVar != null) {
                this.a = null;
                l1fVar.onError(e);
            }
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.validate(this.b, d)) {
                this.b = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            this.b = c94.DISPOSED;
            l1f<? super T> l1fVar = this.a;
            if (l1fVar != null) {
                this.a = null;
                l1fVar.onSuccess(value);
            }
        }
    }

    public qye(n2f<T> source) {
        this.a = source;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        this.a.subscribe(new a(observer));
    }
}
