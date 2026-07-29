package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public interface ubb<T, U> {
    void accept(wgb<? super U> a, T v);

    boolean cancelled();

    boolean done();

    boolean enter();

    Throwable error();

    int leave(int m);
}
