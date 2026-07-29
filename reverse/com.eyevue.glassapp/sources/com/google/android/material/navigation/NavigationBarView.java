package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.k;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import defpackage.a64;
import defpackage.bta;
import defpackage.fdg;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.me7;
import defpackage.mi4;
import defpackage.mpe;
import defpackage.qb0;
import defpackage.qnf;
import defpackage.qp9;
import defpackage.rp9;
import defpackage.sp9;
import defpackage.t7g;
import defpackage.ui4;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.wp9;
import defpackage.yqf;
import defpackage.z54;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NavigationBarView extends FrameLayout {
    public static final int C = 0;
    public static final int F = 1;
    public static final int H = 2;
    public static final int L = 1;
    public static final int m = -1;

    @kya
    public final bta a;

    @kya
    public final NavigationBarMenuView b;

    @kya
    public final NavigationBarPresenter c;
    public MenuInflater d;
    public d e;
    public c f;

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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private void readFromParcel(@kya Parcel parcel, ClassLoader classLoader) {
            this.a = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@kya Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.a);
        }

        public SavedState(@kya Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            readFromParcel(parcel, classLoader == null ? getClass().getClassLoader() : classLoader);
        }
    }

    public class a implements e.a {
        public a() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean onMenuItemSelected(e eVar, @kya MenuItem menuItem) {
            if (NavigationBarView.this.f == null || menuItem.getItemId() != NavigationBarView.this.getSelectedItemId()) {
                return (NavigationBarView.this.e == null || NavigationBarView.this.e.onNavigationItemSelected(menuItem)) ? false : true;
            }
            NavigationBarView.this.f.onNavigationItemReselected(menuItem);
            return true;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void onMenuModeChange(e eVar) {
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public interface c {
        void onNavigationItemReselected(@kya MenuItem menuItem);
    }

    public interface d {
        boolean onNavigationItemSelected(@kya MenuItem menuItem);
    }

    public NavigationBarView(@kya Context context, @l1b AttributeSet attributeSet, @qb0 int i, @qnf int i2) {
        super(wp9.wrap(context, attributeSet, i, i2), attributeSet, i);
        NavigationBarPresenter navigationBarPresenter = new NavigationBarPresenter();
        this.c = navigationBarPresenter;
        Context context2 = getContext();
        fdg fdgVarObtainTintedStyledAttributes = t7g.obtainTintedStyledAttributes(context2, attributeSet, R.styleable.NavigationBarView, i, i2, R.styleable.NavigationBarView_itemTextAppearanceInactive, R.styleable.NavigationBarView_itemTextAppearanceActive);
        bta btaVar = new bta(context2, getClass(), getMaxItemCount());
        this.a = btaVar;
        NavigationBarMenuView navigationBarMenuViewC = c(context2);
        this.b = navigationBarMenuViewC;
        navigationBarPresenter.setMenuView(navigationBarMenuViewC);
        navigationBarPresenter.setId(1);
        navigationBarMenuViewC.setPresenter(navigationBarPresenter);
        btaVar.addMenuPresenter(navigationBarPresenter);
        navigationBarPresenter.initForMenu(getContext(), btaVar);
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationBarView_itemIconTint)) {
            navigationBarMenuViewC.setIconTintList(fdgVarObtainTintedStyledAttributes.getColorStateList(R.styleable.NavigationBarView_itemIconTint));
        } else {
            navigationBarMenuViewC.setIconTintList(navigationBarMenuViewC.createDefaultColorStateList(android.R.attr.textColorSecondary));
        }
        setItemIconSize(fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationBarView_itemIconSize, getResources().getDimensionPixelSize(R.dimen.mtrl_navigation_bar_item_default_icon_size)));
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationBarView_itemTextAppearanceInactive)) {
            setItemTextAppearanceInactive(fdgVarObtainTintedStyledAttributes.getResourceId(R.styleable.NavigationBarView_itemTextAppearanceInactive, 0));
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationBarView_itemTextAppearanceActive)) {
            setItemTextAppearanceActive(fdgVarObtainTintedStyledAttributes.getResourceId(R.styleable.NavigationBarView_itemTextAppearanceActive, 0));
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationBarView_itemTextColor)) {
            setItemTextColor(fdgVarObtainTintedStyledAttributes.getColorStateList(R.styleable.NavigationBarView_itemTextColor));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            vfh.setBackground(this, createMaterialShapeDrawableBackground(context2));
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationBarView_itemPaddingTop)) {
            setItemPaddingTop(fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationBarView_itemPaddingTop, 0));
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationBarView_itemPaddingBottom)) {
            setItemPaddingBottom(fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationBarView_itemPaddingBottom, 0));
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationBarView_elevation)) {
            setElevation(fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.NavigationBarView_elevation, 0));
        }
        mi4.setTintList(getBackground().mutate(), qp9.getColorStateList(context2, fdgVarObtainTintedStyledAttributes, R.styleable.NavigationBarView_backgroundTint));
        setLabelVisibilityMode(fdgVarObtainTintedStyledAttributes.getInteger(R.styleable.NavigationBarView_labelVisibilityMode, -1));
        int resourceId = fdgVarObtainTintedStyledAttributes.getResourceId(R.styleable.NavigationBarView_itemBackground, 0);
        if (resourceId != 0) {
            navigationBarMenuViewC.setItemBackgroundRes(resourceId);
        } else {
            setItemRippleColor(qp9.getColorStateList(context2, fdgVarObtainTintedStyledAttributes, R.styleable.NavigationBarView_itemRippleColor));
        }
        int resourceId2 = fdgVarObtainTintedStyledAttributes.getResourceId(R.styleable.NavigationBarView_itemActiveIndicatorStyle, 0);
        if (resourceId2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId2, R.styleable.NavigationBarActiveIndicator);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.NavigationBarActiveIndicator_android_width, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.NavigationBarActiveIndicator_android_height, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.NavigationBarActiveIndicator_marginHorizontal, 0));
            setItemActiveIndicatorColor(qp9.getColorStateList(context2, typedArrayObtainStyledAttributes, R.styleable.NavigationBarActiveIndicator_android_color));
            setItemActiveIndicatorShapeAppearance(mpe.builder(context2, typedArrayObtainStyledAttributes.getResourceId(R.styleable.NavigationBarActiveIndicator_shapeAppearance, 0), 0).build());
            typedArrayObtainStyledAttributes.recycle();
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.NavigationBarView_menu)) {
            inflateMenu(fdgVarObtainTintedStyledAttributes.getResourceId(R.styleable.NavigationBarView_menu, 0));
        }
        fdgVarObtainTintedStyledAttributes.recycle();
        addView(navigationBarMenuViewC);
        btaVar.setCallback(new a());
    }

    @kya
    private rp9 createMaterialShapeDrawableBackground(Context context) {
        rp9 rp9Var = new rp9();
        Drawable background = getBackground();
        if (background instanceof ColorDrawable) {
            rp9Var.setFillColor(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
        }
        rp9Var.initializeElevationOverlay(context);
        return rp9Var;
    }

    private MenuInflater getMenuInflater() {
        if (this.d == null) {
            this.d = new yqf(getContext());
        }
        return this.d;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public abstract NavigationBarMenuView c(@kya Context context);

    @l1b
    public com.google.android.material.badge.a getBadge(int i) {
        return this.b.getBadge(i);
    }

    @l1b
    public ColorStateList getItemActiveIndicatorColor() {
        return this.b.getItemActiveIndicatorColor();
    }

    @v1d
    public int getItemActiveIndicatorHeight() {
        return this.b.getItemActiveIndicatorHeight();
    }

    @v1d
    public int getItemActiveIndicatorMarginHorizontal() {
        return this.b.getItemActiveIndicatorMarginHorizontal();
    }

    @l1b
    public mpe getItemActiveIndicatorShapeAppearance() {
        return this.b.getItemActiveIndicatorShapeAppearance();
    }

    @v1d
    public int getItemActiveIndicatorWidth() {
        return this.b.getItemActiveIndicatorWidth();
    }

    @l1b
    public Drawable getItemBackground() {
        return this.b.getItemBackground();
    }

    @ui4
    @Deprecated
    public int getItemBackgroundResource() {
        return this.b.getItemBackgroundRes();
    }

    @a64
    public int getItemIconSize() {
        return this.b.getItemIconSize();
    }

    @l1b
    public ColorStateList getItemIconTintList() {
        return this.b.getIconTintList();
    }

    @v1d
    public int getItemPaddingBottom() {
        return this.b.getItemPaddingBottom();
    }

    @v1d
    public int getItemPaddingTop() {
        return this.b.getItemPaddingTop();
    }

    @l1b
    public ColorStateList getItemRippleColor() {
        return this.b.getItemRippleColor();
    }

    @qnf
    public int getItemTextAppearanceActive() {
        return this.b.getItemTextAppearanceActive();
    }

    @qnf
    public int getItemTextAppearanceInactive() {
        return this.b.getItemTextAppearanceInactive();
    }

    @l1b
    public ColorStateList getItemTextColor() {
        return this.b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.b.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    @kya
    public Menu getMenu() {
        return this.a;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public k getMenuView() {
        return this.b;
    }

    @kya
    public com.google.android.material.badge.a getOrCreateBadge(int i) {
        return this.b.d(i);
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public NavigationBarPresenter getPresenter() {
        return this.c;
    }

    @me7
    public int getSelectedItemId() {
        return this.b.getSelectedItemId();
    }

    public void inflateMenu(int i) {
        this.c.setUpdateSuspended(true);
        getMenuInflater().inflate(i, this.a);
        this.c.setUpdateSuspended(false);
        this.c.updateMenuView(true);
    }

    public boolean isItemActiveIndicatorEnabled() {
        return this.b.getItemActiveIndicatorEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        sp9.setParentAbsoluteElevation(this);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(@l1b Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.a.restorePresenterStates(savedState.a);
    }

    @Override // android.view.View
    @kya
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.a = bundle;
        this.a.savePresenterStates(bundle);
        return savedState;
    }

    public void removeBadge(int i) {
        this.b.g(i);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        sp9.setElevation(this, f);
    }

    public void setItemActiveIndicatorColor(@l1b ColorStateList colorStateList) {
        this.b.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.b.setItemActiveIndicatorEnabled(z);
    }

    public void setItemActiveIndicatorHeight(@v1d int i) {
        this.b.setItemActiveIndicatorHeight(i);
    }

    public void setItemActiveIndicatorMarginHorizontal(@v1d int i) {
        this.b.setItemActiveIndicatorMarginHorizontal(i);
    }

    public void setItemActiveIndicatorShapeAppearance(@l1b mpe mpeVar) {
        this.b.setItemActiveIndicatorShapeAppearance(mpeVar);
    }

    public void setItemActiveIndicatorWidth(@v1d int i) {
        this.b.setItemActiveIndicatorWidth(i);
    }

    public void setItemBackground(@l1b Drawable drawable) {
        this.b.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(@ui4 int i) {
        this.b.setItemBackgroundRes(i);
    }

    public void setItemIconSize(@a64 int i) {
        this.b.setItemIconSize(i);
    }

    public void setItemIconSizeRes(@z54 int i) {
        setItemIconSize(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconTintList(@l1b ColorStateList colorStateList) {
        this.b.setIconTintList(colorStateList);
    }

    public void setItemOnTouchListener(int i, @l1b View.OnTouchListener onTouchListener) {
        this.b.setItemOnTouchListener(i, onTouchListener);
    }

    public void setItemPaddingBottom(@v1d int i) {
        this.b.setItemPaddingBottom(i);
    }

    public void setItemPaddingTop(@v1d int i) {
        this.b.setItemPaddingTop(i);
    }

    public void setItemRippleColor(@l1b ColorStateList colorStateList) {
        this.b.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(@qnf int i) {
        this.b.setItemTextAppearanceActive(i);
    }

    public void setItemTextAppearanceInactive(@qnf int i) {
        this.b.setItemTextAppearanceInactive(i);
    }

    public void setItemTextColor(@l1b ColorStateList colorStateList) {
        this.b.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i) {
        if (this.b.getLabelVisibilityMode() != i) {
            this.b.setLabelVisibilityMode(i);
            this.c.updateMenuView(false);
        }
    }

    public void setOnItemReselectedListener(@l1b c cVar) {
        this.f = cVar;
    }

    public void setOnItemSelectedListener(@l1b d dVar) {
        this.e = dVar;
    }

    public void setSelectedItemId(@me7 int i) {
        MenuItem menuItemFindItem = this.a.findItem(i);
        if (menuItemFindItem == null || this.a.performItemAction(menuItemFindItem, this.c, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }
}
