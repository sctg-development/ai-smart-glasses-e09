package retrofit2.adapter.rxjava2;

import defpackage.exd;
import defpackage.ez4;
import defpackage.p84;
import defpackage.vgb;
import defpackage.zm2;
import io.reactivex.Observable;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
final class BodyObservable<T> extends Observable<T> {
    private final Observable<Response<T>> upstream;

    public static class BodyObserver<R> implements vgb<Response<R>> {
        private final vgb<? super R> observer;
        private boolean terminated;

        public BodyObserver(vgb<? super R> vgbVar) {
            this.observer = vgbVar;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.terminated) {
                return;
            }
            this.observer.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!this.terminated) {
                this.observer.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            exd.onError(assertionError);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.observer.onSubscribe(p84Var);
        }

        @Override // defpackage.vgb
        public void onNext(Response<R> response) {
            if (response.isSuccessful()) {
                this.observer.onNext(response.body());
                return;
            }
            this.terminated = true;
            HttpException httpException = new HttpException(response);
            try {
                this.observer.onError(httpException);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                exd.onError(new zm2(httpException, th));
            }
        }
    }

    public BodyObservable(Observable<Response<T>> observable) {
        this.upstream = observable;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.upstream.subscribe(new BodyObserver(vgbVar));
    }
}
