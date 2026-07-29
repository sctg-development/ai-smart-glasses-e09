package defpackage;

import android.os.Messenger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f7a {
    public static final int A = 1;
    public static final int B = 2;
    public static final int C = 3;
    public static final int D = 4;
    public static final int E = 5;
    public static final int F = 6;
    public static final int G = 7;
    public static final int H = 8;
    public static final String I = "error";
    public static final int J = 1;
    public static final int K = 2;
    public static final int L = 3;
    public static final int M = 4;
    public static final int N = 4;
    public static final int O = 1;
    public static final int P = 2;
    public static final int Q = 3;
    public static final int R = 3;
    public static final int S = 1;
    public static final String a = "android.media.MediaRouteProviderService";
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 5;
    public static final int g = 6;
    public static final int h = 7;
    public static final int i = 8;
    public static final int j = 9;
    public static final int k = 10;
    public static final int l = 11;
    public static final int m = 12;
    public static final int n = 13;
    public static final int o = 14;
    public static final String p = "routeId";
    public static final String q = "routeGroupId";
    public static final String r = "volume";
    public static final String s = "unselectReason";
    public static final String t = "memberRouteIds";
    public static final String u = "memberRouteId";
    public static final String v = "groupableTitle";
    public static final String w = "transferableTitle";
    public static final String x = "groupRoute";
    public static final String y = "dynamicRoutes";
    public static final int z = 0;

    private f7a() {
    }

    public static boolean isValidRemoteMessenger(Messenger messenger) {
        if (messenger == null) {
            return false;
        }
        try {
            return messenger.getBinder() != null;
        } catch (NullPointerException unused) {
            return false;
        }
    }
}
