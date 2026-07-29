package defpackage;

import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@smd(33)
public final class z93 {

    @dza
    public static final z93 a = new z93();
    public static final int b = 0;

    private z93() {
    }

    @lb8
    @la4
    @dza
    public static final CursorAnchorInfo.Builder setEditorBoundsInfo(@dza CursorAnchorInfo.Builder builder, @dza ocd ocdVar) {
        return builder.setEditorBoundsInfo(x93.a().setEditorBounds(scd.toAndroidRectF(ocdVar)).setHandwritingBounds(scd.toAndroidRectF(ocdVar)).build());
    }
}
