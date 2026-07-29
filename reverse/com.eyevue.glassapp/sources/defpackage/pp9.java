package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class pp9 extends Drawable implements Animatable {
    public static final float N = 1080.0f;
    public static final byte Q = 0;
    public static final byte X = 1;
    public static final byte Y = 40;
    public static final float Z = 8.75f;
    public static final float g1 = 2.5f;
    public static final byte h1 = 56;
    public static final float i1 = 12.5f;
    public static final float j1 = 3.0f;
    public static final float l1 = 0.75f;
    public static final float m1 = 0.5f;
    public static final float n1 = 0.5f;
    public static final int o1 = 1332;
    public static final byte p1 = 5;
    public static final byte q1 = 10;
    public static final byte r1 = 5;
    public static final float s1 = 5.0f;
    public static final byte t1 = 12;
    public static final byte u1 = 6;
    public static final float v1 = 0.8f;
    public float C;
    public boolean F;
    public boolean H;
    public final List<Animation> a = new ArrayList();
    public final d b = new d();
    public float c;
    public View d;
    public Animation e;
    public float f;
    public float m;
    public static final Interpolator L = new LinearInterpolator();
    public static final Interpolator M = new pe5();
    public static final int[] k1 = {-16777216};

    public class a extends Animation {
        public final /* synthetic */ d a;

        public a(d dVar) {
            this.a = dVar;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            pp9 pp9Var = pp9.this;
            if (pp9Var.F) {
                pp9Var.a(f, this.a);
                return;
            }
            float fB = pp9Var.b(this.a);
            d dVar = this.a;
            float f2 = dVar.l;
            float f3 = dVar.k;
            float f4 = dVar.m;
            pp9.this.d(f, dVar);
            if (f <= 0.5f) {
                this.a.d = f3 + ((0.8f - fB) * pp9.M.getInterpolation(f / 0.5f));
            }
            if (f > 0.5f) {
                this.a.e = f2 + ((0.8f - fB) * pp9.M.getInterpolation((f - 0.5f) / 0.5f));
            }
            pp9.this.setProgressRotation(f4 + (0.25f * f));
            pp9 pp9Var2 = pp9.this;
            pp9Var2.c((f * 216.0f) + ((pp9Var2.f / 5.0f) * 1080.0f));
        }
    }

    public class b implements Animation.AnimationListener {
        public final /* synthetic */ d a;

        public b(d dVar) {
            this.a = dVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            this.a.storeOriginals();
            this.a.goToNextColor();
            d dVar = this.a;
            dVar.d = dVar.e;
            pp9 pp9Var = pp9.this;
            if (!pp9Var.F) {
                pp9Var.f = (pp9Var.f + 1.0f) % 5.0f;
                return;
            }
            pp9Var.F = false;
            animation.setDuration(1332L);
            pp9.this.showArrow(false);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            pp9.this.f = 0.0f;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public class d {
        public final RectF a = new RectF();
        public final Paint b;
        public final Paint c;
        public float d;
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
        public double q;
        public int r;
        public int s;
        public int t;

        public d() {
            Paint paint = new Paint();
            this.b = paint;
            Paint paint2 = new Paint();
            this.c = paint2;
            this.d = 0.0f;
            this.e = 0.0f;
            this.f = 0.0f;
            this.g = 5.0f;
            this.h = 2.5f;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
        }

        private void drawTriangle(Canvas canvas, float f, float f2, Rect rect) {
            if (this.n) {
                Path path = this.o;
                if (path == null) {
                    Path path2 = new Path();
                    this.o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float f3 = (((int) this.h) / 2) * this.p;
                float fCos = (float) ((this.q * Math.cos(0.0d)) + ((double) rect.exactCenterX()));
                float fSin = (float) ((this.q * Math.sin(0.0d)) + ((double) rect.exactCenterY()));
                this.o.moveTo(0.0f, 0.0f);
                this.o.lineTo(this.r * this.p, 0.0f);
                Path path3 = this.o;
                float f4 = this.r;
                float f5 = this.p;
                path3.lineTo((f4 * f5) / 2.0f, this.s * f5);
                this.o.offset(fCos - f3, fSin);
                this.o.close();
                this.c.setColor(this.t);
                canvas.rotate((f + f2) - 5.0f, rect.exactCenterX(), rect.exactCenterY());
                canvas.drawPath(this.o, this.c);
            }
        }

        private int getNextColorIndex() {
            return (this.j + 1) % this.i.length;
        }

        public void draw(Canvas canvas, Rect rect) {
            RectF rectF = this.a;
            rectF.set(rect);
            float f = this.h;
            rectF.inset(f, f);
            float f2 = this.d;
            float f3 = this.f;
            float f4 = (f2 + f3) * 360.0f;
            float f5 = ((this.e + f3) * 360.0f) - f4;
            if (f5 != 0.0f) {
                this.b.setColor(this.t);
                canvas.drawArc(rectF, f4, f5, false, this.b);
            }
            drawTriangle(canvas, f4, f5, rect);
        }

        public int getNextColor() {
            return this.i[getNextColorIndex()];
        }

        public int getStartingColor() {
            return this.i[this.j];
        }

        public void goToNextColor() {
            setColorIndex(getNextColorIndex());
        }

        public void resetOriginals() {
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 0.0f;
            this.d = 0.0f;
            this.e = 0.0f;
            this.f = 0.0f;
        }

        public void setColorIndex(int i) {
            this.j = i;
            this.t = this.i[i];
        }

        public void setInsets(int i, int i2) {
            float fMin = Math.min(i, i2);
            double d = this.q;
            this.h = (float) ((d <= 0.0d || fMin < 0.0f) ? Math.ceil(this.g / 2.0f) : ((double) (fMin / 2.0f)) - d);
        }

        public void storeOriginals() {
            this.k = this.d;
            this.l = this.e;
            this.m = this.f;
        }
    }

    public pp9(View view) {
        this.d = view;
        setColorSchemeColors(k1);
        updateSizes(1);
        setupAnimators();
    }

    private int evaluateColorChange(float f, int i, int i2) {
        int i3 = (i >> 24) & 255;
        int i4 = (i >> 16) & 255;
        int i5 = (i >> 8) & 255;
        int i6 = i & 255;
        return ((i3 + ((int) ((((i2 >> 24) & 255) - i3) * f))) << 24) | ((i4 + ((int) ((((i2 >> 16) & 255) - i4) * f))) << 16) | ((i5 + ((int) ((((i2 >> 8) & 255) - i5) * f))) << 8) | (i6 + ((int) (f * ((i2 & 255) - i6))));
    }

    private void setSizeParameters(int i, int i2, float f, float f2, float f3, float f4) {
        float f5 = Resources.getSystem().getDisplayMetrics().density;
        this.m = i * f5;
        this.C = i2 * f5;
        this.b.setColorIndex(0);
        float f6 = f2 * f5;
        this.b.b.setStrokeWidth(f6);
        d dVar = this.b;
        dVar.g = f6;
        dVar.q = f * f5;
        dVar.r = (int) (f3 * f5);
        dVar.s = (int) (f4 * f5);
        dVar.setInsets((int) this.m, (int) this.C);
        invalidateSelf();
    }

    private void setupAnimators() {
        d dVar = this.b;
        a aVar = new a(dVar);
        aVar.setRepeatCount(-1);
        aVar.setRepeatMode(1);
        aVar.setInterpolator(L);
        aVar.setAnimationListener(new b(dVar));
        this.e = aVar;
    }

    public void a(float f, d dVar) {
        d(f, dVar);
        float fFloor = (float) (Math.floor(dVar.m / 0.8f) + 1.0d);
        float fB = b(dVar);
        float f2 = dVar.k;
        float f3 = dVar.l;
        setStartEndTrim(f2 + (((f3 - fB) - f2) * f), f3);
        float f4 = dVar.m;
        setProgressRotation(f4 + ((fFloor - f4) * f));
    }

    public float b(d dVar) {
        return (float) Math.toRadians(((double) dVar.g) / (dVar.q * 6.283185307179586d));
    }

    public void c(float f) {
        this.c = f;
        invalidateSelf();
    }

    public void d(float f, d dVar) {
        if (f > 0.75f) {
            dVar.t = evaluateColorChange((f - 0.75f) / 0.25f, dVar.getStartingColor(), dVar.getNextColor());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@kya Canvas canvas) {
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.rotate(this.c, bounds.exactCenterX(), bounds.exactCenterY());
        this.b.draw(canvas, bounds);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.C;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) this.m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.H;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    public void setArrowScale(float f) {
        d dVar = this.b;
        if (dVar.p != f) {
            dVar.p = f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.b.b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setColorSchemeColors(@m92 int... iArr) {
        d dVar = this.b;
        dVar.i = iArr;
        dVar.setColorIndex(0);
    }

    public void setProgressRotation(float f) {
        this.b.f = f;
        invalidateSelf();
    }

    public void setStartEndTrim(float f, float f2) {
        d dVar = this.b;
        dVar.d = f;
        dVar.e = f2;
        invalidateSelf();
    }

    public void showArrow(boolean z) {
        d dVar = this.b;
        if (dVar.n != z) {
            dVar.n = z;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.H) {
            return;
        }
        this.e.reset();
        this.b.storeOriginals();
        d dVar = this.b;
        if (dVar.e != dVar.d) {
            this.F = true;
            this.e.setDuration(666L);
            this.d.startAnimation(this.e);
        } else {
            dVar.setColorIndex(0);
            this.b.resetOriginals();
            this.e.setDuration(1332L);
            this.d.startAnimation(this.e);
        }
        this.H = true;
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.H) {
            this.d.clearAnimation();
            this.b.setColorIndex(0);
            this.b.resetOriginals();
            showArrow(false);
            c(0.0f);
            this.H = false;
        }
    }

    public void updateSizes(int i) {
        if (i == 0) {
            setSizeParameters(56, 56, 12.5f, 3.0f, 12.0f, 6.0f);
        } else {
            setSizeParameters(40, 40, 8.75f, 2.5f, 10.0f, 5.0f);
        }
    }
}
