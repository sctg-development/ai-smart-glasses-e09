package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ne2<R> extends Observable<R> {
    public final ai2 a;
    public final eeb<? extends R> b;

    public static final class a<R> extends AtomicReference<p84> implements vgb<R>, nh2, p84 {
        private static final long serialVersionUID = -8948264376121066672L;
        public final vgb<? super R> a;
        public eeb<? extends R> b;

        public a(vgb<? super R> vgbVar, eeb<? extends R> eebVar) {
            this.b = eebVar;
            this.a = vgbVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            eeb<? extends R> eebVar = this.b;
            if (eebVar == null) {
                this.a.onComplete();
            } else {
                this.b = null;
                eebVar.subscribe(this);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(R r) {
            this.a.onNext(r);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.replace(this, p84Var);
        }
    }

    public ne2(ai2 ai2Var, eeb<? extends R> eebVar) {
        this.a = ai2Var;
        this.b = eebVar;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super R> vgbVar) {
        a aVar = new a(vgbVar, this.b);
        vgbVar.onSubscribe(aVar);
        this.a.subscribe(aVar);
    }
}
