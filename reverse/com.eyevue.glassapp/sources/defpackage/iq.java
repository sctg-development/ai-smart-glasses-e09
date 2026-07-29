package defpackage;

import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class iq {
    @dza
    /* JADX INFO: renamed from: actualColorMatrixColorFilter-jHG-Opc, reason: not valid java name */
    public static final ColorFilter m2302actualColorMatrixColorFilterjHGOpc(@dza float[] fArr) {
        return new ColorMatrixColorFilter(fArr);
    }

    @dza
    public static final float[] actualColorMatrixFromFilter(@dza ColorFilter colorFilter) {
        if ((colorFilter instanceof ColorMatrixColorFilter) && supportsColorMatrixQuery()) {
            return t92.a.m4486getColorMatrix8unuwjk((ColorMatrixColorFilter) colorFilter);
        }
        throw new IllegalArgumentException("Unable to obtain ColorMatrix from Android ColorMatrixColorFilter. This method was invoked on an unsupported Android version");
    }

    @dza
    /* JADX INFO: renamed from: actualLightingColorFilter--OWjLjI, reason: not valid java name */
    public static final ColorFilter m2303actualLightingColorFilterOWjLjI(long j, long j2) {
        return new LightingColorFilter(p92.m3839toArgb8_81llA(j), p92.m3839toArgb8_81llA(j2));
    }

    @dza
    /* JADX INFO: renamed from: actualTintColorFilter-xETnrds, reason: not valid java name */
    public static final ColorFilter m2304actualTintColorFilterxETnrds(long j, int i) {
        return Build.VERSION.SDK_INT >= 29 ? b41.a.m857BlendModeColorFilterxETnrds(j, i) : new PorterDuffColorFilter(p92.m3839toArgb8_81llA(j), xp.m5232toPorterDuffModes9anfk8(i));
    }

    @dza
    public static final ColorFilter asAndroidColorFilter(@dza j92 j92Var) {
        return j92Var.getNativeColorFilter$ui_graphics_release();
    }

    @dza
    public static final j92 asComposeColorFilter(@dza ColorFilter colorFilter) {
        j92 s92Var;
        if (29 <= Build.VERSION.SDK_INT && gq.a(colorFilter)) {
            return b41.a.createBlendModeColorFilter(hq.a(colorFilter));
        }
        if ((colorFilter instanceof LightingColorFilter) && supportsLightingColorFilterQuery()) {
            LightingColorFilter lightingColorFilter = (LightingColorFilter) colorFilter;
            s92Var = new ts8(p92.Color(lightingColorFilter.getColorMultiply()), p92.Color(lightingColorFilter.getColorAdd()), colorFilter, null);
        } else {
            s92Var = ((colorFilter instanceof ColorMatrixColorFilter) && supportsColorMatrixQuery()) ? new s92(null, colorFilter, null) : new j92(colorFilter);
        }
        return s92Var;
    }

    public static final boolean supportsColorMatrixQuery() {
        return true;
    }

    public static final boolean supportsLightingColorFilterQuery() {
        return true;
    }
}
