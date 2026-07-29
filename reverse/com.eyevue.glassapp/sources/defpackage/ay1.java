package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public class ay1 extends Drawable implements Animatable {
    public static final int F = 0;
    public static final float H = 11.0f;
    public static final float L = 3.0f;
    public static final int M = 12;
    public static final int N = 6;
    public static final int Q = 1;
    public static final float X = 7.5f;
    public static final float Y = 2.5f;
    public static final int Z = 10;
    public static final int g1 = 5;
    public static final float i1 = 0.75f;
    public static final float j1 = 0.5f;
    public static final int k1 = 1332;
    public static final float l1 = 216.0f;
    public static final float m1 = 0.8f;
    public static final float n1 = 0.01f;
    public static final float o1 = 0.20999998f;
    public final d a;
    public float b;
    public Resources c;
    public Animator d;
    public float e;
    public boolean f;
    public static final Interpolator m = new LinearInterpolator();
    public static final Interpolator C = new pe5();
    public static final int[] h1 = {-16777216};

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ d a;

        public a(d dVar) {
            this.a = dVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ay1.this.b(fFloatValue, this.a);
            ay1.this.a(fFloatValue, this.a, false);
            ay1.this.invalidateSelf();
        }
    }

    public class b implements Animator.AnimatorListener {
        public final /* synthetic */ d a;

        public b(d dVar) {
            this.a = dVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            ay1.this.a(1.0f, this.a, true);
            this.a.M();
            this.a.v();
            ay1 ay1Var = ay1.this;
            if (!ay1Var.f) {
                ay1Var.e += 1.0f;
                return;
            }
            ay1Var.f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.a.I(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ay1.this.e = 0.0f;
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public static class d {
        public final RectF a = new RectF();
        public final Paint b;
        public final Paint c;
        public final Paint d;
        public float e;
        public float f;
        public float g;
        public float h;
        public int[] i;
        public int j;
        public float k;
        public float l;
        public float m;
        public boolean n;
        public Path o;
        public float p;
        public float q;
        public int r;
        public int s;
        public int t;
        public int u;

        public d() {
            Paint paint = new Paint();
            this.b = paint;
            Paint paint2 = new Paint();
            this.c = paint2;
            Paint paint3 = new Paint();
            this.d = paint3;
            this.e = 0.0f;
            this.f = 0.0f;
            this.g = 0.0f;
            this.h = 5.0f;
            this.p = 1.0f;
            this.t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        public void A(int i) {
            this.d.setColor(i);
        }

        public void B(float f) {
            this.q = f;
        }

        public void C(int i) {
            this.u = i;
        }

        public void D(ColorFilter colorFilter) {
            this.b.setColorFilter(colorFilter);
        }

        public void E(int i) {
            this.j = i;
            this.u = this.i[i];
        }

        public void F(@kya int[] iArr) {
            this.i = iArr;
            E(0);
        }

        public void G(float f) {
            this.f = f;
        }

        public void H(float f) {
            this.g = f;
        }

        public void I(boolean z) {
            if (this.n != z) {
                this.n = z;
            }
        }

        public void J(float f) {
            this.e = f;
        }

        public void K(Paint.Cap cap) {
            this.b.setStrokeCap(cap);
        }

        public void L(float f) {
            this.h = f;
            this.b.setStrokeWidth(f);
        }

        public void M() {
            this.k = this.e;
            this.l = this.f;
            this.m = this.g;
        }

        public void a(Canvas canvas, Rect rect) {
            RectF rectF = this.a;
            float f = this.q;
            float fMin = (this.h / 2.0f) + f;
            if (f <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.r * this.p) / 2.0f, this.h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f2 = this.e;
            float f3 = this.g;
            float f4 = (f2 + f3) * 360.0f;
            float f5 = ((this.f + f3) * 360.0f) - f4;
            this.b.setColor(this.u);
            this.b.setAlpha(this.t);
            float f6 = this.h / 2.0f;
            rectF.inset(f6, f6);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.d);
            float f7 = -f6;
            rectF.inset(f7, f7);
            canvas.drawArc(rectF, f4, f5, false, this.b);
            b(canvas, f4, f5, rectF);
        }

        public void b(Canvas canvas, float f, float f2, RectF rectF) {
            if (this.n) {
                Path path = this.o;
                if (path == null) {
                    Path path2 = new Path();
                    this.o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f3 = (this.r * this.p) / 2.0f;
                this.o.moveTo(0.0f, 0.0f);
                this.o.lineTo(this.r * this.p, 0.0f);
                Path path3 = this.o;
                float f4 = this.r;
                float f5 = this.p;
                path3.lineTo((f4 * f5) / 2.0f, this.s * f5);
                this.o.offset((fMin + rectF.centerX()) - f3, rectF.centerY() + (this.h / 2.0f));
                this.o.close();
                this.c.setColor(this.u);
                this.c.setAlpha(this.t);
                canvas.save();
                canvas.rotate(f + f2, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.o, this.c);
                canvas.restore();
            }
        }

        public int c() {
            return this.t;
        }

        public float d() {
            return this.s;
        }

        public float e() {
            return this.p;
        }

        public float f() {
            return this.r;
        }

        public int g() {
            return this.d.getColor();
        }

        public float h() {
            return this.q;
        }

        public int[] i() {
            return this.i;
        }

        public float j() {
            return this.f;
        }

        public int k() {
            return this.i[l()];
        }

        public int l() {
            return (this.j + 1) % this.i.length;
        }

        public float m() {
            return this.g;
        }

        public boolean n() {
            return this.n;
        }

        public float o() {
            return this.e;
        }

        public int p() {
            return this.i[this.j];
        }

        public float q() {
            return this.l;
        }

        public float r() {
            return this.m;
        }

        public float s() {
            return this.k;
        }

        public Paint.Cap t() {
            return this.b.getStrokeCap();
        }

        public float u() {
            return this.h;
        }

        public void v() {
            E(l());
        }

        public void w() {
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 0.0f;
            J(0.0f);
            G(0.0f);
            H(0.0f);
        }

        public void x(int i) {
            this.t = i;
        }

        public void y(float f, float f2) {
            this.r = (int) f;
            this.s = (int) f2;
        }

        public void z(float f) {
            if (f != this.p) {
                this.p = f;
            }
        }
    }

    public ay1(@kya Context context) {
        this.c = ((Context) fqc.checkNotNull(context)).getResources();
        d dVar = new d();
        this.a = dVar;
        dVar.F(h1);
        setStrokeWidth(2.5f);
        setupAnimators();
    }

    private void applyFinishTranslation(float f, d dVar) {
        b(f, dVar);
        float fFloor = (float) (Math.floor(dVar.r() / 0.8f) + 1.0d);
        dVar.J(dVar.s() + (((dVar.q() - 0.01f) - dVar.s()) * f));
        dVar.G(dVar.q());
        dVar.H(dVar.r() + ((fFloor - dVar.r()) * f));
    }

    private int evaluateColorChange(float f, int i, int i2) {
        int i3 = (i >> 24) & 255;
        int i4 = (i >> 16) & 255;
        int i5 = (i >> 8) & 255;
        int i6 = i & 255;
        return ((i3 + ((int) ((((i2 >> 24) & 255) - i3) * f))) << 24) | ((i4 + ((int) ((((i2 >> 16) & 255) - i4) * f))) << 16) | ((i5 + ((int) ((((i2 >> 8) & 255) - i5) * f))) << 8) | (i6 + ((int) (f * ((i2 & 255) - i6))));
    }

    private float getRotation() {
        return this.b;
    }

    private void setRotation(float f) {
        this.b = f;
    }

    private void setSizeParameters(float f, float f2, float f3, float f4) {
        d dVar = this.a;
        float f5 = this.c.getDisplayMetrics().density;
        dVar.L(f2 * f5);
        dVar.B(f * f5);
        dVar.E(0);
        dVar.y(f3 * f5, f4 * f5);
    }

    private void setupAnimators() {
        d dVar = this.a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a(dVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(m);
        valueAnimatorOfFloat.addListener(new b(dVar));
        this.d = valueAnimatorOfFloat;
    }

    public void a(float f, d dVar, boolean z) {
        float interpolation;
        float interpolation2;
        if (this.f) {
            applyFinishTranslation(f, dVar);
            return;
        }
        if (f != 1.0f || z) {
            float fR = dVar.r();
            if (f < 0.5f) {
                interpolation = dVar.s();
                interpolation2 = (C.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fS = dVar.s() + 0.79f;
                interpolation = fS - (((1.0f - C.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fS;
            }
            float f2 = fR + (0.20999998f * f);
            float f3 = (f + this.e) * 216.0f;
            dVar.J(interpolation);
            dVar.G(interpolation2);
            dVar.H(f2);
            setRotation(f3);
        }
    }

    public void b(float f, d dVar) {
        if (f > 0.75f) {
            dVar.C(evaluateColorChange((f - 0.75f) / 0.25f, dVar.p(), dVar.k()));
        } else {
            dVar.C(dVar.p());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.b, bounds.exactCenterX(), bounds.exactCenterY());
        this.a.a(canvas, bounds);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.a.c();
    }

    public boolean getArrowEnabled() {
        return this.a.n();
    }

    public float getArrowHeight() {
        return this.a.d();
    }

    public float getArrowScale() {
        return this.a.e();
    }

    public float getArrowWidth() {
        return this.a.f();
    }

    public int getBackgroundColor() {
        return this.a.g();
    }

    public float getCenterRadius() {
        return this.a.h();
    }

    @kya
    public int[] getColorSchemeColors() {
        return this.a.i();
    }

    public float getEndTrim() {
        return this.a.j();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public float getProgressRotation() {
        return this.a.m();
    }

    public float getStartTrim() {
        return this.a.o();
    }

    @kya
    public Paint.Cap getStrokeCap() {
        return this.a.t();
    }

    public float getStrokeWidth() {
        return this.a.u();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.a.x(i);
        invalidateSelf();
    }

    public void setArrowDimensions(float f, float f2) {
        this.a.y(f, f2);
        invalidateSelf();
    }

    public void setArrowEnabled(boolean z) {
        this.a.I(z);
        invalidateSelf();
    }

    public void setArrowScale(float f) {
        this.a.z(f);
        invalidateSelf();
    }

    public void setBackgroundColor(int i) {
        this.a.A(i);
        invalidateSelf();
    }

    public void setCenterRadius(float f) {
        this.a.B(f);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.a.D(colorFilter);
        invalidateSelf();
    }

    public void setColorSchemeColors(@kya int... iArr) {
        this.a.F(iArr);
        this.a.E(0);
        invalidateSelf();
    }

    public void setProgressRotation(float f) {
        this.a.H(f);
        invalidateSelf();
    }

    public void setStartEndTrim(float f, float f2) {
        this.a.J(f);
        this.a.G(f2);
        invalidateSelf();
    }

    public void setStrokeCap(@kya Paint.Cap cap) {
        this.a.K(cap);
        invalidateSelf();
    }

    public void setStrokeWidth(float f) {
        this.a.L(f);
        invalidateSelf();
    }

    public void setStyle(int i) {
        if (i == 0) {
            setSizeParameters(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            setSizeParameters(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.d.cancel();
        this.a.M();
        if (this.a.j() != this.a.o()) {
            this.f = true;
            this.d.setDuration(666L);
            this.d.start();
        } else {
            this.a.E(0);
            this.a.w();
            this.d.setDuration(1332L);
            this.d.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.d.cancel();
        setRotation(0.0f);
        this.a.I(false);
        this.a.E(0);
        this.a.w();
        invalidateSelf();
    }
}
