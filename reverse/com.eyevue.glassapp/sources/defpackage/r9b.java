package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public final class r9b<T> extends ie2 implements qo6<T> {
    public final eeb<T> a;

    public static final class a<T> implements vgb<T>, p84 {
        public final nh2 a;
        public p84 b;

        public a(nh2 nh2Var) {
            this.a = nh2Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.b.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b.isDisposed();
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
            this.b = p84Var;
            this.a.onSubscribe(this);
        }
    }

    public r9b(eeb<T> eebVar) {
        this.a = eebVar;
    }

    @Override // defpackage.qo6
    public Observable<T> fuseToObservable() {
        return exd.onAssembly(new p9b(this.a));
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe(new a(nh2Var));
    }
}
