package defpackage;

import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nColor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/Color\n+ 2 ColorSpaces.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaces\n+ 3 Float16.kt\nandroidx/compose/ui/graphics/Float16Kt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,723:1\n322#2:724\n649#3,12:725\n661#3,17:738\n649#3,12:755\n661#3,17:768\n649#3,12:785\n661#3,17:798\n22#4:737\n22#4:767\n22#4:797\n*S KotlinDebug\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/Color\n*L\n128#1:724\n164#1:725,12\n164#1:738,17\n186#1:755,12\n186#1:768,17\n208#1:785,12\n208#1:798,17\n164#1:737\n186#1:767\n208#1:797\n*E\n"})
@bk7
public final class e92 {

    @dza
    public static final a b = new a(null);
    public static final long c = p92.Color(4278190080L);
    public static final long d = p92.Color(4282664004L);
    public static final long e = p92.Color(4287137928L);
    public static final long f = p92.Color(4291611852L);
    public static final long g = p92.Color(4294967295L);
    public static final long h = p92.Color(4294901760L);
    public static final long i = p92.Color(4278255360L);
    public static final long j = p92.Color(4278190335L);
    public static final long k = p92.Color(4294967040L);
    public static final long l = p92.Color(4278255615L);
    public static final long m = p92.Color(4294902015L);
    public static final long n = p92.Color(0);
    public static final long o = p92.Color(0.0f, 0.0f, 0.0f, 0.0f, wa2.a.getUnspecified$ui_graphics_release());
    public final long a;

    @p9f({"SMAP\nColor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/Color$Companion\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/graphics/InlineClassHelperKt\n*L\n1#1,723:1\n33#2,7:724\n33#2,7:731\n*S KotlinDebug\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/Color$Companion\n*L\n349#1:724,7\n384#1:731,7\n*E\n"})
    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        /* JADX INFO: renamed from: getBlack-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m1595getBlack0d7_KjU$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getBlue-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m1596getBlue0d7_KjU$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getCyan-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m1597getCyan0d7_KjU$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getDarkGray-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m1598getDarkGray0d7_KjU$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getGray-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m1599getGray0d7_KjU$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getGreen-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m1600getGreen0d7_KjU$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getLightGray-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m1601getLightGray0d7_KjU$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getMagenta-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m1602getMagenta0d7_KjU$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getRed-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m1603getRed0d7_KjU$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getTransparent-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m1604getTransparent0d7_KjU$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getUnspecified-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m1605getUnspecified0d7_KjU$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getWhite-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m1606getWhite0d7_KjU$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getYellow-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m1607getYellow0d7_KjU$annotations() {
        }

        /* JADX INFO: renamed from: hsl-JlNiLsg$default, reason: not valid java name */
        public static /* synthetic */ long m1608hslJlNiLsg$default(a aVar, float f, float f2, float f3, float f4, vrd vrdVar, int i, Object obj) {
            if ((i & 8) != 0) {
                f4 = 1.0f;
            }
            float f5 = f4;
            if ((i & 16) != 0) {
                vrdVar = wa2.a.getSrgb();
            }
            return aVar.m1623hslJlNiLsg(f, f2, f3, f5, vrdVar);
        }

        private final float hslToRgbComponent(int i, float f, float f2, float f3) {
            float f4 = (i + (f / 30.0f)) % 12.0f;
            return f3 - ((f2 * Math.min(f3, 1.0f - f3)) * Math.max(-1.0f, Math.min(f4 - 3, Math.min(9 - f4, 1.0f))));
        }

        /* JADX INFO: renamed from: hsv-JlNiLsg$default, reason: not valid java name */
        public static /* synthetic */ long m1609hsvJlNiLsg$default(a aVar, float f, float f2, float f3, float f4, vrd vrdVar, int i, Object obj) {
            if ((i & 8) != 0) {
                f4 = 1.0f;
            }
            float f5 = f4;
            if ((i & 16) != 0) {
                vrdVar = wa2.a.getSrgb();
            }
            return aVar.m1624hsvJlNiLsg(f, f2, f3, f5, vrdVar);
        }

        private final float hsvToRgbComponent(int i, float f, float f2, float f3) {
            float f4 = (i + (f / 60.0f)) % 6.0f;
            return f3 - ((f2 * f3) * Math.max(0.0f, Math.min(f4, Math.min(4 - f4, 1.0f))));
        }

        /* JADX INFO: renamed from: getBlack-0d7_KjU, reason: not valid java name */
        public final long m1610getBlack0d7_KjU() {
            return e92.c;
        }

        /* JADX INFO: renamed from: getBlue-0d7_KjU, reason: not valid java name */
        public final long m1611getBlue0d7_KjU() {
            return e92.j;
        }

        /* JADX INFO: renamed from: getCyan-0d7_KjU, reason: not valid java name */
        public final long m1612getCyan0d7_KjU() {
            return e92.l;
        }

        /* JADX INFO: renamed from: getDarkGray-0d7_KjU, reason: not valid java name */
        public final long m1613getDarkGray0d7_KjU() {
            return e92.d;
        }

        /* JADX INFO: renamed from: getGray-0d7_KjU, reason: not valid java name */
        public final long m1614getGray0d7_KjU() {
            return e92.e;
        }

        /* JADX INFO: renamed from: getGreen-0d7_KjU, reason: not valid java name */
        public final long m1615getGreen0d7_KjU() {
            return e92.i;
        }

        /* JADX INFO: renamed from: getLightGray-0d7_KjU, reason: not valid java name */
        public final long m1616getLightGray0d7_KjU() {
            return e92.f;
        }

        /* JADX INFO: renamed from: getMagenta-0d7_KjU, reason: not valid java name */
        public final long m1617getMagenta0d7_KjU() {
            return e92.m;
        }

        /* JADX INFO: renamed from: getRed-0d7_KjU, reason: not valid java name */
        public final long m1618getRed0d7_KjU() {
            return e92.h;
        }

        /* JADX INFO: renamed from: getTransparent-0d7_KjU, reason: not valid java name */
        public final long m1619getTransparent0d7_KjU() {
            return e92.n;
        }

        /* JADX INFO: renamed from: getUnspecified-0d7_KjU, reason: not valid java name */
        public final long m1620getUnspecified0d7_KjU() {
            return e92.o;
        }

        /* JADX INFO: renamed from: getWhite-0d7_KjU, reason: not valid java name */
        public final long m1621getWhite0d7_KjU() {
            return e92.g;
        }

        /* JADX INFO: renamed from: getYellow-0d7_KjU, reason: not valid java name */
        public final long m1622getYellow0d7_KjU() {
            return e92.k;
        }

        /* JADX INFO: renamed from: hsl-JlNiLsg, reason: not valid java name */
        public final long m1623hslJlNiLsg(float f, float f2, float f3, float f4, @dza vrd vrdVar) {
            if (!(0.0f <= f && f <= 360.0f && 0.0f <= f2 && f2 <= 1.0f && 0.0f <= f3 && f3 <= 1.0f)) {
                np7.throwIllegalArgumentException("HSL (" + f + ", " + f2 + ", " + f3 + ") must be in range (0..360, 0..1, 0..1)");
            }
            return p92.Color(hslToRgbComponent(0, f, f2, f3), hslToRgbComponent(8, f, f2, f3), hslToRgbComponent(4, f, f2, f3), f4, vrdVar);
        }

        /* JADX INFO: renamed from: hsv-JlNiLsg, reason: not valid java name */
        public final long m1624hsvJlNiLsg(float f, float f2, float f3, float f4, @dza vrd vrdVar) {
            if (!(0.0f <= f && f <= 360.0f && 0.0f <= f2 && f2 <= 1.0f && 0.0f <= f3 && f3 <= 1.0f)) {
                np7.throwIllegalArgumentException("HSV (" + f + ", " + f2 + ", " + f3 + ") must be in range (0..360, 0..1, 0..1)");
            }
            return p92.Color(hsvToRgbComponent(5, f, f2, f3), hsvToRgbComponent(3, f, f2, f3), hsvToRgbComponent(1, f, f2, f3), f4, vrdVar);
        }

        private a() {
        }
    }

    private /* synthetic */ e92(long j2) {
        this.a = j2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ e92 m1574boximpl(long j2) {
        return new e92(j2);
    }

    @edf
    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final float m1575component1impl(long j2) {
        return m1590getRedimpl(j2);
    }

    @edf
    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final float m1576component2impl(long j2) {
        return m1589getGreenimpl(j2);
    }

    @edf
    /* JADX INFO: renamed from: component3-impl, reason: not valid java name */
    public static final float m1577component3impl(long j2) {
        return m1587getBlueimpl(j2);
    }

    @edf
    /* JADX INFO: renamed from: component4-impl, reason: not valid java name */
    public static final float m1578component4impl(long j2) {
        return m1586getAlphaimpl(j2);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: component5-impl, reason: not valid java name */
    public static final na2 m1579component5impl(long j2) {
        return m1588getColorSpaceimpl(j2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m1580constructorimpl(long j2) {
        return j2;
    }

    /* JADX INFO: renamed from: convert-vNxB06k, reason: not valid java name */
    public static final long m1581convertvNxB06k(long j2, @dza na2 na2Var) {
        return oa2.m3550connectYBCOT_4$default(m1588getColorSpaceimpl(j2), na2Var, 0, 2, null).mo938transformToColorl2rxGTc$ui_graphics_release(j2);
    }

    @edf
    /* JADX INFO: renamed from: copy-wmQWz5c, reason: not valid java name */
    public static final long m1582copywmQWz5c(long j2, float f2, float f3, float f4, float f5) {
        return p92.Color(f3, f4, f5, f2, m1588getColorSpaceimpl(j2));
    }

    /* JADX INFO: renamed from: copy-wmQWz5c$default, reason: not valid java name */
    public static /* synthetic */ long m1583copywmQWz5c$default(long j2, float f2, float f3, float f4, float f5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = m1586getAlphaimpl(j2);
        }
        float f6 = f2;
        if ((i2 & 2) != 0) {
            f3 = m1590getRedimpl(j2);
        }
        float f7 = f3;
        if ((i2 & 4) != 0) {
            f4 = m1589getGreenimpl(j2);
        }
        float f8 = f4;
        if ((i2 & 8) != 0) {
            f5 = m1587getBlueimpl(j2);
        }
        return m1582copywmQWz5c(j2, f6, f7, f8, f5);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1584equalsimpl(long j2, Object obj) {
        return (obj instanceof e92) && j2 == ((e92) obj).m1594unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1585equalsimpl0(long j2, long j3) {
        return iyg.m2354equalsimpl0(j2, j3);
    }

    @edf
    public static /* synthetic */ void getAlpha$annotations() {
    }

    /* JADX INFO: renamed from: getAlpha-impl, reason: not valid java name */
    public static final float m1586getAlphaimpl(long j2) {
        float fUlongToDouble;
        float f2;
        if (iyg.m2347constructorimpl(63 & j2) == 0) {
            fUlongToDouble = (float) b4h.ulongToDouble(iyg.m2347constructorimpl(iyg.m2347constructorimpl(j2 >>> 56) & 255));
            f2 = 255.0f;
        } else {
            fUlongToDouble = (float) b4h.ulongToDouble(iyg.m2347constructorimpl(iyg.m2347constructorimpl(j2 >>> 6) & 1023));
            f2 = 1023.0f;
        }
        return fUlongToDouble / f2;
    }

    @edf
    public static /* synthetic */ void getBlue$annotations() {
    }

    /* JADX INFO: renamed from: getBlue-impl, reason: not valid java name */
    public static final float m1587getBlueimpl(long j2) {
        int i2;
        int i3;
        int i4;
        if (iyg.m2347constructorimpl(63 & j2) == 0) {
            return ((float) b4h.ulongToDouble(iyg.m2347constructorimpl(iyg.m2347constructorimpl(j2 >>> 32) & 255))) / 255.0f;
        }
        short sM2347constructorimpl = (short) iyg.m2347constructorimpl(iyg.m2347constructorimpl(j2 >>> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
        int i5 = Short.MIN_VALUE & sM2347constructorimpl;
        int i6 = ((65535 & sM2347constructorimpl) >>> 10) & 31;
        int i7 = sM2347constructorimpl & 1023;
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
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + gs5.q) - gs5.r;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    @edf
    public static /* synthetic */ void getColorSpace$annotations() {
    }

    @dza
    /* JADX INFO: renamed from: getColorSpace-impl, reason: not valid java name */
    public static final na2 m1588getColorSpaceimpl(long j2) {
        wa2 wa2Var = wa2.a;
        return wa2Var.getColorSpacesArray$ui_graphics_release()[(int) iyg.m2347constructorimpl(j2 & 63)];
    }

    @edf
    public static /* synthetic */ void getGreen$annotations() {
    }

    /* JADX INFO: renamed from: getGreen-impl, reason: not valid java name */
    public static final float m1589getGreenimpl(long j2) {
        int i2;
        int i3;
        int i4;
        if (iyg.m2347constructorimpl(63 & j2) == 0) {
            return ((float) b4h.ulongToDouble(iyg.m2347constructorimpl(iyg.m2347constructorimpl(j2 >>> 40) & 255))) / 255.0f;
        }
        short sM2347constructorimpl = (short) iyg.m2347constructorimpl(iyg.m2347constructorimpl(j2 >>> 32) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
        int i5 = Short.MIN_VALUE & sM2347constructorimpl;
        int i6 = ((65535 & sM2347constructorimpl) >>> 10) & 31;
        int i7 = sM2347constructorimpl & 1023;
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
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + gs5.q) - gs5.r;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    @edf
    public static /* synthetic */ void getRed$annotations() {
    }

    /* JADX INFO: renamed from: getRed-impl, reason: not valid java name */
    public static final float m1590getRedimpl(long j2) {
        int i2;
        int i3;
        int i4;
        if (iyg.m2347constructorimpl(63 & j2) == 0) {
            return ((float) b4h.ulongToDouble(iyg.m2347constructorimpl(iyg.m2347constructorimpl(j2 >>> 48) & 255))) / 255.0f;
        }
        short sM2347constructorimpl = (short) iyg.m2347constructorimpl(iyg.m2347constructorimpl(j2 >>> 48) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
        int i5 = Short.MIN_VALUE & sM2347constructorimpl;
        int i6 = ((65535 & sM2347constructorimpl) >>> 10) & 31;
        int i7 = sM2347constructorimpl & 1023;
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
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + gs5.q) - gs5.r;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1591hashCodeimpl(long j2) {
        return iyg.m2359hashCodeimpl(j2);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1592toStringimpl(long j2) {
        return "Color(" + m1590getRedimpl(j2) + ", " + m1589getGreenimpl(j2) + ", " + m1587getBlueimpl(j2) + ", " + m1586getAlphaimpl(j2) + ", " + m1588getColorSpaceimpl(j2).getName() + ')';
    }

    public boolean equals(Object obj) {
        return m1584equalsimpl(this.a, obj);
    }

    /* JADX INFO: renamed from: getValue-s-VKNKU, reason: not valid java name */
    public final long m1593getValuesVKNKU() {
        return this.a;
    }

    public int hashCode() {
        return m1591hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m1592toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m1594unboximpl() {
        return this.a;
    }
}
