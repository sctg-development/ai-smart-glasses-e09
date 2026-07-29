package defpackage;

import android.graphics.Bitmap;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes.dex */
public final class bt {
    @dza
    /* JADX INFO: renamed from: ActualImageBitmap-x__-hDU, reason: not valid java name */
    public static final uf7 m935ActualImageBitmapx__hDU(int i, int i2, int i3, boolean z, @dza na2 na2Var) {
        m936toBitmapConfig1JJdX4A(i3);
        return new at(Bitmap.createBitmap((DisplayMetrics) null, i, i2, m936toBitmapConfig1JJdX4A(i3), z, jq.toAndroidColorSpace(na2Var)));
    }

    @dza
    public static final Bitmap asAndroidBitmap(@dza uf7 uf7Var) {
        if (uf7Var instanceof at) {
            return ((at) uf7Var).getBitmap$ui_graphics_release();
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    @dza
    public static final uf7 asImageBitmap(@dza Bitmap bitmap) {
        return new at(bitmap);
    }

    @dza
    /* JADX INFO: renamed from: toBitmapConfig-1JJdX4A, reason: not valid java name */
    public static final Bitmap.Config m936toBitmapConfig1JJdX4A(int i) {
        vf7.a aVar = vf7.b;
        if (vf7.m4850equalsimpl0(i, aVar.m4855getArgb8888_sVssgQ())) {
            return Bitmap.Config.ARGB_8888;
        }
        if (vf7.m4850equalsimpl0(i, aVar.m4854getAlpha8_sVssgQ())) {
            return Bitmap.Config.ALPHA_8;
        }
        if (vf7.m4850equalsimpl0(i, aVar.m4858getRgb565_sVssgQ())) {
            return Bitmap.Config.RGB_565;
        }
        if (vf7.m4850equalsimpl0(i, aVar.m4856getF16_sVssgQ())) {
            return Bitmap.Config.RGBA_F16;
        }
        return vf7.m4850equalsimpl0(i, aVar.m4857getGpu_sVssgQ()) ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public static final int toImageConfig(@dza Bitmap.Config config) {
        if (config == Bitmap.Config.ALPHA_8) {
            return vf7.b.m4854getAlpha8_sVssgQ();
        }
        if (config == Bitmap.Config.RGB_565) {
            return vf7.b.m4858getRgb565_sVssgQ();
        }
        if (config == Bitmap.Config.ARGB_4444) {
            return vf7.b.m4855getArgb8888_sVssgQ();
        }
        if (config == Bitmap.Config.RGBA_F16) {
            return vf7.b.m4856getF16_sVssgQ();
        }
        return config == Bitmap.Config.HARDWARE ? vf7.b.m4857getGpu_sVssgQ() : vf7.b.m4855getArgb8888_sVssgQ();
    }
}
