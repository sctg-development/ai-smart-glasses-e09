package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.e;
import defpackage.dza;
import defpackage.k1b;
import defpackage.ota;
import defpackage.pta;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    @dza
    public static final e nestedScroll(@dza e eVar, @dza ota otaVar, @k1b pta ptaVar) {
        return eVar.then(new NestedScrollElement(otaVar, ptaVar));
    }

    public static /* synthetic */ e nestedScroll$default(e eVar, ota otaVar, pta ptaVar, int i, Object obj) {
        if ((i & 2) != 0) {
            ptaVar = null;
        }
        return nestedScroll(eVar, otaVar, ptaVar);
    }
}
