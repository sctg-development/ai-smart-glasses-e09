package defpackage;

import android.content.Context;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
@mkh
public final class dhc implements ahc {
    public static /* synthetic */ Typeface a(dhc dhcVar, String str, rd6 rd6Var, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            rd6Var = rd6.b.getNormal();
        }
        if ((i2 & 4) != 0) {
            i = nd6.b.m3397getNormal_LCdwA();
        }
        return dhcVar.m1349createAndroidTypefaceUsingTypefaceStyleRetOiIg(str, rd6Var, i);
    }

    /* JADX INFO: renamed from: createAndroidTypefaceUsingTypefaceStyle-RetOiIg, reason: not valid java name */
    private final Typeface m1349createAndroidTypefaceUsingTypefaceStyleRetOiIg(String str, rd6 rd6Var, int i) {
        if (nd6.m3390equalsimpl0(i, nd6.b.m3397getNormal_LCdwA()) && t08.areEqual(rd6Var, rd6.b.getNormal()) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iM4922getAndroidTypefaceStyleFO1MlWM = vs.m4922getAndroidTypefaceStyleFO1MlWM(rd6Var, i);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iM4922getAndroidTypefaceStyleFO1MlWM) : Typeface.create(str, iM4922getAndroidTypefaceStyleFO1MlWM);
    }

    /* JADX INFO: renamed from: loadNamedFromTypefaceCacheOrNull-RetOiIg, reason: not valid java name */
    private final Typeface m1350loadNamedFromTypefaceCacheOrNullRetOiIg(String str, rd6 rd6Var, int i) {
        if (str.length() == 0) {
            return null;
        }
        Typeface typefaceM1349createAndroidTypefaceUsingTypefaceStyleRetOiIg = m1349createAndroidTypefaceUsingTypefaceStyleRetOiIg(str, rd6Var, i);
        if (t08.areEqual(typefaceM1349createAndroidTypefaceUsingTypefaceStyleRetOiIg, Typeface.create(Typeface.DEFAULT, vs.m4922getAndroidTypefaceStyleFO1MlWM(rd6Var, i))) || t08.areEqual(typefaceM1349createAndroidTypefaceUsingTypefaceStyleRetOiIg, m1349createAndroidTypefaceUsingTypefaceStyleRetOiIg(null, rd6Var, i))) {
            return null;
        }
        return typefaceM1349createAndroidTypefaceUsingTypefaceStyleRetOiIg;
    }

    @Override // defpackage.ahc
    @dza
    /* JADX INFO: renamed from: createDefault-FO1MlWM */
    public Typeface mo163createDefaultFO1MlWM(@dza rd6 rd6Var, int i) {
        return m1349createAndroidTypefaceUsingTypefaceStyleRetOiIg(null, rd6Var, i);
    }

    @Override // defpackage.ahc
    @dza
    /* JADX INFO: renamed from: createNamed-RetOiIg */
    public Typeface mo164createNamedRetOiIg(@dza rq6 rq6Var, @dza rd6 rd6Var, int i) {
        Typeface typefaceM1350loadNamedFromTypefaceCacheOrNullRetOiIg = m1350loadNamedFromTypefaceCacheOrNullRetOiIg(ehc.getWeightSuffixForFallbackFamilyName(rq6Var.getName(), rd6Var), rd6Var, i);
        return typefaceM1350loadNamedFromTypefaceCacheOrNullRetOiIg == null ? m1349createAndroidTypefaceUsingTypefaceStyleRetOiIg(rq6Var.getName(), rd6Var, i) : typefaceM1350loadNamedFromTypefaceCacheOrNullRetOiIg;
    }

    @Override // defpackage.ahc
    @k1b
    /* JADX INFO: renamed from: optionalOnDeviceFontFamilyByName-78DK7lM */
    public Typeface mo165optionalOnDeviceFontFamilyByName78DK7lM(@dza String str, @dza rd6 rd6Var, int i, @dza qd6.e eVar, @dza Context context) {
        Typeface typefaceMo164createNamedRetOiIg;
        lc6.a aVar = lc6.b;
        if (t08.areEqual(str, aVar.getSansSerif().getName())) {
            typefaceMo164createNamedRetOiIg = mo164createNamedRetOiIg(aVar.getSansSerif(), rd6Var, i);
        } else if (t08.areEqual(str, aVar.getSerif().getName())) {
            typefaceMo164createNamedRetOiIg = mo164createNamedRetOiIg(aVar.getSerif(), rd6Var, i);
        } else if (t08.areEqual(str, aVar.getMonospace().getName())) {
            typefaceMo164createNamedRetOiIg = mo164createNamedRetOiIg(aVar.getMonospace(), rd6Var, i);
        } else {
            typefaceMo164createNamedRetOiIg = t08.areEqual(str, aVar.getCursive().getName()) ? mo164createNamedRetOiIg(aVar.getCursive(), rd6Var, i) : m1350loadNamedFromTypefaceCacheOrNullRetOiIg(str, rd6Var, i);
        }
        return ehc.setFontVariationSettings(typefaceMo164createNamedRetOiIg, eVar, context);
    }
}
