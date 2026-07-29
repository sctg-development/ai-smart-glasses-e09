package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public final class i3c {

    @smd(26)
    public static class a {
        private a() {
        }

        @la4
        public static float[] a(Path path, float f) {
            return path.approximate(f);
        }
    }

    private i3c() {
    }

    @kya
    @smd(26)
    public static Collection<d3c> flatten(@kya Path path) {
        return flatten(path, 0.5f);
    }

    @kya
    @smd(26)
    public static Collection<d3c> flatten(@kya Path path, @it5(from = 0.0d) float f) {
        float[] fArrA = a.a(path, f);
        int length = fArrA.length / 3;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 1; i < length; i++) {
            int i2 = i * 3;
            int i3 = (i - 1) * 3;
            float f2 = fArrA[i2];
            float f3 = fArrA[i2 + 1];
            float f4 = fArrA[i2 + 2];
            float f5 = fArrA[i3];
            float f6 = fArrA[i3 + 1];
            float f7 = fArrA[i3 + 2];
            if (f2 != f5 && (f3 != f6 || f4 != f7)) {
                arrayList.add(new d3c(new PointF(f6, f7), f5, new PointF(f3, f4), f2));
            }
        }
        return arrayList;
    }
}
