package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;

/* JADX INFO: loaded from: classes.dex */
@smd(26)
public final class i00 {

    @dza
    public static final i00 a = new i00();

    private i00() {
    }

    @lb8
    @la4
    @dza
    public static final na2 composeColorSpace$ui_graphics_release(@dza Bitmap bitmap) {
        na2 composeColorSpace;
        ColorSpace colorSpace = bitmap.getColorSpace();
        return (colorSpace == null || (composeColorSpace = jq.toComposeColorSpace(colorSpace)) == null) ? wa2.a.getSrgb() : composeColorSpace;
    }
}
