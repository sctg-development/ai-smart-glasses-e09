package defpackage;

import androidx.media3.exoplayer.k;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class f2f implements o4a, pz8.b<c> {
    public static final String X = "SingleSampleMediaPeriod";
    public static final int Y = 1024;
    public final long C;
    public final pz8 F;
    public final androidx.media3.common.a H;
    public final boolean L;
    public boolean M;
    public byte[] N;
    public int Q;
    public final qg3 a;
    public final hg3.a b;

    @l1b
    public final zmg c;
    public final ez8 d;
    public final y8a.a e;
    public final pgg f;
    public final ArrayList<b> m = new ArrayList<>();

    public final class b implements y2e {
        public static final int d = 0;
        public static final int e = 1;
        public static final int f = 2;
        public int a;
        public boolean b;

        private b() {
        }

        private void maybeNotifyDownstreamFormat() {
            if (this.b) {
                return;
            }
            f2f.this.e.downstreamFormatChanged(hfa.getTrackType(f2f.this.H.o), f2f.this.H, 0, null, 0L);
            this.b = true;
        }

        @Override // defpackage.y2e
        public boolean isReady() {
            return f2f.this.M;
        }

        @Override // defpackage.y2e
        public void maybeThrowError() throws IOException {
            f2f f2fVar = f2f.this;
            if (f2fVar.L) {
                return;
            }
            f2fVar.F.maybeThrowError();
        }

        @Override // defpackage.y2e
        public int readData(te6 te6Var, ak3 ak3Var, int i) {
            maybeNotifyDownstreamFormat();
            f2f f2fVar = f2f.this;
            boolean z = f2fVar.M;
            if (z && f2fVar.N == null) {
                this.a = 2;
            }
            int i2 = this.a;
            if (i2 == 2) {
                ak3Var.addFlag(4);
                return -4;
            }
            if ((i & 2) != 0 || i2 == 0) {
                te6Var.b = f2fVar.H;
                this.a = 1;
                return -5;
            }
            if (!z) {
                return -3;
            }
            r80.checkNotNull(f2fVar.N);
            ak3Var.addFlag(1);
            ak3Var.f = 0L;
            if ((i & 4) == 0) {
                ak3Var.ensureSpaceForWrite(f2f.this.Q);
                ByteBuffer byteBuffer = ak3Var.d;
                f2f f2fVar2 = f2f.this;
                byteBuffer.put(f2fVar2.N, 0, f2fVar2.Q);
            }
            if ((i & 1) == 0) {
                this.a = 2;
            }
            return -4;
        }

        public void reset() {
            if (this.a == 2) {
                this.a = 1;
            }
        }

        @Override // defpackage.y2e
        public int skipData(long j) {
            maybeNotifyDownstreamFormat();
            if (j <= 0 || this.a == 2) {
                return 0;
            }
            this.a = 2;
            return 1;
        }
    }

    public static final class c implements pz8.e {
        public final long a = fz8.getNewId();
        public final qg3 b;
        public final bhf c;

        @l1b
        public byte[] d;

        public c(qg3 qg3Var, hg3 hg3Var) {
            this.b = qg3Var;
            this.c = new bhf(hg3Var);
        }

        @Override // pz8.e
        public void cancelLoad() {
        }

        @Override // pz8.e
        public void load() throws IOException {
            this.c.resetBytesRead();
            try {
                this.c.open(this.b);
                int i = 0;
                while (i != -1) {
                    int bytesRead = (int) this.c.getBytesRead();
                    byte[] bArr = this.d;
                    if (bArr == null) {
                        this.d = new byte[1024];
                    } else if (bytesRead == bArr.length) {
                        this.d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    bhf bhfVar = this.c;
                    byte[] bArr2 = this.d;
                    i = bhfVar.read(bArr2, bytesRead, bArr2.length - bytesRead);
                }
            } finally {
                pg3.closeQuietly(this.c);
            }
        }
    }

    public f2f(qg3 qg3Var, hg3.a aVar, @l1b zmg zmgVar, androidx.media3.common.a aVar2, long j, ez8 ez8Var, y8a.a aVar3, boolean z, @l1b wfd wfdVar) {
        this.a = qg3Var;
        this.b = aVar;
        this.c = zmgVar;
        this.H = aVar2;
        this.C = j;
        this.d = ez8Var;
        this.e = aVar3;
        this.L = z;
        this.f = new pgg(new lgg(aVar2));
        this.F = wfdVar != null ? new pz8(wfdVar) : new pz8(X);
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean continueLoading(k kVar) {
        if (this.M || this.F.isLoading() || this.F.hasFatalError()) {
            return false;
        }
        hg3 hg3VarCreateDataSource = this.b.createDataSource();
        zmg zmgVar = this.c;
        if (zmgVar != null) {
            hg3VarCreateDataSource.addTransferListener(zmgVar);
        }
        this.F.startLoading(new c(this.a, hg3VarCreateDataSource), this, this.d.getMinimumLoadableRetryCount(1));
        return true;
    }

    @Override // defpackage.o4a
    public void discardBuffer(long j, boolean z) {
    }

    @Override // defpackage.o4a
    public long getAdjustedSeekPositionUs(long j, mbe mbeVar) {
        return j;
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getBufferedPositionUs() {
        return this.M ? Long.MIN_VALUE : 0L;
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getNextLoadPositionUs() {
        return (this.M || this.F.isLoading()) ? Long.MIN_VALUE : 0L;
    }

    @Override // defpackage.o4a
    public pgg getTrackGroups() {
        return this.f;
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean isLoading() {
        return this.F.isLoading();
    }

    @Override // defpackage.o4a
    public void maybeThrowPrepareError() {
    }

    @Override // defpackage.o4a
    public void prepare(o4a.a aVar, long j) {
        aVar.onPrepared(this);
    }

    @Override // defpackage.o4a
    public long readDiscontinuity() {
        return ij1.b;
    }

    @Override // defpackage.o4a, defpackage.bge
    public void reevaluateBuffer(long j) {
    }

    public void release() {
        this.F.release();
    }

    @Override // defpackage.o4a
    public long seekToUs(long j) {
        for (int i = 0; i < this.m.size(); i++) {
            this.m.get(i).reset();
        }
        return j;
    }

    @Override // defpackage.o4a
    public long selectTracks(l45[] l45VarArr, boolean[] zArr, y2e[] y2eVarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < l45VarArr.length; i++) {
            y2e y2eVar = y2eVarArr[i];
            if (y2eVar != null && (l45VarArr[i] == null || !zArr[i])) {
                this.m.remove(y2eVar);
                y2eVarArr[i] = null;
            }
            if (y2eVarArr[i] == null && l45VarArr[i] != null) {
                b bVar = new b();
                this.m.add(bVar);
                y2eVarArr[i] = bVar;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // pz8.b
    public void onLoadCanceled(c cVar, long j, long j2, boolean z) {
        bhf bhfVar = cVar.c;
        fz8 fz8Var = new fz8(cVar.a, cVar.b, bhfVar.getLastOpenedUri(), bhfVar.getLastResponseHeaders(), j, j2, bhfVar.getBytesRead());
        this.d.onLoadTaskConcluded(cVar.a);
        this.e.loadCanceled(fz8Var, 1, -1, null, 0, null, 0L, this.C);
    }

    @Override // pz8.b
    public void onLoadCompleted(c cVar, long j, long j2) {
        this.Q = (int) cVar.c.getBytesRead();
        this.N = (byte[]) r80.checkNotNull(cVar.d);
        this.M = true;
        bhf bhfVar = cVar.c;
        fz8 fz8Var = new fz8(cVar.a, cVar.b, bhfVar.getLastOpenedUri(), bhfVar.getLastResponseHeaders(), j, j2, this.Q);
        this.d.onLoadTaskConcluded(cVar.a);
        this.e.loadCompleted(fz8Var, 1, -1, this.H, 0, null, 0L, this.C);
    }

    @Override // pz8.b
    public pz8.c onLoadError(c cVar, long j, long j2, IOException iOException, int i) {
        pz8.c cVarCreateRetryAction;
        bhf bhfVar = cVar.c;
        fz8 fz8Var = new fz8(cVar.a, cVar.b, bhfVar.getLastOpenedUri(), bhfVar.getLastResponseHeaders(), j, j2, bhfVar.getBytesRead());
        long retryDelayMsFor = this.d.getRetryDelayMsFor(new ez8.d(fz8Var, new p1a(1, -1, this.H, 0, null, 0L, x8h.usToMs(this.C)), iOException, i));
        boolean z = retryDelayMsFor == ij1.b || i >= this.d.getMinimumLoadableRetryCount(1);
        if (this.L && z) {
            q49.w(X, "Loading failed, treating as end-of-stream.", iOException);
            this.M = true;
            cVarCreateRetryAction = pz8.k;
        } else {
            cVarCreateRetryAction = retryDelayMsFor != ij1.b ? pz8.createRetryAction(false, retryDelayMsFor) : pz8.l;
        }
        pz8.c cVar2 = cVarCreateRetryAction;
        boolean zIsRetry = cVar2.isRetry();
        this.e.loadError(fz8Var, 1, -1, this.H, 0, null, 0L, this.C, iOException, !zIsRetry);
        if (!zIsRetry) {
            this.d.onLoadTaskConcluded(cVar.a);
        }
        return cVar2;
    }

    @Override // pz8.b
    public void onLoadStarted(c cVar, long j, long j2, int i) {
        bhf bhfVar = cVar.c;
        this.e.loadStarted(i == 0 ? new fz8(cVar.a, cVar.b, j) : new fz8(cVar.a, cVar.b, bhfVar.getLastOpenedUri(), bhfVar.getLastResponseHeaders(), j, j2, bhfVar.getBytesRead()), 1, -1, this.H, 0, null, 0L, this.C, i);
    }
}
