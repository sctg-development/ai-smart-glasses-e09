package defpackage;

import android.content.Context;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class hsa implements ms.a {

    @dza
    public static final hsa a = new hsa();

    private hsa() {
    }

    @Override // ms.a
    @k1b
    public Object awaitLoad(@dza Context context, @dza ms msVar, @dza uy2<? super Typeface> uy2Var) {
        throw new UnsupportedOperationException("All preloaded fonts are optional local.");
    }

    @Override // ms.a
    @k1b
    public Typeface loadBlocking(@dza Context context, @dza ms msVar) {
        i14 i14Var = msVar instanceof i14 ? (i14) msVar : null;
        if (i14Var != null) {
            return i14Var.loadCached(context);
        }
        return null;
    }
}
