package com.google.android.material.navigationrail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.R;
import com.google.android.material.navigation.NavigationBarView;
import defpackage.fdg;
import defpackage.fpd;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.t7g;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.vth;
import defpackage.zj8;

/* JADX INFO: loaded from: classes4.dex */
public class NavigationRailView extends NavigationBarView {
    public static final int h1 = 49;
    public static final int i1 = 7;
    public static final int j1 = 49;
    public static final int k1 = -1;
    public final int M;

    @l1b
    public View N;

    @l1b
    public Boolean Q;

    @l1b
    public Boolean g1;

    public class a implements jjh.e {
        public a() {
        }

        @Override // jjh.e
        @kya
        public vth onApplyWindowInsets(View view, @kya vth vthVar, @kya jjh.f fVar) {
            NavigationRailView navigationRailView = NavigationRailView.this;
            if (navigationRailView.shouldApplyWindowInsetPadding(navigationRailView.Q)) {
                fVar.b += vthVar.getInsets(vth.m.systemBars()).b;
            }
            NavigationRailView navigationRailView2 = NavigationRailView.this;
            if (navigationRailView2.shouldApplyWindowInsetPadding(navigationRailView2.g1)) {
                fVar.d += vthVar.getInsets(vth.m.systemBars()).d;
            }
            boolean z = vfh.getLayoutDirection(view) == 1;
            int systemWindowInsetLeft = vthVar.getSystemWindowInsetLeft();
            int systemWindowInsetRight = vthVar.getSystemWindowInsetRight();
            int i = fVar.a;
            if (z) {
                systemWindowInsetLeft = systemWindowInsetRight;
            }
            fVar.a = i + systemWindowInsetLeft;
            fVar.applyToView(view);
            return vthVar;
        }
    }

    public NavigationRailView(@kya Context context) {
        this(context, null);
    }

    private void applyWindowInsets() {
        jjh.doOnApplyWindowInsets(this, new a());
    }

    private NavigationRailMenuView getNavigationRailMenuView() {
        return (NavigationRailMenuView) getMenuView();
    }

    private boolean isHeaderViewVisible() {
        View view = this.N;
        return (view == null || view.getVisibility() == 8) ? false : true;
    }

    private int makeMinWidthSpec(int i) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        if (View.MeasureSpec.getMode(i) == 1073741824 || suggestedMinimumWidth <= 0) {
            return i;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), suggestedMinimumWidth + getPaddingLeft() + getPaddingRight()), 1073741824);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldApplyWindowInsetPadding(Boolean bool) {
        return bool != null ? bool.booleanValue() : vfh.getFitsSystemWindows(this);
    }

    public void addHeaderView(@zj8 int i) {
        addHeaderView(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) this, false));
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public NavigationRailMenuView c(@kya Context context) {
        return new NavigationRailMenuView(context);
    }

    @l1b
    public View getHeaderView() {
        return this.N;
    }

    public int getItemMinimumHeight() {
        return ((NavigationRailMenuView) getMenuView()).getItemMinimumHeight();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return 7;
    }

    public int getMenuGravity() {
        return getNavigationRailMenuView().getMenuGravity();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        NavigationRailMenuView navigationRailMenuView = getNavigationRailMenuView();
        int i5 = 0;
        if (isHeaderViewVisible()) {
            int bottom = this.N.getBottom() + this.M;
            int top = navigationRailMenuView.getTop();
            if (top < bottom) {
                i5 = bottom - top;
            }
        } else if (navigationRailMenuView.j()) {
            i5 = this.M;
        }
        if (i5 > 0) {
            navigationRailMenuView.layout(navigationRailMenuView.getLeft(), navigationRailMenuView.getTop() + i5, navigationRailMenuView.getRight(), navigationRailMenuView.getBottom() + i5);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iMakeMinWidthSpec = makeMinWidthSpec(i);
        super.onMeasure(iMakeMinWidthSpec, i2);
        if (isHeaderViewVisible()) {
            measureChild(getNavigationRailMenuView(), iMakeMinWidthSpec, View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - this.N.getMeasuredHeight()) - this.M, Integer.MIN_VALUE));
        }
    }

    public void removeHeaderView() {
        View view = this.N;
        if (view != null) {
            removeView(view);
            this.N = null;
        }
    }

    public void setItemMinimumHeight(@v1d int i) {
        ((NavigationRailMenuView) getMenuView()).setItemMinimumHeight(i);
    }

    public void setMenuGravity(int i) {
        getNavigationRailMenuView().setMenuGravity(i);
    }

    public NavigationRailView(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.navigationRailStyle);
    }

    public void addHeaderView(@kya View view) {
        removeHeaderView();
        this.N = view;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        layoutParams.topMargin = this.M;
        addView(view, 0, layoutParams);
    }

    public NavigationRailView(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.Widget_MaterialComponents_NavigationRailView);
    }

    public NavigationRailView(@kya Context context, @l1b AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.Q = null;
        this.g1 = null;
        this.M = getResources().getDimensionPixelSize(R.dimen.mtrl_navigation_rail_margin);
        fdg fdgVarObtainTintedStyledAttributes = t7g.obtainTintedStyledAttributes(getContext(), attributeSet, R.styleable.NavigationRailView, i, i2, new int[0]);
        int resourceId = fdgVarObtainTintedStyledAttributes.getResourceId(R.styleable.NavigationRailView_headerLayout, 0);
        if (resourceId != 0) {
            addHeaderView(resourceId);
        }
        setMenuGravity(fdgVarObtainTintedStyledAttributes.getInt(R.styleable.NavigationRailView_menuGravity, 49));
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationRailView_itemMinHeight)) {
            setItemMinimumHeight(fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationRailView_itemMinHeight, -1));
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationRailView_paddingTopSystemWindowInsets)) {
            this.Q = Boolean.valueOf(fdgVarObtainTintedStyledAttributes.getBoolean(R.styleable.NavigationRailView_paddingTopSystemWindowInsets, false));
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationRailView_paddingBottomSystemWindowInsets)) {
            this.g1 = Boolean.valueOf(fdgVarObtainTintedStyledAttributes.getBoolean(R.styleable.NavigationRailView_paddingBottomSystemWindowInsets, false));
        }
        fdgVarObtainTintedStyledAttributes.recycle();
        applyWindowInsets();
    }
}
