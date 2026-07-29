package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;

/* JADX INFO: loaded from: classes.dex */
public final class jkc {
    @dza
    @edf
    public static final e pointerHoverIcon(@dza e eVar, @dza hkc hkcVar, boolean z) {
        return eVar.then(new PointerHoverIconModifierElement(hkcVar, z));
    }

    public static /* synthetic */ e pointerHoverIcon$default(e eVar, hkc hkcVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return pointerHoverIcon(eVar, hkcVar, z);
    }
}
