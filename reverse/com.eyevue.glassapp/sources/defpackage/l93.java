package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public interface l93 {
    boolean addCues(m93 m93Var, long j);

    void clear();

    void discardCuesBeforeTimeUs(long j);

    qk7<d93> getCuesAtTimeUs(long j);

    long getNextCueChangeTimeUs(long j);

    long getPreviousCueChangeTimeUs(long j);
}
