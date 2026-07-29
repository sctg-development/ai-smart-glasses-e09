package defpackage;

import android.graphics.Canvas;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.fonts.Font;

/* JADX INFO: loaded from: classes.dex */
@smd(31)
public final class tp1 {

    @dza
    public static final tp1 a = new tp1();

    private tp1() {
    }

    @la4
    public final void drawGlyphs(@dza Canvas canvas, @dza int[] iArr, int i, @dza float[] fArr, int i2, int i3, @dza Font font, @dza Paint paint) {
        canvas.drawGlyphs(iArr, i, fArr, i2, i3, font, paint);
    }

    @la4
    public final void drawPatch(@dza Canvas canvas, @dza NinePatch ninePatch, @dza Rect rect, @k1b Paint paint) {
        canvas.drawPatch(ninePatch, rect, paint);
    }

    @la4
    public final void drawPatch(@dza Canvas canvas, @dza NinePatch ninePatch, @dza RectF rectF, @k1b Paint paint) {
        canvas.drawPatch(ninePatch, rectF, paint);
    }
}
