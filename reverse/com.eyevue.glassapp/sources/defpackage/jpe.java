package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.StateSet;
import android.view.View;
import com.blankj.utilcode.util.n;

/* JADX INFO: loaded from: classes3.dex */
public class jpe {
    public static final int a = -16;

    public static class a {
        public static final int i = 1140850688;
        public static final int j = n.v(8.0f);
        public float a = -1.0f;
        public float b = -1.0f;
        public float c = -1.0f;
        public float d = -1.0f;
        public float e = -1.0f;
        public int f = i;
        public int g = i;
        public boolean h = false;

        private float getShadowMaxSizeNormal() {
            if (this.d == -1.0f) {
                this.d = getShadowSizeNormal();
            }
            return this.d;
        }

        private float getShadowMaxSizePressed() {
            if (this.e == -1.0f) {
                this.e = getShadowSizePressed();
            }
            return this.e;
        }

        private float getShadowRadius() {
            if (this.a < 0.0f) {
                this.a = 0.0f;
            }
            return this.a;
        }

        private float getShadowSizeNormal() {
            if (this.b == -1.0f) {
                this.b = j;
            }
            return this.b;
        }

        private float getShadowSizePressed() {
            if (this.c == -1.0f) {
                this.c = getShadowSizeNormal();
            }
            return this.c;
        }

        public Drawable a(Drawable drawable) {
            if (drawable == null) {
                drawable = new ColorDrawable(0);
            }
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawable2 = drawable;
            stateListDrawable.addState(new int[]{16842919}, new c(drawable2, getShadowRadius(), getShadowSizeNormal(), getShadowMaxSizeNormal(), this.g, this.h));
            stateListDrawable.addState(StateSet.WILD_CARD, new c(drawable2, getShadowRadius(), getShadowSizePressed(), getShadowMaxSizePressed(), this.f, this.h));
            return stateListDrawable;
        }

        public a setCircle() {
            this.h = true;
            if (this.a == -1.0f) {
                return this;
            }
            throw new IllegalArgumentException("Set circle needn't set radius.");
        }

        public a setShadowColor(int i2) {
            return setShadowColor(i2, i2);
        }

        public a setShadowMaxSize(int i2) {
            return setShadowMaxSize(i2, i2);
        }

        public a setShadowRadius(float f) {
            this.a = f;
            if (this.h) {
                throw new IllegalArgumentException("Set circle needn't set radius.");
            }
            return this;
        }

        public a setShadowSize(int i2) {
            return setShadowSize(i2, i2);
        }

        public a setShadowColor(int i2, int i3) {
            this.f = i2;
            this.g = i3;
            return this;
        }

        public a setShadowMaxSize(int i2, int i3) {
            this.d = i2;
            this.e = i3;
            return this;
        }

        public a setShadowSize(int i2, int i3) {
            this.b = i2;
            this.c = i3;
            return this;
        }
    }

    public static class b extends Drawable implements Drawable.Callback {
        public Drawable a;

        public b(Drawable drawable) {
            setWrappedDrawable(drawable);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            this.a.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getChangingConfigurations() {
            return this.a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable
        public Drawable getCurrent() {
            return this.a.getCurrent();
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return this.a.getIntrinsicHeight();
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return this.a.getIntrinsicWidth();
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return this.a.getMinimumHeight();
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return this.a.getMinimumWidth();
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return this.a.getOpacity();
        }

        @Override // android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return this.a.getPadding(rect);
        }

        @Override // android.graphics.drawable.Drawable
        public int[] getState() {
            return this.a.getState();
        }

        @Override // android.graphics.drawable.Drawable
        public Region getTransparentRegion() {
            return this.a.getTransparentRegion();
        }

        public Drawable getWrappedDrawable() {
            return this.a;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public boolean isAutoMirrored() {
            return mi4.isAutoMirrored(this.a);
        }

        @Override // android.graphics.drawable.Drawable
        public boolean isStateful() {
            return this.a.isStateful();
        }

        @Override // android.graphics.drawable.Drawable
        public void jumpToCurrentState() {
            mi4.jumpToCurrentState(this.a);
        }

        @Override // android.graphics.drawable.Drawable
        public void onBoundsChange(Rect rect) {
            this.a.setBounds(rect);
        }

        @Override // android.graphics.drawable.Drawable
        public boolean onLevelChange(int i) {
            return this.a.setLevel(i);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.a.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAutoMirrored(boolean z) {
            mi4.setAutoMirrored(this.a, z);
        }

        @Override // android.graphics.drawable.Drawable
        public void setChangingConfigurations(int i) {
            this.a.setChangingConfigurations(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.a.setColorFilter(colorFilter);
        }

        @Override // android.graphics.drawable.Drawable
        public void setDither(boolean z) {
            this.a.setDither(z);
        }

        @Override // android.graphics.drawable.Drawable
        public void setFilterBitmap(boolean z) {
            this.a.setFilterBitmap(z);
        }

        @Override // android.graphics.drawable.Drawable
        public void setHotspot(float f, float f2) {
            mi4.setHotspot(this.a, f, f2);
        }

        @Override // android.graphics.drawable.Drawable
        public void setHotspotBounds(int i, int i2, int i3, int i4) {
            mi4.setHotspotBounds(this.a, i, i2, i3, i4);
        }

        @Override // android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            return this.a.setState(iArr);
        }

        @Override // android.graphics.drawable.Drawable
        public void setTint(int i) {
            mi4.setTint(this.a, i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setTintList(ColorStateList colorStateList) {
            mi4.setTintList(this.a, colorStateList);
        }

        @Override // android.graphics.drawable.Drawable
        public void setTintMode(PorterDuff.Mode mode) {
            mi4.setTintMode(this.a, mode);
        }

        @Override // android.graphics.drawable.Drawable
        public boolean setVisible(boolean z, boolean z2) {
            return super.setVisible(z, z2) || this.a.setVisible(z, z2);
        }

        public void setWrappedDrawable(Drawable drawable) {
            Drawable drawable2 = this.a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.a = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            unscheduleSelf(runnable);
        }
    }

    public static class c extends b {
        public static final double j1 = Math.cos(Math.toRadians(45.0d));
        public RectF C;
        public float F;
        public Path H;
        public float L;
        public float M;
        public float N;
        public float Q;
        public boolean X;
        public final int Y;
        public final int Z;
        public float b;
        public float c;
        public float d;
        public float e;
        public Paint f;
        public boolean g1;
        public float h1;
        public boolean i1;
        public Paint m;

        public c(Drawable drawable, float f, float f2, float f3, int i, boolean z) {
            super(drawable);
            this.b = 1.0f;
            this.c = 1.0f;
            this.d = 1.0f;
            this.e = 1.0f;
            this.X = true;
            this.g1 = false;
            this.Y = i;
            this.Z = i & 16777215;
            this.i1 = z;
            if (z) {
                this.b = 1.0f;
                this.c = 1.0f;
                this.d = 1.0f;
                this.e = 1.0f;
            }
            Paint paint = new Paint(5);
            this.f = paint;
            paint.setStyle(Paint.Style.FILL);
            this.F = Math.round(f);
            this.C = new RectF();
            Paint paint2 = new Paint(this.f);
            this.m = paint2;
            paint2.setAntiAlias(false);
            b(f2, f3);
        }

        private void buildComponents(Rect rect) {
            if (this.i1) {
                this.F = rect.width() / 2;
            }
            float f = this.M;
            float f2 = this.b * f;
            this.C.set(rect.left + f, rect.top + f2, rect.right - f, rect.bottom - f2);
            Drawable wrappedDrawable = getWrappedDrawable();
            RectF rectF = this.C;
            wrappedDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            buildShadowCorners();
        }

        private void buildShadowCorners() {
            if (!this.i1) {
                float f = this.F;
                RectF rectF = new RectF(-f, -f, f, f);
                RectF rectF2 = new RectF(rectF);
                float f2 = this.N;
                rectF2.inset(-f2, -f2);
                Path path = this.H;
                if (path == null) {
                    this.H = new Path();
                } else {
                    path.reset();
                }
                this.H.setFillType(Path.FillType.EVEN_ODD);
                this.H.moveTo(-this.F, 0.0f);
                this.H.rLineTo(-this.N, 0.0f);
                this.H.arcTo(rectF2, 180.0f, 90.0f, false);
                this.H.arcTo(rectF, 270.0f, -90.0f, false);
                this.H.close();
                float f3 = -rectF2.top;
                if (f3 > 0.0f) {
                    this.f.setShader(new RadialGradient(0.0f, 0.0f, f3, new int[]{0, this.Y, this.Z}, new float[]{0.0f, this.F / f3, 1.0f}, Shader.TileMode.CLAMP));
                }
                this.m.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF2.top, this.Y, this.Z, Shader.TileMode.CLAMP));
                this.m.setAntiAlias(false);
                return;
            }
            float fWidth = (this.C.width() / 2.0f) - 1.0f;
            float f4 = -fWidth;
            RectF rectF3 = new RectF(f4, f4, fWidth, fWidth);
            RectF rectF4 = new RectF(rectF3);
            float f5 = this.N;
            rectF4.inset(-f5, -f5);
            Path path2 = this.H;
            if (path2 == null) {
                this.H = new Path();
            } else {
                path2.reset();
            }
            this.H.setFillType(Path.FillType.EVEN_ODD);
            this.H.moveTo(f4, 0.0f);
            this.H.rLineTo(-this.N, 0.0f);
            this.H.arcTo(rectF4, 180.0f, 180.0f, false);
            this.H.arcTo(rectF4, 0.0f, 180.0f, false);
            this.H.arcTo(rectF3, 180.0f, 180.0f, false);
            this.H.arcTo(rectF3, 0.0f, 180.0f, false);
            this.H.close();
            float f6 = -rectF4.top;
            if (f6 > 0.0f) {
                this.f.setShader(new RadialGradient(0.0f, 0.0f, f6, new int[]{0, this.Y, this.Z}, new float[]{0.0f, fWidth / f6, 1.0f}, Shader.TileMode.CLAMP));
            }
        }

        private static float calculateHorizontalPadding(float f, float f2, boolean z) {
            return z ? (float) (((double) f) + ((1.0d - j1) * ((double) f2))) : f;
        }

        private float calculateVerticalPadding(float f, float f2, boolean z) {
            return z ? (float) (((double) (f * this.b)) + ((1.0d - j1) * ((double) f2))) : f * this.b;
        }

        private void drawShadow(Canvas canvas) {
            if (this.i1) {
                int iSave = canvas.save();
                canvas.translate(this.C.centerX(), this.C.centerY());
                canvas.drawPath(this.H, this.f);
                canvas.restoreToCount(iSave);
                return;
            }
            int iSave2 = canvas.save();
            canvas.rotate(this.h1, this.C.centerX(), this.C.centerY());
            float f = this.F;
            float f2 = (-f) - this.N;
            float f3 = f * 2.0f;
            boolean z = this.C.width() - f3 > 0.0f;
            boolean z2 = this.C.height() - f3 > 0.0f;
            float f4 = this.Q;
            float f5 = f4 - (this.c * f4);
            float f6 = f4 - (this.d * f4);
            float f7 = f4 - (this.e * f4);
            float f8 = f == 0.0f ? 1.0f : f / (f6 + f);
            float f9 = f == 0.0f ? 1.0f : f / (f5 + f);
            float f10 = f == 0.0f ? 1.0f : f / (f7 + f);
            int iSave3 = canvas.save();
            RectF rectF = this.C;
            canvas.translate(rectF.left + f, rectF.top + f);
            canvas.scale(f8, f9);
            canvas.drawPath(this.H, this.f);
            if (z) {
                canvas.scale(1.0f / f8, 1.0f);
                canvas.drawRect(0.0f, f2, this.C.width() - f3, -this.F, this.m);
            }
            canvas.restoreToCount(iSave3);
            int iSave4 = canvas.save();
            RectF rectF2 = this.C;
            canvas.translate(rectF2.right - f, rectF2.bottom - f);
            float f11 = f10;
            canvas.scale(f8, f11);
            canvas.rotate(180.0f);
            canvas.drawPath(this.H, this.f);
            if (z) {
                canvas.scale(1.0f / f8, 1.0f);
                canvas.drawRect(0.0f, f2, this.C.width() - f3, -this.F, this.m);
            }
            canvas.restoreToCount(iSave4);
            int iSave5 = canvas.save();
            RectF rectF3 = this.C;
            canvas.translate(rectF3.left + f, rectF3.bottom - f);
            canvas.scale(f8, f11);
            canvas.rotate(270.0f);
            canvas.drawPath(this.H, this.f);
            if (z2) {
                canvas.scale(1.0f / f11, 1.0f);
                canvas.drawRect(0.0f, f2, this.C.height() - f3, -this.F, this.m);
            }
            canvas.restoreToCount(iSave5);
            int iSave6 = canvas.save();
            RectF rectF4 = this.C;
            canvas.translate(rectF4.right - f, rectF4.top + f);
            float f12 = f9;
            canvas.scale(f8, f12);
            canvas.rotate(90.0f);
            canvas.drawPath(this.H, this.f);
            if (z2) {
                canvas.scale(1.0f / f12, 1.0f);
                canvas.drawRect(0.0f, f2, this.C.height() - f3, -this.F, this.m);
            }
            canvas.restoreToCount(iSave6);
            canvas.restoreToCount(iSave2);
        }

        private static int toEven(float f) {
            int iRound = Math.round(f);
            return iRound % 2 == 1 ? iRound - 1 : iRound;
        }

        public final void a(float f) {
            if (this.h1 != f) {
                this.h1 = f;
                invalidateSelf();
            }
        }

        public void b(float f, float f2) {
            if (f < 0.0f || f2 < 0.0f) {
                throw new IllegalArgumentException("invalid shadow size");
            }
            float even = toEven(f);
            float even2 = toEven(f2);
            if (even > even2) {
                even = even2;
            }
            if (this.Q == even && this.M == even2) {
                return;
            }
            this.Q = even;
            this.M = even2;
            this.N = Math.round(even * this.b);
            this.L = even2;
            this.X = true;
            invalidateSelf();
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.X) {
                buildComponents(getBounds());
                this.X = false;
            }
            drawShadow(canvas);
            super.draw(canvas);
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getChangingConfigurations() {
            return super.getChangingConfigurations();
        }

        public float getCornerRadius() {
            return this.F;
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ Drawable getCurrent() {
            return super.getCurrent();
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getIntrinsicHeight() {
            return super.getIntrinsicHeight();
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getIntrinsicWidth() {
            return super.getIntrinsicWidth();
        }

        public float getMaxShadowSize() {
            return this.M;
        }

        public float getMinHeight() {
            float f = this.M;
            return (Math.max(f, this.F + ((this.b * f) / 2.0f)) * 2.0f) + (this.M * this.b * 2.0f);
        }

        public float getMinWidth() {
            float f = this.M;
            return (Math.max(f, this.F + (f / 2.0f)) * 2.0f) + (this.M * 2.0f);
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getMinimumHeight() {
            return super.getMinimumHeight();
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getMinimumWidth() {
            return super.getMinimumWidth();
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            int iCeil = (int) Math.ceil(calculateVerticalPadding(this.M, this.F, this.g1));
            int iCeil2 = (int) Math.ceil(calculateHorizontalPadding(this.M, this.F, this.g1));
            rect.set(iCeil2, iCeil, iCeil2, iCeil);
            return true;
        }

        public float getShadowSize() {
            return this.Q;
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int[] getState() {
            return super.getState();
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ Region getTransparentRegion() {
            return super.getTransparentRegion();
        }

        @Override // jpe.b
        public /* bridge */ /* synthetic */ Drawable getWrappedDrawable() {
            return super.getWrappedDrawable();
        }

        @Override // jpe.b, android.graphics.drawable.Drawable.Callback
        public /* bridge */ /* synthetic */ void invalidateDrawable(Drawable drawable) {
            super.invalidateDrawable(drawable);
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
            return super.isAutoMirrored();
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ boolean isStateful() {
            return super.isStateful();
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void jumpToCurrentState() {
            super.jumpToCurrentState();
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public void onBoundsChange(Rect rect) {
            this.X = true;
        }

        @Override // jpe.b, android.graphics.drawable.Drawable.Callback
        public /* bridge */ /* synthetic */ void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            super.scheduleDrawable(drawable, runnable, j);
        }

        public void setAddPaddingForCorners(boolean z) {
            this.g1 = z;
            invalidateSelf();
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            super.setAlpha(i);
            this.f.setAlpha(i);
            this.m.setAlpha(i);
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z) {
            super.setAutoMirrored(z);
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
            super.setChangingConfigurations(i);
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
            super.setColorFilter(colorFilter);
        }

        public void setCornerRadius(float f) {
            float fRound = Math.round(f);
            if (this.F == fRound) {
                return;
            }
            this.F = fRound;
            this.X = true;
            invalidateSelf();
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setDither(boolean z) {
            super.setDither(z);
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
            super.setFilterBitmap(z);
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
            super.setHotspot(f, f2);
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
            super.setHotspotBounds(i, i2, i3, i4);
        }

        public void setMaxShadowSize(float f) {
            b(this.Q, f);
        }

        public void setShadowSize(float f) {
            b(f, this.M);
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
            return super.setState(iArr);
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setTint(int i) {
            super.setTint(i);
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setTintList(ColorStateList colorStateList) {
            super.setTintList(colorStateList);
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setTintMode(PorterDuff.Mode mode) {
            super.setTintMode(mode);
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ boolean setVisible(boolean z, boolean z2) {
            return super.setVisible(z, z2);
        }

        @Override // jpe.b
        public /* bridge */ /* synthetic */ void setWrappedDrawable(Drawable drawable) {
            super.setWrappedDrawable(drawable);
        }

        @Override // jpe.b, android.graphics.drawable.Drawable.Callback
        public /* bridge */ /* synthetic */ void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            super.unscheduleDrawable(drawable, runnable);
        }
    }

    public static void apply(View... viewArr) {
        if (viewArr == null) {
            return;
        }
        for (View view : viewArr) {
            apply(view, new a());
        }
    }

    public static void apply(View view, a aVar) {
        if (view == null || aVar == null) {
            return;
        }
        Drawable background = view.getBackground();
        Object tag = view.getTag(-16);
        if (tag instanceof Drawable) {
            vfh.setBackground(view, (Drawable) tag);
            return;
        }
        Drawable drawableA = aVar.a(background);
        vfh.setBackground(view, drawableA);
        view.setTag(-16, drawableA);
    }
}
