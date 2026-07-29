package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public interface nze<T> {
    boolean isDisposed();

    void onError(@hya Throwable th);

    void onSuccess(@hya T t);

    void setCancellable(@g1b ho1 ho1Var);

    void setDisposable(@g1b p84 p84Var);

    boolean tryOnError(@hya Throwable th);
}
