package defpackage;

import androidx.appcompat.widget.SearchView;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class vpe {
    public static final r98.a a = r98.a.of(SearchView.t2, "hd", "it");

    private vpe() {
    }

    public static upe a(r98 r98Var, s99 s99Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strNextString = null;
        boolean zNextBoolean = false;
        while (r98Var.hasNext()) {
            int iSelectName = r98Var.selectName(a);
            if (iSelectName == 0) {
                strNextString = r98Var.nextString();
            } else if (iSelectName == 1) {
                zNextBoolean = r98Var.nextBoolean();
            } else if (iSelectName != 2) {
                r98Var.skipValue();
            } else {
                r98Var.beginArray();
                while (r98Var.hasNext()) {
                    nw2 nw2VarA = ow2.a(r98Var, s99Var);
                    if (nw2VarA != null) {
                        arrayList.add(nw2VarA);
                    }
                }
                r98Var.endArray();
            }
        }
        return new upe(strNextString, arrayList, zNextBoolean);
    }
}
