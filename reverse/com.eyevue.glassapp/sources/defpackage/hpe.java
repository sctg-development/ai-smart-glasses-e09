package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class hpe {
    public static final int i = 68;
    public static final int j = 20;
    public static final int k = 0;
    public static final int[] l = new int[3];
    public static final float[] m = {0.0f, 0.5f, 1.0f};
    public static final int[] n = new int[4];
    public static final float[] o = {0.0f, 0.0f, 0.5f, 1.0f};

    @kya
    public final Paint a;

    @kya
    public final Paint b;

    @kya
    public final Paint c;
    public int d;
    public int e;
    public int f;
    public final Path g;
    public final Paint h;

    public hpe() {
        this(-16777216);
    }

    public void drawCornerShadow(@kya Canvas canvas, @l1b Matrix matrix, @kya RectF rectF, int i2, float f, float f2) {
        boolean z = f2 < 0.0f;
        Path path = this.g;
        if (z) {
            int[] iArr = n;
            iArr[0] = 0;
            iArr[1] = this.f;
            iArr[2] = this.e;
            iArr[3] = this.d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i2;
            rectF.inset(f3, f3);
            int[] iArr2 = n;
            iArr2[0] = 0;
            iArr2[1] = this.d;
            iArr2[2] = this.e;
            iArr2[3] = this.f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i2 / fWidth);
        float[] fArr = o;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        this.b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, n, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.h);
        }
        canvas.drawArc(rectF, f, f2, true, this.b);
        canvas.restore();
    }

    public void drawEdgeShadow(@kya Canvas canvas, @l1b Matrix matrix, @kya RectF rectF, int i2) {
        rectF.bottom += i2;
        rectF.offset(0.0f, -i2);
        int[] iArr = l;
        iArr[0] = this.f;
        iArr[1] = this.e;
        iArr[2] = this.d;
        Paint paint = this.c;
        float f = rectF.left;
        paint.setShader(new LinearGradient(f, rectF.top, f, rectF.bottom, iArr, m, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.c);
        canvas.restore();
    }

    public void drawInnerCornerShadow(@kya Canvas canvas, @l1b Matrix matrix, @kya RectF rectF, int i2, float f, float f2, @kya float[] fArr) {
        if (f2 > 0.0f) {
            f += f2;
            f2 = -f2;
        }
        drawCornerShadow(canvas, matrix, rectF, i2, f, f2);
        Path path = this.g;
        path.rewind();
        path.moveTo(fArr[0], fArr[1]);
        path.arcTo(rectF, f, f2);
        path.close();
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        canvas.drawPath(path, this.h);
        canvas.drawPath(path, this.a);
        canvas.restore();
    }

    @kya
    public Paint getShadowPaint() {
        return this.a;
    }

    public void setShadowColor(int i2) {
        this.d = za2.setAlphaComponent(i2, 68);
        this.e = za2.setAlphaComponent(i2, 20);
        this.f = za2.setAlphaComponent(i2, 0);
        this.a.setColor(this.d);
    }

    public hpe(int i2) {
        this.g = new Path();
        Paint paint = new Paint();
        this.h = paint;
        this.a = new Paint();
        setShadowColor(i2);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.c = new Paint(paint2);
    }
}
