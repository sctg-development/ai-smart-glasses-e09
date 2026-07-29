package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public interface bt9<T> {
    boolean isDisposed();

    void onComplete();

    void onError(@iya Throwable t);

    void onSuccess(@iya T t);

    void setCancellable(@h1b io1 c);

    void setDisposable(@h1b o84 d);

    boolean tryOnError(@iya Throwable t);
}
