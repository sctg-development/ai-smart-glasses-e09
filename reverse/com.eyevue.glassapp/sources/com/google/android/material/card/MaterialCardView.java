package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import defpackage.a64;
import defpackage.aj9;
import defpackage.ba2;
import defpackage.hqe;
import defpackage.it5;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.mpe;
import defpackage.r20;
import defpackage.sp9;
import defpackage.t7g;
import defpackage.ui4;
import defpackage.wp9;
import defpackage.z54;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialCardView extends CardView implements Checkable, hqe {
    public static final int[] g1 = {R.attr.state_checkable};
    public static final int[] h1 = {16842912};
    public static final int[] i1 = {com.google.android.material.R.attr.state_dragged};
    public static final int j1 = com.google.android.material.R.style.Widget_MaterialComponents_CardView;
    public static final String k1 = "MaterialCardView";
    public static final String l1 = "androidx.cardview.widget.CardView";
    public static final int m1 = 8388659;
    public static final int n1 = 8388691;
    public static final int o1 = 8388661;
    public static final int p1 = 8388693;

    @kya
    public final aj9 H;
    public boolean L;
    public boolean M;
    public boolean N;
    public b Q;

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public interface b {
        void onCheckedChanged(MaterialCardView materialCardView, boolean z);
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }

    private void forceRippleRedrawIfNeeded() {
        if (Build.VERSION.SDK_INT > 26) {
            this.H.b();
        }
    }

    @kya
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.H.c().getBounds());
        return rectF;
    }

    public void e(int i, int i2, int i3, int i4) {
        super.setContentPadding(i, i2, i3, i4);
    }

    @Override // androidx.cardview.widget.CardView
    @kya
    public ColorStateList getCardBackgroundColor() {
        return this.H.d();
    }

    @kya
    public ColorStateList getCardForegroundColor() {
        return this.H.e();
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    @l1b
    public Drawable getCheckedIcon() {
        return this.H.f();
    }

    public int getCheckedIconGravity() {
        return this.H.g();
    }

    @a64
    public int getCheckedIconMargin() {
        return this.H.h();
    }

    @a64
    public int getCheckedIconSize() {
        return this.H.i();
    }

    @l1b
    public ColorStateList getCheckedIconTint() {
        return this.H.j();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.H.r().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.H.r().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.H.r().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.H.r().top;
    }

    @it5(from = 0.0d, to = 1.0d)
    public float getProgress() {
        return this.H.l();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.H.k();
    }

    public ColorStateList getRippleColor() {
        return this.H.m();
    }

    @Override // defpackage.hqe
    @kya
    public mpe getShapeAppearanceModel() {
        return this.H.n();
    }

    @m92
    @Deprecated
    public int getStrokeColor() {
        return this.H.o();
    }

    @l1b
    public ColorStateList getStrokeColorStateList() {
        return this.H.p();
    }

    @a64
    public int getStrokeWidth() {
        return this.H.q();
    }

    public boolean isCheckable() {
        aj9 aj9Var = this.H;
        return aj9Var != null && aj9Var.t();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.M;
    }

    public boolean isDragged() {
        return this.N;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        sp9.setParentAbsoluteElevation(this, this.H.c());
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 3);
        if (isCheckable()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, g1);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, h1);
        }
        if (isDragged()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, i1);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(@kya AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(l1);
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@kya AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(l1);
        accessibilityNodeInfo.setCheckable(isCheckable());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.H.v(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.L) {
            if (!this.H.s()) {
                Log.i(k1, "Setting a custom background is not supported.");
                this.H.w(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@m92 int i) {
        this.H.x(ColorStateList.valueOf(i));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        this.H.O();
    }

    public void setCardForegroundColor(@l1b ColorStateList colorStateList) {
        this.H.y(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.H.z(z);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.M != z) {
            toggle();
        }
    }

    public void setCheckedIcon(@l1b Drawable drawable) {
        this.H.A(drawable);
    }

    public void setCheckedIconGravity(int i) {
        if (this.H.g() != i) {
            this.H.B(i);
        }
    }

    public void setCheckedIconMargin(@a64 int i) {
        this.H.C(i);
    }

    public void setCheckedIconMarginResource(@z54 int i) {
        if (i != -1) {
            this.H.C(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconResource(@ui4 int i) {
        this.H.A(r20.getDrawable(getContext(), i));
    }

    public void setCheckedIconSize(@a64 int i) {
        this.H.D(i);
    }

    public void setCheckedIconSizeResource(@z54 int i) {
        if (i != 0) {
            this.H.D(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconTint(@l1b ColorStateList colorStateList) {
        this.H.E(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        aj9 aj9Var = this.H;
        if (aj9Var != null) {
            aj9Var.M();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setContentPadding(int i, int i2, int i3, int i4) {
        this.H.L(i, i2, i3, i4);
    }

    public void setDragged(boolean z) {
        if (this.N != z) {
            this.N = z;
            refreshDrawableState();
            forceRippleRedrawIfNeeded();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.H.P();
    }

    public void setOnCheckedChangeListener(@l1b b bVar) {
        this.Q = bVar;
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        this.H.P();
        this.H.N();
    }

    public void setProgress(@it5(from = 0.0d, to = 1.0d) float f) {
        this.H.G(f);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        this.H.F(f);
    }

    public void setRippleColor(@l1b ColorStateList colorStateList) {
        this.H.H(colorStateList);
    }

    public void setRippleColorResource(@ba2 int i) {
        this.H.H(r20.getColorStateList(getContext(), i));
    }

    @Override // defpackage.hqe
    public void setShapeAppearanceModel(@kya mpe mpeVar) {
        setClipToOutline(mpeVar.isRoundRect(getBoundsAsRectF()));
        this.H.I(mpeVar);
    }

    public void setStrokeColor(@m92 int i) {
        setStrokeColor(ColorStateList.valueOf(i));
    }

    public void setStrokeWidth(@a64 int i) {
        this.H.K(i);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        this.H.P();
        this.H.N();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (isCheckable() && isEnabled()) {
            this.M = !this.M;
            refreshDrawableState();
            forceRippleRedrawIfNeeded();
            this.H.setChecked(this.M, true);
            b bVar = this.Q;
            if (bVar != null) {
                bVar.onCheckedChanged(this, this.M);
            }
        }
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.R.attr.materialCardViewStyle);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@l1b ColorStateList colorStateList) {
        this.H.x(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.H.J(colorStateList);
        invalidate();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i) {
        int i2 = j1;
        super(wp9.wrap(context, attributeSet, i, i2), attributeSet, i);
        this.M = false;
        this.N = false;
        this.L = true;
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(getContext(), attributeSet, com.google.android.material.R.styleable.MaterialCardView, i, i2, new int[0]);
        aj9 aj9Var = new aj9(this, attributeSet, i, i2);
        this.H = aj9Var;
        aj9Var.x(super.getCardBackgroundColor());
        aj9Var.L(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        aj9Var.u(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }
}
