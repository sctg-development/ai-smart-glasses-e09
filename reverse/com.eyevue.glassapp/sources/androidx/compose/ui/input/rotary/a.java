package androidx.compose.ui.input.rotary;

import androidx.compose.ui.e;
import defpackage.dza;
import defpackage.gm6;
import defpackage.ysd;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    @dza
    public static final e onPreRotaryScrollEvent(@dza e eVar, @dza gm6<? super ysd, Boolean> gm6Var) {
        return eVar.then(new RotaryInputElement(null, gm6Var));
    }

    @dza
    public static final e onRotaryScrollEvent(@dza e eVar, @dza gm6<? super ysd, Boolean> gm6Var) {
        return eVar.then(new RotaryInputElement(gm6Var, null));
    }
}
