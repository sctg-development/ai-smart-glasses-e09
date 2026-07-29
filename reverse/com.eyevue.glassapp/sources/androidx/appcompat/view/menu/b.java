package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.widget.MenuPopupWindow;
import defpackage.dba;
import defpackage.hba;
import defpackage.kya;
import defpackage.l1b;
import defpackage.py6;
import defpackage.qb0;
import defpackage.qnf;
import defpackage.vfh;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b extends hba implements j, View.OnKeyListener, PopupWindow.OnDismissListener {
    public static final int q1 = R.layout.abc_cascading_menu_item_layout;
    public static final int r1 = 0;
    public static final int s1 = 1;
    public static final int t1 = 200;
    public View X;
    public View Y;
    public final Context b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public boolean g1;
    public boolean h1;
    public int i1;
    public int j1;
    public boolean l1;
    public final Handler m;
    public j.a m1;
    public ViewTreeObserver n1;
    public PopupWindow.OnDismissListener o1;
    public boolean p1;
    public final List<androidx.appcompat.view.menu.e> C = new ArrayList();
    public final List<d> F = new ArrayList();
    public final ViewTreeObserver.OnGlobalLayoutListener H = new a();
    public final View.OnAttachStateChangeListener L = new ViewOnAttachStateChangeListenerC0020b();
    public final dba M = new c();
    public int N = 0;
    public int Q = 0;
    public boolean k1 = false;
    public int Z = getInitialMenuPosition();

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!b.this.isShowing() || b.this.F.size() <= 0 || b.this.F.get(0).a.isModal()) {
                return;
            }
            View view = b.this.Y;
            if (view == null || !view.isShown()) {
                b.this.dismiss();
                return;
            }
            Iterator<d> it = b.this.F.iterator();
            while (it.hasNext()) {
                it.next().a.show();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    public class ViewOnAttachStateChangeListenerC0020b implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC0020b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = b.this.n1;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    b.this.n1 = view.getViewTreeObserver();
                }
                b bVar = b.this;
                bVar.n1.removeGlobalOnLayoutListener(bVar.H);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public class c implements dba {

        public class a implements Runnable {
            public final /* synthetic */ d a;
            public final /* synthetic */ MenuItem b;
            public final /* synthetic */ androidx.appcompat.view.menu.e c;

            public a(d dVar, MenuItem menuItem, androidx.appcompat.view.menu.e eVar) {
                this.a = dVar;
                this.b = menuItem;
                this.c = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.a;
                if (dVar != null) {
                    b.this.p1 = true;
                    dVar.b.close(false);
                    b.this.p1 = false;
                }
                if (this.b.isEnabled() && this.b.hasSubMenu()) {
                    this.c.performItemAction(this.b, 4);
                }
            }
        }

        public c() {
        }

        @Override // defpackage.dba
        public void onItemHoverEnter(@kya androidx.appcompat.view.menu.e eVar, @kya MenuItem menuItem) {
            b.this.m.removeCallbacksAndMessages(null);
            int size = b.this.F.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (eVar == b.this.F.get(i).b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            b.this.m.postAtTime(new a(i2 < b.this.F.size() ? b.this.F.get(i2) : null, menuItem, eVar), eVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // defpackage.dba
        public void onItemHoverExit(@kya androidx.appcompat.view.menu.e eVar, @kya MenuItem menuItem) {
            b.this.m.removeCallbacksAndMessages(eVar);
        }
    }

    public static class d {
        public final MenuPopupWindow a;
        public final androidx.appcompat.view.menu.e b;
        public final int c;

        public d(@kya MenuPopupWindow menuPopupWindow, @kya androidx.appcompat.view.menu.e eVar, int i) {
            this.a = menuPopupWindow;
            this.b = eVar;
            this.c = i;
        }

        public ListView getListView() {
            return this.a.getListView();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    public b(@kya Context context, @kya View view, @qb0 int i, @qnf int i2, boolean z) {
        this.b = context;
        this.X = view;
        this.d = i;
        this.e = i2;
        this.f = z;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.m = new Handler();
    }

    private MenuPopupWindow createPopupWindow() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.b, null, this.d, this.e);
        menuPopupWindow.setHoverListener(this.M);
        menuPopupWindow.setOnItemClickListener(this);
        menuPopupWindow.setOnDismissListener(this);
        menuPopupWindow.setAnchorView(this.X);
        menuPopupWindow.setDropDownGravity(this.Q);
        menuPopupWindow.setModal(true);
        menuPopupWindow.setInputMethodMode(2);
        return menuPopupWindow;
    }

    private int findIndexOfAddedMenu(@kya androidx.appcompat.view.menu.e eVar) {
        int size = this.F.size();
        for (int i = 0; i < size; i++) {
            if (eVar == this.F.get(i).b) {
                return i;
            }
        }
        return -1;
    }

    private MenuItem findMenuItemForSubmenu(@kya androidx.appcompat.view.menu.e eVar, @kya androidx.appcompat.view.menu.e eVar2) {
        int size = eVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = eVar.getItem(i);
            if (item.hasSubMenu() && eVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    @l1b
    private View findParentViewForSubmenu(@kya d dVar, @kya androidx.appcompat.view.menu.e eVar) {
        androidx.appcompat.view.menu.d dVar2;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemFindMenuItemForSubmenu = findMenuItemForSubmenu(dVar.b, eVar);
        if (menuItemFindMenuItemForSubmenu == null) {
            return null;
        }
        ListView listView = dVar.getListView();
        ListAdapter adapter = listView.getAdapter();
        int i = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            dVar2 = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
        } else {
            dVar2 = (androidx.appcompat.view.menu.d) adapter;
            headersCount = 0;
        }
        int count = dVar2.getCount();
        while (true) {
            if (i >= count) {
                i = -1;
                break;
            }
            if (menuItemFindMenuItemForSubmenu == dVar2.getItem(i)) {
                break;
            }
            i++;
        }
        if (i != -1 && (firstVisiblePosition = (i + headersCount) - listView.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listView.getChildCount()) {
            return listView.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int getInitialMenuPosition() {
        return vfh.getLayoutDirection(this.X) == 1 ? 0 : 1;
    }

    private int getNextMenuPosition(int i) {
        List<d> list = this.F;
        ListView listView = list.get(list.size() - 1).getListView();
        int[] iArr = new int[2];
        listView.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.Y.getWindowVisibleDisplayFrame(rect);
        if (this.Z == 1) {
            return (iArr[0] + listView.getWidth()) + i > rect.right ? 0 : 1;
        }
        return iArr[0] - i < 0 ? 1 : 0;
    }

    private void showMenu(@kya androidx.appcompat.view.menu.e eVar) {
        d dVar;
        View viewFindParentViewForSubmenu;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.b);
        androidx.appcompat.view.menu.d dVar2 = new androidx.appcompat.view.menu.d(eVar, layoutInflaterFrom, this.f, q1);
        if (!isShowing() && this.k1) {
            dVar2.setForceShowIcon(true);
        } else if (isShowing()) {
            dVar2.setForceShowIcon(hba.c(eVar));
        }
        int iB = hba.b(dVar2, null, this.b, this.c);
        MenuPopupWindow menuPopupWindowCreatePopupWindow = createPopupWindow();
        menuPopupWindowCreatePopupWindow.setAdapter(dVar2);
        menuPopupWindowCreatePopupWindow.setContentWidth(iB);
        menuPopupWindowCreatePopupWindow.setDropDownGravity(this.Q);
        if (this.F.size() > 0) {
            List<d> list = this.F;
            dVar = list.get(list.size() - 1);
            viewFindParentViewForSubmenu = findParentViewForSubmenu(dVar, eVar);
        } else {
            dVar = null;
            viewFindParentViewForSubmenu = null;
        }
        if (viewFindParentViewForSubmenu != null) {
            menuPopupWindowCreatePopupWindow.setTouchModal(false);
            menuPopupWindowCreatePopupWindow.setEnterTransition(null);
            int nextMenuPosition = getNextMenuPosition(iB);
            boolean z = nextMenuPosition == 1;
            this.Z = nextMenuPosition;
            menuPopupWindowCreatePopupWindow.setAnchorView(viewFindParentViewForSubmenu);
            if ((this.Q & 5) != 5) {
                iB = z ? viewFindParentViewForSubmenu.getWidth() : 0 - iB;
            } else if (!z) {
                iB = 0 - viewFindParentViewForSubmenu.getWidth();
            }
            menuPopupWindowCreatePopupWindow.setHorizontalOffset(iB);
            menuPopupWindowCreatePopupWindow.setOverlapAnchor(true);
            menuPopupWindowCreatePopupWindow.setVerticalOffset(0);
        } else {
            if (this.g1) {
                menuPopupWindowCreatePopupWindow.setHorizontalOffset(this.i1);
            }
            if (this.h1) {
                menuPopupWindowCreatePopupWindow.setVerticalOffset(this.j1);
            }
            menuPopupWindowCreatePopupWindow.setEpicenterBounds(getEpicenterBounds());
        }
        this.F.add(new d(menuPopupWindowCreatePopupWindow, eVar, this.Z));
        menuPopupWindowCreatePopupWindow.show();
        ListView listView = menuPopupWindowCreatePopupWindow.getListView();
        listView.setOnKeyListener(this);
        if (dVar == null && this.l1 && eVar.getHeaderTitle() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) listView, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(eVar.getHeaderTitle());
            listView.addHeaderView(frameLayout, null, false);
            menuPopupWindowCreatePopupWindow.show();
        }
    }

    @Override // defpackage.hba
    public boolean a() {
        return false;
    }

    @Override // defpackage.hba
    public void addMenu(androidx.appcompat.view.menu.e eVar) {
        eVar.addMenuPresenter(this, this.b);
        if (isShowing()) {
            showMenu(eVar);
        } else {
            this.C.add(eVar);
        }
    }

    @Override // defpackage.tse
    public void dismiss() {
        int size = this.F.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.F.toArray(new d[size]);
            for (int i = size - 1; i >= 0; i--) {
                d dVar = dVarArr[i];
                if (dVar.a.isShowing()) {
                    dVar.a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean flagActionItems() {
        return false;
    }

    @Override // defpackage.tse
    public ListView getListView() {
        if (this.F.isEmpty()) {
            return null;
        }
        List<d> list = this.F;
        return list.get(list.size() - 1).getListView();
    }

    @Override // defpackage.tse
    public boolean isShowing() {
        return this.F.size() > 0 && this.F.get(0).a.isShowing();
    }

    @Override // androidx.appcompat.view.menu.j
    public void onCloseMenu(androidx.appcompat.view.menu.e eVar, boolean z) {
        int iFindIndexOfAddedMenu = findIndexOfAddedMenu(eVar);
        if (iFindIndexOfAddedMenu < 0) {
            return;
        }
        int i = iFindIndexOfAddedMenu + 1;
        if (i < this.F.size()) {
            this.F.get(i).b.close(false);
        }
        d dVarRemove = this.F.remove(iFindIndexOfAddedMenu);
        dVarRemove.b.removeMenuPresenter(this);
        if (this.p1) {
            dVarRemove.a.setExitTransition(null);
            dVarRemove.a.setAnimationStyle(0);
        }
        dVarRemove.a.dismiss();
        int size = this.F.size();
        if (size > 0) {
            this.Z = this.F.get(size - 1).c;
        } else {
            this.Z = getInitialMenuPosition();
        }
        if (size != 0) {
            if (z) {
                this.F.get(0).b.close(false);
                return;
            }
            return;
        }
        dismiss();
        j.a aVar = this.m1;
        if (aVar != null) {
            aVar.onCloseMenu(eVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.n1;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.n1.removeGlobalOnLayoutListener(this.H);
            }
            this.n1 = null;
        }
        this.Y.removeOnAttachStateChangeListener(this.L);
        this.o1.onDismiss();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.F.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                dVar = null;
                break;
            }
            dVar = this.F.get(i);
            if (!dVar.a.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (dVar != null) {
            dVar.b.close(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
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
        for (d dVar : this.F) {
            if (mVar == dVar.b) {
                dVar.getListView().requestFocus();
                return true;
            }
        }
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        addMenu(mVar);
        j.a aVar = this.m1;
        if (aVar != null) {
            aVar.onOpenSubMenu(mVar);
        }
        return true;
    }

    @Override // defpackage.hba
    public void setAnchorView(@kya View view) {
        if (this.X != view) {
            this.X = view;
            this.Q = py6.getAbsoluteGravity(this.N, vfh.getLayoutDirection(view));
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void setCallback(j.a aVar) {
        this.m1 = aVar;
    }

    @Override // defpackage.hba
    public void setForceShowIcon(boolean z) {
        this.k1 = z;
    }

    @Override // defpackage.hba
    public void setGravity(int i) {
        if (this.N != i) {
            this.N = i;
            this.Q = py6.getAbsoluteGravity(i, vfh.getLayoutDirection(this.X));
        }
    }

    @Override // defpackage.hba
    public void setHorizontalOffset(int i) {
        this.g1 = true;
        this.i1 = i;
    }

    @Override // defpackage.hba
    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.o1 = onDismissListener;
    }

    @Override // defpackage.hba
    public void setShowTitle(boolean z) {
        this.l1 = z;
    }

    @Override // defpackage.hba
    public void setVerticalOffset(int i) {
        this.h1 = true;
        this.j1 = i;
    }

    @Override // defpackage.tse
    public void show() {
        if (isShowing()) {
            return;
        }
        Iterator<androidx.appcompat.view.menu.e> it = this.C.iterator();
        while (it.hasNext()) {
            showMenu(it.next());
        }
        this.C.clear();
        View view = this.X;
        this.Y = view;
        if (view != null) {
            boolean z = this.n1 == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.n1 = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.H);
            }
            this.Y.addOnAttachStateChangeListener(this.L);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void updateMenuView(boolean z) {
        Iterator<d> it = this.F.iterator();
        while (it.hasNext()) {
            hba.d(it.next().getListView().getAdapter()).notifyDataSetChanged();
        }
    }
}
