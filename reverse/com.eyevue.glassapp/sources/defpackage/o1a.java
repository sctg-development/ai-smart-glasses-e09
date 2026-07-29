package defpackage;

import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class o1a {
    public static final String a = "AndroidXMedia3";
    public static final String b = "1.8.0";
    public static final String c = "AndroidXMedia3/1.8.0";
    public static final int d = 1008000300;
    public static final boolean e = true;
    public static final boolean f = true;
    public static final HashSet<String> g = new HashSet<>();
    public static String h = "media3.common";

    private o1a() {
    }

    public static synchronized void registerModule(String str) {
        if (g.add(str)) {
            h += ", " + str;
        }
    }

    public static synchronized String registeredModules() {
        return h;
    }
}
