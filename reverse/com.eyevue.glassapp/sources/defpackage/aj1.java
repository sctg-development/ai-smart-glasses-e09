package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class aj1 extends ts0 {
    public aj1 __assign(int i, ByteBuffer byteBuffer) {
        b(i, 1, byteBuffer);
        return this;
    }

    public byte get(int i) {
        return this.d.get(a(i));
    }

    public int getAsUnsigned(int i) {
        return get(i) & 255;
    }
}
