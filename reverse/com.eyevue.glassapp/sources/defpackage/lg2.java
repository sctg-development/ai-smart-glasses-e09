package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class lg2<T> extends ie2 {
    public final o2f<T> a;

    public static final class a<T> implements m1f<T> {
        public final nh2 a;

        public a(nh2 nh2Var) {
            this.a = nh2Var;
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.a.onSubscribe(p84Var);
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            this.a.onComplete();
        }
    }

    public lg2(o2f<T> o2fVar) {
        this.a = o2fVar;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe(new a(nh2Var));
    }
}
