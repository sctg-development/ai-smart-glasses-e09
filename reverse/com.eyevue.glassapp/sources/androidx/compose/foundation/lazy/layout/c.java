package androidx.compose.foundation.lazy.layout;

import defpackage.dza;
import defpackage.k1b;
import defpackage.nn8;
import defpackage.nu2;
import defpackage.u55;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    @dza
    public static final String a = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode";
    public static final long b = nu2.Constraints$default(0, 0, 0, 0, 5, null);

    @dza
    @u55
    public static final androidx.compose.ui.e traversablePrefetchState(@dza androidx.compose.ui.e eVar, @k1b nn8 nn8Var) {
        androidx.compose.ui.e eVarThen;
        return (nn8Var == null || (eVarThen = eVar.then(new TraversablePrefetchStateModifierElement(nn8Var))) == null) ? eVar : eVarThen;
    }
}
