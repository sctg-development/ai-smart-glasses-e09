package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public interface qq7<T> {
    void drain();

    void innerComplete(oq7<T> inner);

    void innerError(oq7<T> inner, Throwable e);

    void innerNext(oq7<T> inner, T value);
}
