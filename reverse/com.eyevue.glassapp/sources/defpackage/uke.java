package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class uke {
    private uke() {
    }

    @vv1
    public static mf addAdGroupToAdPlaybackState(mf mfVar, long j, long j2, long... jArr) {
        long mediaPeriodPositionUsForContent = getMediaPeriodPositionUsForContent(j, -1, mfVar);
        int i = mfVar.e;
        while (i < mfVar.b && mfVar.getAdGroup(i).a != Long.MIN_VALUE && mfVar.getAdGroup(i).a <= mediaPeriodPositionUsForContent) {
            i++;
        }
        mf mfVarWithContentResumeOffsetUs = mfVar.withNewAdGroup(i, mediaPeriodPositionUsForContent).withIsServerSideInserted(i, true).withAdCount(i, jArr.length).withAdDurationsUs(i, jArr).withContentResumeOffsetUs(i, j2);
        mf mfVarWithSkippedAd = mfVarWithContentResumeOffsetUs;
        for (int i2 = 0; i2 < jArr.length && jArr[i2] == 0; i2++) {
            mfVarWithSkippedAd = mfVarWithSkippedAd.withSkippedAd(i, i2);
        }
        return correctFollowingAdGroupTimes(mfVarWithSkippedAd, i, x8h.sum(jArr), j2);
    }

    private static mf correctFollowingAdGroupTimes(mf mfVar, int i, long j, long j2) {
        long j3 = (-j) + j2;
        while (true) {
            i++;
            if (i >= mfVar.b) {
                return mfVar;
            }
            long j4 = mfVar.getAdGroup(i).a;
            if (j4 != Long.MIN_VALUE) {
                mfVar = mfVar.withAdGroupTimeUs(i, j4 + j3);
            }
        }
    }

    public static int getAdCountInGroup(mf mfVar, int i) {
        int i2 = mfVar.getAdGroup(i).b;
        if (i2 == -1) {
            return 0;
        }
        return i2;
    }

    public static long getMediaPeriodPositionUs(long j, q8a.b bVar, mf mfVar) {
        return bVar.isAd() ? getMediaPeriodPositionUsForAd(j, bVar.b, bVar.c, mfVar) : getMediaPeriodPositionUsForContent(j, bVar.e, mfVar);
    }

    public static long getMediaPeriodPositionUsForAd(long j, int i, int i2, mf mfVar) {
        int i3;
        mf.b adGroup = mfVar.getAdGroup(i);
        long j2 = j - adGroup.a;
        int i4 = mfVar.e;
        while (true) {
            i3 = 0;
            if (i4 >= i) {
                break;
            }
            mf.b adGroup2 = mfVar.getAdGroup(i4);
            while (i3 < getAdCountInGroup(mfVar, i4)) {
                j2 -= adGroup2.g[i3];
                i3++;
            }
            j2 += adGroup2.i;
            i4++;
        }
        if (i2 < getAdCountInGroup(mfVar, i)) {
            while (i3 < i2) {
                j2 -= adGroup.g[i3];
                i3++;
            }
        }
        return j2;
    }

    public static long getMediaPeriodPositionUsForContent(long j, int i, mf mfVar) {
        if (i == -1) {
            i = mfVar.b;
        }
        long j2 = 0;
        for (int i2 = mfVar.e; i2 < i; i2++) {
            mf.b adGroup = mfVar.getAdGroup(i2);
            long j3 = adGroup.a;
            if (j3 == Long.MIN_VALUE || j3 > j - j2) {
                break;
            }
            for (int i3 = 0; i3 < getAdCountInGroup(mfVar, i2); i3++) {
                j2 += adGroup.g[i3];
            }
            long j4 = adGroup.i;
            j2 -= j4;
            long j5 = adGroup.a;
            long j6 = j - j2;
            if (j4 + j5 > j6) {
                return Math.max(j5, j6);
            }
        }
        return j - j2;
    }

    public static long getStreamPositionUs(yhc yhcVar, Object obj) {
        gcg currentTimeline = yhcVar.getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return ij1.b;
        }
        gcg.b period = currentTimeline.getPeriod(yhcVar.getCurrentPeriodIndex(), new gcg.b());
        if (!Objects.equals(period.getAdsId(), obj)) {
            return ij1.b;
        }
        if (!yhcVar.isPlayingAd()) {
            return getStreamPositionUsForContent(x8h.msToUs(yhcVar.getCurrentPosition()) - period.getPositionInWindowUs(), -1, period.g);
        }
        return getStreamPositionUsForAd(x8h.msToUs(yhcVar.getCurrentPosition()), yhcVar.getCurrentAdGroupIndex(), yhcVar.getCurrentAdIndexInAdGroup(), period.g);
    }

    public static long getStreamPositionUsForAd(long j, int i, int i2, mf mfVar) {
        int i3;
        mf.b adGroup = mfVar.getAdGroup(i);
        long j2 = j + adGroup.a;
        int i4 = mfVar.e;
        while (true) {
            i3 = 0;
            if (i4 >= i) {
                break;
            }
            mf.b adGroup2 = mfVar.getAdGroup(i4);
            while (i3 < getAdCountInGroup(mfVar, i4)) {
                j2 += adGroup2.g[i3];
                i3++;
            }
            j2 -= adGroup2.i;
            i4++;
        }
        if (i2 < getAdCountInGroup(mfVar, i)) {
            while (i3 < i2) {
                j2 += adGroup.g[i3];
                i3++;
            }
        }
        return j2;
    }

    public static long getStreamPositionUsForContent(long j, int i, mf mfVar) {
        if (i == -1) {
            i = mfVar.b;
        }
        long j2 = 0;
        for (int i2 = mfVar.e; i2 < i; i2++) {
            mf.b adGroup = mfVar.getAdGroup(i2);
            long j3 = adGroup.a;
            if (j3 == Long.MIN_VALUE || j3 > j) {
                break;
            }
            long j4 = j3 + j2;
            for (int i3 = 0; i3 < getAdCountInGroup(mfVar, i2); i3++) {
                j2 += adGroup.g[i3];
            }
            long j5 = adGroup.i;
            j2 -= j5;
            if (adGroup.a + j5 > j) {
                return Math.max(j4, j + j2);
            }
        }
        return j + j2;
    }

    public static long getStreamPositionUs(long j, q8a.b bVar, mf mfVar) {
        if (bVar.isAd()) {
            return getStreamPositionUsForAd(j, bVar.b, bVar.c, mfVar);
        }
        return getStreamPositionUsForContent(j, bVar.e, mfVar);
    }
}
