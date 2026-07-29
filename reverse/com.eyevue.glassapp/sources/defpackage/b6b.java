package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class b6b<T> extends x3<T, T> {
    public final o2f<? extends T> b;

    public static final class a<T> extends AtomicReference<p84> implements vgb<T>, m1f<T>, p84 {
        private static final long serialVersionUID = -1953724749712440952L;
        public final vgb<? super T> a;
        public o2f<? extends T> b;
        public boolean c;

        public a(vgb<? super T> vgbVar, o2f<? extends T> o2fVar) {
            this.a = vgbVar;
            this.b = o2fVar;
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
            this.c = true;
            d94.replace(this, null);
            o2f<? extends T> o2fVar = this.b;
            this.b = null;
            o2fVar.subscribe(this);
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

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            this.a.onNext(t);
            this.a.onComplete();
        }
    }

    public b6b(Observable<T> observable, o2f<? extends T> o2fVar) {
        super(observable);
        this.b = o2fVar;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b));
    }
}
