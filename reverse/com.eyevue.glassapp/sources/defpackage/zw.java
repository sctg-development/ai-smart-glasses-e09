package defpackage;

import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class zw {
    public static final r98.a a = r98.a.of("k", "x", "y");

    private zw() {
    }

    public static jx<PointF, PointF> a(r98 r98Var, s99 s99Var) throws IOException {
        r98Var.beginObject();
        yw ywVar = null;
        uw uwVar = null;
        boolean z = false;
        uw uwVar2 = null;
        while (r98Var.peek() != r98.b.END_OBJECT) {
            int iSelectName = r98Var.selectName(a);
            if (iSelectName == 0) {
                ywVar = parse(r98Var, s99Var);
            } else if (iSelectName != 1) {
                if (iSelectName != 2) {
                    r98Var.skipName();
                    r98Var.skipValue();
                } else if (r98Var.peek() == r98.b.STRING) {
                    r98Var.skipValue();
                    z = true;
                } else {
                    uwVar = kx.parseFloat(r98Var, s99Var);
                }
            } else if (r98Var.peek() == r98.b.STRING) {
                r98Var.skipValue();
                z = true;
            } else {
                uwVar2 = kx.parseFloat(r98Var, s99Var);
            }
        }
        r98Var.endObject();
        if (z) {
            s99Var.addWarning("Lottie doesn't support expressions.");
        }
        return ywVar != null ? ywVar : new dx(uwVar2, uwVar);
    }

    public static yw parse(r98 r98Var, s99 s99Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (r98Var.peek() == r98.b.BEGIN_ARRAY) {
            r98Var.beginArray();
            while (r98Var.hasNext()) {
                arrayList.add(m2c.a(r98Var, s99Var));
            }
            r98Var.endArray();
            tf8.setEndFrames(arrayList);
        } else {
            arrayList.add(new pf8(ha8.b(r98Var, h9h.dpScale())));
        }
        return new yw(arrayList);
    }
}
