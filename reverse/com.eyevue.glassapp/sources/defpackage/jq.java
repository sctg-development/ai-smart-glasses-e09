package defpackage;

import android.graphics.ColorSpace;

/* JADX INFO: loaded from: classes.dex */
public final class jq {
    @smd(26)
    @dza
    public static final ColorSpace toAndroidColorSpace(@dza na2 na2Var) {
        ta2 ta2Var = ta2.a;
        return ta2.androidColorSpace(na2Var);
    }

    @smd(26)
    @dza
    public static final na2 toComposeColorSpace(@dza ColorSpace colorSpace) {
        ta2 ta2Var = ta2.a;
        return ta2.composeColorSpace(colorSpace);
    }
}
