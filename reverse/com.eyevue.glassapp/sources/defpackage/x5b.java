package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class x5b<T> extends x3<T, T> {
    public final ai2 b;

    public static final class a<T> extends AtomicReference<p84> implements vgb<T>, nh2, p84 {
        private static final long serialVersionUID = -1953724749712440952L;
        public final vgb<? super T> a;
        public ai2 b;
        public boolean c;

        public a(vgb<? super T> vgbVar, ai2 ai2Var) {
            this.a = vgbVar;
            this.b = ai2Var;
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
            if (this.c) {
                this.a.onComplete();
                return;
            }
            this.c = true;
            d94.replace(this, null);
            ai2 ai2Var = this.b;
            this.b = null;
            ai2Var.subscribe(this);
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
            if (!d94.setOnce(this, p84Var) || this.c) {
                return;
            }
            this.a.onSubscribe(this);
        }
    }

    public x5b(Observable<T> observable, ai2 ai2Var) {
        super(observable);
        this.b = ai2Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b));
    }
}
