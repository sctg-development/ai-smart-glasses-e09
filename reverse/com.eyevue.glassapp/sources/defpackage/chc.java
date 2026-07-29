package defpackage;

import android.content.Context;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
@smd(28)
@mkh
public final class chc implements ahc {
    public static /* synthetic */ Typeface a(chc chcVar, String str, rd6 rd6Var, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        return chcVar.m1038createAndroidTypefaceApi28RetOiIg(str, rd6Var, i);
    }

    /* JADX INFO: renamed from: createAndroidTypefaceApi28-RetOiIg, reason: not valid java name */
    private final Typeface m1038createAndroidTypefaceApi28RetOiIg(String str, rd6 rd6Var, int i) {
        nd6.a aVar = nd6.b;
        if (nd6.m3390equalsimpl0(i, aVar.m3397getNormal_LCdwA()) && t08.areEqual(rd6Var, rd6.b.getNormal()) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), rd6Var.getWeight(), nd6.m3390equalsimpl0(i, aVar.m3396getItalic_LCdwA()));
    }

    /* JADX INFO: renamed from: loadNamedFromTypefaceCacheOrNull-RetOiIg, reason: not valid java name */
    private final Typeface m1039loadNamedFromTypefaceCacheOrNullRetOiIg(String str, rd6 rd6Var, int i) {
        if (str.length() == 0) {
            return null;
        }
        Typeface typefaceM1038createAndroidTypefaceApi28RetOiIg = m1038createAndroidTypefaceApi28RetOiIg(str, rd6Var, i);
        if (t08.areEqual(typefaceM1038createAndroidTypefaceApi28RetOiIg, hwg.a.create(Typeface.DEFAULT, rd6Var.getWeight(), nd6.m3390equalsimpl0(i, nd6.b.m3396getItalic_LCdwA()))) || t08.areEqual(typefaceM1038createAndroidTypefaceApi28RetOiIg, m1038createAndroidTypefaceApi28RetOiIg(null, rd6Var, i))) {
            return null;
        }
        return typefaceM1038createAndroidTypefaceApi28RetOiIg;
    }

    @Override // defpackage.ahc
    @dza
    /* JADX INFO: renamed from: createDefault-FO1MlWM */
    public Typeface mo163createDefaultFO1MlWM(@dza rd6 rd6Var, int i) {
        return m1038createAndroidTypefaceApi28RetOiIg(null, rd6Var, i);
    }

    @Override // defpackage.ahc
    @dza
    /* JADX INFO: renamed from: createNamed-RetOiIg */
    public Typeface mo164createNamedRetOiIg(@dza rq6 rq6Var, @dza rd6 rd6Var, int i) {
        return m1038createAndroidTypefaceApi28RetOiIg(rq6Var.getName(), rd6Var, i);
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
            typefaceMo164createNamedRetOiIg = t08.areEqual(str, aVar.getCursive().getName()) ? mo164createNamedRetOiIg(aVar.getCursive(), rd6Var, i) : m1039loadNamedFromTypefaceCacheOrNullRetOiIg(str, rd6Var, i);
        }
        return ehc.setFontVariationSettings(typefaceMo164createNamedRetOiIg, eVar, context);
    }
}
