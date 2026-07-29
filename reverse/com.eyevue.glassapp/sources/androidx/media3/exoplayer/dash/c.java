package androidx.media3.exoplayer.dash;

import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.exoplayer.k;
import defpackage.aq0;
import defpackage.bx1;
import defpackage.cv2;
import defpackage.cx1;
import defpackage.dx1;
import defpackage.e2f;
import defpackage.ex1;
import defpackage.ez8;
import defpackage.f4h;
import defpackage.gld;
import defpackage.hfa;
import defpackage.hg3;
import defpackage.hh;
import defpackage.ij1;
import defpackage.k6h;
import defpackage.ka7;
import defpackage.ke3;
import defpackage.l1b;
import defpackage.l45;
import defpackage.lz9;
import defpackage.mbe;
import defpackage.mz9;
import defpackage.ng1;
import defpackage.ot;
import defpackage.ps0;
import defpackage.qe3;
import defpackage.qg3;
import defpackage.qy0;
import defpackage.qz8;
import defpackage.r80;
import defpackage.re3;
import defpackage.rs0;
import defpackage.se3;
import defpackage.u32;
import defpackage.uic;
import defpackage.uk7;
import defpackage.v6d;
import defpackage.vn1;
import defpackage.vo7;
import defpackage.vv1;
import defpackage.w32;
import defpackage.wmd;
import defpackage.x8h;
import defpackage.xpf;
import defpackage.zmg;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class c implements androidx.media3.exoplayer.dash.a {
    public final qz8 a;
    public final rs0 b;
    public final int[] c;
    public final int d;
    public final hg3 e;
    public final long f;
    public final int g;

    @l1b
    public final d.c h;

    @l1b
    public final u32 i;
    public final b[] j;
    public l45 k;
    public ke3 l;
    public int m;

    @l1b
    public IOException n;
    public boolean o;
    public long p = ij1.b;

    public static final class a implements androidx.media3.exoplayer.dash.a.InterfaceC0146a {
        public final hg3.a a;
        public final int b;
        public final cx1.a c;

        public a(hg3.a aVar) {
            this(aVar, 1);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0146a
        public androidx.media3.exoplayer.dash.a createDashChunkSource(qz8 qz8Var, ke3 ke3Var, rs0 rs0Var, int i, int[] iArr, l45 l45Var, int i2, long j, boolean z, List<androidx.media3.common.a> list, @l1b d.c cVar, @l1b zmg zmgVar, uic uicVar, @l1b u32 u32Var) {
            hg3 hg3VarCreateDataSource = this.a.createDataSource();
            if (zmgVar != null) {
                hg3VarCreateDataSource.addTransferListener(zmgVar);
            }
            return new c(this.c, qz8Var, ke3Var, rs0Var, i, iArr, l45Var, i2, hg3VarCreateDataSource, j, this.b, z, list, cVar, uicVar, u32Var);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0146a
        public androidx.media3.common.a getOutputTextFormat(androidx.media3.common.a aVar) {
            return this.c.getOutputTextFormat(aVar);
        }

        public a(hg3.a aVar, int i) {
            this(new ng1.b(), aVar, i);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0146a
        @vn1
        public a experimentalParseSubtitlesDuringExtraction(boolean z) {
            this.c.experimentalParseSubtitlesDuringExtraction(z);
            return this;
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0146a
        @vn1
        public a experimentalSetCodecsToParseWithinGopSampleDependencies(int i) {
            this.c.experimentalSetCodecsToParseWithinGopSampleDependencies(i);
            return this;
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0146a
        @vn1
        public a setSubtitleParserFactory(xpf.a aVar) {
            this.c.setSubtitleParserFactory(aVar);
            return this;
        }

        public a(cx1.a aVar, hg3.a aVar2, int i) {
            this.c = aVar;
            this.a = aVar2;
            this.b = i;
        }
    }

    public static final class b {

        @l1b
        public final cx1 a;
        public final gld b;
        public final ps0 c;

        @l1b
        public final qe3 d;
        public final long e;
        public final long f;

        public b(long j, gld gldVar, ps0 ps0Var, @l1b cx1 cx1Var, long j2, @l1b qe3 qe3Var) {
            this.e = j;
            this.b = gldVar;
            this.c = ps0Var;
            this.f = j2;
            this.a = cx1Var;
            this.d = qe3Var;
        }

        @vv1
        public b b(long j, gld gldVar) throws qy0 {
            long segmentNum;
            qe3 index = this.b.getIndex();
            qe3 index2 = gldVar.getIndex();
            if (index == null) {
                return new b(j, gldVar, this.c, this.a, this.f, index);
            }
            if (!index.isExplicit()) {
                return new b(j, gldVar, this.c, this.a, this.f, index2);
            }
            long segmentCount = index.getSegmentCount(j);
            if (segmentCount == 0) {
                return new b(j, gldVar, this.c, this.a, this.f, index2);
            }
            r80.checkStateNotNull(index2);
            long firstSegmentNum = index.getFirstSegmentNum();
            long timeUs = index.getTimeUs(firstSegmentNum);
            long segmentNum2 = segmentCount + firstSegmentNum;
            long j2 = segmentNum2 - 1;
            long timeUs2 = index.getTimeUs(j2) + index.getDurationUs(j2, j);
            long firstSegmentNum2 = index2.getFirstSegmentNum();
            long timeUs3 = index2.getTimeUs(firstSegmentNum2);
            long j3 = this.f;
            if (timeUs2 == timeUs3) {
                segmentNum = j3 + (segmentNum2 - firstSegmentNum2);
            } else {
                if (timeUs2 < timeUs3) {
                    throw new qy0();
                }
                if (timeUs3 < timeUs) {
                    segmentNum = j3 - (index2.getSegmentNum(timeUs, j) - firstSegmentNum);
                } else {
                    segmentNum2 = index.getSegmentNum(timeUs3, j);
                    segmentNum = j3 + (segmentNum2 - firstSegmentNum2);
                }
            }
            return new b(j, gldVar, this.c, this.a, segmentNum, index2);
        }

        @vv1
        public b c(qe3 qe3Var) {
            return new b(this.e, this.b, this.c, this.a, this.f, qe3Var);
        }

        @vv1
        public b d(ps0 ps0Var) {
            return new b(this.e, this.b, ps0Var, this.a, this.f, this.d);
        }

        public long getFirstAvailableSegmentNum(long j) {
            return ((qe3) r80.checkStateNotNull(this.d)).getFirstAvailableSegmentNum(this.e, j) + this.f;
        }

        public long getFirstSegmentNum() {
            return ((qe3) r80.checkStateNotNull(this.d)).getFirstSegmentNum() + this.f;
        }

        public long getLastAvailableSegmentNum(long j) {
            return (getFirstAvailableSegmentNum(j) + ((qe3) r80.checkStateNotNull(this.d)).getAvailableSegmentCount(this.e, j)) - 1;
        }

        public long getSegmentCount() {
            return ((qe3) r80.checkStateNotNull(this.d)).getSegmentCount(this.e);
        }

        public long getSegmentEndTimeUs(long j) {
            return getSegmentStartTimeUs(j) + ((qe3) r80.checkStateNotNull(this.d)).getDurationUs(j - this.f, this.e);
        }

        public long getSegmentNum(long j) {
            return ((qe3) r80.checkStateNotNull(this.d)).getSegmentNum(j, this.e) + this.f;
        }

        public long getSegmentStartTimeUs(long j) {
            return ((qe3) r80.checkStateNotNull(this.d)).getTimeUs(j - this.f);
        }

        public v6d getSegmentUrl(long j) {
            return ((qe3) r80.checkStateNotNull(this.d)).getSegmentUrl(j - this.f);
        }

        public boolean isSegmentAvailableAtFullNetworkSpeed(long j, long j2) {
            return ((qe3) r80.checkStateNotNull(this.d)).isExplicit() || j2 == ij1.b || getSegmentEndTimeUs(j) <= j2;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.dash.c$c, reason: collision with other inner class name */
    public static final class C0148c extends aq0 {
        public final b e;
        public final long f;

        public C0148c(b bVar, long j, long j2, long j3) {
            super(j, j2);
            this.e = bVar;
            this.f = j3;
        }

        @Override // defpackage.mz9
        public long getChunkEndTimeUs() {
            a();
            return this.e.getSegmentEndTimeUs(b());
        }

        @Override // defpackage.mz9
        public long getChunkStartTimeUs() {
            a();
            return this.e.getSegmentStartTimeUs(b());
        }

        @Override // defpackage.mz9
        public qg3 getDataSpec() {
            a();
            long jB = b();
            v6d segmentUrl = this.e.getSegmentUrl(jB);
            int i = this.e.isSegmentAvailableAtFullNetworkSpeed(jB, this.f) ? 0 : 8;
            b bVar = this.e;
            return re3.buildDataSpec(bVar.b, bVar.c.a, segmentUrl, i, uk7.of());
        }
    }

    public c(cx1.a aVar, qz8 qz8Var, ke3 ke3Var, rs0 rs0Var, int i, int[] iArr, l45 l45Var, int i2, hg3 hg3Var, long j, int i3, boolean z, List<androidx.media3.common.a> list, @l1b d.c cVar, uic uicVar, @l1b u32 u32Var) {
        this.a = qz8Var;
        this.l = ke3Var;
        this.b = rs0Var;
        this.c = iArr;
        this.k = l45Var;
        this.d = i2;
        this.e = hg3Var;
        this.m = i;
        this.f = j;
        this.g = i3;
        this.h = cVar;
        this.i = u32Var;
        long periodDurationUs = ke3Var.getPeriodDurationUs(i);
        ArrayList<gld> representations = getRepresentations();
        this.j = new b[l45Var.length()];
        int i4 = 0;
        while (i4 < this.j.length) {
            gld gldVar = representations.get(l45Var.getIndexInTrackGroup(i4));
            ps0 ps0VarSelectBaseUrl = rs0Var.selectBaseUrl(gldVar.d);
            int i5 = i4;
            this.j[i5] = new b(periodDurationUs, gldVar, ps0VarSelectBaseUrl == null ? gldVar.d.get(0) : ps0VarSelectBaseUrl, aVar.createProgressiveMediaExtractor(i2, gldVar.c, z, list, cVar, uicVar), 0L, gldVar.getIndex());
            i4 = i5 + 1;
        }
    }

    private ez8.a createFallbackOptions(l45 l45Var, List<ps0> list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = l45Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (l45Var.isTrackExcluded(i2, jElapsedRealtime)) {
                i++;
            }
        }
        int priorityCount = rs0.getPriorityCount(list);
        return new ez8.a(priorityCount, priorityCount - this.b.getPriorityCountAfterExclusion(list), length, i);
    }

    private long getAvailableLiveDurationUs(long j, long j2) {
        if (!this.l.d || this.j[0].getSegmentCount() == 0) {
            return ij1.b;
        }
        return Math.max(0L, Math.min(getNowPeriodTimeUs(j), this.j[0].getSegmentEndTimeUs(this.j[0].getLastAvailableSegmentNum(j))) - j2);
    }

    @l1b
    private Pair<String, String> getNextObjectAndRangeRequest(long j, v6d v6dVar, b bVar) {
        long j2 = j + 1;
        if (j2 >= bVar.getSegmentCount()) {
            return null;
        }
        v6d segmentUrl = bVar.getSegmentUrl(j2);
        String relativePath = k6h.getRelativePath(v6dVar.resolveUri(bVar.c.a), segmentUrl.resolveUri(bVar.c.a));
        String str = segmentUrl.a + "-";
        if (segmentUrl.b != -1) {
            str = str + (segmentUrl.a + segmentUrl.b);
        }
        return new Pair<>(relativePath, str);
    }

    private long getNowPeriodTimeUs(long j) {
        ke3 ke3Var = this.l;
        long j2 = ke3Var.a;
        return j2 == ij1.b ? ij1.b : j - x8h.msToUs(j2 + ke3Var.getPeriod(this.m).b);
    }

    @wmd({ot.c, "adaptationSetIndices"})
    private ArrayList<gld> getRepresentations() {
        List<hh> list = this.l.getPeriod(this.m).c;
        ArrayList<gld> arrayList = new ArrayList<>();
        for (int i : this.c) {
            arrayList.addAll(list.get(i).c);
        }
        return arrayList;
    }

    private long getSegmentNum(b bVar, @l1b lz9 lz9Var, long j, long j2, long j3) {
        return lz9Var != null ? lz9Var.getNextChunkIndex() : x8h.constrainValue(bVar.getSegmentNum(j), j2, j3);
    }

    private b updateSelectedBaseUrl(int i) {
        b bVar = this.j[i];
        ps0 ps0VarSelectBaseUrl = this.b.selectBaseUrl(bVar.b.d);
        if (ps0VarSelectBaseUrl == null || ps0VarSelectBaseUrl.equals(bVar.c)) {
            return bVar;
        }
        b bVarD = bVar.d(ps0VarSelectBaseUrl);
        this.j[i] = bVarD;
        return bVarD;
    }

    @wmd({"#1.chunkExtractor"})
    public bx1 a(b bVar, hg3 hg3Var, androidx.media3.common.a aVar, int i, @l1b Object obj, @l1b v6d v6dVar, @l1b v6d v6dVar2, @l1b w32.f fVar) {
        gld gldVar = bVar.b;
        if (v6dVar != null) {
            v6d v6dVarAttemptMerge = v6dVar.attemptMerge(v6dVar2, bVar.c.a);
            if (v6dVarAttemptMerge != null) {
                v6dVar = v6dVarAttemptMerge;
            }
        } else {
            v6dVar = (v6d) r80.checkNotNull(v6dVar2);
        }
        qg3 qg3VarBuildDataSpec = re3.buildDataSpec(gldVar, bVar.c.a, v6dVar, 0, uk7.of());
        if (fVar != null) {
            qg3VarBuildDataSpec = fVar.setObjectType("i").createCmcdData().addToDataSpec(qg3VarBuildDataSpec);
        }
        return new vo7(hg3Var, qg3VarBuildDataSpec, aVar, i, obj, bVar.a);
    }

    public bx1 b(b bVar, hg3 hg3Var, int i, androidx.media3.common.a aVar, int i2, @l1b Object obj, long j, int i3, long j2, long j3, @l1b w32.f fVar) {
        qg3 qg3VarAddToDataSpec;
        gld gldVar = bVar.b;
        long segmentStartTimeUs = bVar.getSegmentStartTimeUs(j);
        v6d segmentUrl = bVar.getSegmentUrl(j);
        if (bVar.a == null) {
            long segmentEndTimeUs = bVar.getSegmentEndTimeUs(j);
            qg3 qg3VarBuildDataSpec = re3.buildDataSpec(gldVar, bVar.c.a, segmentUrl, bVar.isSegmentAvailableAtFullNetworkSpeed(j, j3) ? 0 : 8, uk7.of());
            if (fVar != null) {
                fVar.setChunkDurationUs(segmentEndTimeUs - segmentStartTimeUs);
                Pair<String, String> nextObjectAndRangeRequest = getNextObjectAndRangeRequest(j, segmentUrl, bVar);
                if (nextObjectAndRangeRequest != null) {
                    fVar.setNextObjectRequest((String) nextObjectAndRangeRequest.first).setNextRangeRequest((String) nextObjectAndRangeRequest.second);
                }
                qg3VarAddToDataSpec = fVar.createCmcdData().addToDataSpec(qg3VarBuildDataSpec);
            } else {
                qg3VarAddToDataSpec = qg3VarBuildDataSpec;
            }
            return new e2f(hg3Var, qg3VarAddToDataSpec, aVar, i2, obj, segmentStartTimeUs, segmentEndTimeUs, j, i, aVar);
        }
        int i4 = 1;
        int i5 = 1;
        while (i4 < i3) {
            v6d v6dVarAttemptMerge = segmentUrl.attemptMerge(bVar.getSegmentUrl(((long) i4) + j), bVar.c.a);
            if (v6dVarAttemptMerge == null) {
                break;
            }
            i5++;
            i4++;
            segmentUrl = v6dVarAttemptMerge;
        }
        long j4 = (((long) i5) + j) - 1;
        long segmentEndTimeUs2 = bVar.getSegmentEndTimeUs(j4);
        long j5 = bVar.e;
        long j6 = ij1.b;
        if (j5 != ij1.b && j5 <= segmentEndTimeUs2) {
            j6 = j5;
        }
        qg3 qg3VarBuildDataSpec2 = re3.buildDataSpec(gldVar, bVar.c.a, segmentUrl, bVar.isSegmentAvailableAtFullNetworkSpeed(j4, j3) ? 0 : 8, uk7.of());
        if (fVar != null) {
            fVar.setChunkDurationUs(segmentEndTimeUs2 - segmentStartTimeUs);
            Pair<String, String> nextObjectAndRangeRequest2 = getNextObjectAndRangeRequest(j, segmentUrl, bVar);
            if (nextObjectAndRangeRequest2 != null) {
                fVar.setNextObjectRequest((String) nextObjectAndRangeRequest2.first).setNextRangeRequest((String) nextObjectAndRangeRequest2.second);
            }
            qg3VarBuildDataSpec2 = fVar.createCmcdData().addToDataSpec(qg3VarBuildDataSpec2);
        }
        qg3 qg3Var = qg3VarBuildDataSpec2;
        long j7 = -gldVar.e;
        if (hfa.isImage(aVar.o)) {
            j7 += segmentStartTimeUs;
        }
        return new cv2(hg3Var, qg3Var, aVar, i2, obj, segmentStartTimeUs, segmentEndTimeUs2, j2, j6, j, i5, j7, bVar.a);
    }

    @Override // defpackage.ix1
    public long getAdjustedSeekPositionUs(long j, mbe mbeVar) {
        for (b bVar : this.j) {
            if (bVar.d != null) {
                long segmentCount = bVar.getSegmentCount();
                if (segmentCount != 0) {
                    long segmentNum = bVar.getSegmentNum(j);
                    long segmentStartTimeUs = bVar.getSegmentStartTimeUs(segmentNum);
                    return mbeVar.resolveSeekPositionUs(j, segmentStartTimeUs, (segmentStartTimeUs >= j || (segmentCount != -1 && segmentNum >= (bVar.getFirstSegmentNum() + segmentCount) - 1)) ? segmentStartTimeUs : bVar.getSegmentStartTimeUs(segmentNum + 1));
                }
            }
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e8  */
    @Override // defpackage.ix1
    public void getNextChunk(k kVar, long j, List<? extends lz9> list, dx1 dx1Var) {
        boolean z;
        boolean z2;
        boolean z3;
        long firstAvailableSegmentNum;
        long lastAvailableSegmentNum;
        boolean z4;
        long segmentNum;
        long segmentEndTimeUs;
        boolean z5;
        int i;
        int i2;
        mz9[] mz9VarArr;
        long j2;
        long j3;
        if (this.n != null) {
            return;
        }
        long j4 = kVar.a;
        long j5 = j - j4;
        long jMsToUs = x8h.msToUs(this.l.a) + x8h.msToUs(this.l.getPeriod(this.m).b) + j;
        d.c cVar = this.h;
        if (cVar == null || !cVar.maybeRefreshManifestBeforeLoadingNextChunk(jMsToUs)) {
            long jMsToUs2 = x8h.msToUs(x8h.getNowUnixTimeMs(this.f));
            long nowPeriodTimeUs = getNowPeriodTimeUs(jMsToUs2);
            lz9 lz9Var = list.isEmpty() ? null : list.get(list.size() - 1);
            int length = this.k.length();
            mz9[] mz9VarArr2 = new mz9[length];
            int i3 = 0;
            while (i3 < length) {
                b bVar = this.j[i3];
                if (bVar.d == null) {
                    mz9VarArr2[i3] = mz9.a;
                    i = i3;
                    i2 = length;
                    mz9VarArr = mz9VarArr2;
                    j2 = j5;
                    j3 = jMsToUs2;
                } else {
                    long firstAvailableSegmentNum2 = bVar.getFirstAvailableSegmentNum(jMsToUs2);
                    long lastAvailableSegmentNum2 = bVar.getLastAvailableSegmentNum(jMsToUs2);
                    i = i3;
                    i2 = length;
                    mz9VarArr = mz9VarArr2;
                    j2 = j5;
                    j3 = jMsToUs2;
                    long segmentNum2 = getSegmentNum(bVar, lz9Var, j, firstAvailableSegmentNum2, lastAvailableSegmentNum2);
                    if (segmentNum2 < firstAvailableSegmentNum2) {
                        mz9VarArr[i] = mz9.a;
                    } else {
                        mz9VarArr[i] = new C0148c(updateSelectedBaseUrl(i), segmentNum2, lastAvailableSegmentNum2, nowPeriodTimeUs);
                    }
                }
                i3 = i + 1;
                jMsToUs2 = j3;
                length = i2;
                mz9VarArr2 = mz9VarArr;
                j5 = j2;
            }
            long j6 = j5;
            long j7 = jMsToUs2;
            this.k.updateSelectedTrack(j4, j6, getAvailableLiveDurationUs(j7, j4), list, mz9VarArr2);
            int selectedIndex = this.k.getSelectedIndex();
            w32.f isBufferEmpty = this.i == null ? null : new w32.f(this.i, "d").setTrackSelection(this.k).setBufferedDurationUs(Math.max(0L, j6)).setPlaybackRate(kVar.b).setIsLive(this.l.d).setDidRebuffer(kVar.rebufferedSince(this.p)).setIsBufferEmpty(list.isEmpty());
            this.p = SystemClock.elapsedRealtime();
            b bVarUpdateSelectedBaseUrl = updateSelectedBaseUrl(selectedIndex);
            cx1 cx1Var = bVarUpdateSelectedBaseUrl.a;
            if (cx1Var != null) {
                gld gldVar = bVarUpdateSelectedBaseUrl.b;
                v6d initializationUri = cx1Var.getSampleFormats() == null ? gldVar.getInitializationUri() : null;
                v6d indexUri = bVarUpdateSelectedBaseUrl.d == null ? gldVar.getIndexUri() : null;
                if (initializationUri != null || indexUri != null) {
                    dx1Var.a = a(bVarUpdateSelectedBaseUrl, this.e, this.k.getSelectedFormat(), this.k.getSelectionReason(), this.k.getSelectionData(), initializationUri, indexUri, isBufferEmpty);
                    return;
                }
            }
            long j8 = bVarUpdateSelectedBaseUrl.e;
            ke3 ke3Var = this.l;
            if (ke3Var.d) {
                z = true;
                if (this.m == ke3Var.getPeriodCount() - 1) {
                    z2 = true;
                }
                long j9 = ij1.b;
                if (z2 || j8 != ij1.b) {
                    z3 = z;
                } else {
                    z3 = false;
                }
                if (bVarUpdateSelectedBaseUrl.getSegmentCount() == 0) {
                    dx1Var.b = z3;
                    return;
                }
                firstAvailableSegmentNum = bVarUpdateSelectedBaseUrl.getFirstAvailableSegmentNum(j7);
                lastAvailableSegmentNum = bVarUpdateSelectedBaseUrl.getLastAvailableSegmentNum(j7);
                if (z2) {
                    segmentEndTimeUs = bVarUpdateSelectedBaseUrl.getSegmentEndTimeUs(lastAvailableSegmentNum);
                    if (segmentEndTimeUs + (segmentEndTimeUs - bVarUpdateSelectedBaseUrl.getSegmentStartTimeUs(lastAvailableSegmentNum)) >= j8) {
                        z5 = z;
                    } else {
                        z5 = false;
                    }
                    z3 &= z5;
                }
                z4 = z3;
                segmentNum = getSegmentNum(bVarUpdateSelectedBaseUrl, lz9Var, j, firstAvailableSegmentNum, lastAvailableSegmentNum);
                if (segmentNum < firstAvailableSegmentNum) {
                    this.n = new qy0();
                }
                if (segmentNum <= lastAvailableSegmentNum || (this.o && segmentNum >= lastAvailableSegmentNum)) {
                    dx1Var.b = z4;
                }
                if (z4 && bVarUpdateSelectedBaseUrl.getSegmentStartTimeUs(segmentNum) >= j8) {
                    dx1Var.b = true;
                    return;
                }
                int iMin = (int) Math.min(this.g, (lastAvailableSegmentNum - segmentNum) + 1);
                if (j8 != ij1.b) {
                    while (iMin > 1 && bVarUpdateSelectedBaseUrl.getSegmentStartTimeUs((((long) iMin) + segmentNum) - 1) >= j8) {
                        iMin--;
                    }
                }
                int i4 = iMin;
                if (list.isEmpty()) {
                    j9 = j;
                }
                dx1Var.a = b(bVarUpdateSelectedBaseUrl, this.e, this.d, this.k.getSelectedFormat(), this.k.getSelectionReason(), this.k.getSelectionData(), segmentNum, i4, j9, nowPeriodTimeUs, isBufferEmpty);
                return;
            }
            z = true;
            z2 = false;
            long j10 = ij1.b;
            if (z2) {
                z3 = z;
            } else {
                z3 = z;
            }
            if (bVarUpdateSelectedBaseUrl.getSegmentCount() == 0) {
                dx1Var.b = z3;
                return;
            }
            firstAvailableSegmentNum = bVarUpdateSelectedBaseUrl.getFirstAvailableSegmentNum(j7);
            lastAvailableSegmentNum = bVarUpdateSelectedBaseUrl.getLastAvailableSegmentNum(j7);
            if (z2) {
                segmentEndTimeUs = bVarUpdateSelectedBaseUrl.getSegmentEndTimeUs(lastAvailableSegmentNum);
                if (segmentEndTimeUs + (segmentEndTimeUs - bVarUpdateSelectedBaseUrl.getSegmentStartTimeUs(lastAvailableSegmentNum)) >= j8) {
                    z5 = z;
                } else {
                    z5 = false;
                }
                z3 &= z5;
            }
            z4 = z3;
            segmentNum = getSegmentNum(bVarUpdateSelectedBaseUrl, lz9Var, j, firstAvailableSegmentNum, lastAvailableSegmentNum);
            if (segmentNum < firstAvailableSegmentNum) {
                this.n = new qy0();
            } else {
                if (segmentNum <= lastAvailableSegmentNum) {
                }
                dx1Var.b = z4;
            }
        }
    }

    @Override // defpackage.ix1
    public int getPreferredQueueSize(long j, List<? extends lz9> list) {
        return (this.n != null || this.k.length() < 2) ? list.size() : this.k.evaluateQueueSize(j, list);
    }

    @Override // defpackage.ix1
    public void maybeThrowError() throws IOException {
        IOException iOException = this.n;
        if (iOException != null) {
            throw iOException;
        }
        this.a.maybeThrowError();
    }

    @Override // defpackage.ix1
    public void onChunkLoadCompleted(bx1 bx1Var) {
        ex1 chunkIndex;
        if (bx1Var instanceof vo7) {
            int iIndexOf = this.k.indexOf(((vo7) bx1Var).d);
            b bVar = this.j[iIndexOf];
            if (bVar.d == null && (chunkIndex = ((cx1) r80.checkStateNotNull(bVar.a)).getChunkIndex()) != null) {
                this.j[iIndexOf] = bVar.c(new se3(chunkIndex, bVar.b.e));
            }
        }
        d.c cVar = this.h;
        if (cVar != null) {
            cVar.onChunkLoadCompleted(bx1Var);
        }
    }

    @Override // defpackage.ix1
    public boolean onChunkLoadError(bx1 bx1Var, boolean z, ez8.d dVar, ez8 ez8Var) {
        ez8.b fallbackSelectionFor;
        if (!z) {
            return false;
        }
        d.c cVar = this.h;
        if (cVar != null && cVar.onChunkLoadError(bx1Var)) {
            return true;
        }
        if (!this.l.d && (bx1Var instanceof lz9)) {
            IOException iOException = dVar.c;
            if ((iOException instanceof ka7.f) && ((ka7.f) iOException).C == 404) {
                b bVar = this.j[this.k.indexOf(bx1Var.d)];
                long segmentCount = bVar.getSegmentCount();
                if (segmentCount != -1 && segmentCount != 0) {
                    if (((lz9) bx1Var).getNextChunkIndex() > (bVar.getFirstSegmentNum() + segmentCount) - 1) {
                        this.o = true;
                        return true;
                    }
                }
            }
        }
        b bVar2 = this.j[this.k.indexOf(bx1Var.d)];
        ps0 ps0VarSelectBaseUrl = this.b.selectBaseUrl(bVar2.b.d);
        if (ps0VarSelectBaseUrl != null && !bVar2.c.equals(ps0VarSelectBaseUrl)) {
            return true;
        }
        ez8.a aVarCreateFallbackOptions = createFallbackOptions(this.k, bVar2.b.d);
        if ((!aVarCreateFallbackOptions.isFallbackAvailable(2) && !aVarCreateFallbackOptions.isFallbackAvailable(1)) || (fallbackSelectionFor = ez8Var.getFallbackSelectionFor(aVarCreateFallbackOptions, dVar)) == null || !aVarCreateFallbackOptions.isFallbackAvailable(fallbackSelectionFor.a)) {
            return false;
        }
        int i = fallbackSelectionFor.a;
        if (i == 2) {
            l45 l45Var = this.k;
            return l45Var.excludeTrack(l45Var.indexOf(bx1Var.d), fallbackSelectionFor.b);
        }
        if (i != 1) {
            return false;
        }
        this.b.exclude(bVar2.c, fallbackSelectionFor.b);
        return true;
    }

    @Override // defpackage.ix1
    public void release() {
        for (b bVar : this.j) {
            cx1 cx1Var = bVar.a;
            if (cx1Var != null) {
                cx1Var.release();
            }
        }
    }

    @Override // defpackage.ix1
    public boolean shouldCancelLoad(long j, bx1 bx1Var, List<? extends lz9> list) {
        if (this.n != null) {
            return false;
        }
        return this.k.shouldCancelChunkLoad(j, bx1Var, list);
    }

    @Override // androidx.media3.exoplayer.dash.a
    public void updateManifest(ke3 ke3Var, int i) {
        try {
            this.l = ke3Var;
            this.m = i;
            long periodDurationUs = ke3Var.getPeriodDurationUs(i);
            ArrayList<gld> representations = getRepresentations();
            for (int i2 = 0; i2 < this.j.length; i2++) {
                gld gldVar = representations.get(this.k.getIndexInTrackGroup(i2));
                b[] bVarArr = this.j;
                bVarArr[i2] = bVarArr[i2].b(periodDurationUs, gldVar);
            }
        } catch (qy0 e) {
            this.n = e;
        }
    }

    @Override // androidx.media3.exoplayer.dash.a
    public void updateTrackSelection(l45 l45Var) {
        this.k = l45Var;
    }
}
