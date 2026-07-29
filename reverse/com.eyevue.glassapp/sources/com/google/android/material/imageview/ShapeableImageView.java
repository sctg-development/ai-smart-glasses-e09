package com.google.android.material.imageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.R;
import defpackage.a64;
import defpackage.ba2;
import defpackage.hqe;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mpe;
import defpackage.npe;
import defpackage.pxf;
import defpackage.qp9;
import defpackage.r20;
import defpackage.rp9;
import defpackage.smd;
import defpackage.wp9;
import defpackage.z54;

/* JADX INFO: loaded from: classes4.dex */
public class ShapeableImageView extends AppCompatImageView implements hqe {
    public static final int l1 = R.style.Widget_MaterialComponents_ShapeableImageView;
    public static final int m1 = Integer.MIN_VALUE;

    @l1b
    public ColorStateList C;

    @l1b
    public rp9 F;
    public mpe H;

    @a64
    public float L;
    public Path M;

    @a64
    public int N;

    @a64
    public int Q;
    public final npe a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final Paint e;
    public final Path f;

    @a64
    public int g1;

    @a64
    public int h1;

    @a64
    public int i1;

    @a64
    public int j1;
    public boolean k1;

    @pxf(21)
    public class a extends ViewOutlineProvider {
        public final Rect a = new Rect();

        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.H == null) {
                return;
            }
            if (ShapeableImageView.this.F == null) {
                ShapeableImageView.this.F = new rp9(ShapeableImageView.this.H);
            }
            ShapeableImageView.this.b.round(this.a);
            ShapeableImageView.this.F.setBounds(this.a);
            ShapeableImageView.this.F.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    private void drawStroke(Canvas canvas) {
        if (this.C == null) {
            return;
        }
        this.d.setStrokeWidth(this.L);
        int colorForState = this.C.getColorForState(getDrawableState(), this.C.getDefaultColor());
        if (this.L <= 0.0f || colorForState == 0) {
            return;
        }
        this.d.setColor(colorForState);
        canvas.drawPath(this.f, this.d);
    }

    private boolean isContentPaddingRelative() {
        return (this.i1 == Integer.MIN_VALUE && this.j1 == Integer.MIN_VALUE) ? false : true;
    }

    private boolean isRtl() {
        return getLayoutDirection() == 1;
    }

    private void updateShapeMask(int i, int i2) {
        this.b.set(getPaddingLeft(), getPaddingTop(), i - getPaddingRight(), i2 - getPaddingBottom());
        this.a.calculatePath(this.H, 1.0f, this.b, this.f);
        this.M.rewind();
        this.M.addPath(this.f);
        this.c.set(0.0f, 0.0f, i, i2);
        this.M.addRect(this.c, Path.Direction.CCW);
    }

    @a64
    public int getContentPaddingBottom() {
        return this.h1;
    }

    @a64
    public final int getContentPaddingEnd() {
        int i = this.j1;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        return isRtl() ? this.N : this.g1;
    }

    @a64
    public int getContentPaddingLeft() {
        int i;
        int i2;
        if (isContentPaddingRelative()) {
            if (isRtl() && (i2 = this.j1) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!isRtl() && (i = this.i1) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.N;
    }

    @a64
    public int getContentPaddingRight() {
        int i;
        int i2;
        if (isContentPaddingRelative()) {
            if (isRtl() && (i2 = this.i1) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!isRtl() && (i = this.j1) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.g1;
    }

    @a64
    public final int getContentPaddingStart() {
        int i = this.i1;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        return isRtl() ? this.g1 : this.N;
    }

    @a64
    public int getContentPaddingTop() {
        return this.Q;
    }

    @Override // android.view.View
    @a64
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    @a64
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    @a64
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    @a64
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    @a64
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    @a64
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    @Override // defpackage.hqe
    @kya
    public mpe getShapeAppearanceModel() {
        return this.H;
    }

    @l1b
    public ColorStateList getStrokeColor() {
        return this.C;
    }

    @a64
    public float getStrokeWidth() {
        return this.L;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.M, this.e);
        drawStroke(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.k1 && isLayoutDirectionResolved()) {
            this.k1 = true;
            if (isPaddingRelative() || isContentPaddingRelative()) {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            } else {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        updateShapeMask(i, i2);
    }

    public void setContentPadding(@a64 int i, @a64 int i2, @a64 int i3, @a64 int i4) {
        this.i1 = Integer.MIN_VALUE;
        this.j1 = Integer.MIN_VALUE;
        super.setPadding((super.getPaddingLeft() - this.N) + i, (super.getPaddingTop() - this.Q) + i2, (super.getPaddingRight() - this.g1) + i3, (super.getPaddingBottom() - this.h1) + i4);
        this.N = i;
        this.Q = i2;
        this.g1 = i3;
        this.h1 = i4;
    }

    @smd(17)
    public void setContentPaddingRelative(@a64 int i, @a64 int i2, @a64 int i3, @a64 int i4) {
        super.setPaddingRelative((super.getPaddingStart() - getContentPaddingStart()) + i, (super.getPaddingTop() - this.Q) + i2, (super.getPaddingEnd() - getContentPaddingEnd()) + i3, (super.getPaddingBottom() - this.h1) + i4);
        this.N = isRtl() ? i3 : i;
        this.Q = i2;
        if (!isRtl()) {
            i = i3;
        }
        this.g1 = i;
        this.h1 = i4;
    }

    @Override // android.view.View
    public void setPadding(@a64 int i, @a64 int i2, @a64 int i3, @a64 int i4) {
        super.setPadding(i + getContentPaddingLeft(), i2 + getContentPaddingTop(), i3 + getContentPaddingRight(), i4 + getContentPaddingBottom());
    }

    @Override // android.view.View
    public void setPaddingRelative(@a64 int i, @a64 int i2, @a64 int i3, @a64 int i4) {
        super.setPaddingRelative(i + getContentPaddingStart(), i2 + getContentPaddingTop(), i3 + getContentPaddingEnd(), i4 + getContentPaddingBottom());
    }

    @Override // defpackage.hqe
    public void setShapeAppearanceModel(@kya mpe mpeVar) {
        this.H = mpeVar;
        rp9 rp9Var = this.F;
        if (rp9Var != null) {
            rp9Var.setShapeAppearanceModel(mpeVar);
        }
        updateShapeMask(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(@l1b ColorStateList colorStateList) {
        this.C = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(@ba2 int i) {
        setStrokeColor(r20.getColorStateList(getContext(), i));
    }

    public void setStrokeWidth(@a64 float f) {
        if (this.L != f) {
            this.L = f;
            invalidate();
        }
    }

    public void setStrokeWidthResource(@z54 int i) {
        setStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public ShapeableImageView(Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShapeableImageView(Context context, @l1b AttributeSet attributeSet, int i) {
        int i2 = l1;
        super(wp9.wrap(context, attributeSet, i, i2), attributeSet, i);
        this.a = npe.getInstance();
        this.f = new Path();
        this.k1 = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.e = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.b = new RectF();
        this.c = new RectF();
        this.M = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, R.styleable.ShapeableImageView, i, i2);
        setLayerType(2, null);
        this.C = qp9.getColorStateList(context2, typedArrayObtainStyledAttributes, R.styleable.ShapeableImageView_strokeColor);
        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ShapeableImageView_strokeWidth, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ShapeableImageView_contentPadding, 0);
        this.N = dimensionPixelSize;
        this.Q = dimensionPixelSize;
        this.g1 = dimensionPixelSize;
        this.h1 = dimensionPixelSize;
        this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ShapeableImageView_contentPaddingLeft, dimensionPixelSize);
        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ShapeableImageView_contentPaddingTop, dimensionPixelSize);
        this.g1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ShapeableImageView_contentPaddingRight, dimensionPixelSize);
        this.h1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ShapeableImageView_contentPaddingBottom, dimensionPixelSize);
        this.i1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ShapeableImageView_contentPaddingStart, Integer.MIN_VALUE);
        this.j1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ShapeableImageView_contentPaddingEnd, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.d = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.H = mpe.builder(context2, attributeSet, i, i2).build();
        setOutlineProvider(new a());
    }
}
