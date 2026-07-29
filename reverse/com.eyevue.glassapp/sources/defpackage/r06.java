package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public interface r06<T> extends jq4<T> {
    boolean isCancelled();

    long requested();

    @iya
    r06<T> serialize();

    void setCancellable(@h1b io1 c);

    void setDisposable(@h1b o84 d);

    boolean tryOnError(@iya Throwable t);
}
