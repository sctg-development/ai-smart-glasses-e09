package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class zt9<T, R> extends Observable<R> {
    public final ow9<T> a;
    public final fm6<? super T, ? extends eeb<? extends R>> b;

    public static final class a<T, R> extends AtomicReference<p84> implements vgb<R>, zv9<T>, p84 {
        private static final long serialVersionUID = -8948264376121066672L;
        public final vgb<? super R> a;
        public final fm6<? super T, ? extends eeb<? extends R>> b;

        public a(vgb<? super R> vgbVar, fm6<? super T, ? extends eeb<? extends R>> fm6Var) {
            this.a = vgbVar;
            this.b = fm6Var;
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
            this.a.onComplete();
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

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            try {
                ((eeb) d3b.requireNonNull(this.b.apply(t), "The mapper returned a null Publisher")).subscribe(this);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public zt9(ow9<T> ow9Var, fm6<? super T, ? extends eeb<? extends R>> fm6Var) {
        this.a = ow9Var;
        this.b = fm6Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super R> vgbVar) {
        a aVar = new a(vgbVar, this.b);
        vgbVar.onSubscribe(aVar);
        this.a.subscribe(aVar);
    }
}
