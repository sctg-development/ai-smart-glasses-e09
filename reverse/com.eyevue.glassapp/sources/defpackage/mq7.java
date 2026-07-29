package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public interface mq7<T> {
    void drain();

    void innerComplete(kq7<T> inner);

    void innerError(kq7<T> inner, Throwable e);

    void innerNext(kq7<T> inner, T value);
}
