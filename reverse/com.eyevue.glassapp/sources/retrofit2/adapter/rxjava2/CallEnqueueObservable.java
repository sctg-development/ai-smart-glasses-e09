package retrofit2.adapter.rxjava2;

import defpackage.exd;
import defpackage.ez4;
import defpackage.p84;
import defpackage.vgb;
import defpackage.zm2;
import io.reactivex.Observable;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
final class CallEnqueueObservable<T> extends Observable<Response<T>> {
    private final Call<T> originalCall;

    public static final class CallCallback<T> implements p84, Callback<T> {
        private final Call<?> call;
        private volatile boolean disposed;
        private final vgb<? super Response<T>> observer;
        boolean terminated = false;

        public CallCallback(Call<?> call, vgb<? super Response<T>> vgbVar) {
            this.call = call;
            this.observer = vgbVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.disposed = true;
            this.call.cancel();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<T> call, Throwable th) {
            if (call.isCanceled()) {
                return;
            }
            try {
                this.observer.onError(th);
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                exd.onError(new zm2(th, th2));
            }
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<T> call, Response<T> response) {
            if (this.disposed) {
                return;
            }
            try {
                this.observer.onNext(response);
                if (this.disposed) {
                    return;
                }
                this.terminated = true;
                this.observer.onComplete();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                if (this.terminated) {
                    exd.onError(th);
                    return;
                }
                if (this.disposed) {
                    return;
                }
                try {
                    this.observer.onError(th);
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    exd.onError(new zm2(th, th2));
                }
            }
        }
    }

    public CallEnqueueObservable(Call<T> call) {
        this.originalCall = call;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super Response<T>> vgbVar) {
        Call<T> callClone = this.originalCall.clone();
        CallCallback callCallback = new CallCallback(callClone, vgbVar);
        vgbVar.onSubscribe(callCallback);
        if (callCallback.isDisposed()) {
            return;
        }
        callClone.enqueue(callCallback);
    }
}
