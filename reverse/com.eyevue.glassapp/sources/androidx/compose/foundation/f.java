package androidx.compose.foundation;

import defpackage.dza;
import defpackage.edf;
import defpackage.voa;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    @dza
    @edf
    public static final androidx.compose.ui.e hoverable(@dza androidx.compose.ui.e eVar, @dza voa voaVar, boolean z) {
        return eVar.then(z ? new HoverableElement(voaVar) : androidx.compose.ui.e.m0);
    }

    public static /* synthetic */ androidx.compose.ui.e hoverable$default(androidx.compose.ui.e eVar, voa voaVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return hoverable(eVar, voaVar, z);
    }
}
