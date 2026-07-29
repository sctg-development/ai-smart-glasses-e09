package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class oad {
    public static final int a = 306783378;
    public static final int b = 613566756;
    public static final int c = -920350135;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 4;
    public static final int g = 8;
    public static final int h = 16;
    public static final int i = 32;
    public static final int j = 64;

    @dza
    public static final Object k = new Object();

    @o1d
    public static final int updateChangedFlags(int i2) {
        int i3 = 306783378 & i2;
        int i4 = 613566756 & i2;
        return (i2 & c) | (i4 >> 1) | i3 | ((i3 << 1) & i4);
    }
}
