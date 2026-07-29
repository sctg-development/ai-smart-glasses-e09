package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;

/* JADX INFO: loaded from: classes.dex */
public final class m84 {
    public static final String b = "android.hardware.display.category.PRESENTATION";
    public final Context a;

    private m84(Context context) {
        this.a = context;
    }

    @kya
    public static m84 getInstance(@kya Context context) {
        return new m84(context);
    }

    @l1b
    public Display getDisplay(int i) {
        return ((DisplayManager) this.a.getSystemService("display")).getDisplay(i);
    }

    @kya
    public Display[] getDisplays() {
        return ((DisplayManager) this.a.getSystemService("display")).getDisplays();
    }

    @kya
    public Display[] getDisplays(@l1b String str) {
        return ((DisplayManager) this.a.getSystemService("display")).getDisplays();
    }
}
