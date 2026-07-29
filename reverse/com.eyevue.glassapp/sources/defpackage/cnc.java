package defpackage;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.i;

/* JADX INFO: loaded from: classes.dex */
public class cnc {
    public final Context a;
    public final androidx.appcompat.view.menu.e b;
    public final View c;
    public final i d;
    public e e;
    public d f;
    public View.OnTouchListener g;

    public class a implements androidx.appcompat.view.menu.e.a {
        public a() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean onMenuItemSelected(@kya androidx.appcompat.view.menu.e eVar, @kya MenuItem menuItem) {
            e eVar2 = cnc.this.e;
            if (eVar2 != null) {
                return eVar2.onMenuItemClick(menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void onMenuModeChange(@kya androidx.appcompat.view.menu.e eVar) {
        }
    }

    public class b implements PopupWindow.OnDismissListener {
        public b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            cnc cncVar = cnc.this;
            d dVar = cncVar.f;
            if (dVar != null) {
                dVar.onDismiss(cncVar);
            }
        }
    }

    public class c extends mg6 {
        public c(View view) {
            super(view);
        }

        @Override // defpackage.mg6
        public tse getPopup() {
            return cnc.this.d.getPopup();
        }

        @Override // defpackage.mg6
        public boolean onForwardingStarted() {
            cnc.this.show();
            return true;
        }

        @Override // defpackage.mg6
        public boolean onForwardingStopped() {
            cnc.this.dismiss();
            return true;
        }
    }

    public interface d {
        void onDismiss(cnc cncVar);
    }

    public interface e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public cnc(@kya Context context, @kya View view) {
        this(context, view, 0);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public ListView a() {
        if (this.d.isShowing()) {
            return this.d.getListView();
        }
        return null;
    }

    public void dismiss() {
        this.d.dismiss();
    }

    @kya
    public View.OnTouchListener getDragToOpenListener() {
        if (this.g == null) {
            this.g = new c(this.c);
        }
        return this.g;
    }

    public int getGravity() {
        return this.d.getGravity();
    }

    @kya
    public Menu getMenu() {
        return this.b;
    }

    @kya
    public MenuInflater getMenuInflater() {
        return new yqf(this.a);
    }

    public void inflate(@jba int i) {
        getMenuInflater().inflate(i, this.b);
    }

    public void setForceShowIcon(boolean z) {
        this.d.setForceShowIcon(z);
    }

    public void setGravity(int i) {
        this.d.setGravity(i);
    }

    public void setOnDismissListener(@l1b d dVar) {
        this.f = dVar;
    }

    public void setOnMenuItemClickListener(@l1b e eVar) {
        this.e = eVar;
    }

    public void show() {
        this.d.show();
    }

    public cnc(@kya Context context, @kya View view, int i) {
        this(context, view, i, R.attr.popupMenuStyle, 0);
    }

    public cnc(@kya Context context, @kya View view, int i, @qb0 int i2, @qnf int i3) {
        this.a = context;
        this.c = view;
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        this.b = eVar;
        eVar.setCallback(new a());
        i iVar = new i(context, eVar, view, false, i2, i3);
        this.d = iVar;
        iVar.setGravity(i);
        iVar.setOnDismissListener(new b());
    }
}
