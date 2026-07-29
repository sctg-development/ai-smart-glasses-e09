package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.LinearLayoutCompat;
import defpackage.a64;
import defpackage.fpd;
import defpackage.g6;
import defpackage.i7;
import defpackage.j7g;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mi4;
import defpackage.veg;
import defpackage.vfh;
import defpackage.vod;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class NavigationMenuItemView extends ForegroundLinearLayout implements k.a {
    public static final int[] J1 = {16842912};
    public boolean A1;
    public boolean B1;
    public final CheckedTextView C1;
    public FrameLayout D1;
    public h E1;
    public ColorStateList F1;
    public boolean G1;
    public Drawable H1;
    public final g6 I1;
    public int z1;

    public class a extends g6 {
        public a() {
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, @kya i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            i7Var.setCheckable(NavigationMenuItemView.this.B1);
        }
    }

    public NavigationMenuItemView(@kya Context context) {
        this(context, null);
    }

    private void adjustAppearance() {
        if (shouldExpandActionArea()) {
            this.C1.setVisibility(8);
            FrameLayout frameLayout = this.D1;
            if (frameLayout != null) {
                LinearLayoutCompat.b bVar = (LinearLayoutCompat.b) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) bVar).width = -1;
                this.D1.setLayoutParams(bVar);
                return;
            }
            return;
        }
        this.C1.setVisibility(0);
        FrameLayout frameLayout2 = this.D1;
        if (frameLayout2 != null) {
            LinearLayoutCompat.b bVar2 = (LinearLayoutCompat.b) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) bVar2).width = -2;
            this.D1.setLayoutParams(bVar2);
        }
    }

    @l1b
    private StateListDrawable createDefaultBackground() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.colorControlHighlight, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(J1, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    private void setActionView(@l1b View view) {
        if (view != null) {
            if (this.D1 == null) {
                this.D1 = (FrameLayout) ((ViewStub) findViewById(com.google.android.material.R.id.design_menu_item_action_area_stub)).inflate();
            }
            this.D1.removeAllViews();
            this.D1.addView(view);
        }
    }

    private boolean shouldExpandActionArea() {
        return this.E1.getTitle() == null && this.E1.getIcon() == null && this.E1.getActionView() != null;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public h getItemData() {
        return this.E1;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void initialize(@kya h hVar, int i) {
        this.E1 = hVar;
        if (hVar.getItemId() > 0) {
            setId(hVar.getItemId());
        }
        setVisibility(hVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            vfh.setBackground(this, createDefaultBackground());
        }
        setCheckable(hVar.isCheckable());
        setChecked(hVar.isChecked());
        setEnabled(hVar.isEnabled());
        setTitle(hVar.getTitle());
        setIcon(hVar.getIcon());
        setActionView(hVar.getActionView());
        setContentDescription(hVar.getContentDescription());
        veg.setTooltipText(this, hVar.getTooltipText());
        adjustAppearance();
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        h hVar = this.E1;
        if (hVar != null && hVar.isCheckable() && this.E1.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, J1);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean prefersCondensedTitle() {
        return false;
    }

    public void recycle() {
        FrameLayout frameLayout = this.D1;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.C1.setCompoundDrawables(null, null, null, null);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.B1 != z) {
            this.B1 = z;
            this.I1.sendAccessibilityEvent(this.C1, 2048);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void setChecked(boolean z) {
        refreshDrawableState();
        this.C1.setChecked(z);
        CheckedTextView checkedTextView = this.C1;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), z ? 1 : 0);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, getPaddingTop(), i, getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void setIcon(@l1b Drawable drawable) {
        if (drawable != null) {
            if (this.G1) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = mi4.wrap(drawable).mutate();
                mi4.setTintList(drawable, this.F1);
            }
            int i = this.z1;
            drawable.setBounds(0, 0, i, i);
        } else if (this.A1) {
            if (this.H1 == null) {
                Drawable drawable2 = vod.getDrawable(getResources(), com.google.android.material.R.drawable.navigation_empty_icon, getContext().getTheme());
                this.H1 = drawable2;
                if (drawable2 != null) {
                    int i2 = this.z1;
                    drawable2.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.H1;
        }
        j7g.setCompoundDrawablesRelative(this.C1, drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.C1.setCompoundDrawablePadding(i);
    }

    public void setIconSize(@a64 int i) {
        this.z1 = i;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.F1 = colorStateList;
        this.G1 = colorStateList != null;
        h hVar = this.E1;
        if (hVar != null) {
            setIcon(hVar.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.C1.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.A1 = z;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void setShortcut(boolean z, char c) {
    }

    public void setTextAppearance(int i) {
        j7g.setTextAppearance(this.C1, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.C1.setTextColor(colorStateList);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void setTitle(CharSequence charSequence) {
        this.C1.setText(charSequence);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean showsIcon() {
        return true;
    }

    public NavigationMenuItemView(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a aVar = new a();
        this.I1 = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.google.android.material.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.google.android.material.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.google.android.material.R.id.design_menu_item_text);
        this.C1 = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        vfh.setAccessibilityDelegate(checkedTextView, aVar);
    }
}
