package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class ehc {
    @dza
    public static final ahc PlatformTypefaces() {
        return Build.VERSION.SDK_INT >= 28 ? new chc() : new dhc();
    }

    @dza
    @mkh
    public static final String getWeightSuffixForFallbackFamilyName(@dza String str, @dza rd6 rd6Var) {
        int weight = rd6Var.getWeight() / 100;
        if (weight >= 0 && weight < 2) {
            return str + "-thin";
        }
        if (2 <= weight && weight < 4) {
            return str + "-light";
        }
        if (weight == 4) {
            return str;
        }
        if (weight == 5) {
            return str + "-medium";
        }
        if ((6 <= weight && weight < 8) || 8 > weight || weight >= 11) {
            return str;
        }
        return str + "-black";
    }

    @k1b
    @n65
    public static final Typeface setFontVariationSettings(@k1b Typeface typeface, @dza qd6.e eVar, @dza Context context) {
        return yvg.a.setFontVariationSettings(typeface, eVar, context);
    }
}
