package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public interface nq7<T> {
    void drain();

    void innerComplete(lq7<T> lq7Var);

    void innerError(lq7<T> lq7Var, Throwable th);

    void innerNext(lq7<T> lq7Var, T t);
}
