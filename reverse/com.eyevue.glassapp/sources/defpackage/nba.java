package defpackage;

import androidx.appcompat.widget.SearchView;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class nba {
    public static final r98.a a = r98.a.of(SearchView.t2, "mm", "hd");

    private nba() {
    }

    public static lba a(r98 r98Var) throws IOException {
        String strNextString = null;
        boolean zNextBoolean = false;
        lba.a aVarForId = null;
        while (r98Var.hasNext()) {
            int iSelectName = r98Var.selectName(a);
            if (iSelectName == 0) {
                strNextString = r98Var.nextString();
            } else if (iSelectName == 1) {
                aVarForId = lba.a.forId(r98Var.nextInt());
            } else if (iSelectName != 2) {
                r98Var.skipName();
                r98Var.skipValue();
            } else {
                zNextBoolean = r98Var.nextBoolean();
            }
        }
        return new lba(strNextString, aVarForId, zNextBoolean);
    }
}
