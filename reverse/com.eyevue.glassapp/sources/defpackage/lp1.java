package defpackage;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.text.MeasuredText;

/* JADX INFO: loaded from: classes.dex */
@smd(29)
public final class lp1 {

    @dza
    public static final lp1 a = new lp1();

    private lp1() {
    }

    @la4
    public final void disableZ(@dza Canvas canvas) {
        canvas.disableZ();
    }

    @la4
    public final void drawColor(@dza Canvas canvas, long j) {
        canvas.drawColor(j);
    }

    @la4
    public final void drawDoubleRoundRect(@dza Canvas canvas, @dza RectF rectF, float f, float f2, @dza RectF rectF2, float f3, float f4, @dza Paint paint) {
        canvas.drawDoubleRoundRect(rectF, f, f2, rectF2, f3, f4, paint);
    }

    @la4
    public final void drawRenderNode(@dza Canvas canvas, @dza RenderNode renderNode) {
        canvas.drawRenderNode(renderNode);
    }

    @la4
    public final void drawTextRun(@dza Canvas canvas, @dza MeasuredText measuredText, int i, int i2, int i3, int i4, float f, float f2, boolean z, @dza Paint paint) {
        canvas.drawTextRun(measuredText, i, i2, i3, i4, f, f2, z, paint);
    }

    @la4
    public final void enableZ(@dza Canvas canvas) {
        canvas.enableZ();
    }

    @la4
    public final void drawColor(@dza Canvas canvas, int i, @dza BlendMode blendMode) {
        canvas.drawColor(i, blendMode);
    }

    @la4
    public final void drawDoubleRoundRect(@dza Canvas canvas, @dza RectF rectF, @dza float[] fArr, @dza RectF rectF2, @dza float[] fArr2, @dza Paint paint) {
        canvas.drawDoubleRoundRect(rectF, fArr, rectF2, fArr2, paint);
    }

    @la4
    public final void drawColor(@dza Canvas canvas, long j, @dza BlendMode blendMode) {
        canvas.drawColor(j, blendMode);
    }
}
