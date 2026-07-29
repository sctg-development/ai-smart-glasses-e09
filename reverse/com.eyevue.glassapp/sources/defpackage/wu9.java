package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class wu9<T> extends fr9<T> implements x47<T> {
    public final n2f<T> a;

    public static final class a<T> implements l1f<T>, o84 {
        public final yv9<? super T> a;
        public o84 b;

        public a(yv9<? super T> downstream) {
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

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.b = c94.DISPOSED;
            this.a.onError(e);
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
            this.a.onSuccess(value);
        }
    }

    public wu9(n2f<T> source) {
        this.a = source;
    }

    @Override // defpackage.x47
    public n2f<T> source() {
        return this.a;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer));
    }
}
