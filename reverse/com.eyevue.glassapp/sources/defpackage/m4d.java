package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public interface m4d<T, U> {
    boolean accept(oof<? super U> oofVar, T t);

    boolean cancelled();

    boolean done();

    boolean enter();

    Throwable error();

    int leave(int i);

    long produced(long j);

    long requested();
}
