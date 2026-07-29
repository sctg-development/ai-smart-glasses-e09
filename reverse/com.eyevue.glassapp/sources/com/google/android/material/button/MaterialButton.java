package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatButton;
import androidx.customview.view.AbsSavedState;
import defpackage.a64;
import defpackage.ba2;
import defpackage.fpd;
import defpackage.hqe;
import defpackage.j7g;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.mi4;
import defpackage.mpe;
import defpackage.py6;
import defpackage.qp9;
import defpackage.r20;
import defpackage.smd;
import defpackage.sp9;
import defpackage.t7g;
import defpackage.ui4;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.wp9;
import defpackage.yi9;
import defpackage.z54;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialButton extends AppCompatButton implements Checkable, hqe {
    public static final int l1 = 1;
    public static final int m1 = 2;
    public static final int n1 = 3;
    public static final int o1 = 4;
    public static final int p1 = 16;
    public static final int q1 = 32;
    public static final String r1 = "MaterialButton";

    @l1b
    public ColorStateList C;

    @l1b
    public Drawable F;

    @l1b
    public String H;

    @v1d
    public int L;

    @v1d
    public int M;

    @v1d
    public int N;

    @v1d
    public int Q;

    @kya
    public final yi9 d;

    @kya
    public final LinkedHashSet<b> e;

    @l1b
    public c f;
    public boolean g1;
    public boolean h1;
    public int i1;

    @l1b
    public PorterDuff.Mode m;
    public static final int[] j1 = {R.attr.state_checkable};
    public static final int[] k1 = {16842912};
    public static final int s1 = com.google.android.material.R.style.Widget_MaterialComponents_Button;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public boolean a;

        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            @kya
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            @kya
            public SavedState createFromParcel(@kya Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @kya
            public SavedState createFromParcel(@kya Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private void readFromParcel(@kya Parcel parcel) {
            this.a = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@kya Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a ? 1 : 0);
        }

        public SavedState(@kya Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            readFromParcel(parcel);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public interface b {
        void onCheckedChanged(MaterialButton materialButton, boolean z);
    }

    public interface c {
        void onPressedChanged(MaterialButton materialButton, boolean z);
    }

    public MaterialButton(@kya Context context) {
        this(context, null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & py6.d;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(fMax);
    }

    private boolean isIconEnd() {
        int i = this.i1;
        return i == 3 || i == 4;
    }

    private boolean isIconStart() {
        int i = this.i1;
        return i == 1 || i == 2;
    }

    private boolean isIconTop() {
        int i = this.i1;
        return i == 16 || i == 32;
    }

    private boolean isLayoutRTL() {
        return vfh.getLayoutDirection(this) == 1;
    }

    private boolean isUsingOriginalBackground() {
        yi9 yi9Var = this.d;
        return (yi9Var == null || yi9Var.i()) ? false : true;
    }

    private void resetIconDrawable() {
        if (isIconStart()) {
            j7g.setCompoundDrawablesRelative(this, this.F, null, null, null);
        } else if (isIconEnd()) {
            j7g.setCompoundDrawablesRelative(this, null, null, this.F, null);
        } else if (isIconTop()) {
            j7g.setCompoundDrawablesRelative(this, null, this.F, null, null);
        }
    }

    private void updateIcon(boolean z) {
        Drawable drawable = this.F;
        if (drawable != null) {
            Drawable drawableMutate = mi4.wrap(drawable).mutate();
            this.F = drawableMutate;
            mi4.setTintList(drawableMutate, this.C);
            PorterDuff.Mode mode = this.m;
            if (mode != null) {
                mi4.setTintMode(this.F, mode);
            }
            int intrinsicWidth = this.L;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.F.getIntrinsicWidth();
            }
            int intrinsicHeight = this.L;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.F.getIntrinsicHeight();
            }
            Drawable drawable2 = this.F;
            int i = this.M;
            int i2 = this.N;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.F.setVisible(true, z);
        }
        if (z) {
            resetIconDrawable();
            return;
        }
        Drawable[] compoundDrawablesRelative = j7g.getCompoundDrawablesRelative(this);
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        if ((!isIconStart() || drawable3 == this.F) && ((!isIconEnd() || drawable5 == this.F) && (!isIconTop() || drawable4 == this.F))) {
            return;
        }
        resetIconDrawable();
    }

    private void updateIconPosition(int i, int i2) {
        if (this.F == null || getLayout() == null) {
            return;
        }
        if (!isIconStart() && !isIconEnd()) {
            if (isIconTop()) {
                this.M = 0;
                if (this.i1 == 16) {
                    this.N = 0;
                    updateIcon(false);
                    return;
                }
                int intrinsicHeight = this.L;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.F.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i2 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.Q) - getPaddingBottom()) / 2);
                if (this.N != iMax) {
                    this.N = iMax;
                    updateIcon(false);
                    return;
                }
                return;
            }
            return;
        }
        this.N = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i3 = this.i1;
        if (i3 == 1 || i3 == 3 || ((i3 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i3 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.M = 0;
            updateIcon(false);
            return;
        }
        int intrinsicWidth = this.L;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.F.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i - getTextLayoutWidth()) - vfh.getPaddingEnd(this)) - intrinsicWidth) - this.Q) - vfh.getPaddingStart(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (isLayoutRTL() != (this.i1 == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.M != textLayoutWidth) {
            this.M = textLayoutWidth;
            updateIcon(false);
        }
    }

    public void addOnCheckedChangeListener(@kya b bVar) {
        this.e.add(bVar);
    }

    public void clearOnCheckedChangeListeners() {
        this.e.clear();
    }

    @kya
    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.H)) {
            return (isCheckable() ? CompoundButton.class : Button.class).getName();
        }
        return this.H;
    }

    @Override // android.view.View
    @l1b
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    @l1b
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    @v1d
    public int getCornerRadius() {
        if (isUsingOriginalBackground()) {
            return this.d.a();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.F;
    }

    public int getIconGravity() {
        return this.i1;
    }

    @v1d
    public int getIconPadding() {
        return this.Q;
    }

    @v1d
    public int getIconSize() {
        return this.L;
    }

    public ColorStateList getIconTint() {
        return this.C;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.m;
    }

    @a64
    public int getInsetBottom() {
        return this.d.getInsetBottom();
    }

    @a64
    public int getInsetTop() {
        return this.d.getInsetTop();
    }

    @l1b
    public ColorStateList getRippleColor() {
        if (isUsingOriginalBackground()) {
            return this.d.c();
        }
        return null;
    }

    @Override // defpackage.hqe
    @kya
    public mpe getShapeAppearanceModel() {
        if (isUsingOriginalBackground()) {
            return this.d.d();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (isUsingOriginalBackground()) {
            return this.d.e();
        }
        return null;
    }

    @v1d
    public int getStrokeWidth() {
        if (isUsingOriginalBackground()) {
            return this.d.f();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, defpackage.gdg
    @fpd({fpd.a.LIBRARY_GROUP})
    @l1b
    public ColorStateList getSupportBackgroundTintList() {
        return isUsingOriginalBackground() ? this.d.g() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton, defpackage.gdg
    @fpd({fpd.a.LIBRARY_GROUP})
    @l1b
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return isUsingOriginalBackground() ? this.d.h() : super.getSupportBackgroundTintMode();
    }

    public boolean isCheckable() {
        yi9 yi9Var = this.d;
        return yi9Var != null && yi9Var.j();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.g1;
    }

    public boolean isToggleCheckedStateOnClick() {
        return this.d.k();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isUsingOriginalBackground()) {
            sp9.setParentAbsoluteElevation(this, this.d.b());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isCheckable()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, j1);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, k1);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(@kya AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(@kya AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(isCheckable());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        updateIconPosition(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(@l1b Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setChecked(savedState.a);
    }

    @Override // android.widget.TextView, android.view.View
    @kya
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.g1;
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        updateIconPosition(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.d.k()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.F != null) {
            if (this.F.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void removeOnCheckedChangeListener(@kya b bVar) {
        this.e.remove(bVar);
    }

    public void setA11yClassName(@l1b String str) {
        this.H = str;
    }

    @Override // android.view.View
    public void setBackground(@kya Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(@m92 int i) {
        if (isUsingOriginalBackground()) {
            this.d.m(i);
        } else {
            super.setBackgroundColor(i);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(@kya Drawable drawable) {
        if (!isUsingOriginalBackground()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w(r1, "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.d.n();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(@ui4 int i) {
        setBackgroundDrawable(i != 0 ? r20.getDrawable(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(@l1b ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@l1b PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (isUsingOriginalBackground()) {
            this.d.o(z);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (isCheckable() && isEnabled() && this.g1 != z) {
            this.g1 = z;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).b(this, this.g1);
            }
            if (this.h1) {
                return;
            }
            this.h1 = true;
            Iterator<b> it = this.e.iterator();
            while (it.hasNext()) {
                it.next().onCheckedChanged(this, this.g1);
            }
            this.h1 = false;
        }
    }

    public void setCornerRadius(@v1d int i) {
        if (isUsingOriginalBackground()) {
            this.d.p(i);
        }
    }

    public void setCornerRadiusResource(@z54 int i) {
        if (isUsingOriginalBackground()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    @smd(21)
    public void setElevation(float f) {
        super.setElevation(f);
        if (isUsingOriginalBackground()) {
            this.d.b().setElevation(f);
        }
    }

    public void setIcon(@l1b Drawable drawable) {
        if (this.F != drawable) {
            this.F = drawable;
            updateIcon(true);
            updateIconPosition(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.i1 != i) {
            this.i1 = i;
            updateIconPosition(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(@v1d int i) {
        if (this.Q != i) {
            this.Q = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(@ui4 int i) {
        setIcon(i != 0 ? r20.getDrawable(getContext(), i) : null);
    }

    public void setIconSize(@v1d int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.L != i) {
            this.L = i;
            updateIcon(true);
        }
    }

    public void setIconTint(@l1b ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            updateIcon(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.m != mode) {
            this.m = mode;
            updateIcon(false);
        }
    }

    public void setIconTintResource(@ba2 int i) {
        setIconTint(r20.getColorStateList(getContext(), i));
    }

    public void setInsetBottom(@a64 int i) {
        this.d.setInsetBottom(i);
    }

    public void setInsetTop(@a64 int i) {
        this.d.setInsetTop(i);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(@l1b c cVar) {
        this.f = cVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        c cVar = this.f;
        if (cVar != null) {
            cVar.onPressedChanged(this, z);
        }
        super.setPressed(z);
    }

    public void setRippleColor(@l1b ColorStateList colorStateList) {
        if (isUsingOriginalBackground()) {
            this.d.q(colorStateList);
        }
    }

    public void setRippleColorResource(@ba2 int i) {
        if (isUsingOriginalBackground()) {
            setRippleColor(r20.getColorStateList(getContext(), i));
        }
    }

    @Override // defpackage.hqe
    public void setShapeAppearanceModel(@kya mpe mpeVar) {
        if (!isUsingOriginalBackground()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.d.r(mpeVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (isUsingOriginalBackground()) {
            this.d.s(z);
        }
    }

    public void setStrokeColor(@l1b ColorStateList colorStateList) {
        if (isUsingOriginalBackground()) {
            this.d.t(colorStateList);
        }
    }

    public void setStrokeColorResource(@ba2 int i) {
        if (isUsingOriginalBackground()) {
            setStrokeColor(r20.getColorStateList(getContext(), i));
        }
    }

    public void setStrokeWidth(@v1d int i) {
        if (isUsingOriginalBackground()) {
            this.d.u(i);
        }
    }

    public void setStrokeWidthResource(@z54 int i) {
        if (isUsingOriginalBackground()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, defpackage.gdg
    @fpd({fpd.a.LIBRARY_GROUP})
    public void setSupportBackgroundTintList(@l1b ColorStateList colorStateList) {
        if (isUsingOriginalBackground()) {
            this.d.v(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, defpackage.gdg
    @fpd({fpd.a.LIBRARY_GROUP})
    public void setSupportBackgroundTintMode(@l1b PorterDuff.Mode mode) {
        if (isUsingOriginalBackground()) {
            this.d.w(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    @smd(17)
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        updateIconPosition(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.d.x(z);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.g1);
    }

    public MaterialButton(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.R.attr.materialButtonStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        int i2 = s1;
        super(wp9.wrap(context, attributeSet, i, i2), attributeSet, i);
        this.e = new LinkedHashSet<>();
        this.g1 = false;
        this.h1 = false;
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context2, attributeSet, com.google.android.material.R.styleable.MaterialButton, i, i2, new int[0]);
        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.R.styleable.MaterialButton_iconPadding, 0);
        this.m = jjh.parseTintMode(typedArrayObtainStyledAttributes.getInt(com.google.android.material.R.styleable.MaterialButton_iconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.C = qp9.getColorStateList(getContext(), typedArrayObtainStyledAttributes, com.google.android.material.R.styleable.MaterialButton_iconTint);
        this.F = qp9.getDrawable(getContext(), typedArrayObtainStyledAttributes, com.google.android.material.R.styleable.MaterialButton_icon);
        this.i1 = typedArrayObtainStyledAttributes.getInteger(com.google.android.material.R.styleable.MaterialButton_iconGravity, 1);
        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.R.styleable.MaterialButton_iconSize, 0);
        yi9 yi9Var = new yi9(this, mpe.builder(context2, attributeSet, i, i2).build());
        this.d = yi9Var;
        yi9Var.l(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        setCompoundDrawablePadding(this.Q);
        updateIcon(this.F != null);
    }
}
