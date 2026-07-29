package com.google.android.material.carousel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import com.google.android.material.carousel.MaskableFrameLayout;
import defpackage.cy1;
import defpackage.di9;
import defpackage.dp1;
import defpackage.fpd;
import defpackage.hq9;
import defpackage.hqe;
import defpackage.kya;
import defpackage.l1b;
import defpackage.la4;
import defpackage.mkh;
import defpackage.mpe;
import defpackage.npe;
import defpackage.nrf;
import defpackage.qy;
import defpackage.r03;
import defpackage.s;
import defpackage.smd;
import defpackage.umb;

/* JADX INFO: loaded from: classes4.dex */
public class MaskableFrameLayout extends FrameLayout implements di9, hqe {
    public float a;
    public final RectF b;

    @l1b
    public umb c;

    @kya
    public mpe d;
    public final b e;

    @l1b
    public Boolean f;

    public static abstract class b {
        public boolean a;

        @l1b
        public mpe b;
        public RectF c;
        public final Path d;

        private b() {
            this.a = false;
            this.c = new RectF();
            this.d = new Path();
        }

        private void updateShapePath() {
            if (this.c.isEmpty() || this.b == null) {
                return;
            }
            npe.getInstance().calculatePath(this.b, 1.0f, this.c, this.d);
        }

        public abstract void a(View view);

        public boolean b() {
            return this.a;
        }

        public void c(Canvas canvas, dp1.a aVar) {
            if (!shouldUseCompatClipping() || this.d.isEmpty()) {
                aVar.run(canvas);
                return;
            }
            canvas.save();
            canvas.clipPath(this.d);
            aVar.run(canvas);
            canvas.restore();
        }

        public void d(View view, RectF rectF) {
            this.c = rectF;
            updateShapePath();
            a(view);
        }

        public void e(View view, @kya mpe mpeVar) {
            this.b = mpeVar;
            updateShapePath();
            a(view);
        }

        public void f(View view, boolean z) {
            if (z != this.a) {
                this.a = z;
                a(view);
            }
        }

        public abstract boolean shouldUseCompatClipping();
    }

    public static class c extends b {
        private c() {
            super();
        }

        @Override // com.google.android.material.carousel.MaskableFrameLayout.b
        public void a(View view) {
            if (this.b == null || this.c.isEmpty() || !shouldUseCompatClipping()) {
                return;
            }
            view.invalidate();
        }

        @Override // com.google.android.material.carousel.MaskableFrameLayout.b
        public boolean shouldUseCompatClipping() {
            return true;
        }
    }

    @smd(22)
    public static class d extends b {
        public boolean e;

        public class a extends ViewOutlineProvider {
            public a() {
            }

            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                d dVar = d.this;
                if (dVar.b == null || dVar.c.isEmpty()) {
                    return;
                }
                d dVar2 = d.this;
                RectF rectF = dVar2.c;
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, dVar2.getCornerRadiusFromShapeAppearance(dVar2.b, rectF));
            }
        }

        public d(View view) {
            super();
            this.e = false;
            initMaskOutlineProvider(view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float getCornerRadiusFromShapeAppearance(@kya mpe mpeVar, @kya RectF rectF) {
            return mpeVar.getTopRightCornerSize().getCornerSize(rectF);
        }

        @la4
        private void initMaskOutlineProvider(View view) {
            view.setOutlineProvider(new a());
        }

        private void updateIsShapeRoundRect() {
            mpe mpeVar;
            if (this.c.isEmpty() || (mpeVar = this.b) == null) {
                return;
            }
            this.e = mpeVar.isRoundRect(this.c);
        }

        @Override // com.google.android.material.carousel.MaskableFrameLayout.b
        public void a(View view) {
            updateIsShapeRoundRect();
            view.setClipToOutline(!shouldUseCompatClipping());
            if (shouldUseCompatClipping()) {
                view.invalidate();
            } else {
                view.invalidateOutline();
            }
        }

        @Override // com.google.android.material.carousel.MaskableFrameLayout.b
        public boolean shouldUseCompatClipping() {
            return !this.e || this.a;
        }
    }

    @smd(33)
    public static class e extends b {

        public class a extends ViewOutlineProvider {
            public a() {
            }

            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                if (e.this.d.isEmpty()) {
                    return;
                }
                outline.setPath(e.this.d);
            }
        }

        public e(View view) {
            super();
            initMaskOutlineProvider(view);
        }

        @la4
        private void initMaskOutlineProvider(View view) {
            view.setOutlineProvider(new a());
        }

        @Override // com.google.android.material.carousel.MaskableFrameLayout.b
        public void a(View view) {
            view.setClipToOutline(!shouldUseCompatClipping());
            if (shouldUseCompatClipping()) {
                view.invalidate();
            } else {
                view.invalidateOutline();
            }
        }

        @Override // com.google.android.material.carousel.MaskableFrameLayout.b
        public boolean shouldUseCompatClipping() {
            return this.a;
        }
    }

    public MaskableFrameLayout(@kya Context context) {
        this(context, null);
    }

    private b createMaskableDelegate() {
        return Build.VERSION.SDK_INT >= 33 ? new e(this) : new d(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dispatchDraw$1(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ r03 lambda$setShapeAppearanceModel$0(r03 r03Var) {
        return r03Var instanceof s ? cy1.createFromCornerSize((s) r03Var) : r03Var;
    }

    private void onMaskChanged() {
        if (getWidth() == 0) {
            return;
        }
        float fLerp = qy.lerp(0.0f, getWidth() / 2.0f, 0.0f, 1.0f, this.a);
        this.b.set(fLerp, 0.0f, getWidth() - fLerp, getHeight());
        this.e.d(this, this.b);
        umb umbVar = this.c;
        if (umbVar != null) {
            umbVar.onMaskChanged(this.b);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.e.c(canvas, new dp1.a() { // from class: fi9
            @Override // dp1.a
            public final void run(Canvas canvas2) {
                this.a.lambda$dispatchDraw$1(canvas2);
            }
        });
    }

    @Override // defpackage.di9
    @kya
    public RectF getMaskRectF() {
        return this.b;
    }

    @Override // defpackage.di9
    public float getMaskXPercentage() {
        return this.a;
    }

    @Override // defpackage.hqe
    @kya
    public mpe getShapeAppearanceModel() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Boolean bool = this.f;
        if (bool != null) {
            this.e.f(this, bool.booleanValue());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f = Boolean.valueOf(this.e.b());
        this.e.f(this, true);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        onMaskChanged();
    }

    @Override // android.view.View
    @nrf({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.b.isEmpty() && motionEvent.getAction() == 0) {
            if (!this.b.contains(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @mkh
    public void setForceCompatClipping(boolean z) {
        this.e.f(this, z);
    }

    @Override // defpackage.di9
    public void setMaskXPercentage(float f) {
        float fClamp = hq9.clamp(f, 0.0f, 1.0f);
        if (this.a != fClamp) {
            this.a = fClamp;
            onMaskChanged();
        }
    }

    @Override // defpackage.di9
    public void setOnMaskChangedListener(@l1b umb umbVar) {
        this.c = umbVar;
    }

    @Override // defpackage.hqe
    public void setShapeAppearanceModel(@kya mpe mpeVar) {
        mpe mpeVarWithTransformedCornerSizes = mpeVar.withTransformedCornerSizes(new mpe.c() { // from class: ei9
            @Override // mpe.c
            public final r03 apply(r03 r03Var) {
                return MaskableFrameLayout.lambda$setShapeAppearanceModel$0(r03Var);
            }
        });
        this.d = mpeVarWithTransformedCornerSizes;
        this.e.e(this, mpeVarWithTransformedCornerSizes);
    }

    public MaskableFrameLayout(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaskableFrameLayout(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 0.0f;
        this.b = new RectF();
        this.e = createMaskableDelegate();
        this.f = null;
        setShapeAppearanceModel(mpe.builder(context, attributeSet, i, 0, 0).build());
    }
}
