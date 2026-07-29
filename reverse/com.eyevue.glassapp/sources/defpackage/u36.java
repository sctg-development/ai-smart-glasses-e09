package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class u36<T> extends m1<T, oza<T>> {

    public static final class a<T> extends w1f<T, oza<T>> {
        private static final long serialVersionUID = -3740826063558713822L;

        public a(oof<? super oza<T>> downstream) {
            super(downstream);
        }

        @Override // defpackage.w1f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(oza<T> n) {
            if (n.isOnError()) {
                dxd.onError(n.getError());
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            a(oza.createOnComplete());
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            a(oza.createOnError(t));
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
        public void onNext(T t) {
            this.d++;
            this.a.onNext(oza.createOnNext(t));
        }
    }

    public u36(vw5<T> source) {
        super(source);
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super oza<T>> s) {
        this.b.subscribe((u76) new a(s));
    }
}
