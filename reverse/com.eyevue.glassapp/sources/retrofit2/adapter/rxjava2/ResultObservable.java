package retrofit2.adapter.rxjava2;

import defpackage.exd;
import defpackage.ez4;
import defpackage.p84;
import defpackage.vgb;
import defpackage.zm2;
import io.reactivex.Observable;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
final class ResultObservable<T> extends Observable<Result<T>> {
    private final Observable<Response<T>> upstream;

    public static class ResultObserver<R> implements vgb<Response<R>> {
        private final vgb<? super Result<R>> observer;

        public ResultObserver(vgb<? super Result<R>> vgbVar) {
            this.observer = vgbVar;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.observer.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            try {
                this.observer.onNext(Result.error(th));
                this.observer.onComplete();
            } catch (Throwable th2) {
                try {
                    this.observer.onError(th2);
                } catch (Throwable th3) {
                    ez4.throwIfFatal(th3);
                    exd.onError(new zm2(th2, th3));
                }
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.observer.onSubscribe(p84Var);
        }

        @Override // defpackage.vgb
        public void onNext(Response<R> response) {
            this.observer.onNext(Result.response(response));
        }
    }

    public ResultObservable(Observable<Response<T>> observable) {
        this.upstream = observable;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super Result<T>> vgbVar) {
        this.upstream.subscribe(new ResultObserver(vgbVar));
    }
}
