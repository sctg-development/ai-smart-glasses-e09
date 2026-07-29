package defpackage;

import android.content.Context;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class pc6 {
    @dza
    public static final lc6.b createFontFamilyResolver(@dza Context context) {
        return new nc6(new ps(context), ss.AndroidFontResolveInterceptor(context), null, null, null, 28, null);
    }

    @cz7
    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    public static final lc6.b emptyCacheFontFamilyResolver(@dza Context context) {
        return new nc6(new ps(context), null, new jwg(), new uc6(new ma0(), null, 2, null), null, 18, null);
    }

    @dza
    /* JADX INFO: renamed from: resolveAsTypeface-Wqqsr6A, reason: not valid java name */
    public static final bff<Typeface> m3848resolveAsTypefaceWqqsr6A(@dza lc6.b bVar, @k1b lc6 lc6Var, @dza rd6 rd6Var, int i, int i2) {
        bff bffVarMo3055resolveDPcqOEQ = bVar.mo3055resolveDPcqOEQ(lc6Var, rd6Var, i, i2);
        t08.checkNotNull(bffVarMo3055resolveDPcqOEQ, "null cannot be cast to non-null type androidx.compose.runtime.State<android.graphics.Typeface>");
        return bffVarMo3055resolveDPcqOEQ;
    }

    /* JADX INFO: renamed from: resolveAsTypeface-Wqqsr6A$default, reason: not valid java name */
    public static /* synthetic */ bff m3849resolveAsTypefaceWqqsr6A$default(lc6.b bVar, lc6 lc6Var, rd6 rd6Var, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            lc6Var = null;
        }
        if ((i3 & 2) != 0) {
            rd6Var = rd6.b.getNormal();
        }
        if ((i3 & 4) != 0) {
            i = nd6.b.m3397getNormal_LCdwA();
        }
        if ((i3 & 8) != 0) {
            i2 = od6.b.m3579getAllGVVA2EU();
        }
        return m3848resolveAsTypefaceWqqsr6A(bVar, lc6Var, rd6Var, i, i2);
    }

    @dza
    public static final lc6.b createFontFamilyResolver(@dza Context context, @dza y03 y03Var) {
        return new nc6(new ps(context), ss.AndroidFontResolveInterceptor(context), oc6.getGlobalTypefaceRequestCache(), new uc6(oc6.getGlobalAsyncTypefaceCache(), y03Var), null, 16, null);
    }
}
