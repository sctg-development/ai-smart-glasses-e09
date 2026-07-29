package defpackage;

import android.graphics.Path;
import androidx.appcompat.widget.SearchView;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public class ow6 {
    public static final r98.a a = r98.a.of(SearchView.t2, "g", "o", "t", w32.h, "e", "r", "hd");
    public static final r98.a b = r98.a.of("p", "k");

    private ow6() {
    }

    public static mw6 a(r98 r98Var, s99 s99Var) throws IOException {
        ww wwVarD = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strNextString = null;
        sw6 sw6Var = null;
        vw vwVarC = null;
        ax axVarE = null;
        ax axVarE2 = null;
        boolean zNextBoolean = false;
        while (r98Var.hasNext()) {
            switch (r98Var.selectName(a)) {
                case 0:
                    strNextString = r98Var.nextString();
                    break;
                case 1:
                    r98Var.beginObject();
                    int iNextInt = -1;
                    while (r98Var.hasNext()) {
                        int iSelectName = r98Var.selectName(b);
                        if (iSelectName == 0) {
                            iNextInt = r98Var.nextInt();
                        } else if (iSelectName != 1) {
                            r98Var.skipName();
                            r98Var.skipValue();
                        } else {
                            vwVarC = kx.c(r98Var, s99Var, iNextInt);
                        }
                    }
                    r98Var.endObject();
                    break;
                case 2:
                    wwVarD = kx.d(r98Var, s99Var);
                    break;
                case 3:
                    sw6Var = r98Var.nextInt() == 1 ? sw6.LINEAR : sw6.RADIAL;
                    break;
                case 4:
                    axVarE = kx.e(r98Var, s99Var);
                    break;
                case 5:
                    axVarE2 = kx.e(r98Var, s99Var);
                    break;
                case 6:
                    fillType = r98Var.nextInt() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zNextBoolean = r98Var.nextBoolean();
                    break;
                default:
                    r98Var.skipName();
                    r98Var.skipValue();
                    break;
            }
        }
        return new mw6(strNextString, sw6Var, fillType, vwVarC, wwVarD == null ? new ww(Collections.singletonList(new pf8(100))) : wwVarD, axVarE, axVarE2, null, null, zNextBoolean);
    }
}
