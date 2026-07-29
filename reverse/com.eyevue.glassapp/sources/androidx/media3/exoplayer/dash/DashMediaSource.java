package androidx.media3.exoplayer.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.media3.common.StreamKey;
import defpackage.b1c;
import defpackage.b8f;
import defpackage.dq0;
import defpackage.e89;
import defpackage.ez8;
import defpackage.f1c;
import defpackage.f4h;
import defpackage.fz8;
import defpackage.gcg;
import defpackage.gld;
import defpackage.gn;
import defpackage.gn2;
import defpackage.h1a;
import defpackage.hfa;
import defpackage.hg3;
import defpackage.hh;
import defpackage.ij1;
import defpackage.ile;
import defpackage.ip3;
import defpackage.k07;
import defpackage.ke3;
import defpackage.l1b;
import defpackage.le3;
import defpackage.lk5;
import defpackage.lo3;
import defpackage.me3;
import defpackage.o1a;
import defpackage.o4a;
import defpackage.p1a;
import defpackage.pz8;
import defpackage.q49;
import defpackage.q8a;
import defpackage.qe3;
import defpackage.qg3;
import defpackage.qz8;
import defpackage.r80;
import defpackage.rs0;
import defpackage.s7h;
import defpackage.t7h;
import defpackage.u32;
import defpackage.vn1;
import defpackage.vq3;
import defpackage.w32;
import defpackage.w6c;
import defpackage.wj4;
import defpackage.x8h;
import defpackage.xpf;
import defpackage.y8a;
import defpackage.yj4;
import defpackage.z8a;
import defpackage.zmg;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class DashMediaSource extends dq0 {
    public static final long G1 = 30000;
    public static final String H1 = "DashMediaSource";
    public static final long I1 = 5000000;
    public static final long J1 = 5000000;
    public static final String K1 = "DashMediaSource";
    public long A1;
    public long B1;
    public final boolean C;
    public int C1;
    public long D1;
    public int E1;
    public final hg3.a F;

    @k07("this")
    public h1a F1;
    public final androidx.media3.exoplayer.dash.a.InterfaceC0146a H;
    public final gn2 L;

    @l1b
    public final u32 M;
    public final wj4 N;
    public final ez8 Q;
    public final rs0 X;
    public final long Y;
    public final long Z;
    public final y8a.a g1;
    public final f1c.a<? extends ke3> h1;
    public final e i1;
    public final Object j1;
    public final SparseArray<androidx.media3.exoplayer.dash.b> k1;
    public final Runnable l1;
    public final Runnable m1;
    public final androidx.media3.exoplayer.dash.d.b n1;
    public final qz8 o1;
    public hg3 p1;
    public pz8 q1;

    @l1b
    public zmg r1;
    public IOException s1;
    public Handler t1;
    public h1a.g u1;
    public Uri v1;
    public Uri w1;
    public ke3 x1;
    public boolean y1;
    public long z1;

    public static final class Factory implements z8a {
        public final androidx.media3.exoplayer.dash.a.InterfaceC0146a c;

        @l1b
        public final hg3.a d;

        @l1b
        public u32.c e;
        public yj4 f;
        public gn2 g;
        public ez8 h;
        public long i;
        public long j;

        @l1b
        public f1c.a<? extends ke3> k;

        public Factory(hg3.a aVar) {
            this(new androidx.media3.exoplayer.dash.c.a(aVar), aVar);
        }

        @Override // q8a.a
        public int[] getSupportedTypes() {
            return new int[]{0};
        }

        @vn1
        public Factory setCompositeSequenceableLoaderFactory(gn2 gn2Var) {
            this.g = (gn2) r80.checkNotNull(gn2Var, "DashMediaSource.Factory#setCompositeSequenceableLoaderFactory no longer handles null by instantiating a new DefaultCompositeSequenceableLoaderFactory. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @vn1
        public Factory setFallbackTargetLiveOffsetMs(long j) {
            this.i = j;
            return this;
        }

        @vn1
        public Factory setManifestParser(@l1b f1c.a<? extends ke3> aVar) {
            this.k = aVar;
            return this;
        }

        @vn1
        public Factory setMinLiveStartPositionUs(long j) {
            this.j = j;
            return this;
        }

        public Factory(androidx.media3.exoplayer.dash.a.InterfaceC0146a interfaceC0146a, @l1b hg3.a aVar) {
            this.c = (androidx.media3.exoplayer.dash.a.InterfaceC0146a) r80.checkNotNull(interfaceC0146a);
            this.d = aVar;
            this.f = new ip3();
            this.h = new vq3();
            this.i = 30000L;
            this.j = 5000000L;
            this.g = new lo3();
            experimentalParseSubtitlesDuringExtraction(true);
        }

        public DashMediaSource createMediaSource(ke3 ke3Var) {
            return createMediaSource(ke3Var, new h1a.c().setUri(Uri.EMPTY).setMediaId("DashMediaSource").setMimeType(hfa.v0).build());
        }

        @Override // q8a.a
        @vn1
        @Deprecated
        public Factory experimentalParseSubtitlesDuringExtraction(boolean z) {
            this.c.experimentalParseSubtitlesDuringExtraction(z);
            return this;
        }

        @Override // q8a.a
        @vn1
        public Factory experimentalSetCodecsToParseWithinGopSampleDependencies(int i) {
            this.c.experimentalSetCodecsToParseWithinGopSampleDependencies(i);
            return this;
        }

        @Override // q8a.a
        @vn1
        public Factory setCmcdConfigurationFactory(u32.c cVar) {
            this.e = (u32.c) r80.checkNotNull(cVar);
            return this;
        }

        @Override // q8a.a
        @vn1
        public Factory setDrmSessionManagerProvider(yj4 yj4Var) {
            this.f = (yj4) r80.checkNotNull(yj4Var, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // q8a.a
        @vn1
        public Factory setLoadErrorHandlingPolicy(ez8 ez8Var) {
            this.h = (ez8) r80.checkNotNull(ez8Var, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // q8a.a
        @vn1
        public Factory setSubtitleParserFactory(xpf.a aVar) {
            this.c.setSubtitleParserFactory((xpf.a) r80.checkNotNull(aVar));
            return this;
        }

        public DashMediaSource createMediaSource(ke3 ke3Var, h1a h1aVar) {
            r80.checkArgument(!ke3Var.d);
            h1a.c mimeType = h1aVar.buildUpon().setMimeType(hfa.v0);
            if (h1aVar.b == null) {
                mimeType.setUri(Uri.EMPTY);
            }
            h1a h1aVarBuild = mimeType.build();
            u32.c cVar = this.e;
            return new DashMediaSource(h1aVarBuild, ke3Var, null, null, this.c, this.g, cVar == null ? null : cVar.createCmcdConfiguration(h1aVarBuild), this.f.get(h1aVarBuild), this.h, this.i, this.j, null);
        }

        @Override // q8a.a
        public DashMediaSource createMediaSource(h1a h1aVar) {
            r80.checkNotNull(h1aVar.b);
            f1c.a le3Var = this.k;
            if (le3Var == null) {
                le3Var = new le3();
            }
            List<StreamKey> list = h1aVar.b.e;
            f1c.a lk5Var = !list.isEmpty() ? new lk5(le3Var, list) : le3Var;
            u32.c cVar = this.e;
            return new DashMediaSource(h1aVar, null, this.d, lk5Var, this.c, this.g, cVar == null ? null : cVar.createCmcdConfiguration(h1aVar), this.f.get(h1aVar), this.h, this.i, this.j, null);
        }
    }

    public class a implements b8f.b {
        public a() {
        }

        @Override // b8f.b
        public void onInitializationFailed(IOException iOException) {
            DashMediaSource.this.onUtcTimestampResolutionError(iOException);
        }

        @Override // b8f.b
        public void onInitialized() {
            DashMediaSource.this.onUtcTimestampResolved(b8f.getElapsedRealtimeOffsetMs());
        }
    }

    public static final class b extends gcg {
        public final long e;
        public final long f;
        public final long g;
        public final int h;
        public final long i;
        public final long j;
        public final long k;
        public final ke3 l;
        public final h1a m;

        @l1b
        public final h1a.g n;

        public b(long j, long j2, long j3, int i, long j4, long j5, long j6, ke3 ke3Var, h1a h1aVar, @l1b h1a.g gVar) {
            r80.checkState(ke3Var.d == (gVar != null));
            this.e = j;
            this.f = j2;
            this.g = j3;
            this.h = i;
            this.i = j4;
            this.j = j5;
            this.k = j6;
            this.l = ke3Var;
            this.m = h1aVar;
            this.n = gVar;
        }

        private long getAdjustedWindowDefaultStartPositionUs(long j) {
            qe3 index;
            long j2 = this.k;
            if (!isMovingLiveWindow(this.l)) {
                return j2;
            }
            if (j > 0) {
                j2 += j;
                if (j2 > this.j) {
                    return ij1.b;
                }
            }
            long j3 = this.i + j2;
            long periodDurationUs = this.l.getPeriodDurationUs(0);
            int i = 0;
            while (i < this.l.getPeriodCount() - 1 && j3 >= periodDurationUs) {
                j3 -= periodDurationUs;
                i++;
                periodDurationUs = this.l.getPeriodDurationUs(i);
            }
            w6c period = this.l.getPeriod(i);
            int adaptationSetIndex = period.getAdaptationSetIndex(2);
            return (adaptationSetIndex == -1 || (index = period.c.get(adaptationSetIndex).c.get(0).getIndex()) == null || index.getSegmentCount(periodDurationUs) == 0) ? j2 : (j2 + index.getTimeUs(index.getSegmentNum(j3, periodDurationUs))) - j3;
        }

        private static boolean isMovingLiveWindow(ke3 ke3Var) {
            return ke3Var.d && ke3Var.e != ij1.b && ke3Var.b == ij1.b;
        }

        @Override // defpackage.gcg
        public int getIndexOfPeriod(Object obj) {
            int iIntValue;
            if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.h) >= 0 && iIntValue < getPeriodCount()) {
                return iIntValue;
            }
            return -1;
        }

        @Override // defpackage.gcg
        public gcg.b getPeriod(int i, gcg.b bVar, boolean z) {
            r80.checkIndex(i, 0, getPeriodCount());
            return bVar.set(z ? this.l.getPeriod(i).a : null, z ? Integer.valueOf(this.h + i) : null, 0, this.l.getPeriodDurationUs(i), x8h.msToUs(this.l.getPeriod(i).b - this.l.getPeriod(0).b) - this.i);
        }

        @Override // defpackage.gcg
        public int getPeriodCount() {
            return this.l.getPeriodCount();
        }

        @Override // defpackage.gcg
        public Object getUidOfPeriod(int i) {
            r80.checkIndex(i, 0, getPeriodCount());
            return Integer.valueOf(this.h + i);
        }

        @Override // defpackage.gcg
        public gcg.d getWindow(int i, gcg.d dVar, long j) {
            r80.checkIndex(i, 0, 1);
            long adjustedWindowDefaultStartPositionUs = getAdjustedWindowDefaultStartPositionUs(j);
            Object obj = gcg.d.q;
            h1a h1aVar = this.m;
            ke3 ke3Var = this.l;
            return dVar.set(obj, h1aVar, ke3Var, this.e, this.f, this.g, true, isMovingLiveWindow(ke3Var), this.n, adjustedWindowDefaultStartPositionUs, this.j, 0, getPeriodCount() - 1, this.i);
        }

        @Override // defpackage.gcg
        public int getWindowCount() {
            return 1;
        }
    }

    public final class c implements androidx.media3.exoplayer.dash.d.b {
        private c() {
        }

        @Override // androidx.media3.exoplayer.dash.d.b
        public void onDashManifestPublishTimeExpired(long j) {
            DashMediaSource.this.u(j);
        }

        @Override // androidx.media3.exoplayer.dash.d.b
        public void onDashManifestRefreshRequested() {
            DashMediaSource.this.v();
        }

        public /* synthetic */ c(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    public static final class d implements f1c.a<Long> {
        public static final Pattern a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // f1c.a
        public Long parse(Uri uri, InputStream inputStream) throws IOException {
            String line = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8)).readLine();
            try {
                Matcher matcher = a.matcher(line);
                if (!matcher.matches()) {
                    throw b1c.createForMalformedManifest("Couldn't parse timestamp: " + line, null);
                }
                String strGroup = matcher.group(1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone(s7h.a));
                long time = simpleDateFormat.parse(strGroup).getTime();
                if (!"Z".equals(matcher.group(2))) {
                    long j = "+".equals(matcher.group(4)) ? 1L : -1L;
                    long j2 = Long.parseLong(matcher.group(5));
                    String strGroup2 = matcher.group(7);
                    time -= j * (((j2 * 60) + (TextUtils.isEmpty(strGroup2) ? 0L : Long.parseLong(strGroup2))) * 60000);
                }
                return Long.valueOf(time);
            } catch (ParseException e) {
                throw b1c.createForMalformedManifest(null, e);
            }
        }
    }

    public final class e implements pz8.b<f1c<ke3>> {
        private e() {
        }

        public /* synthetic */ e(DashMediaSource dashMediaSource, a aVar) {
            this();
        }

        @Override // pz8.b
        public void onLoadCanceled(f1c<ke3> f1cVar, long j, long j2, boolean z) {
            DashMediaSource.this.w(f1cVar, j, j2);
        }

        @Override // pz8.b
        public void onLoadCompleted(f1c<ke3> f1cVar, long j, long j2) {
            DashMediaSource.this.x(f1cVar, j, j2);
        }

        @Override // pz8.b
        public pz8.c onLoadError(f1c<ke3> f1cVar, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.y(f1cVar, j, j2, iOException, i);
        }

        @Override // pz8.b
        public void onLoadStarted(f1c<ke3> f1cVar, long j, long j2, int i) {
            DashMediaSource.this.z(f1cVar, j, j2, i);
        }
    }

    public final class g implements pz8.b<f1c<Long>> {
        private g() {
        }

        public /* synthetic */ g(DashMediaSource dashMediaSource, a aVar) {
            this();
        }

        @Override // pz8.b
        public void onLoadCanceled(f1c<Long> f1cVar, long j, long j2, boolean z) {
            DashMediaSource.this.w(f1cVar, j, j2);
        }

        @Override // pz8.b
        public void onLoadCompleted(f1c<Long> f1cVar, long j, long j2) {
            DashMediaSource.this.A(f1cVar, j, j2);
        }

        @Override // pz8.b
        public pz8.c onLoadError(f1c<Long> f1cVar, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.B(f1cVar, j, j2, iOException);
        }
    }

    public static final class h implements f1c.a<Long> {
        private h() {
        }

        public /* synthetic */ h(a aVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // f1c.a
        public Long parse(Uri uri, InputStream inputStream) throws IOException {
            return Long.valueOf(x8h.parseXsDateTime(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static {
        o1a.registerModule("media3.exoplayer.dash");
    }

    public /* synthetic */ DashMediaSource(h1a h1aVar, ke3 ke3Var, hg3.a aVar, f1c.a aVar2, androidx.media3.exoplayer.dash.a.InterfaceC0146a interfaceC0146a, gn2 gn2Var, u32 u32Var, wj4 wj4Var, ez8 ez8Var, long j, long j2, a aVar3) {
        this(h1aVar, ke3Var, aVar, aVar2, interfaceC0146a, gn2Var, u32Var, wj4Var, ez8Var, j, j2);
    }

    private static long getAvailableEndTimeInManifestUs(w6c w6cVar, long j, long j2) {
        long jMsToUs = x8h.msToUs(w6cVar.b);
        boolean zHasVideoOrAudioAdaptationSets = hasVideoOrAudioAdaptationSets(w6cVar);
        long jMin = Long.MAX_VALUE;
        for (int i = 0; i < w6cVar.c.size(); i++) {
            hh hhVar = w6cVar.c.get(i);
            List<gld> list = hhVar.c;
            int i2 = hhVar.b;
            boolean z = (i2 == 1 || i2 == 2) ? false : true;
            if ((!zHasVideoOrAudioAdaptationSets || !z) && !list.isEmpty()) {
                qe3 index = list.get(0).getIndex();
                if (index == null) {
                    return jMsToUs + j;
                }
                long availableSegmentCount = index.getAvailableSegmentCount(j, j2);
                if (availableSegmentCount == 0) {
                    return jMsToUs;
                }
                long firstAvailableSegmentNum = (index.getFirstAvailableSegmentNum(j, j2) + availableSegmentCount) - 1;
                jMin = Math.min(jMin, index.getDurationUs(firstAvailableSegmentNum, j) + index.getTimeUs(firstAvailableSegmentNum) + jMsToUs);
            }
        }
        return jMin;
    }

    private static long getAvailableStartTimeInManifestUs(w6c w6cVar, long j, long j2) {
        long jMsToUs = x8h.msToUs(w6cVar.b);
        boolean zHasVideoOrAudioAdaptationSets = hasVideoOrAudioAdaptationSets(w6cVar);
        long jMax = jMsToUs;
        for (int i = 0; i < w6cVar.c.size(); i++) {
            hh hhVar = w6cVar.c.get(i);
            List<gld> list = hhVar.c;
            int i2 = hhVar.b;
            boolean z = (i2 == 1 || i2 == 2) ? false : true;
            if ((!zHasVideoOrAudioAdaptationSets || !z) && !list.isEmpty()) {
                qe3 index = list.get(0).getIndex();
                if (index == null || index.getAvailableSegmentCount(j, j2) == 0) {
                    return jMsToUs;
                }
                jMax = Math.max(jMax, index.getTimeUs(index.getFirstAvailableSegmentNum(j, j2)) + jMsToUs);
            }
        }
        return jMax;
    }

    private static long getIntervalUntilNextManifestRefreshMs(ke3 ke3Var, long j) {
        qe3 index;
        int periodCount = ke3Var.getPeriodCount() - 1;
        w6c period = ke3Var.getPeriod(periodCount);
        long jMsToUs = x8h.msToUs(period.b);
        long periodDurationUs = ke3Var.getPeriodDurationUs(periodCount);
        long jMsToUs2 = x8h.msToUs(j);
        long jMsToUs3 = x8h.msToUs(ke3Var.a);
        long jMsToUs4 = x8h.msToUs(ke3Var.e);
        if (jMsToUs4 == ij1.b || jMsToUs4 >= 5000000) {
            jMsToUs4 = 5000000;
        }
        for (int i = 0; i < period.c.size(); i++) {
            List<gld> list = period.c.get(i).c;
            if (!list.isEmpty() && (index = list.get(0).getIndex()) != null) {
                long nextSegmentAvailableTimeUs = ((jMsToUs3 + jMsToUs) + index.getNextSegmentAvailableTimeUs(periodDurationUs, jMsToUs2)) - jMsToUs2;
                if (nextSegmentAvailableTimeUs > 0 && (nextSegmentAvailableTimeUs < jMsToUs4 - 100000 || (nextSegmentAvailableTimeUs > jMsToUs4 && nextSegmentAvailableTimeUs < jMsToUs4 + 100000))) {
                    jMsToUs4 = nextSegmentAvailableTimeUs;
                }
            }
        }
        return e89.divide(jMsToUs4, 1000L, RoundingMode.CEILING);
    }

    private long getManifestLoadRetryDelayMillis() {
        return Math.min((this.C1 - 1) * 1000, 5000);
    }

    private static boolean hasVideoOrAudioAdaptationSets(w6c w6cVar) {
        for (int i = 0; i < w6cVar.c.size(); i++) {
            int i2 = w6cVar.c.get(i).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    private static boolean isIndexExplicit(w6c w6cVar) {
        for (int i = 0; i < w6cVar.c.size(); i++) {
            qe3 index = w6cVar.c.get(i).c.get(0).getIndex();
            if (index == null || index.isExplicit()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        processManifest(false);
    }

    private void loadNtpTimeOffset() {
        b8f.initialize(this.q1, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onUtcTimestampResolutionError(IOException iOException) {
        q49.e("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.B1 = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        processManifest(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onUtcTimestampResolved(long j) {
        this.B1 = j;
        processManifest(true);
    }

    private void processManifest(boolean z) {
        long j;
        long j2;
        for (int i = 0; i < this.k1.size(); i++) {
            int iKeyAt = this.k1.keyAt(i);
            if (iKeyAt >= this.E1) {
                this.k1.valueAt(i).updateManifest(this.x1, iKeyAt - this.E1);
            }
        }
        w6c period = this.x1.getPeriod(0);
        int periodCount = this.x1.getPeriodCount() - 1;
        w6c period2 = this.x1.getPeriod(periodCount);
        long periodDurationUs = this.x1.getPeriodDurationUs(periodCount);
        long jMsToUs = x8h.msToUs(x8h.getNowUnixTimeMs(this.B1));
        long availableStartTimeInManifestUs = getAvailableStartTimeInManifestUs(period, this.x1.getPeriodDurationUs(0), jMsToUs);
        long availableEndTimeInManifestUs = getAvailableEndTimeInManifestUs(period2, periodDurationUs, jMsToUs);
        boolean z2 = this.x1.d && !isIndexExplicit(period2);
        if (z2) {
            long j3 = this.x1.f;
            if (j3 != ij1.b) {
                availableStartTimeInManifestUs = Math.max(availableStartTimeInManifestUs, availableEndTimeInManifestUs - x8h.msToUs(j3));
            }
        }
        long j4 = availableEndTimeInManifestUs - availableStartTimeInManifestUs;
        ke3 ke3Var = this.x1;
        if (ke3Var.d) {
            r80.checkState(ke3Var.a != ij1.b);
            long jMsToUs2 = (jMsToUs - x8h.msToUs(this.x1.a)) - availableStartTimeInManifestUs;
            updateLiveConfiguration(jMsToUs2, j4);
            long jUsToMs = this.x1.a + x8h.usToMs(availableStartTimeInManifestUs);
            long jMsToUs3 = jMsToUs2 - x8h.msToUs(this.u1.a);
            long jMin = Math.min(this.Z, j4 / 2);
            j = jUsToMs;
            j2 = jMsToUs3 < jMin ? jMin : jMsToUs3;
        } else {
            j = ij1.b;
            j2 = 0;
        }
        long jMsToUs4 = availableStartTimeInManifestUs - x8h.msToUs(period.b);
        ke3 ke3Var2 = this.x1;
        m(new b(ke3Var2.a, j, this.B1, this.E1, jMsToUs4, j4, j2, ke3Var2, getMediaItem(), this.x1.d ? this.u1 : null));
        if (this.C) {
            return;
        }
        this.t1.removeCallbacks(this.m1);
        if (z2) {
            this.t1.postDelayed(this.m1, getIntervalUntilNextManifestRefreshMs(this.x1, x8h.getNowUnixTimeMs(this.B1)));
        }
        if (this.y1) {
            startLoadingManifest();
            return;
        }
        if (z) {
            ke3 ke3Var3 = this.x1;
            if (ke3Var3.d) {
                long j5 = ke3Var3.e;
                if (j5 != ij1.b) {
                    if (j5 == 0) {
                        j5 = 5000;
                    }
                    scheduleManifestRefresh(Math.max(0L, (this.z1 + j5) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    private void resolveUtcTimingElement(t7h t7hVar) {
        String str = t7hVar.a;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            resolveUtcTimingElementDirect(t7hVar);
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            resolveUtcTimingElementHttp(t7hVar, new d());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            resolveUtcTimingElementHttp(t7hVar, new h(null));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            loadNtpTimeOffset();
        } else {
            onUtcTimestampResolutionError(new IOException("Unsupported UTC timing scheme"));
        }
    }

    private void resolveUtcTimingElementDirect(t7h t7hVar) {
        try {
            onUtcTimestampResolved(x8h.parseXsDateTime(t7hVar.b) - this.A1);
        } catch (b1c e2) {
            onUtcTimestampResolutionError(e2);
        }
    }

    private void resolveUtcTimingElementHttp(t7h t7hVar, f1c.a<Long> aVar) {
        startLoading(new f1c(this.p1, Uri.parse(t7hVar.b), 5, aVar), new g(this, null), 1);
    }

    private void scheduleManifestRefresh(long j) {
        this.t1.postDelayed(this.l1, j);
    }

    private <T> void startLoading(f1c<T> f1cVar, pz8.b<f1c<T>> bVar, int i) {
        this.q1.startLoading(f1cVar, bVar, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startLoadingManifest() {
        Uri uri;
        this.t1.removeCallbacks(this.l1);
        if (this.q1.hasFatalError()) {
            return;
        }
        if (this.q1.isLoading()) {
            this.y1 = true;
            return;
        }
        synchronized (this.j1) {
            uri = this.v1;
        }
        this.y1 = false;
        qg3 qg3VarBuild = new qg3.b().setUri(uri).setFlags(1).build();
        if (this.M != null) {
            w32.f objectType = new w32.f(this.M, "d").setObjectType("m");
            ke3 ke3Var = this.x1;
            if (ke3Var != null) {
                objectType.setIsLive(ke3Var.d);
            }
            qg3VarBuild = objectType.createCmcdData().addToDataSpec(qg3VarBuild);
        }
        startLoading(new f1c(this.p1, qg3VarBuild, 4, this.h1), this.i1, this.Q.getMinimumLoadableRetryCount(4));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:30:0x006d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0092  */
    /* JADX WARN: Code duplicated, block: B:48:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00be  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d7  */
    private void updateLiveConfiguration(long j, long j2) {
        long j3;
        long jMin;
        long jUsToMs;
        long j4;
        long jConstrainValue;
        long j5;
        ile ileVar;
        long j6;
        long jConstrainValue2;
        float f2;
        float f3;
        ile ileVar2;
        ile ileVar3;
        ile ileVar4;
        ke3 ke3Var;
        ile ileVar5;
        long j7;
        h1a.g gVar = getMediaItem().d;
        long jUsToMs2 = x8h.usToMs(j);
        long j8 = gVar.c;
        if (j8 == ij1.b) {
            ile ileVar6 = this.x1.j;
            if (ileVar6 != null) {
                long j9 = ileVar6.c;
                if (j9 != ij1.b) {
                    jMin = Math.min(jUsToMs2, j9);
                }
                jUsToMs = x8h.usToMs(j - j2);
                if (jUsToMs < 0 && j3 > 0) {
                    jUsToMs = 0;
                }
                j4 = this.x1.c;
                if (j4 != ij1.b) {
                    jUsToMs = Math.min(jUsToMs + j4, jUsToMs2);
                }
                jConstrainValue = jUsToMs;
                j5 = gVar.b;
                if (j5 != ij1.b) {
                    jConstrainValue = x8h.constrainValue(j5, jConstrainValue, jUsToMs2);
                } else {
                    ileVar = this.x1.j;
                    if (ileVar != null) {
                        j6 = ileVar.b;
                        if (j6 != ij1.b) {
                            jConstrainValue = x8h.constrainValue(j6, jConstrainValue, jUsToMs2);
                        }
                    }
                }
                if (jConstrainValue > j3) {
                    j3 = jConstrainValue;
                }
                jConstrainValue2 = this.u1.a;
                if (jConstrainValue2 == ij1.b) {
                    ke3Var = this.x1;
                    ileVar5 = ke3Var.j;
                    if (ileVar5 != null) {
                        j7 = ileVar5.a;
                        if (j7 != ij1.b) {
                            jConstrainValue2 = j7;
                        } else {
                            jConstrainValue2 = ke3Var.g;
                            if (jConstrainValue2 == ij1.b) {
                                jConstrainValue2 = this.Y;
                            }
                        }
                    } else {
                        jConstrainValue2 = ke3Var.g;
                        if (jConstrainValue2 == ij1.b) {
                            jConstrainValue2 = this.Y;
                        }
                    }
                }
                if (jConstrainValue2 < jConstrainValue) {
                    jConstrainValue2 = jConstrainValue;
                }
                if (jConstrainValue2 > j3) {
                    jConstrainValue2 = x8h.constrainValue(x8h.usToMs(j - Math.min(this.Z, j2 / 2)), jConstrainValue, j3);
                }
                f2 = gVar.d;
                if (f2 == -3.4028235E38f) {
                    ileVar4 = this.x1.j;
                    if (ileVar4 != null) {
                        f2 = ileVar4.d;
                    } else {
                        f2 = -3.4028235E38f;
                    }
                }
                f3 = gVar.e;
                if (f3 == -3.4028235E38f) {
                    ileVar3 = this.x1.j;
                    if (ileVar3 != null) {
                        f3 = ileVar3.e;
                    } else {
                        f3 = -3.4028235E38f;
                    }
                }
                if (f2 == -3.4028235E38f && f3 == -3.4028235E38f && ((ileVar2 = this.x1.j) == null || ileVar2.a == ij1.b)) {
                    f2 = 1.0f;
                    f3 = 1.0f;
                }
                this.u1 = new h1a.g.a().setTargetOffsetMs(jConstrainValue2).setMinOffsetMs(jConstrainValue).setMaxOffsetMs(j3).setMinPlaybackSpeed(f2).setMaxPlaybackSpeed(f3).build();
            }
            j3 = jUsToMs2;
            jUsToMs = x8h.usToMs(j - j2);
            if (jUsToMs < 0) {
                jUsToMs = 0;
            }
            j4 = this.x1.c;
            if (j4 != ij1.b) {
                jUsToMs = Math.min(jUsToMs + j4, jUsToMs2);
            }
            jConstrainValue = jUsToMs;
            j5 = gVar.b;
            if (j5 != ij1.b) {
                jConstrainValue = x8h.constrainValue(j5, jConstrainValue, jUsToMs2);
            } else {
                ileVar = this.x1.j;
                if (ileVar != null) {
                    j6 = ileVar.b;
                    if (j6 != ij1.b) {
                        jConstrainValue = x8h.constrainValue(j6, jConstrainValue, jUsToMs2);
                    }
                }
            }
            if (jConstrainValue > j3) {
                j3 = jConstrainValue;
            }
            jConstrainValue2 = this.u1.a;
            if (jConstrainValue2 == ij1.b) {
                ke3Var = this.x1;
                ileVar5 = ke3Var.j;
                if (ileVar5 != null) {
                    j7 = ileVar5.a;
                    if (j7 != ij1.b) {
                        jConstrainValue2 = j7;
                    } else {
                        jConstrainValue2 = ke3Var.g;
                        if (jConstrainValue2 == ij1.b) {
                            jConstrainValue2 = this.Y;
                        }
                    }
                } else {
                    jConstrainValue2 = ke3Var.g;
                    if (jConstrainValue2 == ij1.b) {
                        jConstrainValue2 = this.Y;
                    }
                }
            }
            if (jConstrainValue2 < jConstrainValue) {
                jConstrainValue2 = jConstrainValue;
            }
            if (jConstrainValue2 > j3) {
                jConstrainValue2 = x8h.constrainValue(x8h.usToMs(j - Math.min(this.Z, j2 / 2)), jConstrainValue, j3);
            }
            f2 = gVar.d;
            if (f2 == -3.4028235E38f) {
                ileVar4 = this.x1.j;
                if (ileVar4 != null) {
                    f2 = ileVar4.d;
                } else {
                    f2 = -3.4028235E38f;
                }
            }
            f3 = gVar.e;
            if (f3 == -3.4028235E38f) {
                ileVar3 = this.x1.j;
                if (ileVar3 != null) {
                    f3 = ileVar3.e;
                } else {
                    f3 = -3.4028235E38f;
                }
            }
            if (f2 == -3.4028235E38f) {
                f2 = 1.0f;
                f3 = 1.0f;
            }
            this.u1 = new h1a.g.a().setTargetOffsetMs(jConstrainValue2).setMinOffsetMs(jConstrainValue).setMaxOffsetMs(j3).setMinPlaybackSpeed(f2).setMaxPlaybackSpeed(f3).build();
        }
        jMin = Math.min(jUsToMs2, j8);
        j3 = jMin;
        jUsToMs = x8h.usToMs(j - j2);
        if (jUsToMs < 0) {
            jUsToMs = 0;
        }
        j4 = this.x1.c;
        if (j4 != ij1.b) {
            jUsToMs = Math.min(jUsToMs + j4, jUsToMs2);
        }
        jConstrainValue = jUsToMs;
        j5 = gVar.b;
        if (j5 != ij1.b) {
            jConstrainValue = x8h.constrainValue(j5, jConstrainValue, jUsToMs2);
        } else {
            ileVar = this.x1.j;
            if (ileVar != null) {
                j6 = ileVar.b;
                if (j6 != ij1.b) {
                    jConstrainValue = x8h.constrainValue(j6, jConstrainValue, jUsToMs2);
                }
            }
        }
        if (jConstrainValue > j3) {
            j3 = jConstrainValue;
        }
        jConstrainValue2 = this.u1.a;
        if (jConstrainValue2 == ij1.b) {
            ke3Var = this.x1;
            ileVar5 = ke3Var.j;
            if (ileVar5 != null) {
                j7 = ileVar5.a;
                if (j7 != ij1.b) {
                    jConstrainValue2 = j7;
                } else {
                    jConstrainValue2 = ke3Var.g;
                    if (jConstrainValue2 == ij1.b) {
                        jConstrainValue2 = this.Y;
                    }
                }
            } else {
                jConstrainValue2 = ke3Var.g;
                if (jConstrainValue2 == ij1.b) {
                    jConstrainValue2 = this.Y;
                }
            }
        }
        if (jConstrainValue2 < jConstrainValue) {
            jConstrainValue2 = jConstrainValue;
        }
        if (jConstrainValue2 > j3) {
            jConstrainValue2 = x8h.constrainValue(x8h.usToMs(j - Math.min(this.Z, j2 / 2)), jConstrainValue, j3);
        }
        f2 = gVar.d;
        if (f2 == -3.4028235E38f) {
            ileVar4 = this.x1.j;
            if (ileVar4 != null) {
                f2 = ileVar4.d;
            } else {
                f2 = -3.4028235E38f;
            }
        }
        f3 = gVar.e;
        if (f3 == -3.4028235E38f) {
            ileVar3 = this.x1.j;
            if (ileVar3 != null) {
                f3 = ileVar3.e;
            } else {
                f3 = -3.4028235E38f;
            }
        }
        if (f2 == -3.4028235E38f) {
            f2 = 1.0f;
            f3 = 1.0f;
        }
        this.u1 = new h1a.g.a().setTargetOffsetMs(jConstrainValue2).setMinOffsetMs(jConstrainValue).setMaxOffsetMs(j3).setMinPlaybackSpeed(f2).setMaxPlaybackSpeed(f3).build();
    }

    public void A(f1c<Long> f1cVar, long j, long j2) {
        fz8 fz8Var = new fz8(f1cVar.a, f1cVar.b, f1cVar.getUri(), f1cVar.getResponseHeaders(), j, j2, f1cVar.bytesLoaded());
        this.Q.onLoadTaskConcluded(f1cVar.a);
        this.g1.loadCompleted(fz8Var, f1cVar.c);
        onUtcTimestampResolved(f1cVar.getResult().longValue() - j);
    }

    public pz8.c B(f1c<Long> f1cVar, long j, long j2, IOException iOException) {
        this.g1.loadError(new fz8(f1cVar.a, f1cVar.b, f1cVar.getUri(), f1cVar.getResponseHeaders(), j, j2, f1cVar.bytesLoaded()), f1cVar.c, iOException, true);
        this.Q.onLoadTaskConcluded(f1cVar.a);
        onUtcTimestampResolutionError(iOException);
        return pz8.k;
    }

    @Override // defpackage.q8a
    public boolean canUpdateMediaItem(h1a h1aVar) {
        h1a mediaItem = getMediaItem();
        h1a.h hVar = (h1a.h) r80.checkNotNull(mediaItem.b);
        h1a.h hVar2 = h1aVar.b;
        return hVar2 != null && hVar2.a.equals(hVar.a) && hVar2.e.equals(hVar.e) && Objects.equals(hVar2.c, hVar.c) && mediaItem.d.equals(h1aVar.d);
    }

    @Override // defpackage.q8a
    public o4a createPeriod(q8a.b bVar, gn gnVar, long j) {
        int iIntValue = ((Integer) bVar.a).intValue() - this.E1;
        y8a.a aVarE = e(bVar);
        androidx.media3.exoplayer.dash.b bVar2 = new androidx.media3.exoplayer.dash.b(iIntValue + this.E1, this.x1, this.X, iIntValue, this.H, this.r1, this.M, this.N, b(bVar), this.Q, aVarE, this.B1, this.o1, gnVar, this.L, this.n1, i());
        this.k1.put(bVar2.a, bVar2);
        return bVar2;
    }

    @Override // defpackage.q8a
    public synchronized h1a getMediaItem() {
        return this.F1;
    }

    @Override // defpackage.dq0
    public void l(@l1b zmg zmgVar) {
        this.r1 = zmgVar;
        this.N.setPlayer(Looper.myLooper(), i());
        this.N.prepare();
        if (this.C) {
            processManifest(false);
            return;
        }
        this.p1 = this.F.createDataSource();
        this.q1 = new pz8("DashMediaSource");
        this.t1 = x8h.createHandlerForCurrentLooper();
        startLoadingManifest();
    }

    @Override // defpackage.q8a
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        this.o1.maybeThrowError();
    }

    @Override // defpackage.q8a
    public void releasePeriod(o4a o4aVar) {
        androidx.media3.exoplayer.dash.b bVar = (androidx.media3.exoplayer.dash.b) o4aVar;
        bVar.release();
        this.k1.remove(bVar.a);
    }

    @Override // defpackage.dq0
    public void releaseSourceInternal() {
        this.y1 = false;
        this.p1 = null;
        pz8 pz8Var = this.q1;
        if (pz8Var != null) {
            pz8Var.release();
            this.q1 = null;
        }
        this.z1 = 0L;
        this.A1 = 0L;
        this.v1 = this.w1;
        this.s1 = null;
        Handler handler = this.t1;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.t1 = null;
        }
        this.B1 = ij1.b;
        this.C1 = 0;
        this.D1 = ij1.b;
        this.k1.clear();
        this.X.reset();
        this.N.release();
    }

    public void replaceManifestUri(Uri uri) {
        synchronized (this.j1) {
            this.v1 = uri;
            this.w1 = uri;
        }
    }

    public void u(long j) {
        long j2 = this.D1;
        if (j2 == ij1.b || j2 < j) {
            this.D1 = j;
        }
    }

    @Override // defpackage.q8a
    public synchronized void updateMediaItem(h1a h1aVar) {
        this.F1 = h1aVar;
    }

    public void v() {
        this.t1.removeCallbacks(this.m1);
        startLoadingManifest();
    }

    public void w(f1c<?> f1cVar, long j, long j2) {
        fz8 fz8Var = new fz8(f1cVar.a, f1cVar.b, f1cVar.getUri(), f1cVar.getResponseHeaders(), j, j2, f1cVar.bytesLoaded());
        this.Q.onLoadTaskConcluded(f1cVar.a);
        this.g1.loadCanceled(fz8Var, f1cVar.c);
    }

    public void x(f1c<ke3> f1cVar, long j, long j2) {
        fz8 fz8Var = new fz8(f1cVar.a, f1cVar.b, f1cVar.getUri(), f1cVar.getResponseHeaders(), j, j2, f1cVar.bytesLoaded());
        this.Q.onLoadTaskConcluded(f1cVar.a);
        this.g1.loadCompleted(fz8Var, f1cVar.c);
        ke3 result = f1cVar.getResult();
        ke3 ke3Var = this.x1;
        int periodCount = ke3Var == null ? 0 : ke3Var.getPeriodCount();
        long j3 = result.getPeriod(0).b;
        int i = 0;
        while (i < periodCount && this.x1.getPeriod(i).b < j3) {
            i++;
        }
        if (result.d) {
            if (periodCount - i > result.getPeriodCount()) {
                q49.w("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j4 = this.D1;
                if (j4 == ij1.b || result.h * 1000 > j4) {
                    this.C1 = 0;
                } else {
                    q49.w("DashMediaSource", "Loaded stale dynamic manifest: " + result.h + ", " + this.D1);
                }
            }
            int i2 = this.C1;
            this.C1 = i2 + 1;
            if (i2 < this.Q.getMinimumLoadableRetryCount(f1cVar.c)) {
                scheduleManifestRefresh(getManifestLoadRetryDelayMillis());
                return;
            } else {
                this.s1 = new me3();
                return;
            }
        }
        this.x1 = result;
        this.y1 = result.d & this.y1;
        this.z1 = j - j2;
        this.A1 = j;
        this.E1 += i;
        synchronized (this.j1) {
            try {
                if (f1cVar.b.a.equals(this.v1) || (this.M != null && w32.removeFromUri(f1cVar.b.a).equals(this.v1))) {
                    Uri uriRemoveFromUri = this.x1.k;
                    if (uriRemoveFromUri == null) {
                        uriRemoveFromUri = w32.removeFromUri(f1cVar.getUri());
                    }
                    this.v1 = uriRemoveFromUri;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ke3 ke3Var2 = this.x1;
        if (!ke3Var2.d || this.B1 != ij1.b) {
            processManifest(true);
            return;
        }
        t7h t7hVar = ke3Var2.i;
        if (t7hVar != null) {
            resolveUtcTimingElement(t7hVar);
        } else {
            loadNtpTimeOffset();
        }
    }

    public pz8.c y(f1c<ke3> f1cVar, long j, long j2, IOException iOException, int i) {
        fz8 fz8Var = new fz8(f1cVar.a, f1cVar.b, f1cVar.getUri(), f1cVar.getResponseHeaders(), j, j2, f1cVar.bytesLoaded());
        long retryDelayMsFor = this.Q.getRetryDelayMsFor(new ez8.d(fz8Var, new p1a(f1cVar.c), iOException, i));
        pz8.c cVarCreateRetryAction = retryDelayMsFor == ij1.b ? pz8.l : pz8.createRetryAction(false, retryDelayMsFor);
        boolean zIsRetry = cVarCreateRetryAction.isRetry();
        this.g1.loadError(fz8Var, f1cVar.c, iOException, !zIsRetry);
        if (!zIsRetry) {
            this.Q.onLoadTaskConcluded(f1cVar.a);
        }
        return cVarCreateRetryAction;
    }

    public void z(f1c<ke3> f1cVar, long j, long j2, int i) {
        this.g1.loadStarted(i == 0 ? new fz8(f1cVar.a, f1cVar.b, j) : new fz8(f1cVar.a, f1cVar.b, f1cVar.getUri(), f1cVar.getResponseHeaders(), j, j2, f1cVar.bytesLoaded()), f1cVar.c, i);
    }

    public final class f implements qz8 {
        public f() {
        }

        private void maybeThrowManifestError() throws IOException {
            if (DashMediaSource.this.s1 != null) {
                throw DashMediaSource.this.s1;
            }
        }

        @Override // defpackage.qz8
        public void maybeThrowError() throws IOException {
            DashMediaSource.this.q1.maybeThrowError();
            maybeThrowManifestError();
        }

        @Override // defpackage.qz8
        public void maybeThrowError(int i) throws IOException {
            DashMediaSource.this.q1.maybeThrowError(i);
            maybeThrowManifestError();
        }
    }

    private DashMediaSource(h1a h1aVar, @l1b ke3 ke3Var, @l1b hg3.a aVar, @l1b f1c.a<? extends ke3> aVar2, androidx.media3.exoplayer.dash.a.InterfaceC0146a interfaceC0146a, gn2 gn2Var, @l1b u32 u32Var, wj4 wj4Var, ez8 ez8Var, long j, long j2) {
        this.F1 = h1aVar;
        this.u1 = h1aVar.d;
        this.v1 = ((h1a.h) r80.checkNotNull(h1aVar.b)).a;
        this.w1 = h1aVar.b.a;
        this.x1 = ke3Var;
        this.F = aVar;
        this.h1 = aVar2;
        this.H = interfaceC0146a;
        this.M = u32Var;
        this.N = wj4Var;
        this.Q = ez8Var;
        this.Y = j;
        this.Z = j2;
        this.L = gn2Var;
        this.X = new rs0();
        boolean z = ke3Var != null;
        this.C = z;
        a aVar3 = null;
        this.g1 = e(null);
        this.j1 = new Object();
        this.k1 = new SparseArray<>();
        this.n1 = new c(this, aVar3);
        this.D1 = ij1.b;
        this.B1 = ij1.b;
        if (!z) {
            this.i1 = new e(this, aVar3);
            this.o1 = new f();
            this.l1 = new Runnable() { // from class: oe3
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.startLoadingManifest();
                }
            };
            this.m1 = new Runnable() { // from class: pe3
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$new$0();
                }
            };
            return;
        }
        r80.checkState(true ^ ke3Var.d);
        this.i1 = null;
        this.l1 = null;
        this.m1 = null;
        this.o1 = new qz8.a();
    }
}
