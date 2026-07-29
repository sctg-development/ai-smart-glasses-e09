package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ex1 implements lbe {
    public final int d;
    public final int[] e;
    public final long[] f;
    public final long[] g;
    public final long[] h;
    public final long i;

    public ex1(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.e = iArr;
        this.f = jArr;
        this.g = jArr2;
        this.h = jArr3;
        int length = iArr.length;
        this.d = length;
        if (length > 0) {
            this.i = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.i = 0L;
        }
    }

    public int getChunkIndex(long j) {
        return x8h.binarySearchFloor(this.h, j, true, true);
    }

    @Override // defpackage.lbe
    public long getDurationUs() {
        return this.i;
    }

    @Override // defpackage.lbe
    public lbe.a getSeekPoints(long j) {
        int chunkIndex = getChunkIndex(j);
        nbe nbeVar = new nbe(this.h[chunkIndex], this.f[chunkIndex]);
        if (nbeVar.a >= j || chunkIndex == this.d - 1) {
            return new lbe.a(nbeVar);
        }
        int i = chunkIndex + 1;
        return new lbe.a(nbeVar, new nbe(this.h[i], this.f[i]));
    }

    @Override // defpackage.lbe
    public boolean isSeekable() {
        return true;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.d + ", sizes=" + Arrays.toString(this.e) + ", offsets=" + Arrays.toString(this.f) + ", timeUs=" + Arrays.toString(this.h) + ", durationsUs=" + Arrays.toString(this.g) + wja.d;
    }
}
