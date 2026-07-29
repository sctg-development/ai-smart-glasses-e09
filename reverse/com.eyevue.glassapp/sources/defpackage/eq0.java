package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
public abstract class eq0 {
    public final Context l;
    public rte<zqf, MenuItem> m;
    public rte<hrf, SubMenu> n;

    public eq0(Context context) {
        this.l = context;
    }

    public final MenuItem a(MenuItem menuItem) {
        if (!(menuItem instanceof zqf)) {
            return menuItem;
        }
        zqf zqfVar = (zqf) menuItem;
        if (this.m == null) {
            this.m = new rte<>();
        }
        MenuItem menuItem2 = this.m.get(zqfVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        fba fbaVar = new fba(this.l, zqfVar);
        this.m.put(zqfVar, fbaVar);
        return fbaVar;
    }

    public final SubMenu b(SubMenu subMenu) {
        if (!(subMenu instanceof hrf)) {
            return subMenu;
        }
        hrf hrfVar = (hrf) subMenu;
        if (this.n == null) {
            this.n = new rte<>();
        }
        SubMenu subMenu2 = this.n.get(hrfVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        wnf wnfVar = new wnf(this.l, hrfVar);
        this.n.put(hrfVar, wnfVar);
        return wnfVar;
    }

    public final void c() {
        rte<zqf, MenuItem> rteVar = this.m;
        if (rteVar != null) {
            rteVar.clear();
        }
        rte<hrf, SubMenu> rteVar2 = this.n;
        if (rteVar2 != null) {
            rteVar2.clear();
        }
    }

    public final void d(int i) {
        if (this.m == null) {
            return;
        }
        int i2 = 0;
        while (i2 < this.m.size()) {
            if (this.m.keyAt(i2).getGroupId() == i) {
                this.m.removeAt(i2);
                i2--;
            }
            i2++;
        }
    }

    public final void e(int i) {
        if (this.m == null) {
            return;
        }
        for (int i2 = 0; i2 < this.m.size(); i2++) {
            if (this.m.keyAt(i2).getItemId() == i) {
                this.m.removeAt(i2);
                return;
            }
        }
    }
}
