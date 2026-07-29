package defpackage;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.media3.common.DrmInitData;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@smd(31)
@f4h
public final class x3a implements zn, lhc.a {

    @l1b
    public hhc B0;

    @l1b
    public b C0;

    @l1b
    public b D0;

    @l1b
    public b E0;

    @l1b
    public androidx.media3.common.a F0;

    @l1b
    public androidx.media3.common.a G0;

    @l1b
    public androidx.media3.common.a H0;
    public boolean I0;
    public int J0;
    public boolean K0;
    public int L0;
    public int M0;
    public int N0;
    public boolean O0;
    public final Context n0;
    public final lhc p0;
    public final PlaybackSession q0;

    @l1b
    public String w0;

    @l1b
    public PlaybackMetrics.Builder x0;
    public int y0;
    public final Executor o0 = gm0.get();
    public final gcg.d s0 = new gcg.d();
    public final gcg.b t0 = new gcg.b();
    public final HashMap<String, Long> v0 = new HashMap<>();
    public final HashMap<String, Long> u0 = new HashMap<>();
    public final long r0 = SystemClock.elapsedRealtime();
    public int z0 = 0;
    public int A0 = 0;

    public static final class a {
        public final int a;
        public final int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    public static final class b {
        public final androidx.media3.common.a a;
        public final int b;
        public final String c;

        public b(androidx.media3.common.a aVar, int i, String str) {
            this.a = aVar;
            this.b = i;
            this.c = str;
        }
    }

    private x3a(Context context, PlaybackSession playbackSession) {
        this.n0 = context.getApplicationContext();
        this.q0 = playbackSession;
        vr3 vr3Var = new vr3();
        this.p0 = vr3Var;
        vr3Var.setListener(this);
    }

    @tu4(expression = {"#1"}, result = true)
    private boolean canReportPendingFormatUpdate(@l1b b bVar) {
        return bVar != null && bVar.c.equals(this.p0.getActiveSessionId());
    }

    @l1b
    public static x3a create(Context context) {
        MediaMetricsManager mediaMetricsManagerA = s2a.a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerA == null) {
            return null;
        }
        return new x3a(context, mediaMetricsManagerA.createPlaybackSession());
    }

    private void finishCurrentSession() {
        PlaybackMetrics.Builder builder = this.x0;
        if (builder != null && this.O0) {
            builder.setAudioUnderrunCount(this.N0);
            this.x0.setVideoFramesDropped(this.L0);
            this.x0.setVideoFramesPlayed(this.M0);
            Long l = this.u0.get(this.w0);
            this.x0.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = this.v0.get(this.w0);
            this.x0.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.x0.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            final PlaybackMetrics playbackMetricsBuild = this.x0.build();
            this.o0.execute(new Runnable() { // from class: v3a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$finishCurrentSession$4(playbackMetricsBuild);
                }
            });
        }
        this.x0 = null;
        this.w0 = null;
        this.N0 = 0;
        this.L0 = 0;
        this.M0 = 0;
        this.F0 = null;
        this.G0 = null;
        this.H0 = null;
        this.O0 = false;
    }

    @nrf({"SwitchIntDef"})
    private static int getDrmErrorCode(int i) {
        switch (x8h.getErrorCodeForMediaDrmErrorCode(i)) {
            case hhc.K1 /* 6002 */:
                return 24;
            case hhc.L1 /* 6003 */:
                return 28;
            case hhc.M1 /* 6004 */:
                return 25;
            case hhc.N1 /* 6005 */:
                return 26;
            default:
                return 27;
        }
    }

    @l1b
    private static DrmInitData getDrmInitData(qk7<ihg.a> qk7Var) {
        DrmInitData drmInitData;
        i3h<ihg.a> it = qk7Var.iterator();
        while (it.hasNext()) {
            ihg.a next = it.next();
            for (int i = 0; i < next.a; i++) {
                if (next.isTrackSelected(i) && (drmInitData = next.getTrackFormat(i).s) != null) {
                    return drmInitData;
                }
            }
        }
        return null;
    }

    private static int getDrmType(DrmInitData drmInitData) {
        for (int i = 0; i < drmInitData.d; i++) {
            UUID uuid = drmInitData.get(i).b;
            if (uuid.equals(ij1.n2)) {
                return 3;
            }
            if (uuid.equals(ij1.o2)) {
                return 2;
            }
            if (uuid.equals(ij1.m2)) {
                return 6;
            }
        }
        return 1;
    }

    private static a getErrorInfo(hhc hhcVar, Context context, boolean z) {
        int i;
        boolean z2;
        if (hhcVar.a == 1001) {
            return new a(20, 0);
        }
        if (hhcVar instanceof p15) {
            p15 p15Var = (p15) hhcVar;
            z2 = p15Var.b2 == 1;
            i = p15Var.f2;
        } else {
            i = 0;
            z2 = false;
        }
        Throwable th = (Throwable) r80.checkNotNull(hhcVar.getCause());
        if (!(th instanceof IOException)) {
            if (z2 && (i == 0 || i == 1)) {
                return new a(35, 0);
            }
            if (z2 && i == 3) {
                return new a(15, 0);
            }
            if (z2 && i == 2) {
                return new a(23, 0);
            }
            if (th instanceof zz9.c) {
                return new a(13, x8h.getErrorCodeFromPlatformDiagnosticsInfo(((zz9.c) th).d));
            }
            if (th instanceof rz9) {
                return new a(14, ((rz9) th).c);
            }
            if (th instanceof OutOfMemoryError) {
                return new a(14, 0);
            }
            if (th instanceof pf0.c) {
                return new a(17, ((pf0.c) th).a);
            }
            if (th instanceof pf0.h) {
                return new a(18, ((pf0.h) th).a);
            }
            if (!(th instanceof MediaCodec.CryptoException)) {
                return new a(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) th).getErrorCode();
            return new a(getDrmErrorCode(errorCode), errorCode);
        }
        if (th instanceof ka7.f) {
            return new a(5, ((ka7.f) th).C);
        }
        if ((th instanceof ka7.e) || (th instanceof b1c)) {
            return new a(z ? 10 : 11, 0);
        }
        boolean z3 = th instanceof ka7.d;
        if (z3 || (th instanceof mzg.a)) {
            if (iva.getInstance(context).getNetworkType() == 1) {
                return new a(3, 0);
            }
            Throwable cause = th.getCause();
            if (cause instanceof UnknownHostException) {
                return new a(6, 0);
            }
            if (cause instanceof SocketTimeoutException) {
                return new a(7, 0);
            }
            return (z3 && ((ka7.d) th).d == 1) ? new a(4, 0) : new a(8, 0);
        }
        if (hhcVar.a == 1002) {
            return new a(21, 0);
        }
        if (!(th instanceof oj4.a)) {
            if (!(th instanceof qh5.b) || !(th.getCause() instanceof FileNotFoundException)) {
                return new a(9, 0);
            }
            Throwable cause2 = ((Throwable) r80.checkNotNull(th.getCause())).getCause();
            return ((cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new a(32, 0) : new a(31, 0);
        }
        Throwable th2 = (Throwable) r80.checkNotNull(th.getCause());
        if (th2 instanceof MediaDrm.MediaDrmStateException) {
            int errorCodeFromPlatformDiagnosticsInfo = x8h.getErrorCodeFromPlatformDiagnosticsInfo(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo());
            return new a(getDrmErrorCode(errorCodeFromPlatformDiagnosticsInfo), errorCodeFromPlatformDiagnosticsInfo);
        }
        if (th2 instanceof MediaDrmResetException) {
            return new a(27, 0);
        }
        if (th2 instanceof NotProvisionedException) {
            return new a(24, 0);
        }
        if (th2 instanceof DeniedByServerException) {
            return new a(29, 0);
        }
        if (th2 instanceof i4h) {
            return new a(23, 0);
        }
        return th2 instanceof ep3.e ? new a(28, 0) : new a(30, 0);
    }

    private static Pair<String, String> getLanguageAndRegion(String str) {
        String[] strArrSplit = x8h.split(str, "-");
        return Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
    }

    private static int getNetworkType(Context context) {
        switch (iva.getInstance(context).getNetworkType()) {
            case 0:
                return 0;
            case 1:
                return 9;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
            case 8:
            default:
                return 1;
            case 7:
                return 3;
            case 9:
                return 8;
            case 10:
                return 7;
        }
    }

    private static int getStreamType(h1a h1aVar) {
        h1a.h hVar = h1aVar.b;
        if (hVar == null) {
            return 0;
        }
        int iInferContentTypeForUriAndMimeType = x8h.inferContentTypeForUriAndMimeType(hVar.a, hVar.b);
        if (iInferContentTypeForUriAndMimeType == 0) {
            return 3;
        }
        if (iInferContentTypeForUriAndMimeType != 1) {
            return iInferContentTypeForUriAndMimeType != 2 ? 1 : 4;
        }
        return 5;
    }

    private static int getTrackChangeReason(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 1 : 4;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$finishCurrentSession$4(PlaybackMetrics playbackMetrics) {
        this.q0.reportPlaybackMetrics(playbackMetrics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$maybeReportNetworkChange$1(NetworkEvent networkEvent) {
        this.q0.reportNetworkEvent(networkEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$maybeReportPlaybackError$0(PlaybackErrorEvent playbackErrorEvent) {
        this.q0.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$maybeReportPlaybackStateChange$2(PlaybackStateEvent playbackStateEvent) {
        this.q0.reportPlaybackStateEvent(playbackStateEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reportTrackChangeEvent$3(TrackChangeEvent trackChangeEvent) {
        this.q0.reportTrackChangeEvent(trackChangeEvent);
    }

    private void maybeAddSessions(zn.c cVar) {
        for (int i = 0; i < cVar.size(); i++) {
            int i2 = cVar.get(i);
            zn.b eventTime = cVar.getEventTime(i2);
            if (i2 == 0) {
                this.p0.updateSessionsWithTimelineChange(eventTime);
            } else if (i2 == 11) {
                this.p0.updateSessionsWithDiscontinuity(eventTime, this.y0);
            } else {
                this.p0.updateSessions(eventTime);
            }
        }
    }

    private void maybeReportNetworkChange(long j) {
        int networkType = getNetworkType(this.n0);
        if (networkType != this.A0) {
            this.A0 = networkType;
            final NetworkEvent networkEventBuild = i3a.a().setNetworkType(networkType).setTimeSinceCreatedMillis(j - this.r0).build();
            this.o0.execute(new Runnable() { // from class: t3a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$maybeReportNetworkChange$1(networkEventBuild);
                }
            });
        }
    }

    private void maybeReportPlaybackError(long j) {
        hhc hhcVar = this.B0;
        if (hhcVar == null) {
            return;
        }
        a errorInfo = getErrorInfo(hhcVar, this.n0, this.J0 == 4);
        final PlaybackErrorEvent playbackErrorEventBuild = l3a.a().setTimeSinceCreatedMillis(j - this.r0).setErrorCode(errorInfo.a).setSubErrorCode(errorInfo.b).setException(hhcVar).build();
        this.o0.execute(new Runnable() { // from class: u3a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$maybeReportPlaybackError$0(playbackErrorEventBuild);
            }
        });
        this.O0 = true;
        this.B0 = null;
    }

    private void maybeReportPlaybackStateChange(yhc yhcVar, zn.c cVar, long j) {
        if (yhcVar.getPlaybackState() != 2) {
            this.I0 = false;
        }
        if (yhcVar.getPlayerError() == null) {
            this.K0 = false;
        } else if (cVar.contains(10)) {
            this.K0 = true;
        }
        int iResolveNewPlaybackState = resolveNewPlaybackState(yhcVar);
        if (this.z0 != iResolveNewPlaybackState) {
            this.z0 = iResolveNewPlaybackState;
            this.O0 = true;
            final PlaybackStateEvent playbackStateEventBuild = m3a.a().setState(this.z0).setTimeSinceCreatedMillis(j - this.r0).build();
            this.o0.execute(new Runnable() { // from class: w3a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$maybeReportPlaybackStateChange$2(playbackStateEventBuild);
                }
            });
        }
    }

    private void maybeReportTrackChanges(yhc yhcVar, zn.c cVar, long j) {
        if (cVar.contains(2)) {
            ihg currentTracks = yhcVar.getCurrentTracks();
            boolean zIsTypeSelected = currentTracks.isTypeSelected(2);
            boolean zIsTypeSelected2 = currentTracks.isTypeSelected(1);
            boolean zIsTypeSelected3 = currentTracks.isTypeSelected(3);
            if (zIsTypeSelected || zIsTypeSelected2 || zIsTypeSelected3) {
                if (!zIsTypeSelected) {
                    maybeUpdateVideoFormat(j, null, 0);
                }
                if (!zIsTypeSelected2) {
                    maybeUpdateAudioFormat(j, null, 0);
                }
                if (!zIsTypeSelected3) {
                    maybeUpdateTextFormat(j, null, 0);
                }
            }
        }
        if (canReportPendingFormatUpdate(this.C0)) {
            b bVar = this.C0;
            androidx.media3.common.a aVar = bVar.a;
            if (aVar.w != -1) {
                maybeUpdateVideoFormat(j, aVar, bVar.b);
                this.C0 = null;
            }
        }
        if (canReportPendingFormatUpdate(this.D0)) {
            b bVar2 = this.D0;
            maybeUpdateAudioFormat(j, bVar2.a, bVar2.b);
            this.D0 = null;
        }
        if (canReportPendingFormatUpdate(this.E0)) {
            b bVar3 = this.E0;
            maybeUpdateTextFormat(j, bVar3.a, bVar3.b);
            this.E0 = null;
        }
    }

    private void maybeUpdateAudioFormat(long j, @l1b androidx.media3.common.a aVar, int i) {
        if (Objects.equals(this.G0, aVar)) {
            return;
        }
        if (this.G0 == null && i == 0) {
            i = 1;
        }
        this.G0 = aVar;
        reportTrackChangeEvent(0, j, aVar, i);
    }

    private void maybeUpdateMetricsBuilderValues(yhc yhcVar, zn.c cVar) {
        DrmInitData drmInitData;
        if (cVar.contains(0)) {
            zn.b eventTime = cVar.getEventTime(0);
            if (this.x0 != null) {
                maybeUpdateTimelineMetadata(eventTime.b, eventTime.d);
            }
        }
        if (cVar.contains(2) && this.x0 != null && (drmInitData = getDrmInitData(yhcVar.getCurrentTracks().getGroups())) != null) {
            i2a.a(x8h.castNonNull(this.x0)).setDrmType(getDrmType(drmInitData));
        }
        if (cVar.contains(1011)) {
            this.N0++;
        }
    }

    private void maybeUpdateTextFormat(long j, @l1b androidx.media3.common.a aVar, int i) {
        if (Objects.equals(this.H0, aVar)) {
            return;
        }
        if (this.H0 == null && i == 0) {
            i = 1;
        }
        this.H0 = aVar;
        reportTrackChangeEvent(2, j, aVar, i);
    }

    @wmd({"metricsBuilder"})
    private void maybeUpdateTimelineMetadata(gcg gcgVar, @l1b q8a.b bVar) {
        int indexOfPeriod;
        PlaybackMetrics.Builder builder = this.x0;
        if (bVar == null || (indexOfPeriod = gcgVar.getIndexOfPeriod(bVar.a)) == -1) {
            return;
        }
        gcgVar.getPeriod(indexOfPeriod, this.t0);
        gcgVar.getWindow(this.t0.c, this.s0);
        builder.setStreamType(getStreamType(this.s0.c));
        gcg.d dVar = this.s0;
        if (dVar.m != ij1.b && !dVar.k && !dVar.i && !dVar.isLive()) {
            builder.setMediaDurationMillis(this.s0.getDurationMs());
        }
        builder.setPlaybackType(this.s0.isLive() ? 2 : 1);
        this.O0 = true;
    }

    private void maybeUpdateVideoFormat(long j, @l1b androidx.media3.common.a aVar, int i) {
        if (Objects.equals(this.F0, aVar)) {
            return;
        }
        if (this.F0 == null && i == 0) {
            i = 1;
        }
        this.F0 = aVar;
        reportTrackChangeEvent(1, j, aVar, i);
    }

    private void reportTrackChangeEvent(int i, long j, @l1b androidx.media3.common.a aVar, int i2) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = h3a.a(i).setTimeSinceCreatedMillis(j - this.r0);
        if (aVar != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(getTrackChangeReason(i2));
            String str = aVar.n;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = aVar.o;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = aVar.k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i3 = aVar.j;
            if (i3 != -1) {
                timeSinceCreatedMillis.setBitrate(i3);
            }
            int i4 = aVar.v;
            if (i4 != -1) {
                timeSinceCreatedMillis.setWidth(i4);
            }
            int i5 = aVar.w;
            if (i5 != -1) {
                timeSinceCreatedMillis.setHeight(i5);
            }
            int i6 = aVar.G;
            if (i6 != -1) {
                timeSinceCreatedMillis.setChannelCount(i6);
            }
            int i7 = aVar.H;
            if (i7 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i7);
            }
            String str4 = aVar.d;
            if (str4 != null) {
                Pair<String, String> languageAndRegion = getLanguageAndRegion(str4);
                timeSinceCreatedMillis.setLanguage((String) languageAndRegion.first);
                Object obj = languageAndRegion.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = aVar.z;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.O0 = true;
        final TrackChangeEvent trackChangeEventBuild = timeSinceCreatedMillis.build();
        this.o0.execute(new Runnable() { // from class: s3a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$reportTrackChangeEvent$3(trackChangeEventBuild);
            }
        });
    }

    private int resolveNewPlaybackState(yhc yhcVar) {
        int playbackState = yhcVar.getPlaybackState();
        if (this.I0) {
            return 5;
        }
        if (this.K0) {
            return 13;
        }
        if (playbackState == 4) {
            return 11;
        }
        if (playbackState == 2) {
            int i = this.z0;
            if (i == 0 || i == 2 || i == 12) {
                return 2;
            }
            if (yhcVar.getPlayWhenReady()) {
                return yhcVar.getPlaybackSuppressionReason() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (playbackState == 3) {
            if (yhcVar.getPlayWhenReady()) {
                return yhcVar.getPlaybackSuppressionReason() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (playbackState != 1 || this.z0 == 0) {
            return this.z0;
        }
        return 12;
    }

    public LogSessionId getLogSessionId() {
        return this.q0.getSessionId();
    }

    @Override // lhc.a
    public void onAdPlaybackStarted(zn.b bVar, String str, String str2) {
    }

    @Override // defpackage.zn
    public void onBandwidthEstimate(zn.b bVar, int i, long j, long j2) {
        q8a.b bVar2 = bVar.d;
        if (bVar2 != null) {
            String sessionForMediaPeriodId = this.p0.getSessionForMediaPeriodId(bVar.b, (q8a.b) r80.checkNotNull(bVar2));
            Long l = this.v0.get(sessionForMediaPeriodId);
            Long l2 = this.u0.get(sessionForMediaPeriodId);
            this.v0.put(sessionForMediaPeriodId, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            this.u0.put(sessionForMediaPeriodId, Long.valueOf((l2 != null ? l2.longValue() : 0L) + ((long) i)));
        }
    }

    @Override // defpackage.zn
    public void onDownstreamFormatChanged(zn.b bVar, p1a p1aVar) {
        if (bVar.d == null) {
            return;
        }
        b bVar2 = new b((androidx.media3.common.a) r80.checkNotNull(p1aVar.c), p1aVar.d, this.p0.getSessionForMediaPeriodId(bVar.b, (q8a.b) r80.checkNotNull(bVar.d)));
        int i = p1aVar.b;
        if (i != 0) {
            if (i == 1) {
                this.D0 = bVar2;
                return;
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                this.E0 = bVar2;
                return;
            }
        }
        this.C0 = bVar2;
    }

    @Override // defpackage.zn
    public void onEvents(yhc yhcVar, zn.c cVar) {
        if (cVar.size() == 0) {
            return;
        }
        maybeAddSessions(cVar);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        maybeUpdateMetricsBuilderValues(yhcVar, cVar);
        maybeReportPlaybackError(jElapsedRealtime);
        maybeReportTrackChanges(yhcVar, cVar, jElapsedRealtime);
        maybeReportNetworkChange(jElapsedRealtime);
        maybeReportPlaybackStateChange(yhcVar, cVar, jElapsedRealtime);
        if (cVar.contains(zn.h0)) {
            this.p0.finishAllSessions(cVar.getEventTime(zn.h0));
        }
    }

    @Override // defpackage.zn
    public void onLoadError(zn.b bVar, fz8 fz8Var, p1a p1aVar, IOException iOException, boolean z) {
        this.J0 = p1aVar.a;
    }

    @Override // defpackage.zn
    public void onPlayerError(zn.b bVar, hhc hhcVar) {
        this.B0 = hhcVar;
    }

    @Override // defpackage.zn
    public void onPositionDiscontinuity(zn.b bVar, yhc.k kVar, yhc.k kVar2, int i) {
        if (i == 1) {
            this.I0 = true;
        }
        this.y0 = i;
    }

    @Override // lhc.a
    public void onSessionActive(zn.b bVar, String str) {
        q8a.b bVar2 = bVar.d;
        if (bVar2 == null || !bVar2.isAd()) {
            finishCurrentSession();
            this.w0 = str;
            this.x0 = k3a.a().setPlayerName(o1a.a).setPlayerVersion(o1a.b);
            maybeUpdateTimelineMetadata(bVar.b, bVar.d);
        }
    }

    @Override // lhc.a
    public void onSessionCreated(zn.b bVar, String str) {
    }

    @Override // lhc.a
    public void onSessionFinished(zn.b bVar, String str, boolean z) {
        q8a.b bVar2 = bVar.d;
        if ((bVar2 == null || !bVar2.isAd()) && str.equals(this.w0)) {
            finishCurrentSession();
        }
        this.u0.remove(str);
        this.v0.remove(str);
    }

    @Override // defpackage.zn
    public void onVideoDisabled(zn.b bVar, yj3 yj3Var) {
        this.L0 += yj3Var.g;
        this.M0 += yj3Var.e;
    }

    @Override // defpackage.zn
    public void onVideoSizeChanged(zn.b bVar, ifh ifhVar) {
        b bVar2 = this.C0;
        if (bVar2 != null) {
            androidx.media3.common.a aVar = bVar2.a;
            if (aVar.w == -1) {
                this.C0 = new b(aVar.buildUpon().setWidth(ifhVar.a).setHeight(ifhVar.b).build(), bVar2.b, bVar2.c);
            }
        }
    }
}
