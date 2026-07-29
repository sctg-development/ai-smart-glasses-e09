package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class fq6 {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 8;
    public static final int d = 19;
    public static final int e = 22;
    public static final int f = 62;
    public static final int g = 34;
    public static final int h = 256;
    public static final int i = 133;

    public static String parseConnectionError(int i2) {
        if (i2 == 0) {
            return "SUCCESS";
        }
        if (i2 == 1) {
            return "GATT CONN L2C FAILURE";
        }
        if (i2 == 8) {
            return "GATT CONN TIMEOUT";
        }
        if (i2 == 19) {
            return "GATT CONN TERMINATE PEER USER";
        }
        if (i2 == 22) {
            return "GATT CONN TERMINATE LOCAL HOST";
        }
        if (i2 == 34) {
            return "GATT CONN LMP TIMEOUT";
        }
        if (i2 == 62) {
            return "GATT CONN FAIL ESTABLISH";
        }
        if (i2 == 133) {
            return "GATT ERROR";
        }
        if (i2 == 256) {
            return "GATT CONN CANCEL ";
        }
        return "UNKNOWN (" + i2 + wja.d;
    }
}
