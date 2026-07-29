package defpackage;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class rdf extends x8 implements e.a {
    public boolean C;
    public e F;
    public Context c;
    public ActionBarContextView d;
    public x8.a e;
    public WeakReference<View> f;
    public boolean m;

    public rdf(Context context, ActionBarContextView actionBarContextView, x8.a aVar, boolean z) {
        this.c = context;
        this.d = actionBarContextView;
        this.e = aVar;
        e defaultShowAsAction = new e(actionBarContextView.getContext()).setDefaultShowAsAction(1);
        this.F = defaultShowAsAction;
        defaultShowAsAction.setCallback(this);
        this.C = z;
    }

    @Override // defpackage.x8
    public void finish() {
        if (this.m) {
            return;
        }
        this.m = true;
        this.e.onDestroyActionMode(this);
    }

    @Override // defpackage.x8
    public View getCustomView() {
        WeakReference<View> weakReference = this.f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // defpackage.x8
    public Menu getMenu() {
        return this.F;
    }

    @Override // defpackage.x8
    public MenuInflater getMenuInflater() {
        return new yqf(this.d.getContext());
    }

    @Override // defpackage.x8
    public CharSequence getSubtitle() {
        return this.d.getSubtitle();
    }

    @Override // defpackage.x8
    public CharSequence getTitle() {
        return this.d.getTitle();
    }

    @Override // defpackage.x8
    public void invalidate() {
        this.e.onPrepareActionMode(this, this.F);
    }

    @Override // defpackage.x8
    public boolean isTitleOptional() {
        return this.d.isTitleOptional();
    }

    @Override // defpackage.x8
    public boolean isUiFocusable() {
        return this.C;
    }

    public void onCloseMenu(e eVar, boolean z) {
    }

    public void onCloseSubMenu(m mVar) {
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean onMenuItemSelected(@kya e eVar, @kya MenuItem menuItem) {
        return this.e.onActionItemClicked(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void onMenuModeChange(@kya e eVar) {
        invalidate();
        this.d.showOverflowMenu();
    }

    public boolean onSubMenuSelected(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return true;
        }
        new i(this.d.getContext(), mVar).show();
        return true;
    }

    @Override // defpackage.x8
    public void setCustomView(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // defpackage.x8
    public void setSubtitle(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // defpackage.x8
    public void setTitle(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // defpackage.x8
    public void setTitleOptionalHint(boolean z) {
        super.setTitleOptionalHint(z);
        this.d.setTitleOptional(z);
    }

    @Override // defpackage.x8
    public void setSubtitle(int i) {
        setSubtitle(this.c.getString(i));
    }

    @Override // defpackage.x8
    public void setTitle(int i) {
        setTitle(this.c.getString(i));
    }
}
