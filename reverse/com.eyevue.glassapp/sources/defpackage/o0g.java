package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nTimeSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeSources.kt\nkotlin/time/TestTimeSource\n+ 2 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,202:1\n80#2:203\n80#2:204\n*S KotlinDebug\n*F\n+ 1 TimeSources.kt\nkotlin/time/TestTimeSource\n*L\n176#1:203\n183#1:204\n*E\n"})
@noh(markerClass = {o65.class})
@nxe(version = "1.9")
public final class o0g extends r2 {
    public long d;

    public o0g() {
        super(nl4.NANOSECONDS);
        markNow();
    }

    /* JADX INFO: renamed from: overflow-LRDsOJo, reason: not valid java name */
    private final void m3545overflowLRDsOJo(long j) {
        throw new IllegalStateException("TestTimeSource will overflow if its reading " + this.d + ql4.shortName(b()) + " is advanced by " + ((Object) dl4.m1399toStringimpl(j)) + jo7.c);
    }

    @Override // defpackage.r2
    public long c() {
        return this.d;
    }

    /* JADX INFO: renamed from: plusAssign-LRDsOJo, reason: not valid java name */
    public final void m3546plusAssignLRDsOJo(long j) {
        long jM1398toLongimpl = dl4.m1398toLongimpl(j, b());
        if (((jM1398toLongimpl - 1) | 1) != Long.MAX_VALUE) {
            long j2 = this.d;
            long j3 = j2 + jM1398toLongimpl;
            if ((jM1398toLongimpl ^ j2) >= 0 && (j2 ^ j3) < 0) {
                m3545overflowLRDsOJo(j);
            }
            this.d = j3;
            return;
        }
        long jM1362divUwyO8pc = dl4.m1362divUwyO8pc(j, 2);
        if ((1 | (dl4.m1398toLongimpl(jM1362divUwyO8pc, b()) - 1)) == Long.MAX_VALUE) {
            m3545overflowLRDsOJo(j);
            return;
        }
        long j4 = this.d;
        try {
            m3546plusAssignLRDsOJo(jM1362divUwyO8pc);
            m3546plusAssignLRDsOJo(dl4.m1387minusLRDsOJo(j, jM1362divUwyO8pc));
        } catch (IllegalStateException e) {
            this.d = j4;
            throw e;
        }
    }
}
