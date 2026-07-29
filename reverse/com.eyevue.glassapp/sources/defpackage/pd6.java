package defpackage;

import android.graphics.Typeface;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class pd6 {
    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    @dza
    /* JADX INFO: renamed from: synthesizeTypeface-FxwP2eA, reason: not valid java name */
    public static final Object m3852synthesizeTypefaceFxwP2eA(int i, @dza Object obj, @dza fc6 fc6Var, @dza rd6 rd6Var, int i2) {
        boolean z;
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        boolean z2 = false;
        if (!od6.m3576isWeightOnimpl$ui_text_release(i) || t08.areEqual(fc6Var.getWeight(), rd6Var)) {
            z = false;
        } else {
            rd6.a aVar = rd6.b;
            if (rd6Var.compareTo(vs.getAndroidBold(aVar)) < 0 || fc6Var.getWeight().compareTo(vs.getAndroidBold(aVar)) >= 0) {
                z = false;
            } else {
                z = true;
            }
        }
        boolean z3 = od6.m3575isStyleOnimpl$ui_text_release(i) && !nd6.m3390equalsimpl0(i2, fc6Var.mo1790getStyle_LCdwA());
        if (!z3 && !z) {
            return obj;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return hwg.a.create((Typeface) obj, z ? rd6Var.getWeight() : fc6Var.getWeight().getWeight(), z3 ? nd6.m3390equalsimpl0(i2, nd6.b.m3396getItalic_LCdwA()) : nd6.m3390equalsimpl0(fc6Var.mo1790getStyle_LCdwA(), nd6.b.m3396getItalic_LCdwA()));
        }
        if (z3 && nd6.m3390equalsimpl0(i2, nd6.b.m3396getItalic_LCdwA())) {
            z2 = true;
        }
        return Typeface.create((Typeface) obj, vs.getAndroidTypefaceStyle(z, z2));
    }
}
