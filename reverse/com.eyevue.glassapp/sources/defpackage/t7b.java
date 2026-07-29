package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public interface t7b<T> extends kq4<T> {
    boolean isDisposed();

    @hya
    t7b<T> serialize();

    void setCancellable(@g1b ho1 ho1Var);

    void setDisposable(@g1b p84 p84Var);

    boolean tryOnError(@hya Throwable th);
}
