package defpackage;

import android.graphics.Color;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class x92 implements vah<Integer> {
    public static final x92 a = new x92();

    private x92() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.vah
    public Integer parse(r98 r98Var, float f) throws IOException {
        boolean z = r98Var.peek() == r98.b.BEGIN_ARRAY;
        if (z) {
            r98Var.beginArray();
        }
        double dNextDouble = r98Var.nextDouble();
        double dNextDouble2 = r98Var.nextDouble();
        double dNextDouble3 = r98Var.nextDouble();
        double dNextDouble4 = r98Var.peek() == r98.b.NUMBER ? r98Var.nextDouble() : 1.0d;
        if (z) {
            r98Var.endArray();
        }
        if (dNextDouble <= 1.0d && dNextDouble2 <= 1.0d && dNextDouble3 <= 1.0d) {
            dNextDouble *= 255.0d;
            dNextDouble2 *= 255.0d;
            dNextDouble3 *= 255.0d;
            if (dNextDouble4 <= 1.0d) {
                dNextDouble4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dNextDouble4, (int) dNextDouble, (int) dNextDouble2, (int) dNextDouble3));
    }
}
