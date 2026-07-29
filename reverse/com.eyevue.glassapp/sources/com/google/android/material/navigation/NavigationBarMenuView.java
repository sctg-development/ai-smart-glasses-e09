package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.k;
import androidx.transition.u;
import androidx.transition.v;
import defpackage.a64;
import defpackage.fpd;
import defpackage.i7;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l6g;
import defpackage.mpe;
import defpackage.nrf;
import defpackage.qh0;
import defpackage.qnf;
import defpackage.qy;
import defpackage.r20;
import defpackage.rp9;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.wja;
import defpackage.wmc;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public abstract class NavigationBarMenuView extends ViewGroup implements k {
    public static final int v1 = 5;
    public static final int w1 = -1;
    public static final int[] x1 = {16842912};
    public static final int[] y1 = {-16842910};
    public int C;

    @l1b
    public ColorStateList F;

    @a64
    public int H;
    public ColorStateList L;

    @l1b
    public final ColorStateList M;

    @qnf
    public int N;

    @qnf
    public int Q;

    @l1b
    public final v a;

    @kya
    public final View.OnClickListener b;
    public final wmc.a<NavigationBarItemView> c;

    @kya
    public final SparseArray<View.OnTouchListener> d;
    public int e;

    @l1b
    public NavigationBarItemView[] f;
    public Drawable g1;

    @l1b
    public ColorStateList h1;
    public int i1;

    @kya
    public final SparseArray<com.google.android.material.badge.a> j1;
    public int k1;
    public int l1;
    public int m;
    public boolean m1;
    public int n1;
    public int o1;
    public int p1;
    public mpe q1;
    public boolean r1;
    public ColorStateList s1;
    public NavigationBarPresenter t1;
    public e u1;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h itemData = ((NavigationBarItemView) view).getItemData();
            if (NavigationBarMenuView.this.u1.performItemAction(itemData, NavigationBarMenuView.this.t1, 0)) {
                return;
            }
            itemData.setChecked(true);
        }
    }

    public NavigationBarMenuView(@kya Context context) {
        super(context);
        this.c = new wmc.c(5);
        this.d = new SparseArray<>(5);
        this.m = 0;
        this.C = 0;
        this.j1 = new SparseArray<>(5);
        this.k1 = -1;
        this.l1 = -1;
        this.r1 = false;
        this.M = createDefaultColorStateList(R.attr.textColorSecondary);
        if (isInEditMode()) {
            this.a = null;
        } else {
            qh0 qh0Var = new qh0();
            this.a = qh0Var;
            qh0Var.setOrdering(0);
            qh0Var.setDuration(wja.resolveThemeDuration(getContext(), com.google.android.material.R.attr.motionDurationMedium4, getResources().getInteger(com.google.android.material.R.integer.material_motion_duration_long_1)));
            qh0Var.setInterpolator(wja.resolveThemeInterpolator(getContext(), com.google.android.material.R.attr.motionEasingStandard, qy.b));
            qh0Var.addTransition(new l6g());
        }
        this.b = new a();
        vfh.setImportantForAccessibility(this, 1);
    }

    @l1b
    private Drawable createItemActiveIndicatorDrawable() {
        if (this.q1 == null || this.s1 == null) {
            return null;
        }
        rp9 rp9Var = new rp9(this.q1);
        rp9Var.setFillColor(this.s1);
        return rp9Var;
    }

    private NavigationBarItemView getNewItem() {
        NavigationBarItemView navigationBarItemViewAcquire = this.c.acquire();
        return navigationBarItemViewAcquire == null ? c(getContext()) : navigationBarItemViewAcquire;
    }

    private boolean isValidId(int i) {
        return i != -1;
    }

    private void removeUnusedBadges() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.u1.size(); i++) {
            hashSet.add(Integer.valueOf(this.u1.getItem(i).getItemId()));
        }
        for (int i2 = 0; i2 < this.j1.size(); i2++) {
            int iKeyAt = this.j1.keyAt(i2);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                this.j1.delete(iKeyAt);
            }
        }
    }

    private void setBadgeIfNeeded(@kya NavigationBarItemView navigationBarItemView) {
        com.google.android.material.badge.a aVar;
        int id = navigationBarItemView.getId();
        if (isValidId(id) && (aVar = this.j1.get(id)) != null) {
            navigationBarItemView.setBadge(aVar);
        }
    }

    private void validateMenuItemId(int i) {
        if (isValidId(i)) {
            return;
        }
        throw new IllegalArgumentException(i + " is not a valid view id");
    }

    @nrf({"ClickableViewAccessibility"})
    public void buildMenuView() {
        removeAllViews();
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                if (navigationBarItemView != null) {
                    this.c.release(navigationBarItemView);
                    navigationBarItemView.e();
                }
            }
        }
        if (this.u1.size() == 0) {
            this.m = 0;
            this.C = 0;
            this.f = null;
            return;
        }
        removeUnusedBadges();
        this.f = new NavigationBarItemView[this.u1.size()];
        boolean zF = f(this.e, this.u1.getVisibleItems().size());
        for (int i = 0; i < this.u1.size(); i++) {
            this.t1.setUpdateSuspended(true);
            this.u1.getItem(i).setCheckable(true);
            this.t1.setUpdateSuspended(false);
            NavigationBarItemView newItem = getNewItem();
            this.f[i] = newItem;
            newItem.setIconTintList(this.F);
            newItem.setIconSize(this.H);
            newItem.setTextColor(this.M);
            newItem.setTextAppearanceInactive(this.N);
            newItem.setTextAppearanceActive(this.Q);
            newItem.setTextColor(this.L);
            int i2 = this.k1;
            if (i2 != -1) {
                newItem.setItemPaddingTop(i2);
            }
            int i3 = this.l1;
            if (i3 != -1) {
                newItem.setItemPaddingBottom(i3);
            }
            newItem.setActiveIndicatorWidth(this.n1);
            newItem.setActiveIndicatorHeight(this.o1);
            newItem.setActiveIndicatorMarginHorizontal(this.p1);
            newItem.setActiveIndicatorDrawable(createItemActiveIndicatorDrawable());
            newItem.setActiveIndicatorResizeable(this.r1);
            newItem.setActiveIndicatorEnabled(this.m1);
            Drawable drawable = this.g1;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.i1);
            }
            newItem.setItemRippleColor(this.h1);
            newItem.setShifting(zF);
            newItem.setLabelVisibilityMode(this.e);
            h hVar = (h) this.u1.getItem(i);
            newItem.initialize(hVar, 0);
            newItem.setItemPosition(i);
            int itemId = hVar.getItemId();
            newItem.setOnTouchListener(this.d.get(itemId));
            newItem.setOnClickListener(this.b);
            int i4 = this.m;
            if (i4 != 0 && itemId == i4) {
                this.C = i;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.u1.size() - 1, this.C);
        this.C = iMin;
        this.u1.getItem(iMin).setChecked(true);
    }

    @kya
    public abstract NavigationBarItemView c(@kya Context context);

    @l1b
    public ColorStateList createDefaultColorStateList(int i) {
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
        int[] iArr = y1;
        return new ColorStateList(new int[][]{iArr, x1, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    public com.google.android.material.badge.a d(int i) {
        validateMenuItemId(i);
        com.google.android.material.badge.a aVarCreate = this.j1.get(i);
        if (aVarCreate == null) {
            aVarCreate = com.google.android.material.badge.a.create(getContext());
            this.j1.put(i, aVarCreate);
        }
        NavigationBarItemView navigationBarItemViewFindItemView = findItemView(i);
        if (navigationBarItemViewFindItemView != null) {
            navigationBarItemViewFindItemView.setBadge(aVarCreate);
        }
        return aVarCreate;
    }

    public boolean e() {
        return this.r1;
    }

    public boolean f(int i, int i2) {
        if (i == -1) {
            if (i2 <= 3) {
                return false;
            }
        } else if (i != 0) {
            return false;
        }
        return true;
    }

    @l1b
    public NavigationBarItemView findItemView(int i) {
        validateMenuItemId(i);
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr == null) {
            return null;
        }
        for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
            if (navigationBarItemView.getId() == i) {
                return navigationBarItemView;
            }
        }
        return null;
    }

    public void g(int i) {
        validateMenuItemId(i);
        com.google.android.material.badge.a aVar = this.j1.get(i);
        NavigationBarItemView navigationBarItemViewFindItemView = findItemView(i);
        if (navigationBarItemViewFindItemView != null) {
            navigationBarItemViewFindItemView.f();
        }
        if (aVar != null) {
            this.j1.remove(i);
        }
    }

    @l1b
    public com.google.android.material.badge.a getBadge(int i) {
        return this.j1.get(i);
    }

    public SparseArray<com.google.android.material.badge.a> getBadgeDrawables() {
        return this.j1;
    }

    @l1b
    public ColorStateList getIconTintList() {
        return this.F;
    }

    @l1b
    public ColorStateList getItemActiveIndicatorColor() {
        return this.s1;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.m1;
    }

    @v1d
    public int getItemActiveIndicatorHeight() {
        return this.o1;
    }

    @v1d
    public int getItemActiveIndicatorMarginHorizontal() {
        return this.p1;
    }

    @l1b
    public mpe getItemActiveIndicatorShapeAppearance() {
        return this.q1;
    }

    @v1d
    public int getItemActiveIndicatorWidth() {
        return this.n1;
    }

    @l1b
    public Drawable getItemBackground() {
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        return (navigationBarItemViewArr == null || navigationBarItemViewArr.length <= 0) ? this.g1 : navigationBarItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.i1;
    }

    @a64
    public int getItemIconSize() {
        return this.H;
    }

    @v1d
    public int getItemPaddingBottom() {
        return this.l1;
    }

    @v1d
    public int getItemPaddingTop() {
        return this.k1;
    }

    @l1b
    public ColorStateList getItemRippleColor() {
        return this.h1;
    }

    @qnf
    public int getItemTextAppearanceActive() {
        return this.Q;
    }

    @qnf
    public int getItemTextAppearanceInactive() {
        return this.N;
    }

    @l1b
    public ColorStateList getItemTextColor() {
        return this.L;
    }

    public int getLabelVisibilityMode() {
        return this.e;
    }

    @l1b
    public e getMenu() {
        return this.u1;
    }

    public int getSelectedItemId() {
        return this.m;
    }

    public int getSelectedItemPosition() {
        return this.C;
    }

    @Override // androidx.appcompat.view.menu.k
    public int getWindowAnimations() {
        return 0;
    }

    public void h(SparseArray<com.google.android.material.badge.a> sparseArray) {
        for (int i = 0; i < sparseArray.size(); i++) {
            int iKeyAt = sparseArray.keyAt(i);
            if (this.j1.indexOfKey(iKeyAt) < 0) {
                this.j1.append(iKeyAt, sparseArray.get(iKeyAt));
            }
        }
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setBadge(this.j1.get(navigationBarItemView.getId()));
            }
        }
    }

    public void i(int i) {
        int size = this.u1.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.u1.getItem(i2);
            if (i == item.getItemId()) {
                this.m = i;
                this.C = i2;
                item.setChecked(true);
                return;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void initialize(@kya e eVar) {
        this.u1 = eVar;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@kya AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        i7.wrap(accessibilityNodeInfo).setCollectionInfo(i7.f.obtain(1, this.u1.getVisibleItems().size(), false, 1));
    }

    public void setIconTintList(@l1b ColorStateList colorStateList) {
        this.F = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(@l1b ColorStateList colorStateList) {
        this.s1 = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorDrawable(createItemActiveIndicatorDrawable());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.m1 = z;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorEnabled(z);
            }
        }
    }

    public void setItemActiveIndicatorHeight(@v1d int i) {
        this.o1 = i;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorHeight(i);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(@v1d int i) {
        this.p1 = i;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorMarginHorizontal(i);
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z) {
        this.r1 = z;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorResizeable(z);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(@l1b mpe mpeVar) {
        this.q1 = mpeVar;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorDrawable(createItemActiveIndicatorDrawable());
            }
        }
    }

    public void setItemActiveIndicatorWidth(@v1d int i) {
        this.n1 = i;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorWidth(i);
            }
        }
    }

    public void setItemBackground(@l1b Drawable drawable) {
        this.g1 = drawable;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.i1 = i;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(i);
            }
        }
    }

    public void setItemIconSize(@a64 int i) {
        this.H = i;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconSize(i);
            }
        }
    }

    @nrf({"ClickableViewAccessibility"})
    public void setItemOnTouchListener(int i, @l1b View.OnTouchListener onTouchListener) {
        if (onTouchListener == null) {
            this.d.remove(i);
        } else {
            this.d.put(i, onTouchListener);
        }
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                if (navigationBarItemView.getItemData().getItemId() == i) {
                    navigationBarItemView.setOnTouchListener(onTouchListener);
                }
            }
        }
    }

    public void setItemPaddingBottom(@v1d int i) {
        this.l1 = i;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemPaddingBottom(i);
            }
        }
    }

    public void setItemPaddingTop(@v1d int i) {
        this.k1 = i;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemPaddingTop(i);
            }
        }
    }

    public void setItemRippleColor(@l1b ColorStateList colorStateList) {
        this.h1 = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(@qnf int i) {
        this.Q = i;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceActive(i);
                ColorStateList colorStateList = this.L;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(@qnf int i) {
        this.N = i;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceInactive(i);
                ColorStateList colorStateList = this.L;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(@l1b ColorStateList colorStateList) {
        this.L = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.e = i;
    }

    public void setPresenter(@kya NavigationBarPresenter navigationBarPresenter) {
        this.t1 = navigationBarPresenter;
    }

    public void updateMenuView() {
        v vVar;
        e eVar = this.u1;
        if (eVar == null || this.f == null) {
            return;
        }
        int size = eVar.size();
        if (size != this.f.length) {
            buildMenuView();
            return;
        }
        int i = this.m;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.u1.getItem(i2);
            if (item.isChecked()) {
                this.m = item.getItemId();
                this.C = i2;
            }
        }
        if (i != this.m && (vVar = this.a) != null) {
            u.beginDelayedTransition(this, vVar);
        }
        boolean zF = f(this.e, this.u1.getVisibleItems().size());
        for (int i3 = 0; i3 < size; i3++) {
            this.t1.setUpdateSuspended(true);
            this.f[i3].setLabelVisibilityMode(this.e);
            this.f[i3].setShifting(zF);
            this.f[i3].initialize((h) this.u1.getItem(i3), 0);
            this.t1.setUpdateSuspended(false);
        }
    }
}
