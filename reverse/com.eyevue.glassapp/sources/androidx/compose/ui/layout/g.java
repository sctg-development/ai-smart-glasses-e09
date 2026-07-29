package androidx.compose.ui.layout;

import defpackage.dza;
import defpackage.edf;
import defpackage.fy9;
import defpackage.k1b;
import defpackage.yi8;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    @k1b
    public static final Object getLayoutId(@dza fy9 fy9Var) {
        Object parentData = fy9Var.getParentData();
        yi8 yi8Var = parentData instanceof yi8 ? (yi8) parentData : null;
        if (yi8Var != null) {
            return yi8Var.getLayoutId();
        }
        return null;
    }

    @dza
    @edf
    public static final androidx.compose.ui.e layoutId(@dza androidx.compose.ui.e eVar, @dza Object obj) {
        return eVar.then(new LayoutIdElement(obj));
    }
}
