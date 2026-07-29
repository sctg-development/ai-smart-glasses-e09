package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.google.android.material.progressindicator.CircularProgressIndicatorSpec;

/* JADX INFO: loaded from: classes4.dex */
public final class xx1 extends nj4<CircularProgressIndicatorSpec> {
    public int c;
    public float d;
    public float e;
    public float f;

    public xx1(@kya CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(circularProgressIndicatorSpec);
        this.c = 1;
    }

    private void drawRoundedEnd(Canvas canvas, Paint paint, float f, float f2, float f3) {
        canvas.save();
        canvas.rotate(f3);
        float f4 = this.f;
        float f5 = f / 2.0f;
        canvas.drawRoundRect(new RectF(f4 - f5, f2, f4 + f5, -f2), f2, f2, paint);
        canvas.restore();
    }

    private int getSize() {
        S s = this.a;
        return ((CircularProgressIndicatorSpec) s).g + (((CircularProgressIndicatorSpec) s).h * 2);
    }

    @Override // defpackage.nj4
    public void a(@kya Canvas canvas, @kya Paint paint) {
        int iCompositeARGBWithAlpha = ej9.compositeARGBWithAlpha(((CircularProgressIndicatorSpec) this.a).d, this.b.getAlpha());
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(iCompositeARGBWithAlpha);
        paint.setStrokeWidth(this.d);
        float f = this.f;
        canvas.drawArc(new RectF(-f, -f, f, f), 0.0f, 360.0f, false, paint);
    }

    @Override // defpackage.nj4
    public void adjustCanvas(@kya Canvas canvas, @kya Rect rect, @it5(from = 0.0d, to = 1.0d) float f) {
        float fWidth = rect.width() / getPreferredWidth();
        float fHeight = rect.height() / getPreferredHeight();
        S s = this.a;
        float f2 = (((CircularProgressIndicatorSpec) s).g / 2.0f) + ((CircularProgressIndicatorSpec) s).h;
        canvas.translate((f2 * fWidth) + rect.left, (f2 * fHeight) + rect.top);
        canvas.scale(fWidth, fHeight);
        canvas.rotate(-90.0f);
        float f3 = -f2;
        canvas.clipRect(f3, f3, f2, f2);
        S s2 = this.a;
        this.c = ((CircularProgressIndicatorSpec) s2).i == 0 ? 1 : -1;
        this.d = ((CircularProgressIndicatorSpec) s2).a * f;
        this.e = ((CircularProgressIndicatorSpec) s2).b * f;
        this.f = (((CircularProgressIndicatorSpec) s2).g - ((CircularProgressIndicatorSpec) s2).a) / 2.0f;
        if ((this.b.isShowing() && ((CircularProgressIndicatorSpec) this.a).e == 2) || (this.b.isHiding() && ((CircularProgressIndicatorSpec) this.a).f == 1)) {
            this.f += ((1.0f - f) * ((CircularProgressIndicatorSpec) this.a).a) / 2.0f;
        } else if ((this.b.isShowing() && ((CircularProgressIndicatorSpec) this.a).e == 1) || (this.b.isHiding() && ((CircularProgressIndicatorSpec) this.a).f == 2)) {
            this.f -= ((1.0f - f) * ((CircularProgressIndicatorSpec) this.a).a) / 2.0f;
        }
    }

    @Override // defpackage.nj4
    public void fillIndicator(@kya Canvas canvas, @kya Paint paint, @it5(from = 0.0d, to = 1.0d) float f, @it5(from = 0.0d, to = 1.0d) float f2, @m92 int i) {
        if (f == f2) {
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(i);
        paint.setStrokeWidth(this.d);
        int i2 = this.c;
        float f3 = f * 360.0f * i2;
        float f4 = (f2 >= f ? f2 - f : (1.0f + f2) - f) * 360.0f * i2;
        float f5 = this.f;
        canvas.drawArc(new RectF(-f5, -f5, f5, f5), f3, f4, false, paint);
        if (this.e <= 0.0f || Math.abs(f4) >= 360.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        drawRoundedEnd(canvas, paint, this.d, this.e, f3);
        drawRoundedEnd(canvas, paint, this.d, this.e, f3 + f4);
    }

    @Override // defpackage.nj4
    public int getPreferredHeight() {
        return getSize();
    }

    @Override // defpackage.nj4
    public int getPreferredWidth() {
        return getSize();
    }
}
