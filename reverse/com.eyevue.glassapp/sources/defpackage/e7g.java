package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextUnit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n*L\n1#1,389:1\n251#1:390\n*S KotlinDebug\n*F\n+ 1 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n*L\n265#1:390\n*E\n"})
public final class e7g {
    public static final long a = 1095216660480L;
    public static final long b = 0;
    public static final long c = 4294967296L;
    public static final long d = 8589934592L;

    /* JADX INFO: renamed from: TextUnit-anM5pPY, reason: not valid java name */
    public static final long m1559TextUnitanM5pPY(float f, long j) {
        return pack(j, f);
    }

    @o1d
    /* JADX INFO: renamed from: checkArithmetic--R2X_6o, reason: not valid java name */
    public static final void m1560checkArithmeticR2X_6o(long j) {
        if (m1565isUnspecifiedR2X_6o(j)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
    }

    @o1d
    /* JADX INFO: renamed from: checkArithmetic-NB67dxo, reason: not valid java name */
    public static final void m1561checkArithmeticNB67dxo(long j, long j2) {
        if (m1565isUnspecifiedR2X_6o(j) || m1565isUnspecifiedR2X_6o(j2)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
        if (f7g.m1773equalsimpl0(d7g.m1255getTypeUIouoOA(j), d7g.m1255getTypeUIouoOA(j2))) {
            return;
        }
        throw new IllegalArgumentException(("Cannot perform operation for " + ((Object) f7g.m1775toStringimpl(d7g.m1255getTypeUIouoOA(j))) + " and " + ((Object) f7g.m1775toStringimpl(d7g.m1255getTypeUIouoOA(j2)))).toString());
    }

    @o1d
    /* JADX INFO: renamed from: checkArithmetic-vU-0ePk, reason: not valid java name */
    public static final void m1562checkArithmeticvU0ePk(long j, long j2, long j3) {
        if (m1565isUnspecifiedR2X_6o(j) || m1565isUnspecifiedR2X_6o(j2) || m1565isUnspecifiedR2X_6o(j3)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
        if (f7g.m1773equalsimpl0(d7g.m1255getTypeUIouoOA(j), d7g.m1255getTypeUIouoOA(j2)) && f7g.m1773equalsimpl0(d7g.m1255getTypeUIouoOA(j2), d7g.m1255getTypeUIouoOA(j3))) {
            return;
        }
        throw new IllegalArgumentException(("Cannot perform operation for " + ((Object) f7g.m1775toStringimpl(d7g.m1255getTypeUIouoOA(j))) + " and " + ((Object) f7g.m1775toStringimpl(d7g.m1255getTypeUIouoOA(j2)))).toString());
    }

    public static final long getEm(float f) {
        return pack(8589934592L, f);
    }

    @edf
    public static /* synthetic */ void getEm$annotations(double d2) {
    }

    public static final long getSp(float f) {
        return pack(4294967296L, f);
    }

    @edf
    public static /* synthetic */ void getSp$annotations(double d2) {
    }

    /* JADX INFO: renamed from: isSpecified--R2X_6o, reason: not valid java name */
    public static final boolean m1563isSpecifiedR2X_6o(long j) {
        return !m1565isUnspecifiedR2X_6o(j);
    }

    @edf
    /* JADX INFO: renamed from: isSpecified--R2X_6o$annotations, reason: not valid java name */
    public static /* synthetic */ void m1564isSpecifiedR2X_6o$annotations(long j) {
    }

    /* JADX INFO: renamed from: isUnspecified--R2X_6o, reason: not valid java name */
    public static final boolean m1565isUnspecifiedR2X_6o(long j) {
        return d7g.m1254getRawTypeimpl(j) == 0;
    }

    @edf
    /* JADX INFO: renamed from: isUnspecified--R2X_6o$annotations, reason: not valid java name */
    public static /* synthetic */ void m1566isUnspecifiedR2X_6o$annotations(long j) {
    }

    @edf
    /* JADX INFO: renamed from: lerp-C3pnCVY, reason: not valid java name */
    public static final long m1567lerpC3pnCVY(long j, long j2, float f) {
        m1561checkArithmeticNB67dxo(j, j2);
        return pack(d7g.m1254getRawTypeimpl(j), cq9.lerp(d7g.m1256getValueimpl(j), d7g.m1256getValueimpl(j2), f));
    }

    @o1d
    public static final long pack(long j, float f) {
        return d7g.m1248constructorimpl(j | (((long) Float.floatToIntBits(f)) & 4294967295L));
    }

    /* JADX INFO: renamed from: takeOrElse-eAf_CNQ, reason: not valid java name */
    public static final long m1568takeOrElseeAf_CNQ(long j, @dza dm6<d7g> dm6Var) {
        return !m1565isUnspecifiedR2X_6o(j) ? j : dm6Var.invoke().m1265unboximpl();
    }

    @edf
    /* JADX INFO: renamed from: times-mpE4wyQ, reason: not valid java name */
    public static final long m1570timesmpE4wyQ(float f, long j) {
        m1560checkArithmeticR2X_6o(j);
        return pack(d7g.m1254getRawTypeimpl(j), f * d7g.m1256getValueimpl(j));
    }

    public static final long getEm(double d2) {
        return pack(8589934592L, (float) d2);
    }

    @edf
    public static /* synthetic */ void getEm$annotations(float f) {
    }

    public static final long getSp(double d2) {
        return pack(4294967296L, (float) d2);
    }

    @edf
    public static /* synthetic */ void getSp$annotations(float f) {
    }

    public static final long getEm(int i) {
        return pack(8589934592L, i);
    }

    @edf
    public static /* synthetic */ void getEm$annotations(int i) {
    }

    public static final long getSp(int i) {
        return pack(4294967296L, i);
    }

    @edf
    public static /* synthetic */ void getSp$annotations(int i) {
    }

    @edf
    /* JADX INFO: renamed from: times-mpE4wyQ, reason: not valid java name */
    public static final long m1569timesmpE4wyQ(double d2, long j) {
        m1560checkArithmeticR2X_6o(j);
        return pack(d7g.m1254getRawTypeimpl(j), ((float) d2) * d7g.m1256getValueimpl(j));
    }

    @edf
    /* JADX INFO: renamed from: times-mpE4wyQ, reason: not valid java name */
    public static final long m1571timesmpE4wyQ(int i, long j) {
        m1560checkArithmeticR2X_6o(j);
        return pack(d7g.m1254getRawTypeimpl(j), i * d7g.m1256getValueimpl(j));
    }
}
