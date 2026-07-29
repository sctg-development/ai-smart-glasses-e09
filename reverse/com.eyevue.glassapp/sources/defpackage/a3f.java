package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class a3f<T> extends ww5<T> {
    public final o2f<? extends T> b;

    public static final class a<T> extends lw3<T> implements m1f<T> {
        private static final long serialVersionUID = 187782011903685568L;
        public p84 L;

        public a(oof<? super T> oofVar) {
            super(oofVar);
        }

        @Override // defpackage.lw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.L.dispose();
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.L, p84Var)) {
                this.L = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            complete(t);
        }
    }

    public a3f(o2f<? extends T> o2fVar) {
        this.b = o2fVar;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe(new a(oofVar));
    }
}
