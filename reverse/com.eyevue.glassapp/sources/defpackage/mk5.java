package defpackage;

import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.k;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class mk5 extends tyh {
    public final ml7<Integer> N;

    public static final class a implements o4a, o4a.a {
        public final o4a a;
        public final ml7<Integer> b;

        @l1b
        public o4a.a c;

        @l1b
        public pgg d;

        public a(o4a o4aVar, ml7<Integer> ml7Var) {
            this.a = o4aVar;
            this.b = ml7Var;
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
            return this.a.getAdjustedSeekPositionUs(j, mbeVar);
        }

        @Override // defpackage.o4a, defpackage.bge
        public long getBufferedPositionUs() {
            return this.a.getBufferedPositionUs();
        }

        @Override // defpackage.o4a, defpackage.bge
        public long getNextLoadPositionUs() {
            return this.a.getNextLoadPositionUs();
        }

        @Override // defpackage.o4a
        public List<StreamKey> getStreamKeys(List<l45> list) {
            return this.a.getStreamKeys(list);
        }

        @Override // defpackage.o4a
        public pgg getTrackGroups() {
            return (pgg) r80.checkNotNull(this.d);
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
            pgg trackGroups = o4aVar.getTrackGroups();
            qk7.a aVarBuilder = qk7.builder();
            for (int i = 0; i < trackGroups.a; i++) {
                lgg lggVar = trackGroups.get(i);
                if (this.b.contains(Integer.valueOf(lggVar.c))) {
                    aVarBuilder.add(lggVar);
                }
            }
            this.d = new pgg((lgg[]) aVarBuilder.build().toArray(new lgg[0]));
            ((o4a.a) r80.checkNotNull(this.c)).onPrepared(this);
        }

        @Override // defpackage.o4a
        public void prepare(o4a.a aVar, long j) {
            this.c = aVar;
            this.a.prepare(this, j);
        }

        @Override // defpackage.o4a
        public long readDiscontinuity() {
            return this.a.readDiscontinuity();
        }

        @Override // defpackage.o4a, defpackage.bge
        public void reevaluateBuffer(long j) {
            this.a.reevaluateBuffer(j);
        }

        @Override // defpackage.o4a
        public long seekToUs(long j) {
            return this.a.seekToUs(j);
        }

        @Override // defpackage.o4a
        public long selectTracks(l45[] l45VarArr, boolean[] zArr, y2e[] y2eVarArr, boolean[] zArr2, long j) {
            return this.a.selectTracks(l45VarArr, zArr, y2eVarArr, zArr2, j);
        }

        @Override // bge.a
        public void onContinueLoadingRequested(o4a o4aVar) {
            ((o4a.a) r80.checkNotNull(this.c)).onContinueLoadingRequested(this);
        }
    }

    public mk5(q8a q8aVar, int i) {
        this(q8aVar, ml7.of(Integer.valueOf(i)));
    }

    @Override // defpackage.tyh, defpackage.q8a
    public o4a createPeriod(q8a.b bVar, gn gnVar, long j) {
        return new a(super.createPeriod(bVar, gnVar, j), this.N);
    }

    @Override // defpackage.tyh, defpackage.q8a
    public void releasePeriod(o4a o4aVar) {
        super.releasePeriod(((a) o4aVar).a);
    }

    public mk5(q8a q8aVar, Set<Integer> set) {
        super(q8aVar);
        this.N = ml7.copyOf((Collection) set);
    }
}
