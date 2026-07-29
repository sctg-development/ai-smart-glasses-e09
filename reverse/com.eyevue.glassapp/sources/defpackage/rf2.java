package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class rf2 extends he2 {
    public final zh2 a;
    public final tu2<? super Throwable> b;

    public final class a implements mh2 {
        public final mh2 a;

        public a(mh2 observer) {
            this.a = observer;
        }

        @Override // defpackage.mh2
        public void onComplete() {
            try {
                rf2.this.b.accept(null);
                this.a.onComplete();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            try {
                rf2.this.b.accept(e);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                e = new an2(e, th);
            }
            this.a.onError(e);
        }

        @Override // defpackage.mh2
        public void onSubscribe(final o84 d) {
            this.a.onSubscribe(d);
        }
    }

    public rf2(final zh2 source, final tu2<? super Throwable> onEvent) {
        this.a = source;
        this.b = onEvent;
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 observer) {
        this.a.subscribe(new a(observer));
    }
}
