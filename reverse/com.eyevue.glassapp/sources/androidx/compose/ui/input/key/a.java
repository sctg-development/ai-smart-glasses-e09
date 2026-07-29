package androidx.compose.ui.input.key;

import androidx.compose.ui.e;
import defpackage.dza;
import defpackage.gm6;
import defpackage.sd8;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    @dza
    public static final e onKeyEvent(@dza e eVar, @dza gm6<? super sd8, Boolean> gm6Var) {
        return eVar.then(new KeyInputElement(gm6Var, null));
    }

    @dza
    public static final e onPreviewKeyEvent(@dza e eVar, @dza gm6<? super sd8, Boolean> gm6Var) {
        return eVar.then(new KeyInputElement(null, gm6Var));
    }
}
