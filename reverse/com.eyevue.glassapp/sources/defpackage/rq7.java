package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public interface rq7<T> {
    void drain();

    void innerComplete(pq7<T> pq7Var);

    void innerError(pq7<T> pq7Var, Throwable th);

    void innerNext(pq7<T> pq7Var, T t);
}
