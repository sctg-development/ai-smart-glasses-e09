package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.h;
import defpackage.ak4;
import defpackage.dba;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.la4;
import defpackage.smd;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class MenuPopupWindow extends ListPopupWindow implements dba {
    public static final String J1 = "MenuPopupWindow";
    public static Method K1;
    public dba I1;

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static class MenuDropDownListView extends ak4 {
        public final int h1;
        public final int i1;
        public dba j1;
        public MenuItem k1;

        @smd(17)
        public static class a {
            private a() {
            }

            @la4
            public static int a(Configuration configuration) {
                return configuration.getLayoutDirection();
            }
        }

        public MenuDropDownListView(Context context, boolean z) {
            super(context, z);
            if (1 == a.a(context.getResources().getConfiguration())) {
                this.h1 = 21;
                this.i1 = 22;
            } else {
                this.h1 = 22;
                this.i1 = 21;
            }
        }

        public void clearSelection() {
            setSelection(-1);
        }

        @Override // defpackage.ak4, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // defpackage.ak4, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // defpackage.ak4, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // defpackage.ak4, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // defpackage.ak4
        public /* bridge */ /* synthetic */ int lookForSelectablePosition(int i, boolean z) {
            return super.lookForSelectablePosition(i, z);
        }

        @Override // defpackage.ak4
        public /* bridge */ /* synthetic */ int measureHeightOfChildrenCompat(int i, int i2, int i3, int i4, int i5) {
            return super.measureHeightOfChildrenCompat(i, i2, i3, i4, i5);
        }

        @Override // defpackage.ak4
        public /* bridge */ /* synthetic */ boolean onForwardedEvent(MotionEvent motionEvent, int i) {
            return super.onForwardedEvent(motionEvent, i);
        }

        @Override // defpackage.ak4, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            androidx.appcompat.view.menu.d dVar;
            int headersCount;
            int iPointToPosition;
            int i;
            if (this.j1 != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    dVar = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
                } else {
                    dVar = (androidx.appcompat.view.menu.d) adapter;
                    headersCount = 0;
                }
                h item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= dVar.getCount()) ? null : dVar.getItem(i);
                MenuItem menuItem = this.k1;
                if (menuItem != item) {
                    e adapterMenu = dVar.getAdapterMenu();
                    if (menuItem != null) {
                        this.j1.onItemHoverExit(adapterMenu, menuItem);
                    }
                    this.k1 = item;
                    if (item != null) {
                        this.j1.onItemHoverEnter(adapterMenu, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i == this.h1) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i != this.i1) {
                return super.onKeyDown(i, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (androidx.appcompat.view.menu.d) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (androidx.appcompat.view.menu.d) adapter).getAdapterMenu().close(false);
            return true;
        }

        @Override // defpackage.ak4, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(dba dbaVar) {
            this.j1 = dbaVar;
        }

        @Override // defpackage.ak4, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    @smd(23)
    public static class a {
        private a() {
        }

        @la4
        public static void a(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }

        @la4
        public static void b(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }
    }

    @smd(29)
    public static class b {
        private b() {
        }

        @la4
        public static void a(PopupWindow popupWindow, boolean z) {
            popupWindow.setTouchModal(z);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                K1 = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i(J1, "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public MenuPopupWindow(@kya Context context, @l1b AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // androidx.appcompat.widget.ListPopupWindow
    @kya
    public ak4 a(Context context, boolean z) {
        MenuDropDownListView menuDropDownListView = new MenuDropDownListView(context, z);
        menuDropDownListView.setHoverListener(this);
        return menuDropDownListView;
    }

    @Override // defpackage.dba
    public void onItemHoverEnter(@kya e eVar, @kya MenuItem menuItem) {
        dba dbaVar = this.I1;
        if (dbaVar != null) {
            dbaVar.onItemHoverEnter(eVar, menuItem);
        }
    }

    @Override // defpackage.dba
    public void onItemHoverExit(@kya e eVar, @kya MenuItem menuItem) {
        dba dbaVar = this.I1;
        if (dbaVar != null) {
            dbaVar.onItemHoverExit(eVar, menuItem);
        }
    }

    public void setEnterTransition(Object obj) {
        a.a(this.u1, (Transition) obj);
    }

    public void setExitTransition(Object obj) {
        a.b(this.u1, (Transition) obj);
    }

    public void setHoverListener(dba dbaVar) {
        this.I1 = dbaVar;
    }

    public void setTouchModal(boolean z) {
        if (Build.VERSION.SDK_INT > 28) {
            b.a(this.u1, z);
            return;
        }
        Method method = K1;
        if (method != null) {
            try {
                method.invoke(this.u1, Boolean.valueOf(z));
            } catch (Exception unused) {
                Log.i(J1, "Could not invoke setTouchModal() on PopupWindow. Oh well.");
            }
        }
    }
}
