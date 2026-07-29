package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface qe3 {
    public static final int a = -1;

    long getAvailableSegmentCount(long j, long j2);

    long getDurationUs(long j, long j2);

    long getFirstAvailableSegmentNum(long j, long j2);

    long getFirstSegmentNum();

    long getNextSegmentAvailableTimeUs(long j, long j2);

    long getSegmentCount(long j);

    long getSegmentNum(long j, long j2);

    v6d getSegmentUrl(long j);

    long getTimeUs(long j);

    boolean isExplicit();
}
