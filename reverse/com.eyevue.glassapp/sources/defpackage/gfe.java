package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface gfe {
    @k1b
    Object acquire(@dza uy2<? super u1h> uy2Var);

    int getAvailablePermits();

    void release();

    boolean tryAcquire();
}
