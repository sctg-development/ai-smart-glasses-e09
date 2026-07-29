package defpackage;

import androidx.appcompat.widget.SearchView;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class cqe {
    public static r98.a a = r98.a.of(SearchView.t2, "ind", "ks", "hd");

    private cqe() {
    }

    public static aqe a(r98 r98Var, s99 s99Var) throws IOException {
        String strNextString = null;
        int iNextInt = 0;
        boolean zNextBoolean = false;
        cx cxVarG = null;
        while (r98Var.hasNext()) {
            int iSelectName = r98Var.selectName(a);
            if (iSelectName == 0) {
                strNextString = r98Var.nextString();
            } else if (iSelectName == 1) {
                iNextInt = r98Var.nextInt();
            } else if (iSelectName == 2) {
                cxVarG = kx.g(r98Var, s99Var);
            } else if (iSelectName != 3) {
                r98Var.skipValue();
            } else {
                zNextBoolean = r98Var.nextBoolean();
            }
        }
        return new aqe(strNextString, iNextInt, cxVarG, zNextBoolean);
    }
}
