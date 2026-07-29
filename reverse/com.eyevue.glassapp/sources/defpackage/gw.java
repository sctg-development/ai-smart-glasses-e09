package defpackage;

import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
@smd(34)
public final class gw {

    @dza
    public static final gw a = new gw();

    private gw() {
    }

    @la4
    public final float getScaledHandwritingGestureLineMargin(@dza ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHandwritingGestureLineMargin();
    }

    @la4
    public final float getScaledHandwritingSlop(@dza ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHandwritingSlop();
    }
}
