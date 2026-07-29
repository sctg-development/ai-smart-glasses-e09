package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class q6h {
    public static final String d = "RepresentationID";
    public static final String e = "Number";
    public static final String f = "Bandwidth";
    public static final String g = "Time";
    public static final String h = "$$";
    public static final String i = "%01d";
    public static final int j = 1;
    public static final int k = 2;
    public static final int l = 3;
    public static final int m = 4;
    public final List<String> a;
    public final List<Integer> b;
    public final List<String> c;

    private q6h(List<String> list, List<Integer> list2, List<String> list3) {
        this.a = list;
        this.b = list2;
        this.c = list3;
    }

    public static q6h compile(String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        parseTemplate(str, arrayList, arrayList2, arrayList3);
        return new q6h(arrayList, arrayList2, arrayList3);
    }

    private static void parseTemplate(String str, List<String> list, List<Integer> list2, List<String> list3) {
        String strSubstring;
        list.add("");
        int length = 0;
        while (length < str.length()) {
            int iIndexOf = str.indexOf("$", length);
            if (iIndexOf == -1) {
                list.set(list2.size(), list.get(list2.size()) + str.substring(length));
                length = str.length();
            } else if (iIndexOf != length) {
                list.set(list2.size(), list.get(list2.size()) + str.substring(length, iIndexOf));
                length = iIndexOf;
            } else if (str.startsWith(h, length)) {
                list.set(list2.size(), list.get(list2.size()) + "$");
                length += 2;
            } else {
                list3.add("");
                int i2 = length + 1;
                int iIndexOf2 = str.indexOf("$", i2);
                String strSubstring2 = str.substring(i2, iIndexOf2);
                if (strSubstring2.equals(d)) {
                    list2.add(1);
                } else {
                    int iIndexOf3 = strSubstring2.indexOf("%0");
                    if (iIndexOf3 != -1) {
                        strSubstring = strSubstring2.substring(iIndexOf3);
                        if (!strSubstring.endsWith("d") && !strSubstring.endsWith("x") && !strSubstring.endsWith("X")) {
                            strSubstring = strSubstring + "d";
                        }
                        strSubstring2 = strSubstring2.substring(0, iIndexOf3);
                    } else {
                        strSubstring = i;
                    }
                    strSubstring2.hashCode();
                    switch (strSubstring2) {
                        case "Number":
                            list2.add(2);
                            break;
                        case "Time":
                            list2.add(4);
                            break;
                        case "Bandwidth":
                            list2.add(3);
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid template: " + str);
                    }
                    list3.set(list2.size() - 1, strSubstring);
                }
                list.add("");
                length = iIndexOf2 + 1;
            }
        }
    }

    public String buildUri(String str, long j2, int i2, long j3) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < this.b.size(); i3++) {
            sb.append(this.a.get(i3));
            if (this.b.get(i3).intValue() == 1) {
                sb.append(str);
            } else if (this.b.get(i3).intValue() == 2) {
                sb.append(String.format(Locale.US, this.c.get(i3), Long.valueOf(j2)));
            } else if (this.b.get(i3).intValue() == 3) {
                sb.append(String.format(Locale.US, this.c.get(i3), Integer.valueOf(i2)));
            } else if (this.b.get(i3).intValue() == 4) {
                sb.append(String.format(Locale.US, this.c.get(i3), Long.valueOf(j3)));
            }
        }
        sb.append(this.a.get(this.b.size()));
        return sb.toString();
    }
}
