package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class bxa implements dtb {

    @dza
    public static final bxa a = new bxa();
    public static final int b = 0;

    private bxa() {
    }

    @Override // defpackage.dtb
    @k1b
    /* JADX INFO: renamed from: applyToFling-BMRW4eQ */
    public Object mo927applyToFlingBMRW4eQ(long j, @dza wm6<? super kch, ? super uy2<? super kch>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objInvoke = wm6Var.invoke(kch.m2571boximpl(j), uy2Var);
        return objInvoke == w08.getCOROUTINE_SUSPENDED() ? objInvoke : u1h.a;
    }

    @Override // defpackage.dtb
    /* JADX INFO: renamed from: applyToScroll-Rhakbz0 */
    public long mo928applyToScrollRhakbz0(long j, int i, @dza gm6<? super kib, kib> gm6Var) {
        return gm6Var.invoke(kib.m2888boximpl(j)).m2909unboximpl();
    }

    @Override // defpackage.dtb
    @dza
    public e getEffectModifier() {
        return e.m0;
    }

    @Override // defpackage.dtb
    public boolean isInProgress() {
        return false;
    }
}
