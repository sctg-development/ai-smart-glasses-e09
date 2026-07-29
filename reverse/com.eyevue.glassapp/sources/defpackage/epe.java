package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.appcompat.graphics.drawable.DrawableWrapper;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class epe extends DrawableWrapper {
    public static final double q = Math.cos(Math.toRadians(45.0d));
    public static final float r = 1.5f;
    public static final float s = 0.25f;
    public static final float t = 0.5f;
    public static final float u = 1.0f;

    @kya
    public final Paint a;

    @kya
    public final Paint b;

    @kya
    public final RectF c;
    public float d;
    public Path e;
    public float f;
    public float g;
    public float h;
    public float i;
    public boolean j;
    public final int k;
    public final int l;
    public final int m;
    public boolean n;
    public float o;
    public boolean p;

    public epe(Context context, Drawable drawable, float f, float f2, float f3) {
        super(drawable);
        this.j = true;
        this.n = true;
        this.p = false;
        this.k = gx2.getColor(context, R.color.design_fab_shadow_start_color);
        this.l = gx2.getColor(context, R.color.design_fab_shadow_mid_color);
        this.m = gx2.getColor(context, R.color.design_fab_shadow_end_color);
        Paint paint = new Paint(5);
        this.a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.d = Math.round(f);
        this.c = new RectF();
        Paint paint2 = new Paint(paint);
        this.b = paint2;
        paint2.setAntiAlias(false);
        setShadowSize(f2, f3);
    }

    private void buildComponents(@kya Rect rect) {
        float f = this.g;
        float f2 = 1.5f * f;
        this.c.set(rect.left + f, rect.top + f2, rect.right - f, rect.bottom - f2);
        Drawable wrappedDrawable = getWrappedDrawable();
        RectF rectF = this.c;
        wrappedDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        buildShadowCorners();
    }

    private void buildShadowCorners() {
        float f = this.d;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.h;
        rectF2.inset(-f2, -f2);
        Path path = this.e;
        if (path == null) {
            this.e = new Path();
        } else {
            path.reset();
        }
        this.e.setFillType(Path.FillType.EVEN_ODD);
        this.e.moveTo(-this.d, 0.0f);
        this.e.rLineTo(-this.h, 0.0f);
        this.e.arcTo(rectF2, 180.0f, 90.0f, false);
        this.e.arcTo(rectF, 270.0f, -90.0f, false);
        this.e.close();
        float f3 = -rectF2.top;
        if (f3 > 0.0f) {
            float f4 = this.d / f3;
            this.a.setShader(new RadialGradient(0.0f, 0.0f, f3, new int[]{0, this.k, this.l, this.m}, new float[]{0.0f, f4, ((1.0f - f4) / 2.0f) + f4, 1.0f}, Shader.TileMode.CLAMP));
        }
        this.b.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF2.top, new int[]{this.k, this.l, this.m}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.b.setAntiAlias(false);
    }

    public static float calculateHorizontalPadding(float f, float f2, boolean z) {
        return z ? (float) (((double) f) + ((1.0d - q) * ((double) f2))) : f;
    }

    public static float calculateVerticalPadding(float f, float f2, boolean z) {
        return z ? (float) (((double) (f * 1.5f)) + ((1.0d - q) * ((double) f2))) : f * 1.5f;
    }

    private void drawShadow(@kya Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(this.o, this.c.centerX(), this.c.centerY());
        float f = this.d;
        float f2 = (-f) - this.h;
        float f3 = f * 2.0f;
        boolean z = this.c.width() - f3 > 0.0f;
        boolean z2 = this.c.height() - f3 > 0.0f;
        float f4 = this.i;
        float f5 = f / ((f4 - (0.5f * f4)) + f);
        float f6 = f / ((f4 - (0.25f * f4)) + f);
        float f7 = f / ((f4 - (f4 * 1.0f)) + f);
        int iSave2 = canvas.save();
        RectF rectF = this.c;
        canvas.translate(rectF.left + f, rectF.top + f);
        canvas.scale(f5, f6);
        canvas.drawPath(this.e, this.a);
        if (z) {
            canvas.scale(1.0f / f5, 1.0f);
            canvas.drawRect(0.0f, f2, this.c.width() - f3, -this.d, this.b);
        }
        canvas.restoreToCount(iSave2);
        int iSave3 = canvas.save();
        RectF rectF2 = this.c;
        canvas.translate(rectF2.right - f, rectF2.bottom - f);
        canvas.scale(f5, f7);
        canvas.rotate(180.0f);
        canvas.drawPath(this.e, this.a);
        if (z) {
            canvas.scale(1.0f / f5, 1.0f);
            canvas.drawRect(0.0f, f2, this.c.width() - f3, (-this.d) + this.h, this.b);
        }
        canvas.restoreToCount(iSave3);
        int iSave4 = canvas.save();
        RectF rectF3 = this.c;
        canvas.translate(rectF3.left + f, rectF3.bottom - f);
        canvas.scale(f5, r6);
        canvas.rotate(270.0f);
        canvas.drawPath(this.e, this.a);
        if (z2) {
            canvas.scale(1.0f / f7, 1.0f);
            canvas.drawRect(0.0f, f2, this.c.height() - f3, -this.d, this.b);
        }
        canvas.restoreToCount(iSave4);
        int iSave5 = canvas.save();
        RectF rectF4 = this.c;
        canvas.translate(rectF4.right - f, rectF4.top + f);
        canvas.scale(f5, f6);
        canvas.rotate(90.0f);
        canvas.drawPath(this.e, this.a);
        if (z2) {
            canvas.scale(1.0f / f6, 1.0f);
            canvas.drawRect(0.0f, f2, this.c.height() - f3, -this.d, this.b);
        }
        canvas.restoreToCount(iSave5);
        canvas.restoreToCount(iSave);
    }

    private static int toEven(float f) {
        int iRound = Math.round(f);
        return iRound % 2 == 1 ? iRound - 1 : iRound;
    }

    public void a(Rect rect) {
        this.j = true;
    }

    public void draw(@kya Canvas canvas) {
        if (this.j) {
            buildComponents(getBounds());
            this.j = false;
        }
        drawShadow(canvas);
        super.draw(canvas);
    }

    public float getCornerRadius() {
        return this.d;
    }

    public float getMaxShadowSize() {
        return this.g;
    }

    public float getMinHeight() {
        float f = this.g;
        return (Math.max(f, this.d + ((f * 1.5f) / 2.0f)) * 2.0f) + (this.g * 1.5f * 2.0f);
    }

    public float getMinWidth() {
        float f = this.g;
        return (Math.max(f, this.d + (f / 2.0f)) * 2.0f) + (this.g * 2.0f);
    }

    public int getOpacity() {
        return -3;
    }

    public boolean getPadding(@kya Rect rect) {
        int iCeil = (int) Math.ceil(calculateVerticalPadding(this.g, this.d, this.n));
        int iCeil2 = (int) Math.ceil(calculateHorizontalPadding(this.g, this.d, this.n));
        rect.set(iCeil2, iCeil, iCeil2, iCeil);
        return true;
    }

    public float getShadowSize() {
        return this.i;
    }

    public void setAddPaddingForCorners(boolean z) {
        this.n = z;
        invalidateSelf();
    }

    public void setAlpha(int i) {
        super.setAlpha(i);
        this.a.setAlpha(i);
        this.b.setAlpha(i);
    }

    public void setCornerRadius(float f) {
        float fRound = Math.round(f);
        if (this.d == fRound) {
            return;
        }
        this.d = fRound;
        this.j = true;
        invalidateSelf();
    }

    public void setMaxShadowSize(float f) {
        setShadowSize(this.i, f);
    }

    public final void setRotation(float f) {
        if (this.o != f) {
            this.o = f;
            invalidateSelf();
        }
    }

    public void setShadowSize(float f, float f2) {
        if (f < 0.0f || f2 < 0.0f) {
            throw new IllegalArgumentException("invalid shadow size");
        }
        float even = toEven(f);
        float even2 = toEven(f2);
        if (even > even2) {
            if (!this.p) {
                this.p = true;
            }
            even = even2;
        }
        if (this.i == even && this.g == even2) {
            return;
        }
        this.i = even;
        this.g = even2;
        this.h = Math.round(even * 1.5f);
        this.f = even2;
        this.j = true;
        invalidateSelf();
    }

    public void setShadowSize(float f) {
        setShadowSize(f, this.g);
    }
}
