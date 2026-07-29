package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public final class b26<T> extends ww5<T> {
    public final Observable<T> b;

    public static final class a<T> implements vgb<T>, vof {
        public final oof<? super T> a;
        public p84 b;

        public a(oof<? super T> oofVar) {
            this.a = oofVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.b.dispose();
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
            this.a.onNext(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.b = p84Var;
            this.a.onSubscribe(this);
        }

        @Override // defpackage.vof
        public void request(long j) {
        }
    }

    public b26(Observable<T> observable) {
        this.b = observable;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe(new a(oofVar));
    }
}
