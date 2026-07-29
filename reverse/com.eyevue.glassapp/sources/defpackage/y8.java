package defpackage;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public abstract class y8 {
    public static final String d = "ActionProvider(support)";
    public final Context a;
    public a b;
    public b c;

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public interface a {
        void onSubUiVisibilityChanged(boolean z);
    }

    public interface b {
        void onActionProviderVisibilityChanged(boolean z);
    }

    public y8(@kya Context context) {
        this.a = context;
    }

    @kya
    public Context getContext() {
        return this.a;
    }

    public boolean hasSubMenu() {
        return false;
    }

    public boolean isVisible() {
        return true;
    }

    @kya
    public abstract View onCreateActionView();

    @kya
    public View onCreateActionView(@kya MenuItem menuItem) {
        return onCreateActionView();
    }

    public boolean onPerformDefaultAction() {
        return false;
    }

    public void onPrepareSubMenu(@kya SubMenu subMenu) {
    }

    public boolean overridesItemVisibility() {
        return false;
    }

    public void refreshVisibility() {
        if (this.c == null || !overridesItemVisibility()) {
            return;
        }
        this.c.onActionProviderVisibilityChanged(isVisible());
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void reset() {
        this.c = null;
        this.b = null;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setSubUiVisibilityListener(@l1b a aVar) {
        this.b = aVar;
    }

    public void setVisibilityListener(@l1b b bVar) {
        if (this.c != null && bVar != null) {
            Log.w(d, "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.c = bVar;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void subUiVisibilityChanged(boolean z) {
        a aVar = this.b;
        if (aVar != null) {
            aVar.onSubUiVisibilityChanged(z);
        }
    }
}
