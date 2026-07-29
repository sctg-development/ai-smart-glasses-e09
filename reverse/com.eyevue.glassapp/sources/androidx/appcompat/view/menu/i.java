package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.R;
import defpackage.fpd;
import defpackage.hba;
import defpackage.kya;
import defpackage.l1b;
import defpackage.la4;
import defpackage.py6;
import defpackage.qb0;
import defpackage.qnf;
import defpackage.smd;
import defpackage.vfh;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class i implements g {
    public static final int m = 48;
    public final Context a;
    public final e b;
    public final boolean c;
    public final int d;
    public final int e;
    public View f;
    public int g;
    public boolean h;
    public j.a i;
    public hba j;
    public PopupWindow.OnDismissListener k;
    public final PopupWindow.OnDismissListener l;

    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            i.this.a();
        }
    }

    @smd(17)
    public static class b {
        private b() {
        }

        @la4
        public static void a(Display display, Point point) {
            display.getRealSize(point);
        }
    }

    public i(@kya Context context, @kya e eVar) {
        this(context, eVar, null, false, R.attr.popupMenuStyle, 0);
    }

    @kya
    private hba createPopup() {
        Display defaultDisplay = ((WindowManager) this.a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        b.a(defaultDisplay, point);
        hba bVar = Math.min(point.x, point.y) >= this.a.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width) ? new androidx.appcompat.view.menu.b(this.a, this.f, this.d, this.e, this.c) : new l(this.a, this.b, this.f, this.d, this.e, this.c);
        bVar.addMenu(this.b);
        bVar.setOnDismissListener(this.l);
        bVar.setAnchorView(this.f);
        bVar.setCallback(this.i);
        bVar.setForceShowIcon(this.h);
        bVar.setGravity(this.g);
        return bVar;
    }

    private void showPopup(int i, int i2, boolean z, boolean z2) {
        hba popup = getPopup();
        popup.setShowTitle(z2);
        if (z) {
            if ((py6.getAbsoluteGravity(this.g, vfh.getLayoutDirection(this.f)) & 7) == 5) {
                i -= this.f.getWidth();
            }
            popup.setHorizontalOffset(i);
            popup.setVerticalOffset(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            popup.setEpicenterBounds(new Rect(i - i3, i2 - i3, i + i3, i2 + i3));
        }
        popup.show();
    }

    public void a() {
        this.j = null;
        PopupWindow.OnDismissListener onDismissListener = this.k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.g
    public void dismiss() {
        if (isShowing()) {
            this.j.dismiss();
        }
    }

    public int getGravity() {
        return this.g;
    }

    public ListView getListView() {
        return getPopup().getListView();
    }

    @kya
    @fpd({fpd.a.LIBRARY})
    public hba getPopup() {
        if (this.j == null) {
            this.j = createPopup();
        }
        return this.j;
    }

    public boolean isShowing() {
        hba hbaVar = this.j;
        return hbaVar != null && hbaVar.isShowing();
    }

    public void setAnchorView(@kya View view) {
        this.f = view;
    }

    public void setForceShowIcon(boolean z) {
        this.h = z;
        hba hbaVar = this.j;
        if (hbaVar != null) {
            hbaVar.setForceShowIcon(z);
        }
    }

    public void setGravity(int i) {
        this.g = i;
    }

    public void setOnDismissListener(@l1b PopupWindow.OnDismissListener onDismissListener) {
        this.k = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.g
    public void setPresenterCallback(@l1b j.a aVar) {
        this.i = aVar;
        hba hbaVar = this.j;
        if (hbaVar != null) {
            hbaVar.setCallback(aVar);
        }
    }

    public void show() {
        if (!tryShow()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean tryShow() {
        if (isShowing()) {
            return true;
        }
        if (this.f == null) {
            return false;
        }
        showPopup(0, 0, false, false);
        return true;
    }

    public i(@kya Context context, @kya e eVar, @kya View view) {
        this(context, eVar, view, false, R.attr.popupMenuStyle, 0);
    }

    public i(@kya Context context, @kya e eVar, @kya View view, boolean z, @qb0 int i) {
        this(context, eVar, view, z, i, 0);
    }

    public void show(int i, int i2) {
        if (!tryShow(i, i2)) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public i(@kya Context context, @kya e eVar, @kya View view, boolean z, @qb0 int i, @qnf int i2) {
        this.g = 8388611;
        this.l = new a();
        this.a = context;
        this.b = eVar;
        this.f = view;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    public boolean tryShow(int i, int i2) {
        if (isShowing()) {
            return true;
        }
        if (this.f == null) {
            return false;
        }
        showPopup(i, i2, true, true);
        return true;
    }
}
