package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.R;
import defpackage.kya;

/* JADX INFO: loaded from: classes.dex */
public class f implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, j.a {
    public e a;
    public androidx.appcompat.app.d b;
    public c c;
    public j.a d;

    public f(e eVar) {
        this.a = eVar;
    }

    public void dismiss() {
        androidx.appcompat.app.d dVar = this.b;
        if (dVar != null) {
            dVar.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.a.performItemAction((h) this.c.getAdapter().getItem(i), 0);
    }

    @Override // androidx.appcompat.view.menu.j.a
    public void onCloseMenu(@kya e eVar, boolean z) {
        if (z || eVar == this.a) {
            dismiss();
        }
        j.a aVar = this.d;
        if (aVar != null) {
            aVar.onCloseMenu(eVar, z);
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.c.onCloseMenu(this.a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.a.close(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.a.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.view.menu.j.a
    public boolean onOpenSubMenu(@kya e eVar) {
        j.a aVar = this.d;
        if (aVar != null) {
            return aVar.onOpenSubMenu(eVar);
        }
        return false;
    }

    public void setPresenterCallback(j.a aVar) {
        this.d = aVar;
    }

    public void show(IBinder iBinder) {
        e eVar = this.a;
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(eVar.getContext());
        c cVar = new c(aVar.getContext(), R.layout.abc_list_menu_item_layout);
        this.c = cVar;
        cVar.setCallback(this);
        this.a.addMenuPresenter(this.c);
        aVar.setAdapter(this.c.getAdapter(), this);
        View headerView = eVar.getHeaderView();
        if (headerView != null) {
            aVar.setCustomTitle(headerView);
        } else {
            aVar.setIcon(eVar.getHeaderIcon()).setTitle(eVar.getHeaderTitle());
        }
        aVar.setOnKeyListener(this);
        androidx.appcompat.app.d dVarCreate = aVar.create();
        this.b = dVarCreate;
        dVarCreate.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.b.show();
    }
}
