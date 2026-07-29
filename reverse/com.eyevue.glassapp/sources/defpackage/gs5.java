package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFloat16.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Float16.kt\nandroidx/compose/ui/graphics/Float16Kt\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,716:1\n22#2:717\n22#2:718\n22#2:719\n*S KotlinDebug\n*F\n+ 1 Float16.kt\nandroidx/compose/ui/graphics/Float16Kt\n*L\n660#1:717\n677#1:718\n587#1:719\n*E\n"})
public final class gs5 {
    public static final int c = 15;
    public static final int d = 32768;
    public static final int e = 10;
    public static final int f = 31;
    public static final int g = 1023;
    public static final int h = 15;
    public static final int i = 32767;
    public static final int j = 31744;
    public static final int k = 31;
    public static final int l = 23;
    public static final int m = 255;
    public static final int n = 8388607;
    public static final int o = 127;
    public static final int p = 4194304;
    public static final short a = fs5.m1855constructorimpl(1.0f);
    public static final short b = fs5.m1855constructorimpl(-1.0f);
    public static final int q = 1056964608;
    public static final float r = Float.intBitsToFloat(q);

    public static final short floatToHalf(float f2) {
        int i2;
        int iFloatToRawIntBits = Float.floatToRawIntBits(f2);
        int i3 = iFloatToRawIntBits >>> 31;
        int i4 = (iFloatToRawIntBits >>> 23) & 255;
        int i5 = 8388607 & iFloatToRawIntBits;
        int i6 = 31;
        int i7 = 0;
        if (i4 != 255) {
            int i8 = i4 - 112;
            if (i8 >= 31) {
                i6 = 49;
            } else {
                if (i8 > 0) {
                    i7 = i5 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i2 = (((i8 << 10) | i7) + 1) | (i3 << 15);
                    } else {
                        i6 = i8;
                    }
                    return (short) i2;
                }
                if (i8 >= -10) {
                    int i9 = (8388608 | i5) >> (1 - i8);
                    if ((i9 & 4096) != 0) {
                        i9 += 8192;
                    }
                    i6 = 0;
                    i7 = i9 >> 13;
                } else {
                    i6 = 0;
                }
            }
        } else if (i5 != 0) {
            i7 = 512;
        }
        i2 = (i3 << 15) | (i6 << 10) | i7;
        return (short) i2;
    }

    public static final float halfToFloat(short s) {
        int i2;
        int i3;
        int i4;
        int i5 = Short.MIN_VALUE & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + q) - r;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    /* JADX INFO: renamed from: max-AoSsdG0, reason: not valid java name */
    public static final short m2009maxAoSsdG0(short s, short s2) {
        if (fs5.m1866isNaNimpl(s) || fs5.m1866isNaNimpl(s2)) {
            return fs5.b.m1888getNaNslo4al4();
        }
        return fs5.m1853compareTo41bOqos(s, s2) >= 0 ? s : s2;
    }

    /* JADX INFO: renamed from: min-AoSsdG0, reason: not valid java name */
    public static final short m2010minAoSsdG0(short s, short s2) {
        if (fs5.m1866isNaNimpl(s) || fs5.m1866isNaNimpl(s2)) {
            return fs5.b.m1888getNaNslo4al4();
        }
        return fs5.m1853compareTo41bOqos(s, s2) <= 0 ? s : s2;
    }

    private static final int toCompareValue(short s) {
        return (s & wre.b) != 0 ? 32768 - (s & czg.d) : s & czg.d;
    }
}
