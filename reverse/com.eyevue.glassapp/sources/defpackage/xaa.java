package defpackage;

import android.os.Build;
import android.view.Menu;
import android.view.MenuItem;

/* JADX INFO: loaded from: classes3.dex */
public final class xaa {

    @smd(28)
    public static class a {
        private a() {
        }

        @la4
        public static void a(Menu menu, boolean z) {
            menu.setGroupDividerEnabled(z);
        }
    }

    private xaa() {
    }

    public static void setGroupDividerEnabled(@kya Menu menu, boolean z) {
        if (menu instanceof xqf) {
            ((xqf) menu).setGroupDividerEnabled(z);
        } else if (Build.VERSION.SDK_INT >= 28) {
            a.a(menu, z);
        }
    }

    @Deprecated
    public static void setShowAsAction(MenuItem menuItem, int i) {
        menuItem.setShowAsAction(i);
    }
}
