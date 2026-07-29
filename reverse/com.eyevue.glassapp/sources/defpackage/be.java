package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class be {
    @dza
    @ehb
    public static final <E> pfe<E> actor(@dza r13 r13Var, @dza y03 y03Var, int i, @dza v13 v13Var, @k1b gm6<? super Throwable, u1h> gm6Var, @dza wm6<? super ce<E>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        y03 y03VarNewCoroutineContext = d13.newCoroutineContext(r13Var, y03Var);
        zr1 zr1VarChannel$default = ms1.Channel$default(i, null, null, 6, null);
        ae mk8Var = v13Var.isLazy() ? new mk8(y03VarNewCoroutineContext, zr1VarChannel$default, wm6Var) : new ae(y03VarNewCoroutineContext, zr1VarChannel$default, true);
        if (gm6Var != null) {
            ((b78) mk8Var).invokeOnCompletion(gm6Var);
        }
        ((w0) mk8Var).start(v13Var, mk8Var, wm6Var);
        return (pfe<E>) mk8Var;
    }

    public static /* synthetic */ pfe actor$default(r13 r13Var, y03 y03Var, int i, v13 v13Var, gm6 gm6Var, wm6 wm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            y03Var = tr4.a;
        }
        y03 y03Var2 = y03Var;
        if ((i2 & 2) != 0) {
            i = 0;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            v13Var = v13.DEFAULT;
        }
        v13 v13Var2 = v13Var;
        if ((i2 & 8) != 0) {
            gm6Var = null;
        }
        return actor(r13Var, y03Var2, i3, v13Var2, gm6Var, wm6Var);
    }
}
