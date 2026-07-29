package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class xt5 extends ss0 {
    public xt5 __assign(int i, ByteBuffer byteBuffer) {
        __reset(i, 4, byteBuffer);
        return this;
    }

    public float get(int i) {
        return this.bb.getFloat(__element(i));
    }
}
