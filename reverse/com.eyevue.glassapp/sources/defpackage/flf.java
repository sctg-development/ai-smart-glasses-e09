package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class flf extends ss0 {
    public x7h a = x7h.getDefault();

    public flf __assign(int i, int i2, ByteBuffer byteBuffer) {
        __reset(i, i2, byteBuffer);
        return this;
    }

    public String get(int i) {
        return jvf.__string(__element(i), this.bb, this.a);
    }
}
