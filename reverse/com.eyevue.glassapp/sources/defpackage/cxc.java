package defpackage;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.exoplayer.k;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class cxc implements o4a, r85, pz8.b<b>, pz8.f, x2e.d {
    public static final String G1 = "ProgressiveMediaPeriod";
    public static final long H1 = 10000;
    public static final Map<String, String> I1 = createIcyMetadataHeaders();
    public static final androidx.media3.common.a J1 = new androidx.media3.common.a.b().setId("icy").setSampleMimeType(hfa.Q0).build();
    public long A1;
    public long B1;
    public final gn C;
    public boolean C1;
    public int D1;
    public boolean E1;

    @l1b
    public final String F;
    public boolean F1;
    public final long H;
    public final int L;

    @l1b
    public final androidx.media3.common.a M;
    public final long N;
    public final pz8 Q;
    public final xwc X;
    public final zp2 Y;
    public final Runnable Z;
    public final Uri a;
    public final hg3 b;
    public final wj4 c;
    public final ez8 d;
    public final y8a.a e;
    public final vj4.a f;
    public final Runnable g1;
    public final Handler h1;

    @l1b
    public o4a.a i1;

    @l1b
    public ce7 j1;
    public x2e[] k1;
    public e[] l1;
    public final c m;
    public boolean m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;
    public f q1;
    public lbe r1;
    public long s1;
    public boolean t1;
    public int u1;
    public boolean v1;
    public boolean w1;
    public boolean x1;
    public int y1;
    public boolean z1;

    public class a extends hh6 {
        public a(lbe lbeVar) {
            super(lbeVar);
        }

        @Override // defpackage.hh6, defpackage.lbe
        public long getDurationUs() {
            return cxc.this.s1;
        }
    }

    public final class b implements pz8.e, ae7.a {
        public final Uri b;
        public final bhf c;
        public final xwc d;
        public final r85 e;
        public final zp2 f;
        public volatile boolean h;
        public long j;

        @l1b
        public rgg l;
        public boolean m;
        public final jnc g = new jnc();
        public boolean i = true;
        public final long a = fz8.getNewId();
        public qg3 k = buildDataSpec(0);

        public b(Uri uri, hg3 hg3Var, xwc xwcVar, r85 r85Var, zp2 zp2Var) {
            this.b = uri;
            this.c = new bhf(hg3Var);
            this.d = xwcVar;
            this.e = r85Var;
            this.f = zp2Var;
        }

        private qg3 buildDataSpec(long j) {
            return new qg3.b().setUri(this.b).setPosition(j).setKey(cxc.this.F).setFlags(6).setHttpRequestHeaders(cxc.I1).build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLoadPosition(long j, long j2) {
            this.g.a = j;
            this.j = j2;
            this.i = true;
            this.m = false;
        }

        @Override // pz8.e
        public void cancelLoad() {
            this.h = true;
        }

        /* JADX WARN: Bottom block not found for handler: all -> 0x004b */
        @Override // pz8.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void load() throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 318
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: cxc.b.load():void");
        }

        @Override // ae7.a
        public void onIcyMetadata(o0c o0cVar) {
            long jMax = !this.m ? this.j : Math.max(cxc.this.getLargestQueuedTimestampUs(true), this.j);
            int iBytesLeft = o0cVar.bytesLeft();
            rgg rggVar = (rgg) r80.checkNotNull(this.l);
            rggVar.sampleData(o0cVar, iBytesLeft);
            rggVar.sampleMetadata(jMax, 1, iBytesLeft, 0, null);
            this.m = true;
        }
    }

    public interface c {
        void onSourceInfoRefreshed(long j, lbe lbeVar, boolean z);
    }

    public final class d implements y2e {
        public final int a;

        public d(int i) {
            this.a = i;
        }

        @Override // defpackage.y2e
        public boolean isReady() {
            return cxc.this.q(this.a);
        }

        @Override // defpackage.y2e
        public void maybeThrowError() throws IOException {
            cxc.this.s(this.a);
        }

        @Override // defpackage.y2e
        public int readData(te6 te6Var, ak3 ak3Var, int i) {
            return cxc.this.t(this.a, te6Var, ak3Var, i);
        }

        @Override // defpackage.y2e
        public int skipData(long j) {
            return cxc.this.u(this.a, j);
        }
    }

    public static final class e {
        public final int a;
        public final boolean b;

        public e(int i, boolean z) {
            this.a = i;
            this.b = z;
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return this.a == eVar.a && this.b == eVar.b;
        }

        public int hashCode() {
            return (this.a * 31) + (this.b ? 1 : 0);
        }
    }

    public static final class f {
        public final pgg a;
        public final boolean[] b;
        public final boolean[] c;
        public final boolean[] d;

        public f(pgg pggVar, boolean[] zArr) {
            this.a = pggVar;
            this.b = zArr;
            int i = pggVar.a;
            this.c = new boolean[i];
            this.d = new boolean[i];
        }
    }

    public cxc(Uri uri, hg3 hg3Var, xwc xwcVar, wj4 wj4Var, vj4.a aVar, ez8 ez8Var, y8a.a aVar2, c cVar, gn gnVar, @l1b String str, int i, int i2, @l1b androidx.media3.common.a aVar3, long j, @l1b wfd wfdVar) {
        this.a = uri;
        this.b = hg3Var;
        this.c = wj4Var;
        this.f = aVar;
        this.d = ez8Var;
        this.e = aVar2;
        this.m = cVar;
        this.C = gnVar;
        this.F = str;
        this.H = i;
        this.L = i2;
        this.M = aVar3;
        this.Q = wfdVar != null ? new pz8(wfdVar) : new pz8(G1);
        this.X = xwcVar;
        this.N = j;
        this.Y = new zp2();
        this.Z = new Runnable() { // from class: zwc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.maybeFinishPrepare();
            }
        };
        this.g1 = new Runnable() { // from class: axc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$0();
            }
        };
        this.h1 = x8h.createHandlerForCurrentLooper();
        this.l1 = new e[0];
        this.k1 = new x2e[0];
        this.B1 = ij1.b;
        this.u1 = 1;
    }

    @su4({"trackState", "seekMap"})
    private void assertPrepared() {
        r80.checkState(this.n1);
        r80.checkNotNull(this.q1);
        r80.checkNotNull(this.r1);
    }

    private boolean configureRetry(b bVar, int i) {
        lbe lbeVar;
        if (this.z1 || !((lbeVar = this.r1) == null || lbeVar.getDurationUs() == ij1.b)) {
            this.D1 = i;
            return true;
        }
        if (this.n1 && !suppressRead()) {
            this.C1 = true;
            return false;
        }
        this.w1 = this.n1;
        this.A1 = 0L;
        this.D1 = 0;
        for (x2e x2eVar : this.k1) {
            x2eVar.reset();
        }
        bVar.setLoadPosition(0L, 0L);
        return true;
    }

    private static Map<String, String> createIcyMetadataHeaders() {
        HashMap map = new HashMap();
        map.put(ce7.g, "1");
        return Collections.unmodifiableMap(map);
    }

    private int getExtractedSamplesCount() {
        int writeIndex = 0;
        for (x2e x2eVar : this.k1) {
            writeIndex += x2eVar.getWriteIndex();
        }
        return writeIndex;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getLargestQueuedTimestampUs(boolean z) {
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.k1.length; i++) {
            if (z || ((f) r80.checkNotNull(this.q1)).c[i]) {
                jMax = Math.max(jMax, this.k1[i].getLargestQueuedTimestampUs());
            }
        }
        return jMax;
    }

    private boolean isPendingReset() {
        return this.B1 != ij1.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        if (this.F1) {
            return;
        }
        ((o4a.a) r80.checkNotNull(this.i1)).onContinueLoadingRequested(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onLengthKnown$2() {
        this.z1 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeFinishPrepare() {
        if (this.F1 || this.n1 || !this.m1 || this.r1 == null) {
            return;
        }
        for (x2e x2eVar : this.k1) {
            if (x2eVar.getUpstreamFormat() == null) {
                return;
            }
        }
        this.Y.close();
        int length = this.k1.length;
        lgg[] lggVarArr = new lgg[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            androidx.media3.common.a aVarBuild = (androidx.media3.common.a) r80.checkNotNull(this.k1[i].getUpstreamFormat());
            String str = aVarBuild.o;
            boolean zIsAudio = hfa.isAudio(str);
            boolean z = zIsAudio || hfa.isVideo(str);
            zArr[i] = z;
            this.o1 = z | this.o1;
            this.p1 = this.N != ij1.b && length == 1 && hfa.isImage(str);
            ce7 ce7Var = this.j1;
            if (ce7Var != null) {
                if (zIsAudio || this.l1[i].b) {
                    ada adaVar = aVarBuild.l;
                    aVarBuild = aVarBuild.buildUpon().setMetadata(adaVar == null ? new ada(ce7Var) : adaVar.copyWithAppendedEntries(ce7Var)).build();
                }
                if (zIsAudio && aVarBuild.h == -1 && aVarBuild.i == -1 && ce7Var.a != -1) {
                    aVarBuild = aVarBuild.buildUpon().setAverageBitrate(ce7Var.a).build();
                }
            }
            androidx.media3.common.a aVarCopyWithCryptoType = aVarBuild.copyWithCryptoType(this.c.getCryptoType(aVarBuild));
            lggVarArr[i] = new lgg(Integer.toString(i), aVarCopyWithCryptoType);
            this.x1 = aVarCopyWithCryptoType.u | this.x1;
        }
        this.q1 = new f(new pgg(lggVarArr), zArr);
        if (this.p1 && this.s1 == ij1.b) {
            this.s1 = this.N;
            this.r1 = new a(this.r1);
        }
        this.m.onSourceInfoRefreshed(this.s1, this.r1, this.t1);
        this.n1 = true;
        ((o4a.a) r80.checkNotNull(this.i1)).onPrepared(this);
    }

    private void maybeNotifyDownstreamFormat(int i) {
        assertPrepared();
        f fVar = this.q1;
        boolean[] zArr = fVar.d;
        if (zArr[i]) {
            return;
        }
        androidx.media3.common.a format = fVar.a.get(i).getFormat(0);
        this.e.downstreamFormatChanged(hfa.getTrackType(format.o), format, 0, null, this.A1);
        zArr[i] = true;
    }

    private void maybeStartDeferredRetry(int i) {
        assertPrepared();
        if (this.C1) {
            if (!this.o1 || this.q1.b[i]) {
                if (this.k1[i].isReady(false)) {
                    return;
                }
                this.B1 = 0L;
                this.C1 = false;
                this.w1 = true;
                this.A1 = 0L;
                this.D1 = 0;
                for (x2e x2eVar : this.k1) {
                    x2eVar.reset();
                }
                ((o4a.a) r80.checkNotNull(this.i1)).onContinueLoadingRequested(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLengthKnown() {
        this.h1.post(new Runnable() { // from class: ywc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onLengthKnown$2();
            }
        });
    }

    private rgg prepareTrackOutput(e eVar) {
        int length = this.k1.length;
        for (int i = 0; i < length; i++) {
            if (eVar.equals(this.l1[i])) {
                return this.k1[i];
            }
        }
        if (this.m1) {
            q49.w(G1, "Extractor added new track (id=" + eVar.a + ") after finishing tracks.");
            return new b74();
        }
        x2e x2eVarCreateWithDrm = x2e.createWithDrm(this.C, this.c, this.f);
        x2eVarCreateWithDrm.setUpstreamFormatChangeListener(this);
        int i2 = length + 1;
        e[] eVarArr = (e[]) Arrays.copyOf(this.l1, i2);
        eVarArr[length] = eVar;
        this.l1 = (e[]) x8h.castNonNullTypeArray(eVarArr);
        x2e[] x2eVarArr = (x2e[]) Arrays.copyOf(this.k1, i2);
        x2eVarArr[length] = x2eVarCreateWithDrm;
        this.k1 = (x2e[]) x8h.castNonNullTypeArray(x2eVarArr);
        return x2eVarCreateWithDrm;
    }

    private boolean seekInsideBufferUs(boolean[] zArr, long j, boolean z) {
        int length = this.k1.length;
        for (int i = 0; i < length; i++) {
            x2e x2eVar = this.k1[i];
            if (x2eVar.getReadIndex() != 0 || !z) {
                if (!(this.p1 ? x2eVar.seekTo(x2eVar.getFirstIndex()) : x2eVar.seekTo(j, this.E1)) && (zArr[i] || !this.o1)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setSeekMap, reason: merged with bridge method [inline-methods] */
    public void lambda$seekMap$1(lbe lbeVar) {
        this.r1 = this.j1 == null ? lbeVar : new lbe.b(ij1.b);
        this.s1 = lbeVar.getDurationUs();
        boolean z = !this.z1 && lbeVar.getDurationUs() == ij1.b;
        this.t1 = z;
        this.u1 = z ? 7 : 1;
        if (this.n1) {
            this.m.onSourceInfoRefreshed(this.s1, lbeVar, z);
        } else {
            maybeFinishPrepare();
        }
    }

    private void startLoading() {
        b bVar = new b(this.a, this.b, this.X, this, this.Y);
        if (this.n1) {
            r80.checkState(isPendingReset());
            long j = this.s1;
            if (j != ij1.b && this.B1 > j) {
                this.E1 = true;
                this.B1 = ij1.b;
                return;
            }
            bVar.setLoadPosition(((lbe) r80.checkNotNull(this.r1)).getSeekPoints(this.B1).a.b, this.B1);
            for (x2e x2eVar : this.k1) {
                x2eVar.setStartTimeUs(this.B1);
            }
            this.B1 = ij1.b;
        }
        this.D1 = getExtractedSamplesCount();
        this.Q.startLoading(bVar, this, this.d.getMinimumLoadableRetryCount(this.u1));
    }

    private boolean suppressRead() {
        return this.w1 || isPendingReset();
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean continueLoading(k kVar) {
        if (this.E1 || this.Q.hasFatalError() || this.C1) {
            return false;
        }
        if ((this.n1 || this.M != null) && this.y1 == 0) {
            return false;
        }
        boolean zOpen = this.Y.open();
        if (this.Q.isLoading()) {
            return zOpen;
        }
        startLoading();
        return true;
    }

    @Override // defpackage.o4a
    public void discardBuffer(long j, boolean z) {
        if (this.p1) {
            return;
        }
        assertPrepared();
        if (isPendingReset()) {
            return;
        }
        boolean[] zArr = this.q1.c;
        int length = this.k1.length;
        for (int i = 0; i < length; i++) {
            this.k1[i].discardTo(j, z, zArr[i]);
        }
    }

    @Override // defpackage.r85
    public void endTracks() {
        this.m1 = true;
        this.h1.post(this.Z);
    }

    @Override // defpackage.o4a
    public long getAdjustedSeekPositionUs(long j, mbe mbeVar) {
        assertPrepared();
        if (!this.r1.isSeekable()) {
            return 0L;
        }
        lbe.a seekPoints = this.r1.getSeekPoints(j);
        return mbeVar.resolveSeekPositionUs(j, seekPoints.a.a, seekPoints.b.a);
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getBufferedPositionUs() {
        long largestQueuedTimestampUs;
        assertPrepared();
        if (this.E1 || this.y1 == 0) {
            return Long.MIN_VALUE;
        }
        if (isPendingReset()) {
            return this.B1;
        }
        if (this.o1) {
            int length = this.k1.length;
            largestQueuedTimestampUs = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                f fVar = this.q1;
                if (fVar.b[i] && fVar.c[i] && !this.k1[i].isLastSampleQueued()) {
                    largestQueuedTimestampUs = Math.min(largestQueuedTimestampUs, this.k1[i].getLargestQueuedTimestampUs());
                }
            }
        } else {
            largestQueuedTimestampUs = Long.MAX_VALUE;
        }
        if (largestQueuedTimestampUs == Long.MAX_VALUE) {
            largestQueuedTimestampUs = getLargestQueuedTimestampUs(false);
        }
        return largestQueuedTimestampUs == Long.MIN_VALUE ? this.A1 : largestQueuedTimestampUs;
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    @Override // defpackage.o4a
    public pgg getTrackGroups() {
        assertPrepared();
        return this.q1.a;
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean isLoading() {
        return this.Q.isLoading() && this.Y.isOpen();
    }

    @Override // defpackage.o4a
    public void maybeThrowPrepareError() throws IOException {
        r();
        if (this.E1 && !this.n1) {
            throw b1c.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    @Override // pz8.f
    public void onLoaderReleased() {
        for (x2e x2eVar : this.k1) {
            x2eVar.release();
        }
        this.X.release();
    }

    @Override // x2e.d
    public void onUpstreamFormatChanged(androidx.media3.common.a aVar) {
        this.h1.post(this.Z);
    }

    public rgg p() {
        return prepareTrackOutput(new e(0, true));
    }

    @Override // defpackage.o4a
    public void prepare(o4a.a aVar, long j) {
        this.i1 = aVar;
        if (this.M == null) {
            this.Y.open();
            startLoading();
        } else {
            track(this.L, 3).format(this.M);
            lambda$seekMap$1(new vn7(new long[]{0}, new long[]{0}, ij1.b));
            endTracks();
            this.B1 = j;
        }
    }

    public boolean q(int i) {
        return !suppressRead() && this.k1[i].isReady(this.E1);
    }

    public void r() throws IOException {
        this.Q.maybeThrowError(this.d.getMinimumLoadableRetryCount(this.u1));
    }

    @Override // defpackage.o4a
    public long readDiscontinuity() {
        if (this.x1) {
            this.x1 = false;
            return this.A1;
        }
        if (!this.w1) {
            return ij1.b;
        }
        if (!this.E1 && getExtractedSamplesCount() <= this.D1) {
            return ij1.b;
        }
        this.w1 = false;
        return this.A1;
    }

    @Override // defpackage.o4a, defpackage.bge
    public void reevaluateBuffer(long j) {
    }

    public void release() {
        if (this.n1) {
            for (x2e x2eVar : this.k1) {
                x2eVar.preRelease();
            }
        }
        this.Q.release(this);
        this.h1.removeCallbacksAndMessages(null);
        this.i1 = null;
        this.F1 = true;
    }

    public void s(int i) throws IOException {
        this.k1[i].maybeThrowError();
        r();
    }

    @Override // defpackage.r85
    public void seekMap(final lbe lbeVar) {
        this.h1.post(new Runnable() { // from class: bxc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$seekMap$1(lbeVar);
            }
        });
    }

    @Override // defpackage.o4a
    public long seekToUs(long j) {
        assertPrepared();
        boolean[] zArr = this.q1.b;
        if (!this.r1.isSeekable()) {
            j = 0;
        }
        int i = 0;
        this.w1 = false;
        boolean z = this.A1 == j;
        this.A1 = j;
        if (isPendingReset()) {
            this.B1 = j;
            return j;
        }
        if (this.u1 != 7 && ((this.E1 || this.Q.isLoading()) && seekInsideBufferUs(zArr, j, z))) {
            return j;
        }
        this.C1 = false;
        this.B1 = j;
        this.E1 = false;
        this.x1 = false;
        if (this.Q.isLoading()) {
            x2e[] x2eVarArr = this.k1;
            int length = x2eVarArr.length;
            while (i < length) {
                x2eVarArr[i].discardToEnd();
                i++;
            }
            this.Q.cancelLoading();
        } else {
            this.Q.clearFatalError();
            x2e[] x2eVarArr2 = this.k1;
            int length2 = x2eVarArr2.length;
            while (i < length2) {
                x2eVarArr2[i].reset();
                i++;
            }
        }
        return j;
    }

    @Override // defpackage.o4a
    public long selectTracks(l45[] l45VarArr, boolean[] zArr, y2e[] y2eVarArr, boolean[] zArr2, long j) {
        l45 l45Var;
        assertPrepared();
        f fVar = this.q1;
        pgg pggVar = fVar.a;
        boolean[] zArr3 = fVar.c;
        int i = this.y1;
        int i2 = 0;
        for (int i3 = 0; i3 < l45VarArr.length; i3++) {
            y2e y2eVar = y2eVarArr[i3];
            if (y2eVar != null && (l45VarArr[i3] == null || !zArr[i3])) {
                int i4 = ((d) y2eVar).a;
                r80.checkState(zArr3[i4]);
                this.y1--;
                zArr3[i4] = false;
                y2eVarArr[i3] = null;
            }
        }
        boolean z = !this.v1 ? j == 0 || this.p1 : i != 0;
        for (int i5 = 0; i5 < l45VarArr.length; i5++) {
            if (y2eVarArr[i5] == null && (l45Var = l45VarArr[i5]) != null) {
                r80.checkState(l45Var.length() == 1);
                r80.checkState(l45Var.getIndexInTrackGroup(0) == 0);
                int iIndexOf = pggVar.indexOf(l45Var.getTrackGroup());
                r80.checkState(!zArr3[iIndexOf]);
                this.y1++;
                zArr3[iIndexOf] = true;
                this.x1 = l45Var.getSelectedFormat().u | this.x1;
                y2eVarArr[i5] = new d(iIndexOf);
                zArr2[i5] = true;
                if (!z) {
                    x2e x2eVar = this.k1[iIndexOf];
                    z = (x2eVar.getReadIndex() == 0 || x2eVar.seekTo(j, true)) ? false : true;
                }
            }
        }
        if (this.y1 == 0) {
            this.C1 = false;
            this.w1 = false;
            this.x1 = false;
            if (this.Q.isLoading()) {
                x2e[] x2eVarArr = this.k1;
                int length = x2eVarArr.length;
                while (i2 < length) {
                    x2eVarArr[i2].discardToEnd();
                    i2++;
                }
                this.Q.cancelLoading();
            } else {
                this.E1 = false;
                x2e[] x2eVarArr2 = this.k1;
                int length2 = x2eVarArr2.length;
                while (i2 < length2) {
                    x2eVarArr2[i2].reset();
                    i2++;
                }
            }
        } else if (z) {
            j = seekToUs(j);
            while (i2 < y2eVarArr.length) {
                if (y2eVarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.v1 = true;
        return j;
    }

    public int t(int i, te6 te6Var, ak3 ak3Var, int i2) {
        if (suppressRead()) {
            return -3;
        }
        maybeNotifyDownstreamFormat(i);
        int i3 = this.k1[i].read(te6Var, ak3Var, i2, this.E1);
        if (i3 == -3) {
            maybeStartDeferredRetry(i);
        }
        return i3;
    }

    @Override // defpackage.r85
    public rgg track(int i, int i2) {
        return prepareTrackOutput(new e(i, false));
    }

    public int u(int i, long j) {
        if (suppressRead()) {
            return 0;
        }
        maybeNotifyDownstreamFormat(i);
        x2e x2eVar = this.k1[i];
        int skipCount = x2eVar.getSkipCount(j, this.E1);
        x2eVar.skip(skipCount);
        if (skipCount == 0) {
            maybeStartDeferredRetry(i);
        }
        return skipCount;
    }

    @Override // pz8.b
    public void onLoadCanceled(b bVar, long j, long j2, boolean z) {
        bhf bhfVar = bVar.c;
        fz8 fz8Var = new fz8(bVar.a, bVar.k, bhfVar.getLastOpenedUri(), bhfVar.getLastResponseHeaders(), j, j2, bhfVar.getBytesRead());
        this.d.onLoadTaskConcluded(bVar.a);
        this.e.loadCanceled(fz8Var, 1, -1, null, 0, null, bVar.j, this.s1);
        if (z) {
            return;
        }
        for (x2e x2eVar : this.k1) {
            x2eVar.reset();
        }
        if (this.y1 > 0) {
            ((o4a.a) r80.checkNotNull(this.i1)).onContinueLoadingRequested(this);
        }
    }

    @Override // pz8.b
    public void onLoadCompleted(b bVar, long j, long j2) {
        if (this.s1 == ij1.b && this.r1 != null) {
            long largestQueuedTimestampUs = getLargestQueuedTimestampUs(true);
            long j3 = largestQueuedTimestampUs == Long.MIN_VALUE ? 0L : largestQueuedTimestampUs + 10000;
            this.s1 = j3;
            this.m.onSourceInfoRefreshed(j3, this.r1, this.t1);
        }
        bhf bhfVar = bVar.c;
        fz8 fz8Var = new fz8(bVar.a, bVar.k, bhfVar.getLastOpenedUri(), bhfVar.getLastResponseHeaders(), j, j2, bhfVar.getBytesRead());
        this.d.onLoadTaskConcluded(bVar.a);
        this.e.loadCompleted(fz8Var, 1, -1, null, 0, null, bVar.j, this.s1);
        this.E1 = true;
        ((o4a.a) r80.checkNotNull(this.i1)).onContinueLoadingRequested(this);
    }

    @Override // pz8.b
    public pz8.c onLoadError(b bVar, long j, long j2, IOException iOException, int i) {
        pz8.c cVarCreateRetryAction;
        bhf bhfVar = bVar.c;
        fz8 fz8Var = new fz8(bVar.a, bVar.k, bhfVar.getLastOpenedUri(), bhfVar.getLastResponseHeaders(), j, j2, bhfVar.getBytesRead());
        long retryDelayMsFor = this.d.getRetryDelayMsFor(new ez8.d(fz8Var, new p1a(1, -1, null, 0, null, x8h.usToMs(bVar.j), x8h.usToMs(this.s1)), iOException, i));
        if (retryDelayMsFor == ij1.b) {
            cVarCreateRetryAction = pz8.l;
        } else {
            int extractedSamplesCount = getExtractedSamplesCount();
            cVarCreateRetryAction = configureRetry(bVar, extractedSamplesCount) ? pz8.createRetryAction(extractedSamplesCount > this.D1, retryDelayMsFor) : pz8.k;
        }
        boolean zIsRetry = cVarCreateRetryAction.isRetry();
        this.e.loadError(fz8Var, 1, -1, null, 0, null, bVar.j, this.s1, iOException, !zIsRetry);
        if (!zIsRetry) {
            this.d.onLoadTaskConcluded(bVar.a);
        }
        return cVarCreateRetryAction;
    }

    @Override // pz8.b
    public void onLoadStarted(b bVar, long j, long j2, int i) {
        bhf bhfVar = bVar.c;
        this.e.loadStarted(i == 0 ? new fz8(bVar.a, bVar.k, j) : new fz8(bVar.a, bVar.k, bhfVar.getLastOpenedUri(), bhfVar.getLastResponseHeaders(), j, j2, bhfVar.getBytesRead()), 1, -1, null, 0, null, bVar.j, this.s1, i);
    }
}
