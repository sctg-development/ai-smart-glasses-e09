package androidx.compose.foundation;

import defpackage.dza;
import defpackage.gm6;
import defpackage.ri8;
import defpackage.u1h;
import defpackage.u55;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    @dza
    @u55
    public static final androidx.compose.ui.e onFocusedBoundsChanged(@dza androidx.compose.ui.e eVar, @dza gm6<? super ri8, u1h> gm6Var) {
        return eVar.then(new FocusedBoundsObserverElement(gm6Var));
    }
}
