package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "StringUtil")
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public final class xkf {

    @dza
    @cb8
    public static final String[] a = new String[0];

    public static final void appendPlaceholders(@dza StringBuilder sb, int i) {
        t08.checkNotNullParameter(sb, "builder");
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("?");
            if (i2 < i - 1) {
                sb.append(",");
            }
        }
    }

    public static /* synthetic */ void getEMPTY_STRING_ARRAY$annotations() {
    }

    @k1b
    public static final String joinIntoString(@k1b List<Integer> list) {
        if (list != null) {
            return d92.joinToString$default(list, ",", null, null, 0, null, null, 62, null);
        }
        return null;
    }

    @dza
    public static final StringBuilder newStringBuilder() {
        return new StringBuilder();
    }

    @k1b
    public static final List<Integer> splitToIntList(@k1b String str) {
        List listSplit$default;
        Integer numValueOf;
        if (str == null || (listSplit$default = zlf.split$default((CharSequence) str, new char[]{g2.g}, false, 0, 6, (Object) null)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            try {
                numValueOf = Integer.valueOf(Integer.parseInt((String) it.next()));
            } catch (NumberFormatException e) {
                Log.e(ksd.b, "Malformed integer list", e);
                numValueOf = null;
            }
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
        }
        return arrayList;
    }
}
