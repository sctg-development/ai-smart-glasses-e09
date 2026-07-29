package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class gg2<T> extends he2 {
    public final deb<T> a;

    public static final class a<T> implements wgb<T> {
        public final mh2 a;

        public a(mh2 co) {
            this.a = co;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.wgb
        public void onNext(T value) {
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            this.a.onSubscribe(d);
        }
    }

    public gg2(deb<T> observable) {
        this.a = observable;
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 observer) {
        this.a.subscribe(new a(observer));
    }
}
