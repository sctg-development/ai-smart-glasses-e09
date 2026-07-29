package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public final class kx9<T> extends Observable<T> implements s47<T> {
    public final ow9<T> a;

    public static final class a<T> extends fw3<T> implements zv9<T> {
        private static final long serialVersionUID = 7603343402964826922L;
        public p84 C;

        public a(vgb<? super T> vgbVar) {
            super(vgbVar);
        }

        @Override // defpackage.fw3, defpackage.p84
        public void dispose() {
            super.dispose();
            this.C.dispose();
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            complete();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            error(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.C, p84Var)) {
                this.C = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            complete(t);
        }
    }

    public kx9(ow9<T> ow9Var) {
        this.a = ow9Var;
    }

    public static <T> zv9<T> create(vgb<? super T> vgbVar) {
        return new a(vgbVar);
    }

    @Override // defpackage.s47
    public ow9<T> source() {
        return this.a;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(create(vgbVar));
    }
}
