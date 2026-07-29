package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.R;
import defpackage.kya;
import defpackage.l1b;
import defpackage.lr0;
import defpackage.qb0;
import defpackage.qnf;
import defpackage.qp9;
import defpackage.t7g;
import defpackage.v1d;

/* JADX INFO: loaded from: classes4.dex */
public final class CircularProgressIndicatorSpec extends lr0 {

    @v1d
    public int g;

    @v1d
    public int h;
    public int i;

    public CircularProgressIndicatorSpec(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.circularProgressIndicatorStyle);
    }

    @Override // defpackage.lr0
    public void a() {
    }

    public CircularProgressIndicatorSpec(@kya Context context, @l1b AttributeSet attributeSet, @qb0 int i) {
        this(context, attributeSet, i, CircularProgressIndicator.q1);
    }

    public CircularProgressIndicatorSpec(@kya Context context, @l1b AttributeSet attributeSet, @qb0 int i, @qnf int i2) {
        super(context, attributeSet, i, i2);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_size_medium);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_inset_medium);
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context, attributeSet, R.styleable.CircularProgressIndicator, i, i2, new int[0]);
        this.g = Math.max(qp9.getDimensionPixelSize(context, typedArrayObtainStyledAttributes, R.styleable.CircularProgressIndicator_indicatorSize, dimensionPixelSize), this.a * 2);
        this.h = qp9.getDimensionPixelSize(context, typedArrayObtainStyledAttributes, R.styleable.CircularProgressIndicator_indicatorInset, dimensionPixelSize2);
        this.i = typedArrayObtainStyledAttributes.getInt(R.styleable.CircularProgressIndicator_indicatorDirectionCircular, 0);
        typedArrayObtainStyledAttributes.recycle();
        a();
    }
}
