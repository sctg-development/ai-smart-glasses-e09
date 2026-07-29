package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class t0f<T> extends oxe<T> {
    public final n2f<? extends T> a;

    public static final class a<T> implements l1f<T>, o84 {
        public final l1f<? super T> a;
        public o84 b;

        public a(l1f<? super T> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.b.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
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
            this.a.onSuccess(value);
        }
    }

    public t0f(n2f<? extends T> source) {
        this.a = source;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        this.a.subscribe(new a(observer));
    }
}
