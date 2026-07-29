package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class yc6 {
    public static final r98.a a = r98.a.of("fFamily", "fName", "fStyle", "ascent");

    private yc6() {
    }

    public static gc6 a(r98 r98Var) throws IOException {
        r98Var.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        float fNextDouble = 0.0f;
        String strNextString3 = null;
        while (r98Var.hasNext()) {
            int iSelectName = r98Var.selectName(a);
            if (iSelectName == 0) {
                strNextString = r98Var.nextString();
            } else if (iSelectName == 1) {
                strNextString3 = r98Var.nextString();
            } else if (iSelectName == 2) {
                strNextString2 = r98Var.nextString();
            } else if (iSelectName != 3) {
                r98Var.skipName();
                r98Var.skipValue();
            } else {
                fNextDouble = (float) r98Var.nextDouble();
            }
        }
        r98Var.endObject();
        return new gc6(strNextString, strNextString3, strNextString2, fNextDouble);
    }
}
