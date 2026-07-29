package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@db8
@p9f({"SMAP\nDuration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Duration.kt\nkotlin/time/Duration\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1059:1\n38#1:1060\n38#1:1061\n38#1:1062\n38#1:1063\n38#1:1064\n501#1:1065\n518#1:1073\n170#2,6:1066\n1#3:1072\n*S KotlinDebug\n*F\n+ 1 Duration.kt\nkotlin/time/Duration\n*L\n39#1:1060\n40#1:1061\n275#1:1062\n295#1:1063\n479#1:1064\n728#1:1065\n819#1:1073\n770#1:1066,6\n*E\n"})
@noh(markerClass = {o65.class})
@nxe(version = "1.6")
public final class dl4 implements Comparable<dl4> {

    @dza
    public static final a b = new a(null);
    public static final long c = m1359constructorimpl(0);
    public static final long d = hl4.durationOfMillis(4611686018427387903L);
    public static final long e = hl4.durationOfMillis(-4611686018427387903L);
    public final long a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getDays-UwyO8pc, reason: not valid java name */
        private final long m1407getDaysUwyO8pc(int i) {
            return hl4.toDuration(i, nl4.DAYS);
        }

        @bq7
        /* JADX INFO: renamed from: getDays-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1409getDaysUwyO8pc$annotations(double d) {
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc, reason: not valid java name */
        private final long m1413getHoursUwyO8pc(int i) {
            return hl4.toDuration(i, nl4.HOURS);
        }

        @bq7
        /* JADX INFO: renamed from: getHours-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1415getHoursUwyO8pc$annotations(double d) {
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc, reason: not valid java name */
        private final long m1419getMicrosecondsUwyO8pc(int i) {
            return hl4.toDuration(i, nl4.MICROSECONDS);
        }

        @bq7
        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1421getMicrosecondsUwyO8pc$annotations(double d) {
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc, reason: not valid java name */
        private final long m1425getMillisecondsUwyO8pc(int i) {
            return hl4.toDuration(i, nl4.MILLISECONDS);
        }

        @bq7
        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1427getMillisecondsUwyO8pc$annotations(double d) {
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc, reason: not valid java name */
        private final long m1431getMinutesUwyO8pc(int i) {
            return hl4.toDuration(i, nl4.MINUTES);
        }

        @bq7
        /* JADX INFO: renamed from: getMinutes-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1433getMinutesUwyO8pc$annotations(double d) {
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc, reason: not valid java name */
        private final long m1437getNanosecondsUwyO8pc(int i) {
            return hl4.toDuration(i, nl4.NANOSECONDS);
        }

        @bq7
        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1439getNanosecondsUwyO8pc$annotations(double d) {
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc, reason: not valid java name */
        private final long m1443getSecondsUwyO8pc(int i) {
            return hl4.toDuration(i, nl4.SECONDS);
        }

        @bq7
        /* JADX INFO: renamed from: getSeconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1445getSecondsUwyO8pc$annotations(double d) {
        }

        @o65
        public final double convert(double d, @dza nl4 nl4Var, @dza nl4 nl4Var2) {
            t08.checkNotNullParameter(nl4Var, "sourceUnit");
            t08.checkNotNullParameter(nl4Var2, "targetUnit");
            return pl4.convertDurationUnit(d, nl4Var, nl4Var2);
        }

        /* JADX INFO: renamed from: getINFINITE-UwyO8pc, reason: not valid java name */
        public final long m1448getINFINITEUwyO8pc() {
            return dl4.d;
        }

        /* JADX INFO: renamed from: getNEG_INFINITE-UwyO8pc$kotlin_stdlib, reason: not valid java name */
        public final long m1449getNEG_INFINITEUwyO8pc$kotlin_stdlib() {
            return dl4.e;
        }

        /* JADX INFO: renamed from: getZERO-UwyO8pc, reason: not valid java name */
        public final long m1450getZEROUwyO8pc() {
            return dl4.c;
        }

        /* JADX INFO: renamed from: parse-UwyO8pc, reason: not valid java name */
        public final long m1451parseUwyO8pc(@dza String str) {
            t08.checkNotNullParameter(str, "value");
            try {
                return hl4.parseDuration(str, false);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid duration string format: '" + str + "'.", e);
            }
        }

        /* JADX INFO: renamed from: parseIsoString-UwyO8pc, reason: not valid java name */
        public final long m1452parseIsoStringUwyO8pc(@dza String str) {
            t08.checkNotNullParameter(str, "value");
            try {
                return hl4.parseDuration(str, true);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + str + "'.", e);
            }
        }

        @k1b
        /* JADX INFO: renamed from: parseIsoStringOrNull-FghU774, reason: not valid java name */
        public final dl4 m1453parseIsoStringOrNullFghU774(@dza String str) {
            t08.checkNotNullParameter(str, "value");
            try {
                return dl4.m1357boximpl(hl4.parseDuration(str, true));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        @k1b
        /* JADX INFO: renamed from: parseOrNull-FghU774, reason: not valid java name */
        public final dl4 m1454parseOrNullFghU774(@dza String str) {
            t08.checkNotNullParameter(str, "value");
            try {
                return dl4.m1357boximpl(hl4.parseDuration(str, false));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        private a() {
        }

        /* JADX INFO: renamed from: getDays-UwyO8pc, reason: not valid java name */
        private final long m1408getDaysUwyO8pc(long j) {
            return hl4.toDuration(j, nl4.DAYS);
        }

        @bq7
        /* JADX INFO: renamed from: getDays-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1410getDaysUwyO8pc$annotations(int i) {
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc, reason: not valid java name */
        private final long m1414getHoursUwyO8pc(long j) {
            return hl4.toDuration(j, nl4.HOURS);
        }

        @bq7
        /* JADX INFO: renamed from: getHours-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1416getHoursUwyO8pc$annotations(int i) {
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc, reason: not valid java name */
        private final long m1420getMicrosecondsUwyO8pc(long j) {
            return hl4.toDuration(j, nl4.MICROSECONDS);
        }

        @bq7
        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1422getMicrosecondsUwyO8pc$annotations(int i) {
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc, reason: not valid java name */
        private final long m1426getMillisecondsUwyO8pc(long j) {
            return hl4.toDuration(j, nl4.MILLISECONDS);
        }

        @bq7
        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1428getMillisecondsUwyO8pc$annotations(int i) {
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc, reason: not valid java name */
        private final long m1432getMinutesUwyO8pc(long j) {
            return hl4.toDuration(j, nl4.MINUTES);
        }

        @bq7
        /* JADX INFO: renamed from: getMinutes-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1434getMinutesUwyO8pc$annotations(int i) {
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc, reason: not valid java name */
        private final long m1438getNanosecondsUwyO8pc(long j) {
            return hl4.toDuration(j, nl4.NANOSECONDS);
        }

        @bq7
        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1440getNanosecondsUwyO8pc$annotations(int i) {
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc, reason: not valid java name */
        private final long m1444getSecondsUwyO8pc(long j) {
            return hl4.toDuration(j, nl4.SECONDS);
        }

        @bq7
        /* JADX INFO: renamed from: getSeconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1446getSecondsUwyO8pc$annotations(int i) {
        }

        /* JADX INFO: renamed from: getDays-UwyO8pc, reason: not valid java name */
        private final long m1406getDaysUwyO8pc(double d) {
            return hl4.toDuration(d, nl4.DAYS);
        }

        @bq7
        /* JADX INFO: renamed from: getDays-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1411getDaysUwyO8pc$annotations(long j) {
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc, reason: not valid java name */
        private final long m1412getHoursUwyO8pc(double d) {
            return hl4.toDuration(d, nl4.HOURS);
        }

        @bq7
        /* JADX INFO: renamed from: getHours-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1417getHoursUwyO8pc$annotations(long j) {
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc, reason: not valid java name */
        private final long m1418getMicrosecondsUwyO8pc(double d) {
            return hl4.toDuration(d, nl4.MICROSECONDS);
        }

        @bq7
        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1423getMicrosecondsUwyO8pc$annotations(long j) {
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc, reason: not valid java name */
        private final long m1424getMillisecondsUwyO8pc(double d) {
            return hl4.toDuration(d, nl4.MILLISECONDS);
        }

        @bq7
        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1429getMillisecondsUwyO8pc$annotations(long j) {
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc, reason: not valid java name */
        private final long m1430getMinutesUwyO8pc(double d) {
            return hl4.toDuration(d, nl4.MINUTES);
        }

        @bq7
        /* JADX INFO: renamed from: getMinutes-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1435getMinutesUwyO8pc$annotations(long j) {
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc, reason: not valid java name */
        private final long m1436getNanosecondsUwyO8pc(double d) {
            return hl4.toDuration(d, nl4.NANOSECONDS);
        }

        @bq7
        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1441getNanosecondsUwyO8pc$annotations(long j) {
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc, reason: not valid java name */
        private final long m1442getSecondsUwyO8pc(double d) {
            return hl4.toDuration(d, nl4.SECONDS);
        }

        @bq7
        /* JADX INFO: renamed from: getSeconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1447getSecondsUwyO8pc$annotations(long j) {
        }
    }

    private /* synthetic */ dl4(long j) {
        this.a = j;
    }

    /* JADX INFO: renamed from: addValuesMixedRanges-UwyO8pc, reason: not valid java name */
    private static final long m1355addValuesMixedRangesUwyO8pc(long j, long j2, long j3) {
        long jNanosToMillis = hl4.nanosToMillis(j3);
        long j4 = j2 + jNanosToMillis;
        if (-4611686018426L > j4 || j4 >= 4611686018427L) {
            return hl4.durationOfMillis(y6d.coerceIn(j4, -4611686018427387903L, 4611686018427387903L));
        }
        return hl4.durationOfNanos(hl4.millisToNanos(j4) + (j3 - hl4.millisToNanos(jNanosToMillis)));
    }

    /* JADX INFO: renamed from: appendFractional-impl, reason: not valid java name */
    private static final void m1356appendFractionalimpl(long j, StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append(jo7.c);
            String strPadStart = zlf.padStart(String.valueOf(i2), i3, '0');
            int i4 = -1;
            int length = strPadStart.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strPadStart.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) strPadStart, 0, ((i4 + 3) / 3) * 3);
                t08.checkNotNullExpressionValue(sb, "append(...)");
            } else {
                sb.append((CharSequence) strPadStart, 0, i6);
                t08.checkNotNullExpressionValue(sb, "append(...)");
            }
        }
        sb.append(str);
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ dl4 m1357boximpl(long j) {
        return new dl4(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m1359constructorimpl(long j) {
        if (gl4.getDurationAssertionsEnabled()) {
            if (m1383isInNanosimpl(j)) {
                long jM1379getValueimpl = m1379getValueimpl(j);
                if (-4611686018426999999L > jM1379getValueimpl || jM1379getValueimpl >= 4611686018427000000L) {
                    throw new AssertionError(m1379getValueimpl(j) + " ns is out of nanoseconds range");
                }
            } else {
                long jM1379getValueimpl2 = m1379getValueimpl(j);
                if (-4611686018427387903L > jM1379getValueimpl2 || jM1379getValueimpl2 >= 4611686018427387904L) {
                    throw new AssertionError(m1379getValueimpl(j) + " ms is out of milliseconds range");
                }
                long jM1379getValueimpl3 = m1379getValueimpl(j);
                if (-4611686018426L <= jM1379getValueimpl3 && jM1379getValueimpl3 < 4611686018427L) {
                    throw new AssertionError(m1379getValueimpl(j) + " ms is denormalized");
                }
            }
        }
        return j;
    }

    /* JADX INFO: renamed from: div-LRDsOJo, reason: not valid java name */
    public static final double m1360divLRDsOJo(long j, long j2) {
        nl4 nl4Var = (nl4) xd2.maxOf(m1377getStorageUnitimpl(j), m1377getStorageUnitimpl(j2));
        return m1395toDoubleimpl(j, nl4Var) / m1395toDoubleimpl(j2, nl4Var);
    }

    /* JADX INFO: renamed from: div-UwyO8pc, reason: not valid java name */
    public static final long m1362divUwyO8pc(long j, int i) {
        if (i == 0) {
            if (m1386isPositiveimpl(j)) {
                return d;
            }
            if (m1385isNegativeimpl(j)) {
                return e;
            }
            throw new IllegalArgumentException("Dividing zero duration by zero yields an undefined result.");
        }
        if (m1383isInNanosimpl(j)) {
            return hl4.durationOfNanos(m1379getValueimpl(j) / ((long) i));
        }
        if (m1384isInfiniteimpl(j)) {
            return m1390timesUwyO8pc(j, fq9.getSign(i));
        }
        long j2 = i;
        long jM1379getValueimpl = m1379getValueimpl(j) / j2;
        if (-4611686018426L > jM1379getValueimpl || jM1379getValueimpl >= 4611686018427L) {
            return hl4.durationOfMillis(jM1379getValueimpl);
        }
        return hl4.durationOfNanos(hl4.millisToNanos(jM1379getValueimpl) + (hl4.millisToNanos(m1379getValueimpl(j) - (jM1379getValueimpl * j2)) / j2));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1363equalsimpl(long j, Object obj) {
        return (obj instanceof dl4) && j == ((dl4) obj).m1405unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1364equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: getAbsoluteValue-UwyO8pc, reason: not valid java name */
    public static final long m1365getAbsoluteValueUwyO8pc(long j) {
        return m1385isNegativeimpl(j) ? m1403unaryMinusUwyO8pc(j) : j;
    }

    @o1d
    public static /* synthetic */ void getHoursComponent$annotations() {
    }

    /* JADX INFO: renamed from: getHoursComponent-impl, reason: not valid java name */
    public static final int m1366getHoursComponentimpl(long j) {
        if (m1384isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m1368getInWholeHoursimpl(j) % ((long) 24));
    }

    /* JADX INFO: renamed from: getInWholeDays-impl, reason: not valid java name */
    public static final long m1367getInWholeDaysimpl(long j) {
        return m1398toLongimpl(j, nl4.DAYS);
    }

    /* JADX INFO: renamed from: getInWholeHours-impl, reason: not valid java name */
    public static final long m1368getInWholeHoursimpl(long j) {
        return m1398toLongimpl(j, nl4.HOURS);
    }

    /* JADX INFO: renamed from: getInWholeMicroseconds-impl, reason: not valid java name */
    public static final long m1369getInWholeMicrosecondsimpl(long j) {
        return m1398toLongimpl(j, nl4.MICROSECONDS);
    }

    /* JADX INFO: renamed from: getInWholeMilliseconds-impl, reason: not valid java name */
    public static final long m1370getInWholeMillisecondsimpl(long j) {
        return (m1382isInMillisimpl(j) && m1381isFiniteimpl(j)) ? m1379getValueimpl(j) : m1398toLongimpl(j, nl4.MILLISECONDS);
    }

    /* JADX INFO: renamed from: getInWholeMinutes-impl, reason: not valid java name */
    public static final long m1371getInWholeMinutesimpl(long j) {
        return m1398toLongimpl(j, nl4.MINUTES);
    }

    /* JADX INFO: renamed from: getInWholeNanoseconds-impl, reason: not valid java name */
    public static final long m1372getInWholeNanosecondsimpl(long j) {
        long jM1379getValueimpl = m1379getValueimpl(j);
        if (m1383isInNanosimpl(j)) {
            return jM1379getValueimpl;
        }
        if (jM1379getValueimpl > 9223372036854L) {
            return Long.MAX_VALUE;
        }
        if (jM1379getValueimpl < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        return hl4.millisToNanos(jM1379getValueimpl);
    }

    /* JADX INFO: renamed from: getInWholeSeconds-impl, reason: not valid java name */
    public static final long m1373getInWholeSecondsimpl(long j) {
        return m1398toLongimpl(j, nl4.SECONDS);
    }

    @o1d
    public static /* synthetic */ void getMinutesComponent$annotations() {
    }

    /* JADX INFO: renamed from: getMinutesComponent-impl, reason: not valid java name */
    public static final int m1374getMinutesComponentimpl(long j) {
        if (m1384isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m1371getInWholeMinutesimpl(j) % ((long) 60));
    }

    @o1d
    public static /* synthetic */ void getNanosecondsComponent$annotations() {
    }

    /* JADX INFO: renamed from: getNanosecondsComponent-impl, reason: not valid java name */
    public static final int m1375getNanosecondsComponentimpl(long j) {
        if (m1384isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m1382isInMillisimpl(j) ? hl4.millisToNanos(m1379getValueimpl(j) % ((long) 1000)) : m1379getValueimpl(j) % ((long) 1000000000));
    }

    @o1d
    public static /* synthetic */ void getSecondsComponent$annotations() {
    }

    /* JADX INFO: renamed from: getSecondsComponent-impl, reason: not valid java name */
    public static final int m1376getSecondsComponentimpl(long j) {
        if (m1384isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m1373getInWholeSecondsimpl(j) % ((long) 60));
    }

    /* JADX INFO: renamed from: getStorageUnit-impl, reason: not valid java name */
    private static final nl4 m1377getStorageUnitimpl(long j) {
        return m1383isInNanosimpl(j) ? nl4.NANOSECONDS : nl4.MILLISECONDS;
    }

    /* JADX INFO: renamed from: getUnitDiscriminator-impl, reason: not valid java name */
    private static final int m1378getUnitDiscriminatorimpl(long j) {
        return ((int) j) & 1;
    }

    /* JADX INFO: renamed from: getValue-impl, reason: not valid java name */
    private static final long m1379getValueimpl(long j) {
        return j >> 1;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1380hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    /* JADX INFO: renamed from: isFinite-impl, reason: not valid java name */
    public static final boolean m1381isFiniteimpl(long j) {
        return !m1384isInfiniteimpl(j);
    }

    /* JADX INFO: renamed from: isInMillis-impl, reason: not valid java name */
    private static final boolean m1382isInMillisimpl(long j) {
        return (((int) j) & 1) == 1;
    }

    /* JADX INFO: renamed from: isInNanos-impl, reason: not valid java name */
    private static final boolean m1383isInNanosimpl(long j) {
        return (((int) j) & 1) == 0;
    }

    /* JADX INFO: renamed from: isInfinite-impl, reason: not valid java name */
    public static final boolean m1384isInfiniteimpl(long j) {
        return j == d || j == e;
    }

    /* JADX INFO: renamed from: isNegative-impl, reason: not valid java name */
    public static final boolean m1385isNegativeimpl(long j) {
        return j < 0;
    }

    /* JADX INFO: renamed from: isPositive-impl, reason: not valid java name */
    public static final boolean m1386isPositiveimpl(long j) {
        return j > 0;
    }

    /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
    public static final long m1387minusLRDsOJo(long j, long j2) {
        return m1388plusLRDsOJo(j, m1403unaryMinusUwyO8pc(j2));
    }

    /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
    public static final long m1388plusLRDsOJo(long j, long j2) {
        if (m1384isInfiniteimpl(j)) {
            if (m1381isFiniteimpl(j2) || (j2 ^ j) >= 0) {
                return j;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m1384isInfiniteimpl(j2)) {
            return j2;
        }
        if ((((int) j) & 1) != (((int) j2) & 1)) {
            return m1382isInMillisimpl(j) ? m1355addValuesMixedRangesUwyO8pc(j, m1379getValueimpl(j), m1379getValueimpl(j2)) : m1355addValuesMixedRangesUwyO8pc(j, m1379getValueimpl(j2), m1379getValueimpl(j));
        }
        long jM1379getValueimpl = m1379getValueimpl(j) + m1379getValueimpl(j2);
        return m1383isInNanosimpl(j) ? hl4.durationOfNanosNormalized(jM1379getValueimpl) : hl4.durationOfMillisNormalized(jM1379getValueimpl);
    }

    /* JADX INFO: renamed from: times-UwyO8pc, reason: not valid java name */
    public static final long m1390timesUwyO8pc(long j, int i) {
        if (m1384isInfiniteimpl(j)) {
            if (i != 0) {
                return i > 0 ? j : m1403unaryMinusUwyO8pc(j);
            }
            throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
        }
        if (i == 0) {
            return c;
        }
        long jM1379getValueimpl = m1379getValueimpl(j);
        long j2 = i;
        long j3 = jM1379getValueimpl * j2;
        if (!m1383isInNanosimpl(j)) {
            if (j3 / j2 == jM1379getValueimpl) {
                return hl4.durationOfMillis(y6d.coerceIn(j3, new l89(-4611686018427387903L, 4611686018427387903L)));
            }
            return fq9.getSign(jM1379getValueimpl) * fq9.getSign(i) > 0 ? d : e;
        }
        if (-2147483647L <= jM1379getValueimpl && jM1379getValueimpl < 2147483648L) {
            return hl4.durationOfNanos(j3);
        }
        if (j3 / j2 == jM1379getValueimpl) {
            return hl4.durationOfNanosNormalized(j3);
        }
        long jNanosToMillis = hl4.nanosToMillis(jM1379getValueimpl);
        long j4 = jNanosToMillis * j2;
        long jNanosToMillis2 = hl4.nanosToMillis((jM1379getValueimpl - hl4.millisToNanos(jNanosToMillis)) * j2) + j4;
        if (j4 / j2 != jNanosToMillis || (jNanosToMillis2 ^ j4) < 0) {
            return fq9.getSign(jM1379getValueimpl) * fq9.getSign(i) > 0 ? d : e;
        }
        return hl4.durationOfMillis(y6d.coerceIn(jNanosToMillis2, new l89(-4611686018427387903L, 4611686018427387903L)));
    }

    /* JADX INFO: renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m1393toComponentsimpl(long j, @dza hn6<? super Long, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? extends T> hn6Var) {
        t08.checkNotNullParameter(hn6Var, "action");
        return hn6Var.invoke(Long.valueOf(m1367getInWholeDaysimpl(j)), Integer.valueOf(m1366getHoursComponentimpl(j)), Integer.valueOf(m1374getMinutesComponentimpl(j)), Integer.valueOf(m1376getSecondsComponentimpl(j)), Integer.valueOf(m1375getNanosecondsComponentimpl(j)));
    }

    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    public static final double m1395toDoubleimpl(long j, @dza nl4 nl4Var) {
        t08.checkNotNullParameter(nl4Var, "unit");
        if (j == d) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == e) {
            return Double.NEGATIVE_INFINITY;
        }
        return pl4.convertDurationUnit(m1379getValueimpl(j), m1377getStorageUnitimpl(j), nl4Var);
    }

    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    public static final int m1396toIntimpl(long j, @dza nl4 nl4Var) {
        t08.checkNotNullParameter(nl4Var, "unit");
        return (int) y6d.coerceIn(m1398toLongimpl(j, nl4Var), -2147483648L, 2147483647L);
    }

    @dza
    /* JADX INFO: renamed from: toIsoString-impl, reason: not valid java name */
    public static final String m1397toIsoStringimpl(long j) {
        StringBuilder sb = new StringBuilder();
        if (m1385isNegativeimpl(j)) {
            sb.append('-');
        }
        sb.append("PT");
        long jM1365getAbsoluteValueUwyO8pc = m1365getAbsoluteValueUwyO8pc(j);
        long jM1368getInWholeHoursimpl = m1368getInWholeHoursimpl(jM1365getAbsoluteValueUwyO8pc);
        int iM1374getMinutesComponentimpl = m1374getMinutesComponentimpl(jM1365getAbsoluteValueUwyO8pc);
        int iM1376getSecondsComponentimpl = m1376getSecondsComponentimpl(jM1365getAbsoluteValueUwyO8pc);
        int iM1375getNanosecondsComponentimpl = m1375getNanosecondsComponentimpl(jM1365getAbsoluteValueUwyO8pc);
        if (m1384isInfiniteimpl(j)) {
            jM1368getInWholeHoursimpl = 9999999999999L;
        }
        boolean z = false;
        boolean z2 = jM1368getInWholeHoursimpl != 0;
        boolean z3 = (iM1376getSecondsComponentimpl == 0 && iM1375getNanosecondsComponentimpl == 0) ? false : true;
        if (iM1374getMinutesComponentimpl != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(jM1368getInWholeHoursimpl);
            sb.append(t2c.h);
        }
        if (z) {
            sb.append(iM1374getMinutesComponentimpl);
            sb.append(t2c.d);
        }
        if (z3 || (!z2 && !z)) {
            m1356appendFractionalimpl(j, sb, iM1376getSecondsComponentimpl, iM1375getNanosecondsComponentimpl, 9, b15.R4, true);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    public static final long m1398toLongimpl(long j, @dza nl4 nl4Var) {
        t08.checkNotNullParameter(nl4Var, "unit");
        if (j == d) {
            return Long.MAX_VALUE;
        }
        if (j == e) {
            return Long.MIN_VALUE;
        }
        return pl4.convertDurationUnit(m1379getValueimpl(j), m1377getStorageUnitimpl(j), nl4Var);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1399toStringimpl(long j) {
        if (j == 0) {
            return "0s";
        }
        if (j == d) {
            return "Infinity";
        }
        if (j == e) {
            return "-Infinity";
        }
        boolean zM1385isNegativeimpl = m1385isNegativeimpl(j);
        StringBuilder sb = new StringBuilder();
        if (zM1385isNegativeimpl) {
            sb.append('-');
        }
        long jM1365getAbsoluteValueUwyO8pc = m1365getAbsoluteValueUwyO8pc(j);
        long jM1367getInWholeDaysimpl = m1367getInWholeDaysimpl(jM1365getAbsoluteValueUwyO8pc);
        int iM1366getHoursComponentimpl = m1366getHoursComponentimpl(jM1365getAbsoluteValueUwyO8pc);
        int iM1374getMinutesComponentimpl = m1374getMinutesComponentimpl(jM1365getAbsoluteValueUwyO8pc);
        int iM1376getSecondsComponentimpl = m1376getSecondsComponentimpl(jM1365getAbsoluteValueUwyO8pc);
        int iM1375getNanosecondsComponentimpl = m1375getNanosecondsComponentimpl(jM1365getAbsoluteValueUwyO8pc);
        int i = 0;
        boolean z = jM1367getInWholeDaysimpl != 0;
        boolean z2 = iM1366getHoursComponentimpl != 0;
        boolean z3 = iM1374getMinutesComponentimpl != 0;
        boolean z4 = (iM1376getSecondsComponentimpl == 0 && iM1375getNanosecondsComponentimpl == 0) ? false : true;
        if (z) {
            sb.append(jM1367getInWholeDaysimpl);
            sb.append('d');
            i = 1;
        }
        if (z2 || (z && (z3 || z4))) {
            int i2 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iM1366getHoursComponentimpl);
            sb.append(t2c.g);
            i = i2;
        }
        if (z3 || (z4 && (z2 || z))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iM1374getMinutesComponentimpl);
            sb.append(t2c.c);
            i = i3;
        }
        if (z4) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (iM1376getSecondsComponentimpl != 0 || z || z2 || z3) {
                m1356appendFractionalimpl(j, sb, iM1376getSecondsComponentimpl, iM1375getNanosecondsComponentimpl, 9, w32.h, false);
            } else if (iM1375getNanosecondsComponentimpl >= 1000000) {
                m1356appendFractionalimpl(j, sb, iM1375getNanosecondsComponentimpl / 1000000, iM1375getNanosecondsComponentimpl % 1000000, 6, "ms", false);
            } else if (iM1375getNanosecondsComponentimpl >= 1000) {
                m1356appendFractionalimpl(j, sb, iM1375getNanosecondsComponentimpl / 1000, iM1375getNanosecondsComponentimpl % 1000, 3, "us", false);
            } else {
                sb.append(iM1375getNanosecondsComponentimpl);
                sb.append("ns");
            }
            i = i4;
        }
        if (zM1385isNegativeimpl && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: toString-impl$default, reason: not valid java name */
    public static /* synthetic */ String m1401toStringimpl$default(long j, nl4 nl4Var, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return m1400toStringimpl(j, nl4Var, i);
    }

    /* JADX INFO: renamed from: truncateTo-UwyO8pc$kotlin_stdlib, reason: not valid java name */
    public static final long m1402truncateToUwyO8pc$kotlin_stdlib(long j, @dza nl4 nl4Var) {
        t08.checkNotNullParameter(nl4Var, "unit");
        nl4 nl4VarM1377getStorageUnitimpl = m1377getStorageUnitimpl(j);
        if (nl4Var.compareTo(nl4VarM1377getStorageUnitimpl) <= 0 || m1384isInfiniteimpl(j)) {
            return j;
        }
        return hl4.toDuration(m1379getValueimpl(j) - (m1379getValueimpl(j) % pl4.convertDurationUnit(1L, nl4Var, nl4VarM1377getStorageUnitimpl)), nl4VarM1377getStorageUnitimpl);
    }

    /* JADX INFO: renamed from: unaryMinus-UwyO8pc, reason: not valid java name */
    public static final long m1403unaryMinusUwyO8pc(long j) {
        return hl4.durationOf(-m1379getValueimpl(j), ((int) j) & 1);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(dl4 dl4Var) {
        return m1404compareToLRDsOJo(dl4Var.m1405unboximpl());
    }

    /* JADX INFO: renamed from: compareTo-LRDsOJo, reason: not valid java name */
    public int m1404compareToLRDsOJo(long j) {
        return m1358compareToLRDsOJo(this.a, j);
    }

    public boolean equals(Object obj) {
        return m1363equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m1380hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m1399toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m1405unboximpl() {
        return this.a;
    }

    /* JADX INFO: renamed from: compareTo-LRDsOJo, reason: not valid java name */
    public static int m1358compareToLRDsOJo(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return t08.compare(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return m1385isNegativeimpl(j) ? -i : i;
    }

    /* JADX INFO: renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m1392toComponentsimpl(long j, @dza en6<? super Long, ? super Integer, ? super Integer, ? super Integer, ? extends T> en6Var) {
        t08.checkNotNullParameter(en6Var, "action");
        return en6Var.invoke(Long.valueOf(m1368getInWholeHoursimpl(j)), Integer.valueOf(m1374getMinutesComponentimpl(j)), Integer.valueOf(m1376getSecondsComponentimpl(j)), Integer.valueOf(m1375getNanosecondsComponentimpl(j)));
    }

    /* JADX INFO: renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m1391toComponentsimpl(long j, @dza an6<? super Long, ? super Integer, ? super Integer, ? extends T> an6Var) {
        t08.checkNotNullParameter(an6Var, "action");
        return an6Var.invoke(Long.valueOf(m1371getInWholeMinutesimpl(j)), Integer.valueOf(m1376getSecondsComponentimpl(j)), Integer.valueOf(m1375getNanosecondsComponentimpl(j)));
    }

    /* JADX INFO: renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m1394toComponentsimpl(long j, @dza wm6<? super Long, ? super Integer, ? extends T> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "action");
        return wm6Var.invoke(Long.valueOf(m1373getInWholeSecondsimpl(j)), Integer.valueOf(m1375getNanosecondsComponentimpl(j)));
    }

    /* JADX INFO: renamed from: div-UwyO8pc, reason: not valid java name */
    public static final long m1361divUwyO8pc(long j, double d2) {
        int iRoundToInt = fq9.roundToInt(d2);
        if (iRoundToInt == d2 && iRoundToInt != 0) {
            return m1362divUwyO8pc(j, iRoundToInt);
        }
        nl4 nl4VarM1377getStorageUnitimpl = m1377getStorageUnitimpl(j);
        return hl4.toDuration(m1395toDoubleimpl(j, nl4VarM1377getStorageUnitimpl) / d2, nl4VarM1377getStorageUnitimpl);
    }

    /* JADX INFO: renamed from: times-UwyO8pc, reason: not valid java name */
    public static final long m1389timesUwyO8pc(long j, double d2) {
        int iRoundToInt = fq9.roundToInt(d2);
        if (iRoundToInt == d2) {
            return m1390timesUwyO8pc(j, iRoundToInt);
        }
        nl4 nl4VarM1377getStorageUnitimpl = m1377getStorageUnitimpl(j);
        return hl4.toDuration(m1395toDoubleimpl(j, nl4VarM1377getStorageUnitimpl) * d2, nl4VarM1377getStorageUnitimpl);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static final String m1400toStringimpl(long j, @dza nl4 nl4Var, int i) {
        t08.checkNotNullParameter(nl4Var, "unit");
        if (i >= 0) {
            double dM1395toDoubleimpl = m1395toDoubleimpl(j, nl4Var);
            if (Double.isInfinite(dM1395toDoubleimpl)) {
                return String.valueOf(dM1395toDoubleimpl);
            }
            return gl4.formatToExactDecimals(dM1395toDoubleimpl, y6d.coerceAtMost(i, 12)) + ql4.shortName(nl4Var);
        }
        throw new IllegalArgumentException(("decimals must be not negative, but was " + i).toString());
    }
}
