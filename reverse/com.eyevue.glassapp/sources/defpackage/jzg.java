package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "UStringsKt")
public final class jzg {
    @dza
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: toString-JSWoG40, reason: not valid java name */
    public static final String m2527toStringJSWoG40(long j, int i) {
        return b4h.ulongToString(j, pu1.checkRadix(i));
    }

    @dza
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: toString-LxnNnR4, reason: not valid java name */
    public static final String m2528toStringLxnNnR4(byte b, int i) {
        String string = Integer.toString(b & 255, pu1.checkRadix(i));
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @dza
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: toString-V7xB4Y4, reason: not valid java name */
    public static final String m2529toStringV7xB4Y4(int i, int i2) {
        return b4h.ulongToString(((long) i) & 4294967295L, pu1.checkRadix(i2));
    }

    @dza
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: toString-olVBNx4, reason: not valid java name */
    public static final String m2530toStringolVBNx4(short s, int i) {
        String string = Integer.toString(s & czg.d, pu1.checkRadix(i));
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final byte toUByte(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        axg uByteOrNull = toUByteOrNull(str);
        if (uByteOrNull != null) {
            return uByteOrNull.m852unboximpl();
        }
        tlf.numberFormatError(str);
        throw new bg8();
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    @k1b
    public static final axg toUByteOrNull(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        return toUByteOrNull(str, 10);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final int toUInt(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        qxg uIntOrNull = toUIntOrNull(str);
        if (uIntOrNull != null) {
            return uIntOrNull.m4081unboximpl();
        }
        tlf.numberFormatError(str);
        throw new bg8();
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    @k1b
    public static final qxg toUIntOrNull(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        return toUIntOrNull(str, 10);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final long toULong(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        iyg uLongOrNull = toULongOrNull(str);
        if (uLongOrNull != null) {
            return uLongOrNull.m2399unboximpl();
        }
        tlf.numberFormatError(str);
        throw new bg8();
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    @k1b
    public static final iyg toULongOrNull(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        return toULongOrNull(str, 10);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final short toUShort(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        czg uShortOrNull = toUShortOrNull(str);
        if (uShortOrNull != null) {
            return uShortOrNull.m1204unboximpl();
        }
        tlf.numberFormatError(str);
        throw new bg8();
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    @k1b
    public static final czg toUShortOrNull(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        return toUShortOrNull(str, 10);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final byte toUByte(@dza String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        axg uByteOrNull = toUByteOrNull(str, i);
        if (uByteOrNull != null) {
            return uByteOrNull.m852unboximpl();
        }
        tlf.numberFormatError(str);
        throw new bg8();
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    @k1b
    public static final axg toUByteOrNull(@dza String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        qxg uIntOrNull = toUIntOrNull(str, i);
        if (uIntOrNull == null) {
            return null;
        }
        int iM4081unboximpl = uIntOrNull.m4081unboximpl();
        if (Integer.compareUnsigned(iM4081unboximpl, qxg.m4029constructorimpl(255)) > 0) {
            return null;
        }
        return axg.m796boximpl(axg.m802constructorimpl((byte) iM4081unboximpl));
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final int toUInt(@dza String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        qxg uIntOrNull = toUIntOrNull(str, i);
        if (uIntOrNull != null) {
            return uIntOrNull.m4081unboximpl();
        }
        tlf.numberFormatError(str);
        throw new bg8();
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    @k1b
    public static final qxg toUIntOrNull(@dza String str, int i) {
        int i2;
        t08.checkNotNullParameter(str, "<this>");
        pu1.checkRadix(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        if (t08.compare((int) cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i2 = 0;
        }
        int iM4029constructorimpl = qxg.m4029constructorimpl(i);
        int iDivideUnsigned = 119304647;
        while (i2 < length) {
            int iDigitOf = pu1.digitOf(str.charAt(i2), i);
            if (iDigitOf < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i3, iDivideUnsigned) > 0) {
                if (iDivideUnsigned == 119304647) {
                    iDivideUnsigned = Integer.divideUnsigned(-1, iM4029constructorimpl);
                    if (Integer.compareUnsigned(i3, iDivideUnsigned) > 0) {
                    }
                }
                return null;
            }
            int iM4029constructorimpl2 = qxg.m4029constructorimpl(i3 * iM4029constructorimpl);
            int iM4029constructorimpl3 = qxg.m4029constructorimpl(qxg.m4029constructorimpl(iDigitOf) + iM4029constructorimpl2);
            if (Integer.compareUnsigned(iM4029constructorimpl3, iM4029constructorimpl2) < 0) {
                return null;
            }
            i2++;
            i3 = iM4029constructorimpl3;
        }
        return qxg.m4023boximpl(i3);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final long toULong(@dza String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        iyg uLongOrNull = toULongOrNull(str, i);
        if (uLongOrNull != null) {
            return uLongOrNull.m2399unboximpl();
        }
        tlf.numberFormatError(str);
        throw new bg8();
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    @k1b
    public static final iyg toULongOrNull(@dza String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        pu1.checkRadix(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (t08.compare((int) cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long jM2347constructorimpl = iyg.m2347constructorimpl(i);
        long j = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i2 < length) {
            int iDigitOf = pu1.digitOf(str.charAt(i2), i);
            if (iDigitOf < 0) {
                return null;
            }
            if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                if (jDivideUnsigned == 512409557603043100L) {
                    jDivideUnsigned = Long.divideUnsigned(-1L, jM2347constructorimpl);
                    if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                    }
                }
                return null;
            }
            long jM2347constructorimpl2 = iyg.m2347constructorimpl(j * jM2347constructorimpl);
            long jM2347constructorimpl3 = iyg.m2347constructorimpl(iyg.m2347constructorimpl(((long) qxg.m4029constructorimpl(iDigitOf)) & 4294967295L) + jM2347constructorimpl2);
            if (Long.compareUnsigned(jM2347constructorimpl3, jM2347constructorimpl2) < 0) {
                return null;
            }
            i2++;
            j = jM2347constructorimpl3;
        }
        return iyg.m2341boximpl(j);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final short toUShort(@dza String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        czg uShortOrNull = toUShortOrNull(str, i);
        if (uShortOrNull != null) {
            return uShortOrNull.m1204unboximpl();
        }
        tlf.numberFormatError(str);
        throw new bg8();
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    @k1b
    public static final czg toUShortOrNull(@dza String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        qxg uIntOrNull = toUIntOrNull(str, i);
        if (uIntOrNull == null) {
            return null;
        }
        int iM4081unboximpl = uIntOrNull.m4081unboximpl();
        if (Integer.compareUnsigned(iM4081unboximpl, qxg.m4029constructorimpl(65535)) > 0) {
            return null;
        }
        return czg.m1148boximpl(czg.m1154constructorimpl((short) iM4081unboximpl));
    }
}
