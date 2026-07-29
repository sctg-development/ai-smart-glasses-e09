package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class p8f extends qc1 {
    public final long c;

    public /* synthetic */ p8f(long j, oo3 oo3Var) {
        this(j);
    }

    @Override // defpackage.qc1
    /* JADX INFO: renamed from: applyTo-Pq9zytI, reason: not valid java name */
    public void mo3827applyToPq9zytI(long j, @dza pvb pvbVar, float f) {
        long jM1583copywmQWz5c$default;
        pvbVar.setAlpha(1.0f);
        if (f == 1.0f) {
            jM1583copywmQWz5c$default = this.c;
        } else {
            long j2 = this.c;
            jM1583copywmQWz5c$default = e92.m1583copywmQWz5c$default(j2, e92.m1586getAlphaimpl(j2) * f, 0.0f, 0.0f, 0.0f, 14, null);
        }
        pvbVar.mo3888setColor8_81llA(jM1583copywmQWz5c$default);
        if (pvbVar.getShader() != null) {
            pvbVar.setShader(null);
        }
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p8f) && e92.m1585equalsimpl0(this.c, ((p8f) obj).c);
    }

    /* JADX INFO: renamed from: getValue-0d7_KjU, reason: not valid java name */
    public final long m3828getValue0d7_KjU() {
        return this.c;
    }

    public int hashCode() {
        return e92.m1591hashCodeimpl(this.c);
    }

    @dza
    public String toString() {
        return "SolidColor(value=" + ((Object) e92.m1592toStringimpl(this.c)) + ')';
    }

    private p8f(long j) {
        super(null);
        this.c = j;
    }
}
