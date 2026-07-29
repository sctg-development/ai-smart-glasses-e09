package androidx.media3.exoplayer.offline;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.SparseIntArray;
import androidx.media3.exoplayer.k;
import androidx.media3.exoplayer.offline.c;
import androidx.media3.exoplayer.s;
import defpackage.bhg;
import defpackage.br3;
import defpackage.dhg;
import defpackage.dxc;
import defpackage.ehg;
import defpackage.f4h;
import defpackage.gcg;
import defpackage.gn;
import defpackage.h1a;
import defpackage.hg3;
import defpackage.i3h;
import defpackage.ihg;
import defpackage.ij1;
import defpackage.kg9;
import defpackage.l1b;
import defpackage.l45;
import defpackage.lbe;
import defpackage.lgg;
import defpackage.lz9;
import defpackage.mjd;
import defpackage.mz9;
import defpackage.ns0;
import defpackage.o4a;
import defpackage.p15;
import defpackage.pgg;
import defpackage.pjd;
import defpackage.q49;
import defpackage.q8a;
import defpackage.qk7;
import defpackage.qqf;
import defpackage.qs3;
import defpackage.r80;
import defpackage.rk3;
import defpackage.su4;
import defpackage.u85;
import defpackage.uic;
import defpackage.vn1;
import defpackage.wfd;
import defpackage.wj4;
import defpackage.wmd;
import defpackage.x88;
import defpackage.x8h;
import defpackage.xgg;
import defpackage.xn0;
import defpackage.xu3;
import defpackage.yj4;
import defpackage.zgg;
import defpackage.zmg;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class c {
    public static final xu3.e r;

    @Deprecated
    public static final xu3.e s;
    public static final int t = 0;
    public static final int u = 1;
    public static final int v = 2;
    public static final String w = "DownloadHelper";
    public final h1a.h a;

    @l1b
    public final q8a b;
    public final int c;
    public final xu3 d;
    public final mjd e;
    public final boolean f;
    public final SparseIntArray g;
    public final Handler h;
    public final gcg.d i;
    public boolean j;
    public boolean k;
    public b l;
    public g m;
    public pgg[] n;
    public kg9.a[] o;
    public List<l45>[][] p;
    public List<l45>[][] q;

    public interface b {
        void onPrepareError(c cVar, IOException iOException);

        void onPrepared(c cVar, boolean z);
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.offline.c$c, reason: collision with other inner class name */
    public static final class C0152c extends ns0 {

        /* JADX INFO: renamed from: androidx.media3.exoplayer.offline.c$c$a */
        public static final class a implements l45.b {
            private a() {
            }

            @Override // l45.b
            public l45[] createTrackSelections(l45.a[] aVarArr, xn0 xn0Var, q8a.b bVar, gcg gcgVar) {
                l45[] l45VarArr = new l45[aVarArr.length];
                for (int i = 0; i < aVarArr.length; i++) {
                    l45.a aVar = aVarArr[i];
                    l45VarArr[i] = aVar == null ? null : new C0152c(aVar.a, aVar.b);
                }
                return l45VarArr;
            }
        }

        public C0152c(lgg lggVar, int[] iArr) {
            super(lggVar, iArr);
        }

        @Override // defpackage.l45
        public int getSelectedIndex() {
            return 0;
        }

        @Override // defpackage.l45
        @l1b
        public Object getSelectionData() {
            return null;
        }

        @Override // defpackage.l45
        public int getSelectionReason() {
            return 0;
        }

        @Override // defpackage.l45
        public void updateSelectedTrack(long j, long j2, long j3, List<? extends lz9> list, mz9[] mz9VarArr) {
        }
    }

    public static final class e implements xn0 {
        private e() {
        }

        @Override // defpackage.xn0
        public void addEventListener(Handler handler, xn0.a aVar) {
        }

        @Override // defpackage.xn0
        public long getBitrateEstimate() {
            return 0L;
        }

        @Override // defpackage.xn0
        @l1b
        public zmg getTransferListener() {
            return null;
        }

        @Override // defpackage.xn0
        public void removeEventListener(xn0.a aVar) {
        }
    }

    public static class f extends IOException {
    }

    public static final class g implements q8a.c, dxc.c, o4a.a, Handler.Callback {
        public static final int M = 1;
        public static final int N = 2;
        public static final int Q = 3;
        public static final int X = 4;
        public static final int Y = 1;
        public static final int Z = 2;
        public gcg C;
        public lbe F;
        public o4a[] H;
        public boolean L;
        public final q8a a;
        public final c b;
        public final gn c = new rk3(true, 65536);
        public final ArrayList<o4a> d = new ArrayList<>();
        public final Handler e = x8h.createHandlerForCurrentOrMainLooper(new Handler.Callback() { // from class: re4
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.a.handleDownloadHelperCallbackMessage(message);
            }
        });
        public final HandlerThread f;
        public final Handler m;

        public g(q8a q8aVar, c cVar) {
            this.a = q8aVar;
            this.b = cVar;
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadHelper");
            this.f = handlerThread;
            handlerThread.start();
            Handler handlerCreateHandler = x8h.createHandler(handlerThread.getLooper(), this);
            this.m = handlerCreateHandler;
            handlerCreateHandler.sendEmptyMessage(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean handleDownloadHelperCallbackMessage(Message message) {
            if (this.L) {
                return false;
            }
            int i = message.what;
            if (i == 1) {
                try {
                    this.b.onMediaPrepared();
                } catch (p15 e) {
                    this.e.obtainMessage(2, new IOException(e)).sendToTarget();
                }
                return true;
            }
            if (i != 2) {
                return false;
            }
            release();
            this.b.onMediaPreparationFailed((IOException) x8h.castNonNull(message.obj));
            return true;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                q8a q8aVar = this.a;
                if (q8aVar instanceof dxc) {
                    ((dxc) q8aVar).setListener(this);
                }
                this.a.prepareSource(this, null, uic.d);
                this.m.sendEmptyMessage(2);
                return true;
            }
            int i2 = 0;
            if (i == 2) {
                try {
                    if (this.H == null) {
                        this.a.maybeThrowSourceInfoRefreshError();
                    } else {
                        while (i2 < this.d.size()) {
                            this.d.get(i2).maybeThrowPrepareError();
                            i2++;
                        }
                    }
                    this.m.sendEmptyMessageDelayed(2, 100L);
                } catch (IOException e) {
                    this.e.obtainMessage(2, e).sendToTarget();
                }
                return true;
            }
            if (i == 3) {
                o4a o4aVar = (o4a) message.obj;
                if (this.d.contains(o4aVar)) {
                    o4aVar.continueLoading(new k.b().setPlaybackPositionUs(0L).build());
                }
                return true;
            }
            if (i != 4) {
                return false;
            }
            o4a[] o4aVarArr = this.H;
            if (o4aVarArr != null) {
                int length = o4aVarArr.length;
                while (i2 < length) {
                    this.a.releasePeriod(o4aVarArr[i2]);
                    i2++;
                }
            }
            q8a q8aVar2 = this.a;
            if (q8aVar2 instanceof dxc) {
                ((dxc) q8aVar2).clearListener();
            }
            this.a.releaseSource(this);
            this.m.removeCallbacksAndMessages(null);
            this.f.quit();
            return true;
        }

        @Override // o4a.a
        public void onPrepared(o4a o4aVar) {
            this.d.remove(o4aVar);
            if (this.d.isEmpty()) {
                this.m.removeMessages(2);
                this.e.sendEmptyMessage(1);
            }
        }

        @Override // dxc.c
        public void onSeekMap(q8a q8aVar, lbe lbeVar) {
            this.F = lbeVar;
        }

        @Override // q8a.c
        public void onSourceInfoRefreshed(q8a q8aVar, gcg gcgVar) {
            o4a[] o4aVarArr;
            if (this.C != null) {
                return;
            }
            if (gcgVar.getWindow(0, new gcg.d()).isLive()) {
                this.e.obtainMessage(2, new f()).sendToTarget();
                return;
            }
            this.C = gcgVar;
            this.H = new o4a[gcgVar.getPeriodCount()];
            int i = 0;
            while (true) {
                o4aVarArr = this.H;
                if (i >= o4aVarArr.length) {
                    break;
                }
                o4a o4aVarCreatePeriod = this.a.createPeriod(new q8a.b(gcgVar.getUidOfPeriod(i)), this.c, 0L);
                this.H[i] = o4aVarCreatePeriod;
                this.d.add(o4aVarCreatePeriod);
                i++;
            }
            for (o4a o4aVar : o4aVarArr) {
                o4aVar.prepare(this, 0L);
            }
        }

        public void release() {
            if (this.L) {
                return;
            }
            this.L = true;
            this.m.sendEmptyMessage(4);
        }

        @Override // bge.a
        public void onContinueLoadingRequested(o4a o4aVar) {
            if (this.d.contains(o4aVar)) {
                this.m.obtainMessage(3, o4aVar).sendToTarget();
            }
        }
    }

    public static final class h implements mjd {
        public final s[] a;

        @Override // defpackage.mjd
        public s[] getRendererCapabilities() {
            return this.a;
        }

        @Override // defpackage.mjd
        public void release() {
        }

        @Override // defpackage.mjd
        public int size() {
            return this.a.length;
        }

        private h(s[] sVarArr) {
            this.a = sVarArr;
        }
    }

    static {
        xu3.e eVarBuild = xu3.e.H0.buildUpon().setForceHighestSupportedBitrate(true).setConstrainAudioChannelCountToDeviceCapabilities(false).build();
        r = eVarBuild;
        s = eVarBuild;
    }

    public c(h1a h1aVar, @l1b q8a q8aVar, zgg zggVar, mjd mjdVar) {
        this(h1aVar, q8aVar, zggVar, mjdVar, false);
    }

    @wmd({"trackGroupArrays", "trackSelectionsByPeriodAndRenderer", "mediaPreparer", "mediaPreparer.timeline"})
    private void addTrackSelectionInternal(int i, zgg zggVar) throws p15 {
        this.d.setParameters(zggVar);
        runTrackSelection(i);
        i3h<xgg> it = zggVar.D.values().iterator();
        while (it.hasNext()) {
            this.d.setParameters(zggVar.buildUpon().setOverrideForType(it.next()).build());
            runTrackSelection(i);
        }
    }

    @su4({"mediaPreparer", "mediaPreparer.timeline", "mediaPreparer.mediaPeriods"})
    private void assertPreparedWithMedia() {
        r80.checkState(this.c != 0);
        r80.checkState(this.j);
    }

    @su4({"trackGroupArrays", "mappedTrackInfos", "trackSelectionsByPeriodAndRenderer", "immutableTrackSelectionsByPeriodAndRenderer", "mediaPreparer", "mediaPreparer.timeline", "mediaPreparer.mediaPeriods"})
    private void assertPreparedWithNonProgressiveSourceAndTracksSelected() {
        r80.checkState(this.c == 2);
        r80.checkState(this.j);
        r80.checkState(this.k);
    }

    @su4({"mediaPreparer", "mediaPreparer.timeline", "mediaPreparer.seekMap", "mediaPreparer.mediaPeriods"})
    private void assertPreparedWithProgressiveSource() {
        r80.checkState(this.c == 1);
        r80.checkState(this.j);
    }

    public static q8a createMediaSource(DownloadRequest downloadRequest, hg3.a aVar) {
        return createMediaSource(downloadRequest, aVar, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q8a createMediaSourceInternal(h1a h1aVar, hg3.a aVar, @l1b final wj4 wj4Var, @l1b qqf<wfd> qqfVar) {
        q8a.a br3Var;
        dxc.b bVar;
        if (isProgressive((h1a.h) r80.checkNotNull(h1aVar.b))) {
            bVar = new dxc.b(aVar);
            if (qqfVar != null) {
                br3Var = bVar;
                bVar.setDownloadExecutor(qqfVar);
                br3Var = bVar;
            }
        } else {
            br3Var = new br3(aVar, u85.a);
        }
        if (wj4Var != null) {
            br3Var.setDrmSessionManagerProvider(new yj4() { // from class: me4
                @Override // defpackage.yj4
                public final wj4 get(h1a h1aVar2) {
                    return c.lambda$createMediaSourceInternal$4(wj4Var, h1aVar2);
                }
            });
        }
        return br3Var.createMediaSource(h1aVar);
    }

    @Deprecated
    public static c forMediaItem(Context context, h1a h1aVar) {
        r80.checkArgument(isProgressive((h1a.h) r80.checkNotNull(h1aVar.b)));
        return new d().create(h1aVar);
    }

    @Deprecated
    public static xu3.e getDefaultTrackSelectorParameters(Context context) {
        return r;
    }

    private DownloadRequest.b getDownloadRequestBuilder(String str, @l1b byte[] bArr) {
        DownloadRequest.b mimeType = new DownloadRequest.b(str, this.a.a).setMimeType(this.a.b);
        h1a.f fVar = this.a.c;
        DownloadRequest.b data = mimeType.setKeySetId(fVar != null ? fVar.getKeySetId() : null).setCustomCacheKey(this.a.f).setData(bArr);
        if (this.c == 2) {
            assertPreparedWithNonProgressiveSourceAndTracksSelected();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int length = this.p.length;
            for (int i = 0; i < length; i++) {
                arrayList2.clear();
                int length2 = this.p[i].length;
                for (int i2 = 0; i2 < length2; i2++) {
                    arrayList2.addAll(this.p[i][i2]);
                }
                arrayList.addAll(this.m.H[i].getStreamKeys(arrayList2));
            }
            data.setStreamKeys(arrayList);
        }
        return data;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isProgressive(h1a.h hVar) {
        return x8h.inferContentTypeForUriAndMimeType(hVar.a, hVar.b) == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ wj4 lambda$createMediaSourceInternal$4(wj4 wj4Var, h1a h1aVar) {
        return wj4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onMediaPreparationFailed$3(IOException iOException) {
        ((b) r80.checkNotNull(this.l)).onPrepareError(this, iOException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onMediaPrepared$2(boolean z) {
        ((b) r80.checkNotNull(this.l)).onPrepared(this, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepare$1(b bVar) {
        bVar.onPrepared(this, false);
    }

    private static void logTrackSelectorResult(int i, ehg ehgVar) {
        q49.d(w, "Track selections changed, period index: " + i + ", tracks [");
        qk7<ihg.a> groups = ehgVar.d.getGroups();
        for (int i2 = 0; i2 < groups.size(); i2++) {
            ihg.a aVar = groups.get(i2);
            q49.d(w, "  group [");
            for (int i3 = 0; i3 < aVar.a; i3++) {
                String str = aVar.isTrackSelected(i3) ? "[X]" : "[ ]";
                q49.d(w, x88.a + str + " Track:" + i3 + ", " + androidx.media3.common.a.toLogString(aVar.getTrackFormat(i3)) + ", supported=" + x8h.getFormatSupportString(aVar.getTrackSupport(i3)));
            }
            q49.d(w, "  ]");
        }
        q49.d(w, "]");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMediaPreparationFailed(final IOException iOException) {
        ((Handler) r80.checkNotNull(this.h)).post(new Runnable() { // from class: oe4
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onMediaPreparationFailed$3(iOException);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMediaPrepared() throws p15 {
        r80.checkNotNull(this.m);
        r80.checkNotNull(this.m.H);
        r80.checkNotNull(this.m.C);
        int i = this.c;
        final boolean z = false;
        if (i == 2) {
            int length = this.m.H.length;
            int size = this.e.size();
            this.p = (List[][]) Array.newInstance((Class<?>) List.class, length, size);
            this.q = (List[][]) Array.newInstance((Class<?>) List.class, length, size);
            for (int i2 = 0; i2 < length; i2++) {
                for (int i3 = 0; i3 < size; i3++) {
                    this.p[i2][i3] = new ArrayList();
                    this.q[i2][i3] = Collections.unmodifiableList(this.p[i2][i3]);
                }
            }
            this.n = new pgg[length];
            this.o = new kg9.a[length];
            for (int i4 = 0; i4 < length; i4++) {
                this.n[i4] = this.m.H[i4].getTrackGroups();
                this.d.onSelectionActivated(runTrackSelection(i4).e);
                this.o[i4] = (kg9.a) r80.checkNotNull(this.d.getCurrentMappedTrackInfo());
            }
            setPreparedWithNonProgressiveSourceAndTracksSelected();
            z = true;
        } else {
            r80.checkState(i == 1);
            r80.checkNotNull(this.m.F);
            setPreparedWithProgressiveSource();
        }
        ((Handler) r80.checkNotNull(this.h)).post(new Runnable() { // from class: ne4
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onMediaPrepared$2(z);
            }
        });
    }

    private void populateDownloadRequestBuilderWithByteRange(DownloadRequest.b bVar, long j, long j2) {
        long jMsToUs;
        assertPreparedWithProgressiveSource();
        gcg gcgVar = this.m.C;
        gcg.d dVar = new gcg.d();
        gcg.b bVar2 = new gcg.b();
        long jLongValue = ((Long) gcgVar.getPeriodPositionUs(dVar, bVar2, 0, x8h.msToUs(j)).second).longValue();
        if (j2 != ij1.b) {
            jMsToUs = x8h.msToUs(j2) + jLongValue;
            long j3 = bVar2.d;
            if (j3 != ij1.b) {
                jMsToUs = Math.min(jMsToUs, j3 - 1);
            }
        } else {
            jMsToUs = -9223372036854775807L;
        }
        lbe lbeVar = this.m.F;
        if (!lbeVar.isSeekable()) {
            q49.w(w, "Cannot set download byte range for progressive stream that is unseekable");
            return;
        }
        long j4 = lbeVar.getSeekPoints(jLongValue).a.b;
        long j5 = -1;
        if (jMsToUs != ij1.b) {
            long j6 = lbeVar.getSeekPoints(jMsToUs).b.b;
            if (jLongValue == jMsToUs || j4 != j6) {
                j5 = j6 - j4;
            }
        }
        bVar.setByteRange(j4, j5);
    }

    private void populateDownloadRequestBuilderWithDownloadRange(DownloadRequest.b bVar, long j, long j2) {
        int i = this.c;
        if (i == 1) {
            populateDownloadRequestBuilderWithByteRange(bVar, j, j2);
        } else {
            if (i != 2) {
                return;
            }
            populateDownloadRequestBuilderWithTimeRange(bVar, j, j2);
        }
    }

    private void populateDownloadRequestBuilderWithTimeRange(DownloadRequest.b bVar, long j, long j2) {
        assertPreparedWithNonProgressiveSourceAndTracksSelected();
        gcg.d window = this.m.C.getWindow(0, new gcg.d());
        long defaultPositionUs = j == ij1.b ? window.getDefaultPositionUs() : x8h.msToUs(j);
        long durationUs = window.getDurationUs();
        long jMsToUs = j2 == ij1.b ? durationUs : x8h.msToUs(j2);
        if (durationUs != ij1.b) {
            defaultPositionUs = Math.min(defaultPositionUs, durationUs);
            jMsToUs = Math.min(jMsToUs, durationUs - defaultPositionUs);
        }
        bVar.setTimeRange(defaultPositionUs, jMsToUs);
    }

    @wmd({"trackGroupArrays", "trackSelectionsByPeriodAndRenderer", "mediaPreparer", "mediaPreparer.timeline"})
    private ehg runTrackSelection(int i) throws p15 {
        ehg ehgVarSelectTracks = this.d.selectTracks(this.e.getRendererCapabilities(), this.n[i], new q8a.b(this.m.C.getUidOfPeriod(i)), this.m.C);
        for (int i2 = 0; i2 < ehgVarSelectTracks.a; i2++) {
            l45 l45Var = ehgVarSelectTracks.c[i2];
            if (l45Var != null) {
                List<l45> list = this.p[i][i2];
                int i3 = 0;
                while (true) {
                    if (i3 >= list.size()) {
                        list.add(l45Var);
                        break;
                    }
                    l45 l45Var2 = list.get(i3);
                    if (l45Var2.getTrackGroup().equals(l45Var.getTrackGroup())) {
                        this.g.clear();
                        for (int i4 = 0; i4 < l45Var2.length(); i4++) {
                            this.g.put(l45Var2.getIndexInTrackGroup(i4), 0);
                        }
                        for (int i5 = 0; i5 < l45Var.length(); i5++) {
                            this.g.put(l45Var.getIndexInTrackGroup(i5), 0);
                        }
                        int[] iArr = new int[this.g.size()];
                        for (int i6 = 0; i6 < this.g.size(); i6++) {
                            iArr[i6] = this.g.keyAt(i6);
                        }
                        list.set(i3, new C0152c(l45Var2.getTrackGroup(), iArr));
                        break;
                    }
                    i3++;
                }
            }
        }
        if (this.f) {
            logTrackSelectorResult(i, ehgVarSelectTracks);
        }
        return ehgVarSelectTracks;
    }

    @wmd({"trackGroupArrays", "mappedTrackInfos", "trackSelectionsByPeriodAndRenderer", "immutableTrackSelectionsByPeriodAndRenderer", "mediaPreparer", "mediaPreparer.timeline", "mediaPreparer.mediaPeriods"})
    private void setPreparedWithNonProgressiveSourceAndTracksSelected() {
        this.j = true;
        this.k = true;
    }

    @wmd({"mediaPreparer", "mediaPreparer.timeline", "mediaPreparer.seekMap", "mediaPreparer.mediaPeriods"})
    private void setPreparedWithProgressiveSource() {
        this.j = true;
    }

    public void addAudioLanguagesToSelection(String... strArr) {
        try {
            assertPreparedWithNonProgressiveSourceAndTracksSelected();
            xu3.e.a aVarBuildUpon = r.buildUpon();
            aVarBuildUpon.setForceHighestSupportedBitrate(true);
            for (s sVar : this.e.getRendererCapabilities()) {
                int trackType = sVar.getTrackType();
                aVarBuildUpon.setTrackTypeDisabled(trackType, trackType != 1);
            }
            int periodCount = getPeriodCount();
            for (String str : strArr) {
                zgg zggVarBuild = aVarBuildUpon.setPreferredAudioLanguage(str).build();
                for (int i = 0; i < periodCount; i++) {
                    addTrackSelectionInternal(i, zggVarBuild);
                }
            }
        } catch (p15 e2) {
            throw new IllegalStateException(e2);
        }
    }

    public void addTextLanguagesToSelection(boolean z, String... strArr) {
        try {
            assertPreparedWithNonProgressiveSourceAndTracksSelected();
            xu3.e.a aVarBuildUpon = r.buildUpon();
            aVarBuildUpon.setSelectUndeterminedTextLanguage(z);
            aVarBuildUpon.setForceHighestSupportedBitrate(true);
            for (s sVar : this.e.getRendererCapabilities()) {
                int trackType = sVar.getTrackType();
                aVarBuildUpon.setTrackTypeDisabled(trackType, trackType != 3);
            }
            int periodCount = getPeriodCount();
            for (String str : strArr) {
                zgg zggVarBuild = aVarBuildUpon.setPreferredTextLanguage(str).build();
                for (int i = 0; i < periodCount; i++) {
                    addTrackSelectionInternal(i, zggVarBuild);
                }
            }
        } catch (p15 e2) {
            throw new IllegalStateException(e2);
        }
    }

    public void addTrackSelection(int i, zgg zggVar) {
        try {
            assertPreparedWithNonProgressiveSourceAndTracksSelected();
            addTrackSelectionInternal(i, zggVar);
        } catch (p15 e2) {
            throw new IllegalStateException(e2);
        }
    }

    public void addTrackSelectionForSingleRenderer(int i, int i2, xu3.e eVar, List<xu3.g> list) {
        try {
            assertPreparedWithNonProgressiveSourceAndTracksSelected();
            xu3.e.a aVarBuildUpon = eVar.buildUpon();
            int i3 = 0;
            while (i3 < this.o[i].getRendererCount()) {
                aVarBuildUpon.setRendererDisabled(i3, i3 != i2);
                i3++;
            }
            if (list.isEmpty()) {
                addTrackSelectionInternal(i, aVarBuildUpon.build());
                return;
            }
            pgg trackGroups = this.o[i].getTrackGroups(i2);
            for (int i4 = 0; i4 < list.size(); i4++) {
                aVarBuildUpon.setSelectionOverride(i2, trackGroups, list.get(i4));
                addTrackSelectionInternal(i, aVarBuildUpon.build());
            }
        } catch (p15 e2) {
            throw new IllegalStateException(e2);
        }
    }

    public void clearTrackSelections(int i) {
        assertPreparedWithNonProgressiveSourceAndTracksSelected();
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            this.p[i][i2].clear();
        }
    }

    public DownloadRequest getDownloadRequest(@l1b byte[] bArr) {
        return getDownloadRequest(this.a.a.toString(), bArr);
    }

    @l1b
    public Object getManifest() {
        if (this.c == 0) {
            return null;
        }
        assertPreparedWithMedia();
        if (this.m.C.getWindowCount() > 0) {
            return this.m.C.getWindow(0, this.i).d;
        }
        return null;
    }

    public kg9.a getMappedTrackInfo(int i) {
        assertPreparedWithNonProgressiveSourceAndTracksSelected();
        return this.o[i];
    }

    public int getPeriodCount() {
        if (this.c == 0) {
            return 0;
        }
        assertPreparedWithMedia();
        return this.m.H.length;
    }

    public pgg getTrackGroups(int i) {
        assertPreparedWithNonProgressiveSourceAndTracksSelected();
        return this.n[i];
    }

    public List<l45> getTrackSelections(int i, int i2) {
        assertPreparedWithNonProgressiveSourceAndTracksSelected();
        return this.q[i][i2];
    }

    public ihg getTracks(int i) {
        assertPreparedWithNonProgressiveSourceAndTracksSelected();
        return bhg.buildTracks(this.o[i], this.q[i]);
    }

    public void prepare(final b bVar) {
        r80.checkState(this.l == null);
        this.l = bVar;
        if (this.c != 0) {
            this.m = new g((q8a) r80.checkNotNull(this.b), this);
        } else {
            this.h.post(new Runnable() { // from class: pe4
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$prepare$1(bVar);
                }
            });
        }
    }

    public void release() {
        g gVar = this.m;
        if (gVar != null) {
            gVar.release();
        }
        this.d.release();
        this.e.release();
    }

    public void replaceTrackSelections(int i, zgg zggVar) {
        try {
            assertPreparedWithNonProgressiveSourceAndTracksSelected();
            clearTrackSelections(i);
            addTrackSelectionInternal(i, zggVar);
        } catch (p15 e2) {
            throw new IllegalStateException(e2);
        }
    }

    public c(h1a h1aVar, @l1b q8a q8aVar, zgg zggVar, mjd mjdVar, boolean z) {
        this.a = (h1a.h) r80.checkNotNull(h1aVar.b);
        this.b = q8aVar;
        this.c = q8aVar == null ? 0 : q8aVar instanceof dxc ? 1 : 2;
        xu3 xu3Var = new xu3(zggVar, new C0152c.a());
        this.d = xu3Var;
        this.e = mjdVar;
        this.f = z;
        this.g = new SparseIntArray();
        xu3Var.init(new dhg.b() { // from class: qe4
            @Override // dhg.b
            public final void onTrackSelectionsInvalidated() {
                c.lambda$new$0();
            }
        }, new e());
        this.h = x8h.createHandlerForCurrentOrMainLooper();
        this.i = new gcg.d();
    }

    public static q8a createMediaSource(DownloadRequest downloadRequest, hg3.a aVar, @l1b wj4 wj4Var) {
        return createMediaSourceInternal(downloadRequest.toMediaItem(), aVar, wj4Var, null);
    }

    public DownloadRequest getDownloadRequest(@l1b byte[] bArr, long j, long j2) {
        return getDownloadRequest(this.a.a.toString(), bArr, j, j2);
    }

    @Deprecated
    public static c forMediaItem(Context context, h1a h1aVar, hg3.a aVar) {
        return new d().setDataSourceFactory(aVar).create(h1aVar);
    }

    public DownloadRequest getDownloadRequest(String str, @l1b byte[] bArr) {
        return getDownloadRequestBuilder(str, bArr).build();
    }

    @Deprecated
    public static c forMediaItem(Context context, h1a h1aVar, hg3.a aVar, boolean z) {
        return new d().setDataSourceFactory(aVar).setDebugLoggingEnabled(z).create(h1aVar);
    }

    public DownloadRequest getDownloadRequest(String str, @l1b byte[] bArr, long j, long j2) {
        DownloadRequest.b downloadRequestBuilder = getDownloadRequestBuilder(str, bArr);
        assertPreparedWithMedia();
        populateDownloadRequestBuilderWithDownloadRange(downloadRequestBuilder, j, j2);
        return downloadRequestBuilder.build();
    }

    @Deprecated
    public static c forMediaItem(Context context, h1a h1aVar, @l1b pjd pjdVar, @l1b hg3.a aVar) {
        return new d().setDataSourceFactory(aVar).setRenderersFactory(pjdVar).create(h1aVar);
    }

    public static final class d {

        @l1b
        public hg3.a a;

        @l1b
        public pjd b;

        @l1b
        public wj4 d;
        public boolean f;
        public zgg c = c.r;

        @l1b
        public qqf<wfd> e = null;

        public c create(h1a h1aVar) {
            boolean zIsProgressive = c.isProgressive((h1a.h) r80.checkNotNull(h1aVar.b));
            r80.checkArgument(zIsProgressive || this.a != null);
            q8a q8aVarCreateMediaSourceInternal = (zIsProgressive && this.a == null) ? null : c.createMediaSourceInternal(h1aVar, (hg3.a) x8h.castNonNull(this.a), this.d, this.e);
            zgg zggVar = this.c;
            pjd pjdVar = this.b;
            return new c(h1aVar, q8aVarCreateMediaSourceInternal, zggVar, pjdVar != null ? new qs3.b(pjdVar).createRendererCapabilitiesList() : new h(new s[0]), this.f);
        }

        @vn1
        public d setDataSourceFactory(@l1b hg3.a aVar) {
            this.a = aVar;
            return this;
        }

        @vn1
        public d setDebugLoggingEnabled(boolean z) {
            this.f = z;
            return this;
        }

        @vn1
        public d setDrmSessionManager(@l1b wj4 wj4Var) {
            this.d = wj4Var;
            return this;
        }

        @vn1
        public d setLoadExecutor(qqf<wfd> qqfVar) {
            this.e = qqfVar;
            return this;
        }

        @vn1
        public d setRenderersFactory(@l1b pjd pjdVar) {
            this.b = pjdVar;
            return this;
        }

        @vn1
        public d setTrackSelectionParameters(zgg zggVar) {
            this.c = zggVar;
            return this;
        }

        public c create(q8a q8aVar) {
            mjd hVar;
            h1a mediaItem = q8aVar.getMediaItem();
            zgg zggVar = this.c;
            pjd pjdVar = this.b;
            if (pjdVar != null) {
                hVar = new qs3.b(pjdVar).createRendererCapabilitiesList();
            } else {
                hVar = new h(new s[0]);
            }
            return new c(mediaItem, q8aVar, zggVar, hVar, this.f);
        }
    }

    @Deprecated
    public static c forMediaItem(Context context, h1a h1aVar, @l1b pjd pjdVar, @l1b hg3.a aVar, boolean z) {
        return new d().setDataSourceFactory(aVar).setRenderersFactory(pjdVar).setDebugLoggingEnabled(z).create(h1aVar);
    }

    @Deprecated
    public static c forMediaItem(h1a h1aVar, zgg zggVar, @l1b pjd pjdVar, @l1b hg3.a aVar) {
        return new d().setDataSourceFactory(aVar).setTrackSelectionParameters(zggVar).setRenderersFactory(pjdVar).create(h1aVar);
    }

    @Deprecated
    public static c forMediaItem(h1a h1aVar, zgg zggVar, @l1b pjd pjdVar, @l1b hg3.a aVar, boolean z) {
        return new d().setDataSourceFactory(aVar).setTrackSelectionParameters(zggVar).setRenderersFactory(pjdVar).setDebugLoggingEnabled(z).create(h1aVar);
    }

    @Deprecated
    public static c forMediaItem(h1a h1aVar, zgg zggVar, @l1b pjd pjdVar, @l1b hg3.a aVar, @l1b wj4 wj4Var) {
        return new d().setDataSourceFactory(aVar).setTrackSelectionParameters(zggVar).setRenderersFactory(pjdVar).setDrmSessionManager(wj4Var).create(h1aVar);
    }

    @Deprecated
    public static c forMediaItem(h1a h1aVar, zgg zggVar, @l1b pjd pjdVar, @l1b hg3.a aVar, @l1b wj4 wj4Var, boolean z) {
        return new d().setDataSourceFactory(aVar).setTrackSelectionParameters(zggVar).setRenderersFactory(pjdVar).setDrmSessionManager(wj4Var).setDebugLoggingEnabled(z).create(h1aVar);
    }
}
