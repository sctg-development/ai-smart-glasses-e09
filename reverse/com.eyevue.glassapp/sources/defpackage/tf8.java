package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class tf8 {
    public static r98.a a = r98.a.of("k");

    private tf8() {
    }

    public static <T> List<pf8<T>> a(r98 r98Var, s99 s99Var, float f, vah<T> vahVar, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (r98Var.peek() == r98.b.STRING) {
            s99Var.addWarning("Lottie doesn't support expressions.");
            return arrayList;
        }
        r98Var.beginObject();
        while (r98Var.hasNext()) {
            if (r98Var.selectName(a) != 0) {
                r98Var.skipValue();
            } else if (r98Var.peek() == r98.b.BEGIN_ARRAY) {
                r98Var.beginArray();
                if (r98Var.peek() == r98.b.NUMBER) {
                    arrayList.add(sf8.a(r98Var, s99Var, f, vahVar, false, z));
                } else {
                    while (r98Var.hasNext()) {
                        arrayList.add(sf8.a(r98Var, s99Var, f, vahVar, true, z));
                    }
                }
                r98Var.endArray();
            } else {
                arrayList.add(sf8.a(r98Var, s99Var, f, vahVar, false, z));
            }
        }
        r98Var.endObject();
        setEndFrames(arrayList);
        return arrayList;
    }

    public static <T> void setEndFrames(List<? extends pf8<T>> list) {
        int i;
        T t;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            pf8<T> pf8Var = list.get(i2);
            i2++;
            pf8<T> pf8Var2 = list.get(i2);
            pf8Var.h = Float.valueOf(pf8Var2.g);
            if (pf8Var.c == null && (t = pf8Var2.b) != null) {
                pf8Var.c = t;
                if (pf8Var instanceof k2c) {
                    ((k2c) pf8Var).createPath();
                }
            }
        }
        pf8<T> pf8Var3 = list.get(i);
        if ((pf8Var3.b == null || pf8Var3.c == null) && list.size() > 1) {
            list.remove(pf8Var3);
        }
    }
}
