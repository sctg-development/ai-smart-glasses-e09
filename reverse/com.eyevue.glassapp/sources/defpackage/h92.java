package defpackage;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class h92 {
    @dza
    public static final ColorDrawable toDrawable(@m92 int i) {
        return new ColorDrawable(i);
    }

    @smd(26)
    @dza
    @nrf({"ClassVerificationFailure"})
    public static final ColorDrawable toDrawable(@dza Color color) {
        return new ColorDrawable(color.toArgb());
    }
}
