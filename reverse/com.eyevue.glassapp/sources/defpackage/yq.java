package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@smd(24)
public final class yq {

    @dza
    public static final yq a = new yq();

    private yq() {
    }

    @la4
    @smd(24)
    public final boolean startDragAndDrop(@dza View view, @dza sg4 sg4Var, @dza ql2 ql2Var) {
        return view.startDragAndDrop(sg4Var.getClipData(), ql2Var, sg4Var.getLocalState(), sg4Var.getFlags());
    }
}
