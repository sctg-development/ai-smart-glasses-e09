package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class bse extends ts0 {
    public bse __assign(int i, ByteBuffer byteBuffer) {
        b(i, 2, byteBuffer);
        return this;
    }

    public short get(int i) {
        return this.d.getShort(a(i));
    }

    public int getAsUnsigned(int i) {
        return get(i) & czg.d;
    }
}
