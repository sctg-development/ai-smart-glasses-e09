package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nDuration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Duration.kt\nkotlin/time/DurationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1059:1\n1012#1,6:1061\n1015#1,3:1067\n1012#1,6:1070\n1012#1,6:1076\n1015#1,3:1085\n1#2:1060\n1734#3,3:1082\n*S KotlinDebug\n*F\n+ 1 Duration.kt\nkotlin/time/DurationKt\n*L\n936#1:1061,6\n970#1:1067,3\n973#1:1070,6\n976#1:1076,6\n1012#1:1085,3\n1001#1:1082,3\n*E\n"})
public final class hl4 {
    public static final int a = 1000000;
    public static final long b = 4611686018426999999L;
    public static final long c = 4611686018427387903L;
    public static final long d = 4611686018426L;

    /* JADX INFO: Access modifiers changed from: private */
    public static final long durationOf(long j, int i) {
        return dl4.m1359constructorimpl((j << 1) + ((long) i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long durationOfMillis(long j) {
        return dl4.m1359constructorimpl((j << 1) + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long durationOfMillisNormalized(long j) {
        return (-4611686018426L > j || j >= 4611686018427L) ? durationOfMillis(y6d.coerceIn(j, -4611686018427387903L, 4611686018427387903L)) : durationOfNanos(millisToNanos(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long durationOfNanos(long j) {
        return dl4.m1359constructorimpl(j << 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long durationOfNanosNormalized(long j) {
        return (-4611686018426999999L > j || j >= 4611686018427000000L) ? durationOfMillis(nanosToMillis(j)) : durationOfNanos(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long millisToNanos(long j) {
        return j * ((long) 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long nanosToMillis(long j) {
        return j / ((long) 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long parseDuration(String str, boolean z) {
        char cCharAt;
        char cCharAt2;
        char cCharAt3;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        dl4.a aVar = dl4.b;
        long jM1450getZEROUwyO8pc = aVar.m1450getZEROUwyO8pc();
        char cCharAt4 = str.charAt(0);
        boolean z2 = true;
        int length2 = (cCharAt4 == '+' || cCharAt4 == '-') ? 1 : 0;
        boolean z3 = length2 > 0;
        boolean z4 = z3 && zlf.startsWith$default((CharSequence) str, '-', false, 2, (Object) null);
        if (length <= length2) {
            throw new IllegalArgumentException("No components");
        }
        char c2 = ':';
        char c3 = '0';
        if (str.charAt(length2) == 'P') {
            int i = length2 + 1;
            if (i == length) {
                throw new IllegalArgumentException();
            }
            nl4 nl4Var = null;
            boolean z5 = false;
            while (i < length) {
                if (str.charAt(i) != 'T') {
                    int i2 = i;
                    while (i2 < str.length() && ((c3 <= (cCharAt3 = str.charAt(i2)) && cCharAt3 < c2) || zlf.contains$default((CharSequence) "+-.", cCharAt3, false, 2, (Object) null))) {
                        i2++;
                        c2 = ':';
                        c3 = '0';
                    }
                    t08.checkNotNull(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring = str.substring(i, i2);
                    t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    if (strSubstring.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length3 = i + strSubstring.length();
                    if (length3 < 0 || length3 >= str.length()) {
                        throw new IllegalArgumentException("Missing unit for value " + strSubstring);
                    }
                    char cCharAt5 = str.charAt(length3);
                    int i3 = length3 + 1;
                    nl4 nl4VarDurationUnitByIsoChar = ql4.durationUnitByIsoChar(cCharAt5, z5);
                    if (nl4Var != null && nl4Var.compareTo(nl4VarDurationUnitByIsoChar) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iIndexOf$default = zlf.indexOf$default((CharSequence) strSubstring, jo7.c, 0, false, 6, (Object) null);
                    if (nl4VarDurationUnitByIsoChar != nl4.SECONDS || iIndexOf$default <= 0) {
                        jM1450getZEROUwyO8pc = dl4.m1388plusLRDsOJo(jM1450getZEROUwyO8pc, toDuration(parseOverLongIsoComponent(strSubstring), nl4VarDurationUnitByIsoChar));
                    } else {
                        t08.checkNotNull(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring2 = strSubstring.substring(0, iIndexOf$default);
                        t08.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        long jM1388plusLRDsOJo = dl4.m1388plusLRDsOJo(jM1450getZEROUwyO8pc, toDuration(parseOverLongIsoComponent(strSubstring2), nl4VarDurationUnitByIsoChar));
                        t08.checkNotNull(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring3 = strSubstring.substring(iIndexOf$default);
                        t08.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        jM1450getZEROUwyO8pc = dl4.m1388plusLRDsOJo(jM1388plusLRDsOJo, toDuration(Double.parseDouble(strSubstring3), nl4VarDurationUnitByIsoChar));
                    }
                    i = i3;
                    nl4Var = nl4VarDurationUnitByIsoChar;
                    c2 = ':';
                    c3 = '0';
                    z2 = true;
                } else {
                    if (z5 || (i = i + 1) == length) {
                        throw new IllegalArgumentException();
                    }
                    z5 = z2;
                }
            }
        } else {
            if (z) {
                throw new IllegalArgumentException();
            }
            String str2 = "Unexpected order of duration components";
            long jM1388plusLRDsOJo2 = jM1450getZEROUwyO8pc;
            if (ulf.regionMatches(str, length2, "Infinity", 0, Math.max(length - length2, 8), true)) {
                jM1450getZEROUwyO8pc = aVar.m1448getINFINITEUwyO8pc();
            } else {
                boolean z6 = !z3;
                if (z3 && str.charAt(length2) == '(' && gmf.last(str) == ')') {
                    length2++;
                    length--;
                    if (length2 == length) {
                        throw new IllegalArgumentException("No components");
                    }
                    z6 = true;
                }
                nl4 nl4Var2 = null;
                boolean z7 = false;
                while (length2 < length) {
                    if (z7 && z6) {
                        while (length2 < str.length() && str.charAt(length2) == ' ') {
                            length2++;
                        }
                    }
                    int i4 = length2;
                    while (i4 < str.length() && (('0' <= (cCharAt2 = str.charAt(i4)) && cCharAt2 < ':') || cCharAt2 == '.')) {
                        i4++;
                    }
                    t08.checkNotNull(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring4 = str.substring(length2, i4);
                    t08.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                    if (strSubstring4.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length4 = length2 + strSubstring4.length();
                    int i5 = length4;
                    while (i5 < str.length() && 'a' <= (cCharAt = str.charAt(i5)) && cCharAt < '{') {
                        i5++;
                    }
                    t08.checkNotNull(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring5 = str.substring(length4, i5);
                    t08.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                    length2 = length4 + strSubstring5.length();
                    nl4 nl4VarDurationUnitByShortName = ql4.durationUnitByShortName(strSubstring5);
                    if (nl4Var2 != null && nl4Var2.compareTo(nl4VarDurationUnitByShortName) <= 0) {
                        throw new IllegalArgumentException(str2);
                    }
                    String str3 = str2;
                    int iIndexOf$default2 = zlf.indexOf$default((CharSequence) strSubstring4, jo7.c, 0, false, 6, (Object) null);
                    if (iIndexOf$default2 > 0) {
                        t08.checkNotNull(strSubstring4, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring6 = strSubstring4.substring(0, iIndexOf$default2);
                        t08.checkNotNullExpressionValue(strSubstring6, "substring(...)");
                        long jM1388plusLRDsOJo3 = dl4.m1388plusLRDsOJo(jM1388plusLRDsOJo2, toDuration(Long.parseLong(strSubstring6), nl4VarDurationUnitByShortName));
                        t08.checkNotNull(strSubstring4, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring7 = strSubstring4.substring(iIndexOf$default2);
                        t08.checkNotNullExpressionValue(strSubstring7, "substring(...)");
                        jM1388plusLRDsOJo2 = dl4.m1388plusLRDsOJo(jM1388plusLRDsOJo3, toDuration(Double.parseDouble(strSubstring7), nl4VarDurationUnitByShortName));
                        if (length2 < length) {
                            length2 = length2;
                            throw new IllegalArgumentException("Fractional component must be last");
                        }
                        length2 = length2;
                    } else {
                        jM1388plusLRDsOJo2 = dl4.m1388plusLRDsOJo(jM1388plusLRDsOJo2, toDuration(Long.parseLong(strSubstring4), nl4VarDurationUnitByShortName));
                    }
                    str2 = str3;
                    nl4Var2 = nl4VarDurationUnitByShortName;
                    z7 = true;
                }
                jM1450getZEROUwyO8pc = jM1388plusLRDsOJo2;
            }
        }
        return z4 ? dl4.m1403unaryMinusUwyO8pc(jM1450getZEROUwyO8pc) : jM1450getZEROUwyO8pc;
    }

    private static final long parseOverLongIsoComponent(String str) {
        int length = str.length();
        int i = (length <= 0 || !zlf.contains$default((CharSequence) "+-", str.charAt(0), false, 2, (Object) null)) ? 0 : 1;
        if (length - i > 16) {
            Iterable lu7Var = new lu7(i, zlf.getLastIndex(str));
            if (!(lu7Var instanceof Collection) || !((Collection) lu7Var).isEmpty()) {
                Iterator it = lu7Var.iterator();
                while (true) {
                    if (it.hasNext()) {
                        char cCharAt = str.charAt(((ut7) it).nextInt());
                        if ('0' > cCharAt || cCharAt >= ':') {
                        }
                    }
                }
            }
            return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        if (ulf.startsWith$default(str, "+", false, 2, null)) {
            str = gmf.drop(str, 1);
        }
        return Long.parseLong(str);
    }

    private static final int skipWhile(String str, int i, gm6<? super Character, Boolean> gm6Var) {
        while (i < str.length() && gm6Var.invoke(Character.valueOf(str.charAt(i))).booleanValue()) {
            i++;
        }
        return i;
    }

    private static final String substringWhile(String str, int i, gm6<? super Character, Boolean> gm6Var) {
        int i2 = i;
        while (i2 < str.length() && gm6Var.invoke(Character.valueOf(str.charAt(i2))).booleanValue()) {
            i2++;
        }
        t08.checkNotNull(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i, i2);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @bq7
    @noh(markerClass = {o65.class})
    @nxe(version = "1.6")
    /* JADX INFO: renamed from: times-kIfJnKk, reason: not valid java name */
    private static final long m2202timeskIfJnKk(double d2, long j) {
        return dl4.m1389timesUwyO8pc(j, d2);
    }

    @bq7
    @noh(markerClass = {o65.class})
    @nxe(version = "1.6")
    /* JADX INFO: renamed from: times-mvk6XK0, reason: not valid java name */
    private static final long m2203timesmvk6XK0(int i, long j) {
        return dl4.m1390timesUwyO8pc(j, i);
    }

    @noh(markerClass = {o65.class})
    @nxe(version = "1.6")
    public static final long toDuration(int i, @dza nl4 nl4Var) {
        t08.checkNotNullParameter(nl4Var, "unit");
        return nl4Var.compareTo(nl4.SECONDS) <= 0 ? durationOfNanos(pl4.convertDurationUnitOverflow(i, nl4Var, nl4.NANOSECONDS)) : toDuration(i, nl4Var);
    }

    @noh(markerClass = {o65.class})
    @nxe(version = "1.6")
    public static final long toDuration(long j, @dza nl4 nl4Var) {
        t08.checkNotNullParameter(nl4Var, "unit");
        nl4 nl4Var2 = nl4.NANOSECONDS;
        long jConvertDurationUnitOverflow = pl4.convertDurationUnitOverflow(b, nl4Var2, nl4Var);
        if ((-jConvertDurationUnitOverflow) <= j && j <= jConvertDurationUnitOverflow) {
            return durationOfNanos(pl4.convertDurationUnitOverflow(j, nl4Var, nl4Var2));
        }
        return durationOfMillis(y6d.coerceIn(pl4.convertDurationUnit(j, nl4Var, nl4.MILLISECONDS), -4611686018427387903L, 4611686018427387903L));
    }

    @noh(markerClass = {o65.class})
    @nxe(version = "1.6")
    public static final long toDuration(double d2, @dza nl4 nl4Var) {
        t08.checkNotNullParameter(nl4Var, "unit");
        double dConvertDurationUnit = pl4.convertDurationUnit(d2, nl4Var, nl4.NANOSECONDS);
        if (!Double.isNaN(dConvertDurationUnit)) {
            long jRoundToLong = fq9.roundToLong(dConvertDurationUnit);
            if (-4611686018426999999L <= jRoundToLong && jRoundToLong < 4611686018427000000L) {
                return durationOfNanos(jRoundToLong);
            }
            return durationOfMillisNormalized(fq9.roundToLong(pl4.convertDurationUnit(d2, nl4Var, nl4.MILLISECONDS)));
        }
        throw new IllegalArgumentException("Duration value cannot be NaN.");
    }
}
