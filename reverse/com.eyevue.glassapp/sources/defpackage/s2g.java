package defpackage;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.ui.e;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.focus.l;
import androidx.compose.ui.focus.m;

/* JADX INFO: loaded from: classes.dex */
public final class s2g {
    @dza
    public static final e textFieldFocusModifier(@dza e eVar, boolean z, @dza l lVar, @k1b voa voaVar, @dza gm6<? super qb6, u1h> gm6Var) {
        return FocusableKt.focusable(b.onFocusChanged(m.focusRequester(eVar, lVar), gm6Var), z, voaVar);
    }
}
