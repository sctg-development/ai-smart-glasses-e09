package defpackage;

import androidx.appcompat.widget.SearchView;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class gqe {
    public static final r98.a a = r98.a.of(w32.h, "e", "o", SearchView.t2, "m", "hd");

    private gqe() {
    }

    public static fqe a(r98 r98Var, s99 s99Var) throws IOException {
        String strNextString = null;
        fqe.a aVarForId = null;
        uw uwVar = null;
        uw uwVar2 = null;
        uw uwVar3 = null;
        boolean zNextBoolean = false;
        while (r98Var.hasNext()) {
            int iSelectName = r98Var.selectName(a);
            if (iSelectName == 0) {
                uwVar = kx.parseFloat(r98Var, s99Var, false);
            } else if (iSelectName == 1) {
                uwVar2 = kx.parseFloat(r98Var, s99Var, false);
            } else if (iSelectName == 2) {
                uwVar3 = kx.parseFloat(r98Var, s99Var, false);
            } else if (iSelectName == 3) {
                strNextString = r98Var.nextString();
            } else if (iSelectName == 4) {
                aVarForId = fqe.a.forId(r98Var.nextInt());
            } else if (iSelectName != 5) {
                r98Var.skipValue();
            } else {
                zNextBoolean = r98Var.nextBoolean();
            }
        }
        return new fqe(strNextString, aVarForId, uwVar, uwVar2, uwVar3, zNextBoolean);
    }
}
