package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public interface sw7 {
    @dza
    iu5<u1h> getUpdateNotifications();

    @k1b
    Object getVersion(@dza uy2<? super Integer> uy2Var);

    @k1b
    Object incrementAndGetVersion(@dza uy2<? super Integer> uy2Var);

    @k1b
    <T> Object lock(@dza gm6<? super uy2<? super T>, ? extends Object> gm6Var, @dza uy2<? super T> uy2Var);

    @k1b
    <T> Object tryLock(@dza wm6<? super Boolean, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var);
}
