package defpackage;

import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: loaded from: classes.dex */
@smd(33)
public final class y93 {

    @dza
    public static final y93 a = new y93();

    private y93() {
    }

    @lb8
    @la4
    @dza
    public static final CursorAnchorInfo.Builder setEditorBoundsInfo(@dza CursorAnchorInfo.Builder builder, @dza ocd ocdVar) {
        return builder.setEditorBoundsInfo(x93.a().setEditorBounds(scd.toAndroidRectF(ocdVar)).setHandwritingBounds(scd.toAndroidRectF(ocdVar)).build());
    }
}
