package defpackage;

import android.graphics.Color;
import com.blankj.utilcode.util.l;

/* JADX INFO: loaded from: classes3.dex */
public final class ab2 {
    private ab2() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static int getColor(@ba2 int i) {
        return gx2.getColor(l.getApp(), i);
    }

    public static int getRandomColor() {
        return getRandomColor(true);
    }

    public static String int2ArgbString(@m92 int i) {
        String hexString = Integer.toHexString(i);
        while (hexString.length() < 6) {
            hexString = u33.l + hexString;
        }
        while (hexString.length() < 8) {
            hexString = "f" + hexString;
        }
        return "#" + hexString;
    }

    public static String int2RgbString(@m92 int i) {
        String hexString = Integer.toHexString(i & 16777215);
        while (hexString.length() < 6) {
            hexString = u33.l + hexString;
        }
        return "#" + hexString;
    }

    public static boolean isLightColor(@m92 int i) {
        return ((((double) Color.red(i)) * 0.299d) + (((double) Color.green(i)) * 0.587d)) + (((double) Color.blue(i)) * 0.114d) >= 127.5d;
    }

    public static int setAlphaComponent(@m92 int i, @nu7(from = 0, to = n5e.d) int i2) {
        return (i & 16777215) | (i2 << 24);
    }

    public static int setBlueComponent(@m92 int i, @nu7(from = 0, to = n5e.d) int i2) {
        return (i & (-256)) | i2;
    }

    public static int setGreenComponent(@m92 int i, @nu7(from = 0, to = n5e.d) int i2) {
        return (i & (-65281)) | (i2 << 8);
    }

    public static int setRedComponent(@m92 int i, @nu7(from = 0, to = n5e.d) int i2) {
        return (i & (-16711681)) | (i2 << 16);
    }

    public static int string2Int(@kya String str) {
        if (str != null) {
            return Color.parseColor(str);
        }
        throw new NullPointerException("Argument 'colorString' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static int getRandomColor(boolean z) {
        return (z ? ((int) (Math.random() * 256.0d)) << 24 : -16777216) | ((int) (Math.random() * 1.6777216E7d));
    }

    public static int setAlphaComponent(@m92 int i, @it5(from = 0.0d, to = 1.0d) float f) {
        return (i & 16777215) | (((int) ((f * 255.0f) + 0.5f)) << 24);
    }

    public static int setBlueComponent(@m92 int i, @it5(from = 0.0d, to = 1.0d) float f) {
        return (i & (-256)) | ((int) ((f * 255.0f) + 0.5f));
    }

    public static int setGreenComponent(@m92 int i, @it5(from = 0.0d, to = 1.0d) float f) {
        return (i & (-65281)) | (((int) ((f * 255.0f) + 0.5f)) << 8);
    }

    public static int setRedComponent(@m92 int i, @it5(from = 0.0d, to = 1.0d) float f) {
        return (i & (-16711681)) | (((int) ((f * 255.0f) + 0.5f)) << 16);
    }
}
