package com.google.android.material.radiobutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.google.android.material.R;
import defpackage.ej9;
import defpackage.io2;
import defpackage.kya;
import defpackage.l1b;
import defpackage.qp9;
import defpackage.t7g;
import defpackage.wp9;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialRadioButton extends AppCompatRadioButton {

    @l1b
    public ColorStateList e;
    public boolean f;
    public static final int m = R.style.Widget_MaterialComponents_CompoundButton_RadioButton;
    public static final int[][] C = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    public MaterialRadioButton(@kya Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.e == null) {
            int color = ej9.getColor(this, R.attr.colorControlActivated);
            int color2 = ej9.getColor(this, R.attr.colorOnSurface);
            int color3 = ej9.getColor(this, R.attr.colorSurface);
            int[][] iArr = C;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = ej9.layer(color3, color, 1.0f);
            iArr2[1] = ej9.layer(color3, color2, 0.54f);
            iArr2[2] = ej9.layer(color3, color2, 0.38f);
            iArr2[3] = ej9.layer(color3, color2, 0.38f);
            this.e = new ColorStateList(iArr, iArr2);
        }
        return this.e;
    }

    public boolean isUseMaterialThemeColors() {
        return this.f;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f && io2.getButtonTintList(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f = z;
        if (z) {
            io2.setButtonTintList(this, getMaterialThemeColorsTintList());
        } else {
            io2.setButtonTintList(this, null);
        }
    }

    public MaterialRadioButton(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.radioButtonStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialRadioButton(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        int i2 = m;
        super(wp9.wrap(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context2, attributeSet, R.styleable.MaterialRadioButton, i, i2, new int[0]);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.MaterialRadioButton_buttonTint)) {
            io2.setButtonTintList(this, qp9.getColorStateList(context2, typedArrayObtainStyledAttributes, R.styleable.MaterialRadioButton_buttonTint));
        }
        this.f = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MaterialRadioButton_useMaterialThemeColors, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}
