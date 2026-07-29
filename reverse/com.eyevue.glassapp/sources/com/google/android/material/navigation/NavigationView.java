package com.google.android.material.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.h;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.R;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import defpackage.a64;
import defpackage.cta;
import defpackage.dta;
import defpackage.ey2;
import defpackage.fdg;
import defpackage.fpd;
import defpackage.fwh;
import defpackage.gx2;
import defpackage.kya;
import defpackage.l1b;
import defpackage.me7;
import defpackage.mpe;
import defpackage.npe;
import defpackage.py6;
import defpackage.qnf;
import defpackage.qp9;
import defpackage.r20;
import defpackage.rp9;
import defpackage.sp9;
import defpackage.t7g;
import defpackage.ui4;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.vth;
import defpackage.wp9;
import defpackage.yqf;
import defpackage.z54;
import defpackage.zj8;
import defpackage.zrd;

/* JADX INFO: loaded from: classes4.dex */
public class NavigationView extends ScrimInsetsFrameLayout {
    public static final int[] m1 = {16842912};
    public static final int[] n1 = {-16842910};
    public static final int o1 = R.style.Widget_Design_NavigationView;
    public static final int p1 = 1;

    @kya
    public final cta C;
    public final dta F;
    public c H;
    public final int L;
    public final int[] M;
    public MenuInflater N;
    public ViewTreeObserver.OnGlobalLayoutListener Q;
    public boolean g1;
    public boolean h1;
    public int i1;

    @v1d
    public int j1;

    @l1b
    public Path k1;
    public final RectF l1;

    public class a implements e.a {
        public a() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean onMenuItemSelected(e eVar, MenuItem menuItem) {
            c cVar = NavigationView.this.H;
            return cVar != null && cVar.onNavigationItemSelected(menuItem);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void onMenuModeChange(e eVar) {
        }
    }

    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            NavigationView navigationView = NavigationView.this;
            navigationView.getLocationOnScreen(navigationView.M);
            boolean z = true;
            boolean z2 = NavigationView.this.M[1] == 0;
            NavigationView.this.F.setBehindStatusBar(z2);
            NavigationView navigationView2 = NavigationView.this;
            navigationView2.setDrawTopInsetForeground(z2 && navigationView2.isTopInsetScrimEnabled());
            NavigationView.this.setDrawLeftInsetForeground(NavigationView.this.M[0] == 0 || NavigationView.this.M[0] + NavigationView.this.getWidth() == 0);
            Activity activity = ey2.getActivity(NavigationView.this.getContext());
            if (activity != null) {
                Rect currentWindowBounds = fwh.getCurrentWindowBounds(activity);
                boolean z3 = currentWindowBounds.height() - NavigationView.this.getHeight() == NavigationView.this.M[1];
                boolean z4 = Color.alpha(activity.getWindow().getNavigationBarColor()) != 0;
                NavigationView navigationView3 = NavigationView.this;
                navigationView3.setDrawBottomInsetForeground(z3 && z4 && navigationView3.isBottomInsetScrimEnabled());
                if (currentWindowBounds.width() != NavigationView.this.M[0] && currentWindowBounds.width() - NavigationView.this.getWidth() != NavigationView.this.M[0]) {
                    z = false;
                }
                NavigationView.this.setDrawRightInsetForeground(z);
            }
        }
    }

    public interface c {
        boolean onNavigationItemSelected(@kya MenuItem menuItem);
    }

    public NavigationView(@kya Context context) {
        this(context, null);
    }

    @l1b
    private ColorStateList createDefaultColorStateList(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateList = r20.getColorStateList(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(androidx.appcompat.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = n1;
        return new ColorStateList(new int[][]{iArr, m1, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    @kya
    private Drawable createDefaultItemBackground(@kya fdg fdgVar) {
        return createDefaultItemDrawable(fdgVar, qp9.getColorStateList(getContext(), fdgVar, R.styleable.NavigationView_itemShapeFillColor));
    }

    @kya
    private Drawable createDefaultItemDrawable(@kya fdg fdgVar, @l1b ColorStateList colorStateList) {
        rp9 rp9Var = new rp9(mpe.builder(getContext(), fdgVar.getResourceId(R.styleable.NavigationView_itemShapeAppearance, 0), fdgVar.getResourceId(R.styleable.NavigationView_itemShapeAppearanceOverlay, 0)).build());
        rp9Var.setFillColor(colorStateList);
        return new InsetDrawable((Drawable) rp9Var, fdgVar.getDimensionPixelSize(R.styleable.NavigationView_itemShapeInsetStart, 0), fdgVar.getDimensionPixelSize(R.styleable.NavigationView_itemShapeInsetTop, 0), fdgVar.getDimensionPixelSize(R.styleable.NavigationView_itemShapeInsetEnd, 0), fdgVar.getDimensionPixelSize(R.styleable.NavigationView_itemShapeInsetBottom, 0));
    }

    private MenuInflater getMenuInflater() {
        if (this.N == null) {
            this.N = new yqf(getContext());
        }
        return this.N;
    }

    private boolean hasShapeAppearance(@kya fdg fdgVar) {
        return fdgVar.hasValue(R.styleable.NavigationView_itemShapeAppearance) || fdgVar.hasValue(R.styleable.NavigationView_itemShapeAppearanceOverlay);
    }

    private void maybeUpdateCornerSizeForDrawerLayout(@v1d int i, @v1d int i2) {
        if (!(getParent() instanceof DrawerLayout) || this.j1 <= 0 || !(getBackground() instanceof rp9)) {
            this.k1 = null;
            this.l1.setEmpty();
            return;
        }
        rp9 rp9Var = (rp9) getBackground();
        mpe.b builder = rp9Var.getShapeAppearanceModel().toBuilder();
        if (py6.getAbsoluteGravity(this.i1, vfh.getLayoutDirection(this)) == 3) {
            builder.setTopRightCornerSize(this.j1);
            builder.setBottomRightCornerSize(this.j1);
        } else {
            builder.setTopLeftCornerSize(this.j1);
            builder.setBottomLeftCornerSize(this.j1);
        }
        rp9Var.setShapeAppearanceModel(builder.build());
        if (this.k1 == null) {
            this.k1 = new Path();
        }
        this.k1.reset();
        this.l1.set(0.0f, 0.0f, i, i2);
        npe.getInstance().calculatePath(rp9Var.getShapeAppearanceModel(), rp9Var.getInterpolation(), this.l1, this.k1);
        invalidate();
    }

    private void setupInsetScrimsListener() {
        this.Q = new b();
        getViewTreeObserver().addOnGlobalLayoutListener(this.Q);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    @fpd({fpd.a.LIBRARY_GROUP})
    public void a(@kya vth vthVar) {
        this.F.dispatchApplyWindowInsets(vthVar);
    }

    public void addHeaderView(@kya View view) {
        this.F.addHeaderView(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@kya Canvas canvas) {
        if (this.k1 == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.k1);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    @l1b
    public MenuItem getCheckedItem() {
        return this.F.getCheckedItem();
    }

    @v1d
    public int getDividerInsetEnd() {
        return this.F.getDividerInsetEnd();
    }

    @v1d
    public int getDividerInsetStart() {
        return this.F.getDividerInsetStart();
    }

    public int getHeaderCount() {
        return this.F.getHeaderCount();
    }

    public View getHeaderView(int i) {
        return this.F.getHeaderView(i);
    }

    @l1b
    public Drawable getItemBackground() {
        return this.F.getItemBackground();
    }

    @a64
    public int getItemHorizontalPadding() {
        return this.F.getItemHorizontalPadding();
    }

    @a64
    public int getItemIconPadding() {
        return this.F.getItemIconPadding();
    }

    @l1b
    public ColorStateList getItemIconTintList() {
        return this.F.getItemTintList();
    }

    public int getItemMaxLines() {
        return this.F.getItemMaxLines();
    }

    @l1b
    public ColorStateList getItemTextColor() {
        return this.F.getItemTextColor();
    }

    @v1d
    public int getItemVerticalPadding() {
        return this.F.getItemVerticalPadding();
    }

    @kya
    public Menu getMenu() {
        return this.C;
    }

    @v1d
    public int getSubheaderInsetEnd() {
        return this.F.getSubheaderInsetEnd();
    }

    @v1d
    public int getSubheaderInsetStart() {
        return this.F.getSubheaderInsetStart();
    }

    public View inflateHeaderView(@zj8 int i) {
        return this.F.inflateHeaderView(i);
    }

    public void inflateMenu(int i) {
        this.F.setUpdateSuspended(true);
        getMenuInflater().inflate(i, this.C);
        this.F.setUpdateSuspended(false);
        this.F.updateMenuView(false);
    }

    public boolean isBottomInsetScrimEnabled() {
        return this.h1;
    }

    public boolean isTopInsetScrimEnabled() {
        return this.g1;
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        sp9.setParentAbsoluteElevation(this);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.Q);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.L), 1073741824);
        } else if (mode == 0) {
            i = View.MeasureSpec.makeMeasureSpec(this.L, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.C.restorePresenterStates(savedState.a);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.a = bundle;
        this.C.savePresenterStates(bundle);
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        maybeUpdateCornerSizeForDrawerLayout(i, i2);
    }

    public void removeHeaderView(@kya View view) {
        this.F.removeHeaderView(view);
    }

    public void setBottomInsetScrimEnabled(boolean z) {
        this.h1 = z;
    }

    public void setCheckedItem(@me7 int i) {
        MenuItem menuItemFindItem = this.C.findItem(i);
        if (menuItemFindItem != null) {
            this.F.setCheckedItem((h) menuItemFindItem);
        }
    }

    public void setDividerInsetEnd(@v1d int i) {
        this.F.setDividerInsetEnd(i);
    }

    public void setDividerInsetStart(@v1d int i) {
        this.F.setDividerInsetStart(i);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        sp9.setElevation(this, f);
    }

    public void setItemBackground(@l1b Drawable drawable) {
        this.F.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(@ui4 int i) {
        setItemBackground(gx2.getDrawable(getContext(), i));
    }

    public void setItemHorizontalPadding(@a64 int i) {
        this.F.setItemHorizontalPadding(i);
    }

    public void setItemHorizontalPaddingResource(@z54 int i) {
        this.F.setItemHorizontalPadding(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconPadding(@a64 int i) {
        this.F.setItemIconPadding(i);
    }

    public void setItemIconPaddingResource(int i) {
        this.F.setItemIconPadding(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconSize(@a64 int i) {
        this.F.setItemIconSize(i);
    }

    public void setItemIconTintList(@l1b ColorStateList colorStateList) {
        this.F.setItemIconTintList(colorStateList);
    }

    public void setItemMaxLines(int i) {
        this.F.setItemMaxLines(i);
    }

    public void setItemTextAppearance(@qnf int i) {
        this.F.setItemTextAppearance(i);
    }

    public void setItemTextColor(@l1b ColorStateList colorStateList) {
        this.F.setItemTextColor(colorStateList);
    }

    public void setItemVerticalPadding(@v1d int i) {
        this.F.setItemVerticalPadding(i);
    }

    public void setItemVerticalPaddingResource(@z54 int i) {
        this.F.setItemVerticalPadding(getResources().getDimensionPixelSize(i));
    }

    public void setNavigationItemSelectedListener(@l1b c cVar) {
        this.H = cVar;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        super.setOverScrollMode(i);
        dta dtaVar = this.F;
        if (dtaVar != null) {
            dtaVar.setOverScrollMode(i);
        }
    }

    public void setSubheaderInsetEnd(@v1d int i) {
        this.F.setSubheaderInsetEnd(i);
    }

    public void setSubheaderInsetStart(@v1d int i) {
        this.F.setSubheaderInsetStart(i);
    }

    public void setTopInsetScrimEnabled(boolean z) {
        this.g1 = z;
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        @l1b
        public Bundle a;

        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            @kya
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            @kya
            public SavedState createFromParcel(@kya Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @l1b
            public SavedState createFromParcel(@kya Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(@kya Parcel parcel, @l1b ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@kya Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.a);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public NavigationView(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.navigationViewStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NavigationView(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        ColorStateList colorStateListCreateDefaultColorStateList;
        int i2 = o1;
        super(wp9.wrap(context, attributeSet, i, i2), attributeSet, i);
        dta dtaVar = new dta();
        this.F = dtaVar;
        this.M = new int[2];
        this.g1 = true;
        this.h1 = true;
        this.i1 = 0;
        this.j1 = 0;
        this.l1 = new RectF();
        Context context2 = getContext();
        cta ctaVar = new cta(context2);
        this.C = ctaVar;
        fdg fdgVarObtainTintedStyledAttributes = t7g.obtainTintedStyledAttributes(context2, attributeSet, R.styleable.NavigationView, i, i2, new int[0]);
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationView_android_background)) {
            vfh.setBackground(this, fdgVarObtainTintedStyledAttributes.getDrawable(R.styleable.NavigationView_android_background));
        }
        this.j1 = fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationView_drawerLayoutCornerSize, 0);
        this.i1 = fdgVarObtainTintedStyledAttributes.getInt(R.styleable.NavigationView_android_layout_gravity, 0);
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            mpe mpeVarBuild = mpe.builder(context2, attributeSet, i, i2).build();
            Drawable background = getBackground();
            rp9 rp9Var = new rp9(mpeVarBuild);
            if (background instanceof ColorDrawable) {
                rp9Var.setFillColor(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            rp9Var.initializeElevationOverlay(context2);
            vfh.setBackground(this, rp9Var);
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationView_elevation)) {
            setElevation(fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationView_elevation, 0));
        }
        setFitsSystemWindows(fdgVarObtainTintedStyledAttributes.getBoolean(R.styleable.NavigationView_android_fitsSystemWindows, false));
        this.L = fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationView_android_maxWidth, 0);
        ColorStateList colorStateList = fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationView_subheaderColor) ? fdgVarObtainTintedStyledAttributes.getColorStateList(R.styleable.NavigationView_subheaderColor) : null;
        int resourceId = fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationView_subheaderTextAppearance) ? fdgVarObtainTintedStyledAttributes.getResourceId(R.styleable.NavigationView_subheaderTextAppearance, 0) : 0;
        if (resourceId == 0 && colorStateList == null) {
            colorStateList = createDefaultColorStateList(android.R.attr.textColorSecondary);
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationView_itemIconTint)) {
            colorStateListCreateDefaultColorStateList = fdgVarObtainTintedStyledAttributes.getColorStateList(R.styleable.NavigationView_itemIconTint);
        } else {
            colorStateListCreateDefaultColorStateList = createDefaultColorStateList(android.R.attr.textColorSecondary);
        }
        int resourceId2 = fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationView_itemTextAppearance) ? fdgVarObtainTintedStyledAttributes.getResourceId(R.styleable.NavigationView_itemTextAppearance, 0) : 0;
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationView_itemIconSize)) {
            setItemIconSize(fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationView_itemIconSize, 0));
        }
        ColorStateList colorStateList2 = fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationView_itemTextColor) ? fdgVarObtainTintedStyledAttributes.getColorStateList(R.styleable.NavigationView_itemTextColor) : null;
        if (resourceId2 == 0 && colorStateList2 == null) {
            colorStateList2 = createDefaultColorStateList(android.R.attr.textColorPrimary);
        }
        Drawable drawable = fdgVarObtainTintedStyledAttributes.getDrawable(R.styleable.NavigationView_itemBackground);
        if (drawable == null && hasShapeAppearance(fdgVarObtainTintedStyledAttributes)) {
            drawable = createDefaultItemBackground(fdgVarObtainTintedStyledAttributes);
            ColorStateList colorStateList3 = qp9.getColorStateList(context2, fdgVarObtainTintedStyledAttributes, R.styleable.NavigationView_itemRippleColor);
            if (colorStateList3 != null) {
                dtaVar.setItemForeground(new RippleDrawable(zrd.sanitizeRippleDrawableColor(colorStateList3), null, createDefaultItemDrawable(fdgVarObtainTintedStyledAttributes, null)));
            }
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationView_itemHorizontalPadding)) {
            setItemHorizontalPadding(fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationView_itemHorizontalPadding, 0));
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationView_itemVerticalPadding)) {
            setItemVerticalPadding(fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationView_itemVerticalPadding, 0));
        }
        setDividerInsetStart(fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationView_dividerInsetStart, 0));
        setDividerInsetEnd(fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationView_dividerInsetEnd, 0));
        setSubheaderInsetStart(fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationView_subheaderInsetStart, 0));
        setSubheaderInsetEnd(fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationView_subheaderInsetEnd, 0));
        setTopInsetScrimEnabled(fdgVarObtainTintedStyledAttributes.getBoolean(R.styleable.NavigationView_topInsetScrimEnabled, this.g1));
        setBottomInsetScrimEnabled(fdgVarObtainTintedStyledAttributes.getBoolean(R.styleable.NavigationView_bottomInsetScrimEnabled, this.h1));
        int dimensionPixelSize = fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationView_itemIconPadding, 0);
        setItemMaxLines(fdgVarObtainTintedStyledAttributes.getInt(R.styleable.NavigationView_itemMaxLines, 1));
        ctaVar.setCallback(new a());
        dtaVar.setId(1);
        dtaVar.initForMenu(context2, ctaVar);
        if (resourceId != 0) {
            dtaVar.setSubheaderTextAppearance(resourceId);
        }
        dtaVar.setSubheaderColor(colorStateList);
        dtaVar.setItemIconTintList(colorStateListCreateDefaultColorStateList);
        dtaVar.setOverScrollMode(getOverScrollMode());
        if (resourceId2 != 0) {
            dtaVar.setItemTextAppearance(resourceId2);
        }
        dtaVar.setItemTextColor(colorStateList2);
        dtaVar.setItemBackground(drawable);
        dtaVar.setItemIconPadding(dimensionPixelSize);
        ctaVar.addMenuPresenter(dtaVar);
        addView((View) dtaVar.getMenuView(this));
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationView_menu)) {
            inflateMenu(fdgVarObtainTintedStyledAttributes.getResourceId(R.styleable.NavigationView_menu, 0));
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationView_headerLayout)) {
            inflateHeaderView(fdgVarObtainTintedStyledAttributes.getResourceId(R.styleable.NavigationView_headerLayout, 0));
        }
        fdgVarObtainTintedStyledAttributes.recycle();
        setupInsetScrimsListener();
    }

    public void setCheckedItem(@kya MenuItem menuItem) {
        MenuItem menuItemFindItem = this.C.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.F.setCheckedItem((h) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
