package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\n_Ranges.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Ranges.kt\nkotlin/ranges/RangesKt___RangesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1538:1\n1#2:1539\n*E\n"})
public class y6d extends x6d {
    @fb8(name = "byteRangeContains")
    @qz3(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @tz3(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean byteRangeContains(m32 m32Var, double d) {
        t08.checkNotNullParameter(m32Var, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(d);
        if (byteExactOrNull != null) {
            return m32Var.contains(byteExactOrNull);
        }
        return false;
    }

    @dza
    public static final <T extends Comparable<? super T>> T coerceAtLeast(@dza T t, @dza T t2) {
        t08.checkNotNullParameter(t, "<this>");
        t08.checkNotNullParameter(t2, "minimumValue");
        return t.compareTo(t2) < 0 ? t2 : t;
    }

    @dza
    public static final <T extends Comparable<? super T>> T coerceAtMost(@dza T t, @dza T t2) {
        t08.checkNotNullParameter(t, "<this>");
        t08.checkNotNullParameter(t2, "maximumValue");
        return t.compareTo(t2) > 0 ? t2 : t;
    }

    @dza
    public static final <T extends Comparable<? super T>> T coerceIn(@dza T t, @k1b T t2, @k1b T t3) {
        t08.checkNotNullParameter(t, "<this>");
        if (t2 == null || t3 == null) {
            if (t2 != null && t.compareTo(t2) < 0) {
                return t2;
            }
            if (t3 != null && t.compareTo(t3) > 0) {
                return t3;
            }
        } else {
            if (t2.compareTo(t3) > 0) {
                throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + t3 + " is less than minimum " + t2 + jo7.c);
            }
            if (t.compareTo(t2) < 0) {
                return t2;
            }
            if (t.compareTo(t3) > 0) {
                return t3;
            }
        }
        return t;
    }

    @bq7
    @nxe(version = "1.3")
    private static final boolean contains(lu7 lu7Var, Integer num) {
        t08.checkNotNullParameter(lu7Var, "<this>");
        return num != null && lu7Var.contains(num.intValue());
    }

    @fb8(name = "doubleRangeContains")
    @qz3(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @tz3(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean doubleRangeContains(m32 m32Var, byte b) {
        t08.checkNotNullParameter(m32Var, "<this>");
        return m32Var.contains(Double.valueOf(b));
    }

    @dza
    public static final ju7 downTo(int i, byte b) {
        return ju7.d.fromClosedRange(i, b, -1);
    }

    @nxe(version = "1.7")
    public static final int first(@dza ju7 ju7Var) {
        t08.checkNotNullParameter(ju7Var, "<this>");
        if (!ju7Var.isEmpty()) {
            return ju7Var.getFirst();
        }
        throw new NoSuchElementException("Progression " + ju7Var + " is empty.");
    }

    @nxe(version = "1.7")
    @k1b
    public static final Integer firstOrNull(@dza ju7 ju7Var) {
        t08.checkNotNullParameter(ju7Var, "<this>");
        if (ju7Var.isEmpty()) {
            return null;
        }
        return Integer.valueOf(ju7Var.getFirst());
    }

    @fb8(name = "floatRangeContains")
    @qz3(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @tz3(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean floatRangeContains(m32 m32Var, byte b) {
        t08.checkNotNullParameter(m32Var, "<this>");
        return m32Var.contains(Float.valueOf(b));
    }

    @fb8(name = "intRangeContains")
    public static final boolean intRangeContains(@dza m32<Integer> m32Var, byte b) {
        t08.checkNotNullParameter(m32Var, "<this>");
        return m32Var.contains(Integer.valueOf(b));
    }

    @nxe(version = "1.7")
    public static final int last(@dza ju7 ju7Var) {
        t08.checkNotNullParameter(ju7Var, "<this>");
        if (!ju7Var.isEmpty()) {
            return ju7Var.getLast();
        }
        throw new NoSuchElementException("Progression " + ju7Var + " is empty.");
    }

    @nxe(version = "1.7")
    @k1b
    public static final Integer lastOrNull(@dza ju7 ju7Var) {
        t08.checkNotNullParameter(ju7Var, "<this>");
        if (ju7Var.isEmpty()) {
            return null;
        }
        return Integer.valueOf(ju7Var.getLast());
    }

    @fb8(name = "longRangeContains")
    public static final boolean longRangeContains(@dza m32<Long> m32Var, byte b) {
        t08.checkNotNullParameter(m32Var, "<this>");
        return m32Var.contains(Long.valueOf(b));
    }

    @bq7
    @nxe(version = "1.3")
    private static final int random(lu7 lu7Var) {
        t08.checkNotNullParameter(lu7Var, "<this>");
        return random(lu7Var, j6d.a);
    }

    @bq7
    @nxe(version = "1.4")
    private static final Integer randomOrNull(lu7 lu7Var) {
        t08.checkNotNullParameter(lu7Var, "<this>");
        return randomOrNull(lu7Var, j6d.a);
    }

    @dza
    public static ju7 reversed(@dza ju7 ju7Var) {
        t08.checkNotNullParameter(ju7Var, "<this>");
        return ju7.d.fromClosedRange(ju7Var.getLast(), ju7Var.getFirst(), -ju7Var.getStep());
    }

    @fb8(name = "shortRangeContains")
    public static final boolean shortRangeContains(@dza m32<Short> m32Var, byte b) {
        t08.checkNotNullParameter(m32Var, "<this>");
        return m32Var.contains(Short.valueOf(b));
    }

    @dza
    public static ju7 step(@dza ju7 ju7Var, int i) {
        t08.checkNotNullParameter(ju7Var, "<this>");
        x6d.checkStepIsPositive(i > 0, Integer.valueOf(i));
        ju7.a aVar = ju7.d;
        int first = ju7Var.getFirst();
        int last = ju7Var.getLast();
        if (ju7Var.getStep() <= 0) {
            i = -i;
        }
        return aVar.fromClosedRange(first, last, i);
    }

    @k1b
    public static final Byte toByteExactOrNull(int i) {
        if (-128 > i || i >= 128) {
            return null;
        }
        return Byte.valueOf((byte) i);
    }

    @k1b
    public static final Integer toIntExactOrNull(long j) {
        if (-2147483648L > j || j >= 2147483648L) {
            return null;
        }
        return Integer.valueOf((int) j);
    }

    @k1b
    public static final Long toLongExactOrNull(double d) {
        if (-9.223372036854776E18d > d || d > 9.223372036854776E18d) {
            return null;
        }
        return Long.valueOf((long) d);
    }

    @k1b
    public static final Short toShortExactOrNull(int i) {
        if (-32768 > i || i >= 32768) {
            return null;
        }
        return Short.valueOf((short) i);
    }

    @dza
    public static final lu7 until(int i, byte b) {
        return new lu7(i, b - 1);
    }

    @fb8(name = "byteRangeContains")
    @qz3(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @tz3(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean byteRangeContains(m32 m32Var, float f) {
        t08.checkNotNullParameter(m32Var, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(f);
        if (byteExactOrNull != null) {
            return m32Var.contains(byteExactOrNull);
        }
        return false;
    }

    public static final byte coerceAtLeast(byte b, byte b2) {
        return b < b2 ? b2 : b;
    }

    public static final byte coerceAtMost(byte b, byte b2) {
        return b > b2 ? b2 : b;
    }

    @bq7
    @nxe(version = "1.3")
    private static final boolean contains(l89 l89Var, Long l) {
        t08.checkNotNullParameter(l89Var, "<this>");
        return l != null && l89Var.contains(l.longValue());
    }

    @fb8(name = "doubleRangeContains")
    public static final boolean doubleRangeContains(@dza m32<Double> m32Var, float f) {
        t08.checkNotNullParameter(m32Var, "<this>");
        return m32Var.contains(Double.valueOf(f));
    }

    @dza
    public static final j89 downTo(long j, byte b) {
        return j89.d.fromClosedRange(j, b, -1L);
    }

    @nxe(version = "1.7")
    @k1b
    public static final Long firstOrNull(@dza j89 j89Var) {
        t08.checkNotNullParameter(j89Var, "<this>");
        if (j89Var.isEmpty()) {
            return null;
        }
        return Long.valueOf(j89Var.getFirst());
    }

    @fb8(name = "floatRangeContains")
    public static final boolean floatRangeContains(@dza m32<Float> m32Var, double d) {
        t08.checkNotNullParameter(m32Var, "<this>");
        return m32Var.contains(Float.valueOf((float) d));
    }

    @fb8(name = "intRangeContains")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static final boolean intRangeContains(@dza tob<Integer> tobVar, byte b) {
        t08.checkNotNullParameter(tobVar, "<this>");
        return tobVar.contains(Integer.valueOf(b));
    }

    @nxe(version = "1.7")
    @k1b
    public static final Long lastOrNull(@dza j89 j89Var) {
        t08.checkNotNullParameter(j89Var, "<this>");
        if (j89Var.isEmpty()) {
            return null;
        }
        return Long.valueOf(j89Var.getLast());
    }

    @fb8(name = "longRangeContains")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static final boolean longRangeContains(@dza tob<Long> tobVar, byte b) {
        t08.checkNotNullParameter(tobVar, "<this>");
        return tobVar.contains(Long.valueOf(b));
    }

    @bq7
    @nxe(version = "1.3")
    private static final long random(l89 l89Var) {
        t08.checkNotNullParameter(l89Var, "<this>");
        return random(l89Var, j6d.a);
    }

    @bq7
    @nxe(version = "1.4")
    private static final Long randomOrNull(l89 l89Var) {
        t08.checkNotNullParameter(l89Var, "<this>");
        return randomOrNull(l89Var, j6d.a);
    }

    @dza
    public static final j89 reversed(@dza j89 j89Var) {
        t08.checkNotNullParameter(j89Var, "<this>");
        return j89.d.fromClosedRange(j89Var.getLast(), j89Var.getFirst(), -j89Var.getStep());
    }

    @fb8(name = "shortRangeContains")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static final boolean shortRangeContains(@dza tob<Short> tobVar, byte b) {
        t08.checkNotNullParameter(tobVar, "<this>");
        return tobVar.contains(Short.valueOf(b));
    }

    @k1b
    public static final Byte toByteExactOrNull(long j) {
        if (-128 > j || j >= 128) {
            return null;
        }
        return Byte.valueOf((byte) j);
    }

    @k1b
    public static final Integer toIntExactOrNull(double d) {
        if (-2.147483648E9d > d || d > 2.147483647E9d) {
            return null;
        }
        return Integer.valueOf((int) d);
    }

    @k1b
    public static final Long toLongExactOrNull(float f) {
        if (-9.223372E18f > f || f > 9.223372E18f) {
            return null;
        }
        return Long.valueOf((long) f);
    }

    @k1b
    public static final Short toShortExactOrNull(long j) {
        if (-32768 > j || j >= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID) {
            return null;
        }
        return Short.valueOf((short) j);
    }

    @dza
    public static final l89 until(long j, byte b) {
        return new l89(j, ((long) b) - 1);
    }

    @fb8(name = "byteRangeContains")
    public static final boolean byteRangeContains(@dza m32<Byte> m32Var, int i) {
        t08.checkNotNullParameter(m32Var, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(i);
        if (byteExactOrNull != null) {
            return m32Var.contains(byteExactOrNull);
        }
        return false;
    }

    public static final short coerceAtLeast(short s, short s2) {
        return s < s2 ? s2 : s;
    }

    public static final short coerceAtMost(short s, short s2) {
        return s > s2 ? s2 : s;
    }

    @bq7
    @nxe(version = "1.3")
    private static final boolean contains(xt1 xt1Var, Character ch) {
        t08.checkNotNullParameter(xt1Var, "<this>");
        return ch != null && xt1Var.contains(ch.charValue());
    }

    @fb8(name = "doubleRangeContains")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static final boolean doubleRangeContains(@dza tob<Double> tobVar, float f) {
        t08.checkNotNullParameter(tobVar, "<this>");
        return tobVar.contains(Double.valueOf(f));
    }

    @dza
    public static final ju7 downTo(byte b, byte b2) {
        return ju7.d.fromClosedRange(b, b2, -1);
    }

    @nxe(version = "1.7")
    @k1b
    public static final Character firstOrNull(@dza vt1 vt1Var) {
        t08.checkNotNullParameter(vt1Var, "<this>");
        if (vt1Var.isEmpty()) {
            return null;
        }
        return Character.valueOf(vt1Var.getFirst());
    }

    @fb8(name = "floatRangeContains")
    @qz3(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @tz3(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean floatRangeContains(m32 m32Var, int i) {
        t08.checkNotNullParameter(m32Var, "<this>");
        return m32Var.contains(Float.valueOf(i));
    }

    @fb8(name = "intRangeContains")
    @qz3(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @tz3(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean intRangeContains(m32 m32Var, double d) {
        t08.checkNotNullParameter(m32Var, "<this>");
        Integer intExactOrNull = toIntExactOrNull(d);
        if (intExactOrNull != null) {
            return m32Var.contains(intExactOrNull);
        }
        return false;
    }

    @nxe(version = "1.7")
    @k1b
    public static final Character lastOrNull(@dza vt1 vt1Var) {
        t08.checkNotNullParameter(vt1Var, "<this>");
        if (vt1Var.isEmpty()) {
            return null;
        }
        return Character.valueOf(vt1Var.getLast());
    }

    @fb8(name = "longRangeContains")
    @qz3(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @tz3(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean longRangeContains(m32 m32Var, double d) {
        t08.checkNotNullParameter(m32Var, "<this>");
        Long longExactOrNull = toLongExactOrNull(d);
        if (longExactOrNull != null) {
            return m32Var.contains(longExactOrNull);
        }
        return false;
    }

    @bq7
    @nxe(version = "1.3")
    private static final char random(xt1 xt1Var) {
        t08.checkNotNullParameter(xt1Var, "<this>");
        return random(xt1Var, j6d.a);
    }

    @bq7
    @nxe(version = "1.4")
    private static final Character randomOrNull(xt1 xt1Var) {
        t08.checkNotNullParameter(xt1Var, "<this>");
        return randomOrNull(xt1Var, j6d.a);
    }

    @dza
    public static final vt1 reversed(@dza vt1 vt1Var) {
        t08.checkNotNullParameter(vt1Var, "<this>");
        return vt1.d.fromClosedRange(vt1Var.getLast(), vt1Var.getFirst(), -vt1Var.getStep());
    }

    @fb8(name = "shortRangeContains")
    @qz3(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @tz3(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean shortRangeContains(m32 m32Var, double d) {
        t08.checkNotNullParameter(m32Var, "<this>");
        Short shortExactOrNull = toShortExactOrNull(d);
        if (shortExactOrNull != null) {
            return m32Var.contains(shortExactOrNull);
        }
        return false;
    }

    @dza
    public static final j89 step(@dza j89 j89Var, long j) {
        t08.checkNotNullParameter(j89Var, "<this>");
        x6d.checkStepIsPositive(j > 0, Long.valueOf(j));
        j89.a aVar = j89.d;
        long first = j89Var.getFirst();
        long last = j89Var.getLast();
        if (j89Var.getStep() <= 0) {
            j = -j;
        }
        return aVar.fromClosedRange(first, last, j);
    }

    @k1b
    public static final Byte toByteExactOrNull(short s) {
        if (-128 > s || s >= 128) {
            return null;
        }
        return Byte.valueOf((byte) s);
    }

    @k1b
    public static final Integer toIntExactOrNull(float f) {
        if (-2.1474836E9f > f || f > 2.1474836E9f) {
            return null;
        }
        return Integer.valueOf((int) f);
    }

    @k1b
    public static final Short toShortExactOrNull(double d) {
        if (-32768.0d > d || d > 32767.0d) {
            return null;
        }
        return Short.valueOf((short) d);
    }

    @dza
    public static final lu7 until(byte b, byte b2) {
        return new lu7(b, b2 - 1);
    }

    @fb8(name = "byteRangeContains")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static final boolean byteRangeContains(@dza tob<Byte> tobVar, int i) {
        t08.checkNotNullParameter(tobVar, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(i);
        if (byteExactOrNull != null) {
            return tobVar.contains(byteExactOrNull);
        }
        return false;
    }

    public static int coerceAtLeast(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    public static int coerceAtMost(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    @bq7
    private static final boolean contains(lu7 lu7Var, byte b) {
        t08.checkNotNullParameter(lu7Var, "<this>");
        return intRangeContains((m32<Integer>) lu7Var, b);
    }

    @fb8(name = "doubleRangeContains")
    @qz3(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @tz3(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean doubleRangeContains(m32 m32Var, int i) {
        t08.checkNotNullParameter(m32Var, "<this>");
        return m32Var.contains(Double.valueOf(i));
    }

    @dza
    public static final ju7 downTo(short s, byte b) {
        return ju7.d.fromClosedRange(s, b, -1);
    }

    @nxe(version = "1.7")
    public static final long first(@dza j89 j89Var) {
        t08.checkNotNullParameter(j89Var, "<this>");
        if (!j89Var.isEmpty()) {
            return j89Var.getFirst();
        }
        throw new NoSuchElementException("Progression " + j89Var + " is empty.");
    }

    @fb8(name = "floatRangeContains")
    @qz3(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @tz3(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean floatRangeContains(m32 m32Var, long j) {
        t08.checkNotNullParameter(m32Var, "<this>");
        return m32Var.contains(Float.valueOf(j));
    }

    @fb8(name = "intRangeContains")
    @qz3(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @tz3(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean intRangeContains(m32 m32Var, float f) {
        t08.checkNotNullParameter(m32Var, "<this>");
        Integer intExactOrNull = toIntExactOrNull(f);
        if (intExactOrNull != null) {
            return m32Var.contains(intExactOrNull);
        }
        return false;
    }

    @nxe(version = "1.7")
    public static final long last(@dza j89 j89Var) {
        t08.checkNotNullParameter(j89Var, "<this>");
        if (!j89Var.isEmpty()) {
            return j89Var.getLast();
        }
        throw new NoSuchElementException("Progression " + j89Var + " is empty.");
    }

    @fb8(name = "longRangeContains")
    @qz3(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @tz3(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean longRangeContains(m32 m32Var, float f) {
        t08.checkNotNullParameter(m32Var, "<this>");
        Long longExactOrNull = toLongExactOrNull(f);
        if (longExactOrNull != null) {
            return m32Var.contains(longExactOrNull);
        }
        return false;
    }

    @nxe(version = "1.3")
    public static final int random(@dza lu7 lu7Var, @dza j6d j6dVar) {
        t08.checkNotNullParameter(lu7Var, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        try {
            return l6d.nextInt(j6dVar, lu7Var);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @nxe(version = "1.4")
    @k1b
    public static final Integer randomOrNull(@dza lu7 lu7Var, @dza j6d j6dVar) {
        t08.checkNotNullParameter(lu7Var, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (lu7Var.isEmpty()) {
            return null;
        }
        return Integer.valueOf(l6d.nextInt(j6dVar, lu7Var));
    }

    @fb8(name = "shortRangeContains")
    @qz3(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @tz3(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean shortRangeContains(m32 m32Var, float f) {
        t08.checkNotNullParameter(m32Var, "<this>");
        Short shortExactOrNull = toShortExactOrNull(f);
        if (shortExactOrNull != null) {
            return m32Var.contains(shortExactOrNull);
        }
        return false;
    }

    @k1b
    public static final Byte toByteExactOrNull(double d) {
        if (-128.0d > d || d > 127.0d) {
            return null;
        }
        return Byte.valueOf((byte) d);
    }

    @k1b
    public static final Short toShortExactOrNull(float f) {
        if (-32768.0f > f || f > 32767.0f) {
            return null;
        }
        return Short.valueOf((short) f);
    }

    @dza
    public static final lu7 until(short s, byte b) {
        return new lu7(s, b - 1);
    }

    @fb8(name = "byteRangeContains")
    public static final boolean byteRangeContains(@dza m32<Byte> m32Var, long j) {
        t08.checkNotNullParameter(m32Var, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(j);
        if (byteExactOrNull != null) {
            return m32Var.contains(byteExactOrNull);
        }
        return false;
    }

    public static long coerceAtLeast(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    public static long coerceAtMost(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    @bq7
    private static final boolean contains(l89 l89Var, byte b) {
        t08.checkNotNullParameter(l89Var, "<this>");
        return longRangeContains((m32<Long>) l89Var, b);
    }

    @fb8(name = "doubleRangeContains")
    @qz3(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @tz3(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean doubleRangeContains(m32 m32Var, long j) {
        t08.checkNotNullParameter(m32Var, "<this>");
        return m32Var.contains(Double.valueOf(j));
    }

    @dza
    public static final vt1 downTo(char c, char c2) {
        return vt1.d.fromClosedRange(c, c2, -1);
    }

    @fb8(name = "floatRangeContains")
    @qz3(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @tz3(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean floatRangeContains(m32 m32Var, short s) {
        t08.checkNotNullParameter(m32Var, "<this>");
        return m32Var.contains(Float.valueOf(s));
    }

    @fb8(name = "intRangeContains")
    public static final boolean intRangeContains(@dza m32<Integer> m32Var, long j) {
        t08.checkNotNullParameter(m32Var, "<this>");
        Integer intExactOrNull = toIntExactOrNull(j);
        if (intExactOrNull != null) {
            return m32Var.contains(intExactOrNull);
        }
        return false;
    }

    @fb8(name = "longRangeContains")
    public static final boolean longRangeContains(@dza m32<Long> m32Var, int i) {
        t08.checkNotNullParameter(m32Var, "<this>");
        return m32Var.contains(Long.valueOf(i));
    }

    @fb8(name = "shortRangeContains")
    public static final boolean shortRangeContains(@dza m32<Short> m32Var, int i) {
        t08.checkNotNullParameter(m32Var, "<this>");
        Short shortExactOrNull = toShortExactOrNull(i);
        if (shortExactOrNull != null) {
            return m32Var.contains(shortExactOrNull);
        }
        return false;
    }

    @dza
    public static final vt1 step(@dza vt1 vt1Var, int i) {
        t08.checkNotNullParameter(vt1Var, "<this>");
        x6d.checkStepIsPositive(i > 0, Integer.valueOf(i));
        vt1.a aVar = vt1.d;
        char first = vt1Var.getFirst();
        char last = vt1Var.getLast();
        if (vt1Var.getStep() <= 0) {
            i = -i;
        }
        return aVar.fromClosedRange(first, last, i);
    }

    @k1b
    public static final Byte toByteExactOrNull(float f) {
        if (-128.0f > f || f > 127.0f) {
            return null;
        }
        return Byte.valueOf((byte) f);
    }

    @dza
    public static final xt1 until(char c, char c2) {
        return t08.compare((int) c2, 0) <= 0 ? xt1.e.getEMPTY() : new xt1(c, (char) (c2 - 1));
    }

    @fb8(name = "byteRangeContains")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static final boolean byteRangeContains(@dza tob<Byte> tobVar, long j) {
        t08.checkNotNullParameter(tobVar, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(j);
        if (byteExactOrNull != null) {
            return tobVar.contains(byteExactOrNull);
        }
        return false;
    }

    public static float coerceAtLeast(float f, float f2) {
        return f < f2 ? f2 : f;
    }

    public static float coerceAtMost(float f, float f2) {
        return f > f2 ? f2 : f;
    }

    @bq7
    private static final boolean contains(l89 l89Var, int i) {
        t08.checkNotNullParameter(l89Var, "<this>");
        return longRangeContains((m32<Long>) l89Var, i);
    }

    @fb8(name = "doubleRangeContains")
    @qz3(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @tz3(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    public static final /* synthetic */ boolean doubleRangeContains(m32 m32Var, short s) {
        t08.checkNotNullParameter(m32Var, "<this>");
        return m32Var.contains(Double.valueOf(s));
    }

    @dza
    public static ju7 downTo(int i, int i2) {
        return ju7.d.fromClosedRange(i, i2, -1);
    }

    @fb8(name = "intRangeContains")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static final boolean intRangeContains(@dza tob<Integer> tobVar, long j) {
        t08.checkNotNullParameter(tobVar, "<this>");
        Integer intExactOrNull = toIntExactOrNull(j);
        if (intExactOrNull != null) {
            return tobVar.contains(intExactOrNull);
        }
        return false;
    }

    @fb8(name = "longRangeContains")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static final boolean longRangeContains(@dza tob<Long> tobVar, int i) {
        t08.checkNotNullParameter(tobVar, "<this>");
        return tobVar.contains(Long.valueOf(i));
    }

    @nxe(version = "1.3")
    public static final long random(@dza l89 l89Var, @dza j6d j6dVar) {
        t08.checkNotNullParameter(l89Var, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        try {
            return l6d.nextLong(j6dVar, l89Var);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @nxe(version = "1.4")
    @k1b
    public static final Long randomOrNull(@dza l89 l89Var, @dza j6d j6dVar) {
        t08.checkNotNullParameter(l89Var, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (l89Var.isEmpty()) {
            return null;
        }
        return Long.valueOf(l6d.nextLong(j6dVar, l89Var));
    }

    @fb8(name = "shortRangeContains")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static final boolean shortRangeContains(@dza tob<Short> tobVar, int i) {
        t08.checkNotNullParameter(tobVar, "<this>");
        Short shortExactOrNull = toShortExactOrNull(i);
        if (shortExactOrNull != null) {
            return tobVar.contains(shortExactOrNull);
        }
        return false;
    }

    @fb8(name = "byteRangeContains")
    public static final boolean byteRangeContains(@dza m32<Byte> m32Var, short s) {
        t08.checkNotNullParameter(m32Var, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(s);
        if (byteExactOrNull != null) {
            return m32Var.contains(byteExactOrNull);
        }
        return false;
    }

    public static final double coerceAtLeast(double d, double d2) {
        return d < d2 ? d2 : d;
    }

    public static final double coerceAtMost(double d, double d2) {
        return d > d2 ? d2 : d;
    }

    public static final byte coerceIn(byte b, byte b2, byte b3) {
        if (b2 <= b3) {
            if (b < b2) {
                return b2;
            }
            return b > b3 ? b3 : b;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((int) b3) + " is less than minimum " + ((int) b2) + jo7.c);
    }

    @bq7
    private static final boolean contains(lu7 lu7Var, long j) {
        t08.checkNotNullParameter(lu7Var, "<this>");
        return intRangeContains((m32<Integer>) lu7Var, j);
    }

    @dza
    public static final j89 downTo(long j, int i) {
        return j89.d.fromClosedRange(j, i, -1L);
    }

    @nxe(version = "1.7")
    public static final char first(@dza vt1 vt1Var) {
        t08.checkNotNullParameter(vt1Var, "<this>");
        if (!vt1Var.isEmpty()) {
            return vt1Var.getFirst();
        }
        throw new NoSuchElementException("Progression " + vt1Var + " is empty.");
    }

    @fb8(name = "intRangeContains")
    public static final boolean intRangeContains(@dza m32<Integer> m32Var, short s) {
        t08.checkNotNullParameter(m32Var, "<this>");
        return m32Var.contains(Integer.valueOf(s));
    }

    @nxe(version = "1.7")
    public static final char last(@dza vt1 vt1Var) {
        t08.checkNotNullParameter(vt1Var, "<this>");
        if (!vt1Var.isEmpty()) {
            return vt1Var.getLast();
        }
        throw new NoSuchElementException("Progression " + vt1Var + " is empty.");
    }

    @fb8(name = "longRangeContains")
    public static final boolean longRangeContains(@dza m32<Long> m32Var, short s) {
        t08.checkNotNullParameter(m32Var, "<this>");
        return m32Var.contains(Long.valueOf(s));
    }

    @fb8(name = "shortRangeContains")
    public static final boolean shortRangeContains(@dza m32<Short> m32Var, long j) {
        t08.checkNotNullParameter(m32Var, "<this>");
        Short shortExactOrNull = toShortExactOrNull(j);
        if (shortExactOrNull != null) {
            return m32Var.contains(shortExactOrNull);
        }
        return false;
    }

    @dza
    public static lu7 until(int i, int i2) {
        if (i2 <= Integer.MIN_VALUE) {
            return lu7.e.getEMPTY();
        }
        return new lu7(i, i2 - 1);
    }

    @fb8(name = "byteRangeContains")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static final boolean byteRangeContains(@dza tob<Byte> tobVar, short s) {
        t08.checkNotNullParameter(tobVar, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(s);
        if (byteExactOrNull != null) {
            return tobVar.contains(byteExactOrNull);
        }
        return false;
    }

    public static final short coerceIn(short s, short s2, short s3) {
        if (s2 <= s3) {
            if (s < s2) {
                return s2;
            }
            return s > s3 ? s3 : s;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((int) s3) + " is less than minimum " + ((int) s2) + jo7.c);
    }

    @bq7
    private static final boolean contains(lu7 lu7Var, short s) {
        t08.checkNotNullParameter(lu7Var, "<this>");
        return intRangeContains((m32<Integer>) lu7Var, s);
    }

    @dza
    public static final ju7 downTo(byte b, int i) {
        return ju7.d.fromClosedRange(b, i, -1);
    }

    @fb8(name = "intRangeContains")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static final boolean intRangeContains(@dza tob<Integer> tobVar, short s) {
        t08.checkNotNullParameter(tobVar, "<this>");
        return tobVar.contains(Integer.valueOf(s));
    }

    @fb8(name = "longRangeContains")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static final boolean longRangeContains(@dza tob<Long> tobVar, short s) {
        t08.checkNotNullParameter(tobVar, "<this>");
        return tobVar.contains(Long.valueOf(s));
    }

    @nxe(version = "1.3")
    public static final char random(@dza xt1 xt1Var, @dza j6d j6dVar) {
        t08.checkNotNullParameter(xt1Var, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        try {
            return (char) j6dVar.nextInt(xt1Var.getFirst(), xt1Var.getLast() + 1);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character randomOrNull(@dza xt1 xt1Var, @dza j6d j6dVar) {
        t08.checkNotNullParameter(xt1Var, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (xt1Var.isEmpty()) {
            return null;
        }
        return Character.valueOf((char) j6dVar.nextInt(xt1Var.getFirst(), xt1Var.getLast() + 1));
    }

    @fb8(name = "shortRangeContains")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static final boolean shortRangeContains(@dza tob<Short> tobVar, long j) {
        t08.checkNotNullParameter(tobVar, "<this>");
        Short shortExactOrNull = toShortExactOrNull(j);
        if (shortExactOrNull != null) {
            return tobVar.contains(shortExactOrNull);
        }
        return false;
    }

    public static int coerceIn(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + jo7.c);
    }

    @bq7
    private static final boolean contains(l89 l89Var, short s) {
        t08.checkNotNullParameter(l89Var, "<this>");
        return longRangeContains((m32<Long>) l89Var, s);
    }

    @dza
    public static final ju7 downTo(short s, int i) {
        return ju7.d.fromClosedRange(s, i, -1);
    }

    @dza
    public static final l89 until(long j, int i) {
        return new l89(j, ((long) i) - 1);
    }

    public static long coerceIn(long j, long j2, long j3) {
        if (j2 <= j3) {
            if (j < j2) {
                return j2;
            }
            return j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + jo7.c);
    }

    @dza
    public static final j89 downTo(int i, long j) {
        return j89.d.fromClosedRange(i, j, -1L);
    }

    @dza
    public static final lu7 until(byte b, int i) {
        if (i <= Integer.MIN_VALUE) {
            return lu7.e.getEMPTY();
        }
        return new lu7(b, i - 1);
    }

    public static float coerceIn(float f, float f2, float f3) {
        if (f2 <= f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + jo7.c);
    }

    @dza
    public static final j89 downTo(long j, long j2) {
        return j89.d.fromClosedRange(j, j2, -1L);
    }

    public static double coerceIn(double d, double d2, double d3) {
        if (d2 <= d3) {
            if (d < d2) {
                return d2;
            }
            return d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + jo7.c);
    }

    @dza
    public static final j89 downTo(byte b, long j) {
        return j89.d.fromClosedRange(b, j, -1L);
    }

    @dza
    public static final lu7 until(short s, int i) {
        if (i <= Integer.MIN_VALUE) {
            return lu7.e.getEMPTY();
        }
        return new lu7(s, i - 1);
    }

    @dza
    @nxe(version = "1.1")
    public static <T extends Comparable<? super T>> T coerceIn(@dza T t, @dza l32<T> l32Var) {
        t08.checkNotNullParameter(t, "<this>");
        t08.checkNotNullParameter(l32Var, "range");
        if (!l32Var.isEmpty()) {
            if (!l32Var.lessThanOrEquals(t, l32Var.getStart()) || l32Var.lessThanOrEquals(l32Var.getStart(), t)) {
                return (!l32Var.lessThanOrEquals(l32Var.getEndInclusive(), t) || l32Var.lessThanOrEquals(t, l32Var.getEndInclusive())) ? t : l32Var.getEndInclusive();
            }
            return l32Var.getStart();
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + l32Var + jo7.c);
    }

    @dza
    public static final j89 downTo(short s, long j) {
        return j89.d.fromClosedRange(s, j, -1L);
    }

    @dza
    public static final ju7 downTo(int i, short s) {
        return ju7.d.fromClosedRange(i, s, -1);
    }

    @dza
    public static final l89 until(int i, long j) {
        if (j <= Long.MIN_VALUE) {
            return l89.e.getEMPTY();
        }
        return new l89(i, j - 1);
    }

    @dza
    public static final j89 downTo(long j, short s) {
        return j89.d.fromClosedRange(j, s, -1L);
    }

    @dza
    public static final ju7 downTo(byte b, short s) {
        return ju7.d.fromClosedRange(b, s, -1);
    }

    @dza
    public static final l89 until(long j, long j2) {
        if (j2 <= Long.MIN_VALUE) {
            return l89.e.getEMPTY();
        }
        return new l89(j, j2 - 1);
    }

    @dza
    public static final <T extends Comparable<? super T>> T coerceIn(@dza T t, @dza m32<T> m32Var) {
        t08.checkNotNullParameter(t, "<this>");
        t08.checkNotNullParameter(m32Var, "range");
        if (m32Var instanceof l32) {
            return (T) coerceIn((Comparable) t, (l32) m32Var);
        }
        if (!m32Var.isEmpty()) {
            if (t.compareTo(m32Var.getStart()) < 0) {
                return (T) m32Var.getStart();
            }
            return t.compareTo(m32Var.getEndInclusive()) > 0 ? (T) m32Var.getEndInclusive() : t;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + m32Var + jo7.c);
    }

    @dza
    public static final ju7 downTo(short s, short s2) {
        return ju7.d.fromClosedRange(s, s2, -1);
    }

    @dza
    public static final l89 until(byte b, long j) {
        if (j <= Long.MIN_VALUE) {
            return l89.e.getEMPTY();
        }
        return new l89(b, j - 1);
    }

    @dza
    public static final l89 until(short s, long j) {
        if (j <= Long.MIN_VALUE) {
            return l89.e.getEMPTY();
        }
        return new l89(s, j - 1);
    }

    @dza
    public static final lu7 until(int i, short s) {
        return new lu7(i, s - 1);
    }

    public static int coerceIn(int i, @dza m32<Integer> m32Var) {
        t08.checkNotNullParameter(m32Var, "range");
        if (m32Var instanceof l32) {
            return ((Number) coerceIn(Integer.valueOf(i), (l32<Integer>) m32Var)).intValue();
        }
        if (!m32Var.isEmpty()) {
            if (i < ((Number) m32Var.getStart()).intValue()) {
                return ((Number) m32Var.getStart()).intValue();
            }
            return i > ((Number) m32Var.getEndInclusive()).intValue() ? ((Number) m32Var.getEndInclusive()).intValue() : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + m32Var + jo7.c);
    }

    @dza
    public static final l89 until(long j, short s) {
        return new l89(j, ((long) s) - 1);
    }

    @dza
    public static final lu7 until(byte b, short s) {
        return new lu7(b, s - 1);
    }

    @dza
    public static final lu7 until(short s, short s2) {
        return new lu7(s, s2 - 1);
    }

    public static long coerceIn(long j, @dza m32<Long> m32Var) {
        t08.checkNotNullParameter(m32Var, "range");
        if (m32Var instanceof l32) {
            return ((Number) coerceIn(Long.valueOf(j), (l32<Long>) m32Var)).longValue();
        }
        if (!m32Var.isEmpty()) {
            if (j < ((Number) m32Var.getStart()).longValue()) {
                return ((Number) m32Var.getStart()).longValue();
            }
            return j > ((Number) m32Var.getEndInclusive()).longValue() ? ((Number) m32Var.getEndInclusive()).longValue() : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + m32Var + jo7.c);
    }
}
