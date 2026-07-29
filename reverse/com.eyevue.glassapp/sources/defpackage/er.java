package defpackage;

import android.view.PointerIcon;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@smd(24)
public final class er {

    @dza
    public static final er a = new er();

    private er() {
    }

    @la4
    @smd(24)
    public final void setPointerIcon(@dza View view, @k1b hkc hkcVar) {
        PointerIcon systemIcon;
        if (hkcVar instanceof ku) {
            systemIcon = ((ku) hkcVar).getPointerIcon();
        } else {
            systemIcon = hkcVar instanceof lu ? PointerIcon.getSystemIcon(view.getContext(), ((lu) hkcVar).getType()) : PointerIcon.getSystemIcon(view.getContext(), 1000);
        }
        if (t08.areEqual(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
