package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.layout.y;
import androidx.compose.ui.e;
import defpackage.dm6;
import defpackage.dza;
import defpackage.u1h;
import defpackage.unf;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    @dza
    public static final e handwritingDetector(@dza e eVar, @dza dm6<u1h> dm6Var) {
        return unf.isStylusHandwritingSupported() ? y.m428paddingVpY3zN4(eVar.then(new HandwritingDetectorElement(dm6Var)), c.getHandwritingBoundsHorizontalOffset(), c.getHandwritingBoundsVerticalOffset()) : eVar;
    }
}
