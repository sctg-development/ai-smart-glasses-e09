package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class cff {
    public static final int A = 2;
    public static final int B = 3;
    public static final int C = 4;
    public static final int D = 5;
    public static final int E = 6;
    public static final int F = 7;
    public static final int G = 8;
    public static final int H = 9;
    public static final int I = 128;
    public static final int J = 254;
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 0;
    public static final int d = 3;

    @Deprecated
    public static final int e = 4;
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 3;
    public static final int j = 4;
    public static final int k = 5;
    public static final int l = 6;
    public static final int m = 7;
    public static final int n = 8;
    public static final int o = 0;
    public static final int p = 1;
    public static final int q = 0;
    public static final int r = 1;
    public static final int s = 2;
    public static final int t = 3;
    public static final int u = 4;
    public static final int v = 5;
    public static final int w = 6;
    public static final int x = 7;
    public static final int y = 0;
    public static final int z = 1;

    public static String printConnectionState(int i2) {
        if (i2 == 0) {
            return "CONNECTION_DISCONNECT(0)";
        }
        if (i2 == 1) {
            return "CONNECTION_OK(1)";
        }
        if (i2 == 2) {
            return "CONNECTION_FAILED(2)";
        }
        if (i2 != 3) {
            return i2 != 4 ? String.format(Locale.ENGLISH, "UNKNOWN STATE(%d)", Integer.valueOf(i2)) : "CONNECTION_CONNECTED(4)";
        }
        return "CONNECTION_CONNECTING(3)";
    }

    public static String printStatusCode(int i2) {
        switch (i2) {
            case 0:
                return "STATUS_SUCCESS(0)";
            case 1:
                return "STATUS_FAIL(1)";
            case 2:
                return "STATUS_UNKNOWN_COMMAND(2)";
            case 3:
                return "STATUS_BUSY(3)";
            case 4:
                return "STATUS_NO_RESOURCE(4)";
            case 5:
                return "STATUS_CRC_ERROR(5)";
            case 6:
                return "STATUS_ALL_DATA_CRC_ERROR(6)";
            case 7:
                return "STATUS_PARAMETER_ERROR(7)";
            case 8:
                return "STATUS_RESPONSE_DATA_OVER_LIMIT(8)";
            default:
                return "UNKNOWN STATUS : " + i2;
        }
    }
}
