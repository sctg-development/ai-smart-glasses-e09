package androidx.media3.exoplayer;

import android.util.Pair;
import defpackage.gcg;
import defpackage.h27;
import defpackage.ihc;
import defpackage.ij1;
import defpackage.l1b;
import defpackage.o4a;
import defpackage.p4a;
import defpackage.pn;
import defpackage.q8a;
import defpackage.qk7;
import defpackage.r80;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class m {
    public static final long s = 1000000000000L;
    public static final int t = 100;
    public static final int u = 1;
    public static final int v = 2;
    public final pn c;
    public final h27 d;
    public final l.a e;
    public long f;
    public int g;
    public boolean h;
    public ExoPlayer.c i;

    @l1b
    public l j;

    @l1b
    public l k;

    @l1b
    public l l;

    @l1b
    public l m;

    @l1b
    public l n;
    public int o;

    @l1b
    public Object p;
    public long q;
    public final gcg.b a = new gcg.b();
    public final gcg.d b = new gcg.d();
    public List<l> r = new ArrayList();

    public m(pn pnVar, h27 h27Var, l.a aVar, ExoPlayer.c cVar) {
        this.c = pnVar;
        this.d = h27Var;
        this.e = aVar;
        this.i = cVar;
    }

    public static boolean b(long j, long j2) {
        return j == ij1.b || j == j2;
    }

    private boolean canKeepMediaPeriodHolder(p4a p4aVar, p4a p4aVar2) {
        return p4aVar.b == p4aVar2.b && p4aVar.a.equals(p4aVar2.a);
    }

    @l1b
    private Pair<Object, Long> getDefaultPeriodPositionOfNextWindow(gcg gcgVar, Object obj, long j) {
        int nextWindowIndex = gcgVar.getNextWindowIndex(gcgVar.getPeriodByUid(obj, this.a).c, this.g, this.h);
        if (nextWindowIndex != -1) {
            return gcgVar.getPeriodPositionUs(this.b, this.a, nextWindowIndex, ij1.b, j);
        }
        return null;
    }

    @l1b
    private p4a getFirstMediaPeriodInfo(ihc ihcVar) {
        return getMediaPeriodInfo(ihcVar.a, ihcVar.b, ihcVar.c, ihcVar.s);
    }

    @l1b
    private p4a getFirstMediaPeriodInfoOfNextPeriod(gcg gcgVar, l lVar, long j) {
        long j2;
        long j3;
        Object obj;
        long j4;
        long j5;
        long jResolvePeriodUidToWindowSequenceNumberInPreloadPeriods;
        p4a p4aVar = lVar.h;
        int nextPeriodIndex = gcgVar.getNextPeriodIndex(gcgVar.getIndexOfPeriod(p4aVar.a.a), this.a, this.b, this.g, this.h);
        if (nextPeriodIndex == -1) {
            return null;
        }
        int i = gcgVar.getPeriod(nextPeriodIndex, this.a, true).c;
        Object objCheckNotNull = r80.checkNotNull(this.a.b);
        long j6 = p4aVar.a.d;
        if (gcgVar.getWindow(i, this.b).n == nextPeriodIndex) {
            Pair<Object, Long> periodPositionUs = gcgVar.getPeriodPositionUs(this.b, this.a, i, ij1.b, Math.max(0L, j));
            if (periodPositionUs == null) {
                return null;
            }
            Object obj2 = periodPositionUs.first;
            long jLongValue = ((Long) periodPositionUs.second).longValue();
            l next = lVar.getNext();
            if (next == null || !next.b.equals(obj2)) {
                jResolvePeriodUidToWindowSequenceNumberInPreloadPeriods = resolvePeriodUidToWindowSequenceNumberInPreloadPeriods(obj2);
                if (jResolvePeriodUidToWindowSequenceNumberInPreloadPeriods == -1) {
                    jResolvePeriodUidToWindowSequenceNumberInPreloadPeriods = this.f;
                    this.f = 1 + jResolvePeriodUidToWindowSequenceNumberInPreloadPeriods;
                }
            } else {
                jResolvePeriodUidToWindowSequenceNumberInPreloadPeriods = next.h.a.d;
            }
            j2 = jResolvePeriodUidToWindowSequenceNumberInPreloadPeriods;
            j3 = -9223372036854775807L;
            obj = obj2;
            j4 = jLongValue;
        } else {
            j2 = j6;
            j3 = 0;
            obj = objCheckNotNull;
            j4 = 0;
        }
        q8a.b bVarResolveMediaPeriodIdForAds = resolveMediaPeriodIdForAds(gcgVar, obj, j4, j2, this.b, this.a);
        if (j3 == ij1.b || p4aVar.c == ij1.b) {
            j5 = j4;
        } else {
            boolean zHasServerSideInsertedAds = hasServerSideInsertedAds(p4aVar.a.a, gcgVar);
            if (bVarResolveMediaPeriodIdForAds.isAd() && zHasServerSideInsertedAds) {
                j3 = p4aVar.c;
            } else if (zHasServerSideInsertedAds) {
                j5 = p4aVar.c;
            }
            j5 = j4;
        }
        return getMediaPeriodInfo(gcgVar, bVarResolveMediaPeriodIdForAds, j3, j5);
    }

    @l1b
    private p4a getFollowingMediaPeriodInfo(gcg gcgVar, l lVar, long j) {
        p4a p4aVar = lVar.h;
        long rendererOffset = (lVar.getRendererOffset() + p4aVar.e) - j;
        return p4aVar.h ? getFirstMediaPeriodInfoOfNextPeriod(gcgVar, lVar, rendererOffset) : getFollowingMediaPeriodInfoOfCurrentPeriod(gcgVar, lVar, rendererOffset);
    }

    @l1b
    private p4a getFollowingMediaPeriodInfoOfCurrentPeriod(gcg gcgVar, l lVar, long j) {
        p4a p4aVar = lVar.h;
        q8a.b bVar = p4aVar.a;
        gcgVar.getPeriodByUid(bVar.a, this.a);
        boolean z = p4aVar.g;
        if (!bVar.isAd()) {
            int i = bVar.e;
            if (i != -1 && this.a.isLivePostrollPlaceholder(i)) {
                return getFirstMediaPeriodInfoOfNextPeriod(gcgVar, lVar, j);
            }
            int firstAdIndexToPlay = this.a.getFirstAdIndexToPlay(bVar.e);
            boolean z2 = this.a.isServerSideInsertedAdGroup(bVar.e) && this.a.getAdState(bVar.e, firstAdIndexToPlay) == 3;
            if (firstAdIndexToPlay == this.a.getAdCountInAdGroup(bVar.e) || z2) {
                return getMediaPeriodInfoForContent(gcgVar, bVar.a, getMinStartPositionAfterAdGroupUs(gcgVar, bVar.a, bVar.e), p4aVar.e, bVar.d, false);
            }
            return getMediaPeriodInfoForAd(gcgVar, bVar.a, bVar.e, firstAdIndexToPlay, p4aVar.e, bVar.d, z);
        }
        int i2 = bVar.b;
        int adCountInAdGroup = this.a.getAdCountInAdGroup(i2);
        if (adCountInAdGroup == -1) {
            return null;
        }
        int nextAdIndexToPlay = this.a.getNextAdIndexToPlay(i2, bVar.c);
        if (nextAdIndexToPlay < adCountInAdGroup) {
            return getMediaPeriodInfoForAd(gcgVar, bVar.a, i2, nextAdIndexToPlay, p4aVar.c, bVar.d, z);
        }
        long jLongValue = p4aVar.c;
        if (jLongValue == ij1.b) {
            gcg.d dVar = this.b;
            gcg.b bVar2 = this.a;
            Pair<Object, Long> periodPositionUs = gcgVar.getPeriodPositionUs(dVar, bVar2, bVar2.c, ij1.b, Math.max(0L, j));
            if (periodPositionUs == null) {
                return null;
            }
            jLongValue = ((Long) periodPositionUs.second).longValue();
        }
        return getMediaPeriodInfoForContent(gcgVar, bVar.a, Math.max(getMinStartPositionAfterAdGroupUs(gcgVar, bVar.a, bVar.b), jLongValue), p4aVar.c, bVar.d, z);
    }

    private p4a getMediaPeriodInfo(gcg gcgVar, q8a.b bVar, long j, long j2) {
        gcgVar.getPeriodByUid(bVar.a, this.a);
        return bVar.isAd() ? getMediaPeriodInfoForAd(gcgVar, bVar.a, bVar.b, bVar.c, j, bVar.d, false) : getMediaPeriodInfoForContent(gcgVar, bVar.a, j2, j, bVar.d, false);
    }

    private p4a getMediaPeriodInfoForAd(gcg gcgVar, Object obj, int i, int i2, long j, long j2, boolean z) {
        q8a.b bVar = new q8a.b(obj, i, i2, j2);
        long adDurationUs = gcgVar.getPeriodByUid(bVar.a, this.a).getAdDurationUs(bVar.b, bVar.c);
        long adResumePositionUs = i2 == this.a.getFirstAdIndexToPlay(i) ? this.a.getAdResumePositionUs() : 0L;
        return new p4a(bVar, (adDurationUs == ij1.b || adResumePositionUs < adDurationUs) ? adResumePositionUs : Math.max(0L, adDurationUs - 1), j, ij1.b, adDurationUs, z, this.a.isServerSideInsertedAdGroup(bVar.b), false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6  */
    private p4a getMediaPeriodInfoForContent(gcg gcgVar, Object obj, long j, long j2, long j3, boolean z) {
        boolean z2;
        long j4;
        long adGroupTimeUs;
        long j5;
        long jMax = j;
        gcgVar.getPeriodByUid(obj, this.a);
        int adGroupIndexAfterPositionUs = this.a.getAdGroupIndexAfterPositionUs(jMax);
        int i = 1;
        if (adGroupIndexAfterPositionUs == -1) {
            if (this.a.getAdGroupCount() > 0) {
                gcg.b bVar = this.a;
                if (bVar.isServerSideInsertedAdGroup(bVar.getRemovedAdGroupCount())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
        } else if (this.a.isServerSideInsertedAdGroup(adGroupIndexAfterPositionUs)) {
            long adGroupTimeUs2 = this.a.getAdGroupTimeUs(adGroupIndexAfterPositionUs);
            gcg.b bVar2 = this.a;
            if (adGroupTimeUs2 == bVar2.d && bVar2.hasPlayedAdGroup(adGroupIndexAfterPositionUs)) {
                z2 = true;
                adGroupIndexAfterPositionUs = -1;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        q8a.b bVar3 = new q8a.b(obj, j3, adGroupIndexAfterPositionUs);
        boolean zIsLastInPeriod = isLastInPeriod(bVar3);
        boolean zIsLastInWindow = isLastInWindow(gcgVar, bVar3);
        boolean zIsLastInTimeline = isLastInTimeline(gcgVar, bVar3, zIsLastInPeriod);
        boolean z3 = (adGroupIndexAfterPositionUs == -1 || !this.a.isServerSideInsertedAdGroup(adGroupIndexAfterPositionUs) || this.a.isLivePostrollPlaceholder(adGroupIndexAfterPositionUs)) ? false : true;
        boolean z4 = adGroupIndexAfterPositionUs != -1 && this.a.isLivePostrollPlaceholder(adGroupIndexAfterPositionUs) && this.a.isServerSideInsertedAdGroup(adGroupIndexAfterPositionUs);
        if (adGroupIndexAfterPositionUs == -1 || z4) {
            if (z2) {
                adGroupTimeUs = this.a.d;
            } else {
                j4 = -9223372036854775807L;
            }
            if (j4 != ij1.b || j4 == Long.MIN_VALUE) {
                j5 = this.a.d;
            } else {
                j5 = j4;
            }
            if (j5 != ij1.b && jMax >= j5) {
                if (!zIsLastInTimeline && z2) {
                    i = 0;
                }
                jMax = Math.max(0L, j5 - ((long) i));
            }
            return new p4a(bVar3, jMax, j2, j4, j5, z, z3, zIsLastInPeriod, zIsLastInWindow, zIsLastInTimeline);
        }
        adGroupTimeUs = this.a.getAdGroupTimeUs(adGroupIndexAfterPositionUs);
        j4 = adGroupTimeUs;
        if (j4 != ij1.b) {
            j5 = this.a.d;
        } else {
            j5 = this.a.d;
        }
        if (j5 != ij1.b) {
            if (!zIsLastInTimeline) {
                i = 0;
            }
            jMax = Math.max(0L, j5 - ((long) i));
        }
        return new p4a(bVar3, jMax, j2, j4, j5, z, z3, zIsLastInPeriod, zIsLastInWindow, zIsLastInTimeline);
    }

    private p4a getMediaPeriodInfoForPeriodPosition(gcg gcgVar, Object obj, long j, long j2) {
        q8a.b bVarResolveMediaPeriodIdForAds = resolveMediaPeriodIdForAds(gcgVar, obj, j, j2, this.b, this.a);
        return bVarResolveMediaPeriodIdForAds.isAd() ? getMediaPeriodInfoForAd(gcgVar, bVarResolveMediaPeriodIdForAds.a, bVarResolveMediaPeriodIdForAds.b, bVarResolveMediaPeriodIdForAds.c, j, bVarResolveMediaPeriodIdForAds.d, false) : getMediaPeriodInfoForContent(gcgVar, bVarResolveMediaPeriodIdForAds.a, j, ij1.b, bVarResolveMediaPeriodIdForAds.d, false);
    }

    private long getMinStartPositionAfterAdGroupUs(gcg gcgVar, Object obj, int i) {
        gcgVar.getPeriodByUid(obj, this.a);
        long adGroupTimeUs = this.a.getAdGroupTimeUs(i);
        return adGroupTimeUs == Long.MIN_VALUE ? this.a.d : adGroupTimeUs + this.a.getContentResumeOffsetUs(i);
    }

    private boolean hasServerSideInsertedAds(Object obj, gcg gcgVar) {
        int adGroupCount = gcgVar.getPeriodByUid(obj, this.a).getAdGroupCount();
        int removedAdGroupCount = this.a.getRemovedAdGroupCount();
        return adGroupCount > 0 && this.a.isServerSideInsertedAdGroup(removedAdGroupCount) && (adGroupCount > 1 || this.a.getAdGroupTimeUs(removedAdGroupCount) != Long.MIN_VALUE);
    }

    private boolean isLastInPeriod(q8a.b bVar) {
        return !bVar.isAd() && bVar.e == -1;
    }

    private boolean isLastInTimeline(gcg gcgVar, q8a.b bVar, boolean z) {
        int indexOfPeriod = gcgVar.getIndexOfPeriod(bVar.a);
        return !gcgVar.getWindow(gcgVar.getPeriod(indexOfPeriod, this.a).c, this.b).i && gcgVar.isLastPeriod(indexOfPeriod, this.a, this.b, this.g, this.h) && z;
    }

    private boolean isLastInWindow(gcg gcgVar, q8a.b bVar) {
        if (isLastInPeriod(bVar)) {
            return gcgVar.getWindow(gcgVar.getPeriodByUid(bVar.a, this.a).c, this.b).o == gcgVar.getIndexOfPeriod(bVar.a);
        }
        return false;
    }

    private static boolean isSkippableAdPeriod(gcg.b bVar) {
        int adGroupCount = bVar.getAdGroupCount();
        if (adGroupCount == 0) {
            return false;
        }
        if ((adGroupCount == 1 && bVar.isLivePostrollPlaceholder(0)) || !bVar.isServerSideInsertedAdGroup(bVar.getRemovedAdGroupCount())) {
            return false;
        }
        long contentResumeOffsetUs = 0;
        if (bVar.getAdGroupIndexForPositionUs(0L) != -1) {
            return false;
        }
        if (bVar.d == 0) {
            return true;
        }
        int i = adGroupCount - (bVar.isLivePostrollPlaceholder(adGroupCount + (-1)) ? 2 : 1);
        for (int i2 = 0; i2 <= i; i2++) {
            contentResumeOffsetUs += bVar.getContentResumeOffsetUs(i2);
        }
        return bVar.d <= contentResumeOffsetUs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyQueueUpdate$0(qk7.a aVar, q8a.b bVar) {
        this.c.updateMediaPeriodQueueInfo(aVar.build(), bVar);
    }

    private void notifyQueueUpdate() {
        final qk7.a aVarBuilder = qk7.builder();
        for (l next = this.j; next != null; next = next.getNext()) {
            aVarBuilder.add(next.h.a);
        }
        l lVar = this.k;
        final q8a.b bVar = lVar == null ? null : lVar.h.a;
        this.d.post(new Runnable() { // from class: q4a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$notifyQueueUpdate$0(aVarBuilder, bVar);
            }
        });
    }

    private void releaseAndResetPreloadPriorityList(List<l> list) {
        for (int i = 0; i < this.r.size(); i++) {
            this.r.get(i).release();
        }
        this.r = list;
        this.n = null;
        maybeUpdatePreloadMediaPeriodHolder();
    }

    @l1b
    private l removePreloadedMediaPeriodHolder(p4a p4aVar) {
        for (int i = 0; i < this.r.size(); i++) {
            if (this.r.get(i).canBeUsedForMediaPeriodInfo(p4aVar)) {
                return this.r.remove(i);
            }
        }
        return null;
    }

    private long resolvePeriodUidToWindowSequenceNumber(gcg gcgVar, Object obj) {
        int indexOfPeriod;
        int i = gcgVar.getPeriodByUid(obj, this.a).c;
        Object obj2 = this.p;
        if (obj2 != null && (indexOfPeriod = gcgVar.getIndexOfPeriod(obj2)) != -1 && gcgVar.getPeriod(indexOfPeriod, this.a).c == i) {
            return this.q;
        }
        for (l next = this.j; next != null; next = next.getNext()) {
            if (next.b.equals(obj)) {
                return next.h.a.d;
            }
        }
        for (l next2 = this.j; next2 != null; next2 = next2.getNext()) {
            int indexOfPeriod2 = gcgVar.getIndexOfPeriod(next2.b);
            if (indexOfPeriod2 != -1 && gcgVar.getPeriod(indexOfPeriod2, this.a).c == i) {
                return next2.h.a.d;
            }
        }
        long jResolvePeriodUidToWindowSequenceNumberInPreloadPeriods = resolvePeriodUidToWindowSequenceNumberInPreloadPeriods(obj);
        if (jResolvePeriodUidToWindowSequenceNumberInPreloadPeriods != -1) {
            return jResolvePeriodUidToWindowSequenceNumberInPreloadPeriods;
        }
        long j = this.f;
        this.f = 1 + j;
        if (this.j == null) {
            this.p = obj;
            this.q = j;
        }
        return j;
    }

    private long resolvePeriodUidToWindowSequenceNumberInPreloadPeriods(Object obj) {
        for (int i = 0; i < this.r.size(); i++) {
            l lVar = this.r.get(i);
            if (lVar.b.equals(obj)) {
                return lVar.h.a.d;
            }
        }
        return -1L;
    }

    private int updateForPlaybackModeChange(gcg gcgVar) {
        l next = this.j;
        if (next == null) {
            return 0;
        }
        int indexOfPeriod = gcgVar.getIndexOfPeriod(next.b);
        while (true) {
            indexOfPeriod = gcgVar.getNextPeriodIndex(indexOfPeriod, this.a, this.b, this.g, this.h);
            while (((l) r80.checkNotNull(next)).getNext() != null && !next.h.h) {
                next = next.getNext();
            }
            l next2 = next.getNext();
            if (indexOfPeriod == -1 || next2 == null || gcgVar.getIndexOfPeriod(next2.b) != indexOfPeriod) {
                break;
            }
            next = next2;
        }
        int iRemoveAfter = removeAfter(next);
        next.h = getUpdatedMediaPeriodInfo(gcgVar, next.h);
        return iRemoveAfter;
    }

    @l1b
    public l advancePlayingPeriod() {
        l lVar = this.j;
        if (lVar == null) {
            return null;
        }
        if (lVar == this.k) {
            this.k = lVar.getNext();
        }
        l lVar2 = this.j;
        if (lVar2 == this.l) {
            this.l = lVar2.getNext();
        }
        this.j.release();
        int i = this.o - 1;
        this.o = i;
        if (i == 0) {
            this.m = null;
            l lVar3 = this.j;
            this.p = lVar3.b;
            this.q = lVar3.h.a.d;
        }
        this.j = this.j.getNext();
        notifyQueueUpdate();
        return this.j;
    }

    public l advancePrewarmingPeriod() {
        this.l = ((l) r80.checkStateNotNull(this.l)).getNext();
        notifyQueueUpdate();
        return (l) r80.checkStateNotNull(this.l);
    }

    public l advanceReadingPeriod() {
        l lVar = this.l;
        l lVar2 = this.k;
        if (lVar == lVar2) {
            this.l = ((l) r80.checkStateNotNull(lVar2)).getNext();
        }
        this.k = ((l) r80.checkStateNotNull(this.k)).getNext();
        notifyQueueUpdate();
        return (l) r80.checkStateNotNull(this.k);
    }

    public void clear() {
        if (this.o == 0) {
            return;
        }
        l next = (l) r80.checkStateNotNull(this.j);
        this.p = next.b;
        this.q = next.h.a.d;
        while (next != null) {
            next.release();
            next = next.getNext();
        }
        this.j = null;
        this.m = null;
        this.k = null;
        this.l = null;
        this.o = 0;
        notifyQueueUpdate();
    }

    public l enqueueNextMediaPeriodHolder(p4a p4aVar) {
        l lVar = this.m;
        long rendererOffset = lVar == null ? 1000000000000L : (lVar.getRendererOffset() + this.m.h.e) - p4aVar.b;
        l lVarRemovePreloadedMediaPeriodHolder = removePreloadedMediaPeriodHolder(p4aVar);
        if (lVarRemovePreloadedMediaPeriodHolder == null) {
            lVarRemovePreloadedMediaPeriodHolder = this.e.create(p4aVar, rendererOffset);
        } else {
            lVarRemovePreloadedMediaPeriodHolder.h = p4aVar;
            lVarRemovePreloadedMediaPeriodHolder.setRendererOffset(rendererOffset);
        }
        l lVar2 = this.m;
        if (lVar2 != null) {
            lVar2.setNext(lVarRemovePreloadedMediaPeriodHolder);
        } else {
            this.j = lVarRemovePreloadedMediaPeriodHolder;
            this.k = lVarRemovePreloadedMediaPeriodHolder;
            this.l = lVarRemovePreloadedMediaPeriodHolder;
        }
        this.p = null;
        this.m = lVarRemovePreloadedMediaPeriodHolder;
        this.o++;
        notifyQueueUpdate();
        return lVarRemovePreloadedMediaPeriodHolder;
    }

    @l1b
    public l getLoadingPeriod() {
        return this.m;
    }

    @l1b
    public p4a getNextMediaPeriodInfo(long j, ihc ihcVar) {
        l lVar = this.m;
        return lVar == null ? getFirstMediaPeriodInfo(ihcVar) : getFollowingMediaPeriodInfo(ihcVar.a, lVar, j);
    }

    @l1b
    public l getPlayingPeriod() {
        return this.j;
    }

    @l1b
    public l getPreloadHolderByMediaPeriod(o4a o4aVar) {
        for (int i = 0; i < this.r.size(); i++) {
            l lVar = this.r.get(i);
            if (lVar.a == o4aVar) {
                return lVar;
            }
        }
        return null;
    }

    @l1b
    public l getPreloadingPeriod() {
        return this.n;
    }

    @l1b
    public l getPrewarmingPeriod() {
        return this.l;
    }

    @l1b
    public l getReadingPeriod() {
        return this.k;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    public p4a getUpdatedMediaPeriodInfo(gcg gcgVar, p4a p4aVar) {
        long durationUs;
        long j;
        int i;
        boolean zIsServerSideInsertedAdGroup;
        int i2;
        q8a.b bVar = p4aVar.a;
        boolean zIsLastInPeriod = isLastInPeriod(bVar);
        boolean zIsLastInWindow = isLastInWindow(gcgVar, bVar);
        boolean zIsLastInTimeline = isLastInTimeline(gcgVar, bVar, zIsLastInPeriod);
        gcgVar.getPeriodByUid(p4aVar.a.a, this.a);
        long adGroupTimeUs = (bVar.isAd() || (i2 = bVar.e) == -1) ? -9223372036854775807L : this.a.getAdGroupTimeUs(i2);
        if (!bVar.isAd()) {
            if (adGroupTimeUs == ij1.b || adGroupTimeUs == Long.MIN_VALUE) {
                durationUs = this.a.getDurationUs();
            } else {
                j = adGroupTimeUs;
            }
            if (bVar.isAd()) {
                zIsServerSideInsertedAdGroup = this.a.isServerSideInsertedAdGroup(bVar.b);
            } else {
                i = bVar.e;
                if (i == -1 && this.a.isServerSideInsertedAdGroup(i)) {
                    zIsServerSideInsertedAdGroup = true;
                } else {
                    zIsServerSideInsertedAdGroup = false;
                }
            }
            return new p4a(bVar, p4aVar.b, p4aVar.c, adGroupTimeUs, j, p4aVar.f, zIsServerSideInsertedAdGroup, zIsLastInPeriod, zIsLastInWindow, zIsLastInTimeline);
        }
        durationUs = this.a.getAdDurationUs(bVar.b, bVar.c);
        j = durationUs;
        if (bVar.isAd()) {
            zIsServerSideInsertedAdGroup = this.a.isServerSideInsertedAdGroup(bVar.b);
        } else {
            i = bVar.e;
            if (i == -1) {
                zIsServerSideInsertedAdGroup = false;
            } else {
                zIsServerSideInsertedAdGroup = false;
            }
        }
        return new p4a(bVar, p4aVar.b, p4aVar.c, adGroupTimeUs, j, p4aVar.f, zIsServerSideInsertedAdGroup, zIsLastInPeriod, zIsLastInWindow, zIsLastInTimeline);
    }

    public void invalidatePreloadPool(gcg gcgVar) {
        l lVar;
        if (this.i.a == ij1.b || (lVar = this.m) == null) {
            releasePreloadPool();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Pair<Object, Long> defaultPeriodPositionOfNextWindow = getDefaultPeriodPositionOfNextWindow(gcgVar, lVar.h.a.a, 0L);
        if (defaultPeriodPositionOfNextWindow != null && !gcgVar.getWindow(gcgVar.getPeriodByUid(defaultPeriodPositionOfNextWindow.first, this.a).c, this.b).isLive()) {
            long jResolvePeriodUidToWindowSequenceNumberInPreloadPeriods = resolvePeriodUidToWindowSequenceNumberInPreloadPeriods(defaultPeriodPositionOfNextWindow.first);
            if (jResolvePeriodUidToWindowSequenceNumberInPreloadPeriods == -1) {
                jResolvePeriodUidToWindowSequenceNumberInPreloadPeriods = this.f;
                this.f = 1 + jResolvePeriodUidToWindowSequenceNumberInPreloadPeriods;
            }
            p4a mediaPeriodInfoForPeriodPosition = getMediaPeriodInfoForPeriodPosition(gcgVar, defaultPeriodPositionOfNextWindow.first, ((Long) defaultPeriodPositionOfNextWindow.second).longValue(), jResolvePeriodUidToWindowSequenceNumberInPreloadPeriods);
            l lVarRemovePreloadedMediaPeriodHolder = removePreloadedMediaPeriodHolder(mediaPeriodInfoForPeriodPosition);
            if (lVarRemovePreloadedMediaPeriodHolder == null) {
                lVarRemovePreloadedMediaPeriodHolder = this.e.create(mediaPeriodInfoForPeriodPosition, (lVar.getRendererOffset() + lVar.h.e) - mediaPeriodInfoForPeriodPosition.b);
            }
            arrayList.add(lVarRemovePreloadedMediaPeriodHolder);
        }
        releaseAndResetPreloadPriorityList(arrayList);
    }

    public boolean isLoading(o4a o4aVar) {
        l lVar = this.m;
        return lVar != null && lVar.a == o4aVar;
    }

    public boolean isPreloading(o4a o4aVar) {
        l lVar = this.n;
        return lVar != null && lVar.a == o4aVar;
    }

    public void maybeUpdatePreloadMediaPeriodHolder() {
        l lVar = this.n;
        if (lVar == null || lVar.isFullyPreloaded()) {
            this.n = null;
            for (int i = 0; i < this.r.size(); i++) {
                l lVar2 = this.r.get(i);
                if (!lVar2.isFullyPreloaded()) {
                    this.n = lVar2;
                    return;
                }
            }
        }
    }

    public void reevaluateBuffer(long j) {
        l lVar = this.m;
        if (lVar != null) {
            lVar.reevaluateBuffer(j);
        }
    }

    public void releasePreloadPool() {
        if (this.r.isEmpty()) {
            return;
        }
        releaseAndResetPreloadPriorityList(new ArrayList());
    }

    public int removeAfter(l lVar) {
        r80.checkStateNotNull(lVar);
        int i = 0;
        if (lVar.equals(this.m)) {
            return 0;
        }
        this.m = lVar;
        while (lVar.getNext() != null) {
            lVar = (l) r80.checkNotNull(lVar.getNext());
            if (lVar == this.k) {
                l lVar2 = this.j;
                this.k = lVar2;
                this.l = lVar2;
                i = 3;
            }
            if (lVar == this.l) {
                this.l = this.k;
                i |= 2;
            }
            lVar.release();
            this.o--;
        }
        ((l) r80.checkNotNull(this.m)).setNext(null);
        notifyQueueUpdate();
        return i;
    }

    public q8a.b resolveMediaPeriodIdForAds(gcg gcgVar, Object obj, long j) {
        return resolveMediaPeriodIdForAds(gcgVar, obj, j, resolvePeriodUidToWindowSequenceNumber(gcgVar, obj), this.b, this.a);
    }

    public q8a.b resolveMediaPeriodIdForAdsAfterPeriodPositionChange(gcg gcgVar, Object obj, long j) {
        long jResolvePeriodUidToWindowSequenceNumber = resolvePeriodUidToWindowSequenceNumber(gcgVar, obj);
        gcgVar.getPeriodByUid(obj, this.a);
        gcgVar.getWindow(this.a.c, this.b);
        boolean z = false;
        for (int indexOfPeriod = gcgVar.getIndexOfPeriod(obj); indexOfPeriod >= this.b.n; indexOfPeriod--) {
            gcgVar.getPeriod(indexOfPeriod, this.a, true);
            boolean z2 = this.a.getAdGroupCount() > 0;
            z |= z2;
            gcg.b bVar = this.a;
            if (bVar.getAdGroupIndexForPositionUs(bVar.d) != -1) {
                obj = r80.checkNotNull(this.a.b);
            }
            if (z && (!z2 || this.a.d != 0)) {
                break;
            }
        }
        return resolveMediaPeriodIdForAds(gcgVar, obj, j, jResolvePeriodUidToWindowSequenceNumber, this.b, this.a);
    }

    public boolean shouldLoadNextMediaPeriod() {
        l lVar = this.m;
        return lVar == null || (!lVar.h.j && lVar.isFullyBuffered() && this.m.h.e != ij1.b && this.o < 100);
    }

    public void updatePreloadConfiguration(gcg gcgVar, ExoPlayer.c cVar) {
        this.i = cVar;
        invalidatePreloadPool(gcgVar);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    public int updateQueuedPeriods(gcg gcgVar, long j, long j2, long j3) {
        p4a updatedMediaPeriodInfo;
        boolean z;
        l next = this.j;
        l lVar = null;
        while (next != null) {
            p4a p4aVar = next.h;
            if (lVar == null) {
                updatedMediaPeriodInfo = getUpdatedMediaPeriodInfo(gcgVar, p4aVar);
            } else {
                p4a followingMediaPeriodInfo = getFollowingMediaPeriodInfo(gcgVar, lVar, j);
                if (followingMediaPeriodInfo == null || !canKeepMediaPeriodHolder(p4aVar, followingMediaPeriodInfo)) {
                    return removeAfter(lVar);
                }
                updatedMediaPeriodInfo = followingMediaPeriodInfo;
            }
            next.h = updatedMediaPeriodInfo.copyWithRequestedContentPositionUs(p4aVar.c);
            if (p4aVar.e != updatedMediaPeriodInfo.e) {
                next.updateClipping();
                long j4 = updatedMediaPeriodInfo.e;
                long rendererTime = j4 == ij1.b ? Long.MAX_VALUE : next.toRendererTime(j4);
                boolean z2 = next == this.k && !next.h.g && (j2 == Long.MIN_VALUE || j2 >= rendererTime);
                boolean z3 = next == this.l && (j3 == Long.MIN_VALUE || j3 >= rendererTime);
                int iRemoveAfter = removeAfter(next);
                if (iRemoveAfter != 0) {
                    return iRemoveAfter;
                }
                long j5 = p4aVar.e;
                if (j5 == ij1.b && p4aVar.d == Long.MIN_VALUE) {
                    long j6 = updatedMediaPeriodInfo.d;
                    if (j6 == ij1.b || j6 == Long.MIN_VALUE) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                int i = (!z2 || (j5 == ij1.b && !z)) ? 0 : 1;
                return z3 ? i | 2 : i;
            }
            lVar = next;
            next = next.getNext();
        }
        return 0;
    }

    public int updateRepeatMode(gcg gcgVar, int i) {
        this.g = i;
        return updateForPlaybackModeChange(gcgVar);
    }

    public int updateShuffleModeEnabled(gcg gcgVar, boolean z) {
        this.h = z;
        return updateForPlaybackModeChange(gcgVar);
    }

    private static q8a.b resolveMediaPeriodIdForAds(gcg gcgVar, Object obj, long j, long j2, gcg.d dVar, gcg.b bVar) {
        gcgVar.getPeriodByUid(obj, bVar);
        gcgVar.getWindow(bVar.c, dVar);
        Object objCheckNotNull = obj;
        for (int indexOfPeriod = gcgVar.getIndexOfPeriod(obj); isSkippableAdPeriod(bVar) && indexOfPeriod <= dVar.o; indexOfPeriod++) {
            gcgVar.getPeriod(indexOfPeriod, bVar, true);
            objCheckNotNull = r80.checkNotNull(bVar.b);
        }
        gcgVar.getPeriodByUid(objCheckNotNull, bVar);
        int adGroupIndexForPositionUs = bVar.getAdGroupIndexForPositionUs(j);
        if (adGroupIndexForPositionUs == -1) {
            return new q8a.b(objCheckNotNull, j2, bVar.getAdGroupIndexAfterPositionUs(j));
        }
        return new q8a.b(objCheckNotNull, adGroupIndexForPositionUs, bVar.getFirstAdIndexToPlay(adGroupIndexForPositionUs), j2);
    }
}
