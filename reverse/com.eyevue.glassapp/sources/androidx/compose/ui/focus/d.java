package androidx.compose.ui.focus;

import defpackage.dza;
import defpackage.gm6;
import defpackage.qb6;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    @dza
    public static final androidx.compose.ui.e onFocusEvent(@dza androidx.compose.ui.e eVar, @dza gm6<? super qb6, u1h> gm6Var) {
        return eVar.then(new FocusEventElement(gm6Var));
    }
}
