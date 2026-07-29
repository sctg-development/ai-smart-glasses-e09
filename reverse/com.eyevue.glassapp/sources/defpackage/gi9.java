package defpackage;

import androidx.media3.exoplayer.k;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class gi9 implements o4a, o4a.a {
    public boolean C;
    public long F = ij1.b;
    public final q8a.b a;
    public final long b;
    public final gn c;
    public q8a d;
    public o4a e;

    @l1b
    public o4a.a f;

    @l1b
    public a m;

    public interface a {
        void onPrepareComplete(q8a.b bVar);

        void onPrepareError(q8a.b bVar, IOException iOException);
    }

    public gi9(q8a.b bVar, gn gnVar, long j) {
        this.a = bVar;
        this.c = gnVar;
        this.b = j;
    }

    private long getPreparePositionWithOverride(long j) {
        long j2 = this.F;
        return j2 != ij1.b ? j2 : j;
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean continueLoading(k kVar) {
        o4a o4aVar = this.e;
        return o4aVar != null && o4aVar.continueLoading(kVar);
    }

    public void createPeriod(q8a.b bVar) {
        long preparePositionWithOverride = getPreparePositionWithOverride(this.b);
        o4a o4aVarCreatePeriod = ((q8a) r80.checkNotNull(this.d)).createPeriod(bVar, this.c, preparePositionWithOverride);
        this.e = o4aVarCreatePeriod;
        if (this.f != null) {
            o4aVarCreatePeriod.prepare(this, preparePositionWithOverride);
        }
    }

    @Override // defpackage.o4a
    public void discardBuffer(long j, boolean z) {
        ((o4a) x8h.castNonNull(this.e)).discardBuffer(j, z);
    }

    @Override // defpackage.o4a
    public long getAdjustedSeekPositionUs(long j, mbe mbeVar) {
        return ((o4a) x8h.castNonNull(this.e)).getAdjustedSeekPositionUs(j, mbeVar);
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getBufferedPositionUs() {
        return ((o4a) x8h.castNonNull(this.e)).getBufferedPositionUs();
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getNextLoadPositionUs() {
        return ((o4a) x8h.castNonNull(this.e)).getNextLoadPositionUs();
    }

    public long getPreparePositionOverrideUs() {
        return this.F;
    }

    public long getPreparePositionUs() {
        return this.b;
    }

    @Override // defpackage.o4a
    public pgg getTrackGroups() {
        return ((o4a) x8h.castNonNull(this.e)).getTrackGroups();
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean isLoading() {
        o4a o4aVar = this.e;
        return o4aVar != null && o4aVar.isLoading();
    }

    @Override // defpackage.o4a
    public void maybeThrowPrepareError() throws IOException {
        try {
            o4a o4aVar = this.e;
            if (o4aVar != null) {
                o4aVar.maybeThrowPrepareError();
            } else {
                q8a q8aVar = this.d;
                if (q8aVar != null) {
                    q8aVar.maybeThrowSourceInfoRefreshError();
                }
            }
        } catch (IOException e) {
            a aVar = this.m;
            if (aVar == null) {
                throw e;
            }
            if (this.C) {
                return;
            }
            this.C = true;
            aVar.onPrepareError(this.a, e);
        }
    }

    @Override // o4a.a
    public void onPrepared(o4a o4aVar) {
        ((o4a.a) x8h.castNonNull(this.f)).onPrepared(this);
        a aVar = this.m;
        if (aVar != null) {
            aVar.onPrepareComplete(this.a);
        }
    }

    public void overridePreparePositionUs(long j) {
        this.F = j;
    }

    @Override // defpackage.o4a
    public void prepare(o4a.a aVar, long j) {
        this.f = aVar;
        o4a o4aVar = this.e;
        if (o4aVar != null) {
            o4aVar.prepare(this, getPreparePositionWithOverride(this.b));
        }
    }

    @Override // defpackage.o4a
    public long readDiscontinuity() {
        return ((o4a) x8h.castNonNull(this.e)).readDiscontinuity();
    }

    @Override // defpackage.o4a, defpackage.bge
    public void reevaluateBuffer(long j) {
        ((o4a) x8h.castNonNull(this.e)).reevaluateBuffer(j);
    }

    public void releasePeriod() {
        if (this.e != null) {
            ((q8a) r80.checkNotNull(this.d)).releasePeriod(this.e);
        }
    }

    @Override // defpackage.o4a
    public long seekToUs(long j) {
        return ((o4a) x8h.castNonNull(this.e)).seekToUs(j);
    }

    @Override // defpackage.o4a
    public long selectTracks(l45[] l45VarArr, boolean[] zArr, y2e[] y2eVarArr, boolean[] zArr2, long j) {
        long j2 = this.F;
        long j3 = (j2 == ij1.b || j != this.b) ? j : j2;
        this.F = ij1.b;
        return ((o4a) x8h.castNonNull(this.e)).selectTracks(l45VarArr, zArr, y2eVarArr, zArr2, j3);
    }

    public void setMediaSource(q8a q8aVar) {
        r80.checkState(this.d == null);
        this.d = q8aVar;
    }

    public void setPrepareListener(a aVar) {
        this.m = aVar;
    }

    @Override // bge.a
    public void onContinueLoadingRequested(o4a o4aVar) {
        ((o4a.a) x8h.castNonNull(this.f)).onContinueLoadingRequested(this);
    }
}
