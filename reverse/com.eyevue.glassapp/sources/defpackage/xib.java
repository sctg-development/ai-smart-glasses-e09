package defpackage;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class xib {
    public final yib a = new yib();
    public final o0c b = new o0c(new byte[yib.n], 0);
    public int c = -1;
    public int d;
    public boolean e;

    private int calculatePacketSize(int i) {
        int i2;
        int i3 = 0;
        this.d = 0;
        do {
            int i4 = this.d;
            int i5 = i + i4;
            yib yibVar = this.a;
            if (i5 >= yibVar.g) {
                break;
            }
            int[] iArr = yibVar.j;
            this.d = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public yib getPageHeader() {
        return this.a;
    }

    public o0c getPayload() {
        return this.b;
    }

    public boolean populate(q85 q85Var) throws IOException {
        int i;
        r80.checkState(q85Var != null);
        if (this.e) {
            this.e = false;
            this.b.reset(0);
        }
        while (!this.e) {
            if (this.c < 0) {
                if (!this.a.skipToNextPage(q85Var) || !this.a.populate(q85Var, true)) {
                    return false;
                }
                yib yibVar = this.a;
                int iCalculatePacketSize = yibVar.h;
                if ((yibVar.b & 1) == 1 && this.b.limit() == 0) {
                    iCalculatePacketSize += calculatePacketSize(0);
                    i = this.d;
                } else {
                    i = 0;
                }
                if (!s85.skipFullyQuietly(q85Var, iCalculatePacketSize)) {
                    return false;
                }
                this.c = i;
            }
            int iCalculatePacketSize2 = calculatePacketSize(this.c);
            int i2 = this.c + this.d;
            if (iCalculatePacketSize2 > 0) {
                o0c o0cVar = this.b;
                o0cVar.ensureCapacity(o0cVar.limit() + iCalculatePacketSize2);
                if (!s85.readFullyQuietly(q85Var, this.b.getData(), this.b.limit(), iCalculatePacketSize2)) {
                    return false;
                }
                o0c o0cVar2 = this.b;
                o0cVar2.setLimit(o0cVar2.limit() + iCalculatePacketSize2);
                this.e = this.a.j[i2 + (-1)] != 255;
            }
            if (i2 == this.a.g) {
                i2 = -1;
            }
            this.c = i2;
        }
        return true;
    }

    public void reset() {
        this.a.reset();
        this.b.reset(0);
        this.c = -1;
        this.e = false;
    }

    public void trimPayload() {
        if (this.b.getData().length == 65025) {
            return;
        }
        o0c o0cVar = this.b;
        o0cVar.reset(Arrays.copyOf(o0cVar.getData(), Math.max(yib.n, this.b.limit())), this.b.limit());
    }
}
