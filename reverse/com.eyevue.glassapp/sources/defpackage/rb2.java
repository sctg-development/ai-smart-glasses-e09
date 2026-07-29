package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class rb2 {
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 3;
    public static final int d = 6;
    public static final int e = 11;
    public static final int f = 255;
    public static final int g = 225;
    public static final int h = 226;
    public static final int i = 227;
    public static final int j = 228;
    public static final int k = 229;
    public static final int l = 230;
    public static final int m = 231;
    public static final int n = 232;
    public static final int o = 209;
    public static final int p = 212;
    public static final int q = 240;
    public static final int r = 194;
    public static final int s = 195;
    public static final int t = 196;
    public static Map<Integer, xc7> u;

    public static Map<Integer, xc7> getValidCommandList() {
        Map<Integer, xc7> map = u;
        if (map == null || map.isEmpty()) {
            HashMap map2 = new HashMap();
            u = map2;
            map2.put(1, new cf3());
            u.put(2, new ts6());
            u.put(3, new vs6());
            u.put(6, new f74());
            u.put(11, new v0b());
            u.put(225, new arb());
            u.put(Integer.valueOf(h), new arb());
            u.put(Integer.valueOf(i), new arb());
            u.put(Integer.valueOf(j), new arb());
            u.put(Integer.valueOf(k), new arb());
            u.put(Integer.valueOf(l), new arb());
            u.put(231, new arb());
            u.put(Integer.valueOf(n), new arb());
            u.put(209, new loe());
            u.put(Integer.valueOf(p), new xr6());
            u.put(240, new q7d());
            u.put(255, new cc3());
            u.put(Integer.valueOf(r), new ytg());
            u.put(Integer.valueOf(s), new ytg());
            u.put(Integer.valueOf(t), new ytg());
        }
        return u;
    }

    public static boolean isValidCmd(int i2) {
        return getValidCommandList().containsKey(Integer.valueOf(i2));
    }
}
