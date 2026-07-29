package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R;
import defpackage.a64;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.qy;
import defpackage.wja;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes4.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c<V> {
    public static final int o = 225;
    public static final int p = 175;
    public static final int q = R.attr.motionDurationLong2;
    public static final int r = R.attr.motionDurationMedium4;
    public static final int s = R.attr.motionEasingEmphasizedInterpolator;
    public static final int t = 1;
    public static final int u = 2;

    @kya
    public final LinkedHashSet<b> f;
    public int g;
    public int h;
    public TimeInterpolator i;
    public TimeInterpolator j;
    public int k;

    @c
    public int l;
    public int m;

    @l1b
    public ViewPropertyAnimator n;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.n = null;
        }
    }

    public interface b {
        void onStateChanged(@kya View view, @c int i);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public @interface c {
    }

    public HideBottomViewOnScrollBehavior() {
        this.f = new LinkedHashSet<>();
        this.k = 0;
        this.l = 2;
        this.m = 0;
    }

    private void animateChildTo(@kya V v, int i, long j, TimeInterpolator timeInterpolator) {
        this.n = v.animate().translationY(i).setInterpolator(timeInterpolator).setDuration(j).setListener(new a());
    }

    private void updateCurrentState(@kya V v, @c int i) {
        this.l = i;
        Iterator<b> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onStateChanged(v, this.l);
        }
    }

    public void addOnScrollStateChangedListener(@kya b bVar) {
        this.f.add(bVar);
    }

    public void clearOnScrollStateChangedListeners() {
        this.f.clear();
    }

    public boolean isScrolledDown() {
        return this.l == 1;
    }

    public boolean isScrolledUp() {
        return this.l == 2;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onLayoutChild(@kya CoordinatorLayout coordinatorLayout, @kya V v, int i) {
        this.k = v.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v.getLayoutParams()).bottomMargin;
        this.g = wja.resolveThemeDuration(v.getContext(), q, 225);
        this.h = wja.resolveThemeDuration(v.getContext(), r, p);
        Context context = v.getContext();
        int i2 = s;
        this.i = wja.resolveThemeInterpolator(context, i2, qy.d);
        this.j = wja.resolveThemeInterpolator(v.getContext(), i2, qy.c);
        return super.onLayoutChild(coordinatorLayout, v, i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, @kya V v, @kya View view, int i, int i2, int i3, int i4, int i5, @kya int[] iArr) {
        if (i2 > 0) {
            slideDown(v);
        } else if (i2 < 0) {
            slideUp(v);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onStartNestedScroll(@kya CoordinatorLayout coordinatorLayout, @kya V v, @kya View view, @kya View view2, int i, int i2) {
        return i == 2;
    }

    public void removeOnScrollStateChangedListener(@kya b bVar) {
        this.f.remove(bVar);
    }

    public void setAdditionalHiddenOffsetY(@kya V v, @a64 int i) {
        this.m = i;
        if (this.l == 1) {
            v.setTranslationY(this.k + i);
        }
    }

    public void slideDown(@kya V v) {
        slideDown(v, true);
    }

    public void slideUp(@kya V v) {
        slideUp(v, true);
    }

    public void slideDown(@kya V v, boolean z) {
        if (isScrolledDown()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.n;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        updateCurrentState(v, 1);
        int i = this.k + this.m;
        if (z) {
            animateChildTo(v, i, this.h, this.j);
        } else {
            v.setTranslationY(i);
        }
    }

    public void slideUp(@kya V v, boolean z) {
        if (isScrolledUp()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.n;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        updateCurrentState(v, 2);
        if (z) {
            animateChildTo(v, 0, this.g, this.i);
        } else {
            v.setTranslationY(0);
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = new LinkedHashSet<>();
        this.k = 0;
        this.l = 2;
        this.m = 0;
    }
}
