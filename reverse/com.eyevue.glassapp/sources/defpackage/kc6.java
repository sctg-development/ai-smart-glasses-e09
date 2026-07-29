package defpackage;

import com.arthenica.ffmpegkit.MediaInformation;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class kc6 {
    public static final r98.a a = r98.a.of("ch", MediaInformation.KEY_SIZE, "w", "style", "fFamily", "data");
    public static final r98.a b = r98.a.of("shapes");

    private kc6() {
    }

    public static jc6 a(r98 r98Var, s99 s99Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        r98Var.beginObject();
        double dNextDouble = 0.0d;
        String strNextString = null;
        String strNextString2 = null;
        char cCharAt = 0;
        double dNextDouble2 = 0.0d;
        while (r98Var.hasNext()) {
            int iSelectName = r98Var.selectName(a);
            if (iSelectName == 0) {
                cCharAt = r98Var.nextString().charAt(0);
            } else if (iSelectName == 1) {
                dNextDouble2 = r98Var.nextDouble();
            } else if (iSelectName == 2) {
                dNextDouble = r98Var.nextDouble();
            } else if (iSelectName == 3) {
                strNextString = r98Var.nextString();
            } else if (iSelectName == 4) {
                strNextString2 = r98Var.nextString();
            } else if (iSelectName != 5) {
                r98Var.skipName();
                r98Var.skipValue();
            } else {
                r98Var.beginObject();
                while (r98Var.hasNext()) {
                    if (r98Var.selectName(b) != 0) {
                        r98Var.skipName();
                        r98Var.skipValue();
                    } else {
                        r98Var.beginArray();
                        while (r98Var.hasNext()) {
                            arrayList.add((upe) ow2.a(r98Var, s99Var));
                        }
                        r98Var.endArray();
                    }
                }
                r98Var.endObject();
            }
        }
        r98Var.endObject();
        return new jc6(arrayList, cCharAt, dNextDouble2, dNextDouble, strNextString, strNextString2);
    }
}
