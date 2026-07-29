package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import defpackage.fdg;
import defpackage.fpd;
import defpackage.ik3;
import defpackage.lih;
import defpackage.oih;
import defpackage.r20;
import defpackage.v8;
import defpackage.vfh;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class d implements ik3 {
    public static final String s = "ToolbarWidgetWrapper";
    public static final int t = 3;
    public static final long u = 200;
    public Toolbar a;
    public int b;
    public View c;
    public Spinner d;
    public View e;
    public Drawable f;
    public Drawable g;
    public Drawable h;
    public boolean i;
    public CharSequence j;
    public CharSequence k;
    public CharSequence l;
    public Window.Callback m;
    public boolean n;
    public ActionMenuPresenter o;
    public int p;
    public int q;
    public Drawable r;

    public class a implements View.OnClickListener {
        public final v8 a;

        public a() {
            this.a = new v8(d.this.a.getContext(), 0, 16908332, 0, 0, d.this.j);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d dVar = d.this;
            Window.Callback callback = dVar.m;
            if (callback == null || !dVar.n) {
                return;
            }
            callback.onMenuItemSelected(0, this.a);
        }
    }

    public class b extends oih {
        public boolean a = false;
        public final /* synthetic */ int b;

        public b(int i) {
            this.b = i;
        }

        @Override // defpackage.oih, defpackage.nih
        public void onAnimationCancel(View view) {
            this.a = true;
        }

        @Override // defpackage.oih, defpackage.nih
        public void onAnimationEnd(View view) {
            if (this.a) {
                return;
            }
            d.this.a.setVisibility(this.b);
        }

        @Override // defpackage.oih, defpackage.nih
        public void onAnimationStart(View view) {
            d.this.a.setVisibility(0);
        }
    }

    public d(Toolbar toolbar, boolean z) {
        this(toolbar, z, R.string.abc_action_bar_up_description, R.drawable.abc_ic_ab_back_material);
    }

    private int detectDisplayOptions() {
        if (this.a.getNavigationIcon() == null) {
            return 11;
        }
        this.r = this.a.getNavigationIcon();
        return 15;
    }

    private void ensureSpinner() {
        if (this.d == null) {
            this.d = new AppCompatSpinner(getContext(), null, R.attr.actionDropDownStyle);
            this.d.setLayoutParams(new Toolbar.g(-2, -2, 8388627));
        }
    }

    private void setTitleInt(CharSequence charSequence) {
        this.j = charSequence;
        if ((this.b & 8) != 0) {
            this.a.setTitle(charSequence);
            if (this.i) {
                vfh.setAccessibilityPaneTitle(this.a.getRootView(), charSequence);
            }
        }
    }

    private void updateHomeAccessibility() {
        if ((this.b & 4) != 0) {
            if (TextUtils.isEmpty(this.l)) {
                this.a.setNavigationContentDescription(this.q);
            } else {
                this.a.setNavigationContentDescription(this.l);
            }
        }
    }

    private void updateNavigationIcon() {
        if ((this.b & 4) == 0) {
            this.a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.a;
        Drawable drawable = this.h;
        if (drawable == null) {
            drawable = this.r;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void updateToolbarLogo() {
        Drawable drawable;
        int i = this.b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.g) == null) {
            drawable = this.f;
        }
        this.a.setLogo(drawable);
    }

    @Override // defpackage.ik3
    public void animateToVisibility(int i) {
        lih lihVar = setupAnimatorToVisibility(i, 200L);
        if (lihVar != null) {
            lihVar.start();
        }
    }

    @Override // defpackage.ik3
    public boolean canShowOverflowMenu() {
        return this.a.canShowOverflowMenu();
    }

    @Override // defpackage.ik3
    public void collapseActionView() {
        this.a.collapseActionView();
    }

    @Override // defpackage.ik3
    public void dismissPopupMenus() {
        this.a.dismissPopupMenus();
    }

    @Override // defpackage.ik3
    public Context getContext() {
        return this.a.getContext();
    }

    @Override // defpackage.ik3
    public View getCustomView() {
        return this.e;
    }

    @Override // defpackage.ik3
    public int getDisplayOptions() {
        return this.b;
    }

    @Override // defpackage.ik3
    public int getDropdownItemCount() {
        Spinner spinner = this.d;
        if (spinner != null) {
            return spinner.getCount();
        }
        return 0;
    }

    @Override // defpackage.ik3
    public int getDropdownSelectedPosition() {
        Spinner spinner = this.d;
        if (spinner != null) {
            return spinner.getSelectedItemPosition();
        }
        return 0;
    }

    @Override // defpackage.ik3
    public int getHeight() {
        return this.a.getHeight();
    }

    @Override // defpackage.ik3
    public Menu getMenu() {
        return this.a.getMenu();
    }

    @Override // defpackage.ik3
    public int getNavigationMode() {
        return this.p;
    }

    @Override // defpackage.ik3
    public CharSequence getSubtitle() {
        return this.a.getSubtitle();
    }

    @Override // defpackage.ik3
    public CharSequence getTitle() {
        return this.a.getTitle();
    }

    @Override // defpackage.ik3
    public ViewGroup getViewGroup() {
        return this.a;
    }

    @Override // defpackage.ik3
    public int getVisibility() {
        return this.a.getVisibility();
    }

    @Override // defpackage.ik3
    public boolean hasEmbeddedTabs() {
        return this.c != null;
    }

    @Override // defpackage.ik3
    public boolean hasExpandedActionView() {
        return this.a.hasExpandedActionView();
    }

    @Override // defpackage.ik3
    public boolean hasIcon() {
        return this.f != null;
    }

    @Override // defpackage.ik3
    public boolean hasLogo() {
        return this.g != null;
    }

    @Override // defpackage.ik3
    public boolean hideOverflowMenu() {
        return this.a.hideOverflowMenu();
    }

    @Override // defpackage.ik3
    public void initIndeterminateProgress() {
        Log.i(s, "Progress display unsupported");
    }

    @Override // defpackage.ik3
    public void initProgress() {
        Log.i(s, "Progress display unsupported");
    }

    @Override // defpackage.ik3
    public boolean isOverflowMenuShowPending() {
        return this.a.isOverflowMenuShowPending();
    }

    @Override // defpackage.ik3
    public boolean isOverflowMenuShowing() {
        return this.a.isOverflowMenuShowing();
    }

    @Override // defpackage.ik3
    public boolean isTitleTruncated() {
        return this.a.isTitleTruncated();
    }

    @Override // defpackage.ik3
    public void restoreHierarchyState(SparseArray<Parcelable> sparseArray) {
        this.a.restoreHierarchyState(sparseArray);
    }

    @Override // defpackage.ik3
    public void saveHierarchyState(SparseArray<Parcelable> sparseArray) {
        this.a.saveHierarchyState(sparseArray);
    }

    @Override // defpackage.ik3
    public void setBackgroundDrawable(Drawable drawable) {
        vfh.setBackground(this.a, drawable);
    }

    @Override // defpackage.ik3
    public void setCollapsible(boolean z) {
        this.a.setCollapsible(z);
    }

    @Override // defpackage.ik3
    public void setCustomView(View view) {
        View view2 = this.e;
        if (view2 != null && (this.b & 16) != 0) {
            this.a.removeView(view2);
        }
        this.e = view;
        if (view == null || (this.b & 16) == 0) {
            return;
        }
        this.a.addView(view);
    }

    @Override // defpackage.ik3
    public void setDefaultNavigationContentDescription(int i) {
        if (i == this.q) {
            return;
        }
        this.q = i;
        if (TextUtils.isEmpty(this.a.getNavigationContentDescription())) {
            setNavigationContentDescription(this.q);
        }
    }

    @Override // defpackage.ik3
    public void setDefaultNavigationIcon(Drawable drawable) {
        if (this.r != drawable) {
            this.r = drawable;
            updateNavigationIcon();
        }
    }

    @Override // defpackage.ik3
    public void setDisplayOptions(int i) {
        View view;
        int i2 = this.b ^ i;
        this.b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    updateHomeAccessibility();
                }
                updateNavigationIcon();
            }
            if ((i2 & 3) != 0) {
                updateToolbarLogo();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.a.setTitle(this.j);
                    this.a.setSubtitle(this.k);
                } else {
                    this.a.setTitle((CharSequence) null);
                    this.a.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.e) == null) {
                return;
            }
            if ((i & 16) != 0) {
                this.a.addView(view);
            } else {
                this.a.removeView(view);
            }
        }
    }

    @Override // defpackage.ik3
    public void setDropdownParams(SpinnerAdapter spinnerAdapter, AdapterView.OnItemSelectedListener onItemSelectedListener) {
        ensureSpinner();
        this.d.setAdapter(spinnerAdapter);
        this.d.setOnItemSelectedListener(onItemSelectedListener);
    }

    @Override // defpackage.ik3
    public void setDropdownSelectedPosition(int i) {
        Spinner spinner = this.d;
        if (spinner == null) {
            throw new IllegalStateException("Can't set dropdown selected position without an adapter");
        }
        spinner.setSelection(i);
    }

    @Override // defpackage.ik3
    public void setEmbeddedTabView(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.a;
            if (parent == toolbar) {
                toolbar.removeView(this.c);
            }
        }
        this.c = scrollingTabContainerView;
        if (scrollingTabContainerView == null || this.p != 2) {
            return;
        }
        this.a.addView(scrollingTabContainerView, 0);
        Toolbar.g gVar = (Toolbar.g) this.c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) gVar).width = -2;
        ((ViewGroup.MarginLayoutParams) gVar).height = -2;
        gVar.a = 8388691;
        scrollingTabContainerView.setAllowCollapse(true);
    }

    @Override // defpackage.ik3
    public void setHomeButtonEnabled(boolean z) {
    }

    @Override // defpackage.ik3
    public void setIcon(int i) {
        setIcon(i != 0 ? r20.getDrawable(getContext(), i) : null);
    }

    @Override // defpackage.ik3
    public void setLogo(int i) {
        setLogo(i != 0 ? r20.getDrawable(getContext(), i) : null);
    }

    @Override // defpackage.ik3
    public void setMenu(Menu menu, j.a aVar) {
        if (this.o == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.a.getContext());
            this.o = actionMenuPresenter;
            actionMenuPresenter.setId(R.id.action_menu_presenter);
        }
        this.o.setCallback(aVar);
        this.a.setMenu((e) menu, this.o);
    }

    @Override // defpackage.ik3
    public void setMenuCallbacks(j.a aVar, e.a aVar2) {
        this.a.setMenuCallbacks(aVar, aVar2);
    }

    @Override // defpackage.ik3
    public void setMenuPrepared() {
        this.n = true;
    }

    @Override // defpackage.ik3
    public void setNavigationContentDescription(CharSequence charSequence) {
        this.l = charSequence;
        updateHomeAccessibility();
    }

    @Override // defpackage.ik3
    public void setNavigationIcon(Drawable drawable) {
        this.h = drawable;
        updateNavigationIcon();
    }

    @Override // defpackage.ik3
    public void setNavigationMode(int i) {
        View view;
        int i2 = this.p;
        if (i != i2) {
            if (i2 == 1) {
                Spinner spinner = this.d;
                if (spinner != null) {
                    ViewParent parent = spinner.getParent();
                    Toolbar toolbar = this.a;
                    if (parent == toolbar) {
                        toolbar.removeView(this.d);
                    }
                }
            } else if (i2 == 2 && (view = this.c) != null) {
                ViewParent parent2 = view.getParent();
                Toolbar toolbar2 = this.a;
                if (parent2 == toolbar2) {
                    toolbar2.removeView(this.c);
                }
            }
            this.p = i;
            if (i != 0) {
                if (i == 1) {
                    ensureSpinner();
                    this.a.addView(this.d, 0);
                    return;
                }
                if (i != 2) {
                    throw new IllegalArgumentException("Invalid navigation mode " + i);
                }
                View view2 = this.c;
                if (view2 != null) {
                    this.a.addView(view2, 0);
                    Toolbar.g gVar = (Toolbar.g) this.c.getLayoutParams();
                    ((ViewGroup.MarginLayoutParams) gVar).width = -2;
                    ((ViewGroup.MarginLayoutParams) gVar).height = -2;
                    gVar.a = 8388691;
                }
            }
        }
    }

    @Override // defpackage.ik3
    public void setSubtitle(CharSequence charSequence) {
        this.k = charSequence;
        if ((this.b & 8) != 0) {
            this.a.setSubtitle(charSequence);
        }
    }

    @Override // defpackage.ik3
    public void setTitle(CharSequence charSequence) {
        this.i = true;
        setTitleInt(charSequence);
    }

    @Override // defpackage.ik3
    public void setVisibility(int i) {
        this.a.setVisibility(i);
    }

    @Override // defpackage.ik3
    public void setWindowCallback(Window.Callback callback) {
        this.m = callback;
    }

    @Override // defpackage.ik3
    public void setWindowTitle(CharSequence charSequence) {
        if (this.i) {
            return;
        }
        setTitleInt(charSequence);
    }

    @Override // defpackage.ik3
    public lih setupAnimatorToVisibility(int i, long j) {
        return vfh.animate(this.a).alpha(i == 0 ? 1.0f : 0.0f).setDuration(j).setListener(new b(i));
    }

    @Override // defpackage.ik3
    public boolean showOverflowMenu() {
        return this.a.showOverflowMenu();
    }

    public d(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.p = 0;
        this.q = 0;
        this.a = toolbar;
        this.j = toolbar.getTitle();
        this.k = toolbar.getSubtitle();
        this.i = this.j != null;
        this.h = toolbar.getNavigationIcon();
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(toolbar.getContext(), null, R.styleable.ActionBar, R.attr.actionBarStyle, 0);
        this.r = fdgVarObtainStyledAttributes.getDrawable(R.styleable.ActionBar_homeAsUpIndicator);
        if (z) {
            CharSequence text = fdgVarObtainStyledAttributes.getText(R.styleable.ActionBar_title);
            if (!TextUtils.isEmpty(text)) {
                setTitle(text);
            }
            CharSequence text2 = fdgVarObtainStyledAttributes.getText(R.styleable.ActionBar_subtitle);
            if (!TextUtils.isEmpty(text2)) {
                setSubtitle(text2);
            }
            Drawable drawable2 = fdgVarObtainStyledAttributes.getDrawable(R.styleable.ActionBar_logo);
            if (drawable2 != null) {
                setLogo(drawable2);
            }
            Drawable drawable3 = fdgVarObtainStyledAttributes.getDrawable(R.styleable.ActionBar_icon);
            if (drawable3 != null) {
                setIcon(drawable3);
            }
            if (this.h == null && (drawable = this.r) != null) {
                setNavigationIcon(drawable);
            }
            setDisplayOptions(fdgVarObtainStyledAttributes.getInt(R.styleable.ActionBar_displayOptions, 0));
            int resourceId = fdgVarObtainStyledAttributes.getResourceId(R.styleable.ActionBar_customNavigationLayout, 0);
            if (resourceId != 0) {
                setCustomView(LayoutInflater.from(this.a.getContext()).inflate(resourceId, (ViewGroup) this.a, false));
                setDisplayOptions(this.b | 16);
            }
            int layoutDimension = fdgVarObtainStyledAttributes.getLayoutDimension(R.styleable.ActionBar_height, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                layoutParams.height = layoutDimension;
                this.a.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = fdgVarObtainStyledAttributes.getDimensionPixelOffset(R.styleable.ActionBar_contentInsetStart, -1);
            int dimensionPixelOffset2 = fdgVarObtainStyledAttributes.getDimensionPixelOffset(R.styleable.ActionBar_contentInsetEnd, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                this.a.setContentInsetsRelative(Math.max(dimensionPixelOffset, 0), Math.max(dimensionPixelOffset2, 0));
            }
            int resourceId2 = fdgVarObtainStyledAttributes.getResourceId(R.styleable.ActionBar_titleTextStyle, 0);
            if (resourceId2 != 0) {
                Toolbar toolbar2 = this.a;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), resourceId2);
            }
            int resourceId3 = fdgVarObtainStyledAttributes.getResourceId(R.styleable.ActionBar_subtitleTextStyle, 0);
            if (resourceId3 != 0) {
                Toolbar toolbar3 = this.a;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), resourceId3);
            }
            int resourceId4 = fdgVarObtainStyledAttributes.getResourceId(R.styleable.ActionBar_popupTheme, 0);
            if (resourceId4 != 0) {
                this.a.setPopupTheme(resourceId4);
            }
        } else {
            this.b = detectDisplayOptions();
        }
        fdgVarObtainStyledAttributes.recycle();
        setDefaultNavigationContentDescription(i);
        this.l = this.a.getNavigationContentDescription();
        this.a.setNavigationOnClickListener(new a());
    }

    @Override // defpackage.ik3
    public void setIcon(Drawable drawable) {
        this.f = drawable;
        updateToolbarLogo();
    }

    @Override // defpackage.ik3
    public void setLogo(Drawable drawable) {
        this.g = drawable;
        updateToolbarLogo();
    }

    @Override // defpackage.ik3
    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i == 0 ? null : getContext().getString(i));
    }

    @Override // defpackage.ik3
    public void setNavigationIcon(int i) {
        setNavigationIcon(i != 0 ? r20.getDrawable(getContext(), i) : null);
    }
}
