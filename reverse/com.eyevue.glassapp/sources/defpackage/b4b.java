package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public interface b4b<T> {
    @Deprecated
    void broadcast(T t);

    void broadcast(T t, boolean z, boolean z2);

    void observe(@kya js8 js8Var, @kya xgb<T> xgbVar);

    void observeForever(@kya xgb<T> xgbVar);

    void observeSticky(@kya js8 js8Var, @kya xgb<T> xgbVar);

    void observeStickyForever(@kya xgb<T> xgbVar);

    void post(T t);

    void postAcrossApp(T t);

    void postAcrossProcess(T t);

    void postDelay(T t, long j);

    void postDelay(js8 js8Var, T t, long j);

    void postOrderly(T t);

    void removeObserver(@kya xgb<T> xgbVar);
}
