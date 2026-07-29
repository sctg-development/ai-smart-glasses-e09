package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class y6c {
    public static final String A = "android.permission.ACCEPT_HANDOVER";
    public static final String B = "android.permission.READ_PHONE_NUMBERS";
    public static final String C = "android.permission.ANSWER_PHONE_CALLS";
    public static final String D = "android.permission.READ_EXTERNAL_STORAGE";
    public static final String E = "android.permission.WRITE_EXTERNAL_STORAGE";
    public static final String F = "android.permission.CAMERA";
    public static final String G = "android.permission.RECORD_AUDIO";
    public static final String H = "android.permission.ACCESS_FINE_LOCATION";
    public static final String I = "android.permission.ACCESS_COARSE_LOCATION";
    public static final String J = "android.permission.READ_CONTACTS";
    public static final String K = "android.permission.WRITE_CONTACTS";
    public static final String L = "android.permission.GET_ACCOUNTS";
    public static final String M = "android.permission.READ_CALENDAR";
    public static final String N = "android.permission.WRITE_CALENDAR";
    public static final String O = "android.permission.READ_PHONE_STATE";
    public static final String P = "android.permission.CALL_PHONE";
    public static final String Q = "android.permission.READ_CALL_LOG";
    public static final String R = "android.permission.WRITE_CALL_LOG";
    public static final String S = "com.android.voicemail.permission.ADD_VOICEMAIL";
    public static final String T = "android.permission.USE_SIP";
    public static final String U = "android.permission.PROCESS_OUTGOING_CALLS";
    public static final String V = "android.permission.BODY_SENSORS";
    public static final String W = "android.permission.SEND_SMS";
    public static final String X = "android.permission.RECEIVE_SMS";
    public static final String Y = "android.permission.READ_SMS";
    public static final String Z = "android.permission.RECEIVE_WAP_PUSH";
    public static final String a = "com.android.permission.GET_INSTALLED_APPS";
    public static final String a0 = "android.permission.RECEIVE_MMS";
    public static final String c = "android.permission.MANAGE_EXTERNAL_STORAGE";
    public static final String n = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED";
    public static final String o = "android.permission.POST_NOTIFICATIONS";
    public static final String p = "android.permission.NEARBY_WIFI_DEVICES";
    public static final String q = "android.permission.BODY_SENSORS_BACKGROUND";
    public static final String r = "android.permission.READ_MEDIA_IMAGES";
    public static final String s = "android.permission.READ_MEDIA_VIDEO";
    public static final String t = "android.permission.READ_MEDIA_AUDIO";
    public static final String u = "android.permission.BLUETOOTH_SCAN";
    public static final String v = "android.permission.BLUETOOTH_CONNECT";
    public static final String w = "android.permission.BLUETOOTH_ADVERTISE";
    public static final String x = "android.permission.ACCESS_BACKGROUND_LOCATION";
    public static final String y = "android.permission.ACTIVITY_RECOGNITION";
    public static final String z = "android.permission.ACCESS_MEDIA_LOCATION";
    public static final String d = "android.permission.REQUEST_INSTALL_PACKAGES";
    public static final String f = "android.permission.SYSTEM_ALERT_WINDOW";
    public static final String g = "android.permission.WRITE_SETTINGS";
    public static final String m = "android.permission.NOTIFICATION_SERVICE";
    public static final String j = "android.permission.PACKAGE_USAGE_STATS";
    public static final String b = "android.permission.SCHEDULE_EXACT_ALARM";
    public static final String k = "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE";
    public static final String i = "android.permission.ACCESS_NOTIFICATION_POLICY";
    public static final String h = "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS";
    public static final String l = "android.permission.BIND_VPN_SERVICE";
    public static final String e = "android.permission.PICTURE_IN_PICTURE";
    public static final String[] b0 = {"android.permission.MANAGE_EXTERNAL_STORAGE", d, f, g, m, j, b, k, i, h, l, e};

    public static final class a {
        public static final String[] a = {y6c.D, y6c.E};
        public static final String[] b = {y6c.M, y6c.N};
        public static final String[] c = {y6c.J, y6c.K, y6c.L};
        public static final String[] d = {y6c.u, y6c.v, y6c.w};
    }

    private y6c() {
    }

    public static int a(@kya String str) {
        if (r8c.i(str, n)) {
            return 34;
        }
        if (r8c.h(new String[]{o, p, q, r, s, t}, str)) {
            return 33;
        }
        if (r8c.h(new String[]{u, v, w}, str)) {
            return 31;
        }
        if (r8c.h(new String[]{"android.permission.ACCESS_BACKGROUND_LOCATION", y, z}, str)) {
            return 29;
        }
        if (r8c.i(str, A)) {
            return 28;
        }
        return r8c.h(new String[]{C, B}, str) ? 26 : 23;
    }

    public static int b(@kya String str) {
        return e(str) ? c(str) : a(str);
    }

    public static int c(@kya String str) {
        if (r8c.i(str, b)) {
            return 31;
        }
        if (r8c.i(str, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
            return 30;
        }
        if (r8c.i(str, d) || r8c.i(str, e)) {
            return 26;
        }
        if (r8c.i(str, f) || r8c.i(str, g) || r8c.i(str, h) || r8c.i(str, i)) {
            return 23;
        }
        if (r8c.i(str, j)) {
            return 21;
        }
        if (r8c.i(str, m)) {
            return 19;
        }
        if (r8c.i(str, k)) {
            return 18;
        }
        r8c.i(str, l);
        return 14;
    }

    public static boolean d(@kya String str) {
        return !r8c.h(new String[]{m, k, l, e}, str);
    }

    public static boolean e(@kya String str) {
        return r8c.h(b0, str);
    }
}
