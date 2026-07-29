package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class mg2<T> extends he2 {
    public final n2f<T> a;

    public static final class a<T> implements l1f<T> {
        public final mh2 a;

        public a(mh2 co) {
            this.a = co;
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
            this.a.onComplete();
        }
    }

    public mg2(n2f<T> single) {
        this.a = single;
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 observer) {
        this.a.subscribe(new a(observer));
    }
}
