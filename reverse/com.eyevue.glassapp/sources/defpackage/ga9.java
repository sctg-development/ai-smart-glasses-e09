package defpackage;

import android.graphics.Rect;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ga9 {
    public static final r98.a a = r98.a.of("w", w32.g, "ip", "op", dpg.f, "v", "layers", "assets", "fonts", "chars", "markers");
    public static r98.a b = r98.a.of("id", "layers", "w", w32.g, "p", tqh.x);
    public static final r98.a c = r98.a.of("list");
    public static final r98.a d = r98.a.of("cm", "tm", "dr");

    public static s99 parse(r98 r98Var) throws IOException {
        float fDpScale = h9h.dpScale();
        q89<yh8> q89Var = new q89<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        taf<jc6> tafVar = new taf<>();
        s99 s99Var = new s99();
        r98Var.beginObject();
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        int iNextInt = 0;
        int iNextInt2 = 0;
        while (r98Var.hasNext()) {
            switch (r98Var.selectName(a)) {
                case 0:
                    iNextInt = r98Var.nextInt();
                    continue;
                case 1:
                    iNextInt2 = r98Var.nextInt();
                    continue;
                case 2:
                    fNextDouble = (float) r98Var.nextDouble();
                    continue;
                case 3:
                    fNextDouble2 = ((float) r98Var.nextDouble()) - 0.01f;
                    break;
                case 4:
                    fNextDouble3 = (float) r98Var.nextDouble();
                    break;
                case 5:
                    String[] strArrSplit = r98Var.nextString().split("\\.");
                    if (!h9h.isAtLeastVersion(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        s99Var.addWarning("Lottie only supports bodymovin >= 4.4.0");
                        continue;
                    }
                    break;
                case 6:
                    parseLayers(r98Var, s99Var, arrayList, q89Var);
                    continue;
                case 7:
                    parseAssets(r98Var, s99Var, map, map2);
                    continue;
                case 8:
                    parseFonts(r98Var, map3);
                    continue;
                case 9:
                    parseChars(r98Var, s99Var, tafVar);
                    continue;
                case 10:
                    parseMarkers(r98Var, arrayList2);
                    continue;
                default:
                    r98Var.skipName();
                    r98Var.skipValue();
                    continue;
            }
            map3 = map3;
            arrayList2 = arrayList2;
        }
        s99Var.init(new Rect(0, 0, (int) (iNextInt * fDpScale), (int) (iNextInt2 * fDpScale)), fNextDouble, fNextDouble2, fNextDouble3, arrayList, q89Var, map, map2, tafVar, map3, arrayList2);
        return s99Var;
    }

    private static void parseAssets(r98 r98Var, s99 s99Var, Map<String, List<yh8>> map, Map<String, ab9> map2) throws IOException {
        r98Var.beginArray();
        while (r98Var.hasNext()) {
            ArrayList arrayList = new ArrayList();
            q89 q89Var = new q89();
            r98Var.beginObject();
            int iNextInt = 0;
            int iNextInt2 = 0;
            String strNextString = null;
            String strNextString2 = null;
            String strNextString3 = null;
            while (r98Var.hasNext()) {
                int iSelectName = r98Var.selectName(b);
                if (iSelectName == 0) {
                    strNextString = r98Var.nextString();
                } else if (iSelectName == 1) {
                    r98Var.beginArray();
                    while (r98Var.hasNext()) {
                        yh8 yh8Var = di8.parse(r98Var, s99Var);
                        q89Var.put(yh8Var.getId(), yh8Var);
                        arrayList.add(yh8Var);
                    }
                    r98Var.endArray();
                } else if (iSelectName == 2) {
                    iNextInt = r98Var.nextInt();
                } else if (iSelectName == 3) {
                    iNextInt2 = r98Var.nextInt();
                } else if (iSelectName == 4) {
                    strNextString2 = r98Var.nextString();
                } else if (iSelectName != 5) {
                    r98Var.skipName();
                    r98Var.skipValue();
                } else {
                    strNextString3 = r98Var.nextString();
                }
            }
            r98Var.endObject();
            if (strNextString2 != null) {
                ab9 ab9Var = new ab9(iNextInt, iNextInt2, strNextString, strNextString2, strNextString3);
                map2.put(ab9Var.getId(), ab9Var);
            } else {
                map.put(strNextString, arrayList);
            }
        }
        r98Var.endArray();
    }

    private static void parseChars(r98 r98Var, s99 s99Var, taf<jc6> tafVar) throws IOException {
        r98Var.beginArray();
        while (r98Var.hasNext()) {
            jc6 jc6VarA = kc6.a(r98Var, s99Var);
            tafVar.put(jc6VarA.hashCode(), jc6VarA);
        }
        r98Var.endArray();
    }

    private static void parseFonts(r98 r98Var, Map<String, gc6> map) throws IOException {
        r98Var.beginObject();
        while (r98Var.hasNext()) {
            if (r98Var.selectName(c) != 0) {
                r98Var.skipName();
                r98Var.skipValue();
            } else {
                r98Var.beginArray();
                while (r98Var.hasNext()) {
                    gc6 gc6VarA = yc6.a(r98Var);
                    map.put(gc6VarA.getName(), gc6VarA);
                }
                r98Var.endArray();
            }
        }
        r98Var.endObject();
    }

    private static void parseLayers(r98 r98Var, s99 s99Var, List<yh8> list, q89<yh8> q89Var) throws IOException {
        r98Var.beginArray();
        int i = 0;
        while (r98Var.hasNext()) {
            yh8 yh8Var = di8.parse(r98Var, s99Var);
            if (yh8Var.getLayerType() == yh8.a.IMAGE) {
                i++;
            }
            list.add(yh8Var);
            q89Var.put(yh8Var.getId(), yh8Var);
            if (i > 4) {
                v59.warning("You have " + i + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        r98Var.endArray();
    }

    private static void parseMarkers(r98 r98Var, List<wg9> list) throws IOException {
        r98Var.beginArray();
        while (r98Var.hasNext()) {
            r98Var.beginObject();
            float fNextDouble = 0.0f;
            String strNextString = null;
            float fNextDouble2 = 0.0f;
            while (r98Var.hasNext()) {
                int iSelectName = r98Var.selectName(d);
                if (iSelectName == 0) {
                    strNextString = r98Var.nextString();
                } else if (iSelectName == 1) {
                    fNextDouble = (float) r98Var.nextDouble();
                } else if (iSelectName != 2) {
                    r98Var.skipName();
                    r98Var.skipValue();
                } else {
                    fNextDouble2 = (float) r98Var.nextDouble();
                }
            }
            r98Var.endObject();
            list.add(new wg9(strNextString, fNextDouble, fNextDouble2));
        }
        r98Var.endArray();
    }
}
