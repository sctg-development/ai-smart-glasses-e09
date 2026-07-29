package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@bof(markerClass = t55.class)
public interface fqa<T> extends tqe<T>, dv5<T> {
    @Override // defpackage.dv5
    @k1b
    Object emit(T t, @dza uy2<? super u1h> uy2Var);

    @dza
    eff<Integer> getSubscriptionCount();

    @q55
    void resetReplayCache();

    boolean tryEmit(T t);
}
