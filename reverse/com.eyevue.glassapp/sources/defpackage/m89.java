package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nlongSaturatedMath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,81:1\n80#1:82\n80#1:83\n80#1:84\n80#1:85\n80#1:86\n80#1:87\n*S KotlinDebug\n*F\n+ 1 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n14#1:82\n17#1:83\n36#1:84\n46#1:85\n53#1:86\n57#1:87\n*E\n"})
public final class m89 {
    /* JADX INFO: renamed from: checkInfiniteSumDefined-PjuGub4, reason: not valid java name */
    private static final long m3223checkInfiniteSumDefinedPjuGub4(long j, long j2, long j3) {
        if (!dl4.m1384isInfiniteimpl(j2) || (j ^ j3) >= 0) {
            return j;
        }
        throw new IllegalArgumentException("Summing infinities of different signs");
    }

    private static final long infinityOfSign(long j) {
        return j < 0 ? dl4.b.m1449getNEG_INFINITEUwyO8pc$kotlin_stdlib() : dl4.b.m1448getINFINITEUwyO8pc();
    }

    public static final boolean isSaturated(long j) {
        return ((j - 1) | 1) == Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: saturatingAdd-NuflL3o, reason: not valid java name */
    public static final long m3224saturatingAddNuflL3o(long j, @dza nl4 nl4Var, long j2) {
        t08.checkNotNullParameter(nl4Var, "unit");
        long jM1398toLongimpl = dl4.m1398toLongimpl(j2, nl4Var);
        if (((j - 1) | 1) == Long.MAX_VALUE) {
            return m3223checkInfiniteSumDefinedPjuGub4(j, j2, jM1398toLongimpl);
        }
        if ((1 | (jM1398toLongimpl - 1)) == Long.MAX_VALUE) {
            return m3225saturatingAddInHalvesNuflL3o(j, nl4Var, j2);
        }
        long j3 = j + jM1398toLongimpl;
        if (((j ^ j3) & (jM1398toLongimpl ^ j3)) < 0) {
            return j < 0 ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        return j3;
    }

    /* JADX INFO: renamed from: saturatingAddInHalves-NuflL3o, reason: not valid java name */
    private static final long m3225saturatingAddInHalvesNuflL3o(long j, nl4 nl4Var, long j2) {
        long jM1362divUwyO8pc = dl4.m1362divUwyO8pc(j2, 2);
        long jM1398toLongimpl = dl4.m1398toLongimpl(jM1362divUwyO8pc, nl4Var);
        return (1 | (jM1398toLongimpl - 1)) == Long.MAX_VALUE ? jM1398toLongimpl : m3224saturatingAddNuflL3o(m3224saturatingAddNuflL3o(j, nl4Var, jM1362divUwyO8pc), nl4Var, dl4.m1387minusLRDsOJo(j2, jM1362divUwyO8pc));
    }

    public static final long saturatingDiff(long j, long j2, @dza nl4 nl4Var) {
        t08.checkNotNullParameter(nl4Var, "unit");
        return (1 | (j2 - 1)) == Long.MAX_VALUE ? dl4.m1403unaryMinusUwyO8pc(infinityOfSign(j2)) : saturatingFiniteDiff(j, j2, nl4Var);
    }

    private static final long saturatingFiniteDiff(long j, long j2, nl4 nl4Var) {
        long j3 = j - j2;
        if (((j3 ^ j) & (~(j3 ^ j2))) >= 0) {
            return hl4.toDuration(j3, nl4Var);
        }
        nl4 nl4Var2 = nl4.MILLISECONDS;
        if (nl4Var.compareTo(nl4Var2) >= 0) {
            return dl4.m1403unaryMinusUwyO8pc(infinityOfSign(j3));
        }
        long jConvertDurationUnit = pl4.convertDurationUnit(1L, nl4Var2, nl4Var);
        long j4 = (j / jConvertDurationUnit) - (j2 / jConvertDurationUnit);
        long j5 = (j % jConvertDurationUnit) - (j2 % jConvertDurationUnit);
        dl4.a aVar = dl4.b;
        return dl4.m1388plusLRDsOJo(hl4.toDuration(j4, nl4Var2), hl4.toDuration(j5, nl4Var));
    }

    public static final long saturatingOriginsDiff(long j, long j2, @dza nl4 nl4Var) {
        t08.checkNotNullParameter(nl4Var, "unit");
        if (((j2 - 1) | 1) == Long.MAX_VALUE) {
            return j == j2 ? dl4.b.m1450getZEROUwyO8pc() : dl4.m1403unaryMinusUwyO8pc(infinityOfSign(j2));
        }
        return (1 | (j - 1)) == Long.MAX_VALUE ? infinityOfSign(j) : saturatingFiniteDiff(j, j2, nl4Var);
    }
}
