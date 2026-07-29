package defpackage;

import androidx.media3.common.a;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class cv2 extends zp0 {
    public final int o;
    public final long p;
    public final cx1 q;
    public long r;
    public volatile boolean s;
    public boolean t;

    public cv2(hg3 hg3Var, qg3 qg3Var, a aVar, int i, @l1b Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, cx1 cx1Var) {
        super(hg3Var, qg3Var, aVar, i, obj, j, j2, j3, j4, j5);
        this.o = i2;
        this.p = j6;
        this.q = cx1Var;
    }

    private void maybeWriteEmptySamples(bq0 bq0Var) {
        if (hfa.isImage(this.d.n)) {
            a aVar = this.d;
            int i = aVar.N;
            if ((i <= 1 && aVar.O <= 1) || i == -1 || aVar.O == -1) {
                return;
            }
            rgg rggVarTrack = bq0Var.track(0, 4);
            a aVar2 = this.d;
            int i2 = aVar2.O * aVar2.N;
            long j = (this.h - this.g) / ((long) i2);
            for (int i3 = 1; i3 < i2; i3++) {
                rggVarTrack.sampleData(new o0c(), 0);
                rggVarTrack.sampleMetadata(((long) i3) * j, 0, 0, 0, null);
            }
        }
    }

    public cx1.b b(bq0 bq0Var) {
        return bq0Var;
    }

    @de6
    public void c() {
    }

    @Override // pz8.e
    public final void cancelLoad() {
        this.s = true;
    }

    @Override // defpackage.lz9
    public long getNextChunkIndex() {
        return this.j + ((long) this.o);
    }

    public final long getNextLoadPosition() {
        return this.r;
    }

    public final boolean isLoadCanceled() {
        return this.s;
    }

    @Override // defpackage.lz9
    public boolean isLoadCompleted() {
        return this.t;
    }

    @Override // pz8.e
    public final void load() throws IOException {
        bq0 bq0VarA = a();
        if (this.r == 0) {
            bq0VarA.setSampleOffsetUs(this.p);
            cx1 cx1Var = this.q;
            cx1.b bVarB = b(bq0VarA);
            long j = this.k;
            long j2 = j == ij1.b ? -9223372036854775807L : j - this.p;
            long j3 = this.l;
            cx1Var.init(bVarB, j2, j3 == ij1.b ? -9223372036854775807L : j3 - this.p);
        }
        try {
            qg3 qg3VarSubrange = this.b.subrange(this.r);
            bhf bhfVar = this.i;
            np3 np3Var = new np3(bhfVar, qg3VarSubrange.g, bhfVar.open(qg3VarSubrange));
            do {
                try {
                    if (this.s) {
                        break;
                    }
                } catch (Throwable th) {
                    this.r = np3Var.getPosition() - this.b.g;
                    throw th;
                }
            } while (this.q.read(np3Var));
            maybeWriteEmptySamples(bq0VarA);
            this.r = np3Var.getPosition() - this.b.g;
            c();
            pg3.closeQuietly(this.i);
            this.t = !this.s;
        } catch (Throwable th2) {
            c();
            pg3.closeQuietly(this.i);
            throw th2;
        }
    }
}
