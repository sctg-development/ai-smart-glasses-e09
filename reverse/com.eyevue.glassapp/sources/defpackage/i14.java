package defpackage;

import android.content.Context;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class i14 extends ms {

    @dza
    public final String g;

    @dza
    public final rd6 h;
    public final int i;

    public /* synthetic */ i14(String str, rd6 rd6Var, int i, qd6.e eVar, oo3 oo3Var) {
        this(str, rd6Var, i, eVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i14)) {
            return false;
        }
        i14 i14Var = (i14) obj;
        return h14.m2125equalsimpl0(this.g, i14Var.g) && t08.areEqual(getWeight(), i14Var.getWeight()) && nd6.m3390equalsimpl0(mo1790getStyle_LCdwA(), i14Var.mo1790getStyle_LCdwA()) && t08.areEqual(getVariationSettings(), i14Var.getVariationSettings());
    }

    @Override // defpackage.fc6
    /* JADX INFO: renamed from: getStyle-_-LCdwA */
    public int mo1790getStyle_LCdwA() {
        return this.i;
    }

    @Override // defpackage.fc6
    @dza
    public rd6 getWeight() {
        return this.h;
    }

    public int hashCode() {
        return (((((h14.m2126hashCodeimpl(this.g) * 31) + getWeight().hashCode()) * 31) + nd6.m3391hashCodeimpl(mo1790getStyle_LCdwA())) * 31) + getVariationSettings().hashCode();
    }

    @k1b
    public final Typeface loadCached(@dza Context context) {
        return ehc.PlatformTypefaces().mo165optionalOnDeviceFontFamilyByName78DK7lM(this.g, getWeight(), mo1790getStyle_LCdwA(), getVariationSettings(), context);
    }

    @dza
    public String toString() {
        return "Font(familyName=\"" + ((Object) h14.m2127toStringimpl(this.g)) + "\", weight=" + getWeight() + ", style=" + ((Object) nd6.m3392toStringimpl(mo1790getStyle_LCdwA())) + ')';
    }

    private i14(String str, rd6 rd6Var, int i, qd6.e eVar) {
        super(wc6.b.m5023getOptionalLocalPKNRLFQ(), hsa.a, eVar, null);
        this.g = str;
        this.h = rd6Var;
        this.i = i;
    }
}
