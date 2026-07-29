package defpackage;

import androidx.appcompat.widget.SearchView;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class zjd {
    public static final r98.a a = r98.a.of(SearchView.t2, "c", "o", "tr", "hd");

    private zjd() {
    }

    public static xjd a(r98 r98Var, s99 s99Var) throws IOException {
        String strNextString = null;
        uw uwVar = null;
        uw uwVar2 = null;
        hx hxVar = null;
        boolean zNextBoolean = false;
        while (r98Var.hasNext()) {
            int iSelectName = r98Var.selectName(a);
            if (iSelectName == 0) {
                strNextString = r98Var.nextString();
            } else if (iSelectName == 1) {
                uwVar = kx.parseFloat(r98Var, s99Var, false);
            } else if (iSelectName == 2) {
                uwVar2 = kx.parseFloat(r98Var, s99Var, false);
            } else if (iSelectName == 3) {
                hxVar = ix.parse(r98Var, s99Var);
            } else if (iSelectName != 4) {
                r98Var.skipValue();
            } else {
                zNextBoolean = r98Var.nextBoolean();
            }
        }
        return new xjd(strNextString, uwVar, uwVar2, hxVar, zNextBoolean);
    }
}
