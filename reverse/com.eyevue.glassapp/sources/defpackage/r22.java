package defpackage;

import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.k;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class r22 implements o4a, o4a.a {
    public final o4a a;

    @l1b
    public o4a.a b;
    public a[] c = new a[0];
    public long d;
    public long e;
    public long f;

    @l1b
    public s22.d m;

    public final class a implements y2e {
        public final y2e a;
        public boolean b;

        public a(y2e y2eVar) {
            this.a = y2eVar;
        }

        public void clearSentEos() {
            this.b = false;
        }

        @Override // defpackage.y2e
        public boolean isReady() {
            return !r22.this.a() && this.a.isReady();
        }

        @Override // defpackage.y2e
        public void maybeThrowError() throws IOException {
            this.a.maybeThrowError();
        }

        @Override // defpackage.y2e
        public int readData(te6 te6Var, ak3 ak3Var, int i) {
            if (r22.this.a()) {
                return -3;
            }
            if (this.b) {
                ak3Var.setFlags(4);
                return -4;
            }
            long bufferedPositionUs = r22.this.getBufferedPositionUs();
            int data = this.a.readData(te6Var, ak3Var, i);
            if (data == -5) {
                androidx.media3.common.a aVar = (androidx.media3.common.a) r80.checkNotNull(te6Var.b);
                int i2 = aVar.J;
                if (i2 != 0 || aVar.K != 0) {
                    r22 r22Var = r22.this;
                    if (r22Var.e != 0) {
                        i2 = 0;
                    }
                    te6Var.b = aVar.buildUpon().setEncoderDelay(i2).setEncoderPadding(r22Var.f == Long.MIN_VALUE ? aVar.K : 0).build();
                }
                return -5;
            }
            long j = r22.this.f;
            if (j == Long.MIN_VALUE || ((data != -4 || ak3Var.f < j) && !(data == -3 && bufferedPositionUs == Long.MIN_VALUE && !ak3Var.e))) {
                return data;
            }
            ak3Var.clear();
            ak3Var.setFlags(4);
            this.b = true;
            return -4;
        }

        @Override // defpackage.y2e
        public int skipData(long j) {
            if (r22.this.a()) {
                return -3;
            }
            return this.a.skipData(j);
        }
    }

    public r22(o4a o4aVar, boolean z, long j, long j2) {
        this.a = o4aVar;
        this.d = z ? j : ij1.b;
        this.e = j;
        this.f = j2;
    }

    private mbe clipSeekParameters(long j, mbe mbeVar) {
        long jConstrainValue = x8h.constrainValue(mbeVar.a, 0L, j - this.e);
        long j2 = mbeVar.b;
        long j3 = this.f;
        long jConstrainValue2 = x8h.constrainValue(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        return (jConstrainValue == mbeVar.a && jConstrainValue2 == mbeVar.b) ? mbeVar : new mbe(jConstrainValue, jConstrainValue2);
    }

    private static long enforceClippingRange(long j, long j2, long j3) {
        long jMax = Math.max(j, j2);
        return j3 != Long.MIN_VALUE ? Math.min(jMax, j3) : jMax;
    }

    private static boolean shouldKeepInitialDiscontinuity(long j, long j2, l45[] l45VarArr) {
        if (j < j2) {
            return true;
        }
        if (j != 0) {
            for (l45 l45Var : l45VarArr) {
                if (l45Var != null) {
                    androidx.media3.common.a selectedFormat = l45Var.getSelectedFormat();
                    if (!hfa.allSamplesAreSyncSamples(selectedFormat.o, selectedFormat.k)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean a() {
        return this.d != ij1.b;
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean continueLoading(k kVar) {
        return this.a.continueLoading(kVar);
    }

    @Override // defpackage.o4a
    public void discardBuffer(long j, boolean z) {
        this.a.discardBuffer(j, z);
    }

    @Override // defpackage.o4a
    public long getAdjustedSeekPositionUs(long j, mbe mbeVar) {
        long j2 = this.e;
        if (j == j2) {
            return j2;
        }
        return this.a.getAdjustedSeekPositionUs(j, clipSeekParameters(j, mbeVar));
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getBufferedPositionUs() {
        long bufferedPositionUs = this.a.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j = this.f;
            if (j == Long.MIN_VALUE || bufferedPositionUs < j) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.a.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j = this.f;
            if (j == Long.MIN_VALUE || nextLoadPositionUs < j) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.o4a
    public List<StreamKey> getStreamKeys(List<l45> list) {
        return this.a.getStreamKeys(list);
    }

    @Override // defpackage.o4a
    public pgg getTrackGroups() {
        return this.a.getTrackGroups();
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean isLoading() {
        return this.a.isLoading();
    }

    @Override // defpackage.o4a
    public void maybeThrowPrepareError() throws IOException {
        s22.d dVar = this.m;
        if (dVar != null) {
            throw dVar;
        }
        this.a.maybeThrowPrepareError();
    }

    @Override // o4a.a
    public void onPrepared(o4a o4aVar) {
        if (this.m != null) {
            return;
        }
        ((o4a.a) r80.checkNotNull(this.b)).onPrepared(this);
    }

    @Override // defpackage.o4a
    public void prepare(o4a.a aVar, long j) {
        this.b = aVar;
        this.a.prepare(this, j);
    }

    @Override // defpackage.o4a
    public long readDiscontinuity() {
        if (!a()) {
            long discontinuity = this.a.readDiscontinuity();
            return discontinuity == ij1.b ? ij1.b : enforceClippingRange(discontinuity, this.e, this.f);
        }
        long j = this.d;
        this.d = ij1.b;
        long discontinuity2 = readDiscontinuity();
        return discontinuity2 != ij1.b ? discontinuity2 : j;
    }

    @Override // defpackage.o4a, defpackage.bge
    public void reevaluateBuffer(long j) {
        this.a.reevaluateBuffer(j);
    }

    @Override // defpackage.o4a
    public long seekToUs(long j) {
        this.d = ij1.b;
        for (a aVar : this.c) {
            if (aVar != null) {
                aVar.clearSentEos();
            }
        }
        return enforceClippingRange(this.a.seekToUs(j), this.e, this.f);
    }

    @Override // defpackage.o4a
    public long selectTracks(l45[] l45VarArr, boolean[] zArr, y2e[] y2eVarArr, boolean[] zArr2, long j) {
        this.c = new a[y2eVarArr.length];
        y2e[] y2eVarArr2 = new y2e[y2eVarArr.length];
        int i = 0;
        while (true) {
            y2e y2eVar = null;
            if (i >= y2eVarArr.length) {
                break;
            }
            a[] aVarArr = this.c;
            a aVar = (a) y2eVarArr[i];
            aVarArr[i] = aVar;
            if (aVar != null) {
                y2eVar = aVar.a;
            }
            y2eVarArr2[i] = y2eVar;
            i++;
        }
        long jSelectTracks = this.a.selectTracks(l45VarArr, zArr, y2eVarArr2, zArr2, j);
        long jEnforceClippingRange = enforceClippingRange(jSelectTracks, j, this.f);
        this.d = (a() && shouldKeepInitialDiscontinuity(jSelectTracks, j, l45VarArr)) ? jEnforceClippingRange : ij1.b;
        for (int i2 = 0; i2 < y2eVarArr.length; i2++) {
            y2e y2eVar2 = y2eVarArr2[i2];
            if (y2eVar2 == null) {
                this.c[i2] = null;
            } else {
                a[] aVarArr2 = this.c;
                a aVar2 = aVarArr2[i2];
                if (aVar2 == null || aVar2.a != y2eVar2) {
                    aVarArr2[i2] = new a(y2eVar2);
                }
            }
            y2eVarArr[i2] = this.c[i2];
        }
        return jEnforceClippingRange;
    }

    public void setClippingError(s22.d dVar) {
        this.m = dVar;
    }

    public void updateClipping(long j, long j2) {
        this.e = j;
        this.f = j2;
    }

    @Override // bge.a
    public void onContinueLoadingRequested(o4a o4aVar) {
        ((o4a.a) r80.checkNotNull(this.b)).onContinueLoadingRequested(this);
    }
}
