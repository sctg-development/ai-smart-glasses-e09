package defpackage;

import androidx.media3.exoplayer.k;
import defpackage.ix1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class hx1<T extends ix1> implements y2e, bge, pz8.b<bx1>, pz8.f {
    public static final String o1 = "ChunkSampleStream";
    public final ez8 C;
    public final pz8 F;
    public final dx1 H;
    public final ArrayList<zp0> L;
    public final List<zp0> M;
    public final x2e N;
    public final x2e[] Q;
    public final bq0 X;

    @l1b
    public bx1 Y;
    public androidx.media3.common.a Z;
    public final int a;
    public final int[] b;
    public final androidx.media3.common.a[] c;
    public final boolean[] d;
    public final T e;
    public final bge.a<hx1<T>> f;

    @l1b
    public b<T> g1;
    public long h1;
    public long i1;
    public int j1;

    @l1b
    public zp0 k1;
    public boolean l1;
    public final y8a.a m;
    public boolean m1;
    public boolean n1;

    public final class a implements y2e {
        public final hx1<T> a;
        public final x2e b;
        public final int c;
        public boolean d;

        public a(hx1<T> hx1Var, x2e x2eVar, int i) {
            this.a = hx1Var;
            this.b = x2eVar;
            this.c = i;
        }

        private void maybeNotifyDownstreamFormat() {
            if (this.d) {
                return;
            }
            hx1.this.m.downstreamFormatChanged(hx1.this.b[this.c], hx1.this.c[this.c], 0, null, hx1.this.i1);
            this.d = true;
        }

        @Override // defpackage.y2e
        public boolean isReady() {
            return !hx1.this.g() && this.b.isReady(hx1.this.n1);
        }

        @Override // defpackage.y2e
        public void maybeThrowError() {
        }

        @Override // defpackage.y2e
        public int readData(te6 te6Var, ak3 ak3Var, int i) {
            if (hx1.this.g()) {
                return -3;
            }
            if (hx1.this.k1 != null && hx1.this.k1.getFirstSampleIndex(this.c + 1) <= this.b.getReadIndex()) {
                return -3;
            }
            maybeNotifyDownstreamFormat();
            return this.b.read(te6Var, ak3Var, i, hx1.this.n1);
        }

        public void release() {
            r80.checkState(hx1.this.d[this.c]);
            hx1.this.d[this.c] = false;
        }

        @Override // defpackage.y2e
        public int skipData(long j) {
            if (hx1.this.g()) {
                return 0;
            }
            int skipCount = this.b.getSkipCount(j, hx1.this.n1);
            if (hx1.this.k1 != null) {
                skipCount = Math.min(skipCount, hx1.this.k1.getFirstSampleIndex(this.c + 1) - this.b.getReadIndex());
            }
            this.b.skip(skipCount);
            if (skipCount > 0) {
                maybeNotifyDownstreamFormat();
            }
            return skipCount;
        }
    }

    public interface b<T extends ix1> {
        void onSampleStreamReleased(hx1<T> hx1Var);
    }

    public hx1(int i, @l1b int[] iArr, @l1b androidx.media3.common.a[] aVarArr, T t, bge.a<hx1<T>> aVar, gn gnVar, long j, wj4 wj4Var, vj4.a aVar2, ez8 ez8Var, y8a.a aVar3, boolean z, @l1b wfd wfdVar) {
        this.a = i;
        int i2 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.b = iArr;
        this.c = aVarArr == null ? new androidx.media3.common.a[0] : aVarArr;
        this.e = t;
        this.f = aVar;
        this.m = aVar3;
        this.C = ez8Var;
        this.l1 = z;
        this.F = wfdVar != null ? new pz8(wfdVar) : new pz8(o1);
        this.H = new dx1();
        ArrayList<zp0> arrayList = new ArrayList<>();
        this.L = arrayList;
        this.M = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.Q = new x2e[length];
        this.d = new boolean[length];
        int i3 = length + 1;
        int[] iArr2 = new int[i3];
        x2e[] x2eVarArr = new x2e[i3];
        x2e x2eVarCreateWithDrm = x2e.createWithDrm(gnVar, wj4Var, aVar2);
        this.N = x2eVarCreateWithDrm;
        iArr2[0] = i;
        x2eVarArr[0] = x2eVarCreateWithDrm;
        while (i2 < length) {
            x2e x2eVarCreateWithoutDrm = x2e.createWithoutDrm(gnVar);
            this.Q[i2] = x2eVarCreateWithoutDrm;
            int i4 = i2 + 1;
            x2eVarArr[i4] = x2eVarCreateWithoutDrm;
            iArr2[i4] = this.b[i2];
            i2 = i4;
        }
        this.X = new bq0(iArr2, x2eVarArr);
        this.h1 = j;
        this.i1 = j;
    }

    private void discardDownstreamMediaChunks(int i) {
        int iMin = Math.min(primarySampleIndexToMediaChunkIndex(i, 0), this.j1);
        if (iMin > 0) {
            x8h.removeRange(this.L, 0, iMin);
            this.j1 -= iMin;
        }
    }

    private void discardUpstream(int i) {
        r80.checkState(!this.F.isLoading());
        int size = this.L.size();
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (!haveReadFromMediaChunk(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = getLastMediaChunk().h;
        zp0 zp0VarDiscardUpstreamMediaChunksFromIndex = discardUpstreamMediaChunksFromIndex(i);
        if (this.L.isEmpty()) {
            this.h1 = this.i1;
        }
        this.n1 = false;
        this.m.upstreamDiscarded(this.a, zp0VarDiscardUpstreamMediaChunksFromIndex.g, j);
    }

    private zp0 discardUpstreamMediaChunksFromIndex(int i) {
        zp0 zp0Var = this.L.get(i);
        ArrayList<zp0> arrayList = this.L;
        x8h.removeRange(arrayList, i, arrayList.size());
        this.j1 = Math.max(this.j1, this.L.size());
        int i2 = 0;
        this.N.discardUpstreamSamples(zp0Var.getFirstSampleIndex(0));
        while (true) {
            x2e[] x2eVarArr = this.Q;
            if (i2 >= x2eVarArr.length) {
                return zp0Var;
            }
            x2e x2eVar = x2eVarArr[i2];
            i2++;
            x2eVar.discardUpstreamSamples(zp0Var.getFirstSampleIndex(i2));
        }
    }

    private zp0 getLastMediaChunk() {
        ArrayList<zp0> arrayList = this.L;
        return arrayList.get(arrayList.size() - 1);
    }

    private boolean haveReadFromMediaChunk(int i) {
        int readIndex;
        zp0 zp0Var = this.L.get(i);
        if (this.N.getReadIndex() > zp0Var.getFirstSampleIndex(0)) {
            return true;
        }
        int i2 = 0;
        do {
            x2e[] x2eVarArr = this.Q;
            if (i2 >= x2eVarArr.length) {
                return false;
            }
            readIndex = x2eVarArr[i2].getReadIndex();
            i2++;
        } while (readIndex <= zp0Var.getFirstSampleIndex(i2));
        return true;
    }

    private boolean isMediaChunk(bx1 bx1Var) {
        return bx1Var instanceof zp0;
    }

    private void maybeNotifyPrimaryTrackFormatChanged() {
        int iPrimarySampleIndexToMediaChunkIndex = primarySampleIndexToMediaChunkIndex(this.N.getReadIndex(), this.j1 - 1);
        while (true) {
            int i = this.j1;
            if (i > iPrimarySampleIndexToMediaChunkIndex) {
                return;
            }
            this.j1 = i + 1;
            maybeNotifyPrimaryTrackFormatChanged(i);
        }
    }

    private int primarySampleIndexToMediaChunkIndex(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.L.size()) {
                return this.L.size() - 1;
            }
        } while (this.L.get(i2).getFirstSampleIndex(0) <= i);
        return i2 - 1;
    }

    private void resetSampleQueues() {
        this.N.reset();
        for (x2e x2eVar : this.Q) {
            x2eVar.reset();
        }
    }

    public boolean consumeInitialDiscontinuity() {
        try {
            return this.m1;
        } finally {
            this.m1 = false;
        }
    }

    @Override // defpackage.bge
    public boolean continueLoading(k kVar) {
        List<zp0> listEmptyList;
        long j;
        if (this.n1 || this.F.isLoading() || this.F.hasFatalError()) {
            return false;
        }
        boolean zG = g();
        if (zG) {
            listEmptyList = Collections.emptyList();
            j = this.h1;
        } else {
            listEmptyList = this.M;
            j = getLastMediaChunk().h;
        }
        this.e.getNextChunk(kVar, j, listEmptyList, this.H);
        dx1 dx1Var = this.H;
        boolean z = dx1Var.b;
        bx1 bx1Var = dx1Var.a;
        dx1Var.clear();
        if (z) {
            this.h1 = ij1.b;
            this.n1 = true;
            return true;
        }
        if (bx1Var == null) {
            return false;
        }
        this.Y = bx1Var;
        if (isMediaChunk(bx1Var)) {
            zp0 zp0Var = (zp0) bx1Var;
            if (zG) {
                long j2 = zp0Var.g;
                long j3 = this.h1;
                if (j2 < j3) {
                    this.N.setStartTimeUs(j3);
                    for (x2e x2eVar : this.Q) {
                        x2eVar.setStartTimeUs(this.h1);
                    }
                    if (this.l1) {
                        androidx.media3.common.a aVar = zp0Var.d;
                        this.m1 = !hfa.allSamplesAreSyncSamples(aVar.o, aVar.k);
                    }
                }
                this.l1 = false;
                this.h1 = ij1.b;
            }
            zp0Var.init(this.X);
            this.L.add(zp0Var);
        } else if (bx1Var instanceof vo7) {
            ((vo7) bx1Var).init(this.X);
        }
        this.F.startLoading(bx1Var, this, this.C.getMinimumLoadableRetryCount(bx1Var.c));
        return true;
    }

    public void discardBuffer(long j, boolean z) {
        if (g()) {
            return;
        }
        int firstIndex = this.N.getFirstIndex();
        this.N.discardTo(j, z, true);
        int firstIndex2 = this.N.getFirstIndex();
        if (firstIndex2 > firstIndex) {
            long firstTimestampUs = this.N.getFirstTimestampUs();
            int i = 0;
            while (true) {
                x2e[] x2eVarArr = this.Q;
                if (i >= x2eVarArr.length) {
                    break;
                }
                x2eVarArr[i].discardTo(firstTimestampUs, z, this.d[i]);
                i++;
            }
        }
        discardDownstreamMediaChunks(firstIndex2);
    }

    public void discardUpstreamSamplesForClippedDuration(long j) {
        r80.checkState(!this.F.isLoading());
        if (g() || j == ij1.b || this.L.isEmpty()) {
            return;
        }
        zp0 lastMediaChunk = getLastMediaChunk();
        long j2 = lastMediaChunk.l;
        if (j2 == ij1.b) {
            j2 = lastMediaChunk.h;
        }
        if (j2 <= j) {
            return;
        }
        long largestQueuedTimestampUs = this.N.getLargestQueuedTimestampUs();
        if (largestQueuedTimestampUs <= j) {
            return;
        }
        this.N.discardUpstreamFrom(Math.max(j, this.N.getLargestReadTimestampUs() + 1));
        for (x2e x2eVar : this.Q) {
            x2eVar.discardUpstreamFrom(Math.max(j, x2eVar.getLargestReadTimestampUs() + 1));
        }
        this.m.upstreamDiscarded(this.a, j, largestQueuedTimestampUs);
    }

    public boolean g() {
        return this.h1 != ij1.b;
    }

    public long getAdjustedSeekPositionUs(long j, mbe mbeVar) {
        return this.e.getAdjustedSeekPositionUs(j, mbeVar);
    }

    @Override // defpackage.bge
    public long getBufferedPositionUs() {
        if (this.n1) {
            return Long.MIN_VALUE;
        }
        if (g()) {
            return this.h1;
        }
        long jMax = this.i1;
        zp0 lastMediaChunk = getLastMediaChunk();
        if (!lastMediaChunk.isLoadCompleted()) {
            if (this.L.size() > 1) {
                ArrayList<zp0> arrayList = this.L;
                lastMediaChunk = arrayList.get(arrayList.size() - 2);
            } else {
                lastMediaChunk = null;
            }
        }
        if (lastMediaChunk != null) {
            jMax = Math.max(jMax, lastMediaChunk.h);
        }
        return Math.max(jMax, this.N.getLargestQueuedTimestampUs());
    }

    public T getChunkSource() {
        return this.e;
    }

    @Override // defpackage.bge
    public long getNextLoadPositionUs() {
        if (g()) {
            return this.h1;
        }
        if (this.n1) {
            return Long.MIN_VALUE;
        }
        return getLastMediaChunk().h;
    }

    @Override // defpackage.bge
    public boolean isLoading() {
        return this.F.isLoading();
    }

    @Override // defpackage.y2e
    public boolean isReady() {
        return !g() && this.N.isReady(this.n1);
    }

    @Override // defpackage.y2e
    public void maybeThrowError() throws IOException {
        this.F.maybeThrowError();
        this.N.maybeThrowError();
        if (this.F.isLoading()) {
            return;
        }
        this.e.maybeThrowError();
    }

    @Override // pz8.f
    public void onLoaderReleased() {
        this.N.release();
        for (x2e x2eVar : this.Q) {
            x2eVar.release();
        }
        this.e.release();
        b<T> bVar = this.g1;
        if (bVar != null) {
            bVar.onSampleStreamReleased(this);
        }
    }

    @Override // defpackage.y2e
    public int readData(te6 te6Var, ak3 ak3Var, int i) {
        if (g()) {
            return -3;
        }
        zp0 zp0Var = this.k1;
        if (zp0Var != null && zp0Var.getFirstSampleIndex(0) <= this.N.getReadIndex()) {
            return -3;
        }
        maybeNotifyPrimaryTrackFormatChanged();
        return this.N.read(te6Var, ak3Var, i, this.n1);
    }

    @Override // defpackage.bge
    public void reevaluateBuffer(long j) {
        if (this.F.hasFatalError() || g()) {
            return;
        }
        if (!this.F.isLoading()) {
            int preferredQueueSize = this.e.getPreferredQueueSize(j, this.M);
            if (preferredQueueSize < this.L.size()) {
                discardUpstream(preferredQueueSize);
                return;
            }
            return;
        }
        bx1 bx1Var = (bx1) r80.checkNotNull(this.Y);
        if (!(isMediaChunk(bx1Var) && haveReadFromMediaChunk(this.L.size() - 1)) && this.e.shouldCancelLoad(j, bx1Var, this.M)) {
            this.F.cancelLoading();
            if (isMediaChunk(bx1Var)) {
                this.k1 = (zp0) bx1Var;
            }
        }
    }

    public void release() {
        release(null);
    }

    public void seekToUs(long j) {
        zp0 zp0Var;
        boolean zSeekTo;
        this.i1 = j;
        int i = 0;
        this.l1 = false;
        if (g()) {
            this.h1 = j;
            return;
        }
        int i2 = 0;
        while (true) {
            if (i2 < this.L.size()) {
                zp0Var = this.L.get(i2);
                long j2 = zp0Var.g;
                if (j2 == j && zp0Var.k == ij1.b) {
                    break;
                } else if (j2 <= j) {
                    i2++;
                }
            }
            zp0Var = null;
            break;
        }
        if (zp0Var != null) {
            zSeekTo = this.N.seekTo(zp0Var.getFirstSampleIndex(0));
        } else {
            long nextLoadPositionUs = getNextLoadPositionUs();
            zSeekTo = this.N.seekTo(j, nextLoadPositionUs == Long.MIN_VALUE || j < nextLoadPositionUs);
        }
        if (zSeekTo) {
            this.j1 = primarySampleIndexToMediaChunkIndex(this.N.getReadIndex(), 0);
            x2e[] x2eVarArr = this.Q;
            int length = x2eVarArr.length;
            while (i < length) {
                x2eVarArr[i].seekTo(j, true);
                i++;
            }
            return;
        }
        this.h1 = j;
        this.n1 = false;
        this.L.clear();
        this.j1 = 0;
        if (!this.F.isLoading()) {
            this.F.clearFatalError();
            resetSampleQueues();
            return;
        }
        this.N.discardToEnd();
        x2e[] x2eVarArr2 = this.Q;
        int length2 = x2eVarArr2.length;
        while (i < length2) {
            x2eVarArr2[i].discardToEnd();
            i++;
        }
        this.F.cancelLoading();
    }

    public hx1<T>.a selectEmbeddedTrack(long j, int i) {
        for (int i2 = 0; i2 < this.Q.length; i2++) {
            if (this.b[i2] == i) {
                r80.checkState(!this.d[i2]);
                this.d[i2] = true;
                this.Q[i2].seekTo(j, true);
                return new a(this, this.Q[i2], i2);
            }
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.y2e
    public int skipData(long j) {
        if (g()) {
            return 0;
        }
        int skipCount = this.N.getSkipCount(j, this.n1);
        zp0 zp0Var = this.k1;
        if (zp0Var != null) {
            skipCount = Math.min(skipCount, zp0Var.getFirstSampleIndex(0) - this.N.getReadIndex());
        }
        this.N.skip(skipCount);
        maybeNotifyPrimaryTrackFormatChanged();
        return skipCount;
    }

    @Override // pz8.b
    public void onLoadCanceled(bx1 bx1Var, long j, long j2, boolean z) {
        this.Y = null;
        this.k1 = null;
        fz8 fz8Var = new fz8(bx1Var.a, bx1Var.b, bx1Var.getUri(), bx1Var.getResponseHeaders(), j, j2, bx1Var.bytesLoaded());
        this.C.onLoadTaskConcluded(bx1Var.a);
        this.m.loadCanceled(fz8Var, bx1Var.c, this.a, bx1Var.d, bx1Var.e, bx1Var.f, bx1Var.g, bx1Var.h);
        if (z) {
            return;
        }
        if (g()) {
            resetSampleQueues();
        } else if (isMediaChunk(bx1Var)) {
            discardUpstreamMediaChunksFromIndex(this.L.size() - 1);
            if (this.L.isEmpty()) {
                this.h1 = this.i1;
            }
        }
        this.f.onContinueLoadingRequested(this);
    }

    @Override // pz8.b
    public void onLoadCompleted(bx1 bx1Var, long j, long j2) {
        this.Y = null;
        this.e.onChunkLoadCompleted(bx1Var);
        fz8 fz8Var = new fz8(bx1Var.a, bx1Var.b, bx1Var.getUri(), bx1Var.getResponseHeaders(), j, j2, bx1Var.bytesLoaded());
        this.C.onLoadTaskConcluded(bx1Var.a);
        this.m.loadCompleted(fz8Var, bx1Var.c, this.a, bx1Var.d, bx1Var.e, bx1Var.f, bx1Var.g, bx1Var.h);
        this.f.onContinueLoadingRequested(this);
    }

    @Override // pz8.b
    public pz8.c onLoadError(bx1 bx1Var, long j, long j2, IOException iOException, int i) {
        pz8.c cVarCreateRetryAction;
        long jBytesLoaded = bx1Var.bytesLoaded();
        boolean zIsMediaChunk = isMediaChunk(bx1Var);
        int size = this.L.size() - 1;
        boolean z = (jBytesLoaded != 0 && zIsMediaChunk && haveReadFromMediaChunk(size)) ? false : true;
        fz8 fz8Var = new fz8(bx1Var.a, bx1Var.b, bx1Var.getUri(), bx1Var.getResponseHeaders(), j, j2, jBytesLoaded);
        ez8.d dVar = new ez8.d(fz8Var, new p1a(bx1Var.c, this.a, bx1Var.d, bx1Var.e, bx1Var.f, x8h.usToMs(bx1Var.g), x8h.usToMs(bx1Var.h)), iOException, i);
        if (!this.e.onChunkLoadError(bx1Var, z, dVar, this.C)) {
            cVarCreateRetryAction = null;
        } else if (z) {
            cVarCreateRetryAction = pz8.k;
            if (zIsMediaChunk) {
                r80.checkState(discardUpstreamMediaChunksFromIndex(size) == bx1Var);
                if (this.L.isEmpty()) {
                    this.h1 = this.i1;
                }
            }
        } else {
            q49.w(o1, "Ignoring attempt to cancel non-cancelable load.");
            cVarCreateRetryAction = null;
        }
        if (cVarCreateRetryAction == null) {
            long retryDelayMsFor = this.C.getRetryDelayMsFor(dVar);
            cVarCreateRetryAction = retryDelayMsFor != ij1.b ? pz8.createRetryAction(false, retryDelayMsFor) : pz8.l;
        }
        boolean zIsRetry = cVarCreateRetryAction.isRetry();
        this.m.loadError(fz8Var, bx1Var.c, this.a, bx1Var.d, bx1Var.e, bx1Var.f, bx1Var.g, bx1Var.h, iOException, !zIsRetry);
        if (!zIsRetry) {
            this.Y = null;
            this.C.onLoadTaskConcluded(bx1Var.a);
            this.f.onContinueLoadingRequested(this);
        }
        return cVarCreateRetryAction;
    }

    @Override // pz8.b
    public void onLoadStarted(bx1 bx1Var, long j, long j2, int i) {
        this.m.loadStarted(i == 0 ? new fz8(bx1Var.a, bx1Var.b, j) : new fz8(bx1Var.a, bx1Var.b, bx1Var.getUri(), bx1Var.getResponseHeaders(), j, j2, bx1Var.bytesLoaded()), bx1Var.c, this.a, bx1Var.d, bx1Var.e, bx1Var.f, bx1Var.g, bx1Var.h, i);
    }

    public void release(@l1b b<T> bVar) {
        this.g1 = bVar;
        this.N.preRelease();
        for (x2e x2eVar : this.Q) {
            x2eVar.preRelease();
        }
        this.F.release(this);
    }

    private void maybeNotifyPrimaryTrackFormatChanged(int i) {
        zp0 zp0Var = this.L.get(i);
        androidx.media3.common.a aVar = zp0Var.d;
        if (!aVar.equals(this.Z)) {
            this.m.downstreamFormatChanged(this.a, aVar, zp0Var.e, zp0Var.f, zp0Var.g);
        }
        this.Z = aVar;
    }
}
