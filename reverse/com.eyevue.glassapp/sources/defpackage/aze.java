package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class aze<T> extends oxe<T> {
    public final n2f<T> a;
    public final tu2<? super Throwable> b;

    public final class a implements l1f<T> {
        public final l1f<? super T> a;

        public a(l1f<? super T> observer) {
            this.a = observer;
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            try {
                aze.this.b.accept(e);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                e = new an2(e, th);
            }
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            this.a.onSubscribe(d);
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            this.a.onSuccess(value);
        }
    }

    public aze(n2f<T> source, tu2<? super Throwable> onError) {
        this.a = source;
        this.b = onError;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super T> observer) {
        this.a.subscribe(new a(observer));
    }
}
