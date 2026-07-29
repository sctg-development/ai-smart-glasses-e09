package androidx.compose.ui.focus;

import defpackage.bkd;
import defpackage.dza;
import defpackage.qz3;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    @qz3(message = "Replaced by focusTarget", replaceWith = @bkd(expression = "focusTarget()", imports = {"androidx.compose.ui.focus.focusTarget"}))
    @dza
    public static final androidx.compose.ui.e focusModifier(@dza androidx.compose.ui.e eVar) {
        return focusTarget(eVar);
    }

    @dza
    public static final androidx.compose.ui.e focusTarget(@dza androidx.compose.ui.e eVar) {
        return eVar.then(FocusTargetNode.FocusTargetElement.c);
    }
}
