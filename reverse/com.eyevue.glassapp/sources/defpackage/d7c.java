package defpackage;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
@nrf({"InlinedApi"})
public final class d7c {
    public static final String a = "CALENDAR";
    public static final String b = "CAMERA";
    public static final String c = "CONTACTS";
    public static final String d = "LOCATION";
    public static final String e = "MICROPHONE";
    public static final String f = "PHONE";
    public static final String g = "SENSORS";
    public static final String h = "SMS";
    public static final String i = "STORAGE";
    public static final String j = "ACTIVITY_RECOGNITION";
    public static final String[] k = {y6c.M, y6c.N};
    public static final String[] l = {y6c.F};
    public static final String[] m = {y6c.J, y6c.K, y6c.L};
    public static final String[] n = {y6c.H, y6c.I, "android.permission.ACCESS_BACKGROUND_LOCATION"};
    public static final String[] o = {y6c.G};
    public static final String[] p = {y6c.O, y6c.B, y6c.P, y6c.Q, y6c.R, y6c.S, y6c.T, y6c.U, y6c.C};
    public static final String[] q = {y6c.O, y6c.B, y6c.P, y6c.Q, y6c.R, y6c.S, y6c.T, y6c.U};
    public static final String[] r = {y6c.V};
    public static final String[] s = {y6c.W, y6c.X, y6c.Y, y6c.Z, y6c.a0};
    public static final String[] t = {y6c.D, y6c.E};
    public static final String[] u = {y6c.y};

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public static String[] getPermissions(String str) {
        if (str == null) {
            return new String[0];
        }
        switch (str) {
            case "LOCATION":
                return n;
            case "SENSORS":
                return r;
            case "STORAGE":
                return t;
            case "SMS":
                return s;
            case "PHONE":
                return p;
            case "ACTIVITY_RECOGNITION":
                return u;
            case "CONTACTS":
                return m;
            case "CALENDAR":
                return k;
            case "MICROPHONE":
                return o;
            case "CAMERA":
                return l;
            default:
                return new String[]{str};
        }
    }
}
