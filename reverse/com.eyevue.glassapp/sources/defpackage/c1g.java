package defpackage;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderNode;
import android.graphics.fonts.Font;
import android.graphics.text.MeasuredText;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class c1g extends Canvas {
    public static final int b = 8;
    public Canvas a;

    @Override // android.graphics.Canvas
    @smd(26)
    public boolean clipOutPath(@dza Path path) {
        fp1 fp1Var = fp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return fp1Var.clipOutPath(canvas, path);
    }

    @Override // android.graphics.Canvas
    @smd(26)
    public boolean clipOutRect(@dza RectF rectF) {
        fp1 fp1Var = fp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return fp1Var.clipOutRect(canvas, rectF);
    }

    @Override // android.graphics.Canvas
    @qz3(message = "Deprecated in Java")
    public boolean clipPath(@dza Path path, @dza Region.Op op) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.clipPath(path, op);
    }

    @Override // android.graphics.Canvas
    @qz3(message = "Deprecated in Java")
    public boolean clipRect(@dza RectF rectF, @dza Region.Op op) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.clipRect(rectF, op);
    }

    @Override // android.graphics.Canvas
    public void concat(@k1b Matrix matrix) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.concat(matrix);
    }

    @Override // android.graphics.Canvas
    @smd(29)
    public void disableZ() {
        lp1 lp1Var = lp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        lp1Var.disableZ(canvas);
    }

    @Override // android.graphics.Canvas
    public void drawARGB(int i, int i2, int i3, int i4) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawARGB(i, i2, i3, i4);
    }

    @Override // android.graphics.Canvas
    public void drawArc(@dza RectF rectF, float f, float f2, boolean z, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawArc(rectF, f, f2, z, paint);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(@dza Bitmap bitmap, float f, float f2, @k1b Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawBitmap(bitmap, f, f2, paint);
    }

    @Override // android.graphics.Canvas
    public void drawBitmapMesh(@dza Bitmap bitmap, int i, int i2, @dza float[] fArr, int i3, @k1b int[] iArr, int i4, @k1b Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawBitmapMesh(bitmap, i, i2, fArr, i3, iArr, i4, paint);
    }

    @Override // android.graphics.Canvas
    public void drawCircle(float f, float f2, float f3, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawCircle(f, f2, f3, paint);
    }

    @Override // android.graphics.Canvas
    public void drawColor(int i) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawColor(i);
    }

    @Override // android.graphics.Canvas
    @smd(29)
    public void drawDoubleRoundRect(@dza RectF rectF, float f, float f2, @dza RectF rectF2, float f3, float f4, @dza Paint paint) {
        lp1 lp1Var = lp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        lp1Var.drawDoubleRoundRect(canvas, rectF, f, f2, rectF2, f3, f4, paint);
    }

    @Override // android.graphics.Canvas
    @smd(31)
    public void drawGlyphs(@dza int[] iArr, int i, @dza float[] fArr, int i2, int i3, @dza Font font, @dza Paint paint) {
        tp1 tp1Var = tp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        tp1Var.drawGlyphs(canvas, iArr, i, fArr, i2, i3, font, paint);
    }

    @Override // android.graphics.Canvas
    public void drawLine(float f, float f2, float f3, float f4, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawLine(f, f2, f3, f4, paint);
    }

    @Override // android.graphics.Canvas
    public void drawLines(@dza float[] fArr, int i, int i2, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawLines(fArr, i, i2, paint);
    }

    @Override // android.graphics.Canvas
    public void drawOval(@dza RectF rectF, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawOval(rectF, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPaint(@dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawPaint(paint);
    }

    @Override // android.graphics.Canvas
    @smd(31)
    public void drawPatch(@dza NinePatch ninePatch, @dza Rect rect, @k1b Paint paint) {
        tp1 tp1Var = tp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        tp1Var.drawPatch(canvas, ninePatch, rect, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPath(@dza Path path, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawPath(path, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPicture(@dza Picture picture) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawPicture(picture);
    }

    @Override // android.graphics.Canvas
    public void drawPoint(float f, float f2, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawPoint(f, f2, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPoints(@k1b float[] fArr, int i, int i2, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawPoints(fArr, i, i2, paint);
    }

    @Override // android.graphics.Canvas
    @qz3(message = "Deprecated in Java")
    public void drawPosText(@dza char[] cArr, int i, int i2, @dza float[] fArr, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawPosText(cArr, i, i2, fArr, paint);
    }

    @Override // android.graphics.Canvas
    public void drawRGB(int i, int i2, int i3) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawRGB(i, i2, i3);
    }

    @Override // android.graphics.Canvas
    public void drawRect(@dza RectF rectF, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawRect(rectF, paint);
    }

    @Override // android.graphics.Canvas
    @smd(29)
    public void drawRenderNode(@dza RenderNode renderNode) {
        lp1 lp1Var = lp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        lp1Var.drawRenderNode(canvas, renderNode);
    }

    @Override // android.graphics.Canvas
    public void drawRoundRect(@dza RectF rectF, float f, float f2, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawRoundRect(rectF, f, f2, paint);
    }

    @Override // android.graphics.Canvas
    public void drawText(@dza char[] cArr, int i, int i2, float f, float f2, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawText(cArr, i, i2, f, f2, paint);
    }

    @Override // android.graphics.Canvas
    public void drawTextOnPath(@dza char[] cArr, int i, int i2, @dza Path path, float f, float f2, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawTextOnPath(cArr, i, i2, path, f, f2, paint);
    }

    @Override // android.graphics.Canvas
    @smd(23)
    public void drawTextRun(@dza char[] cArr, int i, int i2, int i3, int i4, float f, float f2, boolean z, @dza Paint paint) {
        ep1 ep1Var = ep1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        ep1Var.drawTextRun(canvas, cArr, i, i2, i3, i4, f, f2, z, paint);
    }

    @Override // android.graphics.Canvas
    public void drawVertices(@dza Canvas.VertexMode vertexMode, int i, @dza float[] fArr, int i2, @k1b float[] fArr2, int i3, @k1b int[] iArr, int i4, @k1b short[] sArr, int i5, int i6, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawVertices(vertexMode, i, fArr, i2, fArr2, i3, iArr, i4, sArr, i5, i6, paint);
    }

    @Override // android.graphics.Canvas
    @smd(29)
    public void enableZ() {
        lp1 lp1Var = lp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        lp1Var.enableZ(canvas);
    }

    @Override // android.graphics.Canvas
    public boolean getClipBounds(@dza Rect rect) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        boolean clipBounds = canvas.getClipBounds(rect);
        if (clipBounds) {
            rect.set(0, 0, rect.width(), Integer.MAX_VALUE);
        }
        return clipBounds;
    }

    @Override // android.graphics.Canvas
    public int getDensity() {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.getDensity();
    }

    @Override // android.graphics.Canvas
    @k1b
    public DrawFilter getDrawFilter() {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.getDrawFilter();
    }

    @Override // android.graphics.Canvas
    public int getHeight() {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.getHeight();
    }

    @Override // android.graphics.Canvas
    @qz3(message = "Deprecated in Java")
    public void getMatrix(@dza Matrix matrix) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.getMatrix(matrix);
    }

    @Override // android.graphics.Canvas
    public int getMaximumBitmapHeight() {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.getMaximumBitmapHeight();
    }

    @Override // android.graphics.Canvas
    public int getMaximumBitmapWidth() {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.getMaximumBitmapWidth();
    }

    @Override // android.graphics.Canvas
    public int getSaveCount() {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.getSaveCount();
    }

    @Override // android.graphics.Canvas
    public int getWidth() {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.getWidth();
    }

    @Override // android.graphics.Canvas
    public boolean isOpaque() {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.isOpaque();
    }

    @Override // android.graphics.Canvas
    @qz3(message = "Deprecated in Java")
    public boolean quickReject(@dza RectF rectF, @dza Canvas.EdgeType edgeType) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.quickReject(rectF, edgeType);
    }

    @Override // android.graphics.Canvas
    public void restore() {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.restore();
    }

    @Override // android.graphics.Canvas
    public void restoreToCount(int i) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.restoreToCount(i);
    }

    @Override // android.graphics.Canvas
    public void rotate(float f) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.rotate(f);
    }

    @Override // android.graphics.Canvas
    public int save() {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.save();
    }

    @Override // android.graphics.Canvas
    @qz3(message = "Deprecated in Java")
    public int saveLayer(@k1b RectF rectF, @k1b Paint paint, int i) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.saveLayer(rectF, paint, i);
    }

    @Override // android.graphics.Canvas
    @qz3(message = "Deprecated in Java")
    public int saveLayerAlpha(@k1b RectF rectF, int i, int i2) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.saveLayerAlpha(rectF, i, i2);
    }

    @Override // android.graphics.Canvas
    public void scale(float f, float f2) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.scale(f, f2);
    }

    @Override // android.graphics.Canvas
    public void setBitmap(@k1b Bitmap bitmap) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.setBitmap(bitmap);
    }

    public final void setCanvas(@dza Canvas canvas) {
        this.a = canvas;
    }

    @Override // android.graphics.Canvas
    public void setDensity(int i) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.setDensity(i);
    }

    @Override // android.graphics.Canvas
    public void setDrawFilter(@k1b DrawFilter drawFilter) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.setDrawFilter(drawFilter);
    }

    @Override // android.graphics.Canvas
    public void setMatrix(@k1b Matrix matrix) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.setMatrix(matrix);
    }

    @Override // android.graphics.Canvas
    public void skew(float f, float f2) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.skew(f, f2);
    }

    @Override // android.graphics.Canvas
    public void translate(float f, float f2) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.translate(f, f2);
    }

    @Override // android.graphics.Canvas
    @smd(26)
    public boolean clipOutRect(@dza Rect rect) {
        fp1 fp1Var = fp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return fp1Var.clipOutRect(canvas, rect);
    }

    @Override // android.graphics.Canvas
    public boolean clipPath(@dza Path path) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.clipPath(path);
    }

    @Override // android.graphics.Canvas
    @qz3(message = "Deprecated in Java")
    public boolean clipRect(@dza Rect rect, @dza Region.Op op) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.clipRect(rect, op);
    }

    @Override // android.graphics.Canvas
    public void drawArc(float f, float f2, float f3, float f4, float f5, float f6, boolean z, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawArc(f, f2, f3, f4, f5, f6, z, paint);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(@dza Bitmap bitmap, @k1b Rect rect, @dza RectF rectF, @k1b Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawBitmap(bitmap, rect, rectF, paint);
    }

    @Override // android.graphics.Canvas
    @smd(29)
    public void drawColor(long j) {
        lp1 lp1Var = lp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        lp1Var.drawColor(canvas, j);
    }

    @Override // android.graphics.Canvas
    public void drawLines(@dza float[] fArr, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawLines(fArr, paint);
    }

    @Override // android.graphics.Canvas
    public void drawOval(float f, float f2, float f3, float f4, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawOval(f, f2, f3, f4, paint);
    }

    @Override // android.graphics.Canvas
    @smd(31)
    public void drawPatch(@dza NinePatch ninePatch, @dza RectF rectF, @k1b Paint paint) {
        tp1 tp1Var = tp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        tp1Var.drawPatch(canvas, ninePatch, rectF, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPicture(@dza Picture picture, @dza RectF rectF) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawPicture(picture, rectF);
    }

    @Override // android.graphics.Canvas
    public void drawPoints(@dza float[] fArr, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawPoints(fArr, paint);
    }

    @Override // android.graphics.Canvas
    @qz3(message = "Deprecated in Java")
    public void drawPosText(@dza String str, @dza float[] fArr, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawPosText(str, fArr, paint);
    }

    @Override // android.graphics.Canvas
    public void drawRect(@dza Rect rect, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawRect(rect, paint);
    }

    @Override // android.graphics.Canvas
    public void drawRoundRect(float f, float f2, float f3, float f4, float f5, float f6, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawRoundRect(f, f2, f3, f4, f5, f6, paint);
    }

    @Override // android.graphics.Canvas
    public void drawText(@dza String str, float f, float f2, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawText(str, f, f2, paint);
    }

    @Override // android.graphics.Canvas
    public void drawTextOnPath(@dza String str, @dza Path path, float f, float f2, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawTextOnPath(str, path, f, f2, paint);
    }

    @Override // android.graphics.Canvas
    @smd(30)
    public boolean quickReject(@dza RectF rectF) {
        pp1 pp1Var = pp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return pp1Var.quickReject(canvas, rectF);
    }

    @Override // android.graphics.Canvas
    public int saveLayer(@k1b RectF rectF, @k1b Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.saveLayer(rectF, paint);
    }

    @Override // android.graphics.Canvas
    public int saveLayerAlpha(@k1b RectF rectF, int i) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.saveLayerAlpha(rectF, i);
    }

    @Override // android.graphics.Canvas
    @smd(26)
    public boolean clipOutRect(float f, float f2, float f3, float f4) {
        fp1 fp1Var = fp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return fp1Var.clipOutRect(canvas, f, f2, f3, f4);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(@dza RectF rectF) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.clipRect(rectF);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(@dza Bitmap bitmap, @k1b Rect rect, @dza Rect rect2, @k1b Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawBitmap(bitmap, rect, rect2, paint);
    }

    @Override // android.graphics.Canvas
    public void drawColor(int i, @dza PorterDuff.Mode mode) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawColor(i, mode);
    }

    @Override // android.graphics.Canvas
    public void drawPicture(@dza Picture picture, @dza Rect rect) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawPicture(picture, rect);
    }

    @Override // android.graphics.Canvas
    public void drawRect(float f, float f2, float f3, float f4, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawRect(f, f2, f3, f4, paint);
    }

    @Override // android.graphics.Canvas
    public void drawText(@dza String str, int i, int i2, float f, float f2, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawText(str, i, i2, f, f2, paint);
    }

    @Override // android.graphics.Canvas
    @qz3(message = "Deprecated in Java")
    public boolean quickReject(@dza Path path, @dza Canvas.EdgeType edgeType) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.quickReject(path, edgeType);
    }

    @Override // android.graphics.Canvas
    @qz3(message = "Deprecated in Java")
    public int saveLayer(float f, float f2, float f3, float f4, @k1b Paint paint, int i) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.saveLayer(f, f2, f3, f4, paint, i);
    }

    @Override // android.graphics.Canvas
    @qz3(message = "Deprecated in Java")
    public int saveLayerAlpha(float f, float f2, float f3, float f4, int i, int i2) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.saveLayerAlpha(f, f2, f3, f4, i, i2);
    }

    @Override // android.graphics.Canvas
    @smd(26)
    public boolean clipOutRect(int i, int i2, int i3, int i4) {
        fp1 fp1Var = fp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return fp1Var.clipOutRect(canvas, i, i2, i3, i4);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(@dza Rect rect) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.clipRect(rect);
    }

    @Override // android.graphics.Canvas
    @qz3(message = "Deprecated in Java")
    public void drawBitmap(@dza int[] iArr, int i, int i2, float f, float f2, int i3, int i4, boolean z, @k1b Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawBitmap(iArr, i, i2, f, f2, i3, i4, z, paint);
    }

    @Override // android.graphics.Canvas
    @smd(29)
    public void drawColor(int i, @dza BlendMode blendMode) {
        lp1 lp1Var = lp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        lp1Var.drawColor(canvas, i, blendMode);
    }

    @Override // android.graphics.Canvas
    @smd(29)
    public void drawDoubleRoundRect(@dza RectF rectF, @dza float[] fArr, @dza RectF rectF2, @dza float[] fArr2, @dza Paint paint) {
        lp1 lp1Var = lp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        lp1Var.drawDoubleRoundRect(canvas, rectF, fArr, rectF2, fArr2, paint);
    }

    @Override // android.graphics.Canvas
    public void drawText(@dza CharSequence charSequence, int i, int i2, float f, float f2, @dza Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawText(charSequence, i, i2, f, f2, paint);
    }

    @Override // android.graphics.Canvas
    @smd(23)
    public void drawTextRun(@dza CharSequence charSequence, int i, int i2, int i3, int i4, float f, float f2, boolean z, @dza Paint paint) {
        ep1 ep1Var = ep1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        ep1Var.drawTextRun(canvas, charSequence, i, i2, i3, i4, f, f2, z, paint);
    }

    @Override // android.graphics.Canvas
    @smd(30)
    public boolean quickReject(@dza Path path) {
        pp1 pp1Var = pp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return pp1Var.quickReject(canvas, path);
    }

    @Override // android.graphics.Canvas
    public int saveLayer(float f, float f2, float f3, float f4, @k1b Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.saveLayer(f, f2, f3, f4, paint);
    }

    @Override // android.graphics.Canvas
    public int saveLayerAlpha(float f, float f2, float f3, float f4, int i) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.saveLayerAlpha(f, f2, f3, f4, i);
    }

    @Override // android.graphics.Canvas
    @qz3(message = "Deprecated in Java")
    public boolean clipRect(float f, float f2, float f3, float f4, @dza Region.Op op) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.clipRect(f, f2, f3, f4, op);
    }

    @Override // android.graphics.Canvas
    @qz3(message = "Deprecated in Java")
    public void drawBitmap(@dza int[] iArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z, @k1b Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawBitmap(iArr, i, i2, i3, i4, i5, i6, z, paint);
    }

    @Override // android.graphics.Canvas
    @smd(29)
    public void drawColor(long j, @dza BlendMode blendMode) {
        lp1 lp1Var = lp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        lp1Var.drawColor(canvas, j, blendMode);
    }

    @Override // android.graphics.Canvas
    @qz3(message = "Deprecated in Java")
    public boolean quickReject(float f, float f2, float f3, float f4, @dza Canvas.EdgeType edgeType) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.quickReject(f, f2, f3, f4, edgeType);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(float f, float f2, float f3, float f4) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.clipRect(f, f2, f3, f4);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(@dza Bitmap bitmap, @dza Matrix matrix, @k1b Paint paint) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        canvas.drawBitmap(bitmap, matrix, paint);
    }

    @Override // android.graphics.Canvas
    @smd(30)
    public boolean quickReject(float f, float f2, float f3, float f4) {
        pp1 pp1Var = pp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return pp1Var.quickReject(canvas, f, f2, f3, f4);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(int i, int i2, int i3, int i4) {
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        return canvas.clipRect(i, i2, i3, i4);
    }

    @Override // android.graphics.Canvas
    @smd(29)
    public void drawTextRun(@dza MeasuredText measuredText, int i, int i2, int i3, int i4, float f, float f2, boolean z, @dza Paint paint) {
        lp1 lp1Var = lp1.a;
        Canvas canvas = this.a;
        if (canvas == null) {
            t08.throwUninitializedPropertyAccessException("nativeCanvas");
            canvas = null;
        }
        lp1Var.drawTextRun(canvas, measuredText, i, i2, i3, i4, f, f2, z, paint);
    }
}
