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
import defpackage.t7g;

/* JADX INFO: loaded from: classes4.dex */
public final class LinearProgressIndicatorSpec extends lr0 {
    public int g;
    public int h;
    public boolean i;

    public LinearProgressIndicatorSpec(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.linearProgressIndicatorStyle);
    }

    @Override // defpackage.lr0
    public void a() {
        if (this.g == 0) {
            if (this.b > 0) {
                throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
            }
            if (this.c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }

    public LinearProgressIndicatorSpec(@kya Context context, @l1b AttributeSet attributeSet, @qb0 int i) {
        this(context, attributeSet, i, LinearProgressIndicator.q1);
    }

    public LinearProgressIndicatorSpec(@kya Context context, @l1b AttributeSet attributeSet, @qb0 int i, @qnf int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context, attributeSet, R.styleable.LinearProgressIndicator, R.attr.linearProgressIndicatorStyle, LinearProgressIndicator.q1, new int[0]);
        this.g = typedArrayObtainStyledAttributes.getInt(R.styleable.LinearProgressIndicator_indeterminateAnimationType, 1);
        this.h = typedArrayObtainStyledAttributes.getInt(R.styleable.LinearProgressIndicator_indicatorDirectionLinear, 0);
        typedArrayObtainStyledAttributes.recycle();
        a();
        this.i = this.h == 1;
    }
}
