package com.google.android.material.materialswitch;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.R;
import defpackage.fdg;
import defpackage.fj4;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mi4;
import defpackage.r20;
import defpackage.t7g;
import defpackage.ui4;
import defpackage.wp9;
import defpackage.za2;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialSwitch extends SwitchCompat {
    public static final int g2 = R.style.Widget_Material3_CompoundButton_MaterialSwitch;
    public static final int[] h2 = {R.attr.state_with_icon};

    @l1b
    public Drawable U1;

    @l1b
    public Drawable V1;

    @l1b
    public Drawable W1;

    @l1b
    public Drawable X1;

    @l1b
    public ColorStateList Y1;

    @l1b
    public ColorStateList Z1;

    @kya
    public PorterDuff.Mode a2;

    @l1b
    public ColorStateList b2;

    @l1b
    public ColorStateList c2;

    @kya
    public PorterDuff.Mode d2;
    public int[] e2;
    public int[] f2;

    public MaterialSwitch(@kya Context context) {
        this(context, null);
    }

    private void refreshThumbDrawable() {
        this.U1 = fj4.createTintableDrawableIfNeeded(this.U1, this.Y1, getThumbTintMode());
        this.V1 = fj4.createTintableDrawableIfNeeded(this.V1, this.Z1, this.a2);
        updateDrawableTints();
        super.setThumbDrawable(fj4.compositeTwoLayeredDrawable(this.U1, this.V1));
        refreshDrawableState();
    }

    private void refreshTrackDrawable() {
        this.W1 = fj4.createTintableDrawableIfNeeded(this.W1, this.b2, getTrackTintMode());
        this.X1 = fj4.createTintableDrawableIfNeeded(this.X1, this.c2, this.d2);
        updateDrawableTints();
        Drawable layerDrawable = this.W1;
        if (layerDrawable != null && this.X1 != null) {
            layerDrawable = new LayerDrawable(new Drawable[]{this.W1, this.X1});
        } else if (layerDrawable == null) {
            layerDrawable = this.X1;
        }
        if (layerDrawable != null) {
            setSwitchMinWidth(layerDrawable.getIntrinsicWidth());
        }
        super.setTrackDrawable(layerDrawable);
    }

    private static void setInterpolatedDrawableTintIfPossible(@l1b Drawable drawable, @l1b ColorStateList colorStateList, @kya int[] iArr, @kya int[] iArr2, float f) {
        if (drawable == null || colorStateList == null) {
            return;
        }
        mi4.setTint(drawable, za2.blendARGB(colorStateList.getColorForState(iArr, 0), colorStateList.getColorForState(iArr2, 0), f));
    }

    private void updateDrawableTints() {
        if (this.Y1 == null && this.Z1 == null && this.b2 == null && this.c2 == null) {
            return;
        }
        float thumbPosition = getThumbPosition();
        ColorStateList colorStateList = this.Y1;
        if (colorStateList != null) {
            setInterpolatedDrawableTintIfPossible(this.U1, colorStateList, this.e2, this.f2, thumbPosition);
        }
        ColorStateList colorStateList2 = this.Z1;
        if (colorStateList2 != null) {
            setInterpolatedDrawableTintIfPossible(this.V1, colorStateList2, this.e2, this.f2, thumbPosition);
        }
        ColorStateList colorStateList3 = this.b2;
        if (colorStateList3 != null) {
            setInterpolatedDrawableTintIfPossible(this.W1, colorStateList3, this.e2, this.f2, thumbPosition);
        }
        ColorStateList colorStateList4 = this.c2;
        if (colorStateList4 != null) {
            setInterpolatedDrawableTintIfPossible(this.X1, colorStateList4, this.e2, this.f2, thumbPosition);
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @l1b
    public Drawable getThumbDrawable() {
        return this.U1;
    }

    @l1b
    public Drawable getThumbIconDrawable() {
        return this.V1;
    }

    @l1b
    public ColorStateList getThumbIconTintList() {
        return this.Z1;
    }

    @kya
    public PorterDuff.Mode getThumbIconTintMode() {
        return this.a2;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @l1b
    public ColorStateList getThumbTintList() {
        return this.Y1;
    }

    @l1b
    public Drawable getTrackDecorationDrawable() {
        return this.X1;
    }

    @l1b
    public ColorStateList getTrackDecorationTintList() {
        return this.c2;
    }

    @kya
    public PorterDuff.Mode getTrackDecorationTintMode() {
        return this.d2;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @l1b
    public Drawable getTrackDrawable() {
        return this.W1;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @l1b
    public ColorStateList getTrackTintList() {
        return this.b2;
    }

    @Override // android.view.View
    public void invalidate() {
        updateDrawableTints();
        super.invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (this.V1 != null) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, h2);
        }
        this.e2 = fj4.getUncheckedState(iArrOnCreateDrawableState);
        this.f2 = fj4.getCheckedState(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbDrawable(@l1b Drawable drawable) {
        this.U1 = drawable;
        refreshThumbDrawable();
    }

    public void setThumbIconDrawable(@l1b Drawable drawable) {
        this.V1 = drawable;
        refreshThumbDrawable();
    }

    public void setThumbIconResource(@ui4 int i) {
        setThumbIconDrawable(r20.getDrawable(getContext(), i));
    }

    public void setThumbIconTintList(@l1b ColorStateList colorStateList) {
        this.Z1 = colorStateList;
        refreshThumbDrawable();
    }

    public void setThumbIconTintMode(@kya PorterDuff.Mode mode) {
        this.a2 = mode;
        refreshThumbDrawable();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintList(@l1b ColorStateList colorStateList) {
        this.Y1 = colorStateList;
        refreshThumbDrawable();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintMode(@l1b PorterDuff.Mode mode) {
        super.setThumbTintMode(mode);
        refreshThumbDrawable();
    }

    public void setTrackDecorationDrawable(@l1b Drawable drawable) {
        this.X1 = drawable;
        refreshTrackDrawable();
    }

    public void setTrackDecorationResource(@ui4 int i) {
        setTrackDecorationDrawable(r20.getDrawable(getContext(), i));
    }

    public void setTrackDecorationTintList(@l1b ColorStateList colorStateList) {
        this.c2 = colorStateList;
        refreshTrackDrawable();
    }

    public void setTrackDecorationTintMode(@kya PorterDuff.Mode mode) {
        this.d2 = mode;
        refreshTrackDrawable();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackDrawable(@l1b Drawable drawable) {
        this.W1 = drawable;
        refreshTrackDrawable();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintList(@l1b ColorStateList colorStateList) {
        this.b2 = colorStateList;
        refreshTrackDrawable();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintMode(@l1b PorterDuff.Mode mode) {
        super.setTrackTintMode(mode);
        refreshTrackDrawable();
    }

    public MaterialSwitch(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSwitchStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialSwitch(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        int i2 = g2;
        super(wp9.wrap(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        this.U1 = super.getThumbDrawable();
        this.Y1 = super.getThumbTintList();
        super.setThumbTintList(null);
        this.W1 = super.getTrackDrawable();
        this.b2 = super.getTrackTintList();
        super.setTrackTintList(null);
        fdg fdgVarObtainTintedStyledAttributes = t7g.obtainTintedStyledAttributes(context2, attributeSet, R.styleable.MaterialSwitch, i, i2, new int[0]);
        this.V1 = fdgVarObtainTintedStyledAttributes.getDrawable(R.styleable.MaterialSwitch_thumbIcon);
        this.Z1 = fdgVarObtainTintedStyledAttributes.getColorStateList(R.styleable.MaterialSwitch_thumbIconTint);
        int i3 = fdgVarObtainTintedStyledAttributes.getInt(R.styleable.MaterialSwitch_thumbIconTintMode, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.a2 = jjh.parseTintMode(i3, mode);
        this.X1 = fdgVarObtainTintedStyledAttributes.getDrawable(R.styleable.MaterialSwitch_trackDecoration);
        this.c2 = fdgVarObtainTintedStyledAttributes.getColorStateList(R.styleable.MaterialSwitch_trackDecorationTint);
        this.d2 = jjh.parseTintMode(fdgVarObtainTintedStyledAttributes.getInt(R.styleable.MaterialSwitch_trackDecorationTintMode, -1), mode);
        fdgVarObtainTintedStyledAttributes.recycle();
        setEnforceSwitchWidth(false);
        refreshThumbDrawable();
        refreshTrackDrawable();
    }
}
