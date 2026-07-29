package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public interface s06<T> extends kq4<T> {
    boolean isCancelled();

    long requested();

    @hya
    s06<T> serialize();

    void setCancellable(@g1b ho1 ho1Var);

    void setDisposable(@g1b p84 p84Var);

    boolean tryOnError(@hya Throwable th);
}
