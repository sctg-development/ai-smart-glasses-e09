package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@smd(34)
public final class a10 {

    @dza
    public static final a10 a = new a10();
    public static final int b = 0;

    private a10() {
    }

    @la4
    public final void startStylusHandwriting(@dza InputMethodManager inputMethodManager, @dza View view) {
        inputMethodManager.startStylusHandwriting(view);
    }
}
