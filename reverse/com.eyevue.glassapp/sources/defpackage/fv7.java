package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class fv7 extends ts0 {
    public fv7 __assign(int i, ByteBuffer byteBuffer) {
        b(i, 4, byteBuffer);
        return this;
    }

    public int get(int i) {
        return this.d.getInt(a(i));
    }

    public long getAsUnsigned(int i) {
        return ((long) get(i)) & 4294967295L;
    }
}
