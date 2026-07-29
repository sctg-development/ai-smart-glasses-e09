package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.focus.i;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class zb6 extends e.d implements sn2, ib6 {
    public static final int Y = 0;
    public final boolean X;

    private final ir7 getInputModeManager() {
        return (ir7) tn2.currentValueOf(this, yn2.getLocalInputModeManager());
    }

    @Override // defpackage.ib6
    public void applyFocusProperties(@dza i iVar) {
        iVar.setCanFocus(!hr7.m2224equalsimpl0(getInputModeManager().mo2319getInputModeaOaMEAU(), hr7.b.m2229getTouchaOaMEAU()));
    }

    @Override // androidx.compose.ui.e.d
    public boolean getShouldAutoInvalidate() {
        return this.X;
    }
}
