package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nMathUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MathUtils.kt\nandroidx/compose/foundation/text/input/internal/MathUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n1#2:67\n*E\n"})
public final class mq9 {
    public static final int addExactOrElse(int i, int i2, @dza dm6<Integer> dm6Var) {
        int i3 = i + i2;
        return ((i ^ i3) & (i2 ^ i3)) < 0 ? dm6Var.invoke().intValue() : i3;
    }

    /* JADX INFO: renamed from: distanceSquaredToClosestCornerFromOutside-3MmeM6k, reason: not valid java name */
    private static final float m3297distanceSquaredToClosestCornerFromOutside3MmeM6k(long j, ocd ocdVar) {
        if (zde.m5610containsInclusiveUv8p0NA(ocdVar, j)) {
            return 0.0f;
        }
        float fM2898getDistanceSquaredimpl = kib.m2898getDistanceSquaredimpl(kib.m2903minusMKHz9U(ocdVar.m3562getTopLeftF1C5BW0(), j));
        if (fM2898getDistanceSquaredimpl >= Float.MAX_VALUE) {
            fM2898getDistanceSquaredimpl = Float.MAX_VALUE;
        }
        float fM2898getDistanceSquaredimpl2 = kib.m2898getDistanceSquaredimpl(kib.m2903minusMKHz9U(ocdVar.m3563getTopRightF1C5BW0(), j));
        if (fM2898getDistanceSquaredimpl2 < fM2898getDistanceSquaredimpl) {
            fM2898getDistanceSquaredimpl = fM2898getDistanceSquaredimpl2;
        }
        float fM2898getDistanceSquaredimpl3 = kib.m2898getDistanceSquaredimpl(kib.m2903minusMKHz9U(ocdVar.m3555getBottomLeftF1C5BW0(), j));
        if (fM2898getDistanceSquaredimpl3 < fM2898getDistanceSquaredimpl) {
            fM2898getDistanceSquaredimpl = fM2898getDistanceSquaredimpl3;
        }
        float fM2898getDistanceSquaredimpl4 = kib.m2898getDistanceSquaredimpl(kib.m2903minusMKHz9U(ocdVar.m3556getBottomRightF1C5BW0(), j));
        return fM2898getDistanceSquaredimpl4 < fM2898getDistanceSquaredimpl ? fM2898getDistanceSquaredimpl4 : fM2898getDistanceSquaredimpl;
    }

    /* JADX INFO: renamed from: findClosestRect-9KIMszo, reason: not valid java name */
    public static final int m3298findClosestRect9KIMszo(long j, @dza ocd ocdVar, @dza ocd ocdVar2) {
        float fM3297distanceSquaredToClosestCornerFromOutside3MmeM6k = m3297distanceSquaredToClosestCornerFromOutside3MmeM6k(j, ocdVar);
        float fM3297distanceSquaredToClosestCornerFromOutside3MmeM6k2 = m3297distanceSquaredToClosestCornerFromOutside3MmeM6k(j, ocdVar2);
        if (fM3297distanceSquaredToClosestCornerFromOutside3MmeM6k == fM3297distanceSquaredToClosestCornerFromOutside3MmeM6k2) {
            return 0;
        }
        return fM3297distanceSquaredToClosestCornerFromOutside3MmeM6k < fM3297distanceSquaredToClosestCornerFromOutside3MmeM6k2 ? -1 : 1;
    }

    public static final int subtractExactOrElse(int i, int i2, @dza dm6<Integer> dm6Var) {
        int i3 = i - i2;
        return ((i ^ i3) & (i2 ^ i)) < 0 ? dm6Var.invoke().intValue() : i3;
    }
}
