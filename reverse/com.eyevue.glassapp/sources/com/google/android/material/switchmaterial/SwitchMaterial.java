package com.google.android.material.switchmaterial;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.R;
import defpackage.ej9;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.t7g;
import defpackage.wp9;
import defpackage.yp4;

/* JADX INFO: loaded from: classes4.dex */
public class SwitchMaterial extends SwitchCompat {
    public static final int Y1 = R.style.Widget_MaterialComponents_CompoundButton_Switch;
    public static final int[][] Z1 = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    @kya
    public final yp4 U1;

    @l1b
    public ColorStateList V1;

    @l1b
    public ColorStateList W1;
    public boolean X1;

    public SwitchMaterial(@kya Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.V1 == null) {
            int color = ej9.getColor(this, R.attr.colorSurface);
            int color2 = ej9.getColor(this, R.attr.colorControlActivated);
            float dimension = getResources().getDimension(R.dimen.mtrl_switch_thumb_elevation);
            if (this.U1.isThemeElevationOverlayEnabled()) {
                dimension += jjh.getParentAbsoluteElevation(this);
            }
            int iCompositeOverlayIfNeeded = this.U1.compositeOverlayIfNeeded(color, dimension);
            int[][] iArr = Z1;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = ej9.layer(color, color2, 1.0f);
            iArr2[1] = iCompositeOverlayIfNeeded;
            iArr2[2] = ej9.layer(color, color2, 0.38f);
            iArr2[3] = iCompositeOverlayIfNeeded;
            this.V1 = new ColorStateList(iArr, iArr2);
        }
        return this.V1;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.W1 == null) {
            int[][] iArr = Z1;
            int[] iArr2 = new int[iArr.length];
            int color = ej9.getColor(this, R.attr.colorSurface);
            int color2 = ej9.getColor(this, R.attr.colorControlActivated);
            int color3 = ej9.getColor(this, R.attr.colorOnSurface);
            iArr2[0] = ej9.layer(color, color2, 0.54f);
            iArr2[1] = ej9.layer(color, color3, 0.32f);
            iArr2[2] = ej9.layer(color, color2, 0.12f);
            iArr2[3] = ej9.layer(color, color3, 0.12f);
            this.W1 = new ColorStateList(iArr, iArr2);
        }
        return this.W1;
    }

    public boolean isUseMaterialThemeColors() {
        return this.X1;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.X1 && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.X1 && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.X1 = z;
        if (z) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        } else {
            setThumbTintList(null);
            setTrackTintList(null);
        }
    }

    public SwitchMaterial(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.switchStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchMaterial(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        int i2 = Y1;
        super(wp9.wrap(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        this.U1 = new yp4(context2);
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context2, attributeSet, R.styleable.SwitchMaterial, i, i2, new int[0]);
        this.X1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SwitchMaterial_useMaterialThemeColors, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}
