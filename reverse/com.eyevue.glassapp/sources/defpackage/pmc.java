package defpackage;

import android.graphics.PointF;
import androidx.appcompat.widget.SearchView;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class pmc {
    public static final r98.a a = r98.a.of(SearchView.t2, "sy", dpg.l, "p", "r", "or", "os", "ir", "is", "hd", "d");

    private pmc() {
    }

    public static omc a(r98 r98Var, s99 s99Var, int i) throws IOException {
        boolean zNextBoolean = false;
        boolean z = i == 3;
        String strNextString = null;
        omc.a aVarForValue = null;
        uw uwVar = null;
        jx<PointF, PointF> jxVarA = null;
        uw uwVar2 = null;
        uw uwVar3 = null;
        uw uwVar4 = null;
        uw uwVar5 = null;
        uw uwVar6 = null;
        while (r98Var.hasNext()) {
            switch (r98Var.selectName(a)) {
                case 0:
                    strNextString = r98Var.nextString();
                    break;
                case 1:
                    aVarForValue = omc.a.forValue(r98Var.nextInt());
                    break;
                case 2:
                    uwVar = kx.parseFloat(r98Var, s99Var, false);
                    break;
                case 3:
                    jxVarA = zw.a(r98Var, s99Var);
                    break;
                case 4:
                    uwVar2 = kx.parseFloat(r98Var, s99Var, false);
                    break;
                case 5:
                    uwVar4 = kx.parseFloat(r98Var, s99Var);
                    break;
                case 6:
                    uwVar6 = kx.parseFloat(r98Var, s99Var, false);
                    break;
                case 7:
                    uwVar3 = kx.parseFloat(r98Var, s99Var);
                    break;
                case 8:
                    uwVar5 = kx.parseFloat(r98Var, s99Var, false);
                    break;
                case 9:
                    zNextBoolean = r98Var.nextBoolean();
                    break;
                case 10:
                    z = r98Var.nextInt() == 3;
                    break;
                default:
                    r98Var.skipName();
                    r98Var.skipValue();
                    break;
            }
        }
        return new omc(strNextString, aVarForValue, uwVar, jxVarA, uwVar2, uwVar3, uwVar4, uwVar5, uwVar6, zNextBoolean, z);
    }
}
