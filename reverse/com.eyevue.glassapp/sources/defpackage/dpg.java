package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class dpg {
    public static String a = "6";
    public static final String b = "cn";
    public static final String c = "en";
    public static final String d = "ja";
    public static final String e = "ko";
    public static final String f = "fr";
    public static final String g = "es";
    public static final String h = "ru";
    public static final String i = "de";
    public static final String j = "vi";
    public static final String k = "th";
    public static final String l = "pt";
    public static final String m = "id";
    public static final String n = "hi";
    public static final String o = "ar";

    public static List<String> getLanguageSupport() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("cn");
        arrayList.add(c);
        arrayList.add(d);
        arrayList.add(e);
        arrayList.add(f);
        arrayList.add(g);
        arrayList.add(h);
        arrayList.add(i);
        arrayList.add(j);
        arrayList.add(k);
        arrayList.add(l);
        arrayList.add("id");
        arrayList.add(n);
        arrayList.add("ar");
        return arrayList;
    }
}
