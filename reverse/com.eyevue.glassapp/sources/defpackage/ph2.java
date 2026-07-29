package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ph2 extends he2 {
    public final zh2 a;
    public final tqc<? super Throwable> b;

    public final class a implements mh2 {
        public final mh2 a;

        public a(mh2 observer) {
            this.a = observer;
        }

        @Override // defpackage.mh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            try {
                if (ph2.this.b.test(e)) {
                    this.a.onComplete();
                } else {
                    this.a.onError(e);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(e, th));
            }
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            this.a.onSubscribe(d);
        }
    }

    public ph2(zh2 source, tqc<? super Throwable> predicate) {
        this.a = source;
        this.b = predicate;
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 observer) {
        this.a.subscribe(new a(observer));
    }
}
