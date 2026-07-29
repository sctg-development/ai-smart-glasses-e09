package defpackage;

import android.content.Context;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class pu implements ms.a {

    @dza
    public static final pu a = new pu();

    private pu() {
    }

    @Override // ms.a
    @k1b
    public Object awaitLoad(@dza Context context, @dza ms msVar, @dza uy2<?> uy2Var) {
        throw new UnsupportedOperationException("All preloaded fonts are blocking.");
    }

    @Override // ms.a
    @k1b
    public Typeface loadBlocking(@dza Context context, @dza ms msVar) {
        ou ouVar = msVar instanceof ou ? (ou) msVar : null;
        if (ouVar != null) {
            return ouVar.loadCached$ui_text_release(context);
        }
        return null;
    }
}
