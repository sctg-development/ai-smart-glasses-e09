package defpackage;

import androidx.media3.common.a;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class lz9 extends bx1 {
    public final long j;

    public lz9(hg3 hg3Var, qg3 qg3Var, a aVar, int i, @l1b Object obj, long j, long j2, long j3) {
        super(hg3Var, qg3Var, 1, aVar, i, obj, j, j2);
        r80.checkNotNull(aVar);
        this.j = j3;
    }

    public long getNextChunkIndex() {
        long j = this.j;
        if (j != -1) {
            return 1 + j;
        }
        return -1L;
    }

    public abstract boolean isLoadCompleted();
}
