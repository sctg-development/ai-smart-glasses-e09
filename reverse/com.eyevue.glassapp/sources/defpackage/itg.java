package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
public final class itg {
    public static final String A = "data";
    public static final String A0 = "circle";
    public static final String B = "information";
    public static final String B0 = "filled";
    public static final String C = "";
    public static final String C0 = "open";
    public static final String D = "id";
    public static final String E = "style";
    public static final String F = "origin";
    public static final String G = "extent";
    public static final String H = "displayAlign";
    public static final String I = "backgroundColor";
    public static final String J = "fontStyle";
    public static final String K = "fontSize";
    public static final String L = "fontFamily";
    public static final String M = "fontWeight";
    public static final String N = "color";
    public static final String O = "ruby";
    public static final String P = "rubyPosition";
    public static final String Q = "textDecoration";
    public static final String R = "textAlign";
    public static final String S = "textCombine";
    public static final String T = "textEmphasis";
    public static final String U = "writingMode";
    public static final String V = "shear";
    public static final String W = "multiRowAlign";
    public static final String X = "container";
    public static final String Y = "base";
    public static final String Z = "baseContainer";
    public static final String a0 = "text";
    public static final String b0 = "textContainer";
    public static final String c0 = "delimiter";
    public static final String d0 = "before";
    public static final String e0 = "after";
    public static final String f0 = "outside";
    public static final String g0 = "linethrough";
    public static final String h0 = "nolinethrough";
    public static final String i0 = "underline";
    public static final String j0 = "nounderline";
    public static final String k0 = "italic";
    public static final String l0 = "bold";
    public static final String m0 = "left";
    public static final String n = "tt";
    public static final String n0 = "center";
    public static final String o = "head";
    public static final String o0 = "right";
    public static final String p = "body";
    public static final String p0 = "start";
    public static final String q = "div";
    public static final String q0 = "end";
    public static final String r = "p";
    public static final String r0 = "none";
    public static final String s = "span";
    public static final String s0 = "all";
    public static final String t = "br";
    public static final String t0 = "tb";
    public static final String u = "style";
    public static final String u0 = "tblr";
    public static final String v = "styling";
    public static final String v0 = "tbrl";
    public static final String w = "layout";
    public static final String w0 = "none";
    public static final String x = "region";
    public static final String x0 = "auto";
    public static final String y = "metadata";
    public static final String y0 = "dot";
    public static final String z = "image";
    public static final String z0 = "sesame";

    @l1b
    public final String a;

    @l1b
    public final String b;
    public final boolean c;
    public final long d;
    public final long e;

    @l1b
    public final mtg f;

    @l1b
    public final String[] g;
    public final String h;

    @l1b
    public final String i;

    @l1b
    public final itg j;
    public final HashMap<String, Integer> k;
    public final HashMap<String, Integer> l;
    public List<itg> m;

    private itg(@l1b String str, @l1b String str2, long j, long j2, @l1b mtg mtgVar, @l1b String[] strArr, String str3, @l1b String str4, @l1b itg itgVar) {
        this.a = str;
        this.b = str2;
        this.i = str4;
        this.f = mtgVar;
        this.g = strArr;
        this.c = str2 != null;
        this.d = j;
        this.e = j2;
        this.h = (String) r80.checkNotNull(str3);
        this.j = itgVar;
        this.k = new HashMap<>();
        this.l = new HashMap<>();
    }

    private void applyStyleToOutput(Map<String, mtg> map, d93.c cVar, int i, int i2, int i3) {
        mtg mtgVarResolveStyle = ltg.resolveStyle(this.f, this.g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) cVar.getText();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            cVar.setText(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (mtgVarResolveStyle != null) {
            ltg.applyStylesToSpan(spannableStringBuilder2, i, i2, mtgVarResolveStyle, this.j, map, i3);
            if ("p".equals(this.a)) {
                if (mtgVarResolveStyle.getShearPercentage() != Float.MAX_VALUE) {
                    cVar.setShearDegrees((mtgVarResolveStyle.getShearPercentage() * (-90.0f)) / 100.0f);
                }
                if (mtgVarResolveStyle.getTextAlign() != null) {
                    cVar.setTextAlignment(mtgVarResolveStyle.getTextAlign());
                }
                if (mtgVarResolveStyle.getMultiRowAlign() != null) {
                    cVar.setMultiRowAlignment(mtgVarResolveStyle.getMultiRowAlign());
                }
            }
        }
    }

    public static itg buildNode(@l1b String str, long j, long j2, @l1b mtg mtgVar, @l1b String[] strArr, String str2, @l1b String str3, @l1b itg itgVar) {
        return new itg(str, null, j, j2, mtgVar, strArr, str2, str3, itgVar);
    }

    public static itg buildTextNode(String str) {
        return new itg(null, ltg.a(str), ij1.b, ij1.b, null, null, "", null, null);
    }

    private static void cleanUpText(SpannableStringBuilder spannableStringBuilder) {
        for (jy3 jy3Var : (jy3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), jy3.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(jy3Var), spannableStringBuilder.getSpanEnd(jy3Var), "");
        }
        for (int i = 0; i < spannableStringBuilder.length(); i++) {
            if (spannableStringBuilder.charAt(i) == ' ') {
                int i2 = i + 1;
                int i3 = i2;
                while (i3 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i3) == ' ') {
                    i3++;
                }
                int i4 = i3 - i2;
                if (i4 > 0) {
                    spannableStringBuilder.delete(i, i4 + i);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i5 = 0; i5 < spannableStringBuilder.length() - 1; i5++) {
            if (spannableStringBuilder.charAt(i5) == '\n') {
                int i6 = i5 + 1;
                if (spannableStringBuilder.charAt(i6) == ' ') {
                    spannableStringBuilder.delete(i6, i5 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
            if (spannableStringBuilder.charAt(i7) == ' ') {
                int i8 = i7 + 1;
                if (spannableStringBuilder.charAt(i8) == '\n') {
                    spannableStringBuilder.delete(i7, i8);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    private void getEventTimes(TreeSet<Long> treeSet, boolean z2) {
        boolean zEquals = "p".equals(this.a);
        boolean zEquals2 = q.equals(this.a);
        if (z2 || zEquals || (zEquals2 && this.i != null)) {
            long j = this.d;
            if (j != ij1.b) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.e;
            if (j2 != ij1.b) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.m == null) {
            return;
        }
        for (int i = 0; i < this.m.size(); i++) {
            this.m.get(i).getEventTimes(treeSet, z2 || zEquals);
        }
    }

    private static SpannableStringBuilder getRegionOutputText(String str, Map<String, d93.c> map) {
        if (!map.containsKey(str)) {
            d93.c cVar = new d93.c();
            cVar.setText(new SpannableStringBuilder());
            map.put(str, cVar);
        }
        return (SpannableStringBuilder) r80.checkNotNull(map.get(str).getText());
    }

    private void traverseForImage(long j, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.h)) {
            str = this.h;
        }
        if (isActive(j) && q.equals(this.a) && this.i != null) {
            list.add(new Pair<>(str, this.i));
            return;
        }
        for (int i = 0; i < getChildCount(); i++) {
            getChild(i).traverseForImage(j, str, list);
        }
    }

    private void traverseForStyle(long j, Map<String, mtg> map, Map<String, ktg> map2, String str, Map<String, d93.c> map3) {
        int i;
        if (isActive(j)) {
            String str2 = "".equals(this.h) ? str : this.h;
            Iterator<Map.Entry<String, Integer>> it = this.l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                int iIntValue = this.k.containsKey(key) ? this.k.get(key).intValue() : 0;
                int iIntValue2 = next.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    applyStyleToOutput(map, (d93.c) r80.checkNotNull(map3.get(key)), iIntValue, iIntValue2, ((ktg) r80.checkNotNull(map2.get(str2))).j);
                }
            }
            for (i = 0; i < getChildCount(); i++) {
                getChild(i).traverseForStyle(j, map, map2, str2, map3);
            }
        }
    }

    private void traverseForText(long j, boolean z2, String str, Map<String, d93.c> map) {
        this.k.clear();
        this.l.clear();
        if ("metadata".equals(this.a)) {
            return;
        }
        if (!"".equals(this.h)) {
            str = this.h;
        }
        if (this.c && z2) {
            getRegionOutputText(str, map).append((CharSequence) r80.checkNotNull(this.b));
            return;
        }
        if ("br".equals(this.a) && z2) {
            getRegionOutputText(str, map).append('\n');
            return;
        }
        if (isActive(j)) {
            for (Map.Entry<String, d93.c> entry : map.entrySet()) {
                this.k.put(entry.getKey(), Integer.valueOf(((CharSequence) r80.checkNotNull(entry.getValue().getText())).length()));
            }
            boolean zEquals = "p".equals(this.a);
            for (int i = 0; i < getChildCount(); i++) {
                getChild(i).traverseForText(j, z2 || zEquals, str, map);
            }
            if (zEquals) {
                ltg.b(getRegionOutputText(str, map));
            }
            for (Map.Entry<String, d93.c> entry2 : map.entrySet()) {
                this.l.put(entry2.getKey(), Integer.valueOf(((CharSequence) r80.checkNotNull(entry2.getValue().getText())).length()));
            }
        }
    }

    public void addChild(itg itgVar) {
        if (this.m == null) {
            this.m = new ArrayList();
        }
        this.m.add(itgVar);
    }

    public itg getChild(int i) {
        List<itg> list = this.m;
        if (list != null) {
            return list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    public int getChildCount() {
        List<itg> list = this.m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<d93> getCues(long j, Map<String, mtg> map, Map<String, ktg> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        traverseForImage(j, this.h, arrayList);
        TreeMap treeMap = new TreeMap();
        traverseForText(j, false, this.h, treeMap);
        traverseForStyle(j, map, map2, this.h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                ktg ktgVar = (ktg) r80.checkNotNull(map2.get(pair.first));
                arrayList2.add(new d93.c().setBitmap(bitmapDecodeByteArray).setPosition(ktgVar.b).setPositionAnchor(0).setLine(ktgVar.c, 0).setLineAnchor(ktgVar.e).setSize(ktgVar.f).setBitmapHeight(ktgVar.g).setVerticalType(ktgVar.j).build());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            ktg ktgVar2 = (ktg) r80.checkNotNull(map2.get(entry.getKey()));
            d93.c cVar = (d93.c) entry.getValue();
            cleanUpText((SpannableStringBuilder) r80.checkNotNull(cVar.getText()));
            cVar.setLine(ktgVar2.c, ktgVar2.d);
            cVar.setLineAnchor(ktgVar2.e);
            cVar.setPosition(ktgVar2.b);
            cVar.setSize(ktgVar2.f);
            cVar.setTextSize(ktgVar2.i, ktgVar2.h);
            cVar.setVerticalType(ktgVar2.j);
            arrayList2.add(cVar.build());
        }
        return arrayList2;
    }

    public long[] getEventTimesUs() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i = 0;
        getEventTimes(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = it.next().longValue();
            i++;
        }
        return jArr;
    }

    @l1b
    public String[] getStyleIds() {
        return this.g;
    }

    public boolean isActive(long j) {
        long j2 = this.d;
        return (j2 == ij1.b && this.e == ij1.b) || (j2 <= j && this.e == ij1.b) || ((j2 == ij1.b && j < this.e) || (j2 <= j && j < this.e));
    }
}
