package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class q91 extends Drawable {
    public static final float q = 1.3333f;

    @kya
    public final Paint b;

    @a64
    public float h;

    @m92
    public int i;

    @m92
    public int j;

    @m92
    public int k;

    @m92
    public int l;

    @m92
    public int m;
    public mpe o;

    @l1b
    public ColorStateList p;
    public final npe a = npe.getInstance();
    public final Path c = new Path();
    public final Rect d = new Rect();
    public final RectF e = new RectF();
    public final RectF f = new RectF();
    public final b g = new b();
    public boolean n = true;

    public class b extends Drawable.ConstantState {
        private b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @kya
        public Drawable newDrawable() {
            return q91.this;
        }
    }

    public q91(mpe mpeVar) {
        this.o = mpeVar;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @kya
    private Shader createGradientShader() {
        Rect rect = this.d;
        copyBounds(rect);
        float fHeight = this.h / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{za2.compositeColors(this.i, this.m), za2.compositeColors(this.j, this.m), za2.compositeColors(za2.setAlphaComponent(this.j, 0), this.m), za2.compositeColors(za2.setAlphaComponent(this.l, 0), this.m), za2.compositeColors(this.l, this.m), za2.compositeColors(this.k, this.m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP);
    }

    @kya
    public RectF a() {
        this.f.set(getBounds());
        return this.f;
    }

    public void b(@l1b ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.m = colorStateList.getColorForState(getState(), this.m);
        }
        this.p = colorStateList;
        this.n = true;
        invalidateSelf();
    }

    public void c(@m92 int i, @m92 int i2, @m92 int i3, @m92 int i4) {
        this.i = i;
        this.j = i2;
        this.k = i3;
        this.l = i4;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@kya Canvas canvas) {
        if (this.n) {
            this.b.setShader(createGradientShader());
            this.n = false;
        }
        float strokeWidth = this.b.getStrokeWidth() / 2.0f;
        copyBounds(this.d);
        this.e.set(this.d);
        float fMin = Math.min(this.o.getTopLeftCornerSize().getCornerSize(a()), this.e.width() / 2.0f);
        if (this.o.isRoundRect(a())) {
            this.e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.e, fMin, fMin, this.b);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @l1b
    public Drawable.ConstantState getConstantState() {
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @pxf(21)
    public void getOutline(@kya Outline outline) {
        if (this.o.isRoundRect(a())) {
            outline.setRoundRect(getBounds(), this.o.getTopLeftCornerSize().getCornerSize(a()));
        } else {
            copyBounds(this.d);
            this.e.set(this.d);
            this.a.calculatePath(this.o, 1.0f, this.e, this.c);
            fj4.setOutlineToPath(outline, this.c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@kya Rect rect) {
        if (!this.o.isRoundRect(a())) {
            return true;
        }
        int iRound = Math.round(this.h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    public mpe getShapeAppearanceModel() {
        return this.o;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.m)) != this.m) {
            this.n = true;
            this.m = colorForState;
        }
        if (this.n) {
            invalidateSelf();
        }
        return this.n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@nu7(from = 0, to = n5e.d) int i) {
        this.b.setAlpha(i);
        invalidateSelf();
    }

    public void setBorderWidth(@a64 float f) {
        if (this.h != f) {
            this.h = f;
            this.b.setStrokeWidth(f * 1.3333f);
            this.n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@l1b ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setShapeAppearanceModel(mpe mpeVar) {
        this.o = mpeVar;
        invalidateSelf();
    }
}
