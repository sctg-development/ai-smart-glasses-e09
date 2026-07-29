package defpackage;

import android.os.Bundle;
import android.text.Spannable;
import android.text.Spanned;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class vc3 {
    public static final int a = -1;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final String f = x8h.intToStringMaxRadix(0);
    public static final String g = x8h.intToStringMaxRadix(1);
    public static final String h = x8h.intToStringMaxRadix(2);
    public static final String i = x8h.intToStringMaxRadix(3);
    public static final String j = x8h.intToStringMaxRadix(4);

    private vc3() {
    }

    public static ArrayList<Bundle> bundleCustomSpans(Spanned spanned) {
        ArrayList<Bundle> arrayList = new ArrayList<>();
        for (cud cudVar : (cud[]) spanned.getSpans(0, spanned.length(), cud.class)) {
            arrayList.add(spanToBundle(spanned, cudVar, 1, cudVar.toBundle()));
        }
        for (c2g c2gVar : (c2g[]) spanned.getSpans(0, spanned.length(), c2g.class)) {
            arrayList.add(spanToBundle(spanned, c2gVar, 2, c2gVar.toBundle()));
        }
        for (z87 z87Var : (z87[]) spanned.getSpans(0, spanned.length(), z87.class)) {
            arrayList.add(spanToBundle(spanned, z87Var, 3, null));
        }
        for (gnh gnhVar : (gnh[]) spanned.getSpans(0, spanned.length(), gnh.class)) {
            arrayList.add(spanToBundle(spanned, gnhVar, 4, gnhVar.toBundle()));
        }
        return arrayList;
    }

    private static Bundle spanToBundle(Spanned spanned, Object obj, int i2, @l1b Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f, spanned.getSpanStart(obj));
        bundle2.putInt(g, spanned.getSpanEnd(obj));
        bundle2.putInt(h, spanned.getSpanFlags(obj));
        bundle2.putInt(i, i2);
        if (bundle != null) {
            bundle2.putBundle(j, bundle);
        }
        return bundle2;
    }

    public static void unbundleAndApplyCustomSpan(Bundle bundle, Spannable spannable) {
        int i2 = bundle.getInt(f);
        int i3 = bundle.getInt(g);
        int i4 = bundle.getInt(h);
        int i5 = bundle.getInt(i, -1);
        Bundle bundle2 = bundle.getBundle(j);
        if (i5 == 1) {
            spannable.setSpan(cud.fromBundle((Bundle) r80.checkNotNull(bundle2)), i2, i3, i4);
            return;
        }
        if (i5 == 2) {
            spannable.setSpan(c2g.fromBundle((Bundle) r80.checkNotNull(bundle2)), i2, i3, i4);
        } else if (i5 == 3) {
            spannable.setSpan(new z87(), i2, i3, i4);
        } else {
            if (i5 != 4) {
                return;
            }
            spannable.setSpan(gnh.fromBundle((Bundle) r80.checkNotNull(bundle2)), i2, i3, i4);
        }
    }
}
