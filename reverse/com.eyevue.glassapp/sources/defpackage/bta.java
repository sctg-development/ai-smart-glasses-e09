package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.h;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class bta extends e {

    @kya
    public final Class<?> Q;
    public final int R;

    public bta(@kya Context context, @kya Class<?> cls, int i) {
        super(context);
        this.Q = cls;
        this.R = i;
    }

    @Override // androidx.appcompat.view.menu.e
    @kya
    public MenuItem a(int i, int i2, int i3, @kya CharSequence charSequence) {
        if (size() + 1 <= this.R) {
            stopDispatchingItemsChanged();
            MenuItem menuItemA = super.a(i, i2, i3, charSequence);
            if (menuItemA instanceof h) {
                ((h) menuItemA).setExclusiveCheckable(true);
            }
            startDispatchingItemsChanged();
            return menuItemA;
        }
        String simpleName = this.Q.getSimpleName();
        throw new IllegalArgumentException("Maximum number of items supported by " + simpleName + " is " + this.R + ". Limit can be checked with " + simpleName + "#getMaxItemCount()");
    }

    @Override // androidx.appcompat.view.menu.e, android.view.Menu
    @kya
    public SubMenu addSubMenu(int i, int i2, int i3, @kya CharSequence charSequence) {
        throw new UnsupportedOperationException(this.Q.getSimpleName() + " does not support submenus");
    }

    public int getMaxItemCount() {
        return this.R;
    }
}
