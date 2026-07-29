package defpackage;

import android.view.ActionMode;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@smd(23)
public final class v6g {

    @dza
    public static final v6g a = new v6g();
    public static final int b = 0;

    private v6g() {
    }

    @la4
    @smd(23)
    public final void invalidateContentRect(@dza ActionMode actionMode) {
        actionMode.invalidateContentRect();
    }

    @la4
    @smd(23)
    @k1b
    public final ActionMode startActionMode(@dza View view, @dza ActionMode.Callback callback, int i) {
        return view.startActionMode(callback, i);
    }
}
