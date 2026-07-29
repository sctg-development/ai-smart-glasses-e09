package defpackage;

import android.app.Activity;
import android.app.PictureInPictureParams;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
@smd(26)
public final class l00 {

    @dza
    public static final l00 a = new l00();

    private l00() {
    }

    public final void setPipParamsSourceRectHint(@dza Activity activity, @dza Rect rect) {
        activity.setPictureInPictureParams(new PictureInPictureParams.Builder().setSourceRectHint(rect).build());
    }
}
