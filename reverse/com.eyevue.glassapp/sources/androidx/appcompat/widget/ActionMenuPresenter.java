package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.view.menu.m;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mg6;
import defpackage.mi4;
import defpackage.n8;
import defpackage.nrf;
import defpackage.py6;
import defpackage.tse;
import defpackage.veg;
import defpackage.y8;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuPresenter extends androidx.appcompat.view.menu.a implements y8.a {
    public static final String t1 = "ActionMenuPresenter";
    public d L;
    public Drawable M;
    public boolean N;
    public boolean Q;
    public boolean X;
    public int Y;
    public int Z;
    public int g1;
    public boolean h1;
    public boolean i1;
    public boolean j1;
    public boolean k1;
    public int l1;
    public final SparseBooleanArray m1;
    public e n1;
    public a o1;
    public c p1;
    public b q1;
    public final f r1;
    public int s1;

    @nrf({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;

        public class a implements Parcelable.Creator<SavedState> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
        }

        public SavedState(Parcel parcel) {
            this.a = parcel.readInt();
        }
    }

    public class a extends i {
        public a(Context context, m mVar, View view) {
            super(context, mVar, view, false, R.attr.actionOverflowMenuStyle);
            if (!((h) mVar.getItem()).isActionButton()) {
                View view2 = ActionMenuPresenter.this.L;
                setAnchorView(view2 == null ? (View) ActionMenuPresenter.this.F : view2);
            }
            setPresenterCallback(ActionMenuPresenter.this.r1);
        }

        @Override // androidx.appcompat.view.menu.i
        public void a() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.o1 = null;
            actionMenuPresenter.s1 = 0;
            super.a();
        }
    }

    public class b extends ActionMenuItemView.b {
        public b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public tse getPopup() {
            a aVar = ActionMenuPresenter.this.o1;
            if (aVar != null) {
                return aVar.getPopup();
            }
            return null;
        }
    }

    public class c implements Runnable {
        public e a;

        public c(e eVar) {
            this.a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ActionMenuPresenter.this.c != null) {
                ActionMenuPresenter.this.c.changeMenuMode();
            }
            View view = (View) ActionMenuPresenter.this.F;
            if (view != null && view.getWindowToken() != null && this.a.tryShow()) {
                ActionMenuPresenter.this.n1 = this.a;
            }
            ActionMenuPresenter.this.p1 = null;
        }
    }

    public class d extends AppCompatImageView implements ActionMenuView.a {

        public class a extends mg6 {
            public final /* synthetic */ ActionMenuPresenter H;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view, ActionMenuPresenter actionMenuPresenter) {
                super(view);
                this.H = actionMenuPresenter;
            }

            @Override // defpackage.mg6
            public tse getPopup() {
                e eVar = ActionMenuPresenter.this.n1;
                if (eVar == null) {
                    return null;
                }
                return eVar.getPopup();
            }

            @Override // defpackage.mg6
            public boolean onForwardingStarted() {
                ActionMenuPresenter.this.showOverflowMenu();
                return true;
            }

            @Override // defpackage.mg6
            public boolean onForwardingStopped() {
                ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                if (actionMenuPresenter.p1 != null) {
                    return false;
                }
                actionMenuPresenter.hideOverflowMenu();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            veg.setTooltipText(this, getContentDescription());
            setOnTouchListener(new a(this, ActionMenuPresenter.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean needsDividerAfter() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean needsDividerBefore() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.showOverflowMenu();
            return true;
        }

        @Override // android.widget.ImageView
        public boolean setFrame(int i, int i2, int i3, int i4) {
            boolean frame = super.setFrame(i, i2, i3, i4);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                mi4.setHotspotBounds(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    public class e extends i {
        public e(Context context, androidx.appcompat.view.menu.e eVar, View view, boolean z) {
            super(context, eVar, view, z, R.attr.actionOverflowMenuStyle);
            setGravity(py6.c);
            setPresenterCallback(ActionMenuPresenter.this.r1);
        }

        @Override // androidx.appcompat.view.menu.i
        public void a() {
            if (ActionMenuPresenter.this.c != null) {
                ActionMenuPresenter.this.c.close();
            }
            ActionMenuPresenter.this.n1 = null;
            super.a();
        }
    }

    public class f implements j.a {
        public f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void onCloseMenu(@kya androidx.appcompat.view.menu.e eVar, boolean z) {
            if (eVar instanceof m) {
                eVar.getRootMenu().close(false);
            }
            j.a callback = ActionMenuPresenter.this.getCallback();
            if (callback != null) {
                callback.onCloseMenu(eVar, z);
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean onOpenSubMenu(@kya androidx.appcompat.view.menu.e eVar) {
            if (eVar == ActionMenuPresenter.this.c) {
                return false;
            }
            ActionMenuPresenter.this.s1 = ((m) eVar).getItem().getItemId();
            j.a callback = ActionMenuPresenter.this.getCallback();
            if (callback != null) {
                return callback.onOpenSubMenu(eVar);
            }
            return false;
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, R.layout.abc_action_menu_layout, R.layout.abc_action_menu_item_layout);
        this.m1 = new SparseBooleanArray();
        this.r1 = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View findViewForItem(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.F;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof k.a) && ((k.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.a
    public void bindItemView(h hVar, k.a aVar) {
        aVar.initialize(hVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.F);
        if (this.q1 == null) {
            this.q1 = new b();
        }
        actionMenuItemView.setPopupCallback(this.q1);
    }

    public boolean dismissPopupMenus() {
        return hideOverflowMenu() | hideSubMenus();
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean filterLeftoverView(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.L) {
            return false;
        }
        return super.filterLeftoverView(viewGroup, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.ActionMenuPresenter] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.appcompat.view.menu.h] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public boolean flagActionItems() {
        ArrayList<h> visibleItems;
        int size;
        int i;
        int iU;
        ?? r0;
        ActionMenuPresenter actionMenuPresenter = this;
        androidx.appcompat.view.menu.e eVar = actionMenuPresenter.c;
        View view = null;
        ?? r3 = 0;
        if (eVar != null) {
            visibleItems = eVar.getVisibleItems();
            size = visibleItems.size();
        } else {
            visibleItems = null;
            size = 0;
        }
        int i2 = actionMenuPresenter.g1;
        int i3 = actionMenuPresenter.Z;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.F;
        boolean z = false;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            h hVar = visibleItems.get(i6);
            if (hVar.requiresActionButton()) {
                i4++;
            } else if (hVar.requestsActionButton()) {
                i5++;
            } else {
                z = true;
            }
            if (actionMenuPresenter.k1 && hVar.isActionViewExpanded()) {
                i2 = 0;
            }
        }
        if (actionMenuPresenter.Q && (z || i5 + i4 > i2)) {
            i2--;
        }
        int i7 = i2 - i4;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.m1;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.i1) {
            int i8 = actionMenuPresenter.l1;
            iU = i3 / i8;
            i = i8 + ((i3 % i8) / iU);
        } else {
            i = 0;
            iU = 0;
        }
        int i9 = 0;
        int i10 = 0;
        ?? r1 = actionMenuPresenter;
        while (i9 < size) {
            h hVar2 = visibleItems.get(i9);
            if (hVar2.requiresActionButton()) {
                View itemView = r1.getItemView(hVar2, view, viewGroup);
                if (r1.i1) {
                    iU -= ActionMenuView.u(itemView, i, iU, iMakeMeasureSpec, r3);
                } else {
                    itemView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = itemView.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                int groupId = hVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                hVar2.setIsActionButton(true);
                r0 = r3;
            } else if (hVar2.requestsActionButton()) {
                int groupId2 = hVar2.getGroupId();
                boolean z2 = sparseBooleanArray.get(groupId2);
                boolean z3 = (i7 > 0 || z2) && i3 > 0 && (!r1.i1 || iU > 0);
                boolean z4 = z3;
                if (z3) {
                    View itemView2 = r1.getItemView(hVar2, null, viewGroup);
                    if (r1.i1) {
                        int iU2 = ActionMenuView.u(itemView2, i, iU, iMakeMeasureSpec, 0);
                        iU -= iU2;
                        if (iU2 == 0) {
                            z4 = false;
                        }
                    } else {
                        itemView2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z5 = z4;
                    int measuredWidth2 = itemView2.getMeasuredWidth();
                    i3 -= measuredWidth2;
                    if (i10 == 0) {
                        i10 = measuredWidth2;
                    }
                    z3 = z5 & (!r1.i1 ? i3 + i10 <= 0 : i3 < 0);
                }
                if (z3 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z2) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i11 = 0; i11 < i9; i11++) {
                        h hVar3 = visibleItems.get(i11);
                        if (hVar3.getGroupId() == groupId2) {
                            if (hVar3.isActionButton()) {
                                i7++;
                            }
                            hVar3.setIsActionButton(false);
                        }
                    }
                }
                if (z3) {
                    i7--;
                }
                hVar2.setIsActionButton(z3);
                r0 = 0;
            } else {
                r0 = r3;
                hVar2.setIsActionButton(r0);
            }
            i9++;
            r3 = r0;
            size = size;
            view = null;
            r1 = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.a
    public View getItemView(h hVar, View view, ViewGroup viewGroup) {
        View actionView = hVar.getActionView();
        if (actionView == null || hVar.hasCollapsibleActionView()) {
            actionView = super.getItemView(hVar, view, viewGroup);
        }
        actionView.setVisibility(hVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public k getMenuView(ViewGroup viewGroup) {
        k kVar = this.F;
        k menuView = super.getMenuView(viewGroup);
        if (kVar != menuView) {
            ((ActionMenuView) menuView).setPresenter(this);
        }
        return menuView;
    }

    public Drawable getOverflowIcon() {
        d dVar = this.L;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.N) {
            return this.M;
        }
        return null;
    }

    public boolean hideOverflowMenu() {
        Object obj;
        c cVar = this.p1;
        if (cVar != null && (obj = this.F) != null) {
            ((View) obj).removeCallbacks(cVar);
            this.p1 = null;
            return true;
        }
        e eVar = this.n1;
        if (eVar == null) {
            return false;
        }
        eVar.dismiss();
        return true;
    }

    public boolean hideSubMenus() {
        a aVar = this.o1;
        if (aVar == null) {
            return false;
        }
        aVar.dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void initForMenu(@kya Context context, @l1b androidx.appcompat.view.menu.e eVar) {
        super.initForMenu(context, eVar);
        Resources resources = context.getResources();
        n8 n8Var = n8.get(context);
        if (!this.X) {
            this.Q = n8Var.showsOverflowMenuButton();
        }
        if (!this.j1) {
            this.Y = n8Var.getEmbeddedMenuWidthLimit();
        }
        if (!this.h1) {
            this.g1 = n8Var.getMaxActionButtons();
        }
        int measuredWidth = this.Y;
        if (this.Q) {
            if (this.L == null) {
                d dVar = new d(this.a);
                this.L = dVar;
                if (this.N) {
                    dVar.setImageDrawable(this.M);
                    this.M = null;
                    this.N = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.L.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.L.getMeasuredWidth();
        } else {
            this.L = null;
        }
        this.Z = measuredWidth;
        this.l1 = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    public boolean isOverflowMenuShowPending() {
        return this.p1 != null || isOverflowMenuShowing();
    }

    public boolean isOverflowMenuShowing() {
        e eVar = this.n1;
        return eVar != null && eVar.isShowing();
    }

    public boolean isOverflowReserved() {
        return this.Q;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void onCloseMenu(androidx.appcompat.view.menu.e eVar, boolean z) {
        dismissPopupMenus();
        super.onCloseMenu(eVar, z);
    }

    public void onConfigurationChanged(Configuration configuration) {
        if (!this.h1) {
            this.g1 = n8.get(this.b).getMaxActionButtons();
        }
        androidx.appcompat.view.menu.e eVar = this.c;
        if (eVar != null) {
            eVar.onItemsChanged(true);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof SavedState) && (i = ((SavedState) parcelable).a) > 0 && (menuItemFindItem = this.c.findItem(i)) != null) {
            onSubMenuSelected((m) menuItemFindItem.getSubMenu());
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.a = this.s1;
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public boolean onSubMenuSelected(m mVar) {
        boolean z = false;
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        m mVar2 = mVar;
        while (mVar2.getParentMenu() != this.c) {
            mVar2 = (m) mVar2.getParentMenu();
        }
        View viewFindViewForItem = findViewForItem(mVar2.getItem());
        if (viewFindViewForItem == null) {
            return false;
        }
        this.s1 = mVar.getItem().getItemId();
        int size = mVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = mVar.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
        }
        a aVar = new a(this.b, mVar, viewFindViewForItem);
        this.o1 = aVar;
        aVar.setForceShowIcon(z);
        this.o1.show();
        super.onSubMenuSelected(mVar);
        return true;
    }

    @Override // y8.a
    public void onSubUiVisibilityChanged(boolean z) {
        if (z) {
            super.onSubMenuSelected(null);
            return;
        }
        androidx.appcompat.view.menu.e eVar = this.c;
        if (eVar != null) {
            eVar.close(false);
        }
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.k1 = z;
    }

    public void setItemLimit(int i) {
        this.g1 = i;
        this.h1 = true;
    }

    public void setMenuView(ActionMenuView actionMenuView) {
        this.F = actionMenuView;
        actionMenuView.initialize(this.c);
    }

    public void setOverflowIcon(Drawable drawable) {
        d dVar = this.L;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.N = true;
            this.M = drawable;
        }
    }

    public void setReserveOverflow(boolean z) {
        this.Q = z;
        this.X = true;
    }

    public void setWidthLimit(int i, boolean z) {
        this.Y = i;
        this.i1 = z;
        this.j1 = true;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean shouldIncludeItem(int i, h hVar) {
        return hVar.isActionButton();
    }

    public boolean showOverflowMenu() {
        androidx.appcompat.view.menu.e eVar;
        if (!this.Q || isOverflowMenuShowing() || (eVar = this.c) == null || this.F == null || this.p1 != null || eVar.getNonActionItems().isEmpty()) {
            return false;
        }
        c cVar = new c(new e(this.b, this.c, this.L, true));
        this.p1 = cVar;
        ((View) this.F).post(cVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void updateMenuView(boolean z) {
        super.updateMenuView(z);
        ((View) this.F).requestLayout();
        androidx.appcompat.view.menu.e eVar = this.c;
        boolean z2 = false;
        if (eVar != null) {
            ArrayList<h> actionItems = eVar.getActionItems();
            int size = actionItems.size();
            for (int i = 0; i < size; i++) {
                y8 supportActionProvider = actionItems.get(i).getSupportActionProvider();
                if (supportActionProvider != null) {
                    supportActionProvider.setSubUiVisibilityListener(this);
                }
            }
        }
        androidx.appcompat.view.menu.e eVar2 = this.c;
        ArrayList<h> nonActionItems = eVar2 != null ? eVar2.getNonActionItems() : null;
        if (this.Q && nonActionItems != null) {
            int size2 = nonActionItems.size();
            if (size2 == 1) {
                z2 = !nonActionItems.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z2 = true;
            }
        }
        if (z2) {
            if (this.L == null) {
                this.L = new d(this.a);
            }
            ViewGroup viewGroup = (ViewGroup) this.L.getParent();
            if (viewGroup != this.F) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.L);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.F;
                actionMenuView.addView(this.L, actionMenuView.generateOverflowButtonLayoutParams());
            }
        } else {
            d dVar = this.L;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.F;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.L);
                }
            }
        }
        ((ActionMenuView) this.F).setOverflowReserved(this.Q);
    }
}
