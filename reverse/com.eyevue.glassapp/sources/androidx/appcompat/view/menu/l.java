package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.widget.MenuPopupWindow;
import defpackage.hba;
import defpackage.vfh;

/* JADX INFO: loaded from: classes.dex */
public final class l extends hba implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, j, View.OnKeyListener {
    public static final int k1 = R.layout.abc_popup_menu_item_layout;
    public final int C;
    public final MenuPopupWindow F;
    public PopupWindow.OnDismissListener M;
    public View N;
    public View Q;
    public j.a X;
    public ViewTreeObserver Y;
    public boolean Z;
    public final Context b;
    public final e c;
    public final d d;
    public final boolean e;
    public final int f;
    public boolean g1;
    public int h1;
    public boolean j1;
    public final int m;
    public final ViewTreeObserver.OnGlobalLayoutListener H = new a();
    public final View.OnAttachStateChangeListener L = new b();
    public int i1 = 0;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!l.this.isShowing() || l.this.F.isModal()) {
                return;
            }
            View view = l.this.Q;
            if (view == null || !view.isShown()) {
                l.this.dismiss();
            } else {
                l.this.F.show();
            }
        }
    }

    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = l.this.Y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    l.this.Y = view.getViewTreeObserver();
                }
                l lVar = l.this;
                lVar.Y.removeGlobalOnLayoutListener(lVar.H);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public l(Context context, e eVar, View view, int i, int i2, boolean z) {
        this.b = context;
        this.c = eVar;
        this.e = z;
        this.d = new d(eVar, LayoutInflater.from(context), z, k1);
        this.m = i;
        this.C = i2;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.N = view;
        this.F = new MenuPopupWindow(context, null, i, i2);
        eVar.addMenuPresenter(this, context);
    }

    private boolean tryShow() {
        View view;
        if (isShowing()) {
            return true;
        }
        if (this.Z || (view = this.N) == null) {
            return false;
        }
        this.Q = view;
        this.F.setOnDismissListener(this);
        this.F.setOnItemClickListener(this);
        this.F.setModal(true);
        View view2 = this.Q;
        boolean z = this.Y == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.Y = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.H);
        }
        view2.addOnAttachStateChangeListener(this.L);
        this.F.setAnchorView(view2);
        this.F.setDropDownGravity(this.i1);
        if (!this.g1) {
            this.h1 = hba.b(this.d, null, this.b, this.f);
            this.g1 = true;
        }
        this.F.setContentWidth(this.h1);
        this.F.setInputMethodMode(2);
        this.F.setEpicenterBounds(getEpicenterBounds());
        this.F.show();
        ListView listView = this.F.getListView();
        listView.setOnKeyListener(this);
        if (this.j1 && this.c.getHeaderTitle() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.b).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) listView, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            if (textView != null) {
                textView.setText(this.c.getHeaderTitle());
            }
            frameLayout.setEnabled(false);
            listView.addHeaderView(frameLayout, null, false);
        }
        this.F.setAdapter(this.d);
        this.F.show();
        return true;
    }

    @Override // defpackage.hba
    public void addMenu(e eVar) {
    }

    @Override // defpackage.tse
    public void dismiss() {
        if (isShowing()) {
            this.F.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean flagActionItems() {
        return false;
    }

    @Override // defpackage.tse
    public ListView getListView() {
        return this.F.getListView();
    }

    @Override // defpackage.tse
    public boolean isShowing() {
        return !this.Z && this.F.isShowing();
    }

    @Override // androidx.appcompat.view.menu.j
    public void onCloseMenu(e eVar, boolean z) {
        if (eVar != this.c) {
            return;
        }
        dismiss();
        j.a aVar = this.X;
        if (aVar != null) {
            aVar.onCloseMenu(eVar, z);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.Z = true;
        this.c.close();
        ViewTreeObserver viewTreeObserver = this.Y;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.Y = this.Q.getViewTreeObserver();
            }
            this.Y.removeGlobalOnLayoutListener(this.H);
            this.Y = null;
        }
        this.Q.removeOnAttachStateChangeListener(this.L);
        PopupWindow.OnDismissListener onDismissListener = this.M;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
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
        if (mVar.hasVisibleItems()) {
            i iVar = new i(this.b, mVar, this.Q, this.e, this.m, this.C);
            iVar.setPresenterCallback(this.X);
            iVar.setForceShowIcon(hba.c(mVar));
            iVar.setOnDismissListener(this.M);
            this.M = null;
            this.c.close(false);
            int horizontalOffset = this.F.getHorizontalOffset();
            int verticalOffset = this.F.getVerticalOffset();
            if ((Gravity.getAbsoluteGravity(this.i1, vfh.getLayoutDirection(this.N)) & 7) == 5) {
                horizontalOffset += this.N.getWidth();
            }
            if (iVar.tryShow(horizontalOffset, verticalOffset)) {
                j.a aVar = this.X;
                if (aVar == null) {
                    return true;
                }
                aVar.onOpenSubMenu(mVar);
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.hba
    public void setAnchorView(View view) {
        this.N = view;
    }

    @Override // androidx.appcompat.view.menu.j
    public void setCallback(j.a aVar) {
        this.X = aVar;
    }

    @Override // defpackage.hba
    public void setForceShowIcon(boolean z) {
        this.d.setForceShowIcon(z);
    }

    @Override // defpackage.hba
    public void setGravity(int i) {
        this.i1 = i;
    }

    @Override // defpackage.hba
    public void setHorizontalOffset(int i) {
        this.F.setHorizontalOffset(i);
    }

    @Override // defpackage.hba
    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.M = onDismissListener;
    }

    @Override // defpackage.hba
    public void setShowTitle(boolean z) {
        this.j1 = z;
    }

    @Override // defpackage.hba
    public void setVerticalOffset(int i) {
        this.F.setVerticalOffset(i);
    }

    @Override // defpackage.tse
    public void show() {
        if (!tryShow()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void updateMenuView(boolean z) {
        this.g1 = false;
        d dVar = this.d;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
    }
}
