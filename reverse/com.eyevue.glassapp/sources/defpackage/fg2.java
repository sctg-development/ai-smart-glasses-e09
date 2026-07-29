package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class fg2<T> extends ie2 {
    public final eeb<T> a;

    public static final class a<T> implements vgb<T> {
        public final nh2 a;

        public a(nh2 nh2Var) {
            this.a = nh2Var;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.a.onSubscribe(p84Var);
        }
    }

    public fg2(eeb<T> eebVar) {
        this.a = eebVar;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe(new a(nh2Var));
    }
}
