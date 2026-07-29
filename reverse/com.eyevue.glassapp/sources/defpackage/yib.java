package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class yib {
    public static final int l = 27;
    public static final int m = 255;
    public static final int n = 65025;
    public static final int o = 65307;
    public static final int p = 1332176723;
    public static final int q = 4;
    public int a;
    public int b;
    public long c;
    public long d;
    public long e;
    public long f;
    public int g;
    public int h;
    public int i;
    public final int[] j = new int[255];
    public final o0c k = new o0c(255);

    public boolean populate(q85 q85Var, boolean z) throws IOException {
        reset();
        this.k.reset(27);
        if (!s85.peekFullyQuietly(q85Var, this.k.getData(), 0, 27, z) || this.k.readUnsignedInt() != 1332176723) {
            return false;
        }
        int unsignedByte = this.k.readUnsignedByte();
        this.a = unsignedByte;
        if (unsignedByte != 0) {
            if (z) {
                return false;
            }
            throw b1c.createForUnsupportedContainerFeature("unsupported bit stream revision");
        }
        this.b = this.k.readUnsignedByte();
        this.c = this.k.readLittleEndianLong();
        this.d = this.k.readLittleEndianUnsignedInt();
        this.e = this.k.readLittleEndianUnsignedInt();
        this.f = this.k.readLittleEndianUnsignedInt();
        int unsignedByte2 = this.k.readUnsignedByte();
        this.g = unsignedByte2;
        this.h = unsignedByte2 + 27;
        this.k.reset(unsignedByte2);
        if (!s85.peekFullyQuietly(q85Var, this.k.getData(), 0, this.g, z)) {
            return false;
        }
        for (int i = 0; i < this.g; i++) {
            this.j[i] = this.k.readUnsignedByte();
            this.i += this.j[i];
        }
        return true;
    }

    public void reset() {
        this.a = 0;
        this.b = 0;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0;
        this.h = 0;
        this.i = 0;
    }

    public boolean skipToNextPage(q85 q85Var) throws IOException {
        return skipToNextPage(q85Var, -1L);
    }

    public boolean skipToNextPage(q85 q85Var, long j) throws IOException {
        r80.checkArgument(q85Var.getPosition() == q85Var.getPeekPosition());
        this.k.reset(4);
        while (true) {
            if ((j != -1 && q85Var.getPosition() + 4 >= j) || !s85.peekFullyQuietly(q85Var, this.k.getData(), 0, 4, true)) {
                break;
            }
            this.k.setPosition(0);
            if (this.k.readUnsignedInt() == 1332176723) {
                q85Var.resetPeekPosition();
                return true;
            }
            q85Var.skipFully(1);
        }
        do {
            if (j != -1 && q85Var.getPosition() >= j) {
                break;
            }
        } while (q85Var.skip(1) != -1);
        return false;
    }
}
