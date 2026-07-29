package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class sgg {
    public final hgg a;
    public final int b;
    public final long[] c;
    public final int[] d;
    public final int e;
    public final long[] f;
    public final int[] g;
    public final long h;

    public sgg(hgg hggVar, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        r80.checkArgument(iArr.length == jArr2.length);
        r80.checkArgument(jArr.length == jArr2.length);
        r80.checkArgument(iArr2.length == jArr2.length);
        this.a = hggVar;
        this.c = jArr;
        this.d = iArr;
        this.e = i;
        this.f = jArr2;
        this.g = iArr2;
        this.h = j;
        this.b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public int getIndexOfEarlierOrEqualSynchronizationSample(long j) {
        for (int iBinarySearchFloor = x8h.binarySearchFloor(this.f, j, true, false); iBinarySearchFloor >= 0; iBinarySearchFloor--) {
            if ((this.g[iBinarySearchFloor] & 1) != 0) {
                return iBinarySearchFloor;
            }
        }
        return -1;
    }

    public int getIndexOfLaterOrEqualSynchronizationSample(long j) {
        for (int iBinarySearchCeil = x8h.binarySearchCeil(this.f, j, true, false); iBinarySearchCeil < this.f.length; iBinarySearchCeil++) {
            if ((this.g[iBinarySearchCeil] & 1) != 0) {
                return iBinarySearchCeil;
            }
        }
        return -1;
    }
}
