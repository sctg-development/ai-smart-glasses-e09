package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.R;
import defpackage.ba2;
import defpackage.gx2;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.qp9;
import defpackage.rp9;
import defpackage.t7g;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.wp9;
import defpackage.z54;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialDivider extends View {
    public static final int f = R.style.Widget_MaterialComponents_MaterialDivider;

    @kya
    public final rp9 a;
    public int b;

    @m92
    public int c;
    public int d;
    public int e;

    public MaterialDivider(@kya Context context) {
        this(context, null);
    }

    public int getDividerColor() {
        return this.c;
    }

    @v1d
    public int getDividerInsetEnd() {
        return this.e;
    }

    @v1d
    public int getDividerInsetStart() {
        return this.d;
    }

    public int getDividerThickness() {
        return this.b;
    }

    @Override // android.view.View
    public void onDraw(@kya Canvas canvas) {
        int width;
        int i;
        super.onDraw(canvas);
        boolean z = vfh.getLayoutDirection(this) == 1;
        int i2 = z ? this.e : this.d;
        if (z) {
            width = getWidth();
            i = this.d;
        } else {
            width = getWidth();
            i = this.e;
        }
        this.a.setBounds(i2, 0, width - i, getBottom() - getTop());
        this.a.draw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i3 = this.b;
            if (i3 > 0 && measuredHeight != i3) {
                measuredHeight = i3;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(@m92 int i) {
        if (this.c != i) {
            this.c = i;
            this.a.setFillColor(ColorStateList.valueOf(i));
            invalidate();
        }
    }

    public void setDividerColorResource(@ba2 int i) {
        setDividerColor(gx2.getColor(getContext(), i));
    }

    public void setDividerInsetEnd(@v1d int i) {
        this.e = i;
    }

    public void setDividerInsetEndResource(@z54 int i) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i));
    }

    public void setDividerInsetStart(@v1d int i) {
        this.d = i;
    }

    public void setDividerInsetStartResource(@z54 int i) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i));
    }

    public void setDividerThickness(@v1d int i) {
        if (this.b != i) {
            this.b = i;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(@z54 int i) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i));
    }

    public MaterialDivider(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialDividerStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialDivider(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        int i2 = f;
        super(wp9.wrap(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        this.a = new rp9();
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context2, attributeSet, R.styleable.MaterialDivider, i, i2, new int[0]);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.MaterialDivider_dividerThickness, getResources().getDimensionPixelSize(R.dimen.material_divider_thickness));
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.MaterialDivider_dividerInsetStart, 0);
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.MaterialDivider_dividerInsetEnd, 0);
        setDividerColor(qp9.getColorStateList(context2, typedArrayObtainStyledAttributes, R.styleable.MaterialDivider_dividerColor).getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
