package defpackage;

import androidx.media3.common.a;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class iy4 implements y2e {
    public final a a;
    public long[] c;
    public boolean d;
    public ry4 e;
    public boolean f;
    public int m;
    public final fy4 b = new fy4();
    public long C = ij1.b;

    public iy4(ry4 ry4Var, a aVar, boolean z) {
        this.a = aVar;
        this.e = ry4Var;
        this.c = ry4Var.b;
        updateEventStream(ry4Var, z);
    }

    public String eventStreamId() {
        return this.e.id();
    }

    @Override // defpackage.y2e
    public boolean isReady() {
        return true;
    }

    @Override // defpackage.y2e
    public void maybeThrowError() throws IOException {
    }

    @Override // defpackage.y2e
    public int readData(te6 te6Var, ak3 ak3Var, int i) {
        int i2 = this.m;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            ak3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            te6Var.b = this.a;
            this.f = true;
            return -5;
        }
        if (z) {
            return -3;
        }
        if ((i & 1) == 0) {
            this.m = i2 + 1;
        }
        if ((i & 4) == 0) {
            byte[] bArrEncode = this.b.encode(this.e.a[i2]);
            ak3Var.ensureSpaceForWrite(bArrEncode.length);
            ak3Var.d.put(bArrEncode);
        }
        ak3Var.f = this.c[i2];
        ak3Var.setFlags(1);
        return -4;
    }

    public void seekToUs(long j) {
        int iBinarySearchCeil = x8h.binarySearchCeil(this.c, j, true, false);
        this.m = iBinarySearchCeil;
        if (!this.d || iBinarySearchCeil != this.c.length) {
            j = ij1.b;
        }
        this.C = j;
    }

    @Override // defpackage.y2e
    public int skipData(long j) {
        int iMax = Math.max(this.m, x8h.binarySearchCeil(this.c, j, true, false));
        int i = iMax - this.m;
        this.m = iMax;
        return i;
    }

    public void updateEventStream(ry4 ry4Var, boolean z) {
        int i = this.m;
        long j = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = ry4Var;
        long[] jArr = ry4Var.b;
        this.c = jArr;
        long j2 = this.C;
        if (j2 != ij1.b) {
            seekToUs(j2);
        } else if (j != ij1.b) {
            this.m = x8h.binarySearchCeil(jArr, j, false, false);
        }
    }
}
