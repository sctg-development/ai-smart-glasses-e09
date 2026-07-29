package defpackage;

import android.view.View;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class yrb {

    @dza
    public static final yrb a = new yrb();

    @k1b
    public static Method b;
    public static boolean c;

    private yrb() {
    }

    public final boolean rebuildOutline(@dza View view) {
        view.invalidateOutline();
        return true;
    }
}
