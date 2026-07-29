package defpackage;

import android.graphics.PointF;
import androidx.appcompat.widget.SearchView;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class vx1 {
    public static final r98.a a = r98.a.of(SearchView.t2, "p", w32.h, "hd", "d");

    private vx1() {
    }

    public static ux1 a(r98 r98Var, s99 s99Var, int i) throws IOException {
        boolean z = i == 3;
        boolean zNextBoolean = false;
        String strNextString = null;
        jx<PointF, PointF> jxVarA = null;
        ax axVarE = null;
        while (r98Var.hasNext()) {
            int iSelectName = r98Var.selectName(a);
            if (iSelectName == 0) {
                strNextString = r98Var.nextString();
            } else if (iSelectName == 1) {
                jxVarA = zw.a(r98Var, s99Var);
            } else if (iSelectName == 2) {
                axVarE = kx.e(r98Var, s99Var);
            } else if (iSelectName == 3) {
                zNextBoolean = r98Var.nextBoolean();
            } else if (iSelectName != 4) {
                r98Var.skipName();
                r98Var.skipValue();
            } else {
                z = r98Var.nextInt() == 3;
            }
        }
        return new ux1(strNextString, jxVarA, axVarE, z, zNextBoolean);
    }
}
