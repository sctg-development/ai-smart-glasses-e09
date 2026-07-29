package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes7.dex */
public class q03 implements dng {
    public float a;
    public Shader b;
    public final RectF c = new RectF();

    public q03(@it5(from = 0.0d) float f) {
        setCornerRadiusSafely(f);
    }

    private void setCornerRadiusSafely(@it5(from = 0.0d) float f) {
        float fMax = Math.max(0.0f, f);
        if (fMax != this.a) {
            this.a = fMax;
            this.b = null;
        }
    }

    @kya
    public RectF getBounds() {
        return this.c;
    }

    @it5(from = 0.0d)
    public float getCornerRadius() {
        return this.a;
    }

    @Override // defpackage.dng
    public void onBoundsChange(Rect rect) {
        this.c.set(rect);
        this.b = null;
    }

    @Override // defpackage.dng
    public void onDraw(Canvas canvas, Paint paint, Bitmap bitmap) {
        if (this.a == 0.0f) {
            canvas.drawBitmap(bitmap, (Rect) null, this.c, paint);
            return;
        }
        if (this.b == null) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.b = new BitmapShader(bitmap, tileMode, tileMode);
            Matrix matrix = new Matrix();
            RectF rectF = this.c;
            matrix.setTranslate(rectF.left, rectF.top);
            matrix.preScale(this.c.width() / bitmap.getWidth(), this.c.height() / bitmap.getHeight());
            this.b.setLocalMatrix(matrix);
        }
        paint.setShader(this.b);
        RectF rectF2 = this.c;
        float f = this.a;
        canvas.drawRoundRect(rectF2, f, f, paint);
    }

    public void setCornerRadius(@it5(from = 0.0d) float f) {
        setCornerRadiusSafely(f);
    }
}
