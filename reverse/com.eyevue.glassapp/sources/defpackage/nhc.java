package defpackage;

import android.os.SystemClock;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class nhc implements zn, lhc.a {
    public long A0;

    @l1b
    public androidx.media3.common.a B0;

    @l1b
    public androidx.media3.common.a C0;
    public ifh D0;
    public final lhc n0;
    public final Map<String, b> o0;
    public final Map<String, zn.b> p0;

    @l1b
    public final a q0;
    public final boolean r0;
    public final gcg.b s0;
    public mhc t0;

    @l1b
    public String u0;
    public long v0;
    public int w0;
    public int x0;

    @l1b
    public Exception y0;
    public long z0;

    public interface a {
        void onPlaybackStatsReady(zn.b bVar, mhc mhcVar);
    }

    public static final class b {
        public long A;
        public long B;
        public long C;
        public long D;
        public long E;
        public int F;
        public int G;
        public int H;
        public long I;
        public boolean J;
        public boolean K;
        public boolean L;
        public boolean M;
        public boolean N;
        public long O;

        @l1b
        public androidx.media3.common.a P;

        @l1b
        public androidx.media3.common.a Q;
        public long R;
        public long S;
        public float T;
        public final boolean a;
        public final long[] b = new long[16];
        public final List<mhc.c> c;
        public final List<long[]> d;
        public final List<mhc.b> e;
        public final List<mhc.b> f;
        public final List<mhc.a> g;
        public final List<mhc.a> h;
        public final boolean i;
        public long j;
        public boolean k;
        public boolean l;
        public boolean m;
        public int n;
        public int o;
        public int p;
        public int q;
        public long r;
        public int s;
        public long t;
        public long u;
        public long v;
        public long w;
        public long x;
        public long y;
        public long z;

        public b(boolean z, zn.b bVar) {
            this.a = z;
            this.c = z ? new ArrayList<>() : Collections.emptyList();
            this.d = z ? new ArrayList<>() : Collections.emptyList();
            this.e = z ? new ArrayList<>() : Collections.emptyList();
            this.f = z ? new ArrayList<>() : Collections.emptyList();
            this.g = z ? new ArrayList<>() : Collections.emptyList();
            this.h = z ? new ArrayList<>() : Collections.emptyList();
            boolean z2 = false;
            this.H = 0;
            this.I = bVar.a;
            this.j = ij1.b;
            this.r = ij1.b;
            q8a.b bVar2 = bVar.d;
            if (bVar2 != null && bVar2.isAd()) {
                z2 = true;
            }
            this.i = z2;
            this.u = -1L;
            this.t = -1L;
            this.s = -1;
            this.T = 1.0f;
        }

        private long[] guessMediaTimeBasedOnElapsedRealtime(long j) {
            List<long[]> list = this.d;
            long[] jArr = list.get(list.size() - 1);
            return new long[]{j, jArr[1] + ((long) ((j - jArr[0]) * this.T))};
        }

        private static boolean isInvalidJoinTransition(int i, int i2) {
            return ((i != 1 && i != 2 && i != 14) || i2 == 1 || i2 == 2 || i2 == 14 || i2 == 3 || i2 == 4 || i2 == 9 || i2 == 11) ? false : true;
        }

        private static boolean isPausedState(int i) {
            return i == 4 || i == 7;
        }

        private static boolean isReadyState(int i) {
            return i == 3 || i == 4 || i == 9;
        }

        private static boolean isRebufferingState(int i) {
            return i == 6 || i == 7 || i == 10;
        }

        private void maybeRecordAudioFormatTime(long j) {
            androidx.media3.common.a aVar;
            int i;
            if (this.H == 3 && (aVar = this.Q) != null && (i = aVar.j) != -1) {
                long j2 = (long) ((j - this.S) * this.T);
                this.z += j2;
                this.A += j2 * ((long) i);
            }
            this.S = j;
        }

        private void maybeRecordVideoFormatTime(long j) {
            androidx.media3.common.a aVar;
            if (this.H == 3 && (aVar = this.P) != null) {
                long j2 = (long) ((j - this.R) * this.T);
                int i = aVar.w;
                if (i != -1) {
                    this.v += j2;
                    this.w += ((long) i) * j2;
                }
                int i2 = aVar.j;
                if (i2 != -1) {
                    this.x += j2;
                    this.y += j2 * ((long) i2);
                }
            }
            this.R = j;
        }

        private void maybeUpdateAudioFormat(zn.b bVar, @l1b androidx.media3.common.a aVar) {
            int i;
            if (Objects.equals(this.Q, aVar)) {
                return;
            }
            maybeRecordAudioFormatTime(bVar.a);
            if (aVar != null && this.u == -1 && (i = aVar.j) != -1) {
                this.u = i;
            }
            this.Q = aVar;
            if (this.a) {
                this.f.add(new mhc.b(bVar, aVar));
            }
        }

        private void maybeUpdateMaxRebufferTimeMs(long j) {
            if (isRebufferingState(this.H)) {
                long j2 = j - this.O;
                long j3 = this.r;
                if (j3 == ij1.b || j2 > j3) {
                    this.r = j2;
                }
            }
        }

        private void maybeUpdateMediaTimeHistory(long j, long j2) {
            if (this.a) {
                if (this.H != 3) {
                    if (j2 == ij1.b) {
                        return;
                    }
                    if (!this.d.isEmpty()) {
                        List<long[]> list = this.d;
                        long j3 = list.get(list.size() - 1)[1];
                        if (j3 != j2) {
                            this.d.add(new long[]{j, j3});
                        }
                    }
                }
                if (j2 != ij1.b) {
                    this.d.add(new long[]{j, j2});
                } else {
                    if (this.d.isEmpty()) {
                        return;
                    }
                    this.d.add(guessMediaTimeBasedOnElapsedRealtime(j));
                }
            }
        }

        private void maybeUpdateVideoFormat(zn.b bVar, @l1b androidx.media3.common.a aVar) {
            int i;
            int i2;
            if (Objects.equals(this.P, aVar)) {
                return;
            }
            maybeRecordVideoFormatTime(bVar.a);
            if (aVar != null) {
                if (this.s == -1 && (i2 = aVar.w) != -1) {
                    this.s = i2;
                }
                if (this.t == -1 && (i = aVar.j) != -1) {
                    this.t = i;
                }
            }
            this.P = aVar;
            if (this.a) {
                this.e.add(new mhc.b(bVar, aVar));
            }
        }

        private int resolveNewPlaybackState(yhc yhcVar) {
            int playbackState = yhcVar.getPlaybackState();
            if (this.J && this.K) {
                return 5;
            }
            if (this.M) {
                return 13;
            }
            if (!this.K) {
                return this.N ? 1 : 0;
            }
            if (this.L) {
                return 14;
            }
            if (playbackState == 4) {
                return 11;
            }
            if (playbackState != 2) {
                if (playbackState == 3) {
                    if (yhcVar.getPlayWhenReady()) {
                        return yhcVar.getPlaybackSuppressionReason() != 0 ? 9 : 3;
                    }
                    return 4;
                }
                if (playbackState != 1 || this.H == 0) {
                    return this.H;
                }
                return 12;
            }
            int i = this.H;
            if (i == 0 || i == 1 || i == 2 || i == 14) {
                return 2;
            }
            if (yhcVar.getPlayWhenReady()) {
                return yhcVar.getPlaybackSuppressionReason() != 0 ? 10 : 6;
            }
            return 7;
        }

        private void updatePlaybackState(int i, zn.b bVar) {
            r80.checkArgument(bVar.a >= this.I);
            long j = bVar.a;
            long j2 = j - this.I;
            long[] jArr = this.b;
            int i2 = this.H;
            jArr[i2] = jArr[i2] + j2;
            if (this.j == ij1.b) {
                this.j = j;
            }
            this.m |= isInvalidJoinTransition(i2, i);
            this.k |= isReadyState(i);
            this.l |= i == 11;
            if (!isPausedState(this.H) && isPausedState(i)) {
                this.n++;
            }
            if (i == 5) {
                this.p++;
            }
            if (!isRebufferingState(this.H) && isRebufferingState(i)) {
                this.q++;
                this.O = bVar.a;
            }
            if (isRebufferingState(this.H) && this.H != 7 && i == 7) {
                this.o++;
            }
            maybeUpdateMaxRebufferTimeMs(bVar.a);
            this.H = i;
            this.I = bVar.a;
            if (this.a) {
                this.c.add(new mhc.c(bVar, i));
            }
        }

        public mhc build(boolean z) {
            long[] jArr;
            List<long[]> list;
            long[] jArr2 = this.b;
            List<long[]> list2 = this.d;
            if (z) {
                jArr = jArr2;
                list = list2;
            } else {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long[] jArrCopyOf = Arrays.copyOf(this.b, 16);
                long jMax = Math.max(0L, jElapsedRealtime - this.I);
                int i = this.H;
                jArrCopyOf[i] = jArrCopyOf[i] + jMax;
                maybeUpdateMaxRebufferTimeMs(jElapsedRealtime);
                maybeRecordVideoFormatTime(jElapsedRealtime);
                maybeRecordAudioFormatTime(jElapsedRealtime);
                ArrayList arrayList = new ArrayList(this.d);
                if (this.a && this.H == 3) {
                    arrayList.add(guessMediaTimeBasedOnElapsedRealtime(jElapsedRealtime));
                }
                jArr = jArrCopyOf;
                list = arrayList;
            }
            int i2 = (this.m || !this.k) ? 1 : 0;
            long j = i2 != 0 ? ij1.b : jArr[2];
            int i3 = jArr[1] > 0 ? 1 : 0;
            List arrayList2 = z ? this.e : new ArrayList(this.e);
            List arrayList3 = z ? this.f : new ArrayList(this.f);
            List arrayList4 = z ? this.c : new ArrayList(this.c);
            long j2 = this.j;
            boolean z2 = this.K;
            int i4 = !this.k ? 1 : 0;
            boolean z3 = this.l;
            int i5 = i2 ^ 1;
            int i6 = this.n;
            int i7 = this.o;
            int i8 = this.p;
            int i9 = this.q;
            long j3 = this.r;
            boolean z4 = this.i;
            long[] jArr3 = jArr;
            long j4 = this.v;
            long j5 = this.w;
            long j6 = this.x;
            long j7 = this.y;
            long j8 = this.z;
            long j9 = this.A;
            int i10 = this.s;
            int i11 = i10 == -1 ? 0 : 1;
            long j10 = this.t;
            int i12 = j10 == -1 ? 0 : 1;
            long j11 = this.u;
            int i13 = j11 == -1 ? 0 : 1;
            long j12 = this.B;
            long j13 = this.C;
            long j14 = this.D;
            long j15 = this.E;
            int i14 = this.F;
            return new mhc(1, jArr3, arrayList4, list, j2, z2 ? 1 : 0, i4, z3 ? 1 : 0, i3, j, i5, i6, i7, i8, i9, j3, z4 ? 1 : 0, arrayList2, arrayList3, j4, j5, j6, j7, j8, j9, i11, i12, i10, j10, i13, j11, j12, j13, j14, j15, i14 > 0 ? 1 : 0, i14, this.G, this.g, this.h);
        }

        public void onEvents(yhc yhcVar, zn.b bVar, boolean z, long j, boolean z2, int i, boolean z3, boolean z4, @l1b hhc hhcVar, @l1b Exception exc, long j2, long j3, @l1b androidx.media3.common.a aVar, @l1b androidx.media3.common.a aVar2, @l1b ifh ifhVar) {
            long j4 = ij1.b;
            if (j != ij1.b) {
                maybeUpdateMediaTimeHistory(bVar.a, j);
                this.J = true;
            }
            if (yhcVar.getPlaybackState() != 2) {
                this.J = false;
            }
            int playbackState = yhcVar.getPlaybackState();
            if (playbackState == 1 || playbackState == 4 || z2) {
                this.L = false;
            }
            if (hhcVar != null) {
                this.M = true;
                this.F++;
                if (this.a) {
                    this.g.add(new mhc.a(bVar, hhcVar));
                }
            } else if (yhcVar.getPlayerError() == null) {
                this.M = false;
            }
            if (this.K && !this.L) {
                ihg currentTracks = yhcVar.getCurrentTracks();
                if (!currentTracks.isTypeSelected(2)) {
                    maybeUpdateVideoFormat(bVar, null);
                }
                if (!currentTracks.isTypeSelected(1)) {
                    maybeUpdateAudioFormat(bVar, null);
                }
            }
            if (aVar != null) {
                maybeUpdateVideoFormat(bVar, aVar);
            }
            if (aVar2 != null) {
                maybeUpdateAudioFormat(bVar, aVar2);
            }
            androidx.media3.common.a aVar3 = this.P;
            if (aVar3 != null && aVar3.w == -1 && ifhVar != null) {
                maybeUpdateVideoFormat(bVar, aVar3.buildUpon().setWidth(ifhVar.a).setHeight(ifhVar.b).build());
            }
            if (z4) {
                this.N = true;
            }
            if (z3) {
                this.E++;
            }
            this.D += (long) i;
            this.B += j2;
            this.C += j3;
            if (exc != null) {
                this.G++;
                if (this.a) {
                    this.h.add(new mhc.a(bVar, exc));
                }
            }
            int iResolveNewPlaybackState = resolveNewPlaybackState(yhcVar);
            float f = yhcVar.getPlaybackParameters().a;
            if (this.H != iResolveNewPlaybackState || this.T != f) {
                long j5 = bVar.a;
                if (z) {
                    j4 = bVar.e;
                }
                maybeUpdateMediaTimeHistory(j5, j4);
                maybeRecordVideoFormatTime(bVar.a);
                maybeRecordAudioFormatTime(bVar.a);
            }
            this.T = f;
            if (this.H != iResolveNewPlaybackState) {
                updatePlaybackState(iResolveNewPlaybackState, bVar);
            }
        }

        public void onFinished(zn.b bVar, boolean z, long j) {
            int i = 11;
            if (this.H != 11 && !z) {
                i = 15;
            }
            maybeUpdateMediaTimeHistory(bVar.a, j);
            maybeRecordVideoFormatTime(bVar.a);
            maybeRecordAudioFormatTime(bVar.a);
            updatePlaybackState(i, bVar);
        }

        public void onForeground() {
            this.K = true;
        }

        public void onInterruptedByAd() {
            this.L = true;
            this.J = false;
        }
    }

    public nhc(boolean z, @l1b a aVar) {
        this.q0 = aVar;
        this.r0 = z;
        vr3 vr3Var = new vr3();
        this.n0 = vr3Var;
        this.o0 = new HashMap();
        this.p0 = new HashMap();
        this.t0 = mhc.e0;
        this.s0 = new gcg.b();
        this.D0 = ifh.h;
        vr3Var.setListener(this);
    }

    private Pair<zn.b, Boolean> findBestEventTime(zn.c cVar, String str) {
        q8a.b bVar;
        zn.b bVar2 = null;
        boolean zBelongsToSession = false;
        for (int i = 0; i < cVar.size(); i++) {
            zn.b eventTime = cVar.getEventTime(cVar.get(i));
            boolean zBelongsToSession2 = this.n0.belongsToSession(eventTime, str);
            if (bVar2 == null || ((zBelongsToSession2 && !zBelongsToSession) || (zBelongsToSession2 == zBelongsToSession && eventTime.a > bVar2.a))) {
                bVar2 = eventTime;
                zBelongsToSession = zBelongsToSession2;
            }
        }
        r80.checkNotNull(bVar2);
        if (!zBelongsToSession && (bVar = bVar2.d) != null && bVar.isAd()) {
            long adGroupTimeUs = bVar2.b.getPeriodByUid(bVar2.d.a, this.s0).getAdGroupTimeUs(bVar2.d.b);
            if (adGroupTimeUs == Long.MIN_VALUE) {
                adGroupTimeUs = this.s0.d;
            }
            long positionInWindowUs = adGroupTimeUs + this.s0.getPositionInWindowUs();
            long j = bVar2.a;
            gcg gcgVar = bVar2.b;
            int i2 = bVar2.c;
            q8a.b bVar3 = bVar2.d;
            zn.b bVar4 = new zn.b(j, gcgVar, i2, new q8a.b(bVar3.a, bVar3.d, bVar3.b), x8h.usToMs(positionInWindowUs), bVar2.b, bVar2.g, bVar2.h, bVar2.i, bVar2.j);
            zBelongsToSession = this.n0.belongsToSession(bVar4, str);
            bVar2 = bVar4;
        }
        return Pair.create(bVar2, Boolean.valueOf(zBelongsToSession));
    }

    private boolean hasEvent(zn.c cVar, String str, int i) {
        return cVar.contains(i) && this.n0.belongsToSession(cVar.getEventTime(i), str);
    }

    private void maybeAddSessions(zn.c cVar) {
        for (int i = 0; i < cVar.size(); i++) {
            int i2 = cVar.get(i);
            zn.b eventTime = cVar.getEventTime(i2);
            if (i2 == 0) {
                this.n0.updateSessionsWithTimelineChange(eventTime);
            } else if (i2 == 11) {
                this.n0.updateSessionsWithDiscontinuity(eventTime, this.w0);
            } else {
                this.n0.updateSessions(eventTime);
            }
        }
    }

    public mhc getCombinedPlaybackStats() {
        int i = 1;
        mhc[] mhcVarArr = new mhc[this.o0.size() + 1];
        mhcVarArr[0] = this.t0;
        Iterator<b> it = this.o0.values().iterator();
        while (it.hasNext()) {
            mhcVarArr[i] = it.next().build(false);
            i++;
        }
        return mhc.merge(mhcVarArr);
    }

    @l1b
    public mhc getPlaybackStats() {
        String activeSessionId = this.n0.getActiveSessionId();
        b bVar = activeSessionId == null ? null : this.o0.get(activeSessionId);
        if (bVar == null) {
            return null;
        }
        return bVar.build(false);
    }

    @Override // lhc.a
    public void onAdPlaybackStarted(zn.b bVar, String str, String str2) {
        ((b) r80.checkNotNull(this.o0.get(str))).onInterruptedByAd();
    }

    @Override // defpackage.zn
    public void onBandwidthEstimate(zn.b bVar, int i, long j, long j2) {
        this.z0 = i;
        this.A0 = j;
    }

    @Override // defpackage.zn
    public void onDownstreamFormatChanged(zn.b bVar, p1a p1aVar) {
        int i = p1aVar.b;
        if (i == 2 || i == 0) {
            this.B0 = p1aVar.c;
        } else if (i == 1) {
            this.C0 = p1aVar.c;
        }
    }

    @Override // defpackage.zn
    public void onDrmSessionManagerError(zn.b bVar, Exception exc) {
        this.y0 = exc;
    }

    @Override // defpackage.zn
    public void onDroppedVideoFrames(zn.b bVar, int i, long j) {
        this.x0 = i;
    }

    @Override // defpackage.zn
    public void onEvents(yhc yhcVar, zn.c cVar) {
        if (cVar.size() == 0) {
            return;
        }
        maybeAddSessions(cVar);
        for (String str : this.o0.keySet()) {
            Pair<zn.b, Boolean> pairFindBestEventTime = findBestEventTime(cVar, str);
            b bVar = this.o0.get(str);
            boolean zHasEvent = hasEvent(cVar, str, 11);
            boolean zHasEvent2 = hasEvent(cVar, str, 1018);
            boolean zHasEvent3 = hasEvent(cVar, str, 1011);
            boolean zHasEvent4 = hasEvent(cVar, str, 1000);
            boolean zHasEvent5 = hasEvent(cVar, str, 10);
            boolean z = hasEvent(cVar, str, 1003) || hasEvent(cVar, str, 1024);
            boolean zHasEvent6 = hasEvent(cVar, str, 1006);
            boolean zHasEvent7 = hasEvent(cVar, str, 1004);
            bVar.onEvents(yhcVar, (zn.b) pairFindBestEventTime.first, ((Boolean) pairFindBestEventTime.second).booleanValue(), str.equals(this.u0) ? this.v0 : ij1.b, zHasEvent, zHasEvent2 ? this.x0 : 0, zHasEvent3, zHasEvent4, zHasEvent5 ? yhcVar.getPlayerError() : null, z ? this.y0 : null, zHasEvent6 ? this.z0 : 0L, zHasEvent6 ? this.A0 : 0L, zHasEvent7 ? this.B0 : null, zHasEvent7 ? this.C0 : null, hasEvent(cVar, str, 25) ? this.D0 : null);
        }
        this.B0 = null;
        this.C0 = null;
        this.u0 = null;
        if (cVar.contains(zn.h0)) {
            this.n0.finishAllSessions(cVar.getEventTime(zn.h0));
        }
    }

    @Override // defpackage.zn
    public void onLoadError(zn.b bVar, fz8 fz8Var, p1a p1aVar, IOException iOException, boolean z) {
        this.y0 = iOException;
    }

    @Override // defpackage.zn
    public void onPositionDiscontinuity(zn.b bVar, yhc.k kVar, yhc.k kVar2, int i) {
        if (this.u0 == null) {
            this.u0 = this.n0.getActiveSessionId();
            this.v0 = kVar.g;
        }
        this.w0 = i;
    }

    @Override // lhc.a
    public void onSessionActive(zn.b bVar, String str) {
        ((b) r80.checkNotNull(this.o0.get(str))).onForeground();
    }

    @Override // lhc.a
    public void onSessionCreated(zn.b bVar, String str) {
        this.o0.put(str, new b(this.r0, bVar));
        this.p0.put(str, bVar);
    }

    @Override // lhc.a
    public void onSessionFinished(zn.b bVar, String str, boolean z) {
        b bVar2 = (b) r80.checkNotNull(this.o0.remove(str));
        zn.b bVar3 = (zn.b) r80.checkNotNull(this.p0.remove(str));
        bVar2.onFinished(bVar, z, str.equals(this.u0) ? this.v0 : ij1.b);
        mhc mhcVarBuild = bVar2.build(true);
        this.t0 = mhc.merge(this.t0, mhcVarBuild);
        a aVar = this.q0;
        if (aVar != null) {
            aVar.onPlaybackStatsReady(bVar3, mhcVarBuild);
        }
    }

    @Override // defpackage.zn
    public void onVideoSizeChanged(zn.b bVar, ifh ifhVar) {
        this.D0 = ifhVar;
    }
}
