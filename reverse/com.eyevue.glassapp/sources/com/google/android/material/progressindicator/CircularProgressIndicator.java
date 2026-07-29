package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.R;
import defpackage.dn7;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.qb0;
import defpackage.v1d;
import defpackage.z04;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public final class CircularProgressIndicator extends BaseProgressIndicator<CircularProgressIndicatorSpec> {
    public static final int q1 = R.style.Widget_MaterialComponents_CircularProgressIndicator;
    public static final int r1 = 0;
    public static final int s1 = 1;

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public CircularProgressIndicator(@kya Context context) {
        this(context, null);
    }

    private void initializeDrawables() {
        setIndeterminateDrawable(dn7.createCircularDrawable(getContext(), (CircularProgressIndicatorSpec) this.a));
        setProgressDrawable(z04.createCircularDrawable(getContext(), (CircularProgressIndicatorSpec) this.a));
    }

    public int getIndicatorDirection() {
        return ((CircularProgressIndicatorSpec) this.a).i;
    }

    @v1d
    public int getIndicatorInset() {
        return ((CircularProgressIndicatorSpec) this.a).h;
    }

    @v1d
    public int getIndicatorSize() {
        return ((CircularProgressIndicatorSpec) this.a).g;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public CircularProgressIndicatorSpec i(@kya Context context, @kya AttributeSet attributeSet) {
        return new CircularProgressIndicatorSpec(context, attributeSet);
    }

    public void setIndicatorDirection(int i) {
        ((CircularProgressIndicatorSpec) this.a).i = i;
        invalidate();
    }

    public void setIndicatorInset(@v1d int i) {
        S s = this.a;
        if (((CircularProgressIndicatorSpec) s).h != i) {
            ((CircularProgressIndicatorSpec) s).h = i;
            invalidate();
        }
    }

    public void setIndicatorSize(@v1d int i) {
        int iMax = Math.max(i, getTrackThickness() * 2);
        S s = this.a;
        if (((CircularProgressIndicatorSpec) s).g != iMax) {
            ((CircularProgressIndicatorSpec) s).g = iMax;
            ((CircularProgressIndicatorSpec) s).a();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i) {
        super.setTrackThickness(i);
        ((CircularProgressIndicatorSpec) this.a).a();
    }

    public CircularProgressIndicator(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicator(@kya Context context, @l1b AttributeSet attributeSet, @qb0 int i) {
        super(context, attributeSet, i, q1);
        initializeDrawables();
    }
}
