package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class o46<T> extends m1<T, T> {

    public static final class a<T> extends z<T, T> {
        private static final long serialVersionUID = 163080509307634843L;

        public a(oof<? super T> downstream) {
            super(downstream);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.z, defpackage.oof
        public void onNext(T t) {
            this.m.lazySet((R) t);
            b();
        }
    }

    public o46(vw5<T> source) {
        super(source);
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s));
    }
}
