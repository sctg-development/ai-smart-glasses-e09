package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class a8f {
    public static final int c = 1024;
    public static final int d = 440786851;
    public final o0c a = new o0c(8);
    public int b;

    private long readUint(q85 q85Var) throws IOException {
        int i = 0;
        q85Var.peekFully(this.a.getData(), 0, 1);
        int i2 = this.a.getData()[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        q85Var.peekFully(this.a.getData(), 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.a.getData()[i] & 255) + (i5 << 8);
        }
        this.b += i4 + 1;
        return i5;
    }

    public boolean sniff(q85 q85Var) throws IOException {
        long length = q85Var.getLength();
        long j = 1024;
        if (length != -1 && length <= 1024) {
            j = length;
        }
        int i = (int) j;
        q85Var.peekFully(this.a.getData(), 0, 4);
        long unsignedInt = this.a.readUnsignedInt();
        this.b = 4;
        while (unsignedInt != 440786851) {
            int i2 = this.b + 1;
            this.b = i2;
            if (i2 == i) {
                return false;
            }
            q85Var.peekFully(this.a.getData(), 0, 1);
            unsignedInt = ((unsignedInt << 8) & (-256)) | ((long) (this.a.getData()[0] & 255));
        }
        long uint = readUint(q85Var);
        long j2 = this.b;
        if (uint == Long.MIN_VALUE) {
            return false;
        }
        if (length != -1 && j2 + uint >= length) {
            return false;
        }
        while (true) {
            int i3 = this.b;
            long j3 = j2 + uint;
            if (i3 >= j3) {
                return ((long) i3) == j3;
            }
            if (readUint(q85Var) == Long.MIN_VALUE) {
                return false;
            }
            long uint2 = readUint(q85Var);
            if (uint2 < 0 || uint2 > 2147483647L) {
                return false;
            }
            if (uint2 != 0) {
                int i4 = (int) uint2;
                q85Var.advancePeekPosition(i4);
                this.b += i4;
            }
        }
    }
}
