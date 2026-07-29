package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class se3 implements qe3 {
    public final ex1 b;
    public final long c;

    public se3(ex1 ex1Var, long j) {
        this.b = ex1Var;
        this.c = j;
    }

    @Override // defpackage.qe3
    public long getAvailableSegmentCount(long j, long j2) {
        return this.b.d;
    }

    @Override // defpackage.qe3
    public long getDurationUs(long j, long j2) {
        return this.b.g[(int) j];
    }

    @Override // defpackage.qe3
    public long getFirstAvailableSegmentNum(long j, long j2) {
        return 0L;
    }

    @Override // defpackage.qe3
    public long getFirstSegmentNum() {
        return 0L;
    }

    @Override // defpackage.qe3
    public long getNextSegmentAvailableTimeUs(long j, long j2) {
        return ij1.b;
    }

    @Override // defpackage.qe3
    public long getSegmentCount(long j) {
        return this.b.d;
    }

    @Override // defpackage.qe3
    public long getSegmentNum(long j, long j2) {
        return this.b.getChunkIndex(j + this.c);
    }

    @Override // defpackage.qe3
    public v6d getSegmentUrl(long j) {
        ex1 ex1Var = this.b;
        int i = (int) j;
        return new v6d(null, ex1Var.f[i], ex1Var.e[i]);
    }

    @Override // defpackage.qe3
    public long getTimeUs(long j) {
        return this.b.h[(int) j] - this.c;
    }

    @Override // defpackage.qe3
    public boolean isExplicit() {
        return true;
    }
}
