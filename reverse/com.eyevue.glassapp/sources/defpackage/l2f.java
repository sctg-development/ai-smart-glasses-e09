package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class l2f implements qe3 {
    public final v6d b;

    public l2f(v6d v6dVar) {
        this.b = v6dVar;
    }

    @Override // defpackage.qe3
    public long getAvailableSegmentCount(long j, long j2) {
        return 1L;
    }

    @Override // defpackage.qe3
    public long getDurationUs(long j, long j2) {
        return j2;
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
        return 1L;
    }

    @Override // defpackage.qe3
    public long getSegmentNum(long j, long j2) {
        return 0L;
    }

    @Override // defpackage.qe3
    public v6d getSegmentUrl(long j) {
        return this.b;
    }

    @Override // defpackage.qe3
    public long getTimeUs(long j) {
        return 0L;
    }

    @Override // defpackage.qe3
    public boolean isExplicit() {
        return true;
    }
}
