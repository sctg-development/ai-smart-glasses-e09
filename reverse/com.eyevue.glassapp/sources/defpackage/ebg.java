package defpackage;

import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.k;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ebg implements o4a, o4a.a {
    public final o4a a;
    public final long b;
    public o4a.a c;

    public static final class a implements y2e {
        public final y2e a;
        public final long b;

        public a(y2e y2eVar, long j) {
            this.a = y2eVar;
            this.b = j;
        }

        public y2e getChildStream() {
            return this.a;
        }

        @Override // defpackage.y2e
        public boolean isReady() {
            return this.a.isReady();
        }

        @Override // defpackage.y2e
        public void maybeThrowError() throws IOException {
            this.a.maybeThrowError();
        }

        @Override // defpackage.y2e
        public int readData(te6 te6Var, ak3 ak3Var, int i) {
            int data = this.a.readData(te6Var, ak3Var, i);
            if (data == -4) {
                ak3Var.f += this.b;
            }
            return data;
        }

        @Override // defpackage.y2e
        public int skipData(long j) {
            return this.a.skipData(j - this.b);
        }
    }

    public ebg(o4a o4aVar, long j) {
        this.a = o4aVar;
        this.b = j;
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean continueLoading(k kVar) {
        return this.a.continueLoading(kVar.buildUpon().setPlaybackPositionUs(kVar.a - this.b).build());
    }

    @Override // defpackage.o4a
    public void discardBuffer(long j, boolean z) {
        this.a.discardBuffer(j - this.b, z);
    }

    @Override // defpackage.o4a
    public long getAdjustedSeekPositionUs(long j, mbe mbeVar) {
        return this.a.getAdjustedSeekPositionUs(j - this.b, mbeVar) + this.b;
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getBufferedPositionUs() {
        long bufferedPositionUs = this.a.getBufferedPositionUs();
        if (bufferedPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.b + bufferedPositionUs;
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.a.getNextLoadPositionUs();
        if (nextLoadPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.b + nextLoadPositionUs;
    }

    @Override // defpackage.o4a
    public List<StreamKey> getStreamKeys(List<l45> list) {
        return this.a.getStreamKeys(list);
    }

    @Override // defpackage.o4a
    public pgg getTrackGroups() {
        return this.a.getTrackGroups();
    }

    public o4a getWrappedMediaPeriod() {
        return this.a;
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean isLoading() {
        return this.a.isLoading();
    }

    @Override // defpackage.o4a
    public void maybeThrowPrepareError() throws IOException {
        this.a.maybeThrowPrepareError();
    }

    @Override // o4a.a
    public void onPrepared(o4a o4aVar) {
        ((o4a.a) r80.checkNotNull(this.c)).onPrepared(this);
    }

    @Override // defpackage.o4a
    public void prepare(o4a.a aVar, long j) {
        this.c = aVar;
        this.a.prepare(this, j - this.b);
    }

    @Override // defpackage.o4a
    public long readDiscontinuity() {
        long discontinuity = this.a.readDiscontinuity();
        return discontinuity == ij1.b ? ij1.b : this.b + discontinuity;
    }

    @Override // defpackage.o4a, defpackage.bge
    public void reevaluateBuffer(long j) {
        this.a.reevaluateBuffer(j - this.b);
    }

    @Override // defpackage.o4a
    public long seekToUs(long j) {
        return this.a.seekToUs(j - this.b) + this.b;
    }

    @Override // defpackage.o4a
    public long selectTracks(l45[] l45VarArr, boolean[] zArr, y2e[] y2eVarArr, boolean[] zArr2, long j) {
        y2e[] y2eVarArr2 = new y2e[y2eVarArr.length];
        int i = 0;
        while (true) {
            y2e childStream = null;
            if (i >= y2eVarArr.length) {
                break;
            }
            a aVar = (a) y2eVarArr[i];
            if (aVar != null) {
                childStream = aVar.getChildStream();
            }
            y2eVarArr2[i] = childStream;
            i++;
        }
        long jSelectTracks = this.a.selectTracks(l45VarArr, zArr, y2eVarArr2, zArr2, j - this.b);
        for (int i2 = 0; i2 < y2eVarArr.length; i2++) {
            y2e y2eVar = y2eVarArr2[i2];
            if (y2eVar == null) {
                y2eVarArr[i2] = null;
            } else {
                y2e y2eVar2 = y2eVarArr[i2];
                if (y2eVar2 == null || ((a) y2eVar2).getChildStream() != y2eVar) {
                    y2eVarArr[i2] = new a(y2eVar, this.b);
                }
            }
        }
        return jSelectTracks + this.b;
    }

    @Override // bge.a
    public void onContinueLoadingRequested(o4a o4aVar) {
        ((o4a.a) r80.checkNotNull(this.c)).onContinueLoadingRequested(this);
    }
}
