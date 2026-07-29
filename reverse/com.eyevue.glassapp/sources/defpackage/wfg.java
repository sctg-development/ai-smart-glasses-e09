package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wfg {

    @k1b
    public final xqb a;
    public long b;

    /* JADX WARN: Multi-variable type inference failed */
    public wfg() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: calculatePostSlopOffset-tuRUvjQ, reason: not valid java name */
    private final long m5034calculatePostSlopOffsettuRUvjQ(float f) {
        if (this.a == null) {
            long j = this.b;
            return kib.m2903minusMKHz9U(this.b, kib.m2906timestuRUvjQ(kib.m2894divtuRUvjQ(j, kib.m2897getDistanceimpl(j)), f));
        }
        float fM5037mainAxisk4lQ0M = m5037mainAxisk4lQ0M(this.b) - (Math.signum(m5037mainAxisk4lQ0M(this.b)) * f);
        float fM5036crossAxisk4lQ0M = m5036crossAxisk4lQ0M(this.b);
        return this.a == xqb.Horizontal ? oib.Offset(fM5037mainAxisk4lQ0M, fM5036crossAxisk4lQ0M) : oib.Offset(fM5036crossAxisk4lQ0M, fM5037mainAxisk4lQ0M);
    }

    @k1b
    /* JADX INFO: renamed from: addPointerInputChange-GcwITfU, reason: not valid java name */
    public final kib m5035addPointerInputChangeGcwITfU(@dza okc okcVar, float f) {
        long jM2904plusMKHz9U = kib.m2904plusMKHz9U(this.b, kib.m2903minusMKHz9U(okcVar.m3606getPositionF1C5BW0(), okcVar.m3607getPreviousPositionF1C5BW0()));
        this.b = jM2904plusMKHz9U;
        if ((this.a == null ? kib.m2897getDistanceimpl(jM2904plusMKHz9U) : Math.abs(m5037mainAxisk4lQ0M(jM2904plusMKHz9U))) >= f) {
            return kib.m2888boximpl(m5034calculatePostSlopOffsettuRUvjQ(f));
        }
        return null;
    }

    /* JADX INFO: renamed from: crossAxis-k-4lQ0M, reason: not valid java name */
    public final float m5036crossAxisk4lQ0M(long j) {
        return this.a == xqb.Horizontal ? kib.m2900getYimpl(j) : kib.m2899getXimpl(j);
    }

    @k1b
    public final xqb getOrientation() {
        return this.a;
    }

    /* JADX INFO: renamed from: mainAxis-k-4lQ0M, reason: not valid java name */
    public final float m5037mainAxisk4lQ0M(long j) {
        return this.a == xqb.Horizontal ? kib.m2899getXimpl(j) : kib.m2900getYimpl(j);
    }

    public final void reset() {
        this.b = kib.b.m2915getZeroF1C5BW0();
    }

    public wfg(@k1b xqb xqbVar) {
        this.a = xqbVar;
        this.b = kib.b.m2915getZeroF1C5BW0();
    }

    public /* synthetic */ wfg(xqb xqbVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : xqbVar);
    }
}
