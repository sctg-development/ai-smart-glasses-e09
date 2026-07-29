package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@smd(26)
public final class fr {

    @dza
    public static final fr a = new fr();

    private fr() {
    }

    @la4
    @smd(26)
    public final void focusable(@dza View view, int i, boolean z) {
        view.setFocusable(i);
        view.setDefaultFocusHighlightEnabled(z);
    }
}
