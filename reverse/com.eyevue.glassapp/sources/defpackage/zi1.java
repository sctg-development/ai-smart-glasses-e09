package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class zi1 extends ss0 {
    public zi1 __assign(int i, ByteBuffer byteBuffer) {
        __reset(i, 1, byteBuffer);
        return this;
    }

    public byte get(int i) {
        return this.bb.get(__element(i));
    }

    public int getAsUnsigned(int i) {
        return get(i) & 255;
    }
}
