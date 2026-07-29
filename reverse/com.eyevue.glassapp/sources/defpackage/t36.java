package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class t36<T> extends n1<T, pza<T>> {

    public static final class a<T> extends x1f<T, pza<T>> {
        private static final long serialVersionUID = -3740826063558713822L;

        public a(oof<? super pza<T>> oofVar) {
            super(oofVar);
        }

        @Override // defpackage.x1f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(pza<T> pzaVar) {
            if (pzaVar.isOnError()) {
                exd.onError(pzaVar.getError());
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            a(pza.createOnComplete());
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            a(pza.createOnError(th));
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
        public void onNext(T t) {
            this.d++;
            this.a.onNext(pza.createOnNext(t));
        }
    }

    public t36(ww5<T> ww5Var) {
        super(ww5Var);
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super pza<T>> oofVar) {
        this.b.subscribe((v76) new a(oofVar));
    }
}
