package com.google.android.material.chip;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.google.android.material.R;
import defpackage.a64;
import defpackage.ba2;
import defpackage.cj9;
import defpackage.cz;
import defpackage.em1;
import defpackage.fpd;
import defpackage.g1g;
import defpackage.hqe;
import defpackage.i1g;
import defpackage.i7;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mpe;
import defpackage.nrf;
import defpackage.pxf;
import defpackage.qnf;
import defpackage.r81;
import defpackage.smd;
import defpackage.sp9;
import defpackage.t7g;
import defpackage.tkf;
import defpackage.ui4;
import defpackage.uja;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.wp9;
import defpackage.z54;
import defpackage.z65;
import defpackage.zrd;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class Chip extends AppCompatCheckBox implements com.google.android.material.chip.a.InterfaceC0247a, hqe, cj9<Chip> {
    public static final String A1 = "android.view.View";
    public static final String p1 = "Chip";
    public static final int r1 = 0;
    public static final int s1 = 1;
    public static final String w1 = "http://schemas.android.com/apk/res/android";
    public static final int x1 = 48;
    public static final String y1 = "android.widget.Button";
    public static final String z1 = "android.widget.RadioButton";

    @l1b
    public View.OnClickListener C;

    @l1b
    public CompoundButton.OnCheckedChangeListener F;

    @l1b
    public cj9.a<Chip> H;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean Q;

    @l1b
    public com.google.android.material.chip.a e;

    @l1b
    public InsetDrawable f;
    public boolean g1;
    public int h1;

    @a64(unit = 1)
    public int i1;

    @l1b
    public CharSequence j1;

    @kya
    public final c k1;
    public boolean l1;

    @l1b
    public RippleDrawable m;
    public final Rect m1;
    public final RectF n1;
    public final i1g o1;
    public static final int q1 = R.style.Widget_MaterialComponents_Chip_Action;
    public static final Rect t1 = new Rect();
    public static final int[] u1 = {android.R.attr.state_selected};
    public static final int[] v1 = {android.R.attr.state_checkable};

    public class a extends i1g {
        public a() {
        }

        @Override // defpackage.i1g
        public void onFontRetrievalFailed(int i) {
        }

        @Override // defpackage.i1g
        public void onFontRetrieved(@kya Typeface typeface, boolean z) {
            Chip chip = Chip.this;
            chip.setText(chip.e.p() ? Chip.this.e.getText() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        @pxf(21)
        public void getOutline(View view, @kya Outline outline) {
            if (Chip.this.e != null) {
                Chip.this.e.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    public class c extends z65 {
        public c(Chip chip) {
            super(chip);
        }

        @Override // defpackage.z65
        public int a(float f, float f2) {
            return (Chip.this.hasCloseIcon() && Chip.this.getCloseIconTouchBounds().contains(f, f2)) ? 1 : 0;
        }

        @Override // defpackage.z65
        public void b(@kya List<Integer> list) {
            list.add(0);
            if (Chip.this.hasCloseIcon() && Chip.this.isCloseIconVisible() && Chip.this.C != null) {
                list.add(1);
            }
        }

        @Override // defpackage.z65
        public boolean d(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            if (i == 0) {
                return Chip.this.performClick();
            }
            if (i == 1) {
                return Chip.this.performCloseIconClick();
            }
            return false;
        }

        @Override // defpackage.z65
        public void g(@kya i7 i7Var) {
            i7Var.setCheckable(Chip.this.isCheckable());
            i7Var.setClickable(Chip.this.isClickable());
            i7Var.setClassName(Chip.this.getAccessibilityClassName());
            i7Var.setText(Chip.this.getText());
        }

        @Override // defpackage.z65
        public void h(int i, @kya i7 i7Var) {
            if (i != 1) {
                i7Var.setContentDescription("");
                i7Var.setBoundsInParent(Chip.t1);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                i7Var.setContentDescription(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                i7Var.setContentDescription(Chip.this.getContext().getString(R.string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            i7Var.setBoundsInParent(Chip.this.getCloseIconTouchBoundsInt());
            i7Var.addAction(i7.a.j);
            i7Var.setEnabled(Chip.this.isEnabled());
        }

        @Override // defpackage.z65
        public void i(int i, boolean z) {
            if (i == 1) {
                Chip.this.Q = z;
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    private void applyChipDrawable(@kya com.google.android.material.chip.a aVar) {
        aVar.setDelegate(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    @kya
    private int[] createCloseIconDrawableState() {
        ?? IsEnabled = isEnabled();
        int i = IsEnabled;
        if (this.Q) {
            i = IsEnabled + 1;
        }
        int i2 = i;
        if (this.N) {
            i2 = i + 1;
        }
        int i3 = i2;
        if (this.M) {
            i3 = i2 + 1;
        }
        int i4 = i3;
        if (isChecked()) {
            i4 = i3 + 1;
        }
        int[] iArr = new int[i4];
        int i5 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i5 = 1;
        }
        if (this.Q) {
            iArr[i5] = 16842908;
            i5++;
        }
        if (this.N) {
            iArr[i5] = 16843623;
            i5++;
        }
        if (this.M) {
            iArr[i5] = 16842919;
            i5++;
        }
        if (isChecked()) {
            iArr[i5] = 16842913;
        }
        return iArr;
    }

    private void ensureChipDrawableHasCallback() {
        if (getBackgroundDrawable() == this.f && this.e.getCallback() == null) {
            this.e.setCallback(this.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @kya
    public RectF getCloseIconTouchBounds() {
        this.n1.setEmpty();
        if (hasCloseIcon() && this.C != null) {
            this.e.getCloseIconTouchBounds(this.n1);
        }
        return this.n1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @kya
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.m1.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.m1;
    }

    @l1b
    private g1g getTextAppearance() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getTextAppearance();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasCloseIcon() {
        com.google.android.material.chip.a aVar = this.e;
        return (aVar == null || aVar.getCloseIcon() == null) ? false : true;
    }

    private void initMinTouchTarget(Context context, @l1b AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context, attributeSet, R.styleable.Chip, i, q1, new int[0]);
        this.g1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.Chip_ensureMinTouchTargetSize, false);
        this.i1 = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(R.styleable.Chip_chipMinTouchTargetSize, (float) Math.ceil(jjh.dpToPx(getContext(), 48))));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void initOutlineProvider() {
        setOutlineProvider(new b());
    }

    private void insetChipBackgroundDrawable(int i, int i2, int i3, int i4) {
        this.f = new InsetDrawable((Drawable) this.e, i, i2, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(CompoundButton compoundButton, boolean z) {
        cj9.a<Chip> aVar = this.H;
        if (aVar != null) {
            aVar.onCheckedChanged(this, z);
        }
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.F;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z);
        }
    }

    private void removeBackgroundInset() {
        if (this.f != null) {
            this.f = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            updateBackgroundDrawable();
        }
    }

    private void setCloseIconHovered(boolean z) {
        if (this.N != z) {
            this.N = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.M != z) {
            this.M = z;
            refreshDrawableState();
        }
    }

    private void unapplyChipDrawable(@l1b com.google.android.material.chip.a aVar) {
        if (aVar != null) {
            aVar.setDelegate(null);
        }
    }

    private void updateAccessibilityDelegate() {
        if (hasCloseIcon() && isCloseIconVisible() && this.C != null) {
            vfh.setAccessibilityDelegate(this, this.k1);
            this.l1 = true;
        } else {
            vfh.setAccessibilityDelegate(this, null);
            this.l1 = false;
        }
    }

    private void updateBackgroundDrawable() {
        if (zrd.a) {
            updateFrameworkRippleBackground();
            return;
        }
        this.e.setUseCompatRipple(true);
        vfh.setBackground(this, getBackgroundDrawable());
        updatePaddingInternal();
        ensureChipDrawableHasCallback();
    }

    private void updateFrameworkRippleBackground() {
        this.m = new RippleDrawable(zrd.sanitizeRippleDrawableColor(this.e.getRippleColor()), getBackgroundDrawable(), null);
        this.e.setUseCompatRipple(false);
        vfh.setBackground(this, this.m);
        updatePaddingInternal();
    }

    private void updatePaddingInternal() {
        com.google.android.material.chip.a aVar;
        if (TextUtils.isEmpty(getText()) || (aVar = this.e) == null) {
            return;
        }
        int chipEndPadding = (int) (aVar.getChipEndPadding() + this.e.getTextEndPadding() + this.e.k());
        int chipStartPadding = (int) (this.e.getChipStartPadding() + this.e.getTextStartPadding() + this.e.j());
        if (this.f != null) {
            Rect rect = new Rect();
            this.f.getPadding(rect);
            chipStartPadding += rect.left;
            chipEndPadding += rect.right;
        }
        vfh.setPaddingRelative(this, chipStartPadding, getPaddingTop(), chipEndPadding, getPaddingBottom());
    }

    private void updateTextPaintDrawState() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        g1g textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.updateDrawState(getContext(), paint, this.o1);
        }
    }

    private void validateAttributes(@l1b AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
            Log.w(p1, "Do not set the background; Chip manages its own background drawable.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
            Log.w(p1, "Chip text must be vertically center and start aligned");
        }
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(@kya MotionEvent motionEvent) {
        if (this.l1) {
            return this.k1.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.l1) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.k1.dispatchKeyEvent(keyEvent) || this.k1.getKeyboardFocusedVirtualViewId() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.chip.a aVar = this.e;
        if ((aVar == null || !aVar.isCloseIconStateful()) ? false : this.e.setCloseIconState(createCloseIconDrawableState())) {
            invalidate();
        }
    }

    public boolean ensureAccessibleTouchTarget(@a64 int i) {
        this.i1 = i;
        if (!shouldEnsureMinTouchTargetSize()) {
            if (this.f != null) {
                removeBackgroundInset();
            } else {
                updateBackgroundDrawable();
            }
            return false;
        }
        int iMax = Math.max(0, i - this.e.getIntrinsicHeight());
        int iMax2 = Math.max(0, i - this.e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.f != null) {
                removeBackgroundInset();
            } else {
                updateBackgroundDrawable();
            }
            return false;
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.f != null) {
            Rect rect = new Rect();
            this.f.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                updateBackgroundDrawable();
                return true;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        insetChipBackgroundDrawable(i2, i3, i2, i3);
        updateBackgroundDrawable();
        return true;
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    @kya
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.j1)) {
            return this.j1;
        }
        if (!isCheckable()) {
            return isClickable() ? y1 : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).isSingleSelection()) ? z1 : y1;
    }

    @l1b
    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f;
        return insetDrawable == null ? this.e : insetDrawable;
    }

    @l1b
    public Drawable getCheckedIcon() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getCheckedIcon();
        }
        return null;
    }

    @l1b
    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getCheckedIconTint();
        }
        return null;
    }

    @l1b
    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getChipBackgroundColor();
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return Math.max(0.0f, aVar.getChipCornerRadius());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.e;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getChipEndPadding();
        }
        return 0.0f;
    }

    @l1b
    public Drawable getChipIcon() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getChipIcon();
        }
        return null;
    }

    public float getChipIconSize() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getChipIconSize();
        }
        return 0.0f;
    }

    @l1b
    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getChipIconTint();
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getChipMinHeight();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getChipStartPadding();
        }
        return 0.0f;
    }

    @l1b
    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getChipStrokeColor();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getChipStrokeWidth();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    @l1b
    public Drawable getCloseIcon() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getCloseIcon();
        }
        return null;
    }

    @l1b
    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getCloseIconContentDescription();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getCloseIconEndPadding();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getCloseIconSize();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getCloseIconStartPadding();
        }
        return 0.0f;
    }

    @l1b
    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getCloseIconTint();
        }
        return null;
    }

    @Override // android.widget.TextView
    @l1b
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getEllipsize();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(@kya Rect rect) {
        if (this.l1 && (this.k1.getKeyboardFocusedVirtualViewId() == 1 || this.k1.getAccessibilityFocusedVirtualViewId() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    @l1b
    public uja getHideMotionSpec() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getHideMotionSpec();
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getIconEndPadding();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getIconStartPadding();
        }
        return 0.0f;
    }

    @l1b
    public ColorStateList getRippleColor() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getRippleColor();
        }
        return null;
    }

    @Override // defpackage.hqe
    @kya
    public mpe getShapeAppearanceModel() {
        return this.e.getShapeAppearanceModel();
    }

    @l1b
    public uja getShowMotionSpec() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getShowMotionSpec();
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getTextEndPadding();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            return aVar.getTextStartPadding();
        }
        return 0.0f;
    }

    public boolean isCheckable() {
        com.google.android.material.chip.a aVar = this.e;
        return aVar != null && aVar.isCheckable();
    }

    @Deprecated
    public boolean isCheckedIconEnabled() {
        return isCheckedIconVisible();
    }

    public boolean isCheckedIconVisible() {
        com.google.android.material.chip.a aVar = this.e;
        return aVar != null && aVar.isCheckedIconVisible();
    }

    @Deprecated
    public boolean isChipIconEnabled() {
        return isChipIconVisible();
    }

    public boolean isChipIconVisible() {
        com.google.android.material.chip.a aVar = this.e;
        return aVar != null && aVar.isChipIconVisible();
    }

    @Deprecated
    public boolean isCloseIconEnabled() {
        return isCloseIconVisible();
    }

    public boolean isCloseIconVisible() {
        com.google.android.material.chip.a aVar = this.e;
        return aVar != null && aVar.isCloseIconVisible();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        sp9.setParentAbsoluteElevation(this, this.e);
    }

    @Override // com.google.android.material.chip.a.InterfaceC0247a
    public void onChipDrawableSizeChange() {
        ensureAccessibleTouchTarget(this.i1);
        requestLayout();
        invalidateOutline();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, u1);
        }
        if (isCheckable()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, v1);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.l1) {
            this.k1.onFocusChanged(z, i, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(@kya MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@kya AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(isCheckable());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            i7.wrap(accessibilityNodeInfo).setCollectionItemInfo(i7.g.obtain(chipGroup.getRowIndex(this), 1, chipGroup.isSingleLine() ? chipGroup.c(this) : -1, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @l1b
    @pxf(24)
    public PointerIcon onResolvePointerIcon(@kya MotionEvent motionEvent, int i) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    @pxf(17)
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.h1 != i) {
            this.h1 = i;
            updatePaddingInternal();
        }
    }

    @Override // android.widget.TextView, android.view.View
    @nrf({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@kya MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.M) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z = true;
                }
                z = false;
            } else {
                if (this.M) {
                    performCloseIconClick();
                    z = true;
                }
                setCloseIconPressed(false);
            }
            z = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z = true;
        } else {
            z = false;
        }
        return z || super.onTouchEvent(motionEvent);
    }

    @em1
    public boolean performCloseIconClick() {
        boolean z = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.C;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z = true;
        }
        if (this.l1) {
            this.k1.sendEventForVirtualView(1, 1);
        }
        return z;
    }

    public void setAccessibilityClassName(@l1b CharSequence charSequence) {
        this.j1 = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.m) {
            super.setBackground(drawable);
        } else {
            Log.w(p1, "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w(p1, "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.m) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w(p1, "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i) {
        Log.w(p1, "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(@l1b ColorStateList colorStateList) {
        Log.w(p1, "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@l1b PorterDuff.Mode mode) {
        Log.w(p1, "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCheckable(z);
        }
    }

    public void setCheckableResource(@r81 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCheckableResource(i);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar == null) {
            this.L = z;
        } else if (aVar.isCheckable()) {
            super.setChecked(z);
        }
    }

    public void setCheckedIcon(@l1b Drawable drawable) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCheckedIcon(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(@r81 int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(@ui4 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCheckedIconResource(i);
        }
    }

    public void setCheckedIconTint(@l1b ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCheckedIconTint(colorStateList);
        }
    }

    public void setCheckedIconTintResource(@ba2 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCheckedIconTintResource(i);
        }
    }

    public void setCheckedIconVisible(@r81 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCheckedIconVisible(i);
        }
    }

    public void setChipBackgroundColor(@l1b ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipBackgroundColor(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(@ba2 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipBackgroundColorResource(i);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipCornerRadius(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(@z54 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipCornerRadiusResource(i);
        }
    }

    public void setChipDrawable(@kya com.google.android.material.chip.a aVar) {
        com.google.android.material.chip.a aVar2 = this.e;
        if (aVar2 != aVar) {
            unapplyChipDrawable(aVar2);
            this.e = aVar;
            aVar.o(false);
            applyChipDrawable(this.e);
            ensureAccessibleTouchTarget(this.i1);
        }
    }

    public void setChipEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipEndPadding(f);
        }
    }

    public void setChipEndPaddingResource(@z54 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipEndPaddingResource(i);
        }
    }

    public void setChipIcon(@l1b Drawable drawable) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipIcon(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(@r81 int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(@ui4 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipIconResource(i);
        }
    }

    public void setChipIconSize(float f) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipIconSize(f);
        }
    }

    public void setChipIconSizeResource(@z54 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipIconSizeResource(i);
        }
    }

    public void setChipIconTint(@l1b ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipIconTint(colorStateList);
        }
    }

    public void setChipIconTintResource(@ba2 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipIconTintResource(i);
        }
    }

    public void setChipIconVisible(@r81 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipIconVisible(i);
        }
    }

    public void setChipMinHeight(float f) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipMinHeight(f);
        }
    }

    public void setChipMinHeightResource(@z54 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipMinHeightResource(i);
        }
    }

    public void setChipStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipStartPadding(f);
        }
    }

    public void setChipStartPaddingResource(@z54 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipStartPaddingResource(i);
        }
    }

    public void setChipStrokeColor(@l1b ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipStrokeColor(colorStateList);
        }
    }

    public void setChipStrokeColorResource(@ba2 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipStrokeColorResource(i);
        }
    }

    public void setChipStrokeWidth(float f) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipStrokeWidth(f);
        }
    }

    public void setChipStrokeWidthResource(@z54 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipStrokeWidthResource(i);
        }
    }

    @Deprecated
    public void setChipText(@l1b CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(@tkf int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(@l1b Drawable drawable) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCloseIcon(drawable);
        }
        updateAccessibilityDelegate();
    }

    public void setCloseIconContentDescription(@l1b CharSequence charSequence) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCloseIconContentDescription(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(@r81 int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCloseIconEndPadding(f);
        }
    }

    public void setCloseIconEndPaddingResource(@z54 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCloseIconEndPaddingResource(i);
        }
    }

    public void setCloseIconResource(@ui4 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCloseIconResource(i);
        }
        updateAccessibilityDelegate();
    }

    public void setCloseIconSize(float f) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCloseIconSize(f);
        }
    }

    public void setCloseIconSizeResource(@z54 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCloseIconSizeResource(i);
        }
    }

    public void setCloseIconStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCloseIconStartPadding(f);
        }
    }

    public void setCloseIconStartPaddingResource(@z54 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCloseIconStartPaddingResource(i);
        }
    }

    public void setCloseIconTint(@l1b ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCloseIconTint(colorStateList);
        }
    }

    public void setCloseIconTintResource(@ba2 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCloseIconTintResource(i);
        }
    }

    public void setCloseIconVisible(@r81 int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawables(@l1b Drawable drawable, @l1b Drawable drawable2, @l1b Drawable drawable3, @l1b Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    @smd(17)
    public void setCompoundDrawablesRelative(@l1b Drawable drawable, @l1b Drawable drawable2, @l1b Drawable drawable3, @l1b Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.view.View
    @smd(21)
    public void setElevation(float f) {
        super.setElevation(f);
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setElevation(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setEllipsize(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.g1 = z;
        ensureAccessibleTouchTarget(this.i1);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w(p1, "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(@l1b uja ujaVar) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setHideMotionSpec(ujaVar);
        }
    }

    public void setHideMotionSpecResource(@cz int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setHideMotionSpecResource(i);
        }
    }

    public void setIconEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setIconEndPadding(f);
        }
    }

    public void setIconEndPaddingResource(@z54 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setIconEndPaddingResource(i);
        }
    }

    public void setIconStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setIconStartPadding(f);
        }
    }

    public void setIconStartPaddingResource(@z54 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setIconStartPaddingResource(i);
        }
    }

    @Override // defpackage.cj9
    @fpd({fpd.a.LIBRARY_GROUP})
    public void setInternalOnCheckedChangeListener(@l1b cj9.a<Chip> aVar) {
        this.H = aVar;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.e == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(@v1d int i) {
        super.setMaxWidth(i);
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setMaxWidth(i);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@l1b CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.F = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.C = onClickListener;
        updateAccessibilityDelegate();
    }

    public void setRippleColor(@l1b ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setRippleColor(colorStateList);
        }
        if (this.e.getUseCompatRipple()) {
            return;
        }
        updateFrameworkRippleBackground();
    }

    public void setRippleColorResource(@ba2 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setRippleColorResource(i);
            if (this.e.getUseCompatRipple()) {
                return;
            }
            updateFrameworkRippleBackground();
        }
    }

    @Override // defpackage.hqe
    public void setShapeAppearanceModel(@kya mpe mpeVar) {
        this.e.setShapeAppearanceModel(mpeVar);
    }

    public void setShowMotionSpec(@l1b uja ujaVar) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setShowMotionSpec(ujaVar);
        }
    }

    public void setShowMotionSpecResource(@cz int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setShowMotionSpecResource(i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (!z) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(aVar.p() ? null : charSequence, bufferType);
        com.google.android.material.chip.a aVar2 = this.e;
        if (aVar2 != null) {
            aVar2.setText(charSequence);
        }
    }

    public void setTextAppearance(@l1b g1g g1gVar) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setTextAppearance(g1gVar);
        }
        updateTextPaintDrawState();
    }

    public void setTextAppearanceResource(@qnf int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setTextEndPadding(f);
        }
    }

    public void setTextEndPaddingResource(@z54 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setTextEndPaddingResource(i);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setTextSize(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics()));
        }
        updateTextPaintDrawState();
    }

    public void setTextStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setTextStartPadding(f);
        }
    }

    public void setTextStartPaddingResource(@z54 int i) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setTextStartPaddingResource(i);
        }
    }

    public boolean shouldEnsureMinTouchTargetSize() {
        return this.g1;
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.chipStyle);
    }

    public void setCloseIconVisible(boolean z) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCloseIconVisible(z);
        }
        updateAccessibilityDelegate();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i) {
        int i2 = q1;
        super(wp9.wrap(context, attributeSet, i, i2), attributeSet, i);
        this.m1 = new Rect();
        this.n1 = new RectF();
        this.o1 = new a();
        Context context2 = getContext();
        validateAttributes(attributeSet);
        com.google.android.material.chip.a aVarCreateFromAttributes = com.google.android.material.chip.a.createFromAttributes(context2, attributeSet, i, i2);
        initMinTouchTarget(context2, attributeSet, i);
        setChipDrawable(aVarCreateFromAttributes);
        aVarCreateFromAttributes.setElevation(vfh.getElevation(this));
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context2, attributeSet, R.styleable.Chip, i, i2, new int[0]);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R.styleable.Chip_shapeAppearance);
        typedArrayObtainStyledAttributes.recycle();
        this.k1 = new c(this);
        updateAccessibilityDelegate();
        if (!zHasValue) {
            initOutlineProvider();
        }
        setChecked(this.L);
        setText(aVarCreateFromAttributes.getText());
        setEllipsize(aVarCreateFromAttributes.getEllipsize());
        updateTextPaintDrawState();
        if (!this.e.p()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        updatePaddingInternal();
        if (shouldEnsureMinTouchTargetSize()) {
            setMinHeight(this.i1);
        }
        this.h1 = vfh.getLayoutDirection(this);
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: xw1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.lambda$new$0(compoundButton, z);
            }
        });
    }

    public void setCheckedIconVisible(boolean z) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setCheckedIconVisible(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setChipIconVisible(z);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@l1b Drawable drawable, @l1b Drawable drawable2, @l1b Drawable drawable3, @l1b Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(@l1b Drawable drawable, @l1b Drawable drawable2, @l1b Drawable drawable3, @l1b Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setTextAppearanceResource(i);
        }
        updateTextPaintDrawState();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        com.google.android.material.chip.a aVar = this.e;
        if (aVar != null) {
            aVar.setTextAppearanceResource(i);
        }
        updateTextPaintDrawState();
    }
}
