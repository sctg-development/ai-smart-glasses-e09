package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class hze<T> extends oxe<T> {
    public final n2f<T> a;
    public final tu2<? super T> b;

    public final class a implements l1f<T> {
        public final l1f<? super T> a;

        public a(l1f<? super T> observer) {
            this.a = observer;
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            this.a.onSubscribe(d);
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            try {
                hze.this.b.accept(value);
                this.a.onSuccess(value);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public hze(n2f<T> source, tu2<? super T> onSuccess) {
        this.a = source;
        this.b = onSuccess;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super T> observer) {
        this.a.subscribe(new a(observer));
    }
}
