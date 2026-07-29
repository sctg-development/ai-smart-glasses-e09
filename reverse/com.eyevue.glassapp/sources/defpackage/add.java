package defpackage;

import android.graphics.PointF;
import androidx.appcompat.widget.SearchView;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class add {
    public static final r98.a a = r98.a.of(SearchView.t2, "p", w32.h, "r", "hd");

    private add() {
    }

    public static ycd a(r98 r98Var, s99 s99Var) throws IOException {
        String strNextString = null;
        jx<PointF, PointF> jxVarA = null;
        ax axVarE = null;
        uw uwVar = null;
        boolean zNextBoolean = false;
        while (r98Var.hasNext()) {
            int iSelectName = r98Var.selectName(a);
            if (iSelectName == 0) {
                strNextString = r98Var.nextString();
            } else if (iSelectName == 1) {
                jxVarA = zw.a(r98Var, s99Var);
            } else if (iSelectName == 2) {
                axVarE = kx.e(r98Var, s99Var);
            } else if (iSelectName == 3) {
                uwVar = kx.parseFloat(r98Var, s99Var);
            } else if (iSelectName != 4) {
                r98Var.skipValue();
            } else {
                zNextBoolean = r98Var.nextBoolean();
            }
        }
        return new ycd(strNextString, jxVarA, axVarE, uwVar, zNextBoolean);
    }
}
