package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.R;
import defpackage.a64;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.rp9;
import defpackage.sfd;
import defpackage.vfh;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class RadialViewGroup extends ConstraintLayout {
    public static final String D1 = "skip";
    public static final int E1 = 1;
    public static final int F1 = 2;
    public static final float G1 = 0.66f;
    public final Runnable A1;
    public int B1;
    public rp9 C1;

    public RadialViewGroup(@kya Context context) {
        this(context, null);
    }

    private void addConstraints(List<View> list, androidx.constraintlayout.widget.d dVar, int i) {
        Iterator<View> it = list.iterator();
        float size = 0.0f;
        while (it.hasNext()) {
            dVar.constrainCircle(it.next().getId(), R.id.circle_center, i, size);
            size += 360.0f / list.size();
        }
    }

    private Drawable createBackground() {
        rp9 rp9Var = new rp9();
        this.C1 = rp9Var;
        rp9Var.setCornerSize(new sfd(0.5f));
        this.C1.setFillColor(ColorStateList.valueOf(-1));
        return this.C1;
    }

    private static boolean shouldSkipView(View view) {
        return D1.equals(view.getTag());
    }

    private void updateLayoutParamsAsync() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.A1);
            handler.post(this.A1);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            view.setId(vfh.generateViewId());
        }
        updateLayoutParamsAsync();
    }

    @a64
    public int getRadius() {
        return this.B1;
    }

    @a64
    public int j(int i) {
        return i == 2 ? Math.round(this.B1 * 0.66f) : this.B1;
    }

    public void k() {
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        dVar.clone(this);
        HashMap map = new HashMap();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getId() != R.id.circle_center && !shouldSkipView(childAt)) {
                int i2 = (Integer) childAt.getTag(R.id.material_clock_level);
                if (i2 == null) {
                    i2 = 1;
                }
                if (!map.containsKey(i2)) {
                    map.put(i2, new ArrayList());
                }
                ((List) map.get(i2)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            addConstraints((List) entry.getValue(), dVar, j(((Integer) entry.getKey()).intValue()));
        }
        dVar.applyTo(this);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        k();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        updateLayoutParamsAsync();
    }

    @Override // android.view.View
    public void setBackgroundColor(@m92 int i) {
        this.C1.setFillColor(ColorStateList.valueOf(i));
    }

    public void setRadius(@a64 int i) {
        this.B1 = i;
        k();
    }

    public RadialViewGroup(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RadialViewGroup(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        vfh.setBackground(this, createBackground());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RadialViewGroup, i, 0);
        this.B1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RadialViewGroup_materialCircleRadius, 0);
        this.A1 = new Runnable() { // from class: com.google.android.material.timepicker.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.k();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }
}
