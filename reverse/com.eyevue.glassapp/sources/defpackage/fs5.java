package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nFloat16.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Float16.kt\nandroidx/compose/ui/graphics/Float16\n+ 2 Float16.kt\nandroidx/compose/ui/graphics/Float16Kt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,716:1\n604#2,38:717\n649#2,12:755\n661#2,17:768\n591#2,4:785\n22#3:767\n*S KotlinDebug\n*F\n+ 1 Float16.kt\nandroidx/compose/ui/graphics/Float16\n*L\n97#1:717,38\n150#1:755,12\n150#1:768,17\n216#1:785,4\n150#1:767\n*E\n"})
public final class fs5 implements Comparable<fs5> {
    public static final int c = 16;
    public static final int e = 15;
    public static final int f = -14;
    public final short a;

    @dza
    public static final a b = new a(null);
    public static final short d = m1856constructorimpl((short) 5120);
    public static final short m = m1856constructorimpl((short) -1025);
    public static final short C = m1856constructorimpl((short) 31743);
    public static final short F = m1856constructorimpl(ote.y);
    public static final short H = m1856constructorimpl((short) 1);
    public static final short L = m1856constructorimpl((short) 32256);
    public static final short M = m1856constructorimpl((short) -1024);
    public static final short N = m1856constructorimpl(wre.b);
    public static final short Q = m1856constructorimpl((short) 31744);
    public static final short X = m1856constructorimpl((short) 0);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getEpsilon-slo4al4, reason: not valid java name */
        public final short m1883getEpsilonslo4al4() {
            return fs5.d;
        }

        /* JADX INFO: renamed from: getLowestValue-slo4al4, reason: not valid java name */
        public final short m1884getLowestValueslo4al4() {
            return fs5.m;
        }

        /* JADX INFO: renamed from: getMaxValue-slo4al4, reason: not valid java name */
        public final short m1885getMaxValueslo4al4() {
            return fs5.C;
        }

        /* JADX INFO: renamed from: getMinNormal-slo4al4, reason: not valid java name */
        public final short m1886getMinNormalslo4al4() {
            return fs5.F;
        }

        /* JADX INFO: renamed from: getMinValue-slo4al4, reason: not valid java name */
        public final short m1887getMinValueslo4al4() {
            return fs5.H;
        }

        /* JADX INFO: renamed from: getNaN-slo4al4, reason: not valid java name */
        public final short m1888getNaNslo4al4() {
            return fs5.L;
        }

        /* JADX INFO: renamed from: getNegativeInfinity-slo4al4, reason: not valid java name */
        public final short m1889getNegativeInfinityslo4al4() {
            return fs5.M;
        }

        /* JADX INFO: renamed from: getNegativeZero-slo4al4, reason: not valid java name */
        public final short m1890getNegativeZeroslo4al4() {
            return fs5.N;
        }

        /* JADX INFO: renamed from: getPositiveInfinity-slo4al4, reason: not valid java name */
        public final short m1891getPositiveInfinityslo4al4() {
            return fs5.Q;
        }

        /* JADX INFO: renamed from: getPositiveZero-slo4al4, reason: not valid java name */
        public final short m1892getPositiveZeroslo4al4() {
            return fs5.X;
        }

        private a() {
        }
    }

    private /* synthetic */ fs5(short s) {
        this.a = s;
    }

    /* JADX INFO: renamed from: absoluteValue-slo4al4, reason: not valid java name */
    public static final short m1850absoluteValueslo4al4(short s) {
        return m1856constructorimpl((short) (s & wre.c));
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ fs5 m1851boximpl(short s) {
        return new fs5(s);
    }

    /* JADX INFO: renamed from: ceil-slo4al4, reason: not valid java name */
    public static final short m1852ceilslo4al4(short s) {
        int i = 65535 & s;
        int i2 = s & wre.c;
        if (i2 < 15360) {
            i = ((-((~(i >> 15)) & (i2 == 0 ? 0 : 1))) & 15360) | (s & wre.b);
        } else if (i2 < 25600) {
            int i3 = (1 << (25 - (i2 >> 10))) - 1;
            i = (i + (((i >> 15) - 1) & i3)) & (~i3);
        }
        return m1856constructorimpl((short) i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static short m1856constructorimpl(short s) {
        return s;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1857equalsimpl(short s, Object obj) {
        return (obj instanceof fs5) && s == ((fs5) obj).m1882unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1858equalsimpl0(short s, short s2) {
        return s == s2;
    }

    /* JADX INFO: renamed from: floor-slo4al4, reason: not valid java name */
    public static final short m1859floorslo4al4(short s) {
        int i = s & czg.d;
        int i2 = s & wre.c;
        if (i2 < 15360) {
            i = (s & wre.b) | ((i <= 32768 ? 0 : 65535) & 15360);
        } else if (i2 < 25600) {
            int i3 = (1 << (25 - (i2 >> 10))) - 1;
            i = (i + ((-(i >> 15)) & i3)) & (~i3);
        }
        return m1856constructorimpl((short) i);
    }

    /* JADX INFO: renamed from: getExponent-impl, reason: not valid java name */
    public static final int m1860getExponentimpl(short s) {
        return ((s >>> 10) & 31) - 15;
    }

    /* JADX INFO: renamed from: getSign-slo4al4, reason: not valid java name */
    public static final short m1861getSignslo4al4(short s) {
        if (m1866isNaNimpl(s)) {
            return L;
        }
        if (m1853compareTo41bOqos(s, N) < 0) {
            return gs5.b;
        }
        return m1853compareTo41bOqos(s, X) > 0 ? gs5.a : s;
    }

    /* JADX INFO: renamed from: getSignificand-impl, reason: not valid java name */
    public static final int m1862getSignificandimpl(short s) {
        return s & 1023;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1863hashCodeimpl(short s) {
        return Short.hashCode(s);
    }

    /* JADX INFO: renamed from: isFinite-impl, reason: not valid java name */
    public static final boolean m1864isFiniteimpl(short s) {
        return (s & wre.c) != 31744;
    }

    /* JADX INFO: renamed from: isInfinite-impl, reason: not valid java name */
    public static final boolean m1865isInfiniteimpl(short s) {
        return (s & wre.c) == 31744;
    }

    /* JADX INFO: renamed from: isNaN-impl, reason: not valid java name */
    public static final boolean m1866isNaNimpl(short s) {
        return (s & wre.c) > 31744;
    }

    /* JADX INFO: renamed from: isNormalized-impl, reason: not valid java name */
    public static final boolean m1867isNormalizedimpl(short s) {
        int i = s & 31744;
        return (i == 0 || i == 31744) ? false : true;
    }

    /* JADX INFO: renamed from: round-slo4al4, reason: not valid java name */
    public static final short m1868roundslo4al4(short s) {
        int i = s & czg.d;
        int i2 = s & wre.c;
        if (i2 < 15360) {
            i = (s & wre.b) | ((i2 < 14336 ? 0 : 65535) & 15360);
        } else if (i2 < 25600) {
            int i3 = i2 >> 10;
            i = (i + (1 << (24 - i3))) & (~((1 << (25 - i3)) - 1));
        }
        return m1856constructorimpl((short) i);
    }

    /* JADX INFO: renamed from: toBits-impl, reason: not valid java name */
    public static final int m1869toBitsimpl(short s) {
        return m1866isNaNimpl(s) ? L : s & czg.d;
    }

    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    public static final byte m1870toByteimpl(short s) {
        return (byte) m1872toFloatimpl(s);
    }

    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    public static final double m1871toDoubleimpl(short s) {
        return m1872toFloatimpl(s);
    }

    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    public static final float m1872toFloatimpl(short s) {
        int i;
        int i2;
        int i3;
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + gs5.q) - gs5.r;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    @dza
    /* JADX INFO: renamed from: toHexString-impl, reason: not valid java name */
    public static final String m1873toHexStringimpl(short s) {
        StringBuilder sb = new StringBuilder();
        int i = 65535 & s;
        int i2 = i >>> 15;
        int i3 = (i >>> 10) & 31;
        int i4 = s & 1023;
        if (i3 != 31) {
            if (i2 == 1) {
                sb.append('-');
            }
            if (i3 != 0) {
                sb.append("0x1.");
                String string = Integer.toString(i4, pu1.checkRadix(16));
                t08.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
                sb.append(new med("0{2,}$").replaceFirst(string, ""));
                sb.append('p');
                sb.append(String.valueOf(i3 - 15));
            } else if (i4 == 0) {
                sb.append("0x0.0p0");
            } else {
                sb.append("0x0.");
                String string2 = Integer.toString(i4, pu1.checkRadix(16));
                t08.checkNotNullExpressionValue(string2, "toString(this, checkRadix(radix))");
                sb.append(new med("0{2,}$").replaceFirst(string2, ""));
                sb.append("p-14");
            }
        } else if (i4 == 0) {
            if (i2 != 0) {
                sb.append('-');
            }
            sb.append("Infinity");
        } else {
            sb.append("NaN");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    public static final int m1874toIntimpl(short s) {
        return (int) m1872toFloatimpl(s);
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    public static final long m1875toLongimpl(short s) {
        return (long) m1872toFloatimpl(s);
    }

    /* JADX INFO: renamed from: toRawBits-impl, reason: not valid java name */
    public static final int m1876toRawBitsimpl(short s) {
        return s & czg.d;
    }

    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    public static final short m1877toShortimpl(short s) {
        return (short) m1872toFloatimpl(s);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1878toStringimpl(short s) {
        return String.valueOf(m1872toFloatimpl(s));
    }

    /* JADX INFO: renamed from: trunc-slo4al4, reason: not valid java name */
    public static final short m1879truncslo4al4(short s) {
        int i = 65535 & s;
        int i2 = s & wre.c;
        if (i2 < 15360) {
            i = Short.MIN_VALUE & s;
        } else if (i2 < 25600) {
            i &= ~((1 << (25 - (i2 >> 10))) - 1);
        }
        return m1856constructorimpl((short) i);
    }

    /* JADX INFO: renamed from: withSign-qCeQghg, reason: not valid java name */
    public static final short m1880withSignqCeQghg(short s, short s2) {
        return m1856constructorimpl((short) ((s & wre.c) | (s2 & wre.b)));
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(fs5 fs5Var) {
        return m1881compareTo41bOqos(fs5Var.m1882unboximpl());
    }

    /* JADX INFO: renamed from: compareTo-41bOqos, reason: not valid java name */
    public int m1881compareTo41bOqos(short s) {
        return m1853compareTo41bOqos(this.a, s);
    }

    public boolean equals(Object obj) {
        return m1857equalsimpl(this.a, obj);
    }

    public final short getHalfValue() {
        return this.a;
    }

    public int hashCode() {
        return m1863hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m1878toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ short m1882unboximpl() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: compareTo-41bOqos, reason: not valid java name */
    public static int m1853compareTo41bOqos(short s, short s2) {
        if (m1866isNaNimpl(s)) {
            return !m1866isNaNimpl(s2) ? 1 : 0;
        }
        if (m1866isNaNimpl(s2)) {
            return -1;
        }
        return t08.compare((s & wre.b) != 0 ? 32768 - (s & czg.d) : s & czg.d, (s2 & wre.b) != 0 ? 32768 - (s2 & czg.d) : s2 & czg.d);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static short m1854constructorimpl(double d2) {
        return m1855constructorimpl((float) d2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static short m1855constructorimpl(float f2) {
        int i;
        int iFloatToRawIntBits = Float.floatToRawIntBits(f2);
        int i2 = iFloatToRawIntBits >>> 31;
        int i3 = (iFloatToRawIntBits >>> 23) & 255;
        int i4 = 8388607 & iFloatToRawIntBits;
        int i5 = 31;
        int i6 = 0;
        if (i3 != 255) {
            int i7 = i3 - 112;
            if (i7 >= 31) {
                i5 = 49;
            } else {
                if (i7 > 0) {
                    i6 = i4 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i = (((i7 << 10) | i6) + 1) | (i2 << 15);
                    } else {
                        i5 = i7;
                    }
                    return m1856constructorimpl((short) i);
                }
                if (i7 >= -10) {
                    int i8 = (8388608 | i4) >> (1 - i7);
                    if ((i8 & 4096) != 0) {
                        i8 += 8192;
                    }
                    i5 = 0;
                    i6 = i8 >> 13;
                } else {
                    i5 = 0;
                }
            }
        } else if (i4 != 0) {
            i6 = 512;
        }
        i = (i2 << 15) | (i5 << 10) | i6;
        return m1856constructorimpl((short) i);
    }
}
