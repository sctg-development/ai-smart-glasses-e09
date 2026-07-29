package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.focus.i;
import androidx.compose.ui.viewinterop.b;

/* JADX INFO: loaded from: classes.dex */
public final class wb6 extends e.d implements ib6 {
    @Override // defpackage.ib6
    public void applyFocusProperties(@dza i iVar) {
        iVar.setCanFocus(getNode().isAttached() && b.getView(this).hasFocusable());
    }
}
