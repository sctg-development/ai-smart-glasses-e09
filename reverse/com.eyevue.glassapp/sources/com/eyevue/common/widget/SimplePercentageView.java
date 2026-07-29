package com.eyevue.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import defpackage.ddf;
import defpackage.dza;
import defpackage.gb8;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.t08;
import defpackage.y6d;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 0)
public final class SimplePercentageView extends View {
    public static final int b = 8;
    public float a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public SimplePercentageView(@dza Context context) {
        this(context, null, 0, 6, null);
        t08.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.getMeasuredHeight() > 0) {
                setMeasuredDimension(View.getDefaultSize(getSuggestedMinimumWidth(), i), (int) (viewGroup.getMeasuredHeight() * this.a));
                return;
            }
        }
        super.onMeasure(i, i2);
    }

    public final void setHeightPercentage(float f) {
        this.a = y6d.coerceIn(f, 0.0f, 1.0f);
        requestLayout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public SimplePercentageView(@dza Context context, @k1b AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        t08.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SimplePercentageView(Context context, AttributeSet attributeSet, int i, int i2, oo3 oo3Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @gb8
    public SimplePercentageView(@dza Context context, @k1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        t08.checkNotNullParameter(context, "context");
    }
}
