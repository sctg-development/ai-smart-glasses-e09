package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class cze<T> extends oxe<T> {
    public final n2f<T> a;
    public final az0<? super T, ? super Throwable> b;

    public final class a implements l1f<T> {
        public final l1f<? super T> a;

        public a(l1f<? super T> observer) {
            this.a = observer;
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            try {
                cze.this.b.accept(null, e);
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
            try {
                cze.this.b.accept(value, null);
                this.a.onSuccess(value);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public cze(n2f<T> source, az0<? super T, ? super Throwable> onEvent) {
        this.a = source;
        this.b = onEvent;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super T> observer) {
        this.a.subscribe(new a(observer));
    }
}
