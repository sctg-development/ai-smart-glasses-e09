package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.view.menu.m;
import androidx.customview.view.AbsSavedState;
import defpackage.bba;
import defpackage.be9;
import defpackage.bud;
import defpackage.fdg;
import defpackage.fpd;
import defpackage.iba;
import defpackage.ik3;
import defpackage.jba;
import defpackage.js8;
import defpackage.kya;
import defpackage.l1b;
import defpackage.la4;
import defpackage.m92;
import defpackage.mjh;
import defpackage.nrf;
import defpackage.py6;
import defpackage.qnf;
import defpackage.r20;
import defpackage.sg9;
import defpackage.smd;
import defpackage.tkf;
import defpackage.ui4;
import defpackage.veg;
import defpackage.vfh;
import defpackage.yaa;
import defpackage.yqf;
import defpackage.z42;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements yaa {
    public static final String M1 = "Toolbar";
    public h A1;
    public final ActionMenuView.e B1;
    public ImageButton C;
    public androidx.appcompat.widget.d C1;
    public ActionMenuPresenter D1;
    public f E1;
    public View F;
    public j.a F1;
    public androidx.appcompat.view.menu.e.a G1;
    public Context H;
    public boolean H1;
    public OnBackInvokedCallback I1;
    public OnBackInvokedDispatcher J1;
    public boolean K1;
    public int L;
    public final Runnable L1;
    public int M;
    public int N;
    public int Q;
    public ActionMenuView a;
    public TextView b;
    public TextView c;
    public ImageButton d;
    public ImageView e;
    public Drawable f;
    public int g1;
    public int h1;
    public int i1;
    public int j1;
    public int k1;
    public bud l1;
    public CharSequence m;
    public int m1;
    public int n1;
    public int o1;
    public CharSequence p1;
    public CharSequence q1;
    public ColorStateList r1;
    public ColorStateList s1;
    public boolean t1;
    public boolean u1;
    public final ArrayList<View> v1;
    public final ArrayList<View> w1;
    public final int[] x1;
    public final bba y1;
    public ArrayList<MenuItem> z1;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;
        public boolean b;

        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeInt(this.b ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readInt();
            this.b = parcel.readInt() != 0;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public class a implements ActionMenuView.e {
        public a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.y1.onMenuItemSelected(menuItem)) {
                return true;
            }
            h hVar = Toolbar.this.A1;
            if (hVar != null) {
                return hVar.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.showOverflowMenu();
        }
    }

    public class c implements androidx.appcompat.view.menu.e.a {
        public c() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean onMenuItemSelected(@kya androidx.appcompat.view.menu.e eVar, @kya MenuItem menuItem) {
            androidx.appcompat.view.menu.e.a aVar = Toolbar.this.G1;
            return aVar != null && aVar.onMenuItemSelected(eVar, menuItem);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void onMenuModeChange(@kya androidx.appcompat.view.menu.e eVar) {
            if (!Toolbar.this.a.isOverflowMenuShowing()) {
                Toolbar.this.y1.onPrepareMenu(eVar);
            }
            androidx.appcompat.view.menu.e.a aVar = Toolbar.this.G1;
            if (aVar != null) {
                aVar.onMenuModeChange(eVar);
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.collapseActionView();
        }
    }

    @smd(33)
    public static class e {
        private e() {
        }

        @la4
        @l1b
        public static OnBackInvokedDispatcher a(@kya View view) {
            return view.findOnBackInvokedDispatcher();
        }

        @kya
        @la4
        public static OnBackInvokedCallback b(@kya final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: oeg
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        @la4
        public static void c(@kya Object obj, @kya Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        @la4
        public static void d(@kya Object obj, @kya Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    public class f implements j {
        public androidx.appcompat.view.menu.e a;
        public androidx.appcompat.view.menu.h b;

        public f() {
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean collapseItemActionView(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.h hVar) {
            KeyEvent.Callback callback = Toolbar.this.F;
            if (callback instanceof z42) {
                ((z42) callback).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.F);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.C);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.F = null;
            toolbar3.a();
            this.b = null;
            Toolbar.this.requestLayout();
            hVar.setActionViewExpanded(false);
            Toolbar.this.f();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean expandItemActionView(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.h hVar) {
            Toolbar.this.b();
            ViewParent parent = Toolbar.this.C.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.C);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.C);
            }
            Toolbar.this.F = hVar.getActionView();
            this.b = hVar;
            ViewParent parent2 = Toolbar.this.F.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.F);
                }
                g gVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                gVarGenerateDefaultLayoutParams.a = (toolbar4.Q & 112) | 8388611;
                gVarGenerateDefaultLayoutParams.b = 2;
                toolbar4.F.setLayoutParams(gVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.F);
            }
            Toolbar.this.e();
            Toolbar.this.requestLayout();
            hVar.setActionViewExpanded(true);
            KeyEvent.Callback callback = Toolbar.this.F;
            if (callback instanceof z42) {
                ((z42) callback).onActionViewExpanded();
            }
            Toolbar.this.f();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean flagActionItems() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.j
        public k getMenuView(ViewGroup viewGroup) {
            return null;
        }

        @Override // androidx.appcompat.view.menu.j
        public void initForMenu(Context context, androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.h hVar;
            androidx.appcompat.view.menu.e eVar2 = this.a;
            if (eVar2 != null && (hVar = this.b) != null) {
                eVar2.collapseItemActionView(hVar);
            }
            this.a = eVar;
        }

        @Override // androidx.appcompat.view.menu.j
        public void onCloseMenu(androidx.appcompat.view.menu.e eVar, boolean z) {
        }

        @Override // androidx.appcompat.view.menu.j
        public void onRestoreInstanceState(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.j
        public Parcelable onSaveInstanceState() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean onSubMenuSelected(m mVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public void setCallback(j.a aVar) {
        }

        @Override // androidx.appcompat.view.menu.j
        public void updateMenuView(boolean z) {
            if (this.b != null) {
                androidx.appcompat.view.menu.e eVar = this.a;
                if (eVar != null) {
                    int size = eVar.size();
                    for (int i = 0; i < size; i++) {
                        if (this.a.getItem(i) == this.b) {
                            return;
                        }
                    }
                }
                collapseItemActionView(this.a, this.b);
            }
        }
    }

    public interface h {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(@kya Context context) {
        this(context, null);
    }

    private void addCustomViewsWithGravity(List<View> list, int i) {
        boolean z = vfh.getLayoutDirection(this) == 1;
        int childCount = getChildCount();
        int absoluteGravity = py6.getAbsoluteGravity(i, vfh.getLayoutDirection(this));
        list.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.b == 0 && shouldLayout(childAt) && getChildHorizontalGravity(gVar.a) == absoluteGravity) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.b == 0 && shouldLayout(childAt2) && getChildHorizontalGravity(gVar2.a) == absoluteGravity) {
                list.add(childAt2);
            }
        }
    }

    private void addSystemView(View view, boolean z) {
        g gVarGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            gVarGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            gVarGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (g) layoutParams;
        }
        gVarGenerateLayoutParams.b = 1;
        if (!z || this.F == null) {
            addView(view, gVarGenerateLayoutParams);
        } else {
            view.setLayoutParams(gVarGenerateLayoutParams);
            this.w1.add(view);
        }
    }

    private void ensureContentInsets() {
        if (this.l1 == null) {
            this.l1 = new bud();
        }
    }

    private void ensureLogoView() {
        if (this.e == null) {
            this.e = new AppCompatImageView(getContext());
        }
    }

    private void ensureMenu() {
        ensureMenuView();
        if (this.a.peekMenu() == null) {
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) this.a.getMenu();
            if (this.E1 == null) {
                this.E1 = new f();
            }
            this.a.setExpandedActionViewsExclusive(true);
            eVar.addMenuPresenter(this.E1, this.H);
            f();
        }
    }

    private void ensureMenuView() {
        if (this.a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.a = actionMenuView;
            actionMenuView.setPopupTheme(this.L);
            this.a.setOnMenuItemClickListener(this.B1);
            this.a.setMenuCallbacks(this.F1, new c());
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.a = (this.Q & 112) | py6.c;
            this.a.setLayoutParams(gVarGenerateDefaultLayoutParams);
            addSystemView(this.a, false);
        }
    }

    private void ensureNavButtonView() {
        if (this.d == null) {
            this.d = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.a = (this.Q & 112) | 8388611;
            this.d.setLayoutParams(gVarGenerateDefaultLayoutParams);
        }
    }

    private int getChildHorizontalGravity(int i) {
        int layoutDirection = vfh.getLayoutDirection(this);
        int absoluteGravity = py6.getAbsoluteGravity(i, layoutDirection) & 7;
        if (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) {
            return absoluteGravity;
        }
        return layoutDirection == 1 ? 5 : 3;
    }

    private int getChildTop(View view, int i) {
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int childVerticalGravity = getChildVerticalGravity(gVar.a);
        if (childVerticalGravity == 48) {
            return getPaddingTop() - i2;
        }
        if (childVerticalGravity == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i3 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        if (iMax < i3) {
            iMax = i3;
        } else {
            int i4 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i5 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            if (i4 < i5) {
                iMax = Math.max(0, iMax - (i5 - i4));
            }
        }
        return paddingTop + iMax;
    }

    private int getChildVerticalGravity(int i) {
        int i2 = i & 112;
        return (i2 == 16 || i2 == 48 || i2 == 80) ? i2 : this.o1 & 112;
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private int getHorizontalMargins(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return sg9.getMarginStart(marginLayoutParams) + sg9.getMarginEnd(marginLayoutParams);
    }

    private MenuInflater getMenuInflater() {
        return new yqf(getContext());
    }

    private int getVerticalMargins(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int getViewListMeasuredWidth(List<View> list, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int size = list.size();
        int i3 = 0;
        int measuredWidth = 0;
        while (i3 < size) {
            View view = list.get(i3);
            g gVar = (g) view.getLayoutParams();
            int i4 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - i;
            int i5 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - i2;
            int iMax = Math.max(0, i4);
            int iMax2 = Math.max(0, i5);
            int iMax3 = Math.max(0, -i4);
            int iMax4 = Math.max(0, -i5);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i3++;
            i2 = iMax4;
            i = iMax3;
        }
        return measuredWidth;
    }

    private boolean isChildOrHidden(View view) {
        return view.getParent() == this || this.w1.contains(view);
    }

    private int layoutChildLeft(View view, int i, int[] iArr, int i2) {
        g gVar = (g) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int iMax = i + Math.max(0, i3);
        iArr[0] = Math.max(0, -i3);
        int childTop = getChildTop(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, childTop, iMax + measuredWidth, view.getMeasuredHeight() + childTop);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
    }

    private int layoutChildRight(View view, int i, int[] iArr, int i2) {
        g gVar = (g) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int childTop = getChildTop(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, childTop, iMax, view.getMeasuredHeight() + childTop);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    private int measureChildCollapseMargins(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i5) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private void measureChildConstrained(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void onCreateMenu() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.y1.onCreateMenu(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.z1 = currentMenuItems2;
    }

    private void postShowOverflowMenu() {
        removeCallbacks(this.L1);
        post(this.L1);
    }

    private boolean shouldCollapse() {
        if (!this.H1) {
            return false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (shouldLayout(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean shouldLayout(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void a() {
        for (int size = this.w1.size() - 1; size >= 0; size--) {
            addView(this.w1.get(size));
        }
        this.w1.clear();
    }

    @Override // defpackage.yaa
    @be9
    public void addMenuProvider(@kya iba ibaVar) {
        this.y1.addMenuProvider(ibaVar);
    }

    public void b() {
        if (this.C == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.C = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f);
            this.C.setContentDescription(this.m);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.a = (this.Q & 112) | 8388611;
            gVarGenerateDefaultLayoutParams.b = 2;
            this.C.setLayoutParams(gVarGenerateDefaultLayoutParams);
            this.C.setOnClickListener(new d());
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g generateDefaultLayoutParams() {
        return new g(-2, -2);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public boolean canShowOverflowMenu() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.a) != null && actionMenuView.isOverflowReserved();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof g);
    }

    public void collapseActionView() {
        f fVar = this.E1;
        androidx.appcompat.view.menu.h hVar = fVar == null ? null : fVar.b;
        if (hVar != null) {
            hVar.collapseActionView();
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof g) {
            return new g((g) layoutParams);
        }
        if (layoutParams instanceof androidx.appcompat.app.a.b) {
            return new g((androidx.appcompat.app.a.b) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new g((ViewGroup.MarginLayoutParams) layoutParams) : new g(layoutParams);
    }

    public void dismissPopupMenus() {
        ActionMenuView actionMenuView = this.a;
        if (actionMenuView != null) {
            actionMenuView.dismissPopupMenus();
        }
    }

    public void e() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((g) childAt.getLayoutParams()).b != 2 && childAt != this.a) {
                removeViewAt(childCount);
                this.w1.add(childAt);
            }
        }
    }

    public void f() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = e.a(this);
            boolean z = hasExpandedActionView() && onBackInvokedDispatcherA != null && vfh.isAttachedToWindow(this) && this.K1;
            if (z && this.J1 == null) {
                if (this.I1 == null) {
                    this.I1 = e.b(new Runnable() { // from class: meg
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.collapseActionView();
                        }
                    });
                }
                e.c(onBackInvokedDispatcherA, this.I1);
                this.J1 = onBackInvokedDispatcherA;
                return;
            }
            if (z || (onBackInvokedDispatcher = this.J1) == null) {
                return;
            }
            e.d(onBackInvokedDispatcher, this.I1);
            this.J1 = null;
        }
    }

    @l1b
    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.C;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @l1b
    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.C;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        bud budVar = this.l1;
        if (budVar != null) {
            return budVar.getEnd();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.n1;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        bud budVar = this.l1;
        if (budVar != null) {
            return budVar.getLeft();
        }
        return 0;
    }

    public int getContentInsetRight() {
        bud budVar = this.l1;
        if (budVar != null) {
            return budVar.getRight();
        }
        return 0;
    }

    public int getContentInsetStart() {
        bud budVar = this.l1;
        if (budVar != null) {
            return budVar.getStart();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.m1;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.e eVarPeekMenu;
        ActionMenuView actionMenuView = this.a;
        return (actionMenuView == null || (eVarPeekMenu = actionMenuView.peekMenu()) == null || !eVarPeekMenu.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.n1, 0));
    }

    public int getCurrentContentInsetLeft() {
        return vfh.getLayoutDirection(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return vfh.getLayoutDirection(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.m1, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        ensureMenu();
        return this.a.getMenu();
    }

    @fpd({fpd.a.TESTS})
    @l1b
    public View getNavButtonView() {
        return this.d;
    }

    @l1b
    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @l1b
    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.D1;
    }

    @l1b
    public Drawable getOverflowIcon() {
        ensureMenu();
        return this.a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.H;
    }

    @qnf
    public int getPopupTheme() {
        return this.L;
    }

    public CharSequence getSubtitle() {
        return this.q1;
    }

    @fpd({fpd.a.TESTS})
    @l1b
    public final TextView getSubtitleTextView() {
        return this.c;
    }

    public CharSequence getTitle() {
        return this.p1;
    }

    public int getTitleMarginBottom() {
        return this.k1;
    }

    public int getTitleMarginEnd() {
        return this.i1;
    }

    public int getTitleMarginStart() {
        return this.h1;
    }

    public int getTitleMarginTop() {
        return this.j1;
    }

    @fpd({fpd.a.TESTS})
    @l1b
    public final TextView getTitleTextView() {
        return this.b;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public ik3 getWrapper() {
        if (this.C1 == null) {
            this.C1 = new androidx.appcompat.widget.d(this, true);
        }
        return this.C1;
    }

    public boolean hasExpandedActionView() {
        f fVar = this.E1;
        return (fVar == null || fVar.b == null) ? false : true;
    }

    public boolean hideOverflowMenu() {
        ActionMenuView actionMenuView = this.a;
        return actionMenuView != null && actionMenuView.hideOverflowMenu();
    }

    public void inflateMenu(@jba int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    @Override // defpackage.yaa
    @be9
    public void invalidateMenu() {
        Iterator<MenuItem> it = this.z1.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        onCreateMenu();
    }

    public boolean isBackInvokedCallbackEnabled() {
        return this.K1;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public boolean isOverflowMenuShowPending() {
        ActionMenuView actionMenuView = this.a;
        return actionMenuView != null && actionMenuView.isOverflowMenuShowPending();
    }

    public boolean isOverflowMenuShowing() {
        ActionMenuView actionMenuView = this.a;
        return actionMenuView != null && actionMenuView.isOverflowMenuShowing();
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public boolean isTitleTruncated() {
        Layout layout;
        TextView textView = this.b;
        if (textView == null || (layout = textView.getLayout()) == null) {
            return false;
        }
        int lineCount = layout.getLineCount();
        for (int i = 0; i < lineCount; i++) {
            if (layout.getEllipsisCount(i) > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.L1);
        f();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.u1 = false;
        }
        if (!this.u1) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.u1 = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.u1 = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0268  */
    /* JADX WARN: Code duplicated, block: B:102:0x028a  */
    /* JADX WARN: Code duplicated, block: B:104:0x028d  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a1 A[LOOP:0: B:106:0x029f->B:107:0x02a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x02c3 A[LOOP:1: B:109:0x02c1->B:110:0x02c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x02ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:116:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:119:0x02fc A[LOOP:2: B:118:0x02fa->B:119:0x02fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x011c  */
    /* JADX WARN: Code duplicated, block: B:49:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    /* JADX WARN: Code duplicated, block: B:51:0x012f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0133  */
    /* JADX WARN: Code duplicated, block: B:54:0x0136  */
    /* JADX WARN: Code duplicated, block: B:57:0x0146  */
    /* JADX WARN: Code duplicated, block: B:59:0x014e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x0167  */
    /* JADX WARN: Code duplicated, block: B:68:0x016b  */
    /* JADX WARN: Code duplicated, block: B:70:0x017d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0180  */
    /* JADX WARN: Code duplicated, block: B:73:0x018b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0197  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:88:0x021b  */
    /* JADX WARN: Code duplicated, block: B:90:0x021e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0227 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0229  */
    /* JADX WARN: Code duplicated, block: B:95:0x022e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0242  */
    /* JADX WARN: Code duplicated, block: B:99:0x0265  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iLayoutChildLeft;
        int iLayoutChildRight;
        int iMax;
        int iMin;
        boolean zShouldLayout;
        boolean zShouldLayout2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        g gVar;
        g gVar2;
        boolean z2;
        int i5;
        int i6;
        int paddingTop;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iMax2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int size;
        int iLayoutChildLeft2;
        int i19;
        int i20;
        int size2;
        int i21;
        int i22;
        int i23;
        int size3;
        boolean z3 = vfh.getLayoutDirection(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i24 = width - paddingRight;
        int[] iArr = this.x1;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = vfh.getMinimumHeight(this);
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (shouldLayout(this.d)) {
            if (z3) {
                iLayoutChildRight = layoutChildRight(this.d, i24, iArr, iMin2);
                iLayoutChildLeft = paddingLeft;
            } else {
                iLayoutChildLeft = layoutChildLeft(this.d, paddingLeft, iArr, iMin2);
            }
            if (shouldLayout(this.C)) {
                if (z3) {
                    iLayoutChildRight = layoutChildRight(this.C, iLayoutChildRight, iArr, iMin2);
                } else {
                    iLayoutChildLeft = layoutChildLeft(this.C, iLayoutChildLeft, iArr, iMin2);
                }
            }
            if (shouldLayout(this.a)) {
                if (z3) {
                    iLayoutChildLeft = layoutChildLeft(this.a, iLayoutChildLeft, iArr, iMin2);
                } else {
                    iLayoutChildRight = layoutChildRight(this.a, iLayoutChildRight, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iLayoutChildLeft);
            iArr[1] = Math.max(0, currentContentInsetRight - (i24 - iLayoutChildRight));
            iMax = Math.max(iLayoutChildLeft, currentContentInsetLeft);
            iMin = Math.min(iLayoutChildRight, i24 - currentContentInsetRight);
            if (shouldLayout(this.F)) {
                if (z3) {
                    iMin = layoutChildRight(this.F, iMin, iArr, iMin2);
                } else {
                    iMax = layoutChildLeft(this.F, iMax, iArr, iMin2);
                }
            }
            if (shouldLayout(this.e)) {
                if (z3) {
                    iMin = layoutChildRight(this.e, iMin, iArr, iMin2);
                } else {
                    iMax = layoutChildLeft(this.e, iMax, iArr, iMin2);
                }
            }
            zShouldLayout = shouldLayout(this.b);
            zShouldLayout2 = shouldLayout(this.c);
            if (zShouldLayout) {
                g gVar3 = (g) this.b.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) gVar3).topMargin + this.b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zShouldLayout2) {
                g gVar4 = (g) this.c.getLayoutParams();
                measuredHeight += ((ViewGroup.MarginLayoutParams) gVar4).topMargin + this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar4).bottomMargin;
            }
            if (!zShouldLayout || zShouldLayout2) {
                if (zShouldLayout) {
                    textView = this.b;
                } else {
                    textView = this.c;
                }
                if (zShouldLayout2) {
                    textView2 = this.c;
                } else {
                    textView2 = this.b;
                }
                gVar = (g) textView.getLayoutParams();
                gVar2 = (g) textView2.getLayoutParams();
                z2 = (!zShouldLayout && this.b.getMeasuredWidth() > 0) || (zShouldLayout2 && this.c.getMeasuredWidth() > 0);
                i5 = this.o1 & 112;
                i6 = paddingLeft;
                if (i5 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.j1;
                } else if (i5 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i14 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                    i15 = this.j1;
                    if (iMax2 < i14 + i15) {
                        iMax2 = i14 + i15;
                    } else {
                        i16 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                        i17 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                        i18 = this.k1;
                        if (i16 < i17 + i18) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i18) - i16));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.k1) - measuredHeight;
                }
                if (z3) {
                    if (z2) {
                        i11 = this.h1;
                    } else {
                        i11 = 0;
                    }
                    int i25 = i11 - iArr[1];
                    iMin -= Math.max(0, i25);
                    iArr[1] = Math.max(0, -i25);
                    if (zShouldLayout) {
                        g gVar5 = (g) this.b.getLayoutParams();
                        int measuredWidth = iMin - this.b.getMeasuredWidth();
                        int measuredHeight2 = this.b.getMeasuredHeight() + paddingTop;
                        this.b.layout(measuredWidth, paddingTop, iMin, measuredHeight2);
                        i12 = measuredWidth - this.i1;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) gVar5).bottomMargin;
                    } else {
                        i12 = iMin;
                    }
                    if (zShouldLayout2) {
                        int i26 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.c.getLayoutParams())).topMargin;
                        this.c.layout(iMin - this.c.getMeasuredWidth(), i26, iMin, this.c.getMeasuredHeight() + i26);
                        i13 = iMin - this.i1;
                    } else {
                        i13 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i12, i13);
                    }
                    iMax = iMax;
                } else {
                    if (z2) {
                        i7 = this.h1;
                    } else {
                        i7 = 0;
                    }
                    i8 = 0;
                    int i27 = i7 - iArr[0];
                    iMax += Math.max(0, i27);
                    iArr[0] = Math.max(0, -i27);
                    if (zShouldLayout) {
                        g gVar6 = (g) this.b.getLayoutParams();
                        int measuredWidth2 = this.b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.b.getMeasuredHeight() + paddingTop;
                        this.b.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                        i9 = measuredWidth2 + this.i1;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) gVar6).bottomMargin;
                    } else {
                        i9 = iMax;
                    }
                    if (zShouldLayout2) {
                        int i28 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.c.getLayoutParams())).topMargin;
                        int measuredWidth3 = this.c.getMeasuredWidth() + iMax;
                        this.c.layout(iMax, i28, measuredWidth3, this.c.getMeasuredHeight() + i28);
                        i10 = measuredWidth3 + this.i1;
                    } else {
                        i10 = iMax;
                    }
                    if (z2) {
                        iMax = Math.max(i9, i10);
                    }
                }
                addCustomViewsWithGravity(this.v1, 3);
                size = this.v1.size();
                iLayoutChildLeft2 = iMax;
                for (i19 = i8; i19 < size; i19++) {
                    iLayoutChildLeft2 = layoutChildLeft(this.v1.get(i19), iLayoutChildLeft2, iArr, iMin2);
                }
                i20 = iMin2;
                addCustomViewsWithGravity(this.v1, 5);
                size2 = this.v1.size();
                for (i21 = i8; i21 < size2; i21++) {
                    iMin = layoutChildRight(this.v1.get(i21), iMin, iArr, i20);
                }
                addCustomViewsWithGravity(this.v1, 1);
                int viewListMeasuredWidth = getViewListMeasuredWidth(this.v1, iArr);
                i22 = (i6 + (((width - i6) - paddingRight) / 2)) - (viewListMeasuredWidth / 2);
                i23 = viewListMeasuredWidth + i22;
                if (i22 >= iLayoutChildLeft2) {
                    if (i23 > iMin) {
                        iLayoutChildLeft2 = i22 - (i23 - iMin);
                    } else {
                        iLayoutChildLeft2 = i22;
                    }
                }
                size3 = this.v1.size();
                while (i8 < size3) {
                    iLayoutChildLeft2 = layoutChildLeft(this.v1.get(i8), iLayoutChildLeft2, iArr, i20);
                    i8++;
                }
                this.v1.clear();
            }
            i6 = paddingLeft;
            iMin2 = iMin2;
            i8 = 0;
            addCustomViewsWithGravity(this.v1, 3);
            size = this.v1.size();
            iLayoutChildLeft2 = iMax;
            while (i19 < size) {
                iLayoutChildLeft2 = layoutChildLeft(this.v1.get(i19), iLayoutChildLeft2, iArr, iMin2);
            }
            i20 = iMin2;
            addCustomViewsWithGravity(this.v1, 5);
            size2 = this.v1.size();
            while (i21 < size2) {
                iMin = layoutChildRight(this.v1.get(i21), iMin, iArr, i20);
            }
            addCustomViewsWithGravity(this.v1, 1);
            int viewListMeasuredWidth2 = getViewListMeasuredWidth(this.v1, iArr);
            i22 = (i6 + (((width - i6) - paddingRight) / 2)) - (viewListMeasuredWidth2 / 2);
            i23 = viewListMeasuredWidth2 + i22;
            if (i22 >= iLayoutChildLeft2) {
                if (i23 > iMin) {
                    iLayoutChildLeft2 = i22 - (i23 - iMin);
                } else {
                    iLayoutChildLeft2 = i22;
                }
            }
            size3 = this.v1.size();
            while (i8 < size3) {
                iLayoutChildLeft2 = layoutChildLeft(this.v1.get(i8), iLayoutChildLeft2, iArr, i20);
                i8++;
            }
            this.v1.clear();
        }
        iLayoutChildLeft = paddingLeft;
        iLayoutChildRight = i24;
        if (shouldLayout(this.C)) {
            if (z3) {
                iLayoutChildRight = layoutChildRight(this.C, iLayoutChildRight, iArr, iMin2);
            } else {
                iLayoutChildLeft = layoutChildLeft(this.C, iLayoutChildLeft, iArr, iMin2);
            }
        }
        if (shouldLayout(this.a)) {
            if (z3) {
                iLayoutChildLeft = layoutChildLeft(this.a, iLayoutChildLeft, iArr, iMin2);
            } else {
                iLayoutChildRight = layoutChildRight(this.a, iLayoutChildRight, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iLayoutChildLeft);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i24 - iLayoutChildRight));
        iMax = Math.max(iLayoutChildLeft, currentContentInsetLeft2);
        iMin = Math.min(iLayoutChildRight, i24 - currentContentInsetRight2);
        if (shouldLayout(this.F)) {
            if (z3) {
                iMin = layoutChildRight(this.F, iMin, iArr, iMin2);
            } else {
                iMax = layoutChildLeft(this.F, iMax, iArr, iMin2);
            }
        }
        if (shouldLayout(this.e)) {
            if (z3) {
                iMin = layoutChildRight(this.e, iMin, iArr, iMin2);
            } else {
                iMax = layoutChildLeft(this.e, iMax, iArr, iMin2);
            }
        }
        zShouldLayout = shouldLayout(this.b);
        zShouldLayout2 = shouldLayout(this.c);
        if (zShouldLayout) {
            g gVar7 = (g) this.b.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) gVar7).topMargin + this.b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar7).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zShouldLayout2) {
            g gVar8 = (g) this.c.getLayoutParams();
            measuredHeight += ((ViewGroup.MarginLayoutParams) gVar8).topMargin + this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar8).bottomMargin;
        }
        if (zShouldLayout) {
            if (zShouldLayout) {
                textView = this.b;
            } else {
                textView = this.c;
            }
            if (zShouldLayout2) {
                textView2 = this.c;
            } else {
                textView2 = this.b;
            }
            gVar = (g) textView.getLayoutParams();
            gVar2 = (g) textView2.getLayoutParams();
            if (zShouldLayout) {
            }
            i5 = this.o1 & 112;
            i6 = paddingLeft;
            if (i5 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.j1;
            } else if (i5 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                i15 = this.j1;
                if (iMax2 < i14 + i15) {
                    iMax2 = i14 + i15;
                } else {
                    i16 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i17 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i18 = this.k1;
                    if (i16 < i17 + i18) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i18) - i16));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.k1) - measuredHeight;
            }
            if (z3) {
                if (z2) {
                    i11 = this.h1;
                } else {
                    i11 = 0;
                }
                int i29 = i11 - iArr[1];
                iMin -= Math.max(0, i29);
                iArr[1] = Math.max(0, -i29);
                if (zShouldLayout) {
                    g gVar9 = (g) this.b.getLayoutParams();
                    int measuredWidth4 = iMin - this.b.getMeasuredWidth();
                    int measuredHeight4 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(measuredWidth4, paddingTop, iMin, measuredHeight4);
                    i12 = measuredWidth4 - this.i1;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) gVar9).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zShouldLayout2) {
                    int i210 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.c.getLayoutParams())).topMargin;
                    this.c.layout(iMin - this.c.getMeasuredWidth(), i210, iMin, this.c.getMeasuredHeight() + i210);
                    i13 = iMin - this.i1;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = iMax;
                i8 = 0;
            } else {
                if (z2) {
                    i7 = this.h1;
                } else {
                    i7 = 0;
                }
                i8 = 0;
                int i211 = i7 - iArr[0];
                iMax += Math.max(0, i211);
                iArr[0] = Math.max(0, -i211);
                if (zShouldLayout) {
                    g gVar10 = (g) this.b.getLayoutParams();
                    int measuredWidth5 = this.b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(iMax, paddingTop, measuredWidth5, measuredHeight5);
                    i9 = measuredWidth5 + this.i1;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) gVar10).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zShouldLayout2) {
                    int i212 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.c.getLayoutParams())).topMargin;
                    int measuredWidth6 = this.c.getMeasuredWidth() + iMax;
                    this.c.layout(iMax, i212, measuredWidth6, this.c.getMeasuredHeight() + i212);
                    i10 = measuredWidth6 + this.i1;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        } else {
            if (zShouldLayout) {
                textView = this.b;
            } else {
                textView = this.c;
            }
            if (zShouldLayout2) {
                textView2 = this.c;
            } else {
                textView2 = this.b;
            }
            gVar = (g) textView.getLayoutParams();
            gVar2 = (g) textView2.getLayoutParams();
            if (zShouldLayout) {
            }
            i5 = this.o1 & 112;
            i6 = paddingLeft;
            if (i5 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.j1;
            } else if (i5 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                i15 = this.j1;
                if (iMax2 < i14 + i15) {
                    iMax2 = i14 + i15;
                } else {
                    i16 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i17 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i18 = this.k1;
                    if (i16 < i17 + i18) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i18) - i16));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.k1) - measuredHeight;
            }
            if (z3) {
                if (z2) {
                    i11 = this.h1;
                } else {
                    i11 = 0;
                }
                int i213 = i11 - iArr[1];
                iMin -= Math.max(0, i213);
                iArr[1] = Math.max(0, -i213);
                if (zShouldLayout) {
                    g gVar11 = (g) this.b.getLayoutParams();
                    int measuredWidth7 = iMin - this.b.getMeasuredWidth();
                    int measuredHeight6 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(measuredWidth7, paddingTop, iMin, measuredHeight6);
                    i12 = measuredWidth7 - this.i1;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) gVar11).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zShouldLayout2) {
                    int i214 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.c.getLayoutParams())).topMargin;
                    this.c.layout(iMin - this.c.getMeasuredWidth(), i214, iMin, this.c.getMeasuredHeight() + i214);
                    i13 = iMin - this.i1;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = iMax;
                i8 = 0;
            } else {
                if (z2) {
                    i7 = this.h1;
                } else {
                    i7 = 0;
                }
                i8 = 0;
                int i215 = i7 - iArr[0];
                iMax += Math.max(0, i215);
                iArr[0] = Math.max(0, -i215);
                if (zShouldLayout) {
                    g gVar12 = (g) this.b.getLayoutParams();
                    int measuredWidth8 = this.b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(iMax, paddingTop, measuredWidth8, measuredHeight7);
                    i9 = measuredWidth8 + this.i1;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) gVar12).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zShouldLayout2) {
                    int i216 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.c.getLayoutParams())).topMargin;
                    int measuredWidth9 = this.c.getMeasuredWidth() + iMax;
                    this.c.layout(iMax, i216, measuredWidth9, this.c.getMeasuredHeight() + i216);
                    i10 = measuredWidth9 + this.i1;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        }
        addCustomViewsWithGravity(this.v1, 3);
        size = this.v1.size();
        iLayoutChildLeft2 = iMax;
        while (i19 < size) {
            iLayoutChildLeft2 = layoutChildLeft(this.v1.get(i19), iLayoutChildLeft2, iArr, iMin2);
        }
        i20 = iMin2;
        addCustomViewsWithGravity(this.v1, 5);
        size2 = this.v1.size();
        while (i21 < size2) {
            iMin = layoutChildRight(this.v1.get(i21), iMin, iArr, i20);
        }
        addCustomViewsWithGravity(this.v1, 1);
        int viewListMeasuredWidth3 = getViewListMeasuredWidth(this.v1, iArr);
        i22 = (i6 + (((width - i6) - paddingRight) / 2)) - (viewListMeasuredWidth3 / 2);
        i23 = viewListMeasuredWidth3 + i22;
        if (i22 >= iLayoutChildLeft2) {
            if (i23 > iMin) {
                iLayoutChildLeft2 = i22 - (i23 - iMin);
            } else {
                iLayoutChildLeft2 = i22;
            }
        }
        size3 = this.v1.size();
        while (i8 < size3) {
            iLayoutChildLeft2 = layoutChildLeft(this.v1.get(i8), iLayoutChildLeft2, iArr, i20);
            i8++;
        }
        this.v1.clear();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int measuredHeight;
        int iCombineMeasuredStates2;
        int iMax2;
        int[] iArr = this.x1;
        boolean zIsLayoutRtl = mjh.isLayoutRtl(this);
        int i3 = !zIsLayoutRtl ? 1 : 0;
        if (shouldLayout(this.d)) {
            measureChildConstrained(this.d, i, 0, i2, 0, this.g1);
            measuredWidth = this.d.getMeasuredWidth() + getHorizontalMargins(this.d);
            iMax = Math.max(0, this.d.getMeasuredHeight() + getVerticalMargins(this.d));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.d.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (shouldLayout(this.C)) {
            measureChildConstrained(this.C, i, 0, i2, 0, this.g1);
            measuredWidth = this.C.getMeasuredWidth() + getHorizontalMargins(this.C);
            iMax = Math.max(iMax, this.C.getMeasuredHeight() + getVerticalMargins(this.C));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.C.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr[zIsLayoutRtl ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (shouldLayout(this.a)) {
            measureChildConstrained(this.a, i, iMax3, i2, 0, this.g1);
            measuredWidth2 = this.a.getMeasuredWidth() + getHorizontalMargins(this.a);
            iMax = Math.max(iMax, this.a.getMeasuredHeight() + getVerticalMargins(this.a));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.a.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr[i3] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (shouldLayout(this.F)) {
            iMax4 += measureChildCollapseMargins(this.F, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, this.F.getMeasuredHeight() + getVerticalMargins(this.F));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.F.getMeasuredState());
        }
        if (shouldLayout(this.e)) {
            iMax4 += measureChildCollapseMargins(this.e, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, this.e.getMeasuredHeight() + getVerticalMargins(this.e));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (((g) childAt.getLayoutParams()).b == 0 && shouldLayout(childAt)) {
                iMax4 += measureChildCollapseMargins(childAt, i, iMax4, i2, 0, iArr);
                iMax = Math.max(iMax, childAt.getMeasuredHeight() + getVerticalMargins(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i5 = this.j1 + this.k1;
        int i6 = this.h1 + this.i1;
        if (shouldLayout(this.b)) {
            measureChildCollapseMargins(this.b, i, iMax4 + i6, i2, i5, iArr);
            int measuredWidth3 = this.b.getMeasuredWidth() + getHorizontalMargins(this.b);
            measuredHeight = this.b.getMeasuredHeight() + getVerticalMargins(this.b);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.b.getMeasuredState());
            iMax2 = measuredWidth3;
        } else {
            measuredHeight = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (shouldLayout(this.c)) {
            iMax2 = Math.max(iMax2, measureChildCollapseMargins(this.c, i, iMax4 + i6, i2, measuredHeight + i5, iArr));
            measuredHeight += this.c.getMeasuredHeight() + getVerticalMargins(this.c);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.c.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax4 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2), shouldCollapse() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        ActionMenuView actionMenuView = this.a;
        androidx.appcompat.view.menu.e eVarPeekMenu = actionMenuView != null ? actionMenuView.peekMenu() : null;
        int i = savedState.a;
        if (i != 0 && this.E1 != null && eVarPeekMenu != null && (menuItemFindItem = eVarPeekMenu.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (savedState.b) {
            postShowOverflowMenu();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        ensureContentInsets();
        this.l1.setDirection(i == 1);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.h hVar;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        f fVar = this.E1;
        if (fVar != null && (hVar = fVar.b) != null) {
            savedState.a = hVar.getItemId();
        }
        savedState.b = isOverflowMenuShowing();
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.t1 = false;
        }
        if (!this.t1) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.t1 = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.t1 = false;
        }
        return true;
    }

    @Override // defpackage.yaa
    @be9
    public void removeMenuProvider(@kya iba ibaVar) {
        this.y1.removeMenuProvider(ibaVar);
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.K1 != z) {
            this.K1 = z;
            f();
        }
    }

    public void setCollapseContentDescription(@tkf int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(@ui4 int i) {
        setCollapseIcon(r20.getDrawable(getContext(), i));
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setCollapsible(boolean z) {
        this.H1 = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.n1) {
            this.n1 = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.m1) {
            this.m1 = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetsAbsolute(int i, int i2) {
        ensureContentInsets();
        this.l1.setAbsolute(i, i2);
    }

    public void setContentInsetsRelative(int i, int i2) {
        ensureContentInsets();
        this.l1.setRelative(i, i2);
    }

    public void setLogo(@ui4 int i) {
        setLogo(r20.getDrawable(getContext(), i));
    }

    public void setLogoDescription(@tkf int i) {
        setLogoDescription(getContext().getText(i));
    }

    @fpd({fpd.a.LIBRARY})
    public void setMenu(androidx.appcompat.view.menu.e eVar, ActionMenuPresenter actionMenuPresenter) {
        if (eVar == null && this.a == null) {
            return;
        }
        ensureMenuView();
        androidx.appcompat.view.menu.e eVarPeekMenu = this.a.peekMenu();
        if (eVarPeekMenu == eVar) {
            return;
        }
        if (eVarPeekMenu != null) {
            eVarPeekMenu.removeMenuPresenter(this.D1);
            eVarPeekMenu.removeMenuPresenter(this.E1);
        }
        if (this.E1 == null) {
            this.E1 = new f();
        }
        actionMenuPresenter.setExpandedActionViewsExclusive(true);
        if (eVar != null) {
            eVar.addMenuPresenter(actionMenuPresenter, this.H);
            eVar.addMenuPresenter(this.E1, this.H);
        } else {
            actionMenuPresenter.initForMenu(this.H, null);
            this.E1.initForMenu(this.H, null);
            actionMenuPresenter.updateMenuView(true);
            this.E1.updateMenuView(true);
        }
        this.a.setPopupTheme(this.L);
        this.a.setPresenter(actionMenuPresenter);
        this.D1 = actionMenuPresenter;
        f();
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setMenuCallbacks(j.a aVar, androidx.appcompat.view.menu.e.a aVar2) {
        this.F1 = aVar;
        this.G1 = aVar2;
        ActionMenuView actionMenuView = this.a;
        if (actionMenuView != null) {
            actionMenuView.setMenuCallbacks(aVar, aVar2);
        }
    }

    public void setNavigationContentDescription(@tkf int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(@ui4 int i) {
        setNavigationIcon(r20.getDrawable(getContext(), i));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        ensureNavButtonView();
        this.d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
        this.A1 = hVar;
    }

    public void setOverflowIcon(@l1b Drawable drawable) {
        ensureMenu();
        this.a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(@qnf int i) {
        if (this.L != i) {
            this.L = i;
            if (i == 0) {
                this.H = getContext();
            } else {
                this.H = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(@tkf int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextAppearance(Context context, @qnf int i) {
        this.N = i;
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    public void setSubtitleTextColor(@m92 int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(@tkf int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleMargin(int i, int i2, int i3, int i4) {
        this.h1 = i;
        this.j1 = i2;
        this.i1 = i3;
        this.k1 = i4;
        requestLayout();
    }

    public void setTitleMarginBottom(int i) {
        this.k1 = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.i1 = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.h1 = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.j1 = i;
        requestLayout();
    }

    public void setTitleTextAppearance(Context context, @qnf int i) {
        this.M = i;
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    public void setTitleTextColor(@m92 int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public boolean showOverflowMenu() {
        ActionMenuView actionMenuView = this.a;
        return actionMenuView != null && actionMenuView.showOverflowMenu();
    }

    public static class g extends androidx.appcompat.app.a.b {
        public static final int c = 0;
        public static final int d = 1;
        public static final int e = 2;
        public int b;

        public g(@kya Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.b = 0;
        }

        public void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(int i, int i2) {
            super(i, i2);
            this.b = 0;
            this.a = 8388627;
        }

        public g(int i, int i2, int i3) {
            super(i, i2);
            this.b = 0;
            this.a = i3;
        }

        public g(int i) {
            this(-2, -1, i);
        }

        public g(g gVar) {
            super((androidx.appcompat.app.a.b) gVar);
            this.b = 0;
            this.b = gVar.b;
        }

        public g(androidx.appcompat.app.a.b bVar) {
            super(bVar);
            this.b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.b = 0;
            a(marginLayoutParams);
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.b = 0;
        }
    }

    public Toolbar(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    @Override // defpackage.yaa
    @be9
    public void addMenuProvider(@kya iba ibaVar, @kya js8 js8Var) {
        this.y1.addMenuProvider(ibaVar, js8Var);
    }

    public void setCollapseContentDescription(@l1b CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            b();
        }
        ImageButton imageButton = this.C;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(@l1b Drawable drawable) {
        if (drawable != null) {
            b();
            this.C.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.C;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            ensureLogoView();
            if (!isChildOrHidden(this.e)) {
                addSystemView(this.e, true);
            }
        } else {
            ImageView imageView = this.e;
            if (imageView != null && isChildOrHidden(imageView)) {
                removeView(this.e);
                this.w1.remove(this.e);
            }
        }
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            ensureLogoView();
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(@l1b CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            ensureNavButtonView();
        }
        ImageButton imageButton = this.d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            veg.setTooltipText(this.d, charSequence);
        }
    }

    public void setNavigationIcon(@l1b Drawable drawable) {
        if (drawable != null) {
            ensureNavButtonView();
            if (!isChildOrHidden(this.d)) {
                addSystemView(this.d, true);
            }
        } else {
            ImageButton imageButton = this.d;
            if (imageButton != null && isChildOrHidden(imageButton)) {
                removeView(this.d);
                this.w1.remove(this.d);
            }
        }
        ImageButton imageButton2 = this.d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.c;
            if (textView != null && isChildOrHidden(textView)) {
                removeView(this.c);
                this.w1.remove(this.c);
            }
        } else {
            if (this.c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.N;
                if (i != 0) {
                    this.c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.s1;
                if (colorStateList != null) {
                    this.c.setTextColor(colorStateList);
                }
            }
            if (!isChildOrHidden(this.c)) {
                addSystemView(this.c, true);
            }
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.q1 = charSequence;
    }

    public void setSubtitleTextColor(@kya ColorStateList colorStateList) {
        this.s1 = colorStateList;
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.b;
            if (textView != null && isChildOrHidden(textView)) {
                removeView(this.b);
                this.w1.remove(this.b);
            }
        } else {
            if (this.b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.b = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.b.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.M;
                if (i != 0) {
                    this.b.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.r1;
                if (colorStateList != null) {
                    this.b.setTextColor(colorStateList);
                }
            }
            if (!isChildOrHidden(this.b)) {
                addSystemView(this.b, true);
            }
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.p1 = charSequence;
    }

    public void setTitleTextColor(@kya ColorStateList colorStateList) {
        this.r1 = colorStateList;
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public Toolbar(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o1 = 8388627;
        this.v1 = new ArrayList<>();
        this.w1 = new ArrayList<>();
        this.x1 = new int[2];
        this.y1 = new bba(new Runnable() { // from class: neg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.invalidateMenu();
            }
        });
        this.z1 = new ArrayList<>();
        this.B1 = new a();
        this.L1 = new b();
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(getContext(), attributeSet, R.styleable.Toolbar, i, 0);
        vfh.saveAttributeDataForStyleable(this, context, R.styleable.Toolbar, attributeSet, fdgVarObtainStyledAttributes.getWrappedTypeArray(), i, 0);
        this.M = fdgVarObtainStyledAttributes.getResourceId(R.styleable.Toolbar_titleTextAppearance, 0);
        this.N = fdgVarObtainStyledAttributes.getResourceId(R.styleable.Toolbar_subtitleTextAppearance, 0);
        this.o1 = fdgVarObtainStyledAttributes.getInteger(R.styleable.Toolbar_android_gravity, this.o1);
        this.Q = fdgVarObtainStyledAttributes.getInteger(R.styleable.Toolbar_buttonGravity, 48);
        int dimensionPixelOffset = fdgVarObtainStyledAttributes.getDimensionPixelOffset(R.styleable.Toolbar_titleMargin, 0);
        dimensionPixelOffset = fdgVarObtainStyledAttributes.hasValue(R.styleable.Toolbar_titleMargins) ? fdgVarObtainStyledAttributes.getDimensionPixelOffset(R.styleable.Toolbar_titleMargins, dimensionPixelOffset) : dimensionPixelOffset;
        this.k1 = dimensionPixelOffset;
        this.j1 = dimensionPixelOffset;
        this.i1 = dimensionPixelOffset;
        this.h1 = dimensionPixelOffset;
        int dimensionPixelOffset2 = fdgVarObtainStyledAttributes.getDimensionPixelOffset(R.styleable.Toolbar_titleMarginStart, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.h1 = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = fdgVarObtainStyledAttributes.getDimensionPixelOffset(R.styleable.Toolbar_titleMarginEnd, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.i1 = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = fdgVarObtainStyledAttributes.getDimensionPixelOffset(R.styleable.Toolbar_titleMarginTop, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.j1 = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = fdgVarObtainStyledAttributes.getDimensionPixelOffset(R.styleable.Toolbar_titleMarginBottom, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.k1 = dimensionPixelOffset5;
        }
        this.g1 = fdgVarObtainStyledAttributes.getDimensionPixelSize(R.styleable.Toolbar_maxButtonHeight, -1);
        int dimensionPixelOffset6 = fdgVarObtainStyledAttributes.getDimensionPixelOffset(R.styleable.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = fdgVarObtainStyledAttributes.getDimensionPixelOffset(R.styleable.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int dimensionPixelSize = fdgVarObtainStyledAttributes.getDimensionPixelSize(R.styleable.Toolbar_contentInsetLeft, 0);
        int dimensionPixelSize2 = fdgVarObtainStyledAttributes.getDimensionPixelSize(R.styleable.Toolbar_contentInsetRight, 0);
        ensureContentInsets();
        this.l1.setAbsolute(dimensionPixelSize, dimensionPixelSize2);
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            this.l1.setRelative(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.m1 = fdgVarObtainStyledAttributes.getDimensionPixelOffset(R.styleable.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.n1 = fdgVarObtainStyledAttributes.getDimensionPixelOffset(R.styleable.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.f = fdgVarObtainStyledAttributes.getDrawable(R.styleable.Toolbar_collapseIcon);
        this.m = fdgVarObtainStyledAttributes.getText(R.styleable.Toolbar_collapseContentDescription);
        CharSequence text = fdgVarObtainStyledAttributes.getText(R.styleable.Toolbar_title);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = fdgVarObtainStyledAttributes.getText(R.styleable.Toolbar_subtitle);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.H = getContext();
        setPopupTheme(fdgVarObtainStyledAttributes.getResourceId(R.styleable.Toolbar_popupTheme, 0));
        Drawable drawable = fdgVarObtainStyledAttributes.getDrawable(R.styleable.Toolbar_navigationIcon);
        if (drawable != null) {
            setNavigationIcon(drawable);
        }
        CharSequence text3 = fdgVarObtainStyledAttributes.getText(R.styleable.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawable2 = fdgVarObtainStyledAttributes.getDrawable(R.styleable.Toolbar_logo);
        if (drawable2 != null) {
            setLogo(drawable2);
        }
        CharSequence text4 = fdgVarObtainStyledAttributes.getText(R.styleable.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (fdgVarObtainStyledAttributes.hasValue(R.styleable.Toolbar_titleTextColor)) {
            setTitleTextColor(fdgVarObtainStyledAttributes.getColorStateList(R.styleable.Toolbar_titleTextColor));
        }
        if (fdgVarObtainStyledAttributes.hasValue(R.styleable.Toolbar_subtitleTextColor)) {
            setSubtitleTextColor(fdgVarObtainStyledAttributes.getColorStateList(R.styleable.Toolbar_subtitleTextColor));
        }
        if (fdgVarObtainStyledAttributes.hasValue(R.styleable.Toolbar_menu)) {
            inflateMenu(fdgVarObtainStyledAttributes.getResourceId(R.styleable.Toolbar_menu, 0));
        }
        fdgVarObtainStyledAttributes.recycle();
    }

    @Override // defpackage.yaa
    @be9
    @nrf({"LambdaLast"})
    public void addMenuProvider(@kya iba ibaVar, @kya js8 js8Var, @kya androidx.lifecycle.j.b bVar) {
        this.y1.addMenuProvider(ibaVar, js8Var, bVar);
    }

    @Override // android.view.ViewGroup
    public g generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }
}
