package defpackage;

import android.graphics.Path;
import androidx.appcompat.widget.SearchView;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public class tpe {
    public static final r98.a a = r98.a.of(SearchView.t2, "c", "o", "fillEnabled", "r", "hd");

    private tpe() {
    }

    public static spe a(r98 r98Var, s99 s99Var) throws IOException {
        ww wwVar = null;
        String strNextString = null;
        tw twVarA = null;
        boolean zNextBoolean = false;
        boolean zNextBoolean2 = false;
        int iNextInt = 1;
        while (r98Var.hasNext()) {
            int iSelectName = r98Var.selectName(a);
            if (iSelectName == 0) {
                strNextString = r98Var.nextString();
            } else if (iSelectName == 1) {
                twVarA = kx.a(r98Var, s99Var);
            } else if (iSelectName == 2) {
                wwVar = kx.d(r98Var, s99Var);
            } else if (iSelectName == 3) {
                zNextBoolean = r98Var.nextBoolean();
            } else if (iSelectName == 4) {
                iNextInt = r98Var.nextInt();
            } else if (iSelectName != 5) {
                r98Var.skipName();
                r98Var.skipValue();
            } else {
                zNextBoolean2 = r98Var.nextBoolean();
            }
        }
        if (wwVar == null) {
            wwVar = new ww(Collections.singletonList(new pf8(100)));
        }
        return new spe(strNextString, zNextBoolean, iNextInt == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, twVarA, wwVar, zNextBoolean2);
    }
}
