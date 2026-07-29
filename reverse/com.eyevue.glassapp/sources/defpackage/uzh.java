package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class uzh {
    public static final int A = 11;
    public static final int B = 5;
    public static final int C = 6;
    public static final int D = 93;
    public static final int E = 97;
    public static final int F = 23;
    public static final int G = 27;
    public static final int H = 88;
    public static final int I = 12;
    public static final int J = 22;
    public static final String f = "xiaoyuan";
    public static final String g = "miya";
    public static final String h = "xiaoyuan";
    public static final String i = "keshu";
    public static final String j = "";
    public static final String k = "mohita";
    public static final String l = "thuhien";
    public static final String m = "zhongcun";
    public static final String n = "lisa";
    public static final String o = "suparut";
    public static final String p = "christiane";
    public static final String q = "rania";
    public static final String r = "xiaoyue";
    public static final String s = "Pedro";
    public static final String t = "aurora";
    public static final int u = 1;
    public static final int v = 1;
    public static final int w = 6;
    public static final int x = 0;
    public static final int y = 8;
    public static final int z = 16;
    public String a = "xiaoyuan";
    public int b = 1;
    public int c = 50;
    public int d = 50;
    public int e = 100;

    public static List<qyb> getVCN() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new qyb("xiaoyan", "xiaoyan(中文)"));
        arrayList.add(new qyb("xiaofeng", "xiaofeng(中文)"));
        return arrayList;
    }

    public static String getVcn(int i2) {
        if (i2 == 0) {
            return "";
        }
        if (i2 == 8) {
            return k;
        }
        if (i2 == 16) {
            return g;
        }
        if (i2 == 27) {
            return o;
        }
        if (i2 == 88) {
            return q;
        }
        if (i2 == 93) {
            return p;
        }
        if (i2 == 97) {
            return n;
        }
        if (i2 == 5) {
            return m;
        }
        if (i2 == 6) {
            return i;
        }
        if (i2 == 11) {
            return l;
        }
        if (i2 == 12) {
            return r;
        }
        if (i2 != 22) {
            return i2 != 23 ? "xiaoyuan" : t;
        }
        return s;
    }

    public static List<qyb> getlanguage() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new qyb("1", "中文"));
        arrayList.add(new qyb("1", "中文"));
        return arrayList;
    }

    public static List<String> testTxt() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("你好，我叫晓燕，很高兴认识你。");
        arrayList.add("你好，我叫晓峰，很高兴认识你。");
        return arrayList;
    }
}
