package androidx.compose.ui.input.key;

import androidx.compose.ui.e;
import defpackage.dza;
import defpackage.gm6;
import defpackage.o55;
import defpackage.sd8;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    @dza
    @o55
    public static final e onInterceptKeyBeforeSoftKeyboard(@dza e eVar, @dza gm6<? super sd8, Boolean> gm6Var) {
        return eVar.then(new SoftKeyboardInterceptionElement(gm6Var, null));
    }

    @dza
    @o55
    public static final e onPreInterceptKeyBeforeSoftKeyboard(@dza e eVar, @dza gm6<? super sd8, Boolean> gm6Var) {
        return eVar.then(new SoftKeyboardInterceptionElement(null, gm6Var));
    }
}
