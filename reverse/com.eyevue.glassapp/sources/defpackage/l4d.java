package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public interface l4d<T, U> {
    boolean accept(oof<? super U> a, T v);

    boolean cancelled();

    boolean done();

    boolean enter();

    Throwable error();

    int leave(int m);

    long produced(long n);

    long requested();
}
