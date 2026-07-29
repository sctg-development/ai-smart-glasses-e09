package defpackage;

import android.graphics.Color;
import android.graphics.Rect;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public class di8 {
    public static final r98.a a = r98.a.of(SearchView.t2, "ind", "refId", "ty", d.V1, "sw", "sh", "sc", "ks", itg.n, "masksProperties", "shapes", "t", "ef", "sr", u32.q, "w", w32.g, "ip", "op", "tm", "cl", "hd");
    public static final r98.a b = r98.a.of("d", "a");
    public static final r98.a c = r98.a.of("ty", SearchView.t2);

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[yh8.b.values().length];
            a = iArr;
            try {
                iArr[yh8.b.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[yh8.b.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private di8() {
    }

    public static yh8 parse(s99 s99Var) {
        Rect bounds = s99Var.getBounds();
        return new yh8(Collections.emptyList(), s99Var, "__container", -1L, yh8.a.PRE_COMP, -1L, null, Collections.emptyList(), new hx(), 0, 0, 0, 0.0f, 0.0f, bounds.width(), bounds.height(), null, null, Collections.emptyList(), yh8.b.NONE, null, false, null, null);
    }

    public static yh8 parse(r98 r98Var, s99 s99Var) throws IOException {
        ArrayList arrayList;
        float f;
        yh8.b bVar = yh8.b.NONE;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        r98Var.beginObject();
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        yh8.b bVar2 = bVar;
        yh8.a aVar = null;
        String strNextString = null;
        hx hxVar = null;
        ex exVarB = null;
        fx fxVar = null;
        uw uwVar = null;
        d81 d81VarA = null;
        ck4 ck4VarA = null;
        long jNextInt = 0;
        int iNextInt = 0;
        int iNextInt2 = 0;
        int color = 0;
        int iNextInt3 = 0;
        int iNextInt4 = 0;
        boolean zNextBoolean = false;
        float fNextDouble = 1.0f;
        long jNextInt2 = -1;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float endFrame = 0.0f;
        String strNextString2 = "UNSET";
        String strNextString3 = null;
        while (r98Var.hasNext()) {
            switch (r98Var.selectName(a)) {
                case 0:
                    strNextString2 = r98Var.nextString();
                    break;
                case 1:
                    jNextInt = r98Var.nextInt();
                    break;
                case 2:
                    strNextString = r98Var.nextString();
                    break;
                case 3:
                    int iNextInt5 = r98Var.nextInt();
                    aVar = yh8.a.UNKNOWN;
                    if (iNextInt5 < aVar.ordinal()) {
                        aVar = yh8.a.values()[iNextInt5];
                    }
                    break;
                case 4:
                    jNextInt2 = r98Var.nextInt();
                    break;
                case 5:
                    iNextInt = (int) (r98Var.nextInt() * h9h.dpScale());
                    break;
                case 6:
                    iNextInt2 = (int) (r98Var.nextInt() * h9h.dpScale());
                    break;
                case 7:
                    color = Color.parseColor(r98Var.nextString());
                    break;
                case 8:
                    hxVar = ix.parse(r98Var, s99Var);
                    break;
                case 9:
                    int iNextInt6 = r98Var.nextInt();
                    if (iNextInt6 >= yh8.b.values().length) {
                        s99Var.addWarning("Unsupported matte type: " + iNextInt6);
                    } else {
                        bVar2 = yh8.b.values()[iNextInt6];
                        int i = a.a[bVar2.ordinal()];
                        if (i == 1) {
                            s99Var.addWarning("Unsupported matte type: Luma");
                        } else if (i == 2) {
                            s99Var.addWarning("Unsupported matte type: Luma Inverted");
                        }
                        s99Var.incrementMatteOrMaskCount(1);
                    }
                    break;
                case 10:
                    r98Var.beginArray();
                    while (r98Var.hasNext()) {
                        arrayList2.add(bi9.a(r98Var, s99Var));
                    }
                    s99Var.incrementMatteOrMaskCount(arrayList2.size());
                    r98Var.endArray();
                    break;
                case 11:
                    r98Var.beginArray();
                    while (r98Var.hasNext()) {
                        nw2 nw2VarA = ow2.a(r98Var, s99Var);
                        if (nw2VarA != null) {
                            arrayList3.add(nw2VarA);
                        }
                    }
                    r98Var.endArray();
                    break;
                case 12:
                    r98Var.beginObject();
                    while (r98Var.hasNext()) {
                        int iSelectName = r98Var.selectName(b);
                        if (iSelectName == 0) {
                            exVarB = kx.b(r98Var, s99Var);
                        } else if (iSelectName != 1) {
                            r98Var.skipName();
                            r98Var.skipValue();
                        } else {
                            r98Var.beginArray();
                            if (r98Var.hasNext()) {
                                fxVar = gx.parse(r98Var, s99Var);
                            }
                            while (r98Var.hasNext()) {
                                r98Var.skipValue();
                            }
                            r98Var.endArray();
                        }
                    }
                    r98Var.endObject();
                    break;
                case 13:
                    r98Var.beginArray();
                    ArrayList arrayList4 = new ArrayList();
                    while (r98Var.hasNext()) {
                        r98Var.beginObject();
                        while (r98Var.hasNext()) {
                            int iSelectName2 = r98Var.selectName(c);
                            if (iSelectName2 == 0) {
                                int iNextInt7 = r98Var.nextInt();
                                if (iNextInt7 == 29) {
                                    d81VarA = f81.a(r98Var, s99Var);
                                } else if (iNextInt7 == 25) {
                                    ck4VarA = new dk4().a(r98Var, s99Var);
                                }
                            } else if (iSelectName2 != 1) {
                                r98Var.skipName();
                                r98Var.skipValue();
                            } else {
                                arrayList4.add(r98Var.nextString());
                            }
                        }
                        r98Var.endObject();
                    }
                    r98Var.endArray();
                    s99Var.addWarning("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList4);
                    break;
                case 14:
                    fNextDouble = (float) r98Var.nextDouble();
                    break;
                case 15:
                    fNextDouble3 = (float) r98Var.nextDouble();
                    break;
                case 16:
                    iNextInt3 = (int) (r98Var.nextInt() * h9h.dpScale());
                    break;
                case 17:
                    iNextInt4 = (int) (r98Var.nextInt() * h9h.dpScale());
                    break;
                case 18:
                    fNextDouble2 = (float) r98Var.nextDouble();
                    break;
                case 19:
                    endFrame = (float) r98Var.nextDouble();
                    break;
                case 20:
                    uwVar = kx.parseFloat(r98Var, s99Var, false);
                    break;
                case 21:
                    strNextString3 = r98Var.nextString();
                    break;
                case 22:
                    zNextBoolean = r98Var.nextBoolean();
                    break;
                default:
                    r98Var.skipName();
                    r98Var.skipValue();
                    break;
            }
        }
        r98Var.endObject();
        ArrayList arrayList5 = new ArrayList();
        if (fNextDouble2 > 0.0f) {
            arrayList = arrayList5;
            arrayList.add(new pf8(s99Var, fValueOf2, fValueOf2, null, 0.0f, Float.valueOf(fNextDouble2)));
            f = 0.0f;
        } else {
            arrayList = arrayList5;
            f = 0.0f;
        }
        if (endFrame <= f) {
            endFrame = s99Var.getEndFrame();
        }
        arrayList.add(new pf8(s99Var, fValueOf, fValueOf, null, fNextDouble2, Float.valueOf(endFrame)));
        arrayList.add(new pf8(s99Var, fValueOf2, fValueOf2, null, endFrame, Float.valueOf(Float.MAX_VALUE)));
        if (strNextString2.endsWith(".ai") || "ai".equals(strNextString3)) {
            s99Var.addWarning("Convert your Illustrator layers to shape layers.");
        }
        return new yh8(arrayList3, s99Var, strNextString2, jNextInt, aVar, jNextInt2, strNextString, arrayList2, hxVar, iNextInt, iNextInt2, color, fNextDouble, fNextDouble3, iNextInt3, iNextInt4, exVarB, fxVar, arrayList, bVar2, uwVar, zNextBoolean, d81VarA, ck4VarA);
    }
}
