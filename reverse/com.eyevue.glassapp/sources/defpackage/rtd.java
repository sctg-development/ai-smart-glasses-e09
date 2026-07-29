package defpackage;

import androidx.appcompat.widget.SearchView;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class rtd {
    public static final r98.a a = r98.a.of(SearchView.t2, "r", "hd");

    private rtd() {
    }

    @l1b
    public static ptd a(r98 r98Var, s99 s99Var) throws IOException {
        boolean zNextBoolean = false;
        String strNextString = null;
        uw uwVar = null;
        while (r98Var.hasNext()) {
            int iSelectName = r98Var.selectName(a);
            if (iSelectName == 0) {
                strNextString = r98Var.nextString();
            } else if (iSelectName == 1) {
                uwVar = kx.parseFloat(r98Var, s99Var, true);
            } else if (iSelectName != 2) {
                r98Var.skipValue();
            } else {
                zNextBoolean = r98Var.nextBoolean();
            }
        }
        if (zNextBoolean) {
            return null;
        }
        return new ptd(strNextString, uwVar);
    }
}
