package defpackage;

import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class h71 {
    public static final String a = "jl_ota_auth";
    public static boolean b = false;
    public static boolean c = false;
    public static final int d = 0;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 8000;
    public static final int h = 3000;
    public static final int i = 20000;
    public static final int j = 6000;
    public static final int k = 40000;
    public static final int l = 20;
    public static final int m = 509;
    public static final int n = 0;
    public static final int o = 1;
    public static final int p = 2;
    public static final int q = 0;
    public static final int r = 1;
    public static final int s = 0;
    public static final int t = 1;
    public static final int u = 2;
    public static final int v = 4;
    public static final int w = 0;
    public static final int x = 1;
    public static final int y = 2;
    public static final UUID z = UUID.fromString("0000ae00-0000-1000-8000-00805F9B34FB");
    public static final UUID A = UUID.fromString("0000ae01-0000-1000-8000-00805F9B34FB");
    public static final UUID B = UUID.fromString("0000ae02-0000-1000-8000-00805F9B34FB");
    public static final UUID C = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
    public static final UUID D = UUID.fromString("0000111e-0000-1000-8000-00805F9B34FB");
    public static final UUID E = UUID.fromString("0000110b-0000-1000-8000-00805F9B34FB");
    public static final UUID F = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");

    public static String printProtocolType(int i2) {
        if (i2 == 0) {
            return "PROTOCOL_TYPE_BLE(0)";
        }
        if (i2 == 1) {
            return "PROTOCOL_TYPE_SPP(1)";
        }
        if (i2 == 2) {
            return "PROTOCOL_TYPE_GATT_OVER_BR_EDR(2)";
        }
        return "UNKNOWN_PROTOCOL_TYPE : " + i2;
    }
}
