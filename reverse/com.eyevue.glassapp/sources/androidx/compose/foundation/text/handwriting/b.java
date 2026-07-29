package androidx.compose.foundation.text.handwriting;

import androidx.compose.ui.e;
import defpackage.dza;
import defpackage.unf;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    @dza
    public static final e handwritingHandler(@dza e eVar) {
        return unf.isStylusHandwritingSupported() ? eVar.then(new HandwritingHandlerElement()) : eVar;
    }
}
