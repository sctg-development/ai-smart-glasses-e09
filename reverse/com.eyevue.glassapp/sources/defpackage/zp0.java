package defpackage;

import androidx.media3.common.a;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class zp0 extends lz9 {
    public final long k;
    public final long l;
    public bq0 m;
    public int[] n;

    public zp0(hg3 hg3Var, qg3 qg3Var, a aVar, int i, @l1b Object obj, long j, long j2, long j3, long j4, long j5) {
        super(hg3Var, qg3Var, aVar, i, obj, j, j2, j5);
        this.k = j3;
        this.l = j4;
    }

    public final bq0 a() {
        return (bq0) r80.checkStateNotNull(this.m);
    }

    public final int getFirstSampleIndex(int i) {
        return ((int[]) r80.checkStateNotNull(this.n))[i];
    }

    public void init(bq0 bq0Var) {
        this.m = bq0Var;
        this.n = bq0Var.getWriteIndices();
    }
}
