package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public interface vbb<T, U> {
    void accept(vgb<? super U> vgbVar, T t);

    boolean cancelled();

    boolean done();

    boolean enter();

    Throwable error();

    int leave(int i);
}
