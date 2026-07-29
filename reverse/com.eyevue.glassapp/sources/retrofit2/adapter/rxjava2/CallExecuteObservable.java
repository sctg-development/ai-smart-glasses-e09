package retrofit2.adapter.rxjava2;

import defpackage.exd;
import defpackage.ez4;
import defpackage.p84;
import defpackage.vgb;
import defpackage.zm2;
import io.reactivex.Observable;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
final class CallExecuteObservable<T> extends Observable<Response<T>> {
    private final Call<T> originalCall;

    public static final class CallDisposable implements p84 {
        private final Call<?> call;
        private volatile boolean disposed;

        public CallDisposable(Call<?> call) {
            this.call = call;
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
    }

    public CallExecuteObservable(Call<T> call) {
        this.originalCall = call;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super Response<T>> vgbVar) {
        Call<T> callClone = this.originalCall.clone();
        CallDisposable callDisposable = new CallDisposable(callClone);
        vgbVar.onSubscribe(callDisposable);
        if (callDisposable.isDisposed()) {
            return;
        }
        boolean z = false;
        try {
            Response<T> responseExecute = callClone.execute();
            if (!callDisposable.isDisposed()) {
                vgbVar.onNext(responseExecute);
            }
            if (callDisposable.isDisposed()) {
                return;
            }
            try {
                vgbVar.onComplete();
            } catch (Throwable th) {
                th = th;
                z = true;
                ez4.throwIfFatal(th);
                if (z) {
                    exd.onError(th);
                    return;
                }
                if (callDisposable.isDisposed()) {
                    return;
                }
                try {
                    vgbVar.onError(th);
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    exd.onError(new zm2(th, th2));
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
