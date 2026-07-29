package defpackage;

import com.blankj.utilcode.util.f;

/* JADX INFO: loaded from: classes5.dex */
public class ku1 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int[] h = getPossibleProperties();

    public ku1(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
    }

    @kya
    private int[] getPossibleProperties() {
        return new int[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g};
    }

    private static boolean propertiesIntContains(int i, int i2) {
        return (i & i2) != 0;
    }

    @kya
    private String propertyToString(int i) {
        if (i == this.b) {
            return s74.m1;
        }
        if (i == this.d) {
            return "WRITE";
        }
        if (i == this.c) {
            return "WRITE_NO_RESPONSE";
        }
        if (i == this.g) {
            return "SIGNED_WRITE";
        }
        if (i == this.f) {
            return "INDICATE";
        }
        if (i == this.a) {
            return "BROADCAST";
        }
        if (i == this.e) {
            return "NOTIFY";
        }
        if (i == 0) {
            return "";
        }
        zwd.e("Unknown property specified (%d)", Integer.valueOf(i));
        return "UNKNOWN (" + i + " -> check android.bluetooth.BluetoothGattCharacteristic)";
    }

    @kya
    public String propertiesIntToString(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("[ ");
        for (int i2 : this.h) {
            if (propertiesIntContains(i, i2)) {
                sb.append(propertyToString(i2));
                sb.append(f.z);
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
