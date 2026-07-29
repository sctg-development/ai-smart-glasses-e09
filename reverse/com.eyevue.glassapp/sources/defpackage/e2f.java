package defpackage;

import androidx.media3.common.a;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
@Deprecated
public final class e2f extends zp0 {
    public final int o;
    public final a p;
    public long q;
    public boolean r;

    public e2f(hg3 hg3Var, qg3 qg3Var, a aVar, int i, @l1b Object obj, long j, long j2, long j3, int i2, a aVar2) {
        super(hg3Var, qg3Var, aVar, i, obj, j, j2, ij1.b, ij1.b, j3);
        this.o = i2;
        this.p = aVar2;
    }

    @Override // pz8.e
    public void cancelLoad() {
    }

    @Override // defpackage.lz9
    public boolean isLoadCompleted() {
        return this.r;
    }

    @Override // pz8.e
    public void load() throws IOException {
        bq0 bq0VarA = a();
        bq0VarA.setSampleOffsetUs(0L);
        rgg rggVarTrack = bq0VarA.track(0, this.o);
        rggVarTrack.format(this.p);
        try {
            long jOpen = this.i.open(this.b.subrange(this.q));
            if (jOpen != -1) {
                jOpen += this.q;
            }
            np3 np3Var = new np3(this.i, this.q, jOpen);
            for (int iSampleData = 0; iSampleData != -1; iSampleData = rggVarTrack.sampleData((eg3) np3Var, Integer.MAX_VALUE, true)) {
                this.q += (long) iSampleData;
            }
            rggVarTrack.sampleMetadata(this.g, 1, (int) this.q, 0, null);
            pg3.closeQuietly(this.i);
            this.r = true;
        } catch (Throwable th) {
            pg3.closeQuietly(this.i);
            throw th;
        }
    }
}
