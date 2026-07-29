package androidx.media3.exoplayer;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.media3.common.a;
import androidx.media3.exoplayer.l;
import defpackage.ada;
import defpackage.b1c;
import defpackage.dc0;
import defpackage.dhg;
import defpackage.ehg;
import defpackage.gcg;
import defpackage.ggg;
import defpackage.h1a;
import defpackage.h27;
import defpackage.hfa;
import defpackage.ihc;
import defpackage.ij1;
import defpackage.ijc;
import defpackage.jhc;
import defpackage.khc;
import defpackage.l1b;
import defpackage.l45;
import defpackage.ld4;
import defpackage.mbe;
import defpackage.neh;
import defpackage.ng3;
import defpackage.njd;
import defpackage.o4a;
import defpackage.o9e;
import defpackage.oj4;
import defpackage.ojd;
import defpackage.p15;
import defpackage.p4a;
import defpackage.pgg;
import defpackage.pn;
import defpackage.q49;
import defpackage.q8a;
import defpackage.qk7;
import defpackage.qy0;
import defpackage.r80;
import defpackage.uic;
import defpackage.use;
import defpackage.uy8;
import defpackage.v22;
import defpackage.vv1;
import defpackage.x8h;
import defpackage.xn0;
import defpackage.zp2;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements Handler.Callback, o4a.a, dhg.b, n.d, androidx.media3.exoplayer.f.a, p.a, androidx.media3.exoplayer.b.InterfaceC0145b, neh {
    public static final int A2 = 29;
    public static final int B2 = 30;
    public static final int C2 = 31;
    public static final int D2 = 32;
    public static final int E2 = 33;
    public static final int F2 = 34;
    public static final int G2 = 35;
    public static final int H2 = 36;
    public static final int I2 = 37;
    public static final int J2 = 38;
    public static final long K2 = x8h.usToMs(10000);
    public static final long L2 = 1000;
    public static final long M2 = 4000;
    public static final long N2 = 500000;
    public static final String Y1 = "ExoPlayerImplInternal";
    public static final int Z1 = 1;
    public static final int a2 = 2;
    public static final int b2 = 3;
    public static final int c2 = 4;
    public static final int d2 = 5;
    public static final int e2 = 6;
    public static final int f2 = 7;
    public static final int g2 = 8;
    public static final int h2 = 9;
    public static final int i2 = 10;
    public static final int j2 = 11;
    public static final int k2 = 12;
    public static final int l2 = 13;
    public static final int m2 = 14;
    public static final int n2 = 15;
    public static final int o2 = 16;
    public static final int p2 = 17;
    public static final int q2 = 18;
    public static final int r2 = 19;
    public static final int s2 = 20;
    public static final int t2 = 21;
    public static final int u2 = 22;
    public static final int v2 = 23;
    public static final int w2 = 25;
    public static final int x2 = 26;
    public static final int y2 = 27;
    public static final int z2 = 28;
    public boolean A1;
    public boolean B1;
    public final h27 C;
    public boolean C1;
    public boolean E1;
    public final jhc F;
    public int F1;
    public boolean G1;
    public final Looper H;
    public boolean H1;
    public boolean I1;
    public boolean J1;
    public int K1;
    public final gcg.d L;

    @l1b
    public h L1;
    public final gcg.b M;
    public long M1;
    public final long N;
    public long N1;
    public int O1;
    public boolean P1;
    public final boolean Q;

    @l1b
    public p15 Q1;
    public long R1;
    public ExoPlayer.c T1;
    public boolean W1;
    public final androidx.media3.exoplayer.f X;
    public final ArrayList<d> Y;
    public final v22 Z;
    public final ojd[] a;
    public final s[] b;
    public final boolean[] c;
    public final dhg d;
    public final ehg e;
    public final j f;
    public final f g1;
    public final m h1;
    public final n i1;
    public final uy8 j1;
    public final long k1;
    public final uic l1;
    public final xn0 m;
    public final boolean m1;
    public final pn n1;
    public final h27 o1;
    public final boolean p1;
    public final androidx.media3.exoplayer.b q1;
    public mbe r1;

    @l1b
    public mbe t1;
    public boolean u1;
    public boolean v1;

    @l1b
    public h w1;
    public ihc x1;
    public e y1;
    public boolean z1;
    public long V1 = ij1.b;
    public float X1 = 1.0f;
    public o9e s1 = o9e.i;
    public long S1 = ij1.b;
    public long D1 = ij1.b;
    public gcg U1 = gcg.a;

    public class a implements q.c {
        public a() {
        }

        @Override // androidx.media3.exoplayer.q.c
        public void onSleep() {
            i.this.I1 = true;
        }

        @Override // androidx.media3.exoplayer.q.c
        public void onWakeup() {
            if (i.this.isDynamicSchedulingEnabled() || i.this.J1) {
                i.this.C.sendEmptyMessage(2);
            }
        }
    }

    public static final class b {
        public final List<n.c> a;
        public final use b;
        public final int c;
        public final long d;

        public /* synthetic */ b(List list, use useVar, int i, long j, a aVar) {
            this(list, useVar, i, j);
        }

        private b(List<n.c> list, use useVar, int i, long j) {
            this.a = list;
            this.b = useVar;
            this.c = i;
            this.d = j;
        }
    }

    public static class c {
        public final int a;
        public final int b;
        public final int c;
        public final use d;

        public c(int i, int i2, int i3, use useVar) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = useVar;
        }
    }

    public static final class d implements Comparable<d> {
        public final p a;
        public int b;
        public long c;

        @l1b
        public Object d;

        public d(p pVar) {
            this.a = pVar;
        }

        public void setResolvedPosition(int i, long j, Object obj) {
            this.b = i;
            this.c = j;
            this.d = obj;
        }

        @Override // java.lang.Comparable
        public int compareTo(d dVar) {
            Object obj = this.d;
            if ((obj == null) != (dVar.d == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i = this.b - dVar.b;
            return i != 0 ? i : Long.compare(this.c, dVar.c);
        }
    }

    public static final class e {
        public boolean a;
        public ihc b;
        public int c;
        public boolean d;
        public int e;

        public e(ihc ihcVar) {
            this.b = ihcVar;
        }

        public void incrementPendingOperationAcks(int i) {
            this.a |= i > 0;
            this.c += i;
        }

        public void setPlaybackInfo(ihc ihcVar) {
            this.a |= this.b != ihcVar;
            this.b = ihcVar;
        }

        public void setPositionDiscontinuity(int i) {
            if (this.d && this.e != 5) {
                r80.checkArgument(i == 5);
                return;
            }
            this.a = true;
            this.d = true;
            this.e = i;
        }
    }

    public interface f {
        void onPlaybackInfoUpdate(e eVar);
    }

    public static final class g {
        public final q8a.b a;
        public final long b;
        public final long c;
        public final boolean d;
        public final boolean e;
        public final boolean f;

        public g(q8a.b bVar, long j, long j2, boolean z, boolean z2, boolean z3) {
            this.a = bVar;
            this.b = j;
            this.c = j2;
            this.d = z;
            this.e = z2;
            this.f = z3;
        }
    }

    public static final class h {
        public final gcg a;
        public final int b;
        public final long c;

        public h(gcg gcgVar, int i, long j) {
            this.a = gcgVar;
            this.b = i;
            this.c = j;
        }
    }

    public i(Context context, q[] qVarArr, q[] qVarArr2, dhg dhgVar, ehg ehgVar, j jVar, xn0 xn0Var, int i, boolean z, pn pnVar, mbe mbeVar, uy8 uy8Var, long j, boolean z3, boolean z4, Looper looper, v22 v22Var, f fVar, uic uicVar, @l1b jhc jhcVar, ExoPlayer.c cVar, final neh nehVar) {
        this.g1 = fVar;
        this.d = dhgVar;
        this.e = ehgVar;
        this.f = jVar;
        this.m = xn0Var;
        this.F1 = i;
        this.G1 = z;
        this.r1 = mbeVar;
        this.j1 = uy8Var;
        this.k1 = j;
        this.R1 = j;
        this.A1 = z3;
        this.m1 = z4;
        this.Z = v22Var;
        this.l1 = uicVar;
        this.T1 = cVar;
        this.n1 = pnVar;
        this.N = jVar.getBackBufferDurationUs(uicVar);
        this.Q = jVar.retainBackBufferFromKeyframe(uicVar);
        ihc ihcVarCreateDummy = ihc.createDummy(ehgVar);
        this.x1 = ihcVarCreateDummy;
        this.y1 = new e(ihcVarCreateDummy);
        this.b = new s[qVarArr.length];
        this.c = new boolean[qVarArr.length];
        s.f rendererCapabilitiesListener = dhgVar.getRendererCapabilitiesListener();
        this.a = new ojd[qVarArr.length];
        boolean z5 = false;
        for (int i3 = 0; i3 < qVarArr.length; i3++) {
            qVarArr[i3].init(i3, uicVar, v22Var);
            this.b[i3] = qVarArr[i3].getCapabilities();
            if (rendererCapabilitiesListener != null) {
                this.b[i3].setListener(rendererCapabilitiesListener);
            }
            q qVar = qVarArr2[i3];
            if (qVar != null) {
                qVar.init(i3, uicVar, v22Var);
                z5 = true;
            }
            this.a[i3] = new ojd(qVarArr[i3], qVarArr2[i3], i3);
        }
        this.p1 = z5;
        this.X = new androidx.media3.exoplayer.f(this, v22Var);
        this.Y = new ArrayList<>();
        this.L = new gcg.d();
        this.M = new gcg.b();
        dhgVar.init(this, xn0Var);
        this.P1 = true;
        h27 h27VarCreateHandler = v22Var.createHandler(looper, null);
        this.o1 = h27VarCreateHandler;
        this.h1 = new m(pnVar, h27VarCreateHandler, new l.a() { // from class: i45
            @Override // androidx.media3.exoplayer.l.a
            public final l create(p4a p4aVar, long j3) {
                return this.a.createMediaPeriodHolder(p4aVar, j3);
            }
        }, cVar);
        this.i1 = new n(this, pnVar, h27VarCreateHandler, uicVar);
        jhc jhcVar2 = jhcVar == null ? new jhc() : jhcVar;
        this.F = jhcVar2;
        Looper looperObtainLooper = jhcVar2.obtainLooper();
        this.H = looperObtainLooper;
        h27 h27VarCreateHandler2 = v22Var.createHandler(looperObtainLooper, this);
        this.C = h27VarCreateHandler2;
        this.q1 = new androidx.media3.exoplayer.b(context, looperObtainLooper, this);
        h27VarCreateHandler2.obtainMessage(35, new neh() { // from class: j45
            @Override // defpackage.neh
            public final void onVideoFrameAboutToBeRendered(long j3, long j4, a aVar, MediaFormat mediaFormat) {
                this.a.lambda$new$0(nehVar, j3, j4, aVar, mediaFormat);
            }
        }).sendToTarget();
    }

    private void addMediaItemsInternal(b bVar, int i) throws Throwable {
        this.y1.incrementPendingOperationAcks(1);
        n nVar = this.i1;
        if (i == -1) {
            i = nVar.getSize();
        }
        handleMediaSourceListInfoRefreshed(nVar.addMediaSources(i, bVar.a, bVar.b), false);
    }

    private void allowRenderersToRenderStartOfStreams() {
        ehg trackSelectorResult = this.h1.getPlayingPeriod().getTrackSelectorResult();
        for (int i = 0; i < this.a.length; i++) {
            if (trackSelectorResult.isRendererEnabled(i)) {
                this.a[i].enableMayRenderStartOfStream();
            }
        }
    }

    private void applyScrubbingModeParameters() throws p15 {
        for (ojd ojdVar : this.a) {
            ojdVar.setScrubbingMode(this.u1 ? this.s1 : null);
        }
    }

    private boolean areRenderersPrewarming() {
        if (!this.p1) {
            return false;
        }
        for (ojd ojdVar : this.a) {
            if (ojdVar.isPrewarming()) {
                return true;
            }
        }
        return false;
    }

    private void attemptRendererErrorRecovery() throws p15 {
        reselectTracksInternalAndSeek();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l createMediaPeriodHolder(p4a p4aVar, long j) {
        return new l(this.b, j, this.d, this.f.getAllocator(), this.i1, p4aVar, this.e, this.T1.a);
    }

    private void deliverMessage(p pVar) throws p15 {
        if (pVar.isCanceled()) {
            return;
        }
        try {
            pVar.getTarget().handleMessage(pVar.getType(), pVar.getPayload());
        } finally {
            pVar.markAsProcessed(true);
        }
    }

    private void disableAndResetPrewarmingRenderers() {
        if (this.p1 && areRenderersPrewarming()) {
            for (ojd ojdVar : this.a) {
                int enabledRendererCount = ojdVar.getEnabledRendererCount();
                ojdVar.disablePrewarming(this.X);
                this.K1 -= enabledRendererCount - ojdVar.getEnabledRendererCount();
            }
            this.V1 = ij1.b;
        }
    }

    private void disableRenderer(int i) throws p15 {
        int enabledRendererCount = this.a[i].getEnabledRendererCount();
        this.a[i].disable(this.X);
        maybeTriggerOnRendererReadyChanged(i, false);
        this.K1 -= enabledRendererCount;
    }

    private void disableRenderers() throws p15 {
        for (int i = 0; i < this.a.length; i++) {
            disableRenderer(i);
        }
        this.V1 = ij1.b;
    }

    /* JADX WARN: Code duplicated, block: B:97:0x0188  */
    private void doSomeWork() throws p15, IOException {
        boolean z;
        boolean z3;
        int i;
        long jUptimeMillis = this.Z.uptimeMillis();
        this.C.removeMessages(2);
        updatePeriods();
        int i3 = this.x1.e;
        if (i3 == 1 || i3 == 4) {
            return;
        }
        l playingPeriod = this.h1.getPlayingPeriod();
        if (playingPeriod == null) {
            scheduleNextWork(jUptimeMillis);
            return;
        }
        ggg.beginSection("doSomeWork");
        updatePlaybackPositions();
        if (playingPeriod.f) {
            this.N1 = x8h.msToUs(this.Z.elapsedRealtime());
            playingPeriod.a.discardBuffer(this.x1.s - this.N, this.Q);
            z = true;
            z3 = true;
            int i4 = 0;
            while (true) {
                ojd[] ojdVarArr = this.a;
                if (i4 >= ojdVarArr.length) {
                    break;
                }
                ojd ojdVar = ojdVarArr[i4];
                if (ojdVar.getEnabledRendererCount() == 0) {
                    maybeTriggerOnRendererReadyChanged(i4, false);
                } else {
                    ojdVar.render(this.M1, this.N1);
                    z = z && ojdVar.isEnded();
                    boolean zAllowsPlayback = ojdVar.allowsPlayback(playingPeriod);
                    maybeTriggerOnRendererReadyChanged(i4, zAllowsPlayback);
                    z3 = z3 && zAllowsPlayback;
                    if (!zAllowsPlayback) {
                        maybeThrowRendererStreamError(i4);
                    }
                }
                i4++;
            }
        } else {
            playingPeriod.a.maybeThrowPrepareError();
            z = true;
            z3 = true;
        }
        long j = playingPeriod.h.e;
        boolean z4 = z && playingPeriod.f && (j == ij1.b || j <= this.x1.s);
        if (z4 && this.B1) {
            this.B1 = false;
            setPlayWhenReadyInternal(false, this.x1.n, false, 5);
        }
        if (z4 && playingPeriod.h.j) {
            setState(4);
            stopRenderers();
        } else if (this.x1.e == 2 && shouldTransitionToReadyState(z3)) {
            setState(3);
            this.Q1 = null;
            if (shouldPlayWhenReady()) {
                updateRebufferingState(false, false);
                this.X.start();
                startRenderers();
            }
        } else if (this.x1.e == 3 && (this.K1 != 0 ? !z3 : !isTimelineReady())) {
            updateRebufferingState(shouldPlayWhenReady(), false);
            setState(2);
            if (this.C1) {
                notifyTrackSelectionRebuffer();
                this.j1.notifyRebuffer();
            }
            stopRenderers();
        }
        if (this.x1.e == 2) {
            int i5 = 0;
            while (true) {
                ojd[] ojdVarArr2 = this.a;
                if (i5 >= ojdVarArr2.length) {
                    break;
                }
                if (ojdVarArr2[i5].isReadingFromPeriod(playingPeriod)) {
                    maybeThrowRendererStreamError(i5);
                }
                i5++;
            }
            ihc ihcVar = this.x1;
            if (ihcVar.g || ihcVar.r >= N2 || !isLoadingPossible(this.h1.getLoadingPeriod()) || !shouldPlayWhenReady()) {
                this.S1 = ij1.b;
            } else if (this.S1 == ij1.b) {
                this.S1 = this.Z.elapsedRealtime();
            } else if (this.Z.elapsedRealtime() - this.S1 >= M2) {
                throw new IllegalStateException("Playback stuck buffering and not loading");
            }
        } else {
            this.S1 = ij1.b;
        }
        boolean z5 = shouldPlayWhenReady() && this.x1.e == 3;
        boolean z6 = this.J1 && this.I1 && z5;
        ihc ihcVar2 = this.x1;
        if (ihcVar2.p != z6) {
            this.x1 = ihcVar2.copyWithSleepingForOffload(z6);
        }
        this.I1 = false;
        if (!z6 && (i = this.x1.e) != 4 && (z5 || i == 2 || (i == 3 && this.K1 != 0))) {
            scheduleNextWork(jUptimeMillis);
        }
        ggg.endSection();
    }

    private void enableRenderer(l lVar, int i, boolean z, long j) throws p15 {
        ojd ojdVar = this.a[i];
        if (ojdVar.isRendererEnabled()) {
            return;
        }
        boolean z3 = lVar == this.h1.getPlayingPeriod();
        ehg trackSelectorResult = lVar.getTrackSelectorResult();
        njd njdVar = trackSelectorResult.b[i];
        l45 l45Var = trackSelectorResult.c[i];
        boolean z4 = shouldPlayWhenReady() && this.x1.e == 3;
        boolean z5 = !z && z4;
        this.K1++;
        ojdVar.enable(njdVar, l45Var, lVar.c[i], this.M1, z5, z3, j, lVar.getRendererOffset(), lVar.h.a, this.X);
        ojdVar.handleMessage(11, new a(), lVar);
        if (z4 && z3) {
            ojdVar.start();
        }
    }

    private void enableRenderers() throws p15 {
        enableRenderers(new boolean[this.a.length], this.h1.getReadingPeriod().getStartPositionRendererTime());
    }

    private qk7<ada> extractMetadataFromTrackSelectionArray(l45[] l45VarArr) {
        qk7.a aVar = new qk7.a();
        boolean z = false;
        for (l45 l45Var : l45VarArr) {
            if (l45Var != null) {
                ada adaVar = l45Var.getFormat(0).l;
                if (adaVar == null) {
                    aVar.add(new ada(new ada.a[0]));
                } else {
                    aVar.add(adaVar);
                    z = true;
                }
            }
        }
        return z ? aVar.build() : qk7.of();
    }

    private long getCurrentLiveOffsetUs() {
        ihc ihcVar = this.x1;
        return getLiveOffsetUs(ihcVar.a, ihcVar.b.a, ihcVar.s);
    }

    private long getDynamicSchedulingWakeUpIntervalMs() {
        long jMin = this.x1.e == 3 ? 1000L : K2;
        for (ojd ojdVar : this.a) {
            jMin = Math.min(jMin, x8h.usToMs(ojdVar.getMinDurationToProgressUs(this.M1, this.N1)));
        }
        if (!this.x1.isPlaying()) {
            return jMin;
        }
        l next = this.h1.getPlayingPeriod() != null ? this.h1.getPlayingPeriod().getNext() : null;
        return (next == null || ((float) this.M1) + (((float) x8h.msToUs(jMin)) * this.x1.o.a) < ((float) next.getStartPositionRendererTime())) ? jMin : Math.min(jMin, K2);
    }

    private long getLiveOffsetUs(gcg gcgVar, Object obj, long j) {
        gcgVar.getWindow(gcgVar.getPeriodByUid(obj, this.M).c, this.L);
        gcg.d dVar = this.L;
        if (dVar.f != ij1.b && dVar.isLive()) {
            gcg.d dVar2 = this.L;
            if (dVar2.i) {
                return x8h.msToUs(dVar2.getCurrentUnixTimeMs() - this.L.f) - (j + this.M.getPositionInWindowUs());
            }
        }
        return ij1.b;
    }

    private long getMaxRendererReadPositionUs(l lVar) {
        if (lVar == null) {
            return 0L;
        }
        long rendererOffset = lVar.getRendererOffset();
        if (!lVar.f) {
            return rendererOffset;
        }
        int i = 0;
        while (true) {
            ojd[] ojdVarArr = this.a;
            if (i >= ojdVarArr.length) {
                return rendererOffset;
            }
            if (ojdVarArr[i].isReadingFromPeriod(lVar)) {
                long readingPositionUs = this.a[i].getReadingPositionUs(lVar);
                if (readingPositionUs == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                rendererOffset = Math.max(readingPositionUs, rendererOffset);
            }
            i++;
        }
    }

    private Pair<q8a.b, Long> getPlaceholderFirstMediaPeriodPositionUs(gcg gcgVar) {
        if (gcgVar.isEmpty()) {
            return Pair.create(ihc.getDummyPeriodForEmptyTimeline(), 0L);
        }
        Pair<Object, Long> periodPositionUs = gcgVar.getPeriodPositionUs(this.L, this.M, gcgVar.getFirstWindowIndex(this.G1), ij1.b);
        q8a.b bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange = this.h1.resolveMediaPeriodIdForAdsAfterPeriodPositionChange(gcgVar, periodPositionUs.first, 0L);
        long jLongValue = ((Long) periodPositionUs.second).longValue();
        if (bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.isAd()) {
            gcgVar.getPeriodByUid(bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.a, this.M);
            jLongValue = bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.c == this.M.getFirstAdIndexToPlay(bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.b) ? this.M.getAdResumePositionUs() : 0L;
        }
        return Pair.create(bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange, Long.valueOf(jLongValue));
    }

    private mbe getSeekParameters(long j) {
        o9e o9eVar;
        Double d3;
        if (!this.u1 || j == ij1.b || (d3 = (o9eVar = this.s1).b) == null || o9eVar.c == null) {
            return this.r1;
        }
        double d4 = j;
        double dDoubleValue = d3.doubleValue() * d4;
        RoundingMode roundingMode = RoundingMode.FLOOR;
        long jRoundToLong = ld4.roundToLong(dDoubleValue, roundingMode);
        long jRoundToLong2 = ld4.roundToLong(this.s1.c.doubleValue() * d4, roundingMode);
        mbe mbeVar = this.t1;
        if (mbeVar == null || mbeVar.a != jRoundToLong || mbeVar.b != jRoundToLong2) {
            this.t1 = new mbe(jRoundToLong, jRoundToLong2);
        }
        return this.t1;
    }

    private long getStaticSchedulingWakeUpIntervalMs() {
        if (this.x1.e != 3 || shouldPlayWhenReady()) {
            return K2;
        }
        return 1000L;
    }

    private long getTotalBufferedDurationUs() {
        return getTotalBufferedDurationUs(this.x1.q);
    }

    private void handleAudioFocusPlayerCommandInternal(int i) throws p15 {
        ihc ihcVar = this.x1;
        updatePlayWhenReadyWithAudioFocus(ihcVar.l, i, ihcVar.n, ihcVar.m);
    }

    private void handleAudioFocusVolumeMultiplierChange() throws p15 {
        setVolumeInternal(this.X1);
    }

    private void handleContinueLoadingRequested(o4a o4aVar) {
        if (this.h1.isLoading(o4aVar)) {
            this.h1.reevaluateBuffer(this.M1);
            maybeContinueLoading();
        } else if (this.h1.isPreloading(o4aVar)) {
            maybeContinuePreloading();
        }
    }

    private void handleIoException(IOException iOException, int i) {
        p15 p15VarCreateForSource = p15.createForSource(iOException, i);
        l playingPeriod = this.h1.getPlayingPeriod();
        if (playingPeriod != null) {
            p15VarCreateForSource = p15VarCreateForSource.a(playingPeriod.h.a);
        }
        q49.e(Y1, "Playback error", p15VarCreateForSource);
        stopInternal(false, false);
        this.x1 = this.x1.copyWithPlaybackError(p15VarCreateForSource);
    }

    private void handleLoadingMediaPeriodChanged(boolean z) {
        l loadingPeriod = this.h1.getLoadingPeriod();
        q8a.b bVar = loadingPeriod == null ? this.x1.b : loadingPeriod.h.a;
        boolean zEquals = this.x1.k.equals(bVar);
        if (!zEquals) {
            this.x1 = this.x1.copyWithLoadingMediaPeriodId(bVar);
        }
        ihc ihcVar = this.x1;
        ihcVar.q = loadingPeriod == null ? ihcVar.s : loadingPeriod.getBufferedPositionUs();
        this.x1.r = getTotalBufferedDurationUs();
        if ((!zEquals || z) && loadingPeriod != null && loadingPeriod.f) {
            updateLoadControlTrackSelection(loadingPeriod.h.a, loadingPeriod.getTrackGroups(), loadingPeriod.getTrackSelectorResult());
        }
    }

    private void handleLoadingPeriodPrepared(l lVar) throws p15 {
        if (!lVar.f) {
            float f3 = this.X.getPlaybackParameters().a;
            ihc ihcVar = this.x1;
            lVar.handlePrepared(f3, ihcVar.a, ihcVar.l);
        }
        updateLoadControlTrackSelection(lVar.h.a, lVar.getTrackGroups(), lVar.getTrackSelectorResult());
        if (lVar == this.h1.getPlayingPeriod()) {
            resetRendererPosition(lVar.h.b);
            enableRenderers();
            lVar.i = true;
            ihc ihcVar2 = this.x1;
            q8a.b bVar = ihcVar2.b;
            long j = lVar.h.b;
            this.x1 = handlePositionDiscontinuity(bVar, j, ihcVar2.c, j, false, 5);
        }
        maybeContinueLoading();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:106:0x01df  */
    /* JADX WARN: Code duplicated, block: B:110:0x0207  */
    /* JADX WARN: Code duplicated, block: B:89:0x019c  */
    /* JADX WARN: Code duplicated, block: B:90:0x019e  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:97:0x01bf A[ADDED_TO_REGION] */
    private void handleMediaSourceListInfoRefreshed(gcg gcgVar, boolean z) throws Throwable {
        int i;
        h hVar;
        long j;
        h hVar2;
        boolean z3;
        int i3;
        boolean z4;
        long j3;
        long jSeekToPeriodPosition;
        g gVarResolvePositionForPlaylistChange = resolvePositionForPlaylistChange(gcgVar, this.x1, this.L1, this.h1, this.F1, this.G1, this.L, this.M);
        q8a.b bVar = gVarResolvePositionForPlaylistChange.a;
        long j4 = gVarResolvePositionForPlaylistChange.c;
        boolean z5 = gVarResolvePositionForPlaylistChange.d;
        long j5 = gVarResolvePositionForPlaylistChange.b;
        boolean z6 = (this.x1.b.equals(bVar) && j5 == this.x1.s) ? false : true;
        try {
            if (gVarResolvePositionForPlaylistChange.e) {
                if (this.x1.e != 1) {
                    setState(4);
                }
                resetInternal(false, false, false, true);
            }
            try {
                for (ojd ojdVar : this.a) {
                    ojdVar.setTimeline(gcgVar);
                }
                try {
                    if (z6) {
                        z4 = false;
                        j3 = j4;
                        i3 = 4;
                        jSeekToPeriodPosition = j5;
                        if (!gcgVar.isEmpty()) {
                            for (l playingPeriod = this.h1.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
                                if (playingPeriod.h.a.equals(bVar)) {
                                    playingPeriod.h = this.h1.getUpdatedMediaPeriodInfo(gcgVar, playingPeriod.h);
                                    playingPeriod.updateClipping();
                                }
                            }
                            jSeekToPeriodPosition = seekToPeriodPosition(bVar, jSeekToPeriodPosition, z5);
                        }
                    } else {
                        try {
                            i3 = 4;
                            z4 = false;
                            j3 = j4;
                            jSeekToPeriodPosition = j5;
                            int iUpdateQueuedPeriods = this.h1.updateQueuedPeriods(gcgVar, this.M1, this.h1.getReadingPeriod() == null ? 0L : getMaxRendererReadPositionUs(this.h1.getReadingPeriod()), (!areRenderersPrewarming() || this.h1.getPrewarmingPeriod() == null) ? 0L : getMaxRendererReadPositionUs(this.h1.getPrewarmingPeriod()));
                            if ((iUpdateQueuedPeriods & 1) != 0) {
                                seekToCurrentPosition(false);
                            } else if ((iUpdateQueuedPeriods & 2) != 0) {
                                disableAndResetPrewarmingRenderers();
                            }
                        } catch (Throwable th) {
                            th = th;
                            j4 = j4;
                            i = 4;
                            j4 = j5;
                            hVar = null;
                            ihc ihcVar = this.x1;
                            gcg gcgVar2 = ihcVar.a;
                            q8a.b bVar2 = ihcVar.b;
                            if (gVarResolvePositionForPlaylistChange.f) {
                                j = j4;
                            } else {
                                j = -9223372036854775807L;
                            }
                            hVar2 = hVar;
                            updatePlaybackSpeedSettingsForNewPeriod(gcgVar, bVar, gcgVar2, bVar2, j, false);
                            if (z6 || j4 != this.x1.c) {
                                ihc ihcVar2 = this.x1;
                                Object obj = ihcVar2.b.a;
                                gcg gcgVar3 = ihcVar2.a;
                                if (z6 || !z || gcgVar3.isEmpty() || gcgVar3.getPeriodByUid(obj, this.M).f) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                this.x1 = handlePositionDiscontinuity(bVar, j4, j4, this.x1.d, z3, gcgVar.getIndexOfPeriod(obj) == -1 ? i : 3);
                            }
                            resetPendingPauseAtEndOfPeriod();
                            resolvePendingMessagePositions(gcgVar, this.x1.a);
                            this.x1 = this.x1.copyWithTimeline(gcgVar);
                            if (!gcgVar.isEmpty()) {
                                this.L1 = hVar2;
                            }
                            handleLoadingMediaPeriodChanged(false);
                            this.C.sendEmptyMessage(2);
                            throw th;
                        }
                    }
                    ihc ihcVar3 = this.x1;
                    updatePlaybackSpeedSettingsForNewPeriod(gcgVar, bVar, ihcVar3.a, ihcVar3.b, gVarResolvePositionForPlaylistChange.f ? jSeekToPeriodPosition : -9223372036854775807L, false);
                    if (z6 || j3 != this.x1.c) {
                        ihc ihcVar4 = this.x1;
                        Object obj2 = ihcVar4.b.a;
                        gcg gcgVar4 = ihcVar4.a;
                        this.x1 = handlePositionDiscontinuity(bVar, jSeekToPeriodPosition, j3, this.x1.d, (!z6 || !z || gcgVar4.isEmpty() || gcgVar4.getPeriodByUid(obj2, this.M).f) ? z4 : true, gcgVar.getIndexOfPeriod(obj2) == -1 ? i3 : 3);
                    }
                    resetPendingPauseAtEndOfPeriod();
                    resolvePendingMessagePositions(gcgVar, this.x1.a);
                    this.x1 = this.x1.copyWithTimeline(gcgVar);
                    if (!gcgVar.isEmpty()) {
                        this.L1 = null;
                    }
                    handleLoadingMediaPeriodChanged(z4);
                    this.C.sendEmptyMessage(2);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                i = 4;
                j4 = j5;
                hVar = null;
                ihc ihcVar5 = this.x1;
                gcg gcgVar5 = ihcVar5.a;
                q8a.b bVar3 = ihcVar5.b;
                if (gVarResolvePositionForPlaylistChange.f) {
                    j = j4;
                } else {
                    j = -9223372036854775807L;
                }
                hVar2 = hVar;
                updatePlaybackSpeedSettingsForNewPeriod(gcgVar, bVar, gcgVar5, bVar3, j, false);
                if (z6) {
                    ihc ihcVar6 = this.x1;
                    Object obj3 = ihcVar6.b.a;
                    gcg gcgVar6 = ihcVar6.a;
                    if (z6) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    this.x1 = handlePositionDiscontinuity(bVar, j4, j4, this.x1.d, z3, gcgVar.getIndexOfPeriod(obj3) == -1 ? i : 3);
                } else {
                    ihc ihcVar7 = this.x1;
                    Object obj4 = ihcVar7.b.a;
                    gcg gcgVar7 = ihcVar7.a;
                    if (z6) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    this.x1 = handlePositionDiscontinuity(bVar, j4, j4, this.x1.d, z3, gcgVar.getIndexOfPeriod(obj4) == -1 ? i : 3);
                }
                resetPendingPauseAtEndOfPeriod();
                resolvePendingMessagePositions(gcgVar, this.x1.a);
                this.x1 = this.x1.copyWithTimeline(gcgVar);
                if (!gcgVar.isEmpty()) {
                    this.L1 = hVar2;
                }
                handleLoadingMediaPeriodChanged(false);
                this.C.sendEmptyMessage(2);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            i = 4;
        }
    }

    private void handlePeriodPrepared(o4a o4aVar) throws p15 {
        if (this.h1.isLoading(o4aVar)) {
            handleLoadingPeriodPrepared((l) r80.checkNotNull(this.h1.getLoadingPeriod()));
            return;
        }
        l preloadHolderByMediaPeriod = this.h1.getPreloadHolderByMediaPeriod(o4aVar);
        if (preloadHolderByMediaPeriod != null) {
            r80.checkState(!preloadHolderByMediaPeriod.f);
            float f3 = this.X.getPlaybackParameters().a;
            ihc ihcVar = this.x1;
            preloadHolderByMediaPeriod.handlePrepared(f3, ihcVar.a, ihcVar.l);
            if (this.h1.isPreloading(o4aVar)) {
                maybeContinuePreloading();
            }
        }
    }

    private void handlePlaybackParameters(khc khcVar, boolean z) throws p15 {
        handlePlaybackParameters(khcVar, khcVar.a, true, z);
    }

    @vv1
    private ihc handlePositionDiscontinuity(q8a.b bVar, long j, long j3, long j4, boolean z, int i) {
        List<ada> listOf;
        pgg pggVar;
        ehg ehgVar;
        this.P1 = (!this.P1 && j == this.x1.s && bVar.equals(this.x1.b)) ? false : true;
        resetPendingPauseAtEndOfPeriod();
        ihc ihcVar = this.x1;
        pgg pggVar2 = ihcVar.h;
        ehg ehgVar2 = ihcVar.i;
        List<ada> list = ihcVar.j;
        if (this.i1.isPrepared()) {
            l playingPeriod = this.h1.getPlayingPeriod();
            pgg trackGroups = playingPeriod == null ? pgg.e : playingPeriod.getTrackGroups();
            ehg trackSelectorResult = playingPeriod == null ? this.e : playingPeriod.getTrackSelectorResult();
            qk7<ada> qk7VarExtractMetadataFromTrackSelectionArray = extractMetadataFromTrackSelectionArray(trackSelectorResult.c);
            if (playingPeriod != null) {
                p4a p4aVar = playingPeriod.h;
                if (p4aVar.c != j3) {
                    playingPeriod.h = p4aVar.copyWithRequestedContentPositionUs(j3);
                }
            }
            maybeUpdateOffloadScheduling();
            pggVar = trackGroups;
            ehgVar = trackSelectorResult;
            listOf = qk7VarExtractMetadataFromTrackSelectionArray;
        } else if (bVar.equals(this.x1.b)) {
            listOf = list;
            pggVar = pggVar2;
            ehgVar = ehgVar2;
        } else {
            pggVar = pgg.e;
            ehgVar = this.e;
            listOf = qk7.of();
        }
        if (z) {
            this.y1.setPositionDiscontinuity(i);
        }
        return this.x1.copyWithNewPosition(bVar, j, j3, j4, getTotalBufferedDurationUs(), pggVar, ehgVar, listOf);
    }

    private boolean hasReadingPeriodFinishedReading() {
        l readingPeriod = this.h1.getReadingPeriod();
        if (!readingPeriod.f) {
            return false;
        }
        int i = 0;
        while (true) {
            ojd[] ojdVarArr = this.a;
            if (i >= ojdVarArr.length) {
                return true;
            }
            if (!ojdVarArr[i].hasFinishedReadingFromPeriod(readingPeriod)) {
                return false;
            }
            i++;
        }
    }

    public static int i(gcg.d dVar, gcg.b bVar, int i, boolean z, Object obj, gcg gcgVar, gcg gcgVar2) {
        Object obj2 = gcgVar.getWindow(gcgVar.getPeriodByUid(obj, bVar).c, dVar).a;
        for (int i3 = 0; i3 < gcgVar2.getWindowCount(); i3++) {
            if (gcgVar2.getWindow(i3, dVar).a.equals(obj2)) {
                return i3;
            }
        }
        int indexOfPeriod = gcgVar.getIndexOfPeriod(obj);
        int periodCount = gcgVar.getPeriodCount();
        int nextPeriodIndex = indexOfPeriod;
        int indexOfPeriod2 = -1;
        for (int i4 = 0; i4 < periodCount && indexOfPeriod2 == -1; i4++) {
            nextPeriodIndex = gcgVar.getNextPeriodIndex(nextPeriodIndex, bVar, dVar, i, z);
            if (nextPeriodIndex == -1) {
                break;
            }
            indexOfPeriod2 = gcgVar2.getIndexOfPeriod(gcgVar.getUidOfPeriod(nextPeriodIndex));
        }
        if (indexOfPeriod2 == -1) {
            return -1;
        }
        return gcgVar2.getPeriod(indexOfPeriod2, bVar).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDynamicSchedulingEnabled() {
        return this.m1 || (this.u1 && this.s1.g);
    }

    private static boolean isIgnorableServerSideAdInsertionPeriodChange(boolean z, q8a.b bVar, long j, q8a.b bVar2, gcg.b bVar3, long j3) {
        if (z || j != j3 || !bVar.a.equals(bVar2.a)) {
            return false;
        }
        if (bVar.isAd() && bVar3.isServerSideInsertedAdGroup(bVar.b)) {
            return (bVar3.getAdState(bVar.b, bVar.c) == 4 || bVar3.getAdState(bVar.b, bVar.c) == 2) ? false : true;
        }
        return bVar2.isAd() && bVar3.isServerSideInsertedAdGroup(bVar2.b);
    }

    private boolean isLoadingPossible(@l1b l lVar) {
        return (lVar == null || lVar.hasLoadingError() || lVar.getNextLoadPositionUs() == Long.MIN_VALUE) ? false : true;
    }

    private boolean isRendererPrewarmingMediaPeriod(int i, q8a.b bVar) {
        if (this.h1.getPrewarmingPeriod() == null || !this.h1.getPrewarmingPeriod().h.a.equals(bVar)) {
            return false;
        }
        return this.a[i].isPrewarmingPeriod(this.h1.getPrewarmingPeriod());
    }

    private boolean isTimelineReady() {
        l playingPeriod = this.h1.getPlayingPeriod();
        long j = playingPeriod.h.e;
        return playingPeriod.f && (j == ij1.b || this.x1.s < j || !shouldPlayWhenReady());
    }

    private static boolean isUsingPlaceholderPeriod(ihc ihcVar, gcg.b bVar) {
        q8a.b bVar2 = ihcVar.b;
        gcg gcgVar = ihcVar.a;
        return gcgVar.isEmpty() || gcgVar.getPeriodByUid(bVar2.a, bVar).f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$maybeTriggerOnRendererReadyChanged$1(int i, boolean z) {
        this.n1.onRendererReadyChanged(i, this.a[i].getTrackType(), z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(neh nehVar, long j, long j3, androidx.media3.common.a aVar, MediaFormat mediaFormat) {
        nehVar.onVideoFrameAboutToBeRendered(j, j3, aVar, mediaFormat);
        onVideoFrameAboutToBeRendered(j, j3, aVar, mediaFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendMessageToTargetThread$2(p pVar) {
        try {
            deliverMessage(pVar);
        } catch (p15 e3) {
            q49.e(Y1, "Unexpected error delivering message on external thread.", e3);
            throw new RuntimeException(e3);
        }
    }

    private void maybeContinueLoading() {
        boolean zShouldContinueLoading = shouldContinueLoading();
        this.E1 = zShouldContinueLoading;
        if (zShouldContinueLoading) {
            l lVar = (l) r80.checkNotNull(this.h1.getLoadingPeriod());
            lVar.continueLoading(new k.b().setPlaybackPositionUs(lVar.toPeriodTime(this.M1)).setPlaybackSpeed(this.X.getPlaybackParameters().a).setLastRebufferRealtimeMs(this.D1).build());
        }
        updateIsLoading();
    }

    private void maybeContinuePreloading() {
        this.h1.maybeUpdatePreloadMediaPeriodHolder();
        l preloadingPeriod = this.h1.getPreloadingPeriod();
        if (preloadingPeriod != null) {
            if ((!preloadingPeriod.e || preloadingPeriod.f) && !preloadingPeriod.a.isLoading()) {
                if (this.f.shouldContinuePreloading(this.x1.a, preloadingPeriod.h.a, preloadingPeriod.f ? preloadingPeriod.a.getBufferedPositionUs() : 0L)) {
                    if (preloadingPeriod.e) {
                        preloadingPeriod.continueLoading(new k.b().setPlaybackPositionUs(preloadingPeriod.toPeriodTime(this.M1)).setPlaybackSpeed(this.X.getPlaybackParameters().a).setLastRebufferRealtimeMs(this.D1).build());
                    } else {
                        preloadingPeriod.prepare(this, preloadingPeriod.h.b);
                    }
                }
            }
        }
    }

    private void maybeHandlePrewarmingTransition() throws p15 {
        for (ojd ojdVar : this.a) {
            ojdVar.maybeHandlePrewarmingTransition();
        }
    }

    private void maybeNotifyPlaybackInfoChanged() {
        this.y1.setPlaybackInfo(this.x1);
        if (this.y1.a) {
            this.g1.onPlaybackInfoUpdate(this.y1);
            this.y1 = new e(this.x1);
        }
    }

    private void maybePrewarmRenderers() throws p15 {
        l prewarmingPeriod = this.h1.getPrewarmingPeriod();
        if (prewarmingPeriod == null) {
            return;
        }
        ehg trackSelectorResult = prewarmingPeriod.getTrackSelectorResult();
        for (int i = 0; i < this.a.length; i++) {
            if (trackSelectorResult.isRendererEnabled(i) && this.a[i].hasSecondary() && !this.a[i].isPrewarming()) {
                this.a[i].startPrewarming();
                enableRenderer(prewarmingPeriod, i, false, prewarmingPeriod.getStartPositionRendererTime());
            }
        }
        if (areRenderersPrewarming()) {
            this.V1 = prewarmingPeriod.a.readDiscontinuity();
            if (prewarmingPeriod.isFullyBuffered()) {
                return;
            }
            this.h1.removeAfter(prewarmingPeriod);
            handleLoadingMediaPeriodChanged(false);
            maybeContinueLoading();
        }
    }

    private void maybeThrowRendererStreamError(int i) throws p15, IOException {
        ojd ojdVar = this.a[i];
        try {
            ojdVar.maybeThrowStreamError((l) r80.checkNotNull(this.h1.getPlayingPeriod()));
        } catch (IOException | RuntimeException e3) {
            int trackType = ojdVar.getTrackType();
            if (trackType != 3 && trackType != 5) {
                throw e3;
            }
            ehg trackSelectorResult = this.h1.getPlayingPeriod().getTrackSelectorResult();
            q49.e(Y1, "Disabling track due to error: " + androidx.media3.common.a.toLogString(trackSelectorResult.c[i].getSelectedFormat()), e3);
            ehg ehgVar = new ehg((njd[]) trackSelectorResult.b.clone(), (l45[]) trackSelectorResult.c.clone(), trackSelectorResult.d, trackSelectorResult.e);
            ehgVar.b[i] = null;
            ehgVar.c[i] = null;
            disableRenderer(i);
            this.h1.getPlayingPeriod().applyTrackSelection(ehgVar, this.x1.s, false);
        }
    }

    private void maybeTriggerOnRendererReadyChanged(final int i, final boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.o1.post(new Runnable() { // from class: g45
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$maybeTriggerOnRendererReadyChanged$1(i, z);
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void maybeTriggerPendingMessages(long r9, long r11) throws defpackage.p15 {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.i.maybeTriggerPendingMessages(long, long):void");
    }

    private boolean maybeUpdateLoadingPeriod() throws p15 {
        p4a nextMediaPeriodInfo;
        this.h1.reevaluateBuffer(this.M1);
        boolean z = false;
        if (this.h1.shouldLoadNextMediaPeriod() && (nextMediaPeriodInfo = this.h1.getNextMediaPeriodInfo(this.M1, this.x1)) != null) {
            l lVarEnqueueNextMediaPeriodHolder = this.h1.enqueueNextMediaPeriodHolder(nextMediaPeriodInfo);
            if (!lVarEnqueueNextMediaPeriodHolder.e) {
                lVarEnqueueNextMediaPeriodHolder.prepare(this, nextMediaPeriodInfo.b);
            } else if (lVarEnqueueNextMediaPeriodHolder.f) {
                this.C.obtainMessage(8, lVarEnqueueNextMediaPeriodHolder.a).sendToTarget();
            }
            if (this.h1.getPlayingPeriod() == lVarEnqueueNextMediaPeriodHolder) {
                resetRendererPosition(nextMediaPeriodInfo.b);
            }
            handleLoadingMediaPeriodChanged(false);
            z = true;
        }
        if (this.E1) {
            this.E1 = isLoadingPossible(this.h1.getLoadingPeriod());
            updateIsLoading();
        } else {
            maybeContinueLoading();
        }
        return z;
    }

    private void maybeUpdateOffloadScheduling() {
        l playingPeriod;
        boolean z;
        if (this.h1.getPlayingPeriod() == this.h1.getReadingPeriod() && (playingPeriod = this.h1.getPlayingPeriod()) != null) {
            ehg trackSelectorResult = playingPeriod.getTrackSelectorResult();
            boolean z3 = false;
            int i = 0;
            boolean z4 = false;
            while (true) {
                if (i >= this.a.length) {
                    z = true;
                    break;
                }
                if (trackSelectorResult.isRendererEnabled(i)) {
                    if (this.a[i].getTrackType() != 1) {
                        z = false;
                        break;
                    } else if (trackSelectorResult.b[i].a != 0) {
                        z4 = true;
                    }
                }
                i++;
            }
            if (z4 && z) {
                z3 = true;
            }
            setOffloadSchedulingEnabled(z3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    private void maybeUpdatePlayingPeriod() throws p15 {
        boolean z;
        boolean z3 = false;
        while (shouldAdvancePlayingPeriod()) {
            if (z3) {
                maybeNotifyPlaybackInfoChanged();
            }
            this.W1 = false;
            l lVar = (l) r80.checkNotNull(this.h1.advancePlayingPeriod());
            if (this.x1.b.a.equals(lVar.h.a.a)) {
                q8a.b bVar = this.x1.b;
                if (bVar.b == -1) {
                    q8a.b bVar2 = lVar.h.a;
                    if (bVar2.b != -1 || bVar.e == bVar2.e) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            p4a p4aVar = lVar.h;
            q8a.b bVar3 = p4aVar.a;
            long j = p4aVar.b;
            this.x1 = handlePositionDiscontinuity(bVar3, j, p4aVar.c, j, !z, 0);
            resetPendingPauseAtEndOfPeriod();
            updatePlaybackPositions();
            if (areRenderersPrewarming() && lVar == this.h1.getPrewarmingPeriod()) {
                maybeHandlePrewarmingTransition();
            }
            if (this.x1.e == 3) {
                startRenderers();
            }
            allowRenderersToRenderStartOfStreams();
            z3 = true;
        }
    }

    private void maybeUpdatePreloadPeriods(boolean z) {
        if (this.T1.a == ij1.b) {
            return;
        }
        if (z || !this.x1.a.equals(this.U1)) {
            gcg gcgVar = this.x1.a;
            this.U1 = gcgVar;
            this.h1.invalidatePreloadPool(gcgVar);
        }
        maybeContinuePreloading();
    }

    private void maybeUpdatePrewarmingPeriod() throws p15 {
        l prewarmingPeriod;
        if (this.B1 || !this.p1 || this.W1 || areRenderersPrewarming() || (prewarmingPeriod = this.h1.getPrewarmingPeriod()) == null || prewarmingPeriod != this.h1.getReadingPeriod() || prewarmingPeriod.getNext() == null || !prewarmingPeriod.getNext().f) {
            return;
        }
        this.h1.advancePrewarmingPeriod();
        maybePrewarmRenderers();
    }

    private void maybeUpdateReadingPeriod() throws p15 {
        l readingPeriod = this.h1.getReadingPeriod();
        if (readingPeriod == null) {
            return;
        }
        int i = 0;
        if (readingPeriod.getNext() == null || this.B1) {
            if (readingPeriod.h.j || this.B1) {
                ojd[] ojdVarArr = this.a;
                int length = ojdVarArr.length;
                while (i < length) {
                    ojd ojdVar = ojdVarArr[i];
                    if (ojdVar.isReadingFromPeriod(readingPeriod) && ojdVar.hasReadPeriodToEnd(readingPeriod)) {
                        long j = readingPeriod.h.e;
                        ojdVar.setCurrentStreamFinal(readingPeriod, (j == ij1.b || j == Long.MIN_VALUE) ? -9223372036854775807L : readingPeriod.getRendererOffset() + readingPeriod.h.e);
                    }
                    i++;
                }
                return;
            }
            return;
        }
        if (hasReadingPeriodFinishedReading()) {
            if (areRenderersPrewarming() && this.h1.getPrewarmingPeriod() == this.h1.getReadingPeriod()) {
                return;
            }
            if (readingPeriod.getNext().f || this.M1 >= readingPeriod.getNext().getStartPositionRendererTime()) {
                ehg trackSelectorResult = readingPeriod.getTrackSelectorResult();
                l lVarAdvanceReadingPeriod = this.h1.advanceReadingPeriod();
                ehg trackSelectorResult2 = lVarAdvanceReadingPeriod.getTrackSelectorResult();
                gcg gcgVar = this.x1.a;
                updatePlaybackSpeedSettingsForNewPeriod(gcgVar, lVarAdvanceReadingPeriod.h.a, gcgVar, readingPeriod.h.a, ij1.b, false);
                if (lVarAdvanceReadingPeriod.f && ((this.p1 && this.V1 != ij1.b) || lVarAdvanceReadingPeriod.a.readDiscontinuity() != ij1.b)) {
                    this.V1 = ij1.b;
                    boolean z = this.p1 && !this.W1;
                    if (z) {
                        for (int i3 = 0; i3 < this.a.length; i3++) {
                            if (trackSelectorResult2.isRendererEnabled(i3) && this.a[i3].getTrackType() != -2 && !hfa.allSamplesAreSyncSamples(trackSelectorResult2.c[i3].getSelectedFormat().o, trackSelectorResult2.c[i3].getSelectedFormat().k) && !this.a[i3].isPrewarming()) {
                                z = false;
                                break;
                            }
                        }
                    }
                    if (!z) {
                        setAllNonPrewarmingRendererStreamsFinal(lVarAdvanceReadingPeriod.getStartPositionRendererTime());
                        if (lVarAdvanceReadingPeriod.isFullyBuffered()) {
                            return;
                        }
                        this.h1.removeAfter(lVarAdvanceReadingPeriod);
                        handleLoadingMediaPeriodChanged(false);
                        maybeContinueLoading();
                        return;
                    }
                }
                ojd[] ojdVarArr2 = this.a;
                int length2 = ojdVarArr2.length;
                while (i < length2) {
                    ojdVarArr2[i].maybeSetOldStreamToFinal(trackSelectorResult, trackSelectorResult2, lVarAdvanceReadingPeriod.getStartPositionRendererTime());
                    i++;
                }
            }
        }
    }

    private void maybeUpdateReadingRenderers() throws p15 {
        l readingPeriod = this.h1.getReadingPeriod();
        if (readingPeriod == null || this.h1.getPlayingPeriod() == readingPeriod || readingPeriod.i || !updateRenderersForTransition()) {
            return;
        }
        this.h1.getReadingPeriod().i = true;
    }

    private void mediaSourceListUpdateRequestedInternal() throws Throwable {
        handleMediaSourceListInfoRefreshed(this.i1.createTimeline(), true);
    }

    private void moveMediaItemsInternal(c cVar) throws Throwable {
        this.y1.incrementPendingOperationAcks(1);
        handleMediaSourceListInfoRefreshed(this.i1.moveMediaSourceRange(cVar.a, cVar.b, cVar.c, cVar.d), false);
    }

    private void notifyTrackSelectionDiscontinuity() {
        for (l playingPeriod = this.h1.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (l45 l45Var : playingPeriod.getTrackSelectorResult().c) {
                if (l45Var != null) {
                    l45Var.onDiscontinuity();
                }
            }
        }
    }

    private void notifyTrackSelectionPlayWhenReadyChanged(boolean z) {
        for (l playingPeriod = this.h1.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (l45 l45Var : playingPeriod.getTrackSelectorResult().c) {
                if (l45Var != null) {
                    l45Var.onPlayWhenReadyChanged(z);
                }
            }
        }
    }

    private void notifyTrackSelectionRebuffer() {
        for (l playingPeriod = this.h1.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (l45 l45Var : playingPeriod.getTrackSelectorResult().c) {
                if (l45Var != null) {
                    l45Var.onRebuffer();
                }
            }
        }
    }

    private void prepareInternal() throws p15 {
        this.y1.incrementPendingOperationAcks(1);
        resetInternal(false, false, false, true);
        this.f.onPrepared(this.l1);
        setState(this.x1.a.isEmpty() ? 4 : 2);
        updatePlayWhenReadyWithAudioFocus();
        this.i1.prepare(this.m.getTransferListener());
        this.C.sendEmptyMessage(2);
    }

    private void releaseInternal(zp2 zp2Var) {
        try {
            resetInternal(true, false, true, false);
            releaseRenderers();
            this.f.onReleased(this.l1);
            this.q1.release();
            this.d.release();
            setState(1);
        } finally {
            this.C.removeCallbacksAndMessages(null);
            this.F.releaseLooper();
            zp2Var.open();
        }
    }

    private void releaseRenderers() {
        for (int i = 0; i < this.a.length; i++) {
            this.b[i].clearListener();
            this.a[i].release();
        }
    }

    private void removeMediaItemsInternal(int i, int i3, use useVar) throws Throwable {
        this.y1.incrementPendingOperationAcks(1);
        handleMediaSourceListInfoRefreshed(this.i1.removeMediaSourceRange(i, i3, useVar), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void reselectTracksInternal() throws p15 {
        boolean z;
        float f3 = this.X.getPlaybackParameters().a;
        l playingPeriod = this.h1.getPlayingPeriod();
        l readingPeriod = this.h1.getReadingPeriod();
        int i = 1;
        ehg ehgVar = null;
        boolean z3 = true;
        while (playingPeriod != null && playingPeriod.f) {
            ihc ihcVar = this.x1;
            ehg ehgVarSelectTracks = playingPeriod.selectTracks(f3, ihcVar.a, ihcVar.l);
            if (playingPeriod == this.h1.getPlayingPeriod()) {
                ehgVar = ehgVarSelectTracks;
            }
            if (!ehgVarSelectTracks.isEquivalent(playingPeriod.getTrackSelectorResult())) {
                if (z3) {
                    l playingPeriod2 = this.h1.getPlayingPeriod();
                    boolean z4 = (this.h1.removeAfter(playingPeriod2) & i) != 0 ? i : false;
                    boolean[] zArr = new boolean[this.a.length];
                    long jApplyTrackSelection = playingPeriod2.applyTrackSelection((ehg) r80.checkNotNull(ehgVar), this.x1.s, z4, zArr);
                    ihc ihcVar2 = this.x1;
                    int i3 = (ihcVar2.e == 4 || jApplyTrackSelection == ihcVar2.s) ? 0 : i;
                    ihc ihcVar3 = this.x1;
                    this.x1 = handlePositionDiscontinuity(ihcVar3.b, jApplyTrackSelection, ihcVar3.c, ihcVar3.d, i3, 5);
                    if (i3 != 0) {
                        resetRendererPosition(jApplyTrackSelection);
                    }
                    disableAndResetPrewarmingRenderers();
                    boolean[] zArr2 = new boolean[this.a.length];
                    int i4 = 0;
                    while (true) {
                        ojd[] ojdVarArr = this.a;
                        if (i4 >= ojdVarArr.length) {
                            break;
                        }
                        int enabledRendererCount = ojdVarArr[i4].getEnabledRendererCount();
                        zArr2[i4] = this.a[i4].isRendererEnabled();
                        this.a[i4].maybeDisableOrResetPosition(playingPeriod2.c[i4], this.X, this.M1, zArr[i4]);
                        if (enabledRendererCount - this.a[i4].getEnabledRendererCount() > 0) {
                            maybeTriggerOnRendererReadyChanged(i4, false);
                        }
                        this.K1 -= enabledRendererCount - this.a[i4].getEnabledRendererCount();
                        i4++;
                    }
                    enableRenderers(zArr2, this.M1);
                    playingPeriod2.i = true;
                    z = true;
                } else {
                    this.h1.removeAfter(playingPeriod);
                    if (playingPeriod.f) {
                        long jMax = Math.max(playingPeriod.h.b, playingPeriod.toPeriodTime(this.M1));
                        if (this.p1 && areRenderersPrewarming() && this.h1.getPrewarmingPeriod() == playingPeriod) {
                            disableAndResetPrewarmingRenderers();
                        }
                        playingPeriod.applyTrackSelection(ehgVarSelectTracks, jMax, false);
                    }
                    z = true;
                }
                handleLoadingMediaPeriodChanged(z);
                if (this.x1.e != 4) {
                    maybeContinueLoading();
                    updatePlaybackPositions();
                    this.C.sendEmptyMessage(2);
                    return;
                }
                return;
            }
            int i5 = i;
            if (playingPeriod == readingPeriod) {
                z3 = false;
            }
            playingPeriod = playingPeriod.getNext();
            i = i5;
        }
    }

    private void reselectTracksInternalAndSeek() throws p15 {
        reselectTracksInternal();
        seekToCurrentPosition(true);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0097 A[PHI: r2 r6 r8
      0x0097: PHI (r2v2 q8a$b) = (r2v1 q8a$b), (r2v11 q8a$b) binds: [B:25:0x006c, B:27:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r6v3 long) = (r6v2 long), (r6v10 long) binds: [B:25:0x006c, B:27:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r8v2 long) = (r8v1 long), (r8v5 long) binds: [B:25:0x006c, B:27:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00df A[PHI: r0
      0x00df: PHI (r0v11 gcg) = (r0v10 gcg), (r0v10 gcg), (r0v16 gcg), (r0v16 gcg) binds: [B:31:0x00a4, B:33:0x00a8, B:35:0x00b9, B:37:0x00d0] A[DONT_GENERATE, DONT_INLINE]] */
    private void resetInternal(boolean z, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        gcg gcgVar;
        q8a.b bVar;
        this.C.removeMessages(2);
        this.v1 = false;
        this.w1 = null;
        this.Q1 = null;
        updateRebufferingState(false, true);
        this.X.stop();
        this.M1 = 1000000000000L;
        try {
            disableRenderers();
        } catch (RuntimeException | p15 e3) {
            q49.e(Y1, "Disable failed.", e3);
        }
        if (z) {
            for (ojd ojdVar : this.a) {
                try {
                    ojdVar.reset();
                } catch (RuntimeException e4) {
                    q49.e(Y1, "Reset failed.", e4);
                }
            }
        }
        this.K1 = 0;
        ihc ihcVar = this.x1;
        q8a.b bVar2 = ihcVar.b;
        long jLongValue = ihcVar.s;
        long j = (this.x1.b.isAd() || isUsingPlaceholderPeriod(this.x1, this.M)) ? this.x1.c : this.x1.s;
        if (z3) {
            this.L1 = null;
            Pair<q8a.b, Long> placeholderFirstMediaPeriodPositionUs = getPlaceholderFirstMediaPeriodPositionUs(this.x1.a);
            bVar2 = (q8a.b) placeholderFirstMediaPeriodPositionUs.first;
            jLongValue = ((Long) placeholderFirstMediaPeriodPositionUs.second).longValue();
            boolean zEquals = bVar2.equals(this.x1.b);
            j = ij1.b;
            z6 = zEquals ? false : true;
        }
        long j3 = jLongValue;
        long j4 = j;
        this.h1.clear();
        this.E1 = false;
        gcg gcgVarCopyWithPlaceholderTimeline = this.x1.a;
        if (z4 && (gcgVarCopyWithPlaceholderTimeline instanceof ijc)) {
            gcgVarCopyWithPlaceholderTimeline = ((ijc) gcgVarCopyWithPlaceholderTimeline).copyWithPlaceholderTimeline(this.i1.getShuffleOrder());
            if (bVar2.b != -1) {
                gcgVarCopyWithPlaceholderTimeline.getPeriodByUid(bVar2.a, this.M);
                if (gcgVarCopyWithPlaceholderTimeline.getWindow(this.M.c, this.L).isLive()) {
                    gcgVar = gcgVarCopyWithPlaceholderTimeline;
                    bVar = new q8a.b(bVar2.a, bVar2.d);
                } else {
                    gcgVar = gcgVarCopyWithPlaceholderTimeline;
                    bVar = bVar2;
                }
            } else {
                gcgVar = gcgVarCopyWithPlaceholderTimeline;
                bVar = bVar2;
            }
        } else {
            gcgVar = gcgVarCopyWithPlaceholderTimeline;
            bVar = bVar2;
        }
        ihc ihcVar2 = this.x1;
        int i = ihcVar2.e;
        p15 p15Var = z5 ? null : ihcVar2.f;
        pgg pggVar = z6 ? pgg.e : ihcVar2.h;
        ehg ehgVar = z6 ? this.e : ihcVar2.i;
        List listOf = z6 ? qk7.of() : ihcVar2.j;
        ihc ihcVar3 = this.x1;
        this.x1 = new ihc(gcgVar, bVar, j4, j3, i, p15Var, false, pggVar, ehgVar, listOf, bVar, ihcVar3.l, ihcVar3.m, ihcVar3.n, ihcVar3.o, j3, 0L, j3, 0L, false);
        if (z4) {
            this.h1.releasePreloadPool();
            this.i1.release();
        }
    }

    private void resetPendingPauseAtEndOfPeriod() {
        l playingPeriod = this.h1.getPlayingPeriod();
        this.B1 = playingPeriod != null && playingPeriod.h.i && this.A1;
    }

    private void resetRendererPosition(long j) throws p15 {
        l playingPeriod = this.h1.getPlayingPeriod();
        long rendererTime = playingPeriod == null ? j + 1000000000000L : playingPeriod.toRendererTime(j);
        this.M1 = rendererTime;
        this.X.resetPosition(rendererTime);
        for (ojd ojdVar : this.a) {
            ojdVar.resetPosition(playingPeriod, this.M1);
        }
        notifyTrackSelectionDiscontinuity();
    }

    private static void resolvePendingMessageEndOfStreamPosition(gcg gcgVar, d dVar, gcg.d dVar2, gcg.b bVar) {
        int i = gcgVar.getWindow(gcgVar.getPeriodByUid(dVar.d, bVar).c, dVar2).o;
        Object obj = gcgVar.getPeriod(i, bVar, true).b;
        long j = bVar.d;
        dVar.setResolvedPosition(i, j != ij1.b ? j - 1 : Long.MAX_VALUE, obj);
    }

    private static boolean resolvePendingMessagePosition(d dVar, gcg gcgVar, gcg gcgVar2, int i, boolean z, gcg.d dVar2, gcg.b bVar) {
        Object obj = dVar.d;
        if (obj == null) {
            Pair<Object, Long> pairResolveSeekPositionUs = resolveSeekPositionUs(gcgVar, new h(dVar.a.getTimeline(), dVar.a.getMediaItemIndex(), dVar.a.getPositionMs() == Long.MIN_VALUE ? ij1.b : x8h.msToUs(dVar.a.getPositionMs())), false, i, z, dVar2, bVar);
            if (pairResolveSeekPositionUs == null) {
                return false;
            }
            dVar.setResolvedPosition(gcgVar.getIndexOfPeriod(pairResolveSeekPositionUs.first), ((Long) pairResolveSeekPositionUs.second).longValue(), pairResolveSeekPositionUs.first);
            if (dVar.a.getPositionMs() == Long.MIN_VALUE) {
                resolvePendingMessageEndOfStreamPosition(gcgVar, dVar, dVar2, bVar);
            }
            return true;
        }
        int indexOfPeriod = gcgVar.getIndexOfPeriod(obj);
        if (indexOfPeriod == -1) {
            return false;
        }
        if (dVar.a.getPositionMs() == Long.MIN_VALUE) {
            resolvePendingMessageEndOfStreamPosition(gcgVar, dVar, dVar2, bVar);
            return true;
        }
        dVar.b = indexOfPeriod;
        gcgVar2.getPeriodByUid(dVar.d, bVar);
        if (bVar.f && gcgVar2.getWindow(bVar.c, dVar2).n == gcgVar2.getIndexOfPeriod(dVar.d)) {
            Pair<Object, Long> periodPositionUs = gcgVar.getPeriodPositionUs(dVar2, bVar, gcgVar.getPeriodByUid(dVar.d, bVar).c, dVar.c + bVar.getPositionInWindowUs());
            dVar.setResolvedPosition(gcgVar.getIndexOfPeriod(periodPositionUs.first), ((Long) periodPositionUs.second).longValue(), periodPositionUs.first);
        }
        return true;
    }

    private void resolvePendingMessagePositions(gcg gcgVar, gcg gcgVar2) {
        if (gcgVar.isEmpty() && gcgVar2.isEmpty()) {
            return;
        }
        for (int size = this.Y.size() - 1; size >= 0; size--) {
            if (!resolvePendingMessagePosition(this.Y.get(size), gcgVar, gcgVar2, this.F1, this.G1, this.L, this.M)) {
                this.Y.get(size).a.markAsProcessed(false);
                this.Y.remove(size);
            }
        }
        Collections.sort(this.Y);
    }

    private static g resolvePositionForPlaylistChange(gcg gcgVar, ihc ihcVar, @l1b h hVar, m mVar, int i, boolean z, gcg.d dVar, gcg.b bVar) {
        int i3;
        long jConstrainValue;
        boolean z3;
        boolean z4;
        boolean z5;
        int firstWindowIndex;
        boolean z6;
        long j;
        int i4;
        int firstWindowIndex2;
        boolean z7;
        boolean z8;
        boolean z9;
        if (gcgVar.isEmpty()) {
            return new g(ihc.getDummyPeriodForEmptyTimeline(), 0L, ij1.b, false, true, false);
        }
        q8a.b bVar2 = ihcVar.b;
        Object obj = bVar2.a;
        boolean zIsUsingPlaceholderPeriod = isUsingPlaceholderPeriod(ihcVar, bVar);
        long j3 = (ihcVar.b.isAd() || zIsUsingPlaceholderPeriod) ? ihcVar.c : ihcVar.s;
        boolean z10 = false;
        int i5 = -1;
        if (hVar != null) {
            Pair<Object, Long> pairResolveSeekPositionUs = resolveSeekPositionUs(gcgVar, hVar, true, i, z, dVar, bVar);
            if (pairResolveSeekPositionUs == null) {
                firstWindowIndex2 = gcgVar.getFirstWindowIndex(z);
                jConstrainValue = j3;
                z7 = false;
                z8 = false;
                z9 = true;
            } else {
                if (hVar.c == ij1.b) {
                    firstWindowIndex2 = gcgVar.getPeriodByUid(pairResolveSeekPositionUs.first, bVar).c;
                    jConstrainValue = j3;
                    z7 = false;
                } else {
                    obj = pairResolveSeekPositionUs.first;
                    jConstrainValue = ((Long) pairResolveSeekPositionUs.second).longValue();
                    firstWindowIndex2 = -1;
                    z7 = true;
                }
                z8 = ihcVar.e == 4;
                z9 = false;
            }
            z5 = z7;
            z3 = z8;
            z4 = z9;
            i5 = -1;
            i3 = firstWindowIndex2;
        } else {
            if (ihcVar.a.isEmpty()) {
                firstWindowIndex = gcgVar.getFirstWindowIndex(z);
            } else if (gcgVar.getIndexOfPeriod(obj) == -1) {
                int i6 = i(dVar, bVar, i, z, obj, ihcVar.a, gcgVar);
                if (i6 == -1) {
                    i6 = gcgVar.getFirstWindowIndex(z);
                    z6 = true;
                } else {
                    z6 = false;
                }
                i3 = i6;
                z4 = z6;
                i5 = -1;
                jConstrainValue = j3;
                z3 = false;
                z5 = false;
            } else if (j3 == ij1.b) {
                firstWindowIndex = gcgVar.getPeriodByUid(obj, bVar).c;
            } else if (zIsUsingPlaceholderPeriod) {
                ihcVar.a.getPeriodByUid(bVar2.a, bVar);
                if (ihcVar.a.getWindow(bVar.c, dVar).n == ihcVar.a.getIndexOfPeriod(bVar2.a)) {
                    Pair<Object, Long> periodPositionUs = gcgVar.getPeriodPositionUs(dVar, bVar, gcgVar.getPeriodByUid(obj, bVar).c, j3 + bVar.getPositionInWindowUs());
                    obj = periodPositionUs.first;
                    jConstrainValue = ((Long) periodPositionUs.second).longValue();
                } else {
                    jConstrainValue = gcgVar.getPeriodByUid(obj, bVar).d != ij1.b ? x8h.constrainValue(j3, 0L, bVar.d - 1) : j3;
                }
                i3 = i5;
                z3 = false;
                z4 = false;
                z5 = true;
            } else {
                i5 = -1;
                i3 = -1;
                jConstrainValue = j3;
                z3 = false;
                z4 = false;
                z5 = false;
            }
            i3 = firstWindowIndex;
            i5 = -1;
            jConstrainValue = j3;
            z3 = false;
            z4 = false;
            z5 = false;
        }
        if (i3 != i5) {
            Pair<Object, Long> periodPositionUs2 = gcgVar.getPeriodPositionUs(dVar, bVar, i3, ij1.b);
            obj = periodPositionUs2.first;
            jConstrainValue = ((Long) periodPositionUs2.second).longValue();
            j = -9223372036854775807L;
        } else {
            j = jConstrainValue;
        }
        q8a.b bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange = mVar.resolveMediaPeriodIdForAdsAfterPeriodPositionChange(gcgVar, obj, jConstrainValue);
        int i7 = bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.e;
        boolean z11 = i7 == i5 || ((i4 = bVar2.e) != i5 && i7 >= i4);
        if (bVar2.a.equals(obj) && !bVar2.isAd() && !bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.isAd() && z11) {
            z10 = true;
        }
        boolean zIsIgnorableServerSideAdInsertionPeriodChange = isIgnorableServerSideAdInsertionPeriodChange(zIsUsingPlaceholderPeriod, bVar2, j3, bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange, gcgVar.getPeriodByUid(obj, bVar), j);
        if (z10 || zIsIgnorableServerSideAdInsertionPeriodChange) {
            bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange = bVar2;
        }
        if (bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.isAd()) {
            if (bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.equals(bVar2)) {
                jConstrainValue = ihcVar.s;
            } else {
                gcgVar.getPeriodByUid(bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.a, bVar);
                jConstrainValue = bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.c == bVar.getFirstAdIndexToPlay(bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.b) ? bVar.getAdResumePositionUs() : 0L;
            }
        }
        return new g(bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange, jConstrainValue, j, z3, z4, z5);
    }

    @l1b
    private static Pair<Object, Long> resolveSeekPositionUs(gcg gcgVar, h hVar, boolean z, int i, boolean z3, gcg.d dVar, gcg.b bVar) {
        int i3;
        gcg gcgVar2 = hVar.a;
        if (gcgVar.isEmpty()) {
            return null;
        }
        gcg gcgVar3 = gcgVar2.isEmpty() ? gcgVar : gcgVar2;
        try {
            Pair<Object, Long> periodPositionUs = gcgVar3.getPeriodPositionUs(dVar, bVar, hVar.b, hVar.c);
            if (gcgVar.equals(gcgVar3)) {
                return periodPositionUs;
            }
            if (gcgVar.getIndexOfPeriod(periodPositionUs.first) != -1) {
                return (gcgVar3.getPeriodByUid(periodPositionUs.first, bVar).f && gcgVar3.getWindow(bVar.c, dVar).n == gcgVar3.getIndexOfPeriod(periodPositionUs.first)) ? gcgVar.getPeriodPositionUs(dVar, bVar, gcgVar.getPeriodByUid(periodPositionUs.first, bVar).c, hVar.c) : periodPositionUs;
            }
            if (z && (i3 = i(dVar, bVar, i, z3, periodPositionUs.first, gcgVar3, gcgVar)) != -1) {
                return gcgVar.getPeriodPositionUs(dVar, bVar, i3, ij1.b);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    private void scheduleNextWork(long j) {
        this.C.sendEmptyMessageAtTime(2, j + (isDynamicSchedulingEnabled() ? getDynamicSchedulingWakeUpIntervalMs() : getStaticSchedulingWakeUpIntervalMs()));
    }

    private void seekToCurrentPosition(boolean z) throws p15 {
        q8a.b bVar = this.h1.getPlayingPeriod().h.a;
        long jSeekToPeriodPosition = seekToPeriodPosition(bVar, this.x1.s, true, false);
        if (jSeekToPeriodPosition != this.x1.s) {
            ihc ihcVar = this.x1;
            this.x1 = handlePositionDiscontinuity(bVar, jSeekToPeriodPosition, ihcVar.c, ihcVar.d, z, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b5 A[Catch: all -> 0x00b8, TryCatch #0 {all -> 0x00b8, blocks: (B:26:0x00ab, B:28:0x00b5, B:33:0x00bf, B:35:0x00c5, B:36:0x00c8, B:38:0x00ce, B:40:0x00d8, B:42:0x00e0, B:46:0x00e8, B:48:0x00f8, B:50:0x0108, B:54:0x0112, B:58:0x0124, B:62:0x0131), top: B:76:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bf A[Catch: all -> 0x00b8, TryCatch #0 {all -> 0x00b8, blocks: (B:26:0x00ab, B:28:0x00b5, B:33:0x00bf, B:35:0x00c5, B:36:0x00c8, B:38:0x00ce, B:40:0x00d8, B:42:0x00e0, B:46:0x00e8, B:48:0x00f8, B:50:0x0108, B:54:0x0112, B:58:0x0124, B:62:0x0131), top: B:76:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c5 A[Catch: all -> 0x00b8, TryCatch #0 {all -> 0x00b8, blocks: (B:26:0x00ab, B:28:0x00b5, B:33:0x00bf, B:35:0x00c5, B:36:0x00c8, B:38:0x00ce, B:40:0x00d8, B:42:0x00e0, B:46:0x00e8, B:48:0x00f8, B:50:0x0108, B:54:0x0112, B:58:0x0124, B:62:0x0131), top: B:76:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ce A[Catch: all -> 0x00b8, TryCatch #0 {all -> 0x00b8, blocks: (B:26:0x00ab, B:28:0x00b5, B:33:0x00bf, B:35:0x00c5, B:36:0x00c8, B:38:0x00ce, B:40:0x00d8, B:42:0x00e0, B:46:0x00e8, B:48:0x00f8, B:50:0x0108, B:54:0x0112, B:58:0x0124, B:62:0x0131), top: B:76:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d8 A[Catch: all -> 0x00b8, TryCatch #0 {all -> 0x00b8, blocks: (B:26:0x00ab, B:28:0x00b5, B:33:0x00bf, B:35:0x00c5, B:36:0x00c8, B:38:0x00ce, B:40:0x00d8, B:42:0x00e0, B:46:0x00e8, B:48:0x00f8, B:50:0x0108, B:54:0x0112, B:58:0x0124, B:62:0x0131), top: B:76:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:57:0x0123  */
    /* JADX WARN: Code duplicated, block: B:60:0x012e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0130  */
    /* JADX WARN: Code duplicated, block: B:65:0x0139  */
    /* JADX WARN: Code duplicated, block: B:66:0x013b  */
    private void seekToInternal(h hVar, boolean z) throws Throwable {
        long jLongValue;
        long j;
        boolean z3;
        q8a.b bVar;
        long adResumePositionUs;
        long j3;
        long j4;
        long adjustedSeekPositionUs;
        boolean z4;
        long jSeekToPeriodPosition;
        boolean z5;
        long j5;
        l playingPeriod;
        ihc ihcVar;
        int i;
        this.y1.incrementPendingOperationAcks(z ? 1 : 0);
        if (this.v1) {
            this.w1 = hVar;
            return;
        }
        Pair<Object, Long> pairResolveSeekPositionUs = resolveSeekPositionUs(this.x1.a, hVar, true, this.F1, this.G1, this.L, this.M);
        try {
            if (pairResolveSeekPositionUs != null) {
                Object obj = pairResolveSeekPositionUs.first;
                jLongValue = ((Long) pairResolveSeekPositionUs.second).longValue();
                long j6 = hVar.c == ij1.b ? -9223372036854775807L : jLongValue;
                q8a.b bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange = this.h1.resolveMediaPeriodIdForAdsAfterPeriodPositionChange(this.x1.a, obj, jLongValue);
                if (bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.isAd()) {
                    this.x1.a.getPeriodByUid(bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.a, this.M);
                    adResumePositionUs = this.M.getFirstAdIndexToPlay(bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.b) == bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.c ? this.M.getAdResumePositionUs() : 0L;
                    j3 = j6;
                    z3 = true;
                    bVar = bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange;
                } else {
                    j = j6;
                    z3 = hVar.c == ij1.b;
                    bVar = bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange;
                }
                if (this.x1.a.isEmpty()) {
                    if (pairResolveSeekPositionUs == null) {
                        if (this.x1.e != 1) {
                            setState(4);
                        }
                        resetInternal(false, true, false, true);
                    } else {
                        if (bVar.equals(this.x1.b)) {
                            playingPeriod = this.h1.getPlayingPeriod();
                            if (playingPeriod == null && playingPeriod.f && adResumePositionUs != 0) {
                                adjustedSeekPositionUs = playingPeriod.a.getAdjustedSeekPositionUs(adResumePositionUs, getSeekParameters(this.L.m));
                            } else {
                                adjustedSeekPositionUs = adResumePositionUs;
                            }
                            if (x8h.usToMs(adjustedSeekPositionUs) == x8h.usToMs(this.x1.s) && ((i = (ihcVar = this.x1).e) == 2 || i == 3)) {
                                long j7 = ihcVar.s;
                                this.x1 = handlePositionDiscontinuity(bVar, j7, j3, j7, z3, 2);
                                return;
                            }
                        } else {
                            adjustedSeekPositionUs = adResumePositionUs;
                        }
                        this.v1 = this.u1;
                        if (this.x1.e == 4) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        jSeekToPeriodPosition = seekToPeriodPosition(bVar, adjustedSeekPositionUs, z4);
                        if (adResumePositionUs != jSeekToPeriodPosition) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        z3 |= z5;
                        try {
                            ihc ihcVar2 = this.x1;
                            gcg gcgVar = ihcVar2.a;
                            updatePlaybackSpeedSettingsForNewPeriod(gcgVar, bVar, gcgVar, ihcVar2.b, j3, true);
                            j5 = jSeekToPeriodPosition;
                        } catch (Throwable th) {
                            th = th;
                            j4 = jSeekToPeriodPosition;
                            this.x1 = handlePositionDiscontinuity(bVar, j4, j3, j4, z3, 2);
                            throw th;
                        }
                    }
                    this.x1 = handlePositionDiscontinuity(bVar, j5, j3, j5, z3, 2);
                    return;
                }
                this.L1 = hVar;
                j5 = adResumePositionUs;
                this.x1 = handlePositionDiscontinuity(bVar, j5, j3, j5, z3, 2);
                return;
            }
            Pair<q8a.b, Long> placeholderFirstMediaPeriodPositionUs = getPlaceholderFirstMediaPeriodPositionUs(this.x1.a);
            bVar = (q8a.b) placeholderFirstMediaPeriodPositionUs.first;
            jLongValue = ((Long) placeholderFirstMediaPeriodPositionUs.second).longValue();
            z3 = !this.x1.a.isEmpty();
            j = -9223372036854775807L;
            if (this.x1.a.isEmpty()) {
                if (pairResolveSeekPositionUs == null) {
                    if (this.x1.e != 1) {
                        setState(4);
                    }
                    resetInternal(false, true, false, true);
                } else {
                    if (bVar.equals(this.x1.b)) {
                        playingPeriod = this.h1.getPlayingPeriod();
                        if (playingPeriod == null) {
                            adjustedSeekPositionUs = adResumePositionUs;
                        } else {
                            adjustedSeekPositionUs = adResumePositionUs;
                        }
                        if (x8h.usToMs(adjustedSeekPositionUs) == x8h.usToMs(this.x1.s)) {
                            long j8 = ihcVar.s;
                            this.x1 = handlePositionDiscontinuity(bVar, j8, j3, j8, z3, 2);
                            return;
                        }
                    } else {
                        adjustedSeekPositionUs = adResumePositionUs;
                    }
                    this.v1 = this.u1;
                    if (this.x1.e == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    jSeekToPeriodPosition = seekToPeriodPosition(bVar, adjustedSeekPositionUs, z4);
                    if (adResumePositionUs != jSeekToPeriodPosition) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z3 |= z5;
                    ihc ihcVar3 = this.x1;
                    gcg gcgVar2 = ihcVar3.a;
                    updatePlaybackSpeedSettingsForNewPeriod(gcgVar2, bVar, gcgVar2, ihcVar3.b, j3, true);
                    j5 = jSeekToPeriodPosition;
                }
                this.x1 = handlePositionDiscontinuity(bVar, j5, j3, j5, z3, 2);
                return;
            }
            this.L1 = hVar;
            j5 = adResumePositionUs;
            this.x1 = handlePositionDiscontinuity(bVar, j5, j3, j5, z3, 2);
            return;
        } catch (Throwable th2) {
            th = th2;
            j4 = adResumePositionUs;
        }
        adResumePositionUs = jLongValue;
        j3 = j;
    }

    private long seekToPeriodPosition(q8a.b bVar, long j, boolean z) throws p15 {
        return seekToPeriodPosition(bVar, j, this.h1.getPlayingPeriod() != this.h1.getReadingPeriod(), z);
    }

    private void sendMessageInternal(p pVar) throws p15 {
        if (pVar.getPositionMs() == ij1.b) {
            sendMessageToTarget(pVar);
            return;
        }
        if (this.x1.a.isEmpty()) {
            this.Y.add(new d(pVar));
            return;
        }
        d dVar = new d(pVar);
        gcg gcgVar = this.x1.a;
        if (!resolvePendingMessagePosition(dVar, gcgVar, gcgVar, this.F1, this.G1, this.L, this.M)) {
            pVar.markAsProcessed(false);
        } else {
            this.Y.add(dVar);
            Collections.sort(this.Y);
        }
    }

    private void sendMessageToTarget(p pVar) throws p15 {
        if (pVar.getLooper() != this.H) {
            this.C.obtainMessage(15, pVar).sendToTarget();
            return;
        }
        deliverMessage(pVar);
        int i = this.x1.e;
        if (i == 3 || i == 2) {
            this.C.sendEmptyMessage(2);
        }
    }

    private void sendMessageToTargetThread(final p pVar) {
        Looper looper = pVar.getLooper();
        if (looper.getThread().isAlive()) {
            this.Z.createHandler(looper, null).post(new Runnable() { // from class: h45
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$sendMessageToTargetThread$2(pVar);
                }
            });
        } else {
            q49.w("TAG", "Trying to send message on a dead thread.");
            pVar.markAsProcessed(false);
        }
    }

    private void setAllNonPrewarmingRendererStreamsFinal(long j) {
        for (ojd ojdVar : this.a) {
            ojdVar.setAllNonPrewarmingRendererStreamsFinal(j);
        }
    }

    private void setAudioAttributesInternal(dc0 dc0Var, boolean z) throws p15 {
        this.d.setAudioAttributes(dc0Var);
        androidx.media3.exoplayer.b bVar = this.q1;
        if (!z) {
            dc0Var = null;
        }
        bVar.setAudioAttributes(dc0Var);
        updatePlayWhenReadyWithAudioFocus();
    }

    private void setForegroundModeInternal(boolean z, @l1b zp2 zp2Var) {
        if (this.H1 != z) {
            this.H1 = z;
            if (!z) {
                for (ojd ojdVar : this.a) {
                    ojdVar.reset();
                }
            }
        }
        if (zp2Var != null) {
            zp2Var.open();
        }
    }

    private void setMediaClockPlaybackParameters(khc khcVar) {
        this.C.removeMessages(16);
        this.X.setPlaybackParameters(khcVar);
    }

    private void setMediaItemsInternal(b bVar) throws Throwable {
        this.y1.incrementPendingOperationAcks(1);
        if (bVar.c != -1) {
            this.L1 = new h(new ijc(bVar.a, bVar.b), bVar.c, bVar.d);
        }
        handleMediaSourceListInfoRefreshed(this.i1.setMediaSources(bVar.a, bVar.b), false);
    }

    private void setOffloadSchedulingEnabled(boolean z) {
        if (z == this.J1) {
            return;
        }
        this.J1 = z;
        if (z || !this.x1.p) {
            return;
        }
        this.C.sendEmptyMessage(2);
    }

    private void setPauseAtEndOfWindowInternal(boolean z) throws p15 {
        this.A1 = z;
        resetPendingPauseAtEndOfPeriod();
        if (!this.B1 || this.h1.getReadingPeriod() == this.h1.getPlayingPeriod()) {
            return;
        }
        seekToCurrentPosition(true);
        handleLoadingMediaPeriodChanged(false);
    }

    private void setPlayWhenReadyInternal(boolean z, int i, boolean z3, int i3) throws p15 {
        this.y1.incrementPendingOperationAcks(z3 ? 1 : 0);
        updatePlayWhenReadyWithAudioFocus(z, i, i3);
    }

    private void setPlaybackParametersInternal(khc khcVar) throws p15 {
        setMediaClockPlaybackParameters(khcVar);
        handlePlaybackParameters(this.X.getPlaybackParameters(), true);
    }

    private void setPreloadConfigurationInternal(ExoPlayer.c cVar) {
        this.T1 = cVar;
        this.h1.updatePreloadConfiguration(this.x1.a, cVar);
    }

    private void setRepeatModeInternal(int i) throws p15 {
        this.F1 = i;
        int iUpdateRepeatMode = this.h1.updateRepeatMode(this.x1.a, i);
        if ((iUpdateRepeatMode & 1) != 0) {
            seekToCurrentPosition(true);
        } else if ((iUpdateRepeatMode & 2) != 0) {
            disableAndResetPrewarmingRenderers();
        }
        handleLoadingMediaPeriodChanged(false);
    }

    private void setScrubbingModeEnabledInternal(boolean z) throws Throwable {
        if (!z) {
            this.v1 = false;
            this.C.removeMessages(37);
            h hVar = this.w1;
            if (hVar != null) {
                seekToInternal(hVar, false);
                this.w1 = null;
            }
        }
        this.u1 = z;
        applyScrubbingModeParameters();
    }

    private void setScrubbingModeParametersInternal(o9e o9eVar) throws p15 {
        this.s1 = o9eVar;
        applyScrubbingModeParameters();
    }

    private void setSeekParametersInternal(mbe mbeVar) {
        this.r1 = mbeVar;
    }

    private void setShuffleModeEnabledInternal(boolean z) throws p15 {
        this.G1 = z;
        int iUpdateShuffleModeEnabled = this.h1.updateShuffleModeEnabled(this.x1.a, z);
        if ((iUpdateShuffleModeEnabled & 1) != 0) {
            seekToCurrentPosition(true);
        } else if ((iUpdateShuffleModeEnabled & 2) != 0) {
            disableAndResetPrewarmingRenderers();
        }
        handleLoadingMediaPeriodChanged(false);
    }

    private void setShuffleOrderInternal(use useVar) throws Throwable {
        this.y1.incrementPendingOperationAcks(1);
        handleMediaSourceListInfoRefreshed(this.i1.setShuffleOrder(useVar), false);
    }

    private void setState(int i) {
        ihc ihcVar = this.x1;
        if (ihcVar.e != i) {
            if (i != 2) {
                this.S1 = ij1.b;
            }
            if (i != 3 && ihcVar.p) {
                this.x1 = ihcVar.copyWithSleepingForOffload(false);
            }
            this.x1 = this.x1.copyWithPlaybackState(i);
        }
    }

    private void setVideoFrameMetadataListenerInternal(neh nehVar) throws p15 {
        for (ojd ojdVar : this.a) {
            ojdVar.setVideoFrameMetadataListener(nehVar);
        }
    }

    private void setVideoOutputInternal(@l1b Object obj, @l1b zp2 zp2Var) throws p15 {
        for (ojd ojdVar : this.a) {
            ojdVar.setVideoOutput(obj);
        }
        int i = this.x1.e;
        if (i == 3 || i == 2) {
            this.C.sendEmptyMessage(2);
        }
        if (zp2Var != null) {
            zp2Var.open();
        }
    }

    private void setVolumeInternal(float f3) throws p15 {
        this.X1 = f3;
        float volumeMultiplier = f3 * this.q1.getVolumeMultiplier();
        for (ojd ojdVar : this.a) {
            ojdVar.setVolume(volumeMultiplier);
        }
    }

    private boolean shouldAdvancePlayingPeriod() {
        l playingPeriod;
        l next;
        return shouldPlayWhenReady() && !this.B1 && (playingPeriod = this.h1.getPlayingPeriod()) != null && (next = playingPeriod.getNext()) != null && this.M1 >= next.getStartPositionRendererTime() && next.i;
    }

    private boolean shouldContinueLoading() {
        if (!isLoadingPossible(this.h1.getLoadingPeriod())) {
            return false;
        }
        l loadingPeriod = this.h1.getLoadingPeriod();
        long totalBufferedDurationUs = getTotalBufferedDurationUs(loadingPeriod.getNextLoadPositionUs());
        j.a aVar = new j.a(this.l1, this.x1.a, loadingPeriod.h.a, loadingPeriod == this.h1.getPlayingPeriod() ? loadingPeriod.toPeriodTime(this.M1) : loadingPeriod.toPeriodTime(this.M1) - loadingPeriod.h.b, totalBufferedDurationUs, this.X.getPlaybackParameters().a, this.x1.l, this.C1, shouldUseLivePlaybackSpeedControl(this.x1.a, loadingPeriod.h.a) ? this.j1.getTargetLiveOffsetUs() : ij1.b, this.D1);
        boolean zShouldContinueLoading = this.f.shouldContinueLoading(aVar);
        l playingPeriod = this.h1.getPlayingPeriod();
        if (zShouldContinueLoading || !playingPeriod.f || totalBufferedDurationUs >= N2) {
            return zShouldContinueLoading;
        }
        if (this.N <= 0 && !this.Q) {
            return zShouldContinueLoading;
        }
        playingPeriod.a.discardBuffer(this.x1.s, false);
        return this.f.shouldContinueLoading(aVar);
    }

    private boolean shouldPlayWhenReady() {
        ihc ihcVar = this.x1;
        return ihcVar.l && ihcVar.n == 0;
    }

    private boolean shouldTransitionToReadyState(boolean z) {
        if (this.K1 == 0) {
            return isTimelineReady();
        }
        boolean z3 = false;
        if (!z) {
            return false;
        }
        if (!this.x1.g) {
            return true;
        }
        l playingPeriod = this.h1.getPlayingPeriod();
        long targetLiveOffsetUs = shouldUseLivePlaybackSpeedControl(this.x1.a, playingPeriod.h.a) ? this.j1.getTargetLiveOffsetUs() : ij1.b;
        l loadingPeriod = this.h1.getLoadingPeriod();
        boolean z4 = loadingPeriod.isFullyBuffered() && loadingPeriod.h.j;
        if (loadingPeriod.h.a.isAd() && !loadingPeriod.f) {
            z3 = true;
        }
        if (z4 || z3) {
            return true;
        }
        return this.f.shouldStartPlayback(new j.a(this.l1, this.x1.a, playingPeriod.h.a, playingPeriod.toPeriodTime(this.M1), getTotalBufferedDurationUs(loadingPeriod.getBufferedPositionUs()), this.X.getPlaybackParameters().a, this.x1.l, this.C1, targetLiveOffsetUs, this.D1));
    }

    private boolean shouldUseLivePlaybackSpeedControl(gcg gcgVar, q8a.b bVar) {
        if (bVar.isAd() || gcgVar.isEmpty()) {
            return false;
        }
        gcgVar.getWindow(gcgVar.getPeriodByUid(bVar.a, this.M).c, this.L);
        if (!this.L.isLive()) {
            return false;
        }
        gcg.d dVar = this.L;
        return dVar.i && dVar.f != ij1.b;
    }

    private void startRenderers() throws p15 {
        l playingPeriod = this.h1.getPlayingPeriod();
        if (playingPeriod == null) {
            return;
        }
        ehg trackSelectorResult = playingPeriod.getTrackSelectorResult();
        for (int i = 0; i < this.a.length; i++) {
            if (trackSelectorResult.isRendererEnabled(i)) {
                this.a[i].start();
            }
        }
    }

    private void stopInternal(boolean z, boolean z3) {
        resetInternal(z || !this.H1, false, true, false);
        this.y1.incrementPendingOperationAcks(z3 ? 1 : 0);
        this.f.onStopped(this.l1);
        this.q1.updateAudioFocus(this.x1.l, 1);
        setState(1);
    }

    private void stopRenderers() throws p15 {
        this.X.stop();
        for (ojd ojdVar : this.a) {
            ojdVar.stop();
        }
    }

    private void updateIsLoading() {
        l loadingPeriod = this.h1.getLoadingPeriod();
        boolean z = this.E1 || (loadingPeriod != null && loadingPeriod.a.isLoading());
        ihc ihcVar = this.x1;
        if (z != ihcVar.g) {
            this.x1 = ihcVar.copyWithIsLoading(z);
        }
    }

    private void updateLoadControlTrackSelection(q8a.b bVar, pgg pggVar, ehg ehgVar) {
        l lVar = (l) r80.checkNotNull(this.h1.getLoadingPeriod());
        this.f.onTracksSelected(new j.a(this.l1, this.x1.a, bVar, lVar == this.h1.getPlayingPeriod() ? lVar.toPeriodTime(this.M1) : lVar.toPeriodTime(this.M1) - lVar.h.b, getTotalBufferedDurationUs(lVar.getBufferedPositionUs()), this.X.getPlaybackParameters().a, this.x1.l, this.C1, shouldUseLivePlaybackSpeedControl(this.x1.a, lVar.h.a) ? this.j1.getTargetLiveOffsetUs() : ij1.b, this.D1), pggVar, ehgVar.c);
    }

    private void updateMediaSourcesWithMediaItemsInternal(int i, int i3, List<h1a> list) throws Throwable {
        this.y1.incrementPendingOperationAcks(1);
        handleMediaSourceListInfoRefreshed(this.i1.updateMediaSourcesWithMediaItems(i, i3, list), false);
    }

    private void updatePeriods() throws p15 {
        if (this.x1.a.isEmpty() || !this.i1.isPrepared()) {
            return;
        }
        boolean zMaybeUpdateLoadingPeriod = maybeUpdateLoadingPeriod();
        maybeUpdatePrewarmingPeriod();
        maybeUpdateReadingPeriod();
        maybeUpdateReadingRenderers();
        maybeUpdatePlayingPeriod();
        maybeUpdatePreloadPeriods(zMaybeUpdateLoadingPeriod);
    }

    private static int updatePlayWhenReadyChangeReason(int i, int i3) {
        if (i == -1) {
            return 2;
        }
        if (i3 == 2) {
            return 1;
        }
        return i3;
    }

    private void updatePlayWhenReadyWithAudioFocus() throws p15 {
        ihc ihcVar = this.x1;
        updatePlayWhenReadyWithAudioFocus(ihcVar.l, ihcVar.n, ihcVar.m);
    }

    private void updatePlaybackPositions() throws p15 {
        l playingPeriod = this.h1.getPlayingPeriod();
        if (playingPeriod == null) {
            return;
        }
        long discontinuity = playingPeriod.f ? playingPeriod.a.readDiscontinuity() : -9223372036854775807L;
        if (discontinuity != ij1.b) {
            if (!playingPeriod.isFullyBuffered()) {
                this.h1.removeAfter(playingPeriod);
                handleLoadingMediaPeriodChanged(false);
                maybeContinueLoading();
            }
            resetRendererPosition(discontinuity);
            if (discontinuity != this.x1.s) {
                ihc ihcVar = this.x1;
                this.x1 = handlePositionDiscontinuity(ihcVar.b, discontinuity, ihcVar.c, discontinuity, true, 5);
            }
        } else {
            long jSyncAndGetPositionUs = this.X.syncAndGetPositionUs(playingPeriod != this.h1.getReadingPeriod());
            this.M1 = jSyncAndGetPositionUs;
            long periodTime = playingPeriod.toPeriodTime(jSyncAndGetPositionUs);
            maybeTriggerPendingMessages(this.x1.s, periodTime);
            if (this.X.hasSkippedSilenceSinceLastCall()) {
                boolean z = !this.y1.d;
                ihc ihcVar2 = this.x1;
                this.x1 = handlePositionDiscontinuity(ihcVar2.b, periodTime, ihcVar2.c, periodTime, z, 6);
            } else {
                this.x1.updatePositionUs(periodTime);
            }
        }
        this.x1.q = this.h1.getLoadingPeriod().getBufferedPositionUs();
        this.x1.r = getTotalBufferedDurationUs();
        ihc ihcVar3 = this.x1;
        if (ihcVar3.l && ihcVar3.e == 3 && shouldUseLivePlaybackSpeedControl(ihcVar3.a, ihcVar3.b) && this.x1.o.a == 1.0f) {
            float adjustedPlaybackSpeed = this.j1.getAdjustedPlaybackSpeed(getCurrentLiveOffsetUs(), this.x1.r);
            if (this.X.getPlaybackParameters().a != adjustedPlaybackSpeed) {
                setMediaClockPlaybackParameters(this.x1.o.withSpeed(adjustedPlaybackSpeed));
                handlePlaybackParameters(this.x1.o, this.X.getPlaybackParameters().a, false, false);
            }
        }
    }

    private void updatePlaybackSpeedSettingsForNewPeriod(gcg gcgVar, q8a.b bVar, gcg gcgVar2, q8a.b bVar2, long j, boolean z) throws p15 {
        if (!shouldUseLivePlaybackSpeedControl(gcgVar, bVar)) {
            khc khcVar = bVar.isAd() ? khc.d : this.x1.o;
            if (this.X.getPlaybackParameters().equals(khcVar)) {
                return;
            }
            setMediaClockPlaybackParameters(khcVar);
            handlePlaybackParameters(this.x1.o, khcVar.a, false, false);
            return;
        }
        gcgVar.getWindow(gcgVar.getPeriodByUid(bVar.a, this.M).c, this.L);
        this.j1.setLiveConfiguration((h1a.g) x8h.castNonNull(this.L.j));
        if (j != ij1.b) {
            this.j1.setTargetLiveOffsetOverrideUs(getLiveOffsetUs(gcgVar, bVar.a, j));
            return;
        }
        if (!Objects.equals(!gcgVar2.isEmpty() ? gcgVar2.getWindow(gcgVar2.getPeriodByUid(bVar2.a, this.M).c, this.L).a : null, this.L.a) || z) {
            this.j1.setTargetLiveOffsetOverrideUs(ij1.b);
        }
    }

    private static int updatePlaybackSuppressionReason(int i, int i3) {
        if (i == 0) {
            return 1;
        }
        if (i3 == 1) {
            return 0;
        }
        return i3;
    }

    private void updateRebufferingState(boolean z, boolean z3) {
        this.C1 = z;
        this.D1 = (!z || z3) ? ij1.b : this.Z.elapsedRealtime();
    }

    private boolean updateRenderersForTransition() throws p15 {
        l readingPeriod = this.h1.getReadingPeriod();
        ehg trackSelectorResult = readingPeriod.getTrackSelectorResult();
        boolean z = true;
        int i = 0;
        while (true) {
            ojd[] ojdVarArr = this.a;
            if (i >= ojdVarArr.length) {
                break;
            }
            int enabledRendererCount = ojdVarArr[i].getEnabledRendererCount();
            int iReplaceStreamsOrDisableRendererForTransition = this.a[i].replaceStreamsOrDisableRendererForTransition(readingPeriod, trackSelectorResult, this.X);
            if ((iReplaceStreamsOrDisableRendererForTransition & 2) != 0 && this.J1) {
                setOffloadSchedulingEnabled(false);
            }
            this.K1 -= enabledRendererCount - this.a[i].getEnabledRendererCount();
            z &= (iReplaceStreamsOrDisableRendererForTransition & 1) != 0;
            i++;
        }
        if (z) {
            for (int i3 = 0; i3 < this.a.length; i3++) {
                if (trackSelectorResult.isRendererEnabled(i3) && !this.a[i3].isReadingFromPeriod(readingPeriod)) {
                    enableRenderer(readingPeriod, i3, false, readingPeriod.getStartPositionRendererTime());
                }
            }
        }
        return z;
    }

    private void updateTrackSelectionPlaybackSpeed(float f3) {
        for (l playingPeriod = this.h1.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (l45 l45Var : playingPeriod.getTrackSelectorResult().c) {
                if (l45Var != null) {
                    l45Var.onPlaybackSpeed(f3);
                }
            }
        }
    }

    public void addMediaSources(int i, List<n.c> list, use useVar) {
        this.C.obtainMessage(18, i, 0, new b(list, useVar, -1, ij1.b, null)).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.b.InterfaceC0145b
    public void executePlayerCommand(int i) {
        this.C.obtainMessage(33, i, 0).sendToTarget();
    }

    public void experimentalSetForegroundModeTimeoutMs(long j) {
        this.R1 = j;
    }

    public Looper getPlaybackLooper() {
        return this.H;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        int i;
        q8a.b bVar;
        l readingPeriod;
        int i3 = 1000;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i4 = message.arg2;
                    setPlayWhenReadyInternal(z, i4 >> 4, true, i4 & 15);
                    break;
                case 2:
                    doSomeWork();
                    break;
                case 3:
                    seekToInternal((h) message.obj, true);
                    break;
                case 4:
                    setPlaybackParametersInternal((khc) message.obj);
                    break;
                case 5:
                    setSeekParametersInternal((mbe) message.obj);
                    break;
                case 6:
                    stopInternal(false, true);
                    break;
                case 7:
                    releaseInternal((zp2) message.obj);
                    return true;
                case 8:
                    handlePeriodPrepared((o4a) message.obj);
                    break;
                case 9:
                    handleContinueLoadingRequested((o4a) message.obj);
                    break;
                case 10:
                    reselectTracksInternal();
                    break;
                case 11:
                    setRepeatModeInternal(message.arg1);
                    break;
                case 12:
                    setShuffleModeEnabledInternal(message.arg1 != 0);
                    break;
                case 13:
                    setForegroundModeInternal(message.arg1 != 0, (zp2) message.obj);
                    break;
                case 14:
                    sendMessageInternal((p) message.obj);
                    break;
                case 15:
                    sendMessageToTargetThread((p) message.obj);
                    break;
                case 16:
                    handlePlaybackParameters((khc) message.obj, false);
                    break;
                case 17:
                    setMediaItemsInternal((b) message.obj);
                    break;
                case 18:
                    addMediaItemsInternal((b) message.obj, message.arg1);
                    break;
                case 19:
                    moveMediaItemsInternal((c) message.obj);
                    break;
                case 20:
                    removeMediaItemsInternal(message.arg1, message.arg2, (use) message.obj);
                    break;
                case 21:
                    setShuffleOrderInternal((use) message.obj);
                    break;
                case 22:
                    mediaSourceListUpdateRequestedInternal();
                    break;
                case 23:
                    setPauseAtEndOfWindowInternal(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    attemptRendererErrorRecovery();
                    break;
                case 26:
                    reselectTracksInternalAndSeek();
                    break;
                case 27:
                    updateMediaSourcesWithMediaItemsInternal(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    setPreloadConfigurationInternal((ExoPlayer.c) message.obj);
                    break;
                case 29:
                    prepareInternal();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    setVideoOutputInternal(pair.first, (zp2) pair.second);
                    break;
                case 31:
                    setAudioAttributesInternal((dc0) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    setVolumeInternal(((Float) message.obj).floatValue());
                    break;
                case 33:
                    handleAudioFocusPlayerCommandInternal(message.arg1);
                    break;
                case 34:
                    handleAudioFocusVolumeMultiplierChange();
                    break;
                case 35:
                    setVideoFrameMetadataListenerInternal((neh) message.obj);
                    break;
                case 36:
                    setScrubbingModeEnabledInternal(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.v1 = false;
                    h hVar = this.w1;
                    if (hVar != null) {
                        seekToInternal(hVar, false);
                        this.w1 = null;
                    }
                    break;
                case 38:
                    setScrubbingModeParametersInternal((o9e) message.obj);
                    break;
            }
        } catch (b1c e3) {
            int i5 = e3.b;
            if (i5 == 1) {
                i3 = e3.a ? 3001 : 3003;
            } else if (i5 == 4) {
                i3 = e3.a ? 3002 : 3004;
            }
            handleIoException(e3, i3);
        } catch (RuntimeException e4) {
            p15 p15VarCreateForUnexpected = p15.createForUnexpected(e4, ((e4 instanceof IllegalStateException) || (e4 instanceof IllegalArgumentException)) ? 1004 : 1000);
            q49.e(Y1, "Playback error", p15VarCreateForUnexpected);
            stopInternal(true, false);
            this.x1 = this.x1.copyWithPlaybackError(p15VarCreateForUnexpected);
        } catch (ng3 e5) {
            handleIoException(e5, e5.a);
        } catch (oj4.a e6) {
            handleIoException(e6, e6.a);
        } catch (p15 e7) {
            p15 p15VarA = e7;
            if (p15VarA.b2 == 1 && (readingPeriod = this.h1.getReadingPeriod()) != null && p15VarA.g2 == null) {
                p15VarA = p15VarA.a(readingPeriod.h.a);
            }
            if (p15VarA.b2 == 1 && (bVar = p15VarA.g2) != null && isRendererPrewarmingMediaPeriod(p15VarA.d2, bVar)) {
                this.W1 = true;
                disableAndResetPrewarmingRenderers();
                l prewarmingPeriod = this.h1.getPrewarmingPeriod();
                l playingPeriod = this.h1.getPlayingPeriod();
                if (this.h1.getPlayingPeriod() != prewarmingPeriod) {
                    while (playingPeriod != null && playingPeriod.getNext() != prewarmingPeriod) {
                        playingPeriod = playingPeriod.getNext();
                    }
                }
                this.h1.removeAfter(playingPeriod);
                if (this.x1.e != 4) {
                    maybeContinueLoading();
                    this.C.sendEmptyMessage(2);
                }
            } else {
                p15 p15Var = this.Q1;
                if (p15Var != null) {
                    p15Var.addSuppressed(p15VarA);
                    p15VarA = this.Q1;
                }
                p15 p15Var2 = p15VarA;
                if (p15Var2.b2 == 1 && this.h1.getPlayingPeriod() != this.h1.getReadingPeriod()) {
                    while (this.h1.getPlayingPeriod() != this.h1.getReadingPeriod()) {
                        this.h1.advancePlayingPeriod();
                    }
                    l lVar = (l) r80.checkNotNull(this.h1.getPlayingPeriod());
                    maybeNotifyPlaybackInfoChanged();
                    p4a p4aVar = lVar.h;
                    q8a.b bVar2 = p4aVar.a;
                    long j = p4aVar.b;
                    this.x1 = handlePositionDiscontinuity(bVar2, j, p4aVar.c, j, true, 0);
                }
                if (p15Var2.h2 && (this.Q1 == null || (i = p15Var2.a) == 5004 || i == 5003)) {
                    q49.w(Y1, "Recoverable renderer error", p15Var2);
                    if (this.Q1 == null) {
                        this.Q1 = p15Var2;
                    }
                    h27 h27Var = this.C;
                    h27Var.sendMessageAtFrontOfQueue(h27Var.obtainMessage(25, p15Var2));
                } else {
                    q49.e(Y1, "Playback error", p15Var2);
                    stopInternal(true, false);
                    this.x1 = this.x1.copyWithPlaybackError(p15Var2);
                }
            }
        } catch (qy0 e8) {
            handleIoException(e8, 1002);
        } catch (IOException e9) {
            handleIoException(e9, 2000);
        }
        maybeNotifyPlaybackInfoChanged();
        return true;
    }

    public void moveMediaSources(int i, int i3, int i4, use useVar) {
        this.C.obtainMessage(19, new c(i, i3, i4, useVar)).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.f.a
    public void onPlaybackParametersChanged(khc khcVar) {
        this.C.obtainMessage(16, khcVar).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.n.d
    public void onPlaylistUpdateRequested() {
        this.C.removeMessages(2);
        this.C.sendEmptyMessage(22);
    }

    @Override // o4a.a
    public void onPrepared(o4a o4aVar) {
        this.C.obtainMessage(8, o4aVar).sendToTarget();
    }

    @Override // dhg.b
    public void onRendererCapabilitiesChanged(q qVar) {
        this.C.sendEmptyMessage(26);
    }

    @Override // dhg.b
    public void onTrackSelectionsInvalidated() {
        this.C.sendEmptyMessage(10);
    }

    @Override // defpackage.neh
    public void onVideoFrameAboutToBeRendered(long j, long j3, androidx.media3.common.a aVar, @l1b MediaFormat mediaFormat) {
        if (this.v1) {
            this.C.obtainMessage(37).sendToTarget();
        }
    }

    public void prepare() {
        this.C.obtainMessage(29).sendToTarget();
    }

    public boolean release() {
        if (this.z1 || !this.H.getThread().isAlive()) {
            return true;
        }
        this.z1 = true;
        zp2 zp2Var = new zp2(this.Z);
        this.C.obtainMessage(7, zp2Var).sendToTarget();
        return zp2Var.blockUninterruptible(this.k1);
    }

    public void removeMediaSources(int i, int i3, use useVar) {
        this.C.obtainMessage(20, i, i3, useVar).sendToTarget();
    }

    public void seekTo(gcg gcgVar, int i, long j) {
        this.C.obtainMessage(3, new h(gcgVar, i, j)).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.p.a
    public void sendMessage(p pVar) {
        if (!this.z1 && this.H.getThread().isAlive()) {
            this.C.obtainMessage(14, pVar).sendToTarget();
        } else {
            q49.w(Y1, "Ignoring messages sent after release.");
            pVar.markAsProcessed(false);
        }
    }

    public void setAudioAttributes(dc0 dc0Var, boolean z) {
        this.C.obtainMessage(31, z ? 1 : 0, 0, dc0Var).sendToTarget();
    }

    public boolean setForegroundMode(boolean z) {
        if (this.z1 || !this.H.getThread().isAlive()) {
            return true;
        }
        if (z) {
            this.C.obtainMessage(13, 1, 0).sendToTarget();
            return true;
        }
        zp2 zp2Var = new zp2(this.Z);
        this.C.obtainMessage(13, 0, 0, zp2Var).sendToTarget();
        return zp2Var.blockUninterruptible(this.R1);
    }

    public void setMediaSources(List<n.c> list, int i, long j, use useVar) {
        this.C.obtainMessage(17, new b(list, useVar, i, j, null)).sendToTarget();
    }

    public void setPauseAtEndOfWindow(boolean z) {
        this.C.obtainMessage(23, z ? 1 : 0, 0).sendToTarget();
    }

    public void setPlayWhenReady(boolean z, int i, int i3) {
        this.C.obtainMessage(1, z ? 1 : 0, i | (i3 << 4)).sendToTarget();
    }

    public void setPlaybackParameters(khc khcVar) {
        this.C.obtainMessage(4, khcVar).sendToTarget();
    }

    public void setPreloadConfiguration(ExoPlayer.c cVar) {
        this.C.obtainMessage(28, cVar).sendToTarget();
    }

    public void setRepeatMode(int i) {
        this.C.obtainMessage(11, i, 0).sendToTarget();
    }

    public void setScrubbingModeEnabled(boolean z) {
        this.C.obtainMessage(36, Boolean.valueOf(z)).sendToTarget();
    }

    public void setScrubbingModeParameters(o9e o9eVar) {
        this.C.obtainMessage(38, o9eVar).sendToTarget();
    }

    public void setSeekParameters(mbe mbeVar) {
        this.C.obtainMessage(5, mbeVar).sendToTarget();
    }

    public void setShuffleModeEnabled(boolean z) {
        this.C.obtainMessage(12, z ? 1 : 0, 0).sendToTarget();
    }

    public void setShuffleOrder(use useVar) {
        this.C.obtainMessage(21, useVar).sendToTarget();
    }

    public boolean setVideoOutput(@l1b Object obj, long j) {
        if (!this.z1 && this.H.getThread().isAlive()) {
            zp2 zp2Var = new zp2(this.Z);
            this.C.obtainMessage(30, new Pair(obj, zp2Var)).sendToTarget();
            if (j != ij1.b) {
                return zp2Var.blockUninterruptible(j);
            }
        }
        return true;
    }

    public void setVolume(float f3) {
        this.C.obtainMessage(32, Float.valueOf(f3)).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.b.InterfaceC0145b
    public void setVolumeMultiplier(float f3) {
        this.C.sendEmptyMessage(34);
    }

    public void stop() {
        this.C.obtainMessage(6).sendToTarget();
    }

    public void updateMediaSourcesWithMediaItems(int i, int i3, List<h1a> list) {
        this.C.obtainMessage(27, i, i3, list).sendToTarget();
    }

    private long getTotalBufferedDurationUs(long j) {
        l loadingPeriod = this.h1.getLoadingPeriod();
        if (loadingPeriod == null) {
            return 0L;
        }
        return Math.max(0L, j - loadingPeriod.toPeriodTime(this.M1));
    }

    private void handlePlaybackParameters(khc khcVar, float f3, boolean z, boolean z3) throws p15 {
        if (z) {
            if (z3) {
                this.y1.incrementPendingOperationAcks(1);
            }
            this.x1 = this.x1.copyWithPlaybackParameters(khcVar);
        }
        updateTrackSelectionPlaybackSpeed(khcVar.a);
        for (ojd ojdVar : this.a) {
            ojdVar.setPlaybackSpeed(f3, khcVar.a);
        }
    }

    private void updatePlayWhenReadyWithAudioFocus(boolean z, int i, int i3) throws p15 {
        updatePlayWhenReadyWithAudioFocus(z, this.q1.updateAudioFocus(z, this.x1.e), i, i3);
    }

    @Override // bge.a
    public void onContinueLoadingRequested(o4a o4aVar) {
        this.C.obtainMessage(9, o4aVar).sendToTarget();
    }

    private void enableRenderers(boolean[] zArr, long j) throws p15 {
        l readingPeriod = this.h1.getReadingPeriod();
        ehg trackSelectorResult = readingPeriod.getTrackSelectorResult();
        for (int i = 0; i < this.a.length; i++) {
            if (!trackSelectorResult.isRendererEnabled(i)) {
                this.a[i].reset();
            }
        }
        for (int i3 = 0; i3 < this.a.length; i3++) {
            if (trackSelectorResult.isRendererEnabled(i3) && !this.a[i3].isReadingFromPeriod(readingPeriod)) {
                enableRenderer(readingPeriod, i3, zArr[i3], j);
            }
        }
    }

    private long seekToPeriodPosition(q8a.b bVar, long j, boolean z, boolean z3) throws p15 {
        stopRenderers();
        updateRebufferingState(false, true);
        if (z3 || this.x1.e == 3) {
            setState(2);
        }
        l playingPeriod = this.h1.getPlayingPeriod();
        l next = playingPeriod;
        while (next != null && !bVar.equals(next.h.a)) {
            next = next.getNext();
        }
        if (z || playingPeriod != next || (next != null && next.toRendererTime(j) < 0)) {
            disableRenderers();
            if (next != null) {
                while (this.h1.getPlayingPeriod() != next) {
                    this.h1.advancePlayingPeriod();
                }
                this.h1.removeAfter(next);
                next.setRendererOffset(1000000000000L);
                enableRenderers();
                next.i = true;
            }
        }
        disableAndResetPrewarmingRenderers();
        if (next != null) {
            this.h1.removeAfter(next);
            if (!next.f) {
                next.h = next.h.copyWithStartPositionUs(j);
            } else if (next.g) {
                j = next.a.seekToUs(j);
                next.a.discardBuffer(j - this.N, this.Q);
            }
            resetRendererPosition(j);
            maybeContinueLoading();
        } else {
            this.h1.clear();
            resetRendererPosition(j);
        }
        handleLoadingMediaPeriodChanged(false);
        this.C.sendEmptyMessage(2);
        return j;
    }

    private void updatePlayWhenReadyWithAudioFocus(boolean z, int i, int i3, int i4) throws p15 {
        boolean z3 = z && i != -1;
        int iUpdatePlayWhenReadyChangeReason = updatePlayWhenReadyChangeReason(i, i4);
        int iUpdatePlaybackSuppressionReason = updatePlaybackSuppressionReason(i, i3);
        ihc ihcVar = this.x1;
        if (ihcVar.l == z3 && ihcVar.n == iUpdatePlaybackSuppressionReason && ihcVar.m == iUpdatePlayWhenReadyChangeReason) {
            return;
        }
        this.x1 = ihcVar.copyWithPlayWhenReady(z3, iUpdatePlayWhenReadyChangeReason, iUpdatePlaybackSuppressionReason);
        updateRebufferingState(false, false);
        notifyTrackSelectionPlayWhenReadyChanged(z3);
        if (!shouldPlayWhenReady()) {
            stopRenderers();
            updatePlaybackPositions();
            ihc ihcVar2 = this.x1;
            if (ihcVar2.p) {
                this.x1 = ihcVar2.copyWithSleepingForOffload(false);
            }
            this.h1.reevaluateBuffer(this.M1);
            return;
        }
        int i5 = this.x1.e;
        if (i5 == 3) {
            this.X.start();
            startRenderers();
            this.C.sendEmptyMessage(2);
        } else if (i5 == 2) {
            this.C.sendEmptyMessage(2);
        }
    }
}
