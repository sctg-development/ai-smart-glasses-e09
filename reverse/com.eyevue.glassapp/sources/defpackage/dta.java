package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.m;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;
import com.google.android.material.R;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.internal.ParcelableSparseArray;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class dta implements androidx.appcompat.view.menu.j {
    public static final int s1 = 0;
    public static final String t1 = "android:menu:list";
    public static final String u1 = "android:menu:adapter";
    public static final String v1 = "android:menu:header";

    @l1b
    public ColorStateList F;
    public ColorStateList L;
    public ColorStateList M;
    public Drawable N;
    public RippleDrawable Q;
    public int X;

    @v1d
    public int Y;
    public int Z;
    public NavigationMenuView a;
    public LinearLayout b;
    public androidx.appcompat.view.menu.j.a c;
    public androidx.appcompat.view.menu.e d;
    public int e;
    public c f;
    public int g1;

    @v1d
    public int h1;

    @v1d
    public int i1;

    @v1d
    public int j1;

    @v1d
    public int k1;
    public boolean l1;
    public LayoutInflater m;
    public int n1;
    public int o1;
    public int p1;
    public int C = 0;
    public int H = 0;
    public boolean m1 = true;
    public int q1 = -1;
    public final View.OnClickListener r1 = new a();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = true;
            dta.this.setUpdateSuspended(true);
            androidx.appcompat.view.menu.h itemData = ((NavigationMenuItemView) view).getItemData();
            dta dtaVar = dta.this;
            boolean zPerformItemAction = dtaVar.d.performItemAction(itemData, dtaVar, 0);
            if (itemData != null && itemData.isCheckable() && zPerformItemAction) {
                dta.this.f.setCheckedItem(itemData);
            } else {
                z = false;
            }
            dta.this.setUpdateSuspended(false);
            if (z) {
                dta.this.updateMenuView(false);
            }
        }
    }

    public static class b extends l {
        public b(View view) {
            super(view);
        }
    }

    public class c extends RecyclerView.Adapter<l> {
        public static final String e = "android:menu:checked";
        public static final String f = "android:menu:action_views";
        public static final int g = 0;
        public static final int h = 1;
        public static final int i = 2;
        public static final int j = 3;
        public final ArrayList<e> a = new ArrayList<>();
        public androidx.appcompat.view.menu.h b;
        public boolean c;

        public class a extends g6 {
            public final /* synthetic */ int a;
            public final /* synthetic */ boolean b;

            public a(int i, boolean z) {
                this.a = i;
                this.b = z;
            }

            @Override // defpackage.g6
            public void onInitializeAccessibilityNodeInfo(@kya View view, @kya i7 i7Var) {
                super.onInitializeAccessibilityNodeInfo(view, i7Var);
                i7Var.setCollectionItemInfo(i7.g.obtain(c.this.adjustItemPositionForA11yDelegate(this.a), 1, 1, 1, this.b, view.isSelected()));
            }
        }

        public c() {
            prepareMenuItems();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int adjustItemPositionForA11yDelegate(int i2) {
            int i3 = i2;
            for (int i4 = 0; i4 < i2; i4++) {
                if (dta.this.f.getItemViewType(i4) == 2) {
                    i3--;
                }
            }
            return dta.this.b.getChildCount() == 0 ? i3 - 1 : i3;
        }

        private void appendTransparentIconIfMissing(int i2, int i3) {
            while (i2 < i3) {
                ((g) this.a.get(i2)).b = true;
                i2++;
            }
        }

        private void prepareMenuItems() {
            if (this.c) {
                return;
            }
            boolean z = true;
            this.c = true;
            this.a.clear();
            this.a.add(new d());
            int size = dta.this.d.getVisibleItems().size();
            int i2 = -1;
            int i3 = 0;
            boolean z2 = false;
            int size2 = 0;
            while (i3 < size) {
                androidx.appcompat.view.menu.h hVar = dta.this.d.getVisibleItems().get(i3);
                if (hVar.isChecked()) {
                    setCheckedItem(hVar);
                }
                if (hVar.isCheckable()) {
                    hVar.setExclusiveCheckable(false);
                }
                if (hVar.hasSubMenu()) {
                    SubMenu subMenu = hVar.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i3 != 0) {
                            this.a.add(new f(dta.this.p1, 0));
                        }
                        this.a.add(new g(hVar));
                        int size3 = this.a.size();
                        int size4 = subMenu.size();
                        int i4 = 0;
                        boolean z3 = false;
                        while (i4 < size4) {
                            androidx.appcompat.view.menu.h hVar2 = (androidx.appcompat.view.menu.h) subMenu.getItem(i4);
                            if (hVar2.isVisible()) {
                                if (!z3 && hVar2.getIcon() != null) {
                                    z3 = z;
                                }
                                if (hVar2.isCheckable()) {
                                    hVar2.setExclusiveCheckable(false);
                                }
                                if (hVar.isChecked()) {
                                    setCheckedItem(hVar);
                                }
                                this.a.add(new g(hVar2));
                            }
                            i4++;
                            z = true;
                        }
                        if (z3) {
                            appendTransparentIconIfMissing(size3, this.a.size());
                        }
                    }
                } else {
                    int groupId = hVar.getGroupId();
                    if (groupId != i2) {
                        size2 = this.a.size();
                        z2 = hVar.getIcon() != null;
                        if (i3 != 0) {
                            size2++;
                            ArrayList<e> arrayList = this.a;
                            int i5 = dta.this.p1;
                            arrayList.add(new f(i5, i5));
                        }
                    } else if (!z2 && hVar.getIcon() != null) {
                        appendTransparentIconIfMissing(size2, this.a.size());
                        z2 = true;
                    }
                    g gVar = new g(hVar);
                    gVar.b = z2;
                    this.a.add(gVar);
                    i2 = groupId;
                }
                i3++;
                z = true;
            }
            this.c = false;
        }

        private void setAccessibilityDelegate(View view, int i2, boolean z) {
            vfh.setAccessibilityDelegate(view, new a(i2, z));
        }

        public int b() {
            int i2 = dta.this.b.getChildCount() == 0 ? 0 : 1;
            for (int i3 = 0; i3 < dta.this.f.getItemCount(); i3++) {
                int itemViewType = dta.this.f.getItemViewType(i3);
                if (itemViewType == 0 || itemViewType == 1) {
                    i2++;
                }
            }
            return i2;
        }

        @kya
        public Bundle createInstanceState() {
            Bundle bundle = new Bundle();
            androidx.appcompat.view.menu.h hVar = this.b;
            if (hVar != null) {
                bundle.putInt(e, hVar.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = this.a.get(i2);
                if (eVar instanceof g) {
                    androidx.appcompat.view.menu.h menuItem = ((g) eVar).getMenuItem();
                    View actionView = menuItem != null ? menuItem.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(menuItem.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray(f, sparseArray);
            return bundle;
        }

        public androidx.appcompat.view.menu.h getCheckedItem() {
            return this.b;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int i2) {
            return i2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i2) {
            e eVar = this.a.get(i2);
            if (eVar instanceof f) {
                return 2;
            }
            if (eVar instanceof d) {
                return 3;
            }
            if (eVar instanceof g) {
                return ((g) eVar).getMenuItem().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        public void restoreInstanceState(@kya Bundle bundle) {
            androidx.appcompat.view.menu.h menuItem;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            androidx.appcompat.view.menu.h menuItem2;
            int i2 = bundle.getInt(e, 0);
            if (i2 != 0) {
                this.c = true;
                int size = this.a.size();
                for (int i3 = 0; i3 < size; i3++) {
                    e eVar = this.a.get(i3);
                    if ((eVar instanceof g) && (menuItem2 = ((g) eVar).getMenuItem()) != null && menuItem2.getItemId() == i2) {
                        setCheckedItem(menuItem2);
                        break;
                    }
                }
                this.c = false;
                prepareMenuItems();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(f);
            if (sparseParcelableArray != null) {
                int size2 = this.a.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    e eVar2 = this.a.get(i4);
                    if ((eVar2 instanceof g) && (menuItem = ((g) eVar2).getMenuItem()) != null && (actionView = menuItem.getActionView()) != null && (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(menuItem.getItemId())) != null) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }

        public void setCheckedItem(@kya androidx.appcompat.view.menu.h hVar) {
            if (this.b == hVar || !hVar.isCheckable()) {
                return;
            }
            androidx.appcompat.view.menu.h hVar2 = this.b;
            if (hVar2 != null) {
                hVar2.setChecked(false);
            }
            this.b = hVar;
            hVar.setChecked(true);
        }

        public void setUpdateSuspended(boolean z) {
            this.c = z;
        }

        public void update() {
            prepareMenuItems();
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@kya l lVar, int i2) {
            int itemViewType = getItemViewType(i2);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    if (itemViewType == 2) {
                        f fVar = (f) this.a.get(i2);
                        lVar.itemView.setPadding(dta.this.h1, fVar.getPaddingTop(), dta.this.i1, fVar.getPaddingBottom());
                        return;
                    } else {
                        if (itemViewType != 3) {
                            return;
                        }
                        setAccessibilityDelegate(lVar.itemView, i2, true);
                        return;
                    }
                }
                TextView textView = (TextView) lVar.itemView;
                textView.setText(((g) this.a.get(i2)).getMenuItem().getTitle());
                int i3 = dta.this.C;
                if (i3 != 0) {
                    j7g.setTextAppearance(textView, i3);
                }
                textView.setPadding(dta.this.j1, textView.getPaddingTop(), dta.this.k1, textView.getPaddingBottom());
                ColorStateList colorStateList = dta.this.F;
                if (colorStateList != null) {
                    textView.setTextColor(colorStateList);
                }
                setAccessibilityDelegate(textView, i2, true);
                return;
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar.itemView;
            navigationMenuItemView.setIconTintList(dta.this.M);
            int i4 = dta.this.H;
            if (i4 != 0) {
                navigationMenuItemView.setTextAppearance(i4);
            }
            ColorStateList colorStateList2 = dta.this.L;
            if (colorStateList2 != null) {
                navigationMenuItemView.setTextColor(colorStateList2);
            }
            Drawable drawable = dta.this.N;
            vfh.setBackground(navigationMenuItemView, drawable != null ? drawable.getConstantState().newDrawable() : null);
            RippleDrawable rippleDrawable = dta.this.Q;
            if (rippleDrawable != null) {
                navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
            }
            g gVar = (g) this.a.get(i2);
            navigationMenuItemView.setNeedsEmptyIcon(gVar.b);
            dta dtaVar = dta.this;
            int i5 = dtaVar.X;
            int i6 = dtaVar.Y;
            navigationMenuItemView.setPadding(i5, i6, i5, i6);
            navigationMenuItemView.setIconPadding(dta.this.Z);
            dta dtaVar2 = dta.this;
            if (dtaVar2.l1) {
                navigationMenuItemView.setIconSize(dtaVar2.g1);
            }
            navigationMenuItemView.setMaxLines(dta.this.n1);
            navigationMenuItemView.initialize(gVar.getMenuItem(), 0);
            setAccessibilityDelegate(navigationMenuItemView, i2, false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @l1b
        public l onCreateViewHolder(ViewGroup viewGroup, int i2) {
            if (i2 == 0) {
                dta dtaVar = dta.this;
                return new i(dtaVar.m, viewGroup, dtaVar.r1);
            }
            if (i2 == 1) {
                return new k(dta.this.m, viewGroup);
            }
            if (i2 == 2) {
                return new j(dta.this.m, viewGroup);
            }
            if (i2 != 3) {
                return null;
            }
            return new b(dta.this.b);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onViewRecycled(l lVar) {
            if (lVar instanceof i) {
                ((NavigationMenuItemView) lVar.itemView).recycle();
            }
        }
    }

    public static class d implements e {
    }

    public interface e {
    }

    public static class f implements e {
        public final int a;
        public final int b;

        public f(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public int getPaddingBottom() {
            return this.b;
        }

        public int getPaddingTop() {
            return this.a;
        }
    }

    public static class g implements e {
        public final androidx.appcompat.view.menu.h a;
        public boolean b;

        public g(androidx.appcompat.view.menu.h hVar) {
            this.a = hVar;
        }

        public androidx.appcompat.view.menu.h getMenuItem() {
            return this.a;
        }
    }

    public class h extends RecyclerViewAccessibilityDelegate {
        public h(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate, defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, @kya i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            i7Var.setCollectionInfo(i7.f.obtain(dta.this.f.b(), 1, false));
        }
    }

    public static class i extends l {
        public i(@kya LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(R.layout.design_navigation_item, viewGroup, false));
            this.itemView.setOnClickListener(onClickListener);
        }
    }

    public static class j extends l {
        public j(@kya LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R.layout.design_navigation_item_separator, viewGroup, false));
        }
    }

    public static class k extends l {
        public k(@kya LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R.layout.design_navigation_item_subheader, viewGroup, false));
        }
    }

    public static abstract class l extends RecyclerView.ViewHolder {
        public l(View view) {
            super(view);
        }
    }

    private void updateTopPadding() {
        int i2 = (this.b.getChildCount() == 0 && this.m1) ? this.o1 : 0;
        NavigationMenuView navigationMenuView = this.a;
        navigationMenuView.setPadding(0, i2, 0, navigationMenuView.getPaddingBottom());
    }

    public void addHeaderView(@kya View view) {
        this.b.addView(view);
        NavigationMenuView navigationMenuView = this.a;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean collapseItemActionView(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.h hVar) {
        return false;
    }

    public void dispatchApplyWindowInsets(@kya vth vthVar) {
        int systemWindowInsetTop = vthVar.getSystemWindowInsetTop();
        if (this.o1 != systemWindowInsetTop) {
            this.o1 = systemWindowInsetTop;
            updateTopPadding();
        }
        NavigationMenuView navigationMenuView = this.a;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, vthVar.getSystemWindowInsetBottom());
        vfh.dispatchApplyWindowInsets(this.b, vthVar);
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean expandItemActionView(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean flagActionItems() {
        return false;
    }

    @l1b
    public androidx.appcompat.view.menu.h getCheckedItem() {
        return this.f.getCheckedItem();
    }

    @v1d
    public int getDividerInsetEnd() {
        return this.i1;
    }

    @v1d
    public int getDividerInsetStart() {
        return this.h1;
    }

    public int getHeaderCount() {
        return this.b.getChildCount();
    }

    public View getHeaderView(int i2) {
        return this.b.getChildAt(i2);
    }

    @Override // androidx.appcompat.view.menu.j
    public int getId() {
        return this.e;
    }

    @l1b
    public Drawable getItemBackground() {
        return this.N;
    }

    public int getItemHorizontalPadding() {
        return this.X;
    }

    public int getItemIconPadding() {
        return this.Z;
    }

    public int getItemMaxLines() {
        return this.n1;
    }

    @l1b
    public ColorStateList getItemTextColor() {
        return this.L;
    }

    @l1b
    public ColorStateList getItemTintList() {
        return this.M;
    }

    @v1d
    public int getItemVerticalPadding() {
        return this.Y;
    }

    @Override // androidx.appcompat.view.menu.j
    public androidx.appcompat.view.menu.k getMenuView(ViewGroup viewGroup) {
        if (this.a == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.m.inflate(R.layout.design_navigation_menu, viewGroup, false);
            this.a = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new h(this.a));
            if (this.f == null) {
                this.f = new c();
            }
            int i2 = this.q1;
            if (i2 != -1) {
                this.a.setOverScrollMode(i2);
            }
            this.b = (LinearLayout) this.m.inflate(R.layout.design_navigation_item_header, (ViewGroup) this.a, false);
            this.a.setAdapter(this.f);
        }
        return this.a;
    }

    @v1d
    public int getSubheaderInsetEnd() {
        return this.k1;
    }

    @v1d
    public int getSubheaderInsetStart() {
        return this.j1;
    }

    public View inflateHeaderView(@zj8 int i2) {
        View viewInflate = this.m.inflate(i2, (ViewGroup) this.b, false);
        addHeaderView(viewInflate);
        return viewInflate;
    }

    @Override // androidx.appcompat.view.menu.j
    public void initForMenu(@kya Context context, @kya androidx.appcompat.view.menu.e eVar) {
        this.m = LayoutInflater.from(context);
        this.d = eVar;
        this.p1 = context.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
    }

    public boolean isBehindStatusBar() {
        return this.m1;
    }

    @Override // androidx.appcompat.view.menu.j
    public void onCloseMenu(androidx.appcompat.view.menu.e eVar, boolean z) {
        androidx.appcompat.view.menu.j.a aVar = this.c;
        if (aVar != null) {
            aVar.onCloseMenu(eVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle(u1);
            if (bundle2 != null) {
                this.f.restoreInstanceState(bundle2);
            }
            SparseArray<Parcelable> sparseParcelableArray2 = bundle.getSparseParcelableArray(v1);
            if (sparseParcelableArray2 != null) {
                this.b.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    @kya
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        if (this.a != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        c cVar = this.f;
        if (cVar != null) {
            bundle.putBundle(u1, cVar.createInstanceState());
        }
        if (this.b != null) {
            SparseArray<Parcelable> sparseArray2 = new SparseArray<>();
            this.b.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray(v1, sparseArray2);
        }
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean onSubMenuSelected(m mVar) {
        return false;
    }

    public void removeHeaderView(@kya View view) {
        this.b.removeView(view);
        if (this.b.getChildCount() == 0) {
            NavigationMenuView navigationMenuView = this.a;
            navigationMenuView.setPadding(0, this.o1, 0, navigationMenuView.getPaddingBottom());
        }
    }

    public void setBehindStatusBar(boolean z) {
        if (this.m1 != z) {
            this.m1 = z;
            updateTopPadding();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void setCallback(androidx.appcompat.view.menu.j.a aVar) {
        this.c = aVar;
    }

    public void setCheckedItem(@kya androidx.appcompat.view.menu.h hVar) {
        this.f.setCheckedItem(hVar);
    }

    public void setDividerInsetEnd(@v1d int i2) {
        this.i1 = i2;
        updateMenuView(false);
    }

    public void setDividerInsetStart(@v1d int i2) {
        this.h1 = i2;
        updateMenuView(false);
    }

    public void setId(int i2) {
        this.e = i2;
    }

    public void setItemBackground(@l1b Drawable drawable) {
        this.N = drawable;
        updateMenuView(false);
    }

    public void setItemForeground(@l1b RippleDrawable rippleDrawable) {
        this.Q = rippleDrawable;
        updateMenuView(false);
    }

    public void setItemHorizontalPadding(int i2) {
        this.X = i2;
        updateMenuView(false);
    }

    public void setItemIconPadding(int i2) {
        this.Z = i2;
        updateMenuView(false);
    }

    public void setItemIconSize(@a64 int i2) {
        if (this.g1 != i2) {
            this.g1 = i2;
            this.l1 = true;
            updateMenuView(false);
        }
    }

    public void setItemIconTintList(@l1b ColorStateList colorStateList) {
        this.M = colorStateList;
        updateMenuView(false);
    }

    public void setItemMaxLines(int i2) {
        this.n1 = i2;
        updateMenuView(false);
    }

    public void setItemTextAppearance(@qnf int i2) {
        this.H = i2;
        updateMenuView(false);
    }

    public void setItemTextColor(@l1b ColorStateList colorStateList) {
        this.L = colorStateList;
        updateMenuView(false);
    }

    public void setItemVerticalPadding(@v1d int i2) {
        this.Y = i2;
        updateMenuView(false);
    }

    public void setOverScrollMode(int i2) {
        this.q1 = i2;
        NavigationMenuView navigationMenuView = this.a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i2);
        }
    }

    public void setSubheaderColor(@l1b ColorStateList colorStateList) {
        this.F = colorStateList;
        updateMenuView(false);
    }

    public void setSubheaderInsetEnd(@v1d int i2) {
        this.k1 = i2;
        updateMenuView(false);
    }

    public void setSubheaderInsetStart(@v1d int i2) {
        this.j1 = i2;
        updateMenuView(false);
    }

    public void setSubheaderTextAppearance(@qnf int i2) {
        this.C = i2;
        updateMenuView(false);
    }

    public void setUpdateSuspended(boolean z) {
        c cVar = this.f;
        if (cVar != null) {
            cVar.setUpdateSuspended(z);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void updateMenuView(boolean z) {
        c cVar = this.f;
        if (cVar != null) {
            cVar.update();
        }
    }
}
