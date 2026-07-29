package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class vm implements enc {
    public static final int c = 0;

    @dza
    public final om a;
    public final long b;

    public /* synthetic */ vm(om omVar, long j, oo3 oo3Var) {
        this(omVar, j);
    }

    @Override // defpackage.enc
    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
    public long mo1716calculatePositionllwVHH4(@dza ru7 ru7Var, long j, @dza ti8 ti8Var, long j2) {
        om omVar = this.a;
        xu7.a aVar = xu7.b;
        long jMo2526alignKFBX0sM = omVar.mo2526alignKFBX0sM(aVar.m5253getZeroYbymL2g(), ru7Var.m4206getSizeYbymL2g(), ti8Var);
        return gu7.m2083plusqkQi6aY(gu7.m2083plusqkQi6aY(gu7.m2083plusqkQi6aY(ru7Var.m4208getTopLeftnOccac(), jMo2526alignKFBX0sM), gu7.m2087unaryMinusnOccac(this.a.mo2526alignKFBX0sM(aVar.m5253getZeroYbymL2g(), j2, ti8Var))), hu7.IntOffset(gu7.m2079getXimpl(this.b) * (ti8Var == ti8.Ltr ? 1 : -1), gu7.m2080getYimpl(this.b)));
    }

    @dza
    public final om getAlignment() {
        return this.a;
    }

    /* JADX INFO: renamed from: getOffset-nOcc-ac, reason: not valid java name */
    public final long m4911getOffsetnOccac() {
        return this.b;
    }

    private vm(om omVar, long j) {
        this.a = omVar;
        this.b = j;
    }
}
