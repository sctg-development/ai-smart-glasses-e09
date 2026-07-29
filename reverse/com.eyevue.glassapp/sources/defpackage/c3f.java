package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public final class c3f<T> extends Observable<T> {
    public final o2f<? extends T> a;

    public static final class a<T> extends fw3<T> implements m1f<T> {
        private static final long serialVersionUID = 3786543492451018833L;
        public p84 C;

        public a(vgb<? super T> vgbVar) {
            super(vgbVar);
        }

        @Override // defpackage.fw3, defpackage.p84
        public void dispose() {
            super.dispose();
            this.C.dispose();
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            error(th);
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.C, p84Var)) {
                this.C = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            complete(t);
        }
    }

    public c3f(o2f<? extends T> o2fVar) {
        this.a = o2fVar;
    }

    public static <T> m1f<T> create(vgb<? super T> vgbVar) {
        return new a(vgbVar);
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(create(vgbVar));
    }
}
