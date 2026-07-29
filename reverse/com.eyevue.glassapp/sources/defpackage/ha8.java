package defpackage;

import android.graphics.Color;
import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ha8 {
    public static final r98.a a = r98.a.of("x", "y");

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[r98.b.values().length];
            a = iArr;
            try {
                iArr[r98.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[r98.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[r98.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private ha8() {
    }

    @m92
    public static int a(r98 r98Var) throws IOException {
        r98Var.beginArray();
        int iNextDouble = (int) (r98Var.nextDouble() * 255.0d);
        int iNextDouble2 = (int) (r98Var.nextDouble() * 255.0d);
        int iNextDouble3 = (int) (r98Var.nextDouble() * 255.0d);
        while (r98Var.hasNext()) {
            r98Var.skipValue();
        }
        r98Var.endArray();
        return Color.argb(255, iNextDouble, iNextDouble2, iNextDouble3);
    }

    public static PointF b(r98 r98Var, float f) throws IOException {
        int i = a.a[r98Var.peek().ordinal()];
        if (i == 1) {
            return jsonNumbersToPoint(r98Var, f);
        }
        if (i == 2) {
            return jsonArrayToPoint(r98Var, f);
        }
        if (i == 3) {
            return jsonObjectToPoint(r98Var, f);
        }
        throw new IllegalArgumentException("Unknown point starts with " + r98Var.peek());
    }

    public static List<PointF> c(r98 r98Var, float f) throws IOException {
        ArrayList arrayList = new ArrayList();
        r98Var.beginArray();
        while (r98Var.peek() == r98.b.BEGIN_ARRAY) {
            r98Var.beginArray();
            arrayList.add(b(r98Var, f));
            r98Var.endArray();
        }
        r98Var.endArray();
        return arrayList;
    }

    public static float d(r98 r98Var) throws IOException {
        r98.b bVarPeek = r98Var.peek();
        int i = a.a[bVarPeek.ordinal()];
        if (i == 1) {
            return (float) r98Var.nextDouble();
        }
        if (i != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + bVarPeek);
        }
        r98Var.beginArray();
        float fNextDouble = (float) r98Var.nextDouble();
        while (r98Var.hasNext()) {
            r98Var.skipValue();
        }
        r98Var.endArray();
        return fNextDouble;
    }

    private static PointF jsonArrayToPoint(r98 r98Var, float f) throws IOException {
        r98Var.beginArray();
        float fNextDouble = (float) r98Var.nextDouble();
        float fNextDouble2 = (float) r98Var.nextDouble();
        while (r98Var.peek() != r98.b.END_ARRAY) {
            r98Var.skipValue();
        }
        r98Var.endArray();
        return new PointF(fNextDouble * f, fNextDouble2 * f);
    }

    private static PointF jsonNumbersToPoint(r98 r98Var, float f) throws IOException {
        float fNextDouble = (float) r98Var.nextDouble();
        float fNextDouble2 = (float) r98Var.nextDouble();
        while (r98Var.hasNext()) {
            r98Var.skipValue();
        }
        return new PointF(fNextDouble * f, fNextDouble2 * f);
    }

    private static PointF jsonObjectToPoint(r98 r98Var, float f) throws IOException {
        r98Var.beginObject();
        float fD = 0.0f;
        float fD2 = 0.0f;
        while (r98Var.hasNext()) {
            int iSelectName = r98Var.selectName(a);
            if (iSelectName == 0) {
                fD = d(r98Var);
            } else if (iSelectName != 1) {
                r98Var.skipName();
                r98Var.skipValue();
            } else {
                fD2 = d(r98Var);
            }
        }
        r98Var.endObject();
        return new PointF(fD * f, fD2 * f);
    }
}
