package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.R;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.google.android.material.navigation.NavigationBarView;
import defpackage.fdg;
import defpackage.fpd;
import defpackage.gx2;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.t7g;
import defpackage.vfh;
import defpackage.vth;

/* JADX INFO: loaded from: classes4.dex */
public class BottomNavigationView extends NavigationBarView {
    public static final int M = 5;

    public class a implements jjh.e {
        public a() {
        }

        @Override // jjh.e
        @kya
        public vth onApplyWindowInsets(View view, @kya vth vthVar, @kya jjh.f fVar) {
            fVar.d += vthVar.getSystemWindowInsetBottom();
            boolean z = vfh.getLayoutDirection(view) == 1;
            int systemWindowInsetLeft = vthVar.getSystemWindowInsetLeft();
            int systemWindowInsetRight = vthVar.getSystemWindowInsetRight();
            fVar.a += z ? systemWindowInsetRight : systemWindowInsetLeft;
            int i = fVar.c;
            if (!z) {
                systemWindowInsetLeft = systemWindowInsetRight;
            }
            fVar.c = i + systemWindowInsetLeft;
            fVar.applyToView(view);
            return vthVar;
        }
    }

    @Deprecated
    public interface b extends NavigationBarView.c {
    }

    @Deprecated
    public interface c extends NavigationBarView.d {
    }

    public BottomNavigationView(@kya Context context) {
        this(context, null);
    }

    private void addCompatibilityTopDivider(@kya Context context) {
        View view = new View(context);
        view.setBackgroundColor(gx2.getColor(context, R.color.design_bottom_navigation_shadow_color));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(R.dimen.design_bottom_navigation_shadow_height)));
        addView(view);
    }

    private void applyWindowInsets() {
        jjh.doOnApplyWindowInsets(this, new a());
    }

    private int makeMinHeightSpec(int i) {
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (View.MeasureSpec.getMode(i) == 1073741824 || suggestedMinimumHeight <= 0) {
            return i;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), suggestedMinimumHeight + getPaddingTop() + getPaddingBottom()), 1073741824);
    }

    private boolean shouldDrawCompatibilityTopDivider() {
        return false;
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public NavigationBarMenuView c(@kya Context context) {
        return new BottomNavigationMenuView(context);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return 5;
    }

    public boolean isItemHorizontalTranslationEnabled() {
        return ((BottomNavigationMenuView) getMenuView()).isItemHorizontalTranslationEnabled();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, makeMinHeightSpec(i2));
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        BottomNavigationMenuView bottomNavigationMenuView = (BottomNavigationMenuView) getMenuView();
        if (bottomNavigationMenuView.isItemHorizontalTranslationEnabled() != z) {
            bottomNavigationMenuView.setItemHorizontalTranslationEnabled(z);
            getPresenter().updateMenuView(false);
        }
    }

    @Deprecated
    public void setOnNavigationItemReselectedListener(@l1b b bVar) {
        setOnItemReselectedListener(bVar);
    }

    @Deprecated
    public void setOnNavigationItemSelectedListener(@l1b c cVar) {
        setOnItemSelectedListener(cVar);
    }

    public BottomNavigationView(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomNavigationStyle);
    }

    public BottomNavigationView(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.Widget_Design_BottomNavigationView);
    }

    public BottomNavigationView(@kya Context context, @l1b AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Context context2 = getContext();
        fdg fdgVarObtainTintedStyledAttributes = t7g.obtainTintedStyledAttributes(context2, attributeSet, R.styleable.BottomNavigationView, i, i2, new int[0]);
        setItemHorizontalTranslationEnabled(fdgVarObtainTintedStyledAttributes.getBoolean(R.styleable.BottomNavigationView_itemHorizontalTranslationEnabled, true));
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.BottomNavigationView_android_minHeight)) {
            setMinimumHeight(fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.BottomNavigationView_android_minHeight, 0));
        }
        if (fdgVarObtainTintedStyledAttributes.getBoolean(R.styleable.BottomNavigationView_compatShadowEnabled, true) && shouldDrawCompatibilityTopDivider()) {
            addCompatibilityTopDivider(context2);
        }
        fdgVarObtainTintedStyledAttributes.recycle();
        applyWindowInsets();
    }
}
