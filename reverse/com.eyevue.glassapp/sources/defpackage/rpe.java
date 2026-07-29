package defpackage;

import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class rpe implements vah<qpe> {
    public static final rpe a = new rpe();
    public static final r98.a b = r98.a.of("c", "v", "i", "o");

    private rpe() {
    }

    @Override // defpackage.vah
    public qpe parse(r98 r98Var, float f) throws IOException {
        if (r98Var.peek() == r98.b.BEGIN_ARRAY) {
            r98Var.beginArray();
        }
        r98Var.beginObject();
        List<PointF> listC = null;
        List<PointF> listC2 = null;
        List<PointF> listC3 = null;
        boolean zNextBoolean = false;
        while (r98Var.hasNext()) {
            int iSelectName = r98Var.selectName(b);
            if (iSelectName == 0) {
                zNextBoolean = r98Var.nextBoolean();
            } else if (iSelectName == 1) {
                listC = ha8.c(r98Var, f);
            } else if (iSelectName == 2) {
                listC2 = ha8.c(r98Var, f);
            } else if (iSelectName != 3) {
                r98Var.skipName();
                r98Var.skipValue();
            } else {
                listC3 = ha8.c(r98Var, f);
            }
        }
        r98Var.endObject();
        if (r98Var.peek() == r98.b.END_ARRAY) {
            r98Var.endArray();
        }
        if (listC == null || listC2 == null || listC3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listC.isEmpty()) {
            return new qpe(new PointF(), false, Collections.emptyList());
        }
        int size = listC.size();
        PointF pointF = listC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = listC.get(i);
            int i2 = i - 1;
            arrayList.add(new c93(pfa.addPoints(listC.get(i2), listC3.get(i2)), pfa.addPoints(pointF2, listC2.get(i)), pointF2));
        }
        if (zNextBoolean) {
            PointF pointF3 = listC.get(0);
            int i3 = size - 1;
            arrayList.add(new c93(pfa.addPoints(listC.get(i3), listC3.get(i3)), pfa.addPoints(pointF3, listC2.get(0)), pointF3));
        }
        return new qpe(pointF, zNextBoolean, arrayList);
    }
}
